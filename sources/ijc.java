// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ijc {
    public static final ijc d = new ijc(0, 0);
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final int b;
    public final float c;

    static {
        String str = ifc.a;
        e = "0";
        f = "1";
        g = "3";
    }

    public ijc(float f2, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ijc) {
            ijc ijcVar = (ijc) obj;
            if (this.a == ijcVar.a && this.b == ijcVar.b && this.c == ijcVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.c) + ((((op7.t3 + this.a) * 31) + this.b) * 31);
    }

    public ijc(int i, int i2) {
        this(1.0f, i, i2);
    }
}
