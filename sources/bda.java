// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class bda implements nx4 {
    public static final bda a;
    private static final hca descriptor;

    static {
        bda bdaVar = new bda();
        a = bdaVar;
        em8 em8Var = new em8("com.google.firebase.sessions.settings.SessionConfigs", bdaVar, 5);
        em8Var.j("sessionsEnabled", false);
        em8Var.j("sessionSamplingRate", false);
        em8Var.j("sessionTimeoutSeconds", false);
        em8Var.j("cacheDurationSeconds", false);
        em8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = em8Var;
    }

    @Override // nx4
    public final t06[] a() {
        t06 a2 = c5h.a(bo0.a);
        t06 a3 = c5h.a(vr3.a);
        av5 av5Var = av5.a;
        return new t06[]{a2, a3, c5h.a(av5Var), c5h.a(av5Var), c5h.a(am6.a)};
    }

    @Override // t06
    public final void b(y40 y40Var, Object obj) {
        dda ddaVar = (dda) obj;
        ddaVar.getClass();
        hca hcaVar = descriptor;
        y40 a2 = y40Var.a(hcaVar);
        a2.h(hcaVar, 0, bo0.a, ddaVar.a);
        a2.h(hcaVar, 1, vr3.a, ddaVar.b);
        av5 av5Var = av5.a;
        a2.h(hcaVar, 2, av5Var, ddaVar.c);
        a2.h(hcaVar, 3, av5Var, ddaVar.d);
        a2.h(hcaVar, 4, am6.a, ddaVar.e);
        a2.l(hcaVar);
    }

    @Override // t06
    public final Object c(nti ntiVar) {
        hca hcaVar = descriptor;
        nti b = ntiVar.b(hcaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int c = b.c(hcaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                bool = (Boolean) b.j(hcaVar, 0, bo0.a, bool);
                i |= 1;
            } else if (c == 1) {
                d = (Double) b.j(hcaVar, 1, vr3.a, d);
                i |= 2;
            } else if (c == 2) {
                num = (Integer) b.j(hcaVar, 2, av5.a, num);
                i |= 4;
            } else if (c == 3) {
                num2 = (Integer) b.j(hcaVar, 3, av5.a, num2);
                i |= 8;
            } else {
                if (c != 4) {
                    throw new k06(c);
                }
                l = (Long) b.j(hcaVar, 4, am6.a, l);
                i |= 16;
            }
        }
        b.o(hcaVar);
        return new dda(i, bool, d, num, num2, l);
    }

    @Override // t06
    public final hca d() {
        return descriptor;
    }
}
