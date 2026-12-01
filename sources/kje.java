// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class kje {
    public static oy2 a(oy2 oy2Var, py2 py2Var) {
        py2Var.getClass();
        if (vu5.a(oy2Var.getKey(), py2Var)) {
            return oy2Var;
        }
        return null;
    }

    public static qy2 b(oy2 oy2Var, py2 py2Var) {
        py2Var.getClass();
        return vu5.a(oy2Var.getKey(), py2Var) ? d44.a : oy2Var;
    }

    public static qy2 c(oy2 oy2Var, qy2 qy2Var) {
        qy2Var.getClass();
        return qy2Var == d44.a ? oy2Var : (qy2) qy2Var.fold(oy2Var, new ao2((byte) 1));
    }
}
