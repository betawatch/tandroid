// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class q1f {
    public static g23 a(g23 g23Var, h23 h23Var) {
        h23Var.getClass();
        if (n46.a(g23Var.getKey(), h23Var)) {
            return g23Var;
        }
        return null;
    }

    public static i23 b(g23 g23Var, h23 h23Var) {
        h23Var.getClass();
        return n46.a(g23Var.getKey(), h23Var) ? t94.a : g23Var;
    }

    public static i23 c(g23 g23Var, i23 i23Var) {
        i23Var.getClass();
        return i23Var == t94.a ? g23Var : (i23) i23Var.fold(g23Var, new or2((byte) 1));
    }
}
