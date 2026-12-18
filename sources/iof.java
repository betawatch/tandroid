// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class iof {
    public static final Object a(zaa zaaVar, zaa zaaVar2, l05 l05Var) {
        Object ot2Var;
        Object C;
        try {
            oqc.a(2, l05Var);
            ot2Var = l05Var.invoke(zaaVar2, zaaVar);
        } catch (Throwable th) {
            ot2Var = new ot2(th, false);
        }
        r13 r13Var = r13.a;
        if (ot2Var == r13Var || (C = zaaVar.C(ot2Var)) == q0e.b) {
            return r13Var;
        }
        if (C instanceof ot2) {
            throw ((ot2) C).a;
        }
        return q0e.a(C);
    }
}
