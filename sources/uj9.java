// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class uj9 {
    public final float a;
    public final float b;

    public uj9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(uj9 uj9Var, uj9 uj9Var2) {
        return xze.a(uj9Var.a, uj9Var.b, uj9Var2.a, uj9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uj9) {
            uj9 uj9Var = (uj9) obj;
            if (this.a == uj9Var.a && this.b == uj9Var.b) {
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
