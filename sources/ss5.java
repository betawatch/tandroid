// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ss5 {
    public static final ss5 b;
    public final float a;

    static {
        so4 so4Var = new so4();
        so4Var.a = 0.5f;
        b = new ss5(so4Var);
    }

    public ss5(so4 so4Var) {
        this.a = so4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ss5) {
            return ss5.class.equals(ss5.class) && Float.compare(this.a, ((ss5) obj).a) == 0 && x5f.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{ss5.class, Float.valueOf(this.a), null});
    }
}
