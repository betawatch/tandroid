// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class sia implements yy4 {
    public static final sia a;
    private static final lha descriptor;

    static {
        sia siaVar = new sia();
        a = siaVar;
        lp8 lp8Var = new lp8("com.google.firebase.sessions.SessionDetails", siaVar, 4);
        lp8Var.j("sessionId", false);
        lp8Var.j("firstSessionId", false);
        lp8Var.j("sessionIndex", false);
        lp8Var.j("sessionStartTimestampUs", false);
        descriptor = lp8Var;
    }

    @Override // yy4
    public final r36[] a() {
        vmb vmbVar = vmb.a;
        return new r36[]{vmbVar, vmbVar, qx5.a, qo6.a};
    }

    @Override // r36
    public final void b(k40 k40Var, Object obj) {
        uia uiaVar = (uia) obj;
        uiaVar.getClass();
        lha lhaVar = descriptor;
        k40 a2 = k40Var.a(lhaVar);
        String str = uiaVar.a;
        str.getClass();
        a2.c(lhaVar, 0);
        a2.k(str);
        String str2 = uiaVar.b;
        str2.getClass();
        a2.c(lhaVar, 1);
        a2.k(str2);
        int i = uiaVar.c;
        a2.c(lhaVar, 2);
        a2.d(i);
        a2.f(lhaVar, 3, uiaVar.d);
        a2.l(lhaVar);
    }

    @Override // r36
    public final Object c(ovf ovfVar) {
        lha lhaVar = descriptor;
        ovf a2 = ovfVar.a(lhaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(lhaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                str = a2.n(lhaVar, 0);
                i |= 1;
            } else if (b == 1) {
                str2 = a2.n(lhaVar, 1);
                i |= 2;
            } else if (b == 2) {
                i2 = a2.f(lhaVar, 2);
                i |= 4;
            } else {
                if (b != 3) {
                    throw new i36(b);
                }
                j = a2.h(lhaVar, 3);
                i |= 8;
            }
        }
        a2.o(lhaVar);
        return new uia(i, str, str2, i2, j);
    }

    @Override // r36
    public final lha d() {
        return descriptor;
    }
}
