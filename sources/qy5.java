// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qy5 {
    public static final qy5 b;
    public final float a;

    static {
        mt4 mt4Var = new mt4();
        mt4Var.a = 0.5f;
        b = new qy5(mt4Var);
    }

    public qy5(mt4 mt4Var) {
        this.a = mt4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qy5) {
            return qy5.class.equals(qy5.class) && Float.compare(this.a, ((qy5) obj).a) == 0 && a3h.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{qy5.class, Float.valueOf(this.a), null});
    }
}
