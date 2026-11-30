// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class v13 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b23 b;

    public /* synthetic */ v13(b23 b23Var, byte b) {
        this.a = b;
        this.b = b23Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b23 b23Var = this.b;
        switch (b) {
            case 0:
                s23 s23Var = b23Var.f;
                if (s23Var != null) {
                    s23Var.a(new f13("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
            default:
                s23 s23Var2 = b23Var.f;
                if (s23Var2 != null) {
                    s23Var2.a(new f13("No provider data returned.", (byte) 2));
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
        }
    }
}
