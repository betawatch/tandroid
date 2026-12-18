// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class gu9 {
    public final float a;
    public final float b;

    public gu9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(gu9 gu9Var, gu9 gu9Var2) {
        return cff.a(gu9Var.a, gu9Var.b, gu9Var2.a, gu9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gu9) {
            gu9 gu9Var = (gu9) obj;
            if (this.a == gu9Var.a && this.b == gu9Var.b) {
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
