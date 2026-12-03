// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class b7f {
    public static final Object a(long j, zu4 zu4Var, wy2 wy2Var) {
        Object or2Var;
        Object C;
        if (j <= 0) {
            throw new jyb("Timed out immediately", null);
        }
        kyb kybVar = new kyb(j, wy2Var);
        cxe.c(kybVar, true, new gr3(yoe.b(kybVar.e.getContext()).a(kybVar.f, kybVar, kybVar.d)));
        try {
            qdc.a(2, zu4Var);
            or2Var = zu4Var.invoke(kybVar, kybVar);
        } catch (Throwable th) {
            or2Var = new or2(th, false);
        }
        Object obj = sz2.a;
        if (or2Var == obj || (C = kybVar.C(or2Var)) == vld.b) {
            return obj;
        }
        if (C instanceof or2) {
            Throwable th2 = ((or2) C).a;
            if (!(th2 instanceof jyb)) {
                throw th2;
            }
            if (((jyb) th2).a != kybVar) {
                throw th2;
            }
            if (or2Var instanceof or2) {
                throw ((or2) or2Var).a;
            }
        } else {
            or2Var = vld.a(C);
        }
        return or2Var;
    }
}
