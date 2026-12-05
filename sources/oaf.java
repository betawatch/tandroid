// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class oaf {
    public static final Object a(a1a a1aVar, a1a a1aVar2, jv4 jv4Var) {
        Object pr2Var;
        Object C;
        try {
            gfc.a(2, jv4Var);
            pr2Var = jv4Var.invoke(a1aVar2, a1aVar);
        } catch (Throwable th) {
            pr2Var = new pr2(th, false);
        }
        sz2 sz2Var = sz2.a;
        if (pr2Var == sz2Var || (C = a1aVar.C(pr2Var)) == lnd.b) {
            return sz2Var;
        }
        if (C instanceof pr2) {
            throw ((pr2) C).a;
        }
        return lnd.a(C);
    }
}
