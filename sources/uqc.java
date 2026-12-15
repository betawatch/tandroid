// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class uqc {
    public static final uqc d = new uqc(0, 0);
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final int b;
    public final float c;

    static {
        String str = smc.a;
        e = "0";
        f = "1";
        g = "3";
    }

    public uqc(float f2, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof uqc) {
            uqc uqcVar = (uqc) obj;
            if (this.a == uqcVar.a && this.b == uqcVar.b && this.c == uqcVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.c) + ((((uv7.t3 + this.a) * 31) + this.b) * 31);
    }

    public uqc(int i, int i2) {
        this(1.0f, i, i2);
    }
}
