// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class i33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o33 b;

    public /* synthetic */ i33(o33 o33Var, byte b) {
        this.a = b;
        this.b = o33Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o33 o33Var = this.b;
        switch (b) {
            case 0:
                f43 f43Var = o33Var.f;
                if (f43Var != null) {
                    f43Var.a(new r23("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    yv5.e("callback");
                    throw null;
                }
            default:
                f43 f43Var2 = o33Var.f;
                if (f43Var2 != null) {
                    f43Var2.a(new r23("No provider data returned.", (byte) 2));
                    return;
                } else {
                    yv5.e("callback");
                    throw null;
                }
        }
    }
}
