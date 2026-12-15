// default package

import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class us5 {
    public static final us5 b;
    public final float a;

    static {
        uo4 uo4Var = new uo4();
        uo4Var.a = 0.5f;
        b = new us5(uo4Var);
    }

    public us5(uo4 uo4Var) {
        this.a = uo4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof us5) {
            return us5.class.equals(us5.class) && Float.compare(this.a, ((us5) obj).a) == 0 && h6f.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{us5.class, Float.valueOf(this.a), null});
    }
}
