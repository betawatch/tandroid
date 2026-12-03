// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class dfa implements tx4 {
    public static final dfa a;
    private static final bea descriptor;

    static {
        dfa dfaVar = new dfa();
        a = dfaVar;
        am8 am8Var = new am8("com.google.firebase.sessions.SessionDetails", dfaVar, 4);
        am8Var.j("sessionId", false);
        am8Var.j("firstSessionId", false);
        am8Var.j("sessionIndex", false);
        am8Var.j("sessionStartTimestampUs", false);
        descriptor = am8Var;
    }

    @Override // tx4
    public final d16[] a() {
        xib xibVar = xib.a;
        return new d16[]{xibVar, xibVar, ev5.a, zl6.a};
    }

    @Override // d16
    public final void b(z30 z30Var, Object obj) {
        ffa ffaVar = (ffa) obj;
        ffaVar.getClass();
        bea beaVar = descriptor;
        z30 a2 = z30Var.a(beaVar);
        String str = ffaVar.a;
        str.getClass();
        a2.c(beaVar, 0);
        a2.k(str);
        String str2 = ffaVar.b;
        str2.getClass();
        a2.c(beaVar, 1);
        a2.k(str2);
        int i = ffaVar.c;
        a2.c(beaVar, 2);
        a2.d(i);
        a2.f(beaVar, 3, ffaVar.d);
        a2.l(beaVar);
    }

    @Override // d16
    public final Object c(qrf qrfVar) {
        bea beaVar = descriptor;
        qrf a2 = qrfVar.a(beaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(beaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                str = a2.n(beaVar, 0);
                i |= 1;
            } else if (b == 1) {
                str2 = a2.n(beaVar, 1);
                i |= 2;
            } else if (b == 2) {
                i2 = a2.f(beaVar, 2);
                i |= 4;
            } else {
                if (b != 3) {
                    throw new u06(b);
                }
                j = a2.h(beaVar, 3);
                i |= 8;
            }
        }
        a2.o(beaVar);
        return new ffa(i, str, str2, i2, j);
    }

    @Override // d16
    public final bea d() {
        return descriptor;
    }
}
