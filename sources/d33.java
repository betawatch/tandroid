// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class d33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g33 b;
    public final /* synthetic */ Throwable c;

    public /* synthetic */ d33(g33 g33Var, Throwable th, byte b) {
        this.a = b;
        this.b = g33Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        g33 g33Var = this.b;
        switch (b) {
            case 0:
                s23 s23Var = g33Var.f;
                if (s23Var != null) {
                    s23Var.a(new c23(new i1((byte) 26), th.getMessage()));
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
            default:
                s23 s23Var2 = g33Var.f;
                if (s23Var2 != null) {
                    s23Var2.a(new f13(th.getMessage(), (byte) 2));
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
        }
    }
}
