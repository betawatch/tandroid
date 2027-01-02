// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class lqh {
    public static sw2 a(sw2 sw2Var, tw2 tw2Var) {
        tw2Var.getClass();
        if (mt5.a(sw2Var.getKey(), tw2Var)) {
            return sw2Var;
        }
        return null;
    }

    public static uw2 b(sw2 sw2Var, tw2 tw2Var) {
        tw2Var.getClass();
        return mt5.a(sw2Var.getKey(), tw2Var) ? j24.a : sw2Var;
    }

    public static uw2 c(sw2 sw2Var, uw2 uw2Var) {
        uw2Var.getClass();
        return uw2Var == j24.a ? sw2Var : (uw2) uw2Var.fold(sw2Var, new km2((byte) 1));
    }
}
