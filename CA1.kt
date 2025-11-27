package com.example.layout1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CA1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ca1)

        val edt1=findViewById<EditText>(R.id.edt1)
        val edt2=findViewById<EditText>(R.id.edt2)
        val edt3=findViewById<EditText>(R.id.edt3)
        val btn=findViewById<Button>(R.id.btn)
        val result=findViewById<TextView>(R.id.result)

        btn.setOnClickListener {
            val m1=edt1.text.toString().toDoubleOrNull()
            val m2=edt2.text.toString().toDoubleOrNull()
            val m3=edt3.text.toString().toDoubleOrNull()
            if (m1 == null || m2 == null || m3 == null) {
                result.text = "Please enter valid numbers!"
                return@setOnClickListener
            }

            val cgpa = (((m1+m2+m3) / 300)*100)/10

            result.text = "CGPA: %.2f".format(cgpa)
        }

    }
}

