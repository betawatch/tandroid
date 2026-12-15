// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class pia implements bz4 {
    public static final pia a;
    private static final pha descriptor;

    static {
        pia piaVar = new pia();
        a = piaVar;
        pp8 pp8Var = new pp8("com.google.firebase.sessions.settings.SessionConfigs", piaVar, 5);
        pp8Var.j("sessionsEnabled", false);
        pp8Var.j("sessionSamplingRate", false);
        pp8Var.j("sessionTimeoutSeconds", false);
        pp8Var.j("cacheDurationSeconds", false);
        pp8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = pp8Var;
    }

    @Override // bz4
    public final u36[] a() {
        u36 a2 = v5e.a(qn0.a);
        u36 a3 = v5e.a(vs3.a);
        tx5 tx5Var = tx5.a;
        return new u36[]{a2, a3, v5e.a(tx5Var), v5e.a(tx5Var), v5e.a(to6.a)};
    }

    @Override // u36
    public final void b(k40 k40Var, Object obj) {
        ria riaVar = (ria) obj;
        riaVar.getClass();
        pha phaVar = descriptor;
        k40 a2 = k40Var.a(phaVar);
        a2.h(phaVar, 0, qn0.a, riaVar.a);
        a2.h(phaVar, 1, vs3.a, riaVar.b);
        tx5 tx5Var = tx5.a;
        a2.h(phaVar, 2, tx5Var, riaVar.c);
        a2.h(phaVar, 3, tx5Var, riaVar.d);
        a2.h(phaVar, 4, to6.a, riaVar.e);
        a2.l(phaVar);
    }

    @Override // u36
    public final Object c(awf awfVar) {
        pha phaVar = descriptor;
        awf a2 = awfVar.a(phaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(phaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                bool = (Boolean) a2.j(phaVar, 0, qn0.a, bool);
                i |= 1;
            } else if (b == 1) {
                d = (Double) a2.j(phaVar, 1, vs3.a, d);
                i |= 2;
            } else if (b == 2) {
                num = (Integer) a2.j(phaVar, 2, tx5.a, num);
                i |= 4;
            } else if (b == 3) {
                num2 = (Integer) a2.j(phaVar, 3, tx5.a, num2);
                i |= 8;
            } else {
                if (b != 4) {
                    throw new l36(b);
                }
                l = (Long) a2.j(phaVar, 4, to6.a, l);
                i |= 16;
            }
        }
        a2.o(phaVar);
        return new ria(i, bool, d, num, num2, l);
    }

    @Override // u36
    public final pha d() {
        return descriptor;
    }
}
