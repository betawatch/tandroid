// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class cca implements cw4 {
    public static final cca a;
    private static final hba descriptor;

    static {
        cca ccaVar = new cca();
        a = ccaVar;
        gj8 gj8Var = new gj8("com.google.firebase.sessions.settings.SessionConfigs", ccaVar, 5);
        gj8Var.j("sessionsEnabled", false);
        gj8Var.j("sessionSamplingRate", false);
        gj8Var.j("sessionTimeoutSeconds", false);
        gj8Var.j("cacheDurationSeconds", false);
        gj8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = gj8Var;
    }

    @Override // cw4
    public final dz5[] a() {
        dz5 a2 = wxd.a(hn0.a);
        dz5 a3 = wxd.a(cr3.a);
        et5 et5Var = et5.a;
        return new dz5[]{a2, a3, wxd.a(et5Var), wxd.a(et5Var), wxd.a(yj6.a)};
    }

    @Override // dz5
    public final void b(c40 c40Var, Object obj) {
        eca ecaVar = (eca) obj;
        ecaVar.getClass();
        hba hbaVar = descriptor;
        c40 a2 = c40Var.a(hbaVar);
        a2.h(hbaVar, 0, hn0.a, ecaVar.a);
        a2.h(hbaVar, 1, cr3.a, ecaVar.b);
        et5 et5Var = et5.a;
        a2.h(hbaVar, 2, et5Var, ecaVar.c);
        a2.h(hbaVar, 3, et5Var, ecaVar.d);
        a2.h(hbaVar, 4, yj6.a, ecaVar.e);
        a2.l(hbaVar);
    }

    @Override // dz5
    public final Object c(hof hofVar) {
        hba hbaVar = descriptor;
        hof a2 = hofVar.a(hbaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(hbaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                bool = (Boolean) a2.j(hbaVar, 0, hn0.a, bool);
                i |= 1;
            } else if (b == 1) {
                d = (Double) a2.j(hbaVar, 1, cr3.a, d);
                i |= 2;
            } else if (b == 2) {
                num = (Integer) a2.j(hbaVar, 2, et5.a, num);
                i |= 4;
            } else if (b == 3) {
                num2 = (Integer) a2.j(hbaVar, 3, et5.a, num2);
                i |= 8;
            } else {
                if (b != 4) {
                    throw new uy5(b);
                }
                l = (Long) a2.j(hbaVar, 4, yj6.a, l);
                i |= 16;
            }
        }
        a2.o(hbaVar);
        return new eca(i, bool, d, num, num2, l);
    }

    @Override // dz5
    public final hba d() {
        return descriptor;
    }
}
