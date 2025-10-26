fun main() {
    // 6 День недели по числу
    print("Введите число: ")
    val number = readlnOrNull()?.toIntOrNull()

    when(number) {
        1 -> println("Понедельник")
        2 -> println("Вторник")
        3 -> println("Среда")
        4 -> println("Четверг")
        5 -> println("Пятница")
        6 -> println("Суббота")
        7 -> println("Воскресенье")
        else -> println("Некорректный день")
    }

    // 7 Мини-калькулятор
    print("Введите первое число: ")
    val num1 = readlnOrNull()?.toDoubleOrNull() ?: return
    print("Введите оператор: ")
    val oper = readlnOrNull()
    print("Введите второе число: ")
    val num2 = readlnOrNull()?.toDoubleOrNull() ?: return

    when(oper) {
        "+" -> println(num1 + num2)
        "-" -> println(num1 - num2)
        "*" -> println(num1 * num2)
        "/" -> println(num1 / num2)
        else -> println("Неизвестная операция")
    }

    // 8 Меню напитков
    print("Введите число от 1 до 5: ")
    val num = readlnOrNull() ?: return

    val drink = when(num) {
        "1" -> "Кофе"
        "2" -> "Чай"
        "3" -> "Сок"
        "4" -> "Вода"
        "5" -> "Молоко"
        else -> println("Такого напитка нет")
    }
    println("Вы выбрали $drink")

    // 10 Перевод месяца в сезон
    print("Введите номер месяца(1-12): ")
    val month = readlnOrNull()?.toIntOrNull() ?: return

    when(month) {
        12,1,2 -> println("Зима")
        3,4,5 -> println("Весна")
        6,7,8 -> println("Лето")
        9,10,11 -> println("Осень")
        else -> println("Некорректный месяц")
    }
}