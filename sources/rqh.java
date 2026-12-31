// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class rqh {
    public static sx2 a(sx2 sx2Var, tx2 tx2Var) {
        tx2Var.getClass();
        if (lv5.a(sx2Var.getKey(), tx2Var)) {
            return sx2Var;
        }
        return null;
    }

    public static ux2 b(sx2 sx2Var, tx2 tx2Var) {
        tx2Var.getClass();
        return lv5.a(sx2Var.getKey(), tx2Var) ? c44.a : sx2Var;
    }

    public static ux2 c(sx2 sx2Var, ux2 ux2Var) {
        ux2Var.getClass();
        return ux2Var == c44.a ? sx2Var : (ux2) ux2Var.fold(sx2Var, new gn2((byte) 1));
    }
}
