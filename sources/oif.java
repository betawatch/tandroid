// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class oif {
    public static acf a;

    public static synchronized dhf a(kgf kgfVar) {
        dhf dhfVar;
        synchronized (oif.class) {
            acf acfVar = a;
            if (acfVar == null) {
                acfVar = new acf((byte) 2);
                a = acfVar;
            }
            dhfVar = (dhf) acfVar.c(kgfVar);
        }
        return dhfVar;
    }

    public static void b(int i, int i2) {
        String a2;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                a2 = zif.a("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    eg6.i(to9.k(i2, "negative size: "));
                    return;
                }
                a2 = zif.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(a2);
        }
    }

    public static synchronized dhf c() {
        dhf a2;
        synchronized (oif.class) {
            a2 = a(new kgf());
        }
        return a2;
    }

    public static void d(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? e(i, i3, "start index") : (i2 < 0 || i2 > i3) ? e(i2, i3, "end index") : zif.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static String e(int i, int i2, String str) {
        if (i < 0) {
            return zif.a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return zif.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        eg6.i(to9.k(i2, "negative size: "));
        return null;
    }
}
