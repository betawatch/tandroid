// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class l59 implements i45 {
    public static final l59 a;
    private static final fra descriptor;

    static {
        l59 l59Var = new l59();
        a = l59Var;
        vx8 vx8Var = new vx8("com.google.firebase.sessions.ProcessData", l59Var, 2);
        vx8Var.j("pid", false);
        vx8Var.j("uuid", false);
        descriptor = vx8Var;
    }

    @Override // i45
    public final ia6[] a() {
        return new ia6[]{f46.a, axb.a};
    }

    @Override // ia6
    public final void b(u50 u50Var, Object obj) {
        n59 n59Var = (n59) obj;
        n59Var.getClass();
        fra fraVar = descriptor;
        u50 a2 = u50Var.a(fraVar);
        int i = n59Var.a;
        a2.c(fraVar, 0);
        a2.d(i);
        String str = n59Var.b;
        str.getClass();
        a2.c(fraVar, 1);
        a2.k(str);
        a2.l(fraVar);
    }

    @Override // ia6
    public final Object c(u8g u8gVar) {
        fra fraVar = descriptor;
        u8g a2 = u8gVar.a(fraVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(fraVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                i2 = a2.f(fraVar, 0);
                i |= 1;
            } else {
                if (b != 1) {
                    throw new z96(b);
                }
                str = a2.n(fraVar, 1);
                i |= 2;
            }
        }
        a2.o(fraVar);
        return new n59(i, i2, str);
    }

    @Override // ia6
    public final fra d() {
        return descriptor;
    }
}
