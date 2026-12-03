// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class imc {
    public static final imc d = new imc(0, 0);
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final int b;
    public final float c;

    static {
        String str = hic.a;
        e = "0";
        f = "1";
        g = "3";
    }

    public imc(float f2, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof imc) {
            imc imcVar = (imc) obj;
            if (this.a == imcVar.a && this.b == imcVar.b && this.c == imcVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.c) + ((((es7.t3 + this.a) * 31) + this.b) * 31);
    }

    public imc(int i, int i2) {
        this(1.0f, i, i2);
    }
}
