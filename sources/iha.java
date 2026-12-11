// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class iha implements ky4 {
    public static final iha a;
    private static final gga descriptor;

    static {
        iha ihaVar = new iha();
        a = ihaVar;
        lo8 lo8Var = new lo8("com.google.firebase.sessions.SessionDetails", ihaVar, 4);
        lo8Var.j("sessionId", false);
        lo8Var.j("firstSessionId", false);
        lo8Var.j("sessionIndex", false);
        lo8Var.j("sessionStartTimestampUs", false);
        descriptor = lo8Var;
    }

    @Override // ky4
    public final v26[] a() {
        jlb jlbVar = jlb.a;
        return new v26[]{jlbVar, jlbVar, uw5.a, un6.a};
    }

    @Override // v26
    public final void b(k40 k40Var, Object obj) {
        kha khaVar = (kha) obj;
        khaVar.getClass();
        gga ggaVar = descriptor;
        k40 a2 = k40Var.a(ggaVar);
        String str = khaVar.a;
        str.getClass();
        a2.c(ggaVar, 0);
        a2.k(str);
        String str2 = khaVar.b;
        str2.getClass();
        a2.c(ggaVar, 1);
        a2.k(str2);
        int i = khaVar.c;
        a2.c(ggaVar, 2);
        a2.d(i);
        a2.f(ggaVar, 3, khaVar.d);
        a2.l(ggaVar);
    }

    @Override // v26
    public final Object c(vtf vtfVar) {
        gga ggaVar = descriptor;
        vtf b = vtfVar.b(ggaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int c = b.c(ggaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                str = b.n(ggaVar, 0);
                i |= 1;
            } else if (c == 1) {
                str2 = b.n(ggaVar, 1);
                i |= 2;
            } else if (c == 2) {
                i2 = b.e(ggaVar, 2);
                i |= 4;
            } else {
                if (c != 3) {
                    throw new m26(c);
                }
                j = b.g(ggaVar, 3);
                i |= 8;
            }
        }
        b.o(ggaVar);
        return new kha(i, str, str2, i2, j);
    }

    @Override // v26
    public final gga d() {
        return descriptor;
    }
}
