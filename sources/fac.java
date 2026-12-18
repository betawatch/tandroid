// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fac implements e35 {
    public static final fac a;
    private static final opa descriptor;

    static {
        fac facVar = new fac();
        a = facVar;
        iw8 iw8Var = new iw8("com.google.firebase.sessions.Time", facVar, 3);
        iw8Var.j("ms", false);
        iw8Var.j("us", true);
        iw8Var.j("seconds", true);
        descriptor = iw8Var;
    }

    @Override // e35
    public final a96[] a() {
        bu6 bu6Var = bu6.a;
        return new a96[]{bu6Var, bu6Var, bu6Var};
    }

    @Override // a96
    public final void b(u40 u40Var, Object obj) {
        hac hacVar = (hac) obj;
        hacVar.getClass();
        opa opaVar = descriptor;
        u40 a2 = u40Var.a(opaVar);
        long j = hacVar.a;
        long j2 = hacVar.c;
        long j3 = hacVar.b;
        a2.f(opaVar, 0, j);
        if (a2.p(opaVar) || j3 != j * 1000) {
            a2.f(opaVar, 1, j3);
        }
        if (a2.p(opaVar) || j2 != j / 1000) {
            a2.f(opaVar, 2, j2);
        }
        a2.l(opaVar);
    }

    @Override // a96
    public final Object c(i6g i6gVar) {
        opa opaVar = descriptor;
        i6g a2 = i6gVar.a(opaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(opaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                j = a2.h(opaVar, 0);
                i |= 1;
            } else if (b == 1) {
                j2 = a2.h(opaVar, 1);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new r86(b);
                }
                j3 = a2.h(opaVar, 2);
                i |= 4;
            }
        }
        a2.o(opaVar);
        return new hac(i, j, j2, j3);
    }

    @Override // a96
    public final opa d() {
        return descriptor;
    }
}
