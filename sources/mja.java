// default package

import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class mja implements d05 {
    public static final mja a;
    private static final oia descriptor;

    static {
        mja mjaVar = new mja();
        a = mjaVar;
        yq8 yq8Var = new yq8("com.google.firebase.sessions.SessionData", mjaVar, 3);
        yq8Var.j("sessionDetails", false);
        yq8Var.j("backgroundTime", true);
        yq8Var.j("processDataMap", true);
        descriptor = yq8Var;
    }

    @Override // d05
    public final e46[] a() {
        return new e46[]{qja.a, vwg.a(ope.a), vwg.a((e46) oja.d[2].getValue())};
    }

    @Override // e46
    public final void b(d50 d50Var, Object obj) {
        oja ojaVar = (oja) obj;
        ojaVar.getClass();
        oia oiaVar = descriptor;
        d50 a2 = d50Var.a(oiaVar);
        g96[] g96VarArr = oja.d;
        qja qjaVar = qja.a;
        sja sjaVar = ojaVar.a;
        Map map = ojaVar.c;
        qpe qpeVar = ojaVar.b;
        a2.i(oiaVar, 0, qjaVar, sjaVar);
        if (a2.p(oiaVar) || qpeVar != null) {
            a2.h(oiaVar, 1, ope.a, qpeVar);
        }
        if (a2.p(oiaVar) || map != null) {
            a2.h(oiaVar, 2, (e46) g96VarArr[2].getValue(), map);
        }
        a2.l(oiaVar);
    }

    @Override // e46
    public final Object c(cmi cmiVar) {
        oia oiaVar = descriptor;
        cmi a2 = cmiVar.a(oiaVar);
        g96[] g96VarArr = oja.d;
        sja sjaVar = null;
        boolean z = true;
        int i = 0;
        qpe qpeVar = null;
        Map map = null;
        while (z) {
            int c = a2.c(oiaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                sjaVar = (sja) a2.k(oiaVar, 0, qja.a, sjaVar);
                i |= 1;
            } else if (c == 1) {
                qpeVar = (qpe) a2.j(oiaVar, 1, ope.a, qpeVar);
                i |= 2;
            } else {
                if (c != 2) {
                    throw new v36(c);
                }
                map = (Map) a2.j(oiaVar, 2, (e46) g96VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        a2.o(oiaVar);
        return new oja(i, sjaVar, qpeVar, map);
    }

    @Override // e46
    public final oia d() {
        return descriptor;
    }
}
