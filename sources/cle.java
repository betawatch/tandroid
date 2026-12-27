// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cle {
    public static final cle d = new cle(0, 0);
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final int b;
    public final float c;

    static {
        String str = ufe.a;
        e = "0";
        f = "1";
        g = "3";
    }

    public cle(float f2, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cle) {
            cle cleVar = (cle) obj;
            if (this.a == cleVar.a && this.b == cleVar.b && this.c == cleVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.c) + ((((q28.t3 + this.a) * 31) + this.b) * 31);
    }

    public cle(int i, int i2) {
        this(1.0f, i, i2);
    }
}
