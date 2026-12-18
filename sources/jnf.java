// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class jnf {
    public static final Object a(long j, l05 l05Var, v03 v03Var) {
        Object ot2Var;
        Object C;
        if (j <= 0) {
            throw new hbc("Timed out immediately", null);
        }
        ibc ibcVar = new ibc(j, v03Var);
        ddf.c(ibcVar, true, new uu3(g4f.b(ibcVar.e.getContext()).a(ibcVar.f, ibcVar, ibcVar.d)));
        try {
            oqc.a(2, l05Var);
            ot2Var = l05Var.invoke(ibcVar, ibcVar);
        } catch (Throwable th) {
            ot2Var = new ot2(th, false);
        }
        Object obj = r13.a;
        if (ot2Var == obj || (C = ibcVar.C(ot2Var)) == q0e.b) {
            return obj;
        }
        if (C instanceof ot2) {
            Throwable th2 = ((ot2) C).a;
            if (!(th2 instanceof hbc)) {
                throw th2;
            }
            if (((hbc) th2).a != ibcVar) {
                throw th2;
            }
            if (ot2Var instanceof ot2) {
                throw ((ot2) ot2Var).a;
            }
        } else {
            ot2Var = q0e.a(C);
        }
        return ot2Var;
    }
}
