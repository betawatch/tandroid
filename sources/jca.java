// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class jca implements cw4 {
    public static final jca a;
    private static final hba descriptor;

    static {
        jca jcaVar = new jca();
        a = jcaVar;
        gj8 gj8Var = new gj8("com.google.firebase.sessions.SessionDetails", jcaVar, 4);
        gj8Var.j("sessionId", false);
        gj8Var.j("firstSessionId", false);
        gj8Var.j("sessionIndex", false);
        gj8Var.j("sessionStartTimestampUs", false);
        descriptor = gj8Var;
    }

    @Override // cw4
    public final dz5[] a() {
        bgb bgbVar = bgb.a;
        return new dz5[]{bgbVar, bgbVar, et5.a, yj6.a};
    }

    @Override // dz5
    public final void b(c40 c40Var, Object obj) {
        lca lcaVar = (lca) obj;
        lcaVar.getClass();
        hba hbaVar = descriptor;
        c40 a2 = c40Var.a(hbaVar);
        String str = lcaVar.a;
        str.getClass();
        a2.c(hbaVar, 0);
        a2.k(str);
        String str2 = lcaVar.b;
        str2.getClass();
        a2.c(hbaVar, 1);
        a2.k(str2);
        int i = lcaVar.c;
        a2.c(hbaVar, 2);
        a2.d(i);
        a2.f(hbaVar, 3, lcaVar.d);
        a2.l(hbaVar);
    }

    @Override // dz5
    public final Object c(hof hofVar) {
        hba hbaVar = descriptor;
        hof a2 = hofVar.a(hbaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(hbaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                str = a2.n(hbaVar, 0);
                i |= 1;
            } else if (b == 1) {
                str2 = a2.n(hbaVar, 1);
                i |= 2;
            } else if (b == 2) {
                i2 = a2.e(hbaVar, 2);
                i |= 4;
            } else {
                if (b != 3) {
                    throw new uy5(b);
                }
                j = a2.h(hbaVar, 3);
                i |= 8;
            }
        }
        a2.o(hbaVar);
        return new lca(i, str, str2, i2, j);
    }

    @Override // dz5
    public final hba d() {
        return descriptor;
    }
}
