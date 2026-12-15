// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ex8 implements dz4 {
    public static final ex8 a;
    private static final rha descriptor;

    static {
        ex8 ex8Var = new ex8();
        a = ex8Var;
        rp8 rp8Var = new rp8("com.google.firebase.sessions.ProcessData", ex8Var, 2);
        rp8Var.j("pid", false);
        rp8Var.j("uuid", false);
        descriptor = rp8Var;
    }

    @Override // dz4
    public final w36[] a() {
        return new w36[]{vx5.a, hnb.a};
    }

    @Override // w36
    public final void b(k40 k40Var, Object obj) {
        gx8 gx8Var = (gx8) obj;
        gx8Var.getClass();
        rha rhaVar = descriptor;
        k40 a2 = k40Var.a(rhaVar);
        int i = gx8Var.a;
        a2.c(rhaVar, 0);
        a2.d(i);
        String str = gx8Var.b;
        str.getClass();
        a2.c(rhaVar, 1);
        a2.k(str);
        a2.l(rhaVar);
    }

    @Override // w36
    public final Object c(cwf cwfVar) {
        rha rhaVar = descriptor;
        cwf a2 = cwfVar.a(rhaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(rhaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                i2 = a2.f(rhaVar, 0);
                i |= 1;
            } else {
                if (b != 1) {
                    throw new n36(b);
                }
                str = a2.n(rhaVar, 1);
                i |= 2;
            }
        }
        a2.o(rhaVar);
        return new gx8(i, i2, str);
    }

    @Override // w36
    public final rha d() {
        return descriptor;
    }
}
