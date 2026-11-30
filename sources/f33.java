// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class f33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g33 b;
    public final /* synthetic */ g13 c;

    public /* synthetic */ f33(g33 g33Var, g13 g13Var, byte b) {
        this.a = b;
        this.b = g33Var;
        this.c = g13Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g13 g13Var = this.c;
        g33 g33Var = this.b;
        switch (b) {
            case 0:
                s23 s23Var = g33Var.f;
                if (s23Var != null) {
                    s23Var.a(g13Var);
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
            case 1:
                s23 s23Var2 = g33Var.f;
                if (s23Var2 != null) {
                    s23Var2.a(g13Var);
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
            default:
                s23 s23Var3 = g33Var.f;
                if (s23Var3 != null) {
                    s23Var3.a(g13Var);
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
        }
    }
}
