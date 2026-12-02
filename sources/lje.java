// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
