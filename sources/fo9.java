// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class fo9 {
    public final float a;
    public final float b;

    public fo9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(fo9 fo9Var, fo9 fo9Var2) {
        return lvh.a(fo9Var.a, fo9Var.b, fo9Var2.a, fo9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fo9) {
            fo9 fo9Var = (fo9) obj;
            if (this.a == fo9Var.a && this.b == fo9Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.b) + (Float.floatToIntBits(this.a) * 31);
    }

    public final String toString() {
        return "(" + this.a + ',' + this.b + ')';
    }
}
