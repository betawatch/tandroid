// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class tu9 {
    public final float a;
    public final float b;

    public tu9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(tu9 tu9Var, tu9 tu9Var2) {
        return izg.a(tu9Var.a, tu9Var.b, tu9Var2.a, tu9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tu9) {
            tu9 tu9Var = (tu9) obj;
            if (this.a == tu9Var.a && this.b == tu9Var.b) {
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
