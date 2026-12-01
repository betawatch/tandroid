// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class kp5 {
    public static final kp5 b;
    public final float a;

    static {
        vm4 vm4Var = new vm4();
        vm4Var.a = 0.5f;
        b = new kp5(vm4Var);
    }

    public kp5(vm4 vm4Var) {
        this.a = vm4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kp5) {
            return kp5.class.equals(kp5.class) && Float.compare(this.a, ((kp5) obj).a) == 0 && s0f.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{kp5.class, Float.valueOf(this.a), null});
    }
}
