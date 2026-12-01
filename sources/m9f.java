// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class m9f {
    public static f9f a;

    public static void a(int i, int i2) {
        String a2;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                a2 = n9f.a("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    ue6.j(mm9.j(i2, "negative size: "));
                    return;
                }
                a2 = n9f.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(a2);
        }
    }

    public static void b(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? c(i, i3, "start index") : (i2 < 0 || i2 > i3) ? c(i2, i3, "end index") : n9f.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static String c(int i, int i2, String str) {
        if (i < 0) {
            return n9f.a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return n9f.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        ue6.j(mm9.j(i2, "negative size: "));
        return null;
    }

    public static synchronized b8f d(p6f p6fVar) {
        b8f b8fVar;
        synchronized (m9f.class) {
            f9f f9fVar = a;
            if (f9fVar == null) {
                f9fVar = new f9f((byte) 0);
                a = f9fVar;
            }
            b8fVar = (b8f) f9fVar.c(p6fVar);
        }
        return b8fVar;
    }
}
