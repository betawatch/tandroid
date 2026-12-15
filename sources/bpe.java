// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class bpe {
    public static b03 a(b03 b03Var, c03 c03Var) {
        c03Var.getClass();
        if (gy5.a(b03Var.getKey(), c03Var)) {
            return b03Var;
        }
        return null;
    }

    public static d03 b(b03 b03Var, c03 c03Var) {
        c03Var.getClass();
        return gy5.a(b03Var.getKey(), c03Var) ? v54.a : b03Var;
    }

    public static d03 c(b03 b03Var, d03 d03Var) {
        d03Var.getClass();
        return d03Var == v54.a ? b03Var : (d03) d03Var.fold(b03Var, new jp2((byte) 1));
    }
}
