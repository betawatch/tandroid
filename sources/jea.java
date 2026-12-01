// default package

import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class jea implements zw4 {
    public static final jea a;
    private static final lda descriptor;

    static {
        jea jeaVar = new jea();
        a = jeaVar;
        jl8 jl8Var = new jl8("com.google.firebase.sessions.SessionData", jeaVar, 3);
        jl8Var.j("sessionDetails", false);
        jl8Var.j("backgroundTime", true);
        jl8Var.j("processDataMap", true);
        descriptor = jl8Var;
    }

    @Override // zw4
    public final j06[] a() {
        return new j06[]{nea.a, k0e.a(owb.a), k0e.a((j06) lea.d[2].getValue())};
    }

    @Override // j06
    public final void b(m30 m30Var, Object obj) {
        lea leaVar = (lea) obj;
        leaVar.getClass();
        lda ldaVar = descriptor;
        m30 a2 = m30Var.a(ldaVar);
        k56[] k56VarArr = lea.d;
        nea neaVar = nea.a;
        pea peaVar = leaVar.a;
        Map map = leaVar.c;
        qwb qwbVar = leaVar.b;
        a2.i(ldaVar, 0, neaVar, peaVar);
        if (a2.p(ldaVar) || qwbVar != null) {
            a2.h(ldaVar, 1, owb.a, qwbVar);
        }
        if (a2.p(ldaVar) || map != null) {
            a2.h(ldaVar, 2, (j06) k56VarArr[2].getValue(), map);
        }
        a2.l(ldaVar);
    }

    @Override // j06
    public final Object c(pqf pqfVar) {
        lda ldaVar = descriptor;
        pqf a2 = pqfVar.a(ldaVar);
        k56[] k56VarArr = lea.d;
        pea peaVar = null;
        boolean z = true;
        int i = 0;
        qwb qwbVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(ldaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                peaVar = (pea) a2.k(ldaVar, 0, nea.a, peaVar);
                i |= 1;
            } else if (b == 1) {
                qwbVar = (qwb) a2.j(ldaVar, 1, owb.a, qwbVar);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new a06(b);
                }
                map = (Map) a2.j(ldaVar, 2, (j06) k56VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        a2.o(ldaVar);
        return new lea(i, peaVar, qwbVar, map);
    }

    @Override // j06
    public final lda d() {
        return descriptor;
    }
}
