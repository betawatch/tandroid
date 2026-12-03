// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ixb implements sx4 {
    public static final ixb a;
    private static final aea descriptor;

    static {
        ixb ixbVar = new ixb();
        a = ixbVar;
        zl8 zl8Var = new zl8("com.google.firebase.sessions.Time", ixbVar, 3);
        zl8Var.j("ms", false);
        zl8Var.j("us", true);
        zl8Var.j("seconds", true);
        descriptor = zl8Var;
    }

    @Override // sx4
    public final c16[] a() {
        yl6 yl6Var = yl6.a;
        return new c16[]{yl6Var, yl6Var, yl6Var};
    }

    @Override // c16
    public final void b(z30 z30Var, Object obj) {
        kxb kxbVar = (kxb) obj;
        kxbVar.getClass();
        aea aeaVar = descriptor;
        z30 a2 = z30Var.a(aeaVar);
        long j = kxbVar.a;
        long j2 = kxbVar.c;
        long j3 = kxbVar.b;
        a2.f(aeaVar, 0, j);
        if (a2.p(aeaVar) || j3 != j * 1000) {
            a2.f(aeaVar, 1, j3);
        }
        if (a2.p(aeaVar) || j2 != j / 1000) {
            a2.f(aeaVar, 2, j2);
        }
        a2.l(aeaVar);
    }

    @Override // c16
    public final Object c(prf prfVar) {
        aea aeaVar = descriptor;
        prf a2 = prfVar.a(aeaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(aeaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                j = a2.h(aeaVar, 0);
                i |= 1;
            } else if (b == 1) {
                j2 = a2.h(aeaVar, 1);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new t06(b);
                }
                j3 = a2.h(aeaVar, 2);
                i |= 4;
            }
        }
        a2.o(aeaVar);
        return new kxb(i, j, j2, j3);
    }

    @Override // c16
    public final aea d() {
        return descriptor;
    }
}
