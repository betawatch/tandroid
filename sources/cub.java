// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class cub implements hv4 {
    public static final cub a;
    private static final bba descriptor;

    static {
        cub cubVar = new cub();
        a = cubVar;
        wi8 wi8Var = new wi8("com.google.firebase.sessions.Time", cubVar, 3);
        wi8Var.j("ms", false);
        wi8Var.j("us", true);
        wi8Var.j("seconds", true);
        descriptor = wi8Var;
    }

    @Override // hv4
    public final iy5[] a() {
        dj6 dj6Var = dj6.a;
        return new iy5[]{dj6Var, dj6Var, dj6Var};
    }

    @Override // iy5
    public final void b(c30 c30Var, Object obj) {
        eub eubVar = (eub) obj;
        eubVar.getClass();
        bba bbaVar = descriptor;
        c30 a2 = c30Var.a(bbaVar);
        long j = eubVar.a;
        long j2 = eubVar.c;
        long j3 = eubVar.b;
        a2.f(bbaVar, 0, j);
        if (a2.p(bbaVar) || j3 != j * 1000) {
            a2.f(bbaVar, 1, j3);
        }
        if (a2.p(bbaVar) || j2 != j / 1000) {
            a2.f(bbaVar, 2, j2);
        }
        a2.l(bbaVar);
    }

    @Override // iy5
    public final Object c(vnf vnfVar) {
        bba bbaVar = descriptor;
        vnf a2 = vnfVar.a(bbaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(bbaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                j = a2.h(bbaVar, 0);
                i |= 1;
            } else if (b == 1) {
                j2 = a2.h(bbaVar, 1);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new zx5(b);
                }
                j3 = a2.h(bbaVar, 2);
                i |= 4;
            }
        }
        a2.o(bbaVar);
        return new eub(i, j, j2, j3);
    }

    @Override // iy5
    public final bba d() {
        return descriptor;
    }
}
