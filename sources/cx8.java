// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class cx8 implements bz4 {
    public static final cx8 a;
    private static final pha descriptor;

    static {
        cx8 cx8Var = new cx8();
        a = cx8Var;
        pp8 pp8Var = new pp8("com.google.firebase.sessions.ProcessData", cx8Var, 2);
        pp8Var.j("pid", false);
        pp8Var.j("uuid", false);
        descriptor = pp8Var;
    }

    @Override // bz4
    public final u36[] a() {
        return new u36[]{tx5.a, fnb.a};
    }

    @Override // u36
    public final void b(k40 k40Var, Object obj) {
        ex8 ex8Var = (ex8) obj;
        ex8Var.getClass();
        pha phaVar = descriptor;
        k40 a2 = k40Var.a(phaVar);
        int i = ex8Var.a;
        a2.c(phaVar, 0);
        a2.d(i);
        String str = ex8Var.b;
        str.getClass();
        a2.c(phaVar, 1);
        a2.k(str);
        a2.l(phaVar);
    }

    @Override // u36
    public final Object c(awf awfVar) {
        pha phaVar = descriptor;
        awf a2 = awfVar.a(phaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(phaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                i2 = a2.f(phaVar, 0);
                i |= 1;
            } else {
                if (b != 1) {
                    throw new l36(b);
                }
                str = a2.n(phaVar, 1);
                i |= 2;
            }
        }
        a2.o(phaVar);
        return new ex8(i, i2, str);
    }

    @Override // u36
    public final pha d() {
        return descriptor;
    }
}
