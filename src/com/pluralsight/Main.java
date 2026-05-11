package com.pluralsight;

import org.w3c.dom.ls.LSOutput;

public class Main {

    // Car Object

    Car myCar = new Car("Black", "4");
    myCar.setColor("Black");
    myCar.setNumberOfPassangers(4);
    myCar.setFuelCapaciy(30)
    System.out.println("Car color: " + myCar.getColor());
    System.out.println("Car passangers: " + myCar.getNumberOfPassangers());

    //Moped Object

    Moped Ride1 = new Moped();
    Ride1.setColor("Yellow");
    Ride1.setNumberOfPassangers(1)
    Ride1.setFuelCapacity(10);


    //SemiTruck

    SemiTruck Trailer1 = new Trailer1();
    Trailer1.setcolor("Black");
    Trailer1.setCargoCapacity(5000);
    System.out.println("SemiTruck cargo capacity " + Trailer1.getCargoCapacity());

    //Hovercraft

    Hovercraft floater = new HoverCraft();
    floarer.setColor("White");
    floater.setFuelCapacity(20);
    System.out.println("Hovercraft color: " + floater.getColor());



}
