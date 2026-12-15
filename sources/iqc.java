// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class iqc {
    public static final iqc d = new iqc(0, 0);
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final int b;
    public final float c;

    static {
        String str = gmc.a;
        e = "0";
        f = "1";
        g = "3";
    }

    public iqc(float f2, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof iqc) {
            iqc iqcVar = (iqc) obj;
            if (this.a == iqcVar.a && this.b == iqcVar.b && this.c == iqcVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.c) + ((((ov7.t3 + this.a) * 31) + this.b) * 31);
    }

    public iqc(int i, int i2) {
        this(1.0f, i, i2);
    }
}
