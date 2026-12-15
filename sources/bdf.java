// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class bdf {
    public static final Object a(d3a d3aVar, d3a d3aVar2, ew4 ew4Var) {
        Object js2Var;
        Object C;
        try {
            ohc.a(2, ew4Var);
            js2Var = ew4Var.invoke(d3aVar2, d3aVar);
        } catch (Throwable th) {
            js2Var = new js2(th, false);
        }
        m03 m03Var = m03.a;
        if (js2Var == m03Var || (C = d3aVar.C(js2Var)) == upd.b) {
            return m03Var;
        }
        if (C instanceof js2) {
            throw ((js2) C).a;
        }
        return upd.a(C);
    }
}
