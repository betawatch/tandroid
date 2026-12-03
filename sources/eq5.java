// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class eq5 {
    public static final eq5 b;
    public final float a;

    static {
        on4 on4Var = new on4();
        on4Var.a = 0.5f;
        b = new eq5(on4Var);
    }

    public eq5(on4 on4Var) {
        this.a = on4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eq5) {
            return eq5.class.equals(eq5.class) && Float.compare(this.a, ((eq5) obj).a) == 0 && p1f.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{eq5.class, Float.valueOf(this.a), null});
    }
}
