// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class owb implements zw4 {
    public static final owb a;
    private static final lda descriptor;

    static {
        owb owbVar = new owb();
        a = owbVar;
        jl8 jl8Var = new jl8("com.google.firebase.sessions.Time", owbVar, 3);
        jl8Var.j("ms", false);
        jl8Var.j("us", true);
        jl8Var.j("seconds", true);
        descriptor = jl8Var;
    }

    @Override // zw4
    public final j06[] a() {
        fl6 fl6Var = fl6.a;
        return new j06[]{fl6Var, fl6Var, fl6Var};
    }

    @Override // j06
    public final void b(m30 m30Var, Object obj) {
        qwb qwbVar = (qwb) obj;
        qwbVar.getClass();
        lda ldaVar = descriptor;
        m30 a2 = m30Var.a(ldaVar);
        long j = qwbVar.a;
        long j2 = qwbVar.c;
        long j3 = qwbVar.b;
        a2.f(ldaVar, 0, j);
        if (a2.p(ldaVar) || j3 != j * 1000) {
            a2.f(ldaVar, 1, j3);
        }
        if (a2.p(ldaVar) || j2 != j / 1000) {
            a2.f(ldaVar, 2, j2);
        }
        a2.l(ldaVar);
    }

    @Override // j06
    public final Object c(pqf pqfVar) {
        lda ldaVar = descriptor;
        pqf a2 = pqfVar.a(ldaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(ldaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                j = a2.h(ldaVar, 0);
                i |= 1;
            } else if (b == 1) {
                j2 = a2.h(ldaVar, 1);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new a06(b);
                }
                j3 = a2.h(ldaVar, 2);
                i |= 4;
            }
        }
        a2.o(ldaVar);
        return new qwb(i, j, j2, j3);
    }

    @Override // j06
    public final lda d() {
        return descriptor;
    }
}
