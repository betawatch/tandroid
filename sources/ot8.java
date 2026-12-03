// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class ot8 implements ux4 {
    public static final ot8 a;
    private static final bea descriptor;

    static {
        ot8 ot8Var = new ot8();
        a = ot8Var;
        am8 am8Var = new am8("com.google.firebase.sessions.ProcessData", ot8Var, 2);
        am8Var.j("pid", false);
        am8Var.j("uuid", false);
        descriptor = am8Var;
    }

    @Override // ux4
    public final e16[] a() {
        return new e16[]{fv5.a, xib.a};
    }

    @Override // e16
    public final void b(a40 a40Var, Object obj) {
        qt8 qt8Var = (qt8) obj;
        qt8Var.getClass();
        bea beaVar = descriptor;
        a40 a2 = a40Var.a(beaVar);
        int i = qt8Var.a;
        a2.c(beaVar, 0);
        a2.d(i);
        String str = qt8Var.b;
        str.getClass();
        a2.c(beaVar, 1);
        a2.k(str);
        a2.l(beaVar);
    }

    @Override // e16
    public final Object c(prf prfVar) {
        bea beaVar = descriptor;
        prf a2 = prfVar.a(beaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(beaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                i2 = a2.f(beaVar, 0);
                i |= 1;
            } else {
                if (b != 1) {
                    throw new v06(b);
                }
                str = a2.n(beaVar, 1);
                i |= 2;
            }
        }
        a2.o(beaVar);
        return new qt8(i, i2, str);
    }

    @Override // e16
    public final bea d() {
        return descriptor;
    }
}
