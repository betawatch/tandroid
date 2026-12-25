// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class t73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v73 b;

    public /* synthetic */ t73(v73 v73Var, byte b) {
        this.a = b;
        this.b = v73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v73 v73Var = this.b;
        switch (b) {
            case 0:
                g73 g73Var = v73Var.f;
                if (g73Var != null) {
                    g73Var.b(new s53("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    n46.e("callback");
                    throw null;
                }
            default:
                g73 g73Var2 = v73Var.f;
                if (g73Var2 != null) {
                    g73Var2.b(new q63(new h1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    n46.e("callback");
                    throw null;
                }
        }
    }
}
