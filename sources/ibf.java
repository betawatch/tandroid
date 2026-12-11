// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class ibf {
    public static final Object a(x1a x1aVar, x1a x1aVar2, rv4 rv4Var) {
        Object xr2Var;
        Object C;
        try {
            vfc.a(2, rv4Var);
            xr2Var = rv4Var.invoke(x1aVar2, x1aVar);
        } catch (Throwable th) {
            xr2Var = new xr2(th, false);
        }
        zz2 zz2Var = zz2.a;
        if (xr2Var == zz2Var || (C = x1aVar.C(xr2Var)) == cod.b) {
            return zz2Var;
        }
        if (C instanceof xr2) {
            throw ((xr2) C).a;
        }
        return cod.a(C);
    }
}
