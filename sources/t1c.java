// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class t1c implements az4 {
    public static final t1c a;
    private static final oha descriptor;

    static {
        t1c t1cVar = new t1c();
        a = t1cVar;
        op8 op8Var = new op8("com.google.firebase.sessions.Time", t1cVar, 3);
        op8Var.j("ms", false);
        op8Var.j("us", true);
        op8Var.j("seconds", true);
        descriptor = op8Var;
    }

    @Override // az4
    public final t36[] a() {
        so6 so6Var = so6.a;
        return new t36[]{so6Var, so6Var, so6Var};
    }

    @Override // t36
    public final void b(k40 k40Var, Object obj) {
        v1c v1cVar = (v1c) obj;
        v1cVar.getClass();
        oha ohaVar = descriptor;
        k40 a2 = k40Var.a(ohaVar);
        long j = v1cVar.a;
        long j2 = v1cVar.c;
        long j3 = v1cVar.b;
        a2.f(ohaVar, 0, j);
        if (a2.p(ohaVar) || j3 != j * 1000) {
            a2.f(ohaVar, 1, j3);
        }
        if (a2.p(ohaVar) || j2 != j / 1000) {
            a2.f(ohaVar, 2, j2);
        }
        a2.l(ohaVar);
    }

    @Override // t36
    public final Object c(yvf yvfVar) {
        oha ohaVar = descriptor;
        yvf a2 = yvfVar.a(ohaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(ohaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                j = a2.h(ohaVar, 0);
                i |= 1;
            } else if (b == 1) {
                j2 = a2.h(ohaVar, 1);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new k36(b);
                }
                j3 = a2.h(ohaVar, 2);
                i |= 4;
            }
        }
        a2.o(ohaVar);
        return new v1c(i, j, j2, j3);
    }

    @Override // t36
    public final oha d() {
        return descriptor;
    }
}
