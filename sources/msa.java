// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class msa implements i45 {
    public static final msa a;
    private static final fra descriptor;

    static {
        msa msaVar = new msa();
        a = msaVar;
        vx8 vx8Var = new vx8("com.google.firebase.sessions.SessionDetails", msaVar, 4);
        vx8Var.j("sessionId", false);
        vx8Var.j("firstSessionId", false);
        vx8Var.j("sessionIndex", false);
        vx8Var.j("sessionStartTimestampUs", false);
        descriptor = vx8Var;
    }

    @Override // i45
    public final ia6[] a() {
        axb axbVar = axb.a;
        return new ia6[]{axbVar, axbVar, f46.a, lv6.a};
    }

    @Override // ia6
    public final void b(u50 u50Var, Object obj) {
        osa osaVar = (osa) obj;
        osaVar.getClass();
        fra fraVar = descriptor;
        u50 a2 = u50Var.a(fraVar);
        String str = osaVar.a;
        str.getClass();
        a2.c(fraVar, 0);
        a2.k(str);
        String str2 = osaVar.b;
        str2.getClass();
        a2.c(fraVar, 1);
        a2.k(str2);
        int i = osaVar.c;
        a2.c(fraVar, 2);
        a2.d(i);
        a2.f(fraVar, 3, osaVar.d);
        a2.l(fraVar);
    }

    @Override // ia6
    public final Object c(u8g u8gVar) {
        fra fraVar = descriptor;
        u8g a2 = u8gVar.a(fraVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(fraVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                str = a2.n(fraVar, 0);
                i |= 1;
            } else if (b == 1) {
                str2 = a2.n(fraVar, 1);
                i |= 2;
            } else if (b == 2) {
                i2 = a2.f(fraVar, 2);
                i |= 4;
            } else {
                if (b != 3) {
                    throw new z96(b);
                }
                j = a2.h(fraVar, 3);
                i |= 8;
            }
        }
        a2.o(fraVar);
        return new osa(i, str, str2, i2, j);
    }

    @Override // ia6
    public final fra d() {
        return descriptor;
    }
}
