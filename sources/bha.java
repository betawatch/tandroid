// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class bha implements ky4 {
    public static final bha a;
    private static final gga descriptor;

    static {
        bha bhaVar = new bha();
        a = bhaVar;
        lo8 lo8Var = new lo8("com.google.firebase.sessions.settings.SessionConfigs", bhaVar, 5);
        lo8Var.j("sessionsEnabled", false);
        lo8Var.j("sessionSamplingRate", false);
        lo8Var.j("sessionTimeoutSeconds", false);
        lo8Var.j("cacheDurationSeconds", false);
        lo8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = lo8Var;
    }

    @Override // ky4
    public final v26[] a() {
        v26 a2 = r3e.a(qn0.a);
        v26 a3 = r3e.a(es3.a);
        uw5 uw5Var = uw5.a;
        return new v26[]{a2, a3, r3e.a(uw5Var), r3e.a(uw5Var), r3e.a(un6.a)};
    }

    @Override // v26
    public final void b(k40 k40Var, Object obj) {
        dha dhaVar = (dha) obj;
        dhaVar.getClass();
        gga ggaVar = descriptor;
        k40 a2 = k40Var.a(ggaVar);
        a2.h(ggaVar, 0, qn0.a, dhaVar.a);
        a2.h(ggaVar, 1, es3.a, dhaVar.b);
        uw5 uw5Var = uw5.a;
        a2.h(ggaVar, 2, uw5Var, dhaVar.c);
        a2.h(ggaVar, 3, uw5Var, dhaVar.d);
        a2.h(ggaVar, 4, un6.a, dhaVar.e);
        a2.l(ggaVar);
    }

    @Override // v26
    public final Object c(vtf vtfVar) {
        gga ggaVar = descriptor;
        vtf b = vtfVar.b(ggaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int c = b.c(ggaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                bool = (Boolean) b.j(ggaVar, 0, qn0.a, bool);
                i |= 1;
            } else if (c == 1) {
                d = (Double) b.j(ggaVar, 1, es3.a, d);
                i |= 2;
            } else if (c == 2) {
                num = (Integer) b.j(ggaVar, 2, uw5.a, num);
                i |= 4;
            } else if (c == 3) {
                num2 = (Integer) b.j(ggaVar, 3, uw5.a, num2);
                i |= 8;
            } else {
                if (c != 4) {
                    throw new m26(c);
                }
                l = (Long) b.j(ggaVar, 4, un6.a, l);
                i |= 16;
            }
        }
        b.o(ggaVar);
        return new dha(i, bool, d, num, num2, l);
    }

    @Override // v26
    public final gga d() {
        return descriptor;
    }
}
