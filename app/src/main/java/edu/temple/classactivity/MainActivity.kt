package edu.temple.classactivity

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    // Declare view properties
    lateinit var displayTextView: TextView
    lateinit var nameEditText: EditText
    lateinit var clickMeButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        displayTextView = findViewById(R.id.displayTextView)
        nameEditText = findViewById(R.id.nameEditText)
        clickMeButton = findViewById(R.id.clickMeButton)

        clickMeButton.setOnClickListener {
            // Get the text from the input field
            val name = nameEditText.text.toString().trim()

            // Check if the name is empty
            if (name.isEmpty()) {
                // 1. Show error message
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show()

                // 2. Clear the old greeting so it doesn't stay on the screen
                displayTextView.text = ""
            } else {
                // Display greeting if name is entered
                displayTextView.text = "Hello, $name"
            }
        }
    }
}