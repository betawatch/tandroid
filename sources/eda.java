// default package

import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class eda implements nx4 {
    public static final eda a;
    private static final hca descriptor;

    static {
        eda edaVar = new eda();
        a = edaVar;
        em8 em8Var = new em8("com.google.firebase.sessions.SessionData", edaVar, 3);
        em8Var.j("sessionDetails", false);
        em8Var.j("backgroundTime", true);
        em8Var.j("processDataMap", true);
        descriptor = em8Var;
    }

    @Override // nx4
    public final t06[] a() {
        return new t06[]{ida.a, c5h.a(kye.a), c5h.a((t06) gda.d[2].getValue())};
    }

    @Override // t06
    public final void b(y40 y40Var, Object obj) {
        gda gdaVar = (gda) obj;
        gdaVar.getClass();
        hca hcaVar = descriptor;
        y40 a2 = y40Var.a(hcaVar);
        v56[] v56VarArr = gda.d;
        ida idaVar = ida.a;
        kda kdaVar = gdaVar.a;
        Map map = gdaVar.c;
        mye myeVar = gdaVar.b;
        a2.i(hcaVar, 0, idaVar, kdaVar);
        if (a2.p(hcaVar) || myeVar != null) {
            a2.h(hcaVar, 1, kye.a, myeVar);
        }
        if (a2.p(hcaVar) || map != null) {
            a2.h(hcaVar, 2, (t06) v56VarArr[2].getValue(), map);
        }
        a2.l(hcaVar);
    }

    @Override // t06
    public final Object c(nti ntiVar) {
        hca hcaVar = descriptor;
        nti b = ntiVar.b(hcaVar);
        v56[] v56VarArr = gda.d;
        kda kdaVar = null;
        boolean z = true;
        int i = 0;
        mye myeVar = null;
        Map map = null;
        while (z) {
            int c = b.c(hcaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                kdaVar = (kda) b.k(hcaVar, 0, ida.a, kdaVar);
                i |= 1;
            } else if (c == 1) {
                myeVar = (mye) b.j(hcaVar, 1, kye.a, myeVar);
                i |= 2;
            } else {
                if (c != 2) {
                    throw new k06(c);
                }
                map = (Map) b.j(hcaVar, 2, (t06) v56VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        b.o(hcaVar);
        return new gda(i, kdaVar, myeVar, map);
    }

    @Override // t06
    public final hca d() {
        return descriptor;
    }
}
