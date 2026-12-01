// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class lp5 {
    public static final lp5 b;
    public final float a;

    static {
        wm4 wm4Var = new wm4();
        wm4Var.a = 0.5f;
        b = new lp5(wm4Var);
    }

    public lp5(wm4 wm4Var) {
        this.a = wm4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lp5) {
            return lp5.class.equals(lp5.class) && Float.compare(this.a, ((lp5) obj).a) == 0 && r0f.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{lp5.class, Float.valueOf(this.a), null});
    }
}
