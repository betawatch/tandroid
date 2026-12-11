// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class m9f {
    public static final Object a(long j, rv4 rv4Var, dz2 dz2Var) {
        Object xr2Var;
        Object C;
        if (j <= 0) {
            throw new v0c("Timed out immediately", null);
        }
        w0c w0cVar = new w0c(j, dz2Var);
        nze.c(w0cVar, true, new or3(ere.b(w0cVar.e.getContext()).a(w0cVar.f, w0cVar, w0cVar.d)));
        try {
            vfc.a(2, rv4Var);
            xr2Var = rv4Var.invoke(w0cVar, w0cVar);
        } catch (Throwable th) {
            xr2Var = new xr2(th, false);
        }
        Object obj = zz2.a;
        if (xr2Var == obj || (C = w0cVar.C(xr2Var)) == cod.b) {
            return obj;
        }
        if (C instanceof xr2) {
            Throwable th2 = ((xr2) C).a;
            if (!(th2 instanceof v0c)) {
                throw th2;
            }
            if (((v0c) th2).a != w0cVar) {
                throw th2;
            }
            if (xr2Var instanceof xr2) {
                throw ((xr2) xr2Var).a;
            }
        } else {
            xr2Var = cod.a(C);
        }
        return xr2Var;
    }
}
