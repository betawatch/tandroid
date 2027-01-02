// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class uei {
    public static final Object a(cu9 cu9Var, cu9 cu9Var2, bt4 bt4Var) {
        Object jp2Var;
        Object C;
        try {
            oef.a(2, bt4Var);
            jp2Var = bt4Var.invoke(cu9Var2, cu9Var);
        } catch (Throwable th) {
            jp2Var = new jp2(th, false);
        }
        dx2 dx2Var = dx2.a;
        if (jp2Var == dx2Var || (C = cu9Var.C(jp2Var)) == yng.b) {
            return dx2Var;
        }
        if (C instanceof jp2) {
            throw ((jp2) C).a;
        }
        return yng.a(C);
    }
}
