// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class q03 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w03 b;

    public /* synthetic */ q03(w03 w03Var, byte b) {
        this.a = b;
        this.b = w03Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w03 w03Var = this.b;
        switch (b) {
            case 0:
                l13 l13Var = w03Var.f;
                if (l13Var != null) {
                    l13Var.B(new b03("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    mt5.e("callback");
                    throw null;
                }
            default:
                l13 l13Var2 = w03Var.f;
                if (l13Var2 != null) {
                    l13Var2.B(new b03("No provider data returned.", (byte) 2));
                    return;
                } else {
                    mt5.e("callback");
                    throw null;
                }
        }
    }
}
