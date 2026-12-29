// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class jja implements d05 {
    public static final jja a;
    private static final oia descriptor;

    static {
        jja jjaVar = new jja();
        a = jjaVar;
        yq8 yq8Var = new yq8("com.google.firebase.sessions.settings.SessionConfigs", jjaVar, 5);
        yq8Var.j("sessionsEnabled", false);
        yq8Var.j("sessionSamplingRate", false);
        yq8Var.j("sessionTimeoutSeconds", false);
        yq8Var.j("cacheDurationSeconds", false);
        yq8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = yq8Var;
    }

    @Override // d05
    public final e46[] a() {
        e46 a2 = vwg.a(ho0.a);
        e46 a3 = vwg.a(lt3.a);
        ky5 ky5Var = ky5.a;
        return new e46[]{a2, a3, vwg.a(ky5Var), vwg.a(ky5Var), vwg.a(rp6.a)};
    }

    @Override // e46
    public final void b(d50 d50Var, Object obj) {
        lja ljaVar = (lja) obj;
        ljaVar.getClass();
        oia oiaVar = descriptor;
        d50 a2 = d50Var.a(oiaVar);
        a2.h(oiaVar, 0, ho0.a, ljaVar.a);
        a2.h(oiaVar, 1, lt3.a, ljaVar.b);
        ky5 ky5Var = ky5.a;
        a2.h(oiaVar, 2, ky5Var, ljaVar.c);
        a2.h(oiaVar, 3, ky5Var, ljaVar.d);
        a2.h(oiaVar, 4, rp6.a, ljaVar.e);
        a2.l(oiaVar);
    }

    @Override // e46
    public final Object c(cmi cmiVar) {
        oia oiaVar = descriptor;
        cmi a2 = cmiVar.a(oiaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int c = a2.c(oiaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                bool = (Boolean) a2.j(oiaVar, 0, ho0.a, bool);
                i |= 1;
            } else if (c == 1) {
                d = (Double) a2.j(oiaVar, 1, lt3.a, d);
                i |= 2;
            } else if (c == 2) {
                num = (Integer) a2.j(oiaVar, 2, ky5.a, num);
                i |= 4;
            } else if (c == 3) {
                num2 = (Integer) a2.j(oiaVar, 3, ky5.a, num2);
                i |= 8;
            } else {
                if (c != 4) {
                    throw new v36(c);
                }
                l = (Long) a2.j(oiaVar, 4, rp6.a, l);
                i |= 16;
            }
        }
        a2.o(oiaVar);
        return new lja(i, bool, d, num, num2, l);
    }

    @Override // e46
    public final oia d() {
        return descriptor;
    }
}
