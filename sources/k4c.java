// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class k4c implements hz4 {
    public static final k4c a;
    private static final nja descriptor;

    static {
        k4c k4cVar = new k4c();
        a = k4cVar;
        hr8 hr8Var = new hr8("com.google.firebase.sessions.Time", k4cVar, 3);
        hr8Var.j("ms", false);
        hr8Var.j("us", true);
        hr8Var.j("seconds", true);
        descriptor = hr8Var;
    }

    @Override // hz4
    public final h46[] a() {
        jp6 jp6Var = jp6.a;
        return new h46[]{jp6Var, jp6Var, jp6Var};
    }

    @Override // h46
    public final void b(k40 k40Var, Object obj) {
        m4c m4cVar = (m4c) obj;
        m4cVar.getClass();
        nja njaVar = descriptor;
        k40 a2 = k40Var.a(njaVar);
        long j = m4cVar.a;
        long j2 = m4cVar.c;
        long j3 = m4cVar.b;
        a2.f(njaVar, 0, j);
        if (a2.p(njaVar) || j3 != j * 1000) {
            a2.f(njaVar, 1, j3);
        }
        if (a2.p(njaVar) || j2 != j / 1000) {
            a2.f(njaVar, 2, j2);
        }
        a2.l(njaVar);
    }

    @Override // h46
    public final Object c(kzf kzfVar) {
        nja njaVar = descriptor;
        kzf b = kzfVar.b(njaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int c = b.c(njaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                j = b.h(njaVar, 0);
                i |= 1;
            } else if (c == 1) {
                j2 = b.h(njaVar, 1);
                i |= 2;
            } else {
                if (c != 2) {
                    throw new y36(c);
                }
                j3 = b.h(njaVar, 2);
                i |= 4;
            }
        }
        b.o(njaVar);
        return new m4c(i, j, j2, j3);
    }

    @Override // h46
    public final nja d() {
        return descriptor;
    }
}
