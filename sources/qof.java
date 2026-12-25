// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class qof {
    public static final Object a(long j, o15 o15Var, v13 v13Var) {
        Object pu2Var;
        Object C;
        if (j <= 0) {
            throw new ccc("Timed out immediately", null);
        }
        dcc dccVar = new dcc(j, v13Var);
        ief.c(dccVar, true, new zv3(p5f.b(dccVar.e.getContext()).a(dccVar.f, dccVar, dccVar.d)));
        try {
            nrc.a(2, o15Var);
            pu2Var = o15Var.invoke(dccVar, dccVar);
        } catch (Throwable th) {
            pu2Var = new pu2(th, false);
        }
        Object obj = r23.a;
        if (pu2Var == obj || (C = dccVar.C(pu2Var)) == w1e.b) {
            return obj;
        }
        if (C instanceof pu2) {
            Throwable th2 = ((pu2) C).a;
            if (!(th2 instanceof ccc)) {
                throw th2;
            }
            if (((ccc) th2).a != dccVar) {
                throw th2;
            }
            if (pu2Var instanceof pu2) {
                throw ((pu2) pu2Var).a;
            }
        } else {
            pu2Var = w1e.a(C);
        }
        return pu2Var;
    }
}
