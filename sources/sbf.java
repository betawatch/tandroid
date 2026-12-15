// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class sbf {
    public static final Object a(long j, hw4 hw4Var, qz2 qz2Var) {
        Object js2Var;
        Object C;
        if (j <= 0) {
            throw new w2c("Timed out immediately", null);
        }
        x2c x2cVar = new x2c(j, qz2Var);
        u1f.c(x2cVar, true, new fs3(kte.b(x2cVar.e.getContext()).a(x2cVar.f, x2cVar, x2cVar.d)));
        try {
            xhc.a(2, hw4Var);
            js2Var = hw4Var.invoke(x2cVar, x2cVar);
        } catch (Throwable th) {
            js2Var = new js2(th, false);
        }
        Object obj = m03.a;
        if (js2Var == obj || (C = x2cVar.C(js2Var)) == gqd.b) {
            return obj;
        }
        if (C instanceof js2) {
            Throwable th2 = ((js2) C).a;
            if (!(th2 instanceof w2c)) {
                throw th2;
            }
            if (((w2c) th2).a != x2cVar) {
                throw th2;
            }
            if (js2Var instanceof js2) {
                throw ((js2) js2Var).a;
            }
        } else {
            js2Var = gqd.a(C);
        }
        return js2Var;
    }
}
