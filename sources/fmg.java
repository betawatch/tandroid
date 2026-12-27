// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class fmg {
    public static a23 a(a23 a23Var, b23 b23Var) {
        b23Var.getClass();
        if (i46.a(a23Var.getKey(), b23Var)) {
            return a23Var;
        }
        return null;
    }

    public static c23 b(a23 a23Var, b23 b23Var) {
        b23Var.getClass();
        return i46.a(a23Var.getKey(), b23Var) ? p94.a : a23Var;
    }

    public static c23 c(a23 a23Var, c23 c23Var) {
        c23Var.getClass();
        return c23Var == p94.a ? a23Var : (c23) c23Var.fold(a23Var, new ir2((byte) 1));
    }
}
