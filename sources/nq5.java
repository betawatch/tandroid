// default package

import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class nq5 {
    public static final nq5 b;
    public final float a;

    static {
        zn4 zn4Var = new zn4();
        zn4Var.a = 0.5f;
        b = new nq5(zn4Var);
    }

    public nq5(zn4 zn4Var) {
        this.a = zn4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nq5) {
            return nq5.class.equals(nq5.class) && Float.compare(this.a, ((nq5) obj).a) == 0 && k3f.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{nq5.class, Float.valueOf(this.a), null});
    }
}
