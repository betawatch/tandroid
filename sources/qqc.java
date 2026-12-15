// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qqc {
    public static final qqc d = new qqc(0, 0);
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final int b;
    public final float c;

    static {
        String str = nmc.a;
        e = "0";
        f = "1";
        g = "3";
    }

    public qqc(float f2, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qqc) {
            qqc qqcVar = (qqc) obj;
            if (this.a == qqcVar.a && this.b == qqcVar.b && this.c == qqcVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.c) + ((((rv7.t3 + this.a) * 31) + this.b) * 31);
    }

    public qqc(int i, int i2) {
        this(1.0f, i, i2);
    }
}
