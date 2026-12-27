// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class g59 implements d45 {
    public static final g59 a;
    private static final xqa descriptor;

    static {
        g59 g59Var = new g59();
        a = g59Var;
        qx8 qx8Var = new qx8("com.google.firebase.sessions.ProcessData", g59Var, 2);
        qx8Var.j("pid", false);
        qx8Var.j("uuid", false);
        descriptor = qx8Var;
    }

    @Override // d45
    public final aa6[] a() {
        return new aa6[]{x36.a, twb.a};
    }

    @Override // aa6
    public final void b(s50 s50Var, Object obj) {
        i59 i59Var = (i59) obj;
        i59Var.getClass();
        xqa xqaVar = descriptor;
        s50 a2 = s50Var.a(xqaVar);
        int i = i59Var.a;
        a2.c(xqaVar, 0);
        a2.d(i);
        String str = i59Var.b;
        str.getClass();
        a2.c(xqaVar, 1);
        a2.k(str);
        a2.l(xqaVar);
    }

    @Override // aa6
    public final Object c(bsh bshVar) {
        xqa xqaVar = descriptor;
        bsh b = bshVar.b(xqaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int c = b.c(xqaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                i2 = b.e(xqaVar, 0);
                i |= 1;
            } else {
                if (c != 1) {
                    throw new r96(c);
                }
                str = b.n(xqaVar, 1);
                i |= 2;
            }
        }
        b.o(xqaVar);
        return new i59(i, i2, str);
    }

    @Override // aa6
    public final xqa d() {
        return descriptor;
    }
}
