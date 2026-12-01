// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class nlc {
    public static final nlc d = new nlc(0, 0);
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final int b;
    public final float c;

    static {
        String str = mhc.a;
        e = "0";
        f = "1";
        g = "3";
    }

    public nlc(float f2, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nlc) {
            nlc nlcVar = (nlc) obj;
            if (this.a == nlcVar.a && this.b == nlcVar.b && this.c == nlcVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.c) + ((((or7.t3 + this.a) * 31) + this.b) * 31);
    }

    public nlc(int i, int i2) {
        this(1.0f, i, i2);
    }
}
