// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ur8 implements cw4 {
    public static final ur8 a;
    private static final hca descriptor;

    static {
        ur8 ur8Var = new ur8();
        a = ur8Var;
        ek8 ek8Var = new ek8("com.google.firebase.sessions.ProcessData", ur8Var, 2);
        ek8Var.j("pid", false);
        ek8Var.j("uuid", false);
        descriptor = ek8Var;
    }

    @Override // cw4
    public final lz5[] a() {
        return new lz5[]{mt5.a, ygb.a};
    }

    @Override // lz5
    public final void b(c30 c30Var, Object obj) {
        wr8 wr8Var = (wr8) obj;
        wr8Var.getClass();
        hca hcaVar = descriptor;
        c30 a2 = c30Var.a(hcaVar);
        int i = wr8Var.a;
        a2.c(hcaVar, 0);
        a2.d(i);
        String str = wr8Var.b;
        str.getClass();
        a2.c(hcaVar, 1);
        a2.k(str);
        a2.l(hcaVar);
    }

    @Override // lz5
    public final Object c(npf npfVar) {
        hca hcaVar = descriptor;
        npf a2 = npfVar.a(hcaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(hcaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                i2 = a2.f(hcaVar, 0);
                i |= 1;
            } else {
                if (b != 1) {
                    throw new cz5(b);
                }
                str = a2.n(hcaVar, 1);
                i |= 2;
            }
        }
        a2.o(hcaVar);
        return new wr8(i, i2, str);
    }

    @Override // lz5
    public final hca d() {
        return descriptor;
    }
}
