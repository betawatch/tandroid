// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class aaf {
    public static final bea a(bea beaVar, kqf kqfVar) {
        beaVar.getClass();
        kqfVar.getClass();
        if (!pv5.a(beaVar.e(), dea.b)) {
            return beaVar.isInline() ? a(beaVar.i(0), kqfVar) : beaVar;
        }
        zae.a(beaVar);
        return beaVar;
    }

    public static final dad b(m06 m06Var, bea beaVar) {
        beaVar.getClass();
        i5f e = beaVar.e();
        if (e instanceof co8) {
            return dad.f;
        }
        if (pv5.a(e, qjb.c)) {
            return dad.d;
        }
        if (!pv5.a(e, qjb.d)) {
            return dad.c;
        }
        bea a = a(beaVar.i(0), m06Var.b);
        i5f e2 = a.e();
        if ((e2 instanceof ur8) || pv5.a(e2, dea.c)) {
            return dad.e;
        }
        throw new s06("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
