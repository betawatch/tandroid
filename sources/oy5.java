// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class oy5 {
    public static final oy5 b;
    public final float a;

    static {
        lt4 lt4Var = new lt4();
        lt4Var.a = 0.5f;
        b = new oy5(lt4Var);
    }

    public oy5(lt4 lt4Var) {
        this.a = lt4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof oy5) {
            return oy5.class.equals(oy5.class) && Float.compare(this.a, ((oy5) obj).a) == 0 && m1h.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{oy5.class, Float.valueOf(this.a), null});
    }
}
