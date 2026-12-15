// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class m1c implements yy4 {
    public static final m1c a;
    private static final lha descriptor;

    static {
        m1c m1cVar = new m1c();
        a = m1cVar;
        lp8 lp8Var = new lp8("com.google.firebase.sessions.Time", m1cVar, 3);
        lp8Var.j("ms", false);
        lp8Var.j("us", true);
        lp8Var.j("seconds", true);
        descriptor = lp8Var;
    }

    @Override // yy4
    public final r36[] a() {
        qo6 qo6Var = qo6.a;
        return new r36[]{qo6Var, qo6Var, qo6Var};
    }

    @Override // r36
    public final void b(k40 k40Var, Object obj) {
        o1c o1cVar = (o1c) obj;
        o1cVar.getClass();
        lha lhaVar = descriptor;
        k40 a2 = k40Var.a(lhaVar);
        long j = o1cVar.a;
        long j2 = o1cVar.c;
        long j3 = o1cVar.b;
        a2.f(lhaVar, 0, j);
        if (a2.p(lhaVar) || j3 != j * 1000) {
            a2.f(lhaVar, 1, j3);
        }
        if (a2.p(lhaVar) || j2 != j / 1000) {
            a2.f(lhaVar, 2, j2);
        }
        a2.l(lhaVar);
    }

    @Override // r36
    public final Object c(ovf ovfVar) {
        lha lhaVar = descriptor;
        ovf a2 = ovfVar.a(lhaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(lhaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                j = a2.h(lhaVar, 0);
                i |= 1;
            } else if (b == 1) {
                j2 = a2.h(lhaVar, 1);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new i36(b);
                }
                j3 = a2.h(lhaVar, 2);
                i |= 4;
            }
        }
        a2.o(lhaVar);
        return new o1c(i, j, j2, j3);
    }

    @Override // r36
    public final lha d() {
        return descriptor;
    }
}
