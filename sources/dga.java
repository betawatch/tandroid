// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class dga implements cy4 {
    public static final dga a;
    private static final ifa descriptor;

    static {
        dga dgaVar = new dga();
        a = dgaVar;
        hn8 hn8Var = new hn8("com.google.firebase.sessions.settings.SessionConfigs", dgaVar, 5);
        hn8Var.j("sessionsEnabled", false);
        hn8Var.j("sessionSamplingRate", false);
        hn8Var.j("sessionTimeoutSeconds", false);
        hn8Var.j("cacheDurationSeconds", false);
        hn8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = hn8Var;
    }

    @Override // cy4
    public final n16[] a() {
        n16 a2 = a3e.a(fn0.a);
        n16 a3 = a3e.a(yr3.a);
        nv5 nv5Var = nv5.a;
        return new n16[]{a2, a3, a3e.a(nv5Var), a3e.a(nv5Var), a3e.a(km6.a)};
    }

    @Override // n16
    public final void b(a40 a40Var, Object obj) {
        fga fgaVar = (fga) obj;
        fgaVar.getClass();
        ifa ifaVar = descriptor;
        a40 a2 = a40Var.a(ifaVar);
        a2.h(ifaVar, 0, fn0.a, fgaVar.a);
        a2.h(ifaVar, 1, yr3.a, fgaVar.b);
        nv5 nv5Var = nv5.a;
        a2.h(ifaVar, 2, nv5Var, fgaVar.c);
        a2.h(ifaVar, 3, nv5Var, fgaVar.d);
        a2.h(ifaVar, 4, km6.a, fgaVar.e);
        a2.l(ifaVar);
    }

    @Override // n16
    public final Object c(etf etfVar) {
        ifa ifaVar = descriptor;
        etf a2 = etfVar.a(ifaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(ifaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                bool = (Boolean) a2.j(ifaVar, 0, fn0.a, bool);
                i |= 1;
            } else if (b == 1) {
                d = (Double) a2.j(ifaVar, 1, yr3.a, d);
                i |= 2;
            } else if (b == 2) {
                num = (Integer) a2.j(ifaVar, 2, nv5.a, num);
                i |= 4;
            } else if (b == 3) {
                num2 = (Integer) a2.j(ifaVar, 3, nv5.a, num2);
                i |= 8;
            } else {
                if (b != 4) {
                    throw new e16(b);
                }
                l = (Long) a2.j(ifaVar, 4, km6.a, l);
                i |= 16;
            }
        }
        a2.o(ifaVar);
        return new fga(i, bool, d, num, num2, l);
    }

    @Override // n16
    public final ifa d() {
        return descriptor;
    }
}
