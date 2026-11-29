// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class q3f {
    public static final Object a(long j, kt4 kt4Var, fy2 fy2Var) {
        Object er2Var;
        Object C;
        if (j <= 0) {
            throw new ovb("Timed out immediately", null);
        }
        pvb pvbVar = new pvb(j, fy2Var);
        qte.c(pvbVar, true, new mq3(mle.b(pvbVar.e.getContext()).a(pvbVar.f, pvbVar, pvbVar.d)));
        try {
            tac.a(2, kt4Var);
            er2Var = kt4Var.invoke(pvbVar, pvbVar);
        } catch (Throwable th) {
            er2Var = new er2(th, false);
        }
        Object obj = bz2.a;
        if (er2Var == obj || (C = pvbVar.C(er2Var)) == mid.b) {
            return obj;
        }
        if (C instanceof er2) {
            Throwable th2 = ((er2) C).a;
            if (!(th2 instanceof ovb)) {
                throw th2;
            }
            if (((ovb) th2).a != pvbVar) {
                throw th2;
            }
            if (er2Var instanceof er2) {
                throw ((er2) er2Var).a;
            }
        } else {
            er2Var = mid.a(C);
        }
        return er2Var;
    }
}
