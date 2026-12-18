// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class b1d {
    public static final b1d d = new b1d(0, 0);
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final int b;
    public final float c;

    static {
        String str = ovc.a;
        e = "0";
        f = "1";
        g = "3";
    }

    public b1d(float f2, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b1d) {
            b1d b1dVar = (b1d) obj;
            if (this.a == b1dVar.a && this.b == b1dVar.b && this.c == b1dVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.c) + ((((v18.t3 + this.a) * 31) + this.b) * 31);
    }

    public b1d(int i, int i2) {
        this(1.0f, i, i2);
    }
}
