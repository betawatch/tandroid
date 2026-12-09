// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class a0c implements my4 {
    public static final a0c a;
    private static final oga descriptor;

    static {
        a0c a0cVar = new a0c();
        a = a0cVar;
        vo8 vo8Var = new vo8("com.google.firebase.sessions.Time", a0cVar, 3);
        vo8Var.j("ms", false);
        vo8Var.j("us", true);
        vo8Var.j("seconds", true);
        descriptor = vo8Var;
    }

    @Override // my4
    public final x26[] a() {
        vn6 vn6Var = vn6.a;
        return new x26[]{vn6Var, vn6Var, vn6Var};
    }

    @Override // x26
    public final void b(k40 k40Var, Object obj) {
        c0c c0cVar = (c0c) obj;
        c0cVar.getClass();
        oga ogaVar = descriptor;
        k40 a2 = k40Var.a(ogaVar);
        long j = c0cVar.a;
        long j2 = c0cVar.c;
        long j3 = c0cVar.b;
        a2.f(ogaVar, 0, j);
        if (a2.p(ogaVar) || j3 != j * 1000) {
            a2.f(ogaVar, 1, j3);
        }
        if (a2.p(ogaVar) || j2 != j / 1000) {
            a2.f(ogaVar, 2, j2);
        }
        a2.l(ogaVar);
    }

    @Override // x26
    public final Object c(duf dufVar) {
        oga ogaVar = descriptor;
        duf b = dufVar.b(ogaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int c = b.c(ogaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                j = b.g(ogaVar, 0);
                i |= 1;
            } else if (c == 1) {
                j2 = b.g(ogaVar, 1);
                i |= 2;
            } else {
                if (c != 2) {
                    throw new o26(c);
                }
                j3 = b.g(ogaVar, 2);
                i |= 4;
            }
        }
        b.o(ogaVar);
        return new c0c(i, j, j2, j3);
    }

    @Override // x26
    public final oga d() {
        return descriptor;
    }
}
