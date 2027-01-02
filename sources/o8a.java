// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class o8a implements tv4 {
    public static final o8a a;
    private static final u7a descriptor;

    static {
        o8a o8aVar = new o8a();
        a = o8aVar;
        kj8 kj8Var = new kj8("com.google.firebase.sessions.settings.SessionConfigs", o8aVar, 5);
        kj8Var.j("sessionsEnabled", false);
        kj8Var.j("sessionSamplingRate", false);
        kj8Var.j("sessionTimeoutSeconds", false);
        kj8Var.j("cacheDurationSeconds", false);
        kj8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = kj8Var;
    }

    @Override // tv4
    public final ry5[] a() {
        ry5 a2 = w4h.a(yn0.a);
        ry5 a3 = w4h.a(lq3.a);
        bt5 bt5Var = bt5.a;
        return new ry5[]{a2, a3, w4h.a(bt5Var), w4h.a(bt5Var), w4h.a(wj6.a)};
    }

    @Override // ry5
    public final void b(x40 x40Var, Object obj) {
        q8a q8aVar = (q8a) obj;
        q8aVar.getClass();
        u7a u7aVar = descriptor;
        x40 a2 = x40Var.a(u7aVar);
        a2.h(u7aVar, 0, yn0.a, q8aVar.a);
        a2.h(u7aVar, 1, lq3.a, q8aVar.b);
        bt5 bt5Var = bt5.a;
        a2.h(u7aVar, 2, bt5Var, q8aVar.c);
        a2.h(u7aVar, 3, bt5Var, q8aVar.d);
        a2.h(u7aVar, 4, wj6.a, q8aVar.e);
        a2.l(u7aVar);
    }

    @Override // ry5
    public final Object c(gti gtiVar) {
        u7a u7aVar = descriptor;
        gti a2 = gtiVar.a(u7aVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(u7aVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                bool = (Boolean) a2.j(u7aVar, 0, yn0.a, bool);
                i |= 1;
            } else if (b == 1) {
                d = (Double) a2.j(u7aVar, 1, lq3.a, d);
                i |= 2;
            } else if (b == 2) {
                num = (Integer) a2.j(u7aVar, 2, bt5.a, num);
                i |= 4;
            } else if (b == 3) {
                num2 = (Integer) a2.j(u7aVar, 3, bt5.a, num2);
                i |= 8;
            } else {
                if (b != 4) {
                    throw new iy5(b);
                }
                l = (Long) a2.j(u7aVar, 4, wj6.a, l);
                i |= 16;
            }
        }
        a2.o(u7aVar);
        return new q8a(i, bool, d, num, num2, l);
    }

    @Override // ry5
    public final u7a d() {
        return descriptor;
    }
}
