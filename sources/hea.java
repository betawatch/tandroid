// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class hea implements yw4 {
    public static final hea a;
    private static final mda descriptor;

    static {
        hea heaVar = new hea();
        a = heaVar;
        kl8 kl8Var = new kl8("com.google.firebase.sessions.settings.SessionConfigs", heaVar, 5);
        kl8Var.j("sessionsEnabled", false);
        kl8Var.j("sessionSamplingRate", false);
        kl8Var.j("sessionTimeoutSeconds", false);
        kl8Var.j("cacheDurationSeconds", false);
        kl8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = kl8Var;
    }

    @Override // yw4
    public final i06[] a() {
        i06 a2 = l0e.a(sm0.a);
        i06 a3 = l0e.a(cr3.a);
        ju5 ju5Var = ju5.a;
        return new i06[]{a2, a3, l0e.a(ju5Var), l0e.a(ju5Var), l0e.a(el6.a)};
    }

    @Override // i06
    public final void b(m30 m30Var, Object obj) {
        jea jeaVar = (jea) obj;
        jeaVar.getClass();
        mda mdaVar = descriptor;
        m30 a2 = m30Var.a(mdaVar);
        a2.h(mdaVar, 0, sm0.a, jeaVar.a);
        a2.h(mdaVar, 1, cr3.a, jeaVar.b);
        ju5 ju5Var = ju5.a;
        a2.h(mdaVar, 2, ju5Var, jeaVar.c);
        a2.h(mdaVar, 3, ju5Var, jeaVar.d);
        a2.h(mdaVar, 4, el6.a, jeaVar.e);
        a2.l(mdaVar);
    }

    @Override // i06
    public final Object c(qqf qqfVar) {
        mda mdaVar = descriptor;
        qqf a2 = qqfVar.a(mdaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(mdaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                bool = (Boolean) a2.j(mdaVar, 0, sm0.a, bool);
                i |= 1;
            } else if (b == 1) {
                d = (Double) a2.j(mdaVar, 1, cr3.a, d);
                i |= 2;
            } else if (b == 2) {
                num = (Integer) a2.j(mdaVar, 2, ju5.a, num);
                i |= 4;
            } else if (b == 3) {
                num2 = (Integer) a2.j(mdaVar, 3, ju5.a, num2);
                i |= 8;
            } else {
                if (b != 4) {
                    throw new zz5(b);
                }
                l = (Long) a2.j(mdaVar, 4, el6.a, l);
                i |= 16;
            }
        }
        a2.o(mdaVar);
        return new jea(i, bool, d, num, num2, l);
    }

    @Override // i06
    public final mda d() {
        return descriptor;
    }
}
