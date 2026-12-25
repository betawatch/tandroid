// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class u73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v73 b;
    public final /* synthetic */ t53 c;

    public /* synthetic */ u73(v73 v73Var, t53 t53Var, byte b) {
        this.a = b;
        this.b = v73Var;
        this.c = t53Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t53 t53Var = this.c;
        v73 v73Var = this.b;
        switch (b) {
            case 0:
                g73 g73Var = v73Var.f;
                if (g73Var != null) {
                    g73Var.b(t53Var);
                    return;
                } else {
                    n46.e("callback");
                    throw null;
                }
            case 1:
                g73 g73Var2 = v73Var.f;
                if (g73Var2 != null) {
                    g73Var2.b(t53Var);
                    return;
                } else {
                    n46.e("callback");
                    throw null;
                }
            default:
                g73 g73Var3 = v73Var.f;
                if (g73Var3 != null) {
                    g73Var3.b(t53Var);
                    return;
                } else {
                    n46.e("callback");
                    throw null;
                }
        }
    }
}
