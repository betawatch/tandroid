// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class bx8 implements az4 {
    public static final bx8 a;
    private static final oha descriptor;

    static {
        bx8 bx8Var = new bx8();
        a = bx8Var;
        op8 op8Var = new op8("com.google.firebase.sessions.ProcessData", bx8Var, 2);
        op8Var.j("pid", false);
        op8Var.j("uuid", false);
        descriptor = op8Var;
    }

    @Override // az4
    public final t36[] a() {
        return new t36[]{sx5.a, cnb.a};
    }

    @Override // t36
    public final void b(k40 k40Var, Object obj) {
        dx8 dx8Var = (dx8) obj;
        dx8Var.getClass();
        oha ohaVar = descriptor;
        k40 a2 = k40Var.a(ohaVar);
        int i = dx8Var.a;
        a2.c(ohaVar, 0);
        a2.d(i);
        String str = dx8Var.b;
        str.getClass();
        a2.c(ohaVar, 1);
        a2.k(str);
        a2.l(ohaVar);
    }

    @Override // t36
    public final Object c(yvf yvfVar) {
        oha ohaVar = descriptor;
        yvf a2 = yvfVar.a(ohaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(ohaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                i2 = a2.f(ohaVar, 0);
                i |= 1;
            } else {
                if (b != 1) {
                    throw new k36(b);
                }
                str = a2.n(ohaVar, 1);
                i |= 2;
            }
        }
        a2.o(ohaVar);
        return new dx8(i, i2, str);
    }

    @Override // t36
    public final oha d() {
        return descriptor;
    }
}
