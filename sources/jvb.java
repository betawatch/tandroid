// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class jvb implements cw4 {
    public static final jvb a;
    private static final hca descriptor;

    static {
        jvb jvbVar = new jvb();
        a = jvbVar;
        ek8 ek8Var = new ek8("com.google.firebase.sessions.Time", jvbVar, 3);
        ek8Var.j("ms", false);
        ek8Var.j("us", true);
        ek8Var.j("seconds", true);
        descriptor = ek8Var;
    }

    @Override // cw4
    public final lz5[] a() {
        hk6 hk6Var = hk6.a;
        return new lz5[]{hk6Var, hk6Var, hk6Var};
    }

    @Override // lz5
    public final void b(c30 c30Var, Object obj) {
        lvb lvbVar = (lvb) obj;
        lvbVar.getClass();
        hca hcaVar = descriptor;
        c30 a2 = c30Var.a(hcaVar);
        long j = lvbVar.a;
        long j2 = lvbVar.c;
        long j3 = lvbVar.b;
        a2.f(hcaVar, 0, j);
        if (a2.p(hcaVar) || j3 != j * 1000) {
            a2.f(hcaVar, 1, j3);
        }
        if (a2.p(hcaVar) || j2 != j / 1000) {
            a2.f(hcaVar, 2, j2);
        }
        a2.l(hcaVar);
    }

    @Override // lz5
    public final Object c(npf npfVar) {
        hca hcaVar = descriptor;
        npf a2 = npfVar.a(hcaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(hcaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                j = a2.h(hcaVar, 0);
                i |= 1;
            } else if (b == 1) {
                j2 = a2.h(hcaVar, 1);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new cz5(b);
                }
                j3 = a2.h(hcaVar, 2);
                i |= 4;
            }
        }
        a2.o(hcaVar);
        return new lvb(i, j, j2, j3);
    }

    @Override // lz5
    public final hca d() {
        return descriptor;
    }
}
