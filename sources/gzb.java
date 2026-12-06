// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class gzb implements iy4 {
    public static final gzb a;
    private static final tfa descriptor;

    static {
        gzb gzbVar = new gzb();
        a = gzbVar;
        on8 on8Var = new on8("com.google.firebase.sessions.Time", gzbVar, 3);
        on8Var.j("ms", false);
        on8Var.j("us", true);
        on8Var.j("seconds", true);
        descriptor = on8Var;
    }

    @Override // iy4
    public final s16[] a() {
        pm6 pm6Var = pm6.a;
        return new s16[]{pm6Var, pm6Var, pm6Var};
    }

    @Override // s16
    public final void b(f40 f40Var, Object obj) {
        izb izbVar = (izb) obj;
        izbVar.getClass();
        tfa tfaVar = descriptor;
        f40 a2 = f40Var.a(tfaVar);
        long j = izbVar.a;
        long j2 = izbVar.c;
        long j3 = izbVar.b;
        a2.f(tfaVar, 0, j);
        if (a2.p(tfaVar) || j3 != j * 1000) {
            a2.f(tfaVar, 1, j3);
        }
        if (a2.p(tfaVar) || j2 != j / 1000) {
            a2.f(tfaVar, 2, j2);
        }
        a2.l(tfaVar);
    }

    @Override // s16
    public final Object c(ktf ktfVar) {
        tfa tfaVar = descriptor;
        ktf b = ktfVar.b(tfaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int c = b.c(tfaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                j = b.g(tfaVar, 0);
                i |= 1;
            } else if (c == 1) {
                j2 = b.g(tfaVar, 1);
                i |= 2;
            } else {
                if (c != 2) {
                    throw new j16(c);
                }
                j3 = b.g(tfaVar, 2);
                i |= 4;
            }
        }
        b.o(tfaVar);
        return new izb(i, j, j2, j3);
    }

    @Override // s16
    public final tfa d() {
        return descriptor;
    }
}
