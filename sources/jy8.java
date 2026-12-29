// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class jy8 implements d05 {
    public static final jy8 a;
    private static final oia descriptor;

    static {
        jy8 jy8Var = new jy8();
        a = jy8Var;
        yq8 yq8Var = new yq8("com.google.firebase.sessions.ProcessData", jy8Var, 2);
        yq8Var.j("pid", false);
        yq8Var.j("uuid", false);
        descriptor = yq8Var;
    }

    @Override // d05
    public final e46[] a() {
        return new e46[]{ky5.a, fnb.a};
    }

    @Override // e46
    public final void b(d50 d50Var, Object obj) {
        ly8 ly8Var = (ly8) obj;
        ly8Var.getClass();
        oia oiaVar = descriptor;
        d50 a2 = d50Var.a(oiaVar);
        int i = ly8Var.a;
        a2.c(oiaVar, 0);
        a2.d(i);
        String str = ly8Var.b;
        str.getClass();
        a2.c(oiaVar, 1);
        a2.k(str);
        a2.l(oiaVar);
    }

    @Override // e46
    public final Object c(cmi cmiVar) {
        oia oiaVar = descriptor;
        cmi a2 = cmiVar.a(oiaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int c = a2.c(oiaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                i2 = a2.e(oiaVar, 0);
                i |= 1;
            } else {
                if (c != 1) {
                    throw new v36(c);
                }
                str = a2.n(oiaVar, 1);
                i |= 2;
            }
        }
        a2.o(oiaVar);
        return new ly8(i, i2, str);
    }

    @Override // e46
    public final oia d() {
        return descriptor;
    }
}
