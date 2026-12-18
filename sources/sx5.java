// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class sx5 {
    public static final sx5 b;
    public final float a;

    static {
        ns4 ns4Var = new ns4();
        ns4Var.a = 0.5f;
        b = new sx5(ns4Var);
    }

    public sx5(ns4 ns4Var) {
        this.a = ns4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sx5) {
            return sx5.class.equals(sx5.class) && Float.compare(this.a, ((sx5) obj).a) == 0 && ghf.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{sx5.class, Float.valueOf(this.a), null});
    }
}
