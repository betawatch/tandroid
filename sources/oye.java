// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class oye implements tv4 {
    public static final oye a;
    private static final u7a descriptor;

    static {
        oye oyeVar = new oye();
        a = oyeVar;
        kj8 kj8Var = new kj8("com.google.firebase.sessions.Time", oyeVar, 3);
        kj8Var.j("ms", false);
        kj8Var.j("us", true);
        kj8Var.j("seconds", true);
        descriptor = kj8Var;
    }

    @Override // tv4
    public final ry5[] a() {
        wj6 wj6Var = wj6.a;
        return new ry5[]{wj6Var, wj6Var, wj6Var};
    }

    @Override // ry5
    public final void b(x40 x40Var, Object obj) {
        qye qyeVar = (qye) obj;
        qyeVar.getClass();
        u7a u7aVar = descriptor;
        x40 a2 = x40Var.a(u7aVar);
        long j = qyeVar.a;
        long j2 = qyeVar.c;
        long j3 = qyeVar.b;
        a2.f(u7aVar, 0, j);
        if (a2.p(u7aVar) || j3 != j * 1000) {
            a2.f(u7aVar, 1, j3);
        }
        if (a2.p(u7aVar) || j2 != j / 1000) {
            a2.f(u7aVar, 2, j2);
        }
        a2.l(u7aVar);
    }

    @Override // ry5
    public final Object c(gti gtiVar) {
        u7a u7aVar = descriptor;
        gti a2 = gtiVar.a(u7aVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(u7aVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                j = a2.g(u7aVar, 0);
                i |= 1;
            } else if (b == 1) {
                j2 = a2.g(u7aVar, 1);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new iy5(b);
                }
                j3 = a2.g(u7aVar, 2);
                i |= 4;
            }
        }
        a2.o(u7aVar);
        return new qye(i, j, j2, j3);
    }

    @Override // ry5
    public final u7a d() {
        return descriptor;
    }
}
