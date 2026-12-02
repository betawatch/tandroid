// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class c7f {
    public static final Object a(long j, av4 av4Var, wy2 wy2Var) {
        Object or2Var;
        Object C;
        if (j <= 0) {
            throw new kyb("Timed out immediately", null);
        }
        lyb lybVar = new lyb(j, wy2Var);
        dxe.c(lybVar, true, new gr3(zoe.b(lybVar.e.getContext()).a(lybVar.f, lybVar, lybVar.d)));
        try {
            rdc.a(2, av4Var);
            or2Var = av4Var.invoke(lybVar, lybVar);
        } catch (Throwable th) {
            or2Var = new or2(th, false);
        }
        Object obj = sz2.a;
        if (or2Var == obj || (C = lybVar.C(or2Var)) == wld.b) {
            return obj;
        }
        if (C instanceof or2) {
            Throwable th2 = ((or2) C).a;
            if (!(th2 instanceof kyb)) {
                throw th2;
            }
            if (((kyb) th2).a != lybVar) {
                throw th2;
            }
            if (or2Var instanceof or2) {
                throw ((or2) or2Var).a;
            }
        } else {
            or2Var = wld.a(C);
        }
        return or2Var;
    }
}
