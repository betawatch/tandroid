// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class cda implements cw4 {
    public static final cda a;
    private static final hca descriptor;

    static {
        cda cdaVar = new cda();
        a = cdaVar;
        ek8 ek8Var = new ek8("com.google.firebase.sessions.settings.SessionConfigs", cdaVar, 5);
        ek8Var.j("sessionsEnabled", false);
        ek8Var.j("sessionSamplingRate", false);
        ek8Var.j("sessionTimeoutSeconds", false);
        ek8Var.j("cacheDurationSeconds", false);
        ek8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = ek8Var;
    }

    @Override // cw4
    public final lz5[] a() {
        lz5 a2 = hzd.a(hm0.a);
        lz5 a3 = hzd.a(iq3.a);
        mt5 mt5Var = mt5.a;
        return new lz5[]{a2, a3, hzd.a(mt5Var), hzd.a(mt5Var), hzd.a(hk6.a)};
    }

    @Override // lz5
    public final void b(c30 c30Var, Object obj) {
        eda edaVar = (eda) obj;
        edaVar.getClass();
        hca hcaVar = descriptor;
        c30 a2 = c30Var.a(hcaVar);
        a2.h(hcaVar, 0, hm0.a, edaVar.a);
        a2.h(hcaVar, 1, iq3.a, edaVar.b);
        mt5 mt5Var = mt5.a;
        a2.h(hcaVar, 2, mt5Var, edaVar.c);
        a2.h(hcaVar, 3, mt5Var, edaVar.d);
        a2.h(hcaVar, 4, hk6.a, edaVar.e);
        a2.l(hcaVar);
    }

    @Override // lz5
    public final Object c(npf npfVar) {
        hca hcaVar = descriptor;
        npf a2 = npfVar.a(hcaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(hcaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                bool = (Boolean) a2.j(hcaVar, 0, hm0.a, bool);
                i |= 1;
            } else if (b == 1) {
                d = (Double) a2.j(hcaVar, 1, iq3.a, d);
                i |= 2;
            } else if (b == 2) {
                num = (Integer) a2.j(hcaVar, 2, mt5.a, num);
                i |= 4;
            } else if (b == 3) {
                num2 = (Integer) a2.j(hcaVar, 3, mt5.a, num2);
                i |= 8;
            } else {
                if (b != 4) {
                    throw new cz5(b);
                }
                l = (Long) a2.j(hcaVar, 4, hk6.a, l);
                i |= 16;
            }
        }
        a2.o(hcaVar);
        return new eda(i, bool, d, num, num2, l);
    }

    @Override // lz5
    public final hca d() {
        return descriptor;
    }
}
