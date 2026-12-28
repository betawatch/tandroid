// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class i0i {
    public static final Object a(long j, kx4 kx4Var, uy2 uy2Var) {
        Object ur2Var;
        Object C;
        if (j <= 0) {
            throw new sne("Timed out immediately", null);
        }
        tne tneVar = new tne(j, uy2Var);
        tph.c(tneVar, true, new us3(xgh.b(tneVar.e.getContext()).a(tneVar.f, tneVar, tneVar.d)));
        try {
            s2f.a(2, kx4Var);
            ur2Var = kx4Var.invoke(tneVar, tneVar);
        } catch (Throwable th) {
            ur2Var = new ur2(th, false);
        }
        Object obj = qz2.a;
        if (ur2Var == obj || (C = tneVar.C(ur2Var)) == ycg.b) {
            return obj;
        }
        if (C instanceof ur2) {
            Throwable th2 = ((ur2) C).a;
            if (!(th2 instanceof sne)) {
                throw th2;
            }
            if (((sne) th2).a != tneVar) {
                throw th2;
            }
            if (ur2Var instanceof ur2) {
                throw ((ur2) ur2Var).a;
            }
        } else {
            ur2Var = ycg.a(C);
        }
        return ur2Var;
    }
}
