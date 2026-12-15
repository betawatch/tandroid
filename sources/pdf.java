// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class pdf {
    public static final Object a(j3a j3aVar, j3a j3aVar2, jw4 jw4Var) {
        Object js2Var;
        Object C;
        try {
            zhc.a(2, jw4Var);
            js2Var = jw4Var.invoke(j3aVar2, j3aVar);
        } catch (Throwable th) {
            js2Var = new js2(th, false);
        }
        m03 m03Var = m03.a;
        if (js2Var == m03Var || (C = j3aVar.C(js2Var)) == iqd.b) {
            return m03Var;
        }
        if (C instanceof js2) {
            throw ((js2) C).a;
        }
        return iqd.a(C);
    }
}
