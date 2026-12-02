// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class jxb implements tx4 {
    public static final jxb a;
    private static final bea descriptor;

    static {
        jxb jxbVar = new jxb();
        a = jxbVar;
        am8 am8Var = new am8("com.google.firebase.sessions.Time", jxbVar, 3);
        am8Var.j("ms", false);
        am8Var.j("us", true);
        am8Var.j("seconds", true);
        descriptor = am8Var;
    }

    @Override // tx4
    public final d16[] a() {
        zl6 zl6Var = zl6.a;
        return new d16[]{zl6Var, zl6Var, zl6Var};
    }

    @Override // d16
    public final void b(z30 z30Var, Object obj) {
        lxb lxbVar = (lxb) obj;
        lxbVar.getClass();
        bea beaVar = descriptor;
        z30 a2 = z30Var.a(beaVar);
        long j = lxbVar.a;
        long j2 = lxbVar.c;
        long j3 = lxbVar.b;
        a2.f(beaVar, 0, j);
        if (a2.p(beaVar) || j3 != j * 1000) {
            a2.f(beaVar, 1, j3);
        }
        if (a2.p(beaVar) || j2 != j / 1000) {
            a2.f(beaVar, 2, j2);
        }
        a2.l(beaVar);
    }

    @Override // d16
    public final Object c(qrf qrfVar) {
        bea beaVar = descriptor;
        qrf a2 = qrfVar.a(beaVar);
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
                    throw new u06(b);
                }
                j3 = a2.h(beaVar, 2);
                i |= 4;
            }
        }
        a2.o(beaVar);
        return new lxb(i, j, j2, j3);
    }

    @Override // d16
    public final bea d() {
        return descriptor;
    }
}
