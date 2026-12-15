// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class noe {
    public static b03 a(b03 b03Var, c03 c03Var) {
        c03Var.getClass();
        if (by5.a(b03Var.getKey(), c03Var)) {
            return b03Var;
        }
        return null;
    }

    public static d03 b(b03 b03Var, c03 c03Var) {
        c03Var.getClass();
        return by5.a(b03Var.getKey(), c03Var) ? s54.a : b03Var;
    }

    public static d03 c(b03 b03Var, d03 d03Var) {
        d03Var.getClass();
        return d03Var == s54.a ? b03Var : (d03) d03Var.fold(b03Var, new jp2((byte) 1));
    }
}
