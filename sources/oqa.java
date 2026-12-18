// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class oqa implements e35 {
    public static final oqa a;
    private static final opa descriptor;

    static {
        oqa oqaVar = new oqa();
        a = oqaVar;
        iw8 iw8Var = new iw8("com.google.firebase.sessions.settings.SessionConfigs", oqaVar, 5);
        iw8Var.j("sessionsEnabled", false);
        iw8Var.j("sessionSamplingRate", false);
        iw8Var.j("sessionTimeoutSeconds", false);
        iw8Var.j("cacheDurationSeconds", false);
        iw8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = iw8Var;
    }

    @Override // e35
    public final a96[] a() {
        a96 a2 = mge.a(ho0.a);
        a96 a3 = mge.a(lv3.a);
        y26 y26Var = y26.a;
        return new a96[]{a2, a3, mge.a(y26Var), mge.a(y26Var), mge.a(bu6.a)};
    }

    @Override // a96
    public final void b(u40 u40Var, Object obj) {
        qqa qqaVar = (qqa) obj;
        qqaVar.getClass();
        opa opaVar = descriptor;
        u40 a2 = u40Var.a(opaVar);
        a2.h(opaVar, 0, ho0.a, qqaVar.a);
        a2.h(opaVar, 1, lv3.a, qqaVar.b);
        y26 y26Var = y26.a;
        a2.h(opaVar, 2, y26Var, qqaVar.c);
        a2.h(opaVar, 3, y26Var, qqaVar.d);
        a2.h(opaVar, 4, bu6.a, qqaVar.e);
        a2.l(opaVar);
    }

    @Override // a96
    public final Object c(i6g i6gVar) {
        opa opaVar = descriptor;
        i6g a2 = i6gVar.a(opaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(opaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                bool = (Boolean) a2.j(opaVar, 0, ho0.a, bool);
                i |= 1;
            } else if (b == 1) {
                d = (Double) a2.j(opaVar, 1, lv3.a, d);
                i |= 2;
            } else if (b == 2) {
                num = (Integer) a2.j(opaVar, 2, y26.a, num);
                i |= 4;
            } else if (b == 3) {
                num2 = (Integer) a2.j(opaVar, 3, y26.a, num2);
                i |= 8;
            } else {
                if (b != 4) {
                    throw new r86(b);
                }
                l = (Long) a2.j(opaVar, 4, bu6.a, l);
                i |= 16;
            }
        }
        a2.o(opaVar);
        return new qqa(i, bool, d, num, num2, l);
    }

    @Override // a96
    public final opa d() {
        return descriptor;
    }
}
