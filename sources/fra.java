// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class fra implements c45 {
    public static final fra a;
    private static final ypa descriptor;

    static {
        fra fraVar = new fra();
        a = fraVar;
        qw8 qw8Var = new qw8("com.google.firebase.sessions.SessionDetails", fraVar, 4);
        qw8Var.j("sessionId", false);
        qw8Var.j("firstSessionId", false);
        qw8Var.j("sessionIndex", false);
        qw8Var.j("sessionStartTimestampUs", false);
        descriptor = qw8Var;
    }

    @Override // c45
    public final y96[] a() {
        vvb vvbVar = vvb.a;
        return new y96[]{vvbVar, vvbVar, v36.a, cv6.a};
    }

    @Override // y96
    public final void b(s50 s50Var, Object obj) {
        hra hraVar = (hra) obj;
        hraVar.getClass();
        ypa ypaVar = descriptor;
        s50 a2 = s50Var.a(ypaVar);
        String str = hraVar.a;
        str.getClass();
        a2.c(ypaVar, 0);
        a2.k(str);
        String str2 = hraVar.b;
        str2.getClass();
        a2.c(ypaVar, 1);
        a2.k(str2);
        int i = hraVar.c;
        a2.c(ypaVar, 2);
        a2.d(i);
        a2.f(ypaVar, 3, hraVar.d);
        a2.l(ypaVar);
    }

    @Override // y96
    public final Object c(mqh mqhVar) {
        ypa ypaVar = descriptor;
        mqh b = mqhVar.b(ypaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int c = b.c(ypaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                str = b.n(ypaVar, 0);
                i |= 1;
            } else if (c == 1) {
                str2 = b.n(ypaVar, 1);
                i |= 2;
            } else if (c == 2) {
                i2 = b.e(ypaVar, 2);
                i |= 4;
            } else {
                if (c != 3) {
                    throw new p96(c);
                }
                j = b.h(ypaVar, 3);
                i |= 8;
            }
        }
        b.o(ypaVar);
        return new hra(i, str, str2, i2, j);
    }

    @Override // y96
    public final ypa d() {
        return descriptor;
    }
}
