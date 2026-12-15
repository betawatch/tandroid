// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class ldf {
    public static final Object a(g3a g3aVar, g3a g3aVar2, gw4 gw4Var) {
        Object js2Var;
        Object C;
        try {
            vhc.a(2, gw4Var);
            js2Var = gw4Var.invoke(g3aVar2, g3aVar);
        } catch (Throwable th) {
            js2Var = new js2(th, false);
        }
        m03 m03Var = m03.a;
        if (js2Var == m03Var || (C = g3aVar.C(js2Var)) == eqd.b) {
            return m03Var;
        }
        if (C instanceof js2) {
            throw ((js2) C).a;
        }
        return eqd.a(C);
    }
}
