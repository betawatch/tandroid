// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class mq8 implements hv4 {
    public static final mq8 a;
    private static final bba descriptor;

    static {
        mq8 mq8Var = new mq8();
        a = mq8Var;
        wi8 wi8Var = new wi8("com.google.firebase.sessions.ProcessData", mq8Var, 2);
        wi8Var.j("pid", false);
        wi8Var.j("uuid", false);
        descriptor = wi8Var;
    }

    @Override // hv4
    public final iy5[] a() {
        return new iy5[]{js5.a, rfb.a};
    }

    @Override // iy5
    public final void b(c30 c30Var, Object obj) {
        oq8 oq8Var = (oq8) obj;
        oq8Var.getClass();
        bba bbaVar = descriptor;
        c30 a2 = c30Var.a(bbaVar);
        int i = oq8Var.a;
        a2.c(bbaVar, 0);
        a2.d(i);
        String str = oq8Var.b;
        str.getClass();
        a2.c(bbaVar, 1);
        a2.k(str);
        a2.l(bbaVar);
    }

    @Override // iy5
    public final Object c(vnf vnfVar) {
        bba bbaVar = descriptor;
        vnf a2 = vnfVar.a(bbaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(bbaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                i2 = a2.e(bbaVar, 0);
                i |= 1;
            } else {
                if (b != 1) {
                    throw new zx5(b);
                }
                str = a2.n(bbaVar, 1);
                i |= 2;
            }
        }
        a2.o(bbaVar);
        return new oq8(i, i2, str);
    }

    @Override // iy5
    public final bba d() {
        return descriptor;
    }
}
