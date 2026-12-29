// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ope implements d05 {
    public static final ope a;
    private static final oia descriptor;

    static {
        ope opeVar = new ope();
        a = opeVar;
        yq8 yq8Var = new yq8("com.google.firebase.sessions.Time", opeVar, 3);
        yq8Var.j("ms", false);
        yq8Var.j("us", true);
        yq8Var.j("seconds", true);
        descriptor = yq8Var;
    }

    @Override // d05
    public final e46[] a() {
        rp6 rp6Var = rp6.a;
        return new e46[]{rp6Var, rp6Var, rp6Var};
    }

    @Override // e46
    public final void b(d50 d50Var, Object obj) {
        qpe qpeVar = (qpe) obj;
        qpeVar.getClass();
        oia oiaVar = descriptor;
        d50 a2 = d50Var.a(oiaVar);
        long j = qpeVar.a;
        long j2 = qpeVar.c;
        long j3 = qpeVar.b;
        a2.f(oiaVar, 0, j);
        if (a2.p(oiaVar) || j3 != j * 1000) {
            a2.f(oiaVar, 1, j3);
        }
        if (a2.p(oiaVar) || j2 != j / 1000) {
            a2.f(oiaVar, 2, j2);
        }
        a2.l(oiaVar);
    }

    @Override // e46
    public final Object c(cmi cmiVar) {
        oia oiaVar = descriptor;
        cmi a2 = cmiVar.a(oiaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int c = a2.c(oiaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                j = a2.h(oiaVar, 0);
                i |= 1;
            } else if (c == 1) {
                j2 = a2.h(oiaVar, 1);
                i |= 2;
            } else {
                if (c != 2) {
                    throw new v36(c);
                }
                j3 = a2.h(oiaVar, 2);
                i |= 4;
            }
        }
        a2.o(oiaVar);
        return new qpe(i, j, j2, j3);
    }

    @Override // e46
    public final oia d() {
        return descriptor;
    }
}
