// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class ubf {
    public static final Object a(long j, jw4 jw4Var, qz2 qz2Var) {
        Object js2Var;
        Object C;
        if (j <= 0) {
            throw new y2c("Timed out immediately", null);
        }
        z2c z2cVar = new z2c(j, qz2Var);
        w1f.c(z2cVar, true, new fs3(mte.b(z2cVar.e.getContext()).a(z2cVar.f, z2cVar, z2cVar.d)));
        try {
            zhc.a(2, jw4Var);
            js2Var = jw4Var.invoke(z2cVar, z2cVar);
        } catch (Throwable th) {
            js2Var = new js2(th, false);
        }
        Object obj = m03.a;
        if (js2Var == obj || (C = z2cVar.C(js2Var)) == iqd.b) {
            return obj;
        }
        if (C instanceof js2) {
            Throwable th2 = ((js2) C).a;
            if (!(th2 instanceof y2c)) {
                throw th2;
            }
            if (((y2c) th2).a != z2cVar) {
                throw th2;
            }
            if (js2Var instanceof js2) {
                throw ((js2) js2Var).a;
            }
        } else {
            js2Var = iqd.a(C);
        }
        return js2Var;
    }
}
