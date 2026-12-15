// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ria implements dz4 {
    public static final ria a;
    private static final rha descriptor;

    static {
        ria riaVar = new ria();
        a = riaVar;
        rp8 rp8Var = new rp8("com.google.firebase.sessions.settings.SessionConfigs", riaVar, 5);
        rp8Var.j("sessionsEnabled", false);
        rp8Var.j("sessionSamplingRate", false);
        rp8Var.j("sessionTimeoutSeconds", false);
        rp8Var.j("cacheDurationSeconds", false);
        rp8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = rp8Var;
    }

    @Override // dz4
    public final w36[] a() {
        w36 a2 = x5e.a(qn0.a);
        w36 a3 = x5e.a(vs3.a);
        vx5 vx5Var = vx5.a;
        return new w36[]{a2, a3, x5e.a(vx5Var), x5e.a(vx5Var), x5e.a(vo6.a)};
    }

    @Override // w36
    public final void b(k40 k40Var, Object obj) {
        tia tiaVar = (tia) obj;
        tiaVar.getClass();
        rha rhaVar = descriptor;
        k40 a2 = k40Var.a(rhaVar);
        a2.h(rhaVar, 0, qn0.a, tiaVar.a);
        a2.h(rhaVar, 1, vs3.a, tiaVar.b);
        vx5 vx5Var = vx5.a;
        a2.h(rhaVar, 2, vx5Var, tiaVar.c);
        a2.h(rhaVar, 3, vx5Var, tiaVar.d);
        a2.h(rhaVar, 4, vo6.a, tiaVar.e);
        a2.l(rhaVar);
    }

    @Override // w36
    public final Object c(cwf cwfVar) {
        rha rhaVar = descriptor;
        cwf a2 = cwfVar.a(rhaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(rhaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                bool = (Boolean) a2.j(rhaVar, 0, qn0.a, bool);
                i |= 1;
            } else if (b == 1) {
                d = (Double) a2.j(rhaVar, 1, vs3.a, d);
                i |= 2;
            } else if (b == 2) {
                num = (Integer) a2.j(rhaVar, 2, vx5.a, num);
                i |= 4;
            } else if (b == 3) {
                num2 = (Integer) a2.j(rhaVar, 3, vx5.a, num2);
                i |= 8;
            } else {
                if (b != 4) {
                    throw new n36(b);
                }
                l = (Long) a2.j(rhaVar, 4, vo6.a, l);
                i |= 16;
            }
        }
        a2.o(rhaVar);
        return new tia(i, bool, d, num, num2, l);
    }

    @Override // w36
    public final rha d() {
        return descriptor;
    }
}
