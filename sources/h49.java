// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class h49 implements c45 {
    public static final h49 a;
    private static final ypa descriptor;

    static {
        h49 h49Var = new h49();
        a = h49Var;
        qw8 qw8Var = new qw8("com.google.firebase.sessions.ProcessData", h49Var, 2);
        qw8Var.j("pid", false);
        qw8Var.j("uuid", false);
        descriptor = qw8Var;
    }

    @Override // c45
    public final y96[] a() {
        return new y96[]{v36.a, vvb.a};
    }

    @Override // y96
    public final void b(s50 s50Var, Object obj) {
        j49 j49Var = (j49) obj;
        j49Var.getClass();
        ypa ypaVar = descriptor;
        s50 a2 = s50Var.a(ypaVar);
        int i = j49Var.a;
        a2.c(ypaVar, 0);
        a2.d(i);
        String str = j49Var.b;
        str.getClass();
        a2.c(ypaVar, 1);
        a2.k(str);
        a2.l(ypaVar);
    }

    @Override // y96
    public final Object c(mqh mqhVar) {
        ypa ypaVar = descriptor;
        mqh b = mqhVar.b(ypaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int c = b.c(ypaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                i2 = b.e(ypaVar, 0);
                i |= 1;
            } else {
                if (c != 1) {
                    throw new p96(c);
                }
                str = b.n(ypaVar, 1);
                i |= 2;
            }
        }
        b.o(ypaVar);
        return new j49(i, i2, str);
    }

    @Override // y96
    public final ypa d() {
        return descriptor;
    }
}
