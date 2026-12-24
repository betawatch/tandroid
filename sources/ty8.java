// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class ty8 implements hz4 {
    public static final ty8 a;
    private static final nja descriptor;

    static {
        ty8 ty8Var = new ty8();
        a = ty8Var;
        hr8 hr8Var = new hr8("com.google.firebase.sessions.ProcessData", ty8Var, 2);
        hr8Var.j("pid", false);
        hr8Var.j("uuid", false);
        descriptor = hr8Var;
    }

    @Override // hz4
    public final h46[] a() {
        return new h46[]{gy5.a, gpb.a};
    }

    @Override // h46
    public final void b(k40 k40Var, Object obj) {
        vy8 vy8Var = (vy8) obj;
        vy8Var.getClass();
        nja njaVar = descriptor;
        k40 a2 = k40Var.a(njaVar);
        int i = vy8Var.a;
        a2.c(njaVar, 0);
        a2.d(i);
        String str = vy8Var.b;
        str.getClass();
        a2.c(njaVar, 1);
        a2.k(str);
        a2.l(njaVar);
    }

    @Override // h46
    public final Object c(kzf kzfVar) {
        nja njaVar = descriptor;
        kzf b = kzfVar.b(njaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int c = b.c(njaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                i2 = b.f(njaVar, 0);
                i |= 1;
            } else {
                if (c != 1) {
                    throw new y36(c);
                }
                str = b.n(njaVar, 1);
                i |= 2;
            }
        }
        b.o(njaVar);
        return new vy8(i, i2, str);
    }

    @Override // h46
    public final nja d() {
        return descriptor;
    }
}
