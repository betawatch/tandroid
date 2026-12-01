// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class qwb implements yw4 {
    public static final qwb a;
    private static final mda descriptor;

    static {
        qwb qwbVar = new qwb();
        a = qwbVar;
        kl8 kl8Var = new kl8("com.google.firebase.sessions.Time", qwbVar, 3);
        kl8Var.j("ms", false);
        kl8Var.j("us", true);
        kl8Var.j("seconds", true);
        descriptor = kl8Var;
    }

    @Override // yw4
    public final i06[] a() {
        el6 el6Var = el6.a;
        return new i06[]{el6Var, el6Var, el6Var};
    }

    @Override // i06
    public final void b(m30 m30Var, Object obj) {
        swb swbVar = (swb) obj;
        swbVar.getClass();
        mda mdaVar = descriptor;
        m30 a2 = m30Var.a(mdaVar);
        long j = swbVar.a;
        long j2 = swbVar.c;
        long j3 = swbVar.b;
        a2.f(mdaVar, 0, j);
        if (a2.p(mdaVar) || j3 != j * 1000) {
            a2.f(mdaVar, 1, j3);
        }
        if (a2.p(mdaVar) || j2 != j / 1000) {
            a2.f(mdaVar, 2, j2);
        }
        a2.l(mdaVar);
    }

    @Override // i06
    public final Object c(qqf qqfVar) {
        mda mdaVar = descriptor;
        qqf a2 = qqfVar.a(mdaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(mdaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                j = a2.h(mdaVar, 0);
                i |= 1;
            } else if (b == 1) {
                j2 = a2.h(mdaVar, 1);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new zz5(b);
                }
                j3 = a2.h(mdaVar, 2);
                i |= 4;
            }
        }
        a2.o(mdaVar);
        return new swb(i, j, j2, j3);
    }

    @Override // i06
    public final mda d() {
        return descriptor;
    }
}
