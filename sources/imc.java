// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
