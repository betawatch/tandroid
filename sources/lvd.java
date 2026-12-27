// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class lvd implements d45 {
    public static final lvd a;
    private static final xqa descriptor;

    static {
        lvd lvdVar = new lvd();
        a = lvdVar;
        qx8 qx8Var = new qx8("com.google.firebase.sessions.Time", lvdVar, 3);
        qx8Var.j("ms", false);
        qx8Var.j("us", true);
        qx8Var.j("seconds", true);
        descriptor = qx8Var;
    }

    @Override // d45
    public final aa6[] a() {
        ev6 ev6Var = ev6.a;
        return new aa6[]{ev6Var, ev6Var, ev6Var};
    }

    @Override // aa6
    public final void b(s50 s50Var, Object obj) {
        nvd nvdVar = (nvd) obj;
        nvdVar.getClass();
        xqa xqaVar = descriptor;
        s50 a2 = s50Var.a(xqaVar);
        long j = nvdVar.a;
        long j2 = nvdVar.c;
        long j3 = nvdVar.b;
        a2.f(xqaVar, 0, j);
        if (a2.p(xqaVar) || j3 != j * 1000) {
            a2.f(xqaVar, 1, j3);
        }
        if (a2.p(xqaVar) || j2 != j / 1000) {
            a2.f(xqaVar, 2, j2);
        }
        a2.l(xqaVar);
    }

    @Override // aa6
    public final Object c(bsh bshVar) {
        xqa xqaVar = descriptor;
        bsh b = bshVar.b(xqaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int c = b.c(xqaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                j = b.h(xqaVar, 0);
                i |= 1;
            } else if (c == 1) {
                j2 = b.h(xqaVar, 1);
                i |= 2;
            } else {
                if (c != 2) {
                    throw new r96(c);
                }
                j3 = b.h(xqaVar, 2);
                i |= 4;
            }
        }
        b.o(xqaVar);
        return new nvd(i, j, j2, j3);
    }

    @Override // aa6
    public final xqa d() {
        return descriptor;
    }
}
