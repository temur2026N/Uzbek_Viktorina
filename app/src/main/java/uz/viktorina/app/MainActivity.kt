package uz.viktorina.app

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    data class Q(val text: String, val answers: List<String>, val correct: Int)

    private val questions = listOf(
        Q("O'zbekiston poytaxti qaysi shahar?", listOf("Samarqand", "Toshkent", "Buxoro", "Nukus"), 1),
        Q("Amir Temur qaysi shaharda tug'ilgan?", listOf("Samarqand", "Buxoro", "Shahrisabz", "Xiva"), 2),
        Q("Eng katta okean qaysi?", listOf("Atlantika", "Hind", "Tinch", "Shimoliy Muz"), 2),
        Q("Quyosh tizimidagi eng katta sayyora?", listOf("Mars", "Yupiter", "Saturn", "Venera"), 1),
        Q("Mirzo Ulug'bek nima bilan mashhur?", listOf("Tibbiyot", "Astronomiya", "Me'morchilik", "Shoirlik"), 1),
        Q("Inglizcha \"Apple\" nima degani?", listOf("Nok", "Olma", "Uzum", "Anor"), 1),
        Q("Suv necha darajada qaynaydi (dengiz sathida)?", listOf("50", "90", "100", "120"), 2),
        Q("\"Xamsa\" asarining muallifi kim?", listOf("Alisher Navoiy", "Bobur", "Behzod", "Beruniy"), 0),
        Q("Yer Quyosh atrofida qancha vaqtda aylanadi?", listOf("1 oy", "1 hafta", "1 yil", "1 kun"), 2),
        Q("Samarqanddagi mashhur maydon qaysi?", listOf("Registon", "Chorsu", "Mustaqillik", "Amir Temur"), 0)
    )

    private var index = 0
    private var score = 0
    private lateinit var root: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(48, 96, 48, 48)
        setContentView(root)
        showQuestion()
    }

    private fun showQuestion() {
        root.removeAllViews()
        if (index >= questions.size) {
            showResult()
            return
        }
        val q = questions[index]

        val info = TextView(this)
        info.text = "Savol ${index + 1}/${questions.size}   Ochko: $score"
        info.textSize = 16f
        root.addView(info)

        val title = TextView(this)
        title.text = q.text
        title.textSize = 24f
        title.setPadding(0, 48, 0, 48)
        root.addView(title)

        val buttons = mutableListOf<Button>()
        q.answers.forEachIndexed { i, answer ->
            val b = Button(this)
            b.text = answer
            b.isAllCaps = false
            b.setOnClickListener {
                buttons.forEach { it.isEnabled = false }
                if (i == q.correct) {
                    score++
                    b.setBackgroundColor(Color.parseColor("#4CAF50"))
                } else {
                    b.setBackgroundColor(Color.parseColor("#F44336"))
                    buttons[q.correct].setBackgroundColor(Color.parseColor("#4CAF50"))
                }
                Handler(Looper.getMainLooper()).postDelayed({
                    index++
                    showQuestion()
                }, 1000)
            }
            buttons.add(b)
            root.addView(b)
        }
    }

    private fun showResult() {
        val result = TextView(this)
        result.text = "Natija: $score / ${questions.size}"
        result.textSize = 28f
        result.setPadding(0, 0, 0, 48)
        root.addView(result)

        val again = Button(this)
        again.text = "Qayta boshlash"
        again.setOnClickListener {
            index = 0
            score = 0
            showQuestion()
        }
        root.addView(again)
    }
}
