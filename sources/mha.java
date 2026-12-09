// default package

import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class mha implements my4 {
    public static final mha a;
    private static final oga descriptor;

    static {
        mha mhaVar = new mha();
        a = mhaVar;
        vo8 vo8Var = new vo8("com.google.firebase.sessions.SessionData", mhaVar, 3);
        vo8Var.j("sessionDetails", false);
        vo8Var.j("backgroundTime", true);
        vo8Var.j("processDataMap", true);
        descriptor = vo8Var;
    }

    @Override // my4
    public final x26[] a() {
        return new x26[]{qha.a, y3e.a(a0c.a), y3e.a((x26) oha.d[2].getValue())};
    }

    @Override // x26
    public final void b(k40 k40Var, Object obj) {
        oha ohaVar = (oha) obj;
        ohaVar.getClass();
        oga ogaVar = descriptor;
        k40 a2 = k40Var.a(ogaVar);
        a86[] a86VarArr = oha.d;
        qha qhaVar = qha.a;
        sha shaVar = ohaVar.a;
        Map map = ohaVar.c;
        c0c c0cVar = ohaVar.b;
        a2.i(ogaVar, 0, qhaVar, shaVar);
        if (a2.p(ogaVar) || c0cVar != null) {
            a2.h(ogaVar, 1, a0c.a, c0cVar);
        }
        if (a2.p(ogaVar) || map != null) {
            a2.h(ogaVar, 2, (x26) a86VarArr[2].getValue(), map);
        }
        a2.l(ogaVar);
    }

    @Override // x26
    public final Object c(duf dufVar) {
        oga ogaVar = descriptor;
        duf b = dufVar.b(ogaVar);
        a86[] a86VarArr = oha.d;
        sha shaVar = null;
        boolean z = true;
        int i = 0;
        c0c c0cVar = null;
        Map map = null;
        while (z) {
            int c = b.c(ogaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                shaVar = (sha) b.k(ogaVar, 0, qha.a, shaVar);
                i |= 1;
            } else if (c == 1) {
                c0cVar = (c0c) b.j(ogaVar, 1, a0c.a, c0cVar);
                i |= 2;
            } else {
                if (c != 2) {
                    throw new o26(c);
                }
                map = (Map) b.j(ogaVar, 2, (x26) a86VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        b.o(ogaVar);
        return new oha(i, shaVar, c0cVar, map);
    }

    @Override // x26
    public final oga d() {
        return descriptor;
    }
}
