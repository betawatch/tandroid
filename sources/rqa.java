// default package

import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class rqa implements e35 {
    public static final rqa a;
    private static final opa descriptor;

    static {
        rqa rqaVar = new rqa();
        a = rqaVar;
        iw8 iw8Var = new iw8("com.google.firebase.sessions.SessionData", rqaVar, 3);
        iw8Var.j("sessionDetails", false);
        iw8Var.j("backgroundTime", true);
        iw8Var.j("processDataMap", true);
        descriptor = iw8Var;
    }

    @Override // e35
    public final a96[] a() {
        return new a96[]{vqa.a, mge.a(fac.a), mge.a((a96) tqa.d[2].getValue())};
    }

    @Override // a96
    public final void b(u40 u40Var, Object obj) {
        tqa tqaVar = (tqa) obj;
        tqaVar.getClass();
        opa opaVar = descriptor;
        u40 a2 = u40Var.a(opaVar);
        de6[] de6VarArr = tqa.d;
        vqa vqaVar = vqa.a;
        xqa xqaVar = tqaVar.a;
        Map map = tqaVar.c;
        hac hacVar = tqaVar.b;
        a2.i(opaVar, 0, vqaVar, xqaVar);
        if (a2.p(opaVar) || hacVar != null) {
            a2.h(opaVar, 1, fac.a, hacVar);
        }
        if (a2.p(opaVar) || map != null) {
            a2.h(opaVar, 2, (a96) de6VarArr[2].getValue(), map);
        }
        a2.l(opaVar);
    }

    @Override // a96
    public final Object c(i6g i6gVar) {
        opa opaVar = descriptor;
        i6g a2 = i6gVar.a(opaVar);
        de6[] de6VarArr = tqa.d;
        xqa xqaVar = null;
        boolean z = true;
        int i = 0;
        hac hacVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(opaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                xqaVar = (xqa) a2.k(opaVar, 0, vqa.a, xqaVar);
                i |= 1;
            } else if (b == 1) {
                hacVar = (hac) a2.j(opaVar, 1, fac.a, hacVar);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new r86(b);
                }
                map = (Map) a2.j(opaVar, 2, (a96) de6VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        a2.o(opaVar);
        return new tqa(i, xqaVar, hacVar, map);
    }

    @Override // a96
    public final opa d() {
        return descriptor;
    }
}
