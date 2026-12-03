// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class ixb implements ux4 {
    public static final ixb a;
    private static final bea descriptor;

    static {
        ixb ixbVar = new ixb();
        a = ixbVar;
        am8 am8Var = new am8("com.google.firebase.sessions.Time", ixbVar, 3);
        am8Var.j("ms", false);
        am8Var.j("us", true);
        am8Var.j("seconds", true);
        descriptor = am8Var;
    }

    @Override // ux4
    public final e16[] a() {
        am6 am6Var = am6.a;
        return new e16[]{am6Var, am6Var, am6Var};
    }

    @Override // e16
    public final void b(a40 a40Var, Object obj) {
        kxb kxbVar = (kxb) obj;
        kxbVar.getClass();
        bea beaVar = descriptor;
        a40 a2 = a40Var.a(beaVar);
        long j = kxbVar.a;
        long j2 = kxbVar.c;
        long j3 = kxbVar.b;
        a2.f(beaVar, 0, j);
        if (a2.p(beaVar) || j3 != j * 1000) {
            a2.f(beaVar, 1, j3);
        }
        if (a2.p(beaVar) || j2 != j / 1000) {
            a2.f(beaVar, 2, j2);
        }
        a2.l(beaVar);
    }

    @Override // e16
    public final Object c(prf prfVar) {
        bea beaVar = descriptor;
        prf a2 = prfVar.a(beaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(beaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                j = a2.h(beaVar, 0);
                i |= 1;
            } else if (b == 1) {
                j2 = a2.h(beaVar, 1);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new v06(b);
                }
                j3 = a2.h(beaVar, 2);
                i |= 4;
            }
        }
        a2.o(beaVar);
        return new kxb(i, j, j2, j3);
    }

    @Override // e16
    public final bea d() {
        return descriptor;
    }
}
