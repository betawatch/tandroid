// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class bl9 {
    public final float a;
    public final float b;

    public bl9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(bl9 bl9Var, bl9 bl9Var2) {
        return o1f.a(bl9Var.a, bl9Var.b, bl9Var2.a, bl9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bl9) {
            bl9 bl9Var = (bl9) obj;
            if (this.a == bl9Var.a && this.b == bl9Var.b) {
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
