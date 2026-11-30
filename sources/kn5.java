// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kn5 {
    public static final kn5 b;
    public final float a;

    static {
        tl4 tl4Var = new tl4();
        tl4Var.a = 0.5f;
        b = new kn5(tl4Var);
    }

    public kn5(tl4 tl4Var) {
        this.a = tl4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kn5) {
            return kn5.class.equals(kn5.class) && Float.compare(this.a, ((kn5) obj).a) == 0 && txe.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{kn5.class, Float.valueOf(this.a), null});
    }
}
