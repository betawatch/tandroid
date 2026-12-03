// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class b7f {
    public static final Object a(long j, bv4 bv4Var, xy2 xy2Var) {
        Object pr2Var;
        Object C;
        if (j <= 0) {
            throw new jyb("Timed out immediately", null);
        }
        kyb kybVar = new kyb(j, xy2Var);
        cxe.c(kybVar, true, new hr3(yoe.b(kybVar.e.getContext()).a(kybVar.f, kybVar, kybVar.d)));
        try {
            rdc.a(2, bv4Var);
            pr2Var = bv4Var.invoke(kybVar, kybVar);
        } catch (Throwable th) {
            pr2Var = new pr2(th, false);
        }
        Object obj = tz2.a;
        if (pr2Var == obj || (C = kybVar.C(pr2Var)) == vld.b) {
            return obj;
        }
        if (C instanceof pr2) {
            Throwable th2 = ((pr2) C).a;
            if (!(th2 instanceof jyb)) {
                throw th2;
            }
            if (((jyb) th2).a != kybVar) {
                throw th2;
            }
            if (pr2Var instanceof pr2) {
                throw ((pr2) pr2Var).a;
            }
        } else {
            pr2Var = vld.a(C);
        }
        return pr2Var;
    }
}
