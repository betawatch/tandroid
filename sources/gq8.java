// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class gq8 implements tv4 {
    public static final gq8 a;
    private static final u7a descriptor;

    static {
        gq8 gq8Var = new gq8();
        a = gq8Var;
        kj8 kj8Var = new kj8("com.google.firebase.sessions.ProcessData", gq8Var, 2);
        kj8Var.j("pid", false);
        kj8Var.j("uuid", false);
        descriptor = kj8Var;
    }

    @Override // tv4
    public final ry5[] a() {
        return new ry5[]{bt5.a, nab.a};
    }

    @Override // ry5
    public final void b(x40 x40Var, Object obj) {
        iq8 iq8Var = (iq8) obj;
        iq8Var.getClass();
        u7a u7aVar = descriptor;
        x40 a2 = x40Var.a(u7aVar);
        int i = iq8Var.a;
        a2.c(u7aVar, 0);
        a2.d(i);
        String str = iq8Var.b;
        str.getClass();
        a2.c(u7aVar, 1);
        a2.k(str);
        a2.l(u7aVar);
    }

    @Override // ry5
    public final Object c(gti gtiVar) {
        u7a u7aVar = descriptor;
        gti a2 = gtiVar.a(u7aVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(u7aVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                i2 = a2.e(u7aVar, 0);
                i |= 1;
            } else {
                if (b != 1) {
                    throw new iy5(b);
                }
                str = a2.n(u7aVar, 1);
                i |= 2;
            }
        }
        a2.o(u7aVar);
        return new iq8(i, i2, str);
    }

    @Override // ry5
    public final u7a d() {
        return descriptor;
    }
}
