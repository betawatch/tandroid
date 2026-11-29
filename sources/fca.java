// default package

import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class fca implements cw4 {
    public static final fca a;
    private static final hba descriptor;

    static {
        fca fcaVar = new fca();
        a = fcaVar;
        gj8 gj8Var = new gj8("com.google.firebase.sessions.SessionData", fcaVar, 3);
        gj8Var.j("sessionDetails", false);
        gj8Var.j("backgroundTime", true);
        gj8Var.j("processDataMap", true);
        descriptor = gj8Var;
    }

    @Override // cw4
    public final dz5[] a() {
        return new dz5[]{jca.a, wxd.a(oub.a), wxd.a((dz5) hca.d[2].getValue())};
    }

    @Override // dz5
    public final void b(c40 c40Var, Object obj) {
        hca hcaVar = (hca) obj;
        hcaVar.getClass();
        hba hbaVar = descriptor;
        c40 a2 = c40Var.a(hbaVar);
        e46[] e46VarArr = hca.d;
        jca jcaVar = jca.a;
        lca lcaVar = hcaVar.a;
        Map map = hcaVar.c;
        qub qubVar = hcaVar.b;
        a2.i(hbaVar, 0, jcaVar, lcaVar);
        if (a2.p(hbaVar) || qubVar != null) {
            a2.h(hbaVar, 1, oub.a, qubVar);
        }
        if (a2.p(hbaVar) || map != null) {
            a2.h(hbaVar, 2, (dz5) e46VarArr[2].getValue(), map);
        }
        a2.l(hbaVar);
    }

    @Override // dz5
    public final Object c(hof hofVar) {
        hba hbaVar = descriptor;
        hof a2 = hofVar.a(hbaVar);
        e46[] e46VarArr = hca.d;
        lca lcaVar = null;
        boolean z = true;
        int i = 0;
        qub qubVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(hbaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                lcaVar = (lca) a2.k(hbaVar, 0, jca.a, lcaVar);
                i |= 1;
            } else if (b == 1) {
                qubVar = (qub) a2.j(hbaVar, 1, oub.a, qubVar);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new uy5(b);
                }
                map = (Map) a2.j(hbaVar, 2, (dz5) e46VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        a2.o(hbaVar);
        return new hca(i, lcaVar, qubVar, map);
    }

    @Override // dz5
    public final hba d() {
        return descriptor;
    }
}
