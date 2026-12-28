// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class sw8 implements c05 {
    public static final sw8 a;
    private static final uga descriptor;

    static {
        sw8 sw8Var = new sw8();
        a = sw8Var;
        gp8 gp8Var = new gp8("com.google.firebase.sessions.ProcessData", sw8Var, 2);
        gp8Var.j("pid", false);
        gp8Var.j("uuid", false);
        descriptor = gp8Var;
    }

    @Override // c05
    public final d46[] a() {
        return new d46[]{jy5.a, flb.a};
    }

    @Override // d46
    public final void b(d50 d50Var, Object obj) {
        uw8 uw8Var = (uw8) obj;
        uw8Var.getClass();
        uga ugaVar = descriptor;
        d50 a2 = d50Var.a(ugaVar);
        int i = uw8Var.a;
        a2.c(ugaVar, 0);
        a2.d(i);
        String str = uw8Var.b;
        str.getClass();
        a2.c(ugaVar, 1);
        a2.k(str);
        a2.l(ugaVar);
    }

    @Override // d46
    public final Object c(iii iiiVar) {
        uga ugaVar = descriptor;
        iii a2 = iiiVar.a(ugaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int c = a2.c(ugaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                i2 = a2.e(ugaVar, 0);
                i |= 1;
            } else {
                if (c != 1) {
                    throw new u36(c);
                }
                str = a2.n(ugaVar, 1);
                i |= 2;
            }
        }
        a2.o(ugaVar);
        return new uw8(i, i2, str);
    }

    @Override // d46
    public final uga d() {
        return descriptor;
    }
}
