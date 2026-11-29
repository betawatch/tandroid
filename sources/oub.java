// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class oub implements cw4 {
    public static final oub a;
    private static final hba descriptor;

    static {
        oub oubVar = new oub();
        a = oubVar;
        gj8 gj8Var = new gj8("com.google.firebase.sessions.Time", oubVar, 3);
        gj8Var.j("ms", false);
        gj8Var.j("us", true);
        gj8Var.j("seconds", true);
        descriptor = gj8Var;
    }

    @Override // cw4
    public final dz5[] a() {
        yj6 yj6Var = yj6.a;
        return new dz5[]{yj6Var, yj6Var, yj6Var};
    }

    @Override // dz5
    public final void b(c40 c40Var, Object obj) {
        qub qubVar = (qub) obj;
        qubVar.getClass();
        hba hbaVar = descriptor;
        c40 a2 = c40Var.a(hbaVar);
        long j = qubVar.a;
        long j2 = qubVar.c;
        long j3 = qubVar.b;
        a2.f(hbaVar, 0, j);
        if (a2.p(hbaVar) || j3 != j * 1000) {
            a2.f(hbaVar, 1, j3);
        }
        if (a2.p(hbaVar) || j2 != j / 1000) {
            a2.f(hbaVar, 2, j2);
        }
        a2.l(hbaVar);
    }

    @Override // dz5
    public final Object c(hof hofVar) {
        hba hbaVar = descriptor;
        hof a2 = hofVar.a(hbaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(hbaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                j = a2.h(hbaVar, 0);
                i |= 1;
            } else if (b == 1) {
                j2 = a2.h(hbaVar, 1);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new uy5(b);
                }
                j3 = a2.h(hbaVar, 2);
                i |= 4;
            }
        }
        a2.o(hbaVar);
        return new qub(i, j, j2, j3);
    }

    @Override // dz5
    public final hba d() {
        return descriptor;
    }
}
