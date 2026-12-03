// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class dfa implements ux4 {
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

    @Override // ux4
    public final e16[] a() {
        xib xibVar = xib.a;
        return new e16[]{xibVar, xibVar, fv5.a, am6.a};
    }

    @Override // e16
    public final void b(a40 a40Var, Object obj) {
        ffa ffaVar = (ffa) obj;
        ffaVar.getClass();
        bea beaVar = descriptor;
        a40 a2 = a40Var.a(beaVar);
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

    @Override // e16
    public final Object c(prf prfVar) {
        bea beaVar = descriptor;
        prf a2 = prfVar.a(beaVar);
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
                    throw new v06(b);
                }
                j = a2.h(beaVar, 3);
                i |= 8;
            }
        }
        a2.o(beaVar);
        return new ffa(i, str, str2, i2, j);
    }

    @Override // e16
    public final bea d() {
        return descriptor;
    }
}
