// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class cfa implements sx4 {
    public static final cfa a;
    private static final aea descriptor;

    static {
        cfa cfaVar = new cfa();
        a = cfaVar;
        zl8 zl8Var = new zl8("com.google.firebase.sessions.SessionDetails", cfaVar, 4);
        zl8Var.j("sessionId", false);
        zl8Var.j("firstSessionId", false);
        zl8Var.j("sessionIndex", false);
        zl8Var.j("sessionStartTimestampUs", false);
        descriptor = zl8Var;
    }

    @Override // sx4
    public final c16[] a() {
        wib wibVar = wib.a;
        return new c16[]{wibVar, wibVar, dv5.a, yl6.a};
    }

    @Override // c16
    public final void b(z30 z30Var, Object obj) {
        efa efaVar = (efa) obj;
        efaVar.getClass();
        aea aeaVar = descriptor;
        z30 a2 = z30Var.a(aeaVar);
        String str = efaVar.a;
        str.getClass();
        a2.c(aeaVar, 0);
        a2.k(str);
        String str2 = efaVar.b;
        str2.getClass();
        a2.c(aeaVar, 1);
        a2.k(str2);
        int i = efaVar.c;
        a2.c(aeaVar, 2);
        a2.d(i);
        a2.f(aeaVar, 3, efaVar.d);
        a2.l(aeaVar);
    }

    @Override // c16
    public final Object c(prf prfVar) {
        aea aeaVar = descriptor;
        prf a2 = prfVar.a(aeaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(aeaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                str = a2.n(aeaVar, 0);
                i |= 1;
            } else if (b == 1) {
                str2 = a2.n(aeaVar, 1);
                i |= 2;
            } else if (b == 2) {
                i2 = a2.f(aeaVar, 2);
                i |= 4;
            } else {
                if (b != 3) {
                    throw new t06(b);
                }
                j = a2.h(aeaVar, 3);
                i |= 8;
            }
        }
        a2.o(aeaVar);
        return new efa(i, str, str2, i2, j);
    }

    @Override // c16
    public final aea d() {
        return descriptor;
    }
}
