// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class f0f {
    public static g13 a(g13 g13Var, h13 h13Var) {
        h13Var.getClass();
        if (j36.a(g13Var.getKey(), h13Var)) {
            return g13Var;
        }
        return null;
    }

    public static i13 b(g13 g13Var, h13 h13Var) {
        h13Var.getClass();
        return j36.a(g13Var.getKey(), h13Var) ? o84.a : g13Var;
    }

    public static i13 c(g13 g13Var, i13 i13Var) {
        i13Var.getClass();
        return i13Var == o84.a ? g13Var : (i13) i13Var.fold(g13Var, new nq2((byte) 1));
    }
}
