// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class t33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z33 b;

    public /* synthetic */ t33(z33 z33Var, byte b) {
        this.a = b;
        this.b = z33Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z33 z33Var = this.b;
        switch (b) {
            case 0:
                p43 p43Var = z33Var.f;
                if (p43Var != null) {
                    p43Var.F(new c33("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    hx5.e("callback");
                    throw null;
                }
            default:
                p43 p43Var2 = z33Var.f;
                if (p43Var2 != null) {
                    p43Var2.F(new c33("No provider data returned.", (byte) 2));
                    return;
                } else {
                    hx5.e("callback");
                    throw null;
                }
        }
    }
}
