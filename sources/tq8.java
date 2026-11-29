// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class tq8 implements cw4 {
    public static final tq8 a;
    private static final hba descriptor;

    static {
        tq8 tq8Var = new tq8();
        a = tq8Var;
        gj8 gj8Var = new gj8("com.google.firebase.sessions.ProcessData", tq8Var, 2);
        gj8Var.j("pid", false);
        gj8Var.j("uuid", false);
        descriptor = gj8Var;
    }

    @Override // cw4
    public final dz5[] a() {
        return new dz5[]{et5.a, bgb.a};
    }

    @Override // dz5
    public final void b(c40 c40Var, Object obj) {
        vq8 vq8Var = (vq8) obj;
        vq8Var.getClass();
        hba hbaVar = descriptor;
        c40 a2 = c40Var.a(hbaVar);
        int i = vq8Var.a;
        a2.c(hbaVar, 0);
        a2.d(i);
        String str = vq8Var.b;
        str.getClass();
        a2.c(hbaVar, 1);
        a2.k(str);
        a2.l(hbaVar);
    }

    @Override // dz5
    public final Object c(hof hofVar) {
        hba hbaVar = descriptor;
        hof a2 = hofVar.a(hbaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(hbaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                i2 = a2.e(hbaVar, 0);
                i |= 1;
            } else {
                if (b != 1) {
                    throw new uy5(b);
                }
                str = a2.n(hbaVar, 1);
                i |= 2;
            }
        }
        a2.o(hbaVar);
        return new vq8(i, i2, str);
    }

    @Override // dz5
    public final hba d() {
        return descriptor;
    }
}
