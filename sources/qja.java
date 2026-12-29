// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class qja implements d05 {
    public static final qja a;
    private static final oia descriptor;

    static {
        qja qjaVar = new qja();
        a = qjaVar;
        yq8 yq8Var = new yq8("com.google.firebase.sessions.SessionDetails", qjaVar, 4);
        yq8Var.j("sessionId", false);
        yq8Var.j("firstSessionId", false);
        yq8Var.j("sessionIndex", false);
        yq8Var.j("sessionStartTimestampUs", false);
        descriptor = yq8Var;
    }

    @Override // d05
    public final e46[] a() {
        fnb fnbVar = fnb.a;
        return new e46[]{fnbVar, fnbVar, ky5.a, rp6.a};
    }

    @Override // e46
    public final void b(d50 d50Var, Object obj) {
        sja sjaVar = (sja) obj;
        sjaVar.getClass();
        oia oiaVar = descriptor;
        d50 a2 = d50Var.a(oiaVar);
        String str = sjaVar.a;
        str.getClass();
        a2.c(oiaVar, 0);
        a2.k(str);
        String str2 = sjaVar.b;
        str2.getClass();
        a2.c(oiaVar, 1);
        a2.k(str2);
        int i = sjaVar.c;
        a2.c(oiaVar, 2);
        a2.d(i);
        a2.f(oiaVar, 3, sjaVar.d);
        a2.l(oiaVar);
    }

    @Override // e46
    public final Object c(cmi cmiVar) {
        oia oiaVar = descriptor;
        cmi a2 = cmiVar.a(oiaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int c = a2.c(oiaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                str = a2.n(oiaVar, 0);
                i |= 1;
            } else if (c == 1) {
                str2 = a2.n(oiaVar, 1);
                i |= 2;
            } else if (c == 2) {
                i2 = a2.e(oiaVar, 2);
                i |= 4;
            } else {
                if (c != 3) {
                    throw new v36(c);
                }
                j = a2.h(oiaVar, 3);
                i |= 8;
            }
        }
        a2.o(oiaVar);
        return new sja(i, str, str2, i2, j);
    }

    @Override // e46
    public final oia d() {
        return descriptor;
    }
}
