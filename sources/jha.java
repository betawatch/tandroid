// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class jha implements my4 {
    public static final jha a;
    private static final oga descriptor;

    static {
        jha jhaVar = new jha();
        a = jhaVar;
        vo8 vo8Var = new vo8("com.google.firebase.sessions.settings.SessionConfigs", jhaVar, 5);
        vo8Var.j("sessionsEnabled", false);
        vo8Var.j("sessionSamplingRate", false);
        vo8Var.j("sessionTimeoutSeconds", false);
        vo8Var.j("cacheDurationSeconds", false);
        vo8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = vo8Var;
    }

    @Override // my4
    public final x26[] a() {
        x26 a2 = y3e.a(pn0.a);
        x26 a3 = y3e.a(gs3.a);
        ww5 ww5Var = ww5.a;
        return new x26[]{a2, a3, y3e.a(ww5Var), y3e.a(ww5Var), y3e.a(vn6.a)};
    }

    @Override // x26
    public final void b(k40 k40Var, Object obj) {
        lha lhaVar = (lha) obj;
        lhaVar.getClass();
        oga ogaVar = descriptor;
        k40 a2 = k40Var.a(ogaVar);
        a2.h(ogaVar, 0, pn0.a, lhaVar.a);
        a2.h(ogaVar, 1, gs3.a, lhaVar.b);
        ww5 ww5Var = ww5.a;
        a2.h(ogaVar, 2, ww5Var, lhaVar.c);
        a2.h(ogaVar, 3, ww5Var, lhaVar.d);
        a2.h(ogaVar, 4, vn6.a, lhaVar.e);
        a2.l(ogaVar);
    }

    @Override // x26
    public final Object c(duf dufVar) {
        oga ogaVar = descriptor;
        duf b = dufVar.b(ogaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int c = b.c(ogaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                bool = (Boolean) b.j(ogaVar, 0, pn0.a, bool);
                i |= 1;
            } else if (c == 1) {
                d = (Double) b.j(ogaVar, 1, gs3.a, d);
                i |= 2;
            } else if (c == 2) {
                num = (Integer) b.j(ogaVar, 2, ww5.a, num);
                i |= 4;
            } else if (c == 3) {
                num2 = (Integer) b.j(ogaVar, 3, ww5.a, num2);
                i |= 8;
            } else {
                if (c != 4) {
                    throw new o26(c);
                }
                l = (Long) b.j(ogaVar, 4, vn6.a, l);
                i |= 16;
            }
        }
        b.o(ogaVar);
        return new lha(i, bool, d, num, num2, l);
    }

    @Override // x26
    public final oga d() {
        return descriptor;
    }
}
