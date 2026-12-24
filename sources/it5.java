// default package

import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class it5 {
    public static final it5 b;
    public final float a;

    static {
        to4 to4Var = new to4();
        to4Var.a = 0.5f;
        b = new it5(to4Var);
    }

    public it5(to4 to4Var) {
        this.a = to4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof it5) {
            return it5.class.equals(it5.class) && Float.compare(this.a, ((it5) obj).a) == 0 && p9f.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{it5.class, Float.valueOf(this.a), null});
    }
}
