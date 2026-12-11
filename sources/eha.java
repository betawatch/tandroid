// default package

import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class eha implements ky4 {
    public static final eha a;
    private static final gga descriptor;

    static {
        eha ehaVar = new eha();
        a = ehaVar;
        lo8 lo8Var = new lo8("com.google.firebase.sessions.SessionData", ehaVar, 3);
        lo8Var.j("sessionDetails", false);
        lo8Var.j("backgroundTime", true);
        lo8Var.j("processDataMap", true);
        descriptor = lo8Var;
    }

    @Override // ky4
    public final v26[] a() {
        return new v26[]{iha.a, r3e.a(vzb.a), r3e.a((v26) gha.d[2].getValue())};
    }

    @Override // v26
    public final void b(k40 k40Var, Object obj) {
        gha ghaVar = (gha) obj;
        ghaVar.getClass();
        gga ggaVar = descriptor;
        k40 a2 = k40Var.a(ggaVar);
        y76[] y76VarArr = gha.d;
        iha ihaVar = iha.a;
        kha khaVar = ghaVar.a;
        Map map = ghaVar.c;
        xzb xzbVar = ghaVar.b;
        a2.i(ggaVar, 0, ihaVar, khaVar);
        if (a2.p(ggaVar) || xzbVar != null) {
            a2.h(ggaVar, 1, vzb.a, xzbVar);
        }
        if (a2.p(ggaVar) || map != null) {
            a2.h(ggaVar, 2, (v26) y76VarArr[2].getValue(), map);
        }
        a2.l(ggaVar);
    }

    @Override // v26
    public final Object c(vtf vtfVar) {
        gga ggaVar = descriptor;
        vtf b = vtfVar.b(ggaVar);
        y76[] y76VarArr = gha.d;
        kha khaVar = null;
        boolean z = true;
        int i = 0;
        xzb xzbVar = null;
        Map map = null;
        while (z) {
            int c = b.c(ggaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                khaVar = (kha) b.k(ggaVar, 0, iha.a, khaVar);
                i |= 1;
            } else if (c == 1) {
                xzbVar = (xzb) b.j(ggaVar, 1, vzb.a, xzbVar);
                i |= 2;
            } else {
                if (c != 2) {
                    throw new m26(c);
                }
                map = (Map) b.j(ggaVar, 2, (v26) y76VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        b.o(ggaVar);
        return new gha(i, khaVar, xzbVar, map);
    }

    @Override // v26
    public final gga d() {
        return descriptor;
    }
}
