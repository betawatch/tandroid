// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class lje {
    public static oy2 a(oy2 oy2Var, py2 py2Var) {
        py2Var.getClass();
        if (uu5.a(oy2Var.getKey(), py2Var)) {
            return oy2Var;
        }
        return null;
    }

    public static qy2 b(oy2 oy2Var, py2 py2Var) {
        py2Var.getClass();
        return uu5.a(oy2Var.getKey(), py2Var) ? c44.a : oy2Var;
    }

    public static qy2 c(oy2 oy2Var, qy2 qy2Var) {
        qy2Var.getClass();
        return qy2Var == c44.a ? oy2Var : (qy2) qy2Var.fold(oy2Var, new ao2((byte) 1));
    }
}
