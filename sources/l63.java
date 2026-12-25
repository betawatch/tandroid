// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class l63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p63 b;
    public final /* synthetic */ t53 c;

    public /* synthetic */ l63(p63 p63Var, t53 t53Var, byte b) {
        this.a = b;
        this.b = p63Var;
        this.c = t53Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        p63 p63Var = this.b;
        switch (b) {
            case 0:
                g73 g73Var = p63Var.f;
                if (g73Var != null) {
                    g73Var.b(obj);
                    return;
                } else {
                    n46.e("callback");
                    throw null;
                }
            default:
                g73 g73Var2 = p63Var.f;
                if (g73Var2 == null) {
                    n46.e("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new s53("No provider data returned", (byte) 2);
                }
                g73Var2.b(obj);
                return;
        }
    }
}
