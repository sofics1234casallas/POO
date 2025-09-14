// PrincipiosPOO.java
public class PrincipiosPOO {
    public static void main(String[] args) {
// --- Encapsulamiento ---
class CuentaBancaria {
    private double saldo;

    public CuentaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public void depositar(double cantidad) {
        saldo += cantidad;
    }

    public void retirar(double cantidad) {
        if (cantidad <= saldo) {
            saldo -= cantidad;
        } else {
            System.out.println("Fondos insuficientes");
        }
    }

    public double getSaldo() {
        return saldo;
    }
}

// --- Abstracción ---
abstract class Figura {
    public abstract double calcularArea();
}

class Circulo extends Figura {
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
}

// --- Herencia y Polimorfismo ---
class Animal {
    public void hacerSonido() {
        System.out.println("Algún sonido...");
    }
}

class Perro extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Guau guau");
    }
}

class Gato extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Miau miau");
    }
}

// --- Clase Principal ---
public class PrincipiosPOO {
    public static void main(String[] args) {

        // Encapsulamiento
        CuentaBancaria cuenta = new CuentaBancaria(1000);
        cuenta.retirar(200);
        cuenta.depositar(500);
        System.out.println("Saldo actual: $" + cuenta.getSaldo());

        // Abstracción
        Figura figura = new Circulo(5);
        System.out.println("Área del círculo: " + figura.calcularArea());

        // Herencia y Polimorfismo
        Animal miAnimal1 = new Perro();
        Animal miAnimal2 = new Gato();

        miAnimal1.hacerSonido();  // Guau guau
        miAnimal2.hacerSonido();  // Miau miau
    }
}
}
