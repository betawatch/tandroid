// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class t8f {
    public static final Object a(long j, jv4 jv4Var, wy2 wy2Var) {
        Object pr2Var;
        Object C;
        if (j <= 0) {
            throw new zzb("Timed out immediately", null);
        }
        a0c a0cVar = new a0c(j, wy2Var);
        tye.c(a0cVar, true, new hr3(oqe.b(a0cVar.e.getContext()).a(a0cVar.f, a0cVar, a0cVar.d)));
        try {
            gfc.a(2, jv4Var);
            pr2Var = jv4Var.invoke(a0cVar, a0cVar);
        } catch (Throwable th) {
            pr2Var = new pr2(th, false);
        }
        Object obj = sz2.a;
        if (pr2Var == obj || (C = a0cVar.C(pr2Var)) == lnd.b) {
            return obj;
        }
        if (C instanceof pr2) {
            Throwable th2 = ((pr2) C).a;
            if (!(th2 instanceof zzb)) {
                throw th2;
            }
            if (((zzb) th2).a != a0cVar) {
                throw th2;
            }
            if (pr2Var instanceof pr2) {
                throw ((pr2) pr2Var).a;
            }
        } else {
            pr2Var = lnd.a(C);
        }
        return pr2Var;
    }
}
