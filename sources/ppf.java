// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class ppf {
    public static final Object a(nba nbaVar, nba nbaVar2, o15 o15Var) {
        Object pu2Var;
        Object C;
        try {
            nrc.a(2, o15Var);
            pu2Var = o15Var.invoke(nbaVar2, nbaVar);
        } catch (Throwable th) {
            pu2Var = new pu2(th, false);
        }
        r23 r23Var = r23.a;
        if (pu2Var == r23Var || (C = nbaVar.C(pu2Var)) == w1e.b) {
            return r23Var;
        }
        if (C instanceof pu2) {
            throw ((pu2) C).a;
        }
        return w1e.a(C);
    }
}
