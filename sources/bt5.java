// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bt5 {
    public static final bt5 b;
    public final float a;

    static {
        op4 op4Var = new op4();
        op4Var.a = 0.5f;
        b = new bt5(op4Var);
    }

    public bt5(op4 op4Var) {
        this.a = op4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bt5) {
            return bt5.class.equals(bt5.class) && Float.compare(this.a, ((bt5) obj).a) == 0 && tth.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{bt5.class, Float.valueOf(this.a), null});
    }
}
