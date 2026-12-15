// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class oia implements az4 {
    public static final oia a;
    private static final oha descriptor;

    static {
        oia oiaVar = new oia();
        a = oiaVar;
        op8 op8Var = new op8("com.google.firebase.sessions.settings.SessionConfigs", oiaVar, 5);
        op8Var.j("sessionsEnabled", false);
        op8Var.j("sessionSamplingRate", false);
        op8Var.j("sessionTimeoutSeconds", false);
        op8Var.j("cacheDurationSeconds", false);
        op8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = op8Var;
    }

    @Override // az4
    public final t36[] a() {
        t36 a2 = t5e.a(qn0.a);
        t36 a3 = t5e.a(us3.a);
        sx5 sx5Var = sx5.a;
        return new t36[]{a2, a3, t5e.a(sx5Var), t5e.a(sx5Var), t5e.a(so6.a)};
    }

    @Override // t36
    public final void b(k40 k40Var, Object obj) {
        qia qiaVar = (qia) obj;
        qiaVar.getClass();
        oha ohaVar = descriptor;
        k40 a2 = k40Var.a(ohaVar);
        a2.h(ohaVar, 0, qn0.a, qiaVar.a);
        a2.h(ohaVar, 1, us3.a, qiaVar.b);
        sx5 sx5Var = sx5.a;
        a2.h(ohaVar, 2, sx5Var, qiaVar.c);
        a2.h(ohaVar, 3, sx5Var, qiaVar.d);
        a2.h(ohaVar, 4, so6.a, qiaVar.e);
        a2.l(ohaVar);
    }

    @Override // t36
    public final Object c(yvf yvfVar) {
        oha ohaVar = descriptor;
        yvf a2 = yvfVar.a(ohaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(ohaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                bool = (Boolean) a2.j(ohaVar, 0, qn0.a, bool);
                i |= 1;
            } else if (b == 1) {
                d = (Double) a2.j(ohaVar, 1, us3.a, d);
                i |= 2;
            } else if (b == 2) {
                num = (Integer) a2.j(ohaVar, 2, sx5.a, num);
                i |= 4;
            } else if (b == 3) {
                num2 = (Integer) a2.j(ohaVar, 3, sx5.a, num2);
                i |= 8;
            } else {
                if (b != 4) {
                    throw new k36(b);
                }
                l = (Long) a2.j(ohaVar, 4, so6.a, l);
                i |= 16;
            }
        }
        a2.o(ohaVar);
        return new qia(i, bool, d, num, num2, l);
    }

    @Override // t36
    public final oha d() {
        return descriptor;
    }
}
