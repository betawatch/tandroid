// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class oea implements yw4 {
    public static final oea a;
    private static final mda descriptor;

    static {
        oea oeaVar = new oea();
        a = oeaVar;
        kl8 kl8Var = new kl8("com.google.firebase.sessions.SessionDetails", oeaVar, 4);
        kl8Var.j("sessionId", false);
        kl8Var.j("firstSessionId", false);
        kl8Var.j("sessionIndex", false);
        kl8Var.j("sessionStartTimestampUs", false);
        descriptor = kl8Var;
    }

    @Override // yw4
    public final i06[] a() {
        eib eibVar = eib.a;
        return new i06[]{eibVar, eibVar, ju5.a, el6.a};
    }

    @Override // i06
    public final void b(m30 m30Var, Object obj) {
        qea qeaVar = (qea) obj;
        qeaVar.getClass();
        mda mdaVar = descriptor;
        m30 a2 = m30Var.a(mdaVar);
        String str = qeaVar.a;
        str.getClass();
        a2.c(mdaVar, 0);
        a2.k(str);
        String str2 = qeaVar.b;
        str2.getClass();
        a2.c(mdaVar, 1);
        a2.k(str2);
        int i = qeaVar.c;
        a2.c(mdaVar, 2);
        a2.d(i);
        a2.f(mdaVar, 3, qeaVar.d);
        a2.l(mdaVar);
    }

    @Override // i06
    public final Object c(qqf qqfVar) {
        mda mdaVar = descriptor;
        qqf a2 = qqfVar.a(mdaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(mdaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                str = a2.n(mdaVar, 0);
                i |= 1;
            } else if (b == 1) {
                str2 = a2.n(mdaVar, 1);
                i |= 2;
            } else if (b == 2) {
                i2 = a2.f(mdaVar, 2);
                i |= 4;
            } else {
                if (b != 3) {
                    throw new zz5(b);
                }
                j = a2.h(mdaVar, 3);
                i |= 8;
            }
        }
        a2.o(mdaVar);
        return new qea(i, str, str2, i2, j);
    }

    @Override // i06
    public final mda d() {
        return descriptor;
    }
}
