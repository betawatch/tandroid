// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw0 b;
    public final /* synthetic */ String c;

    public /* synthetic */ iv0(pw0 pw0Var, String str, byte b) {
        this.a = b;
        this.b = pw0Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        pw0 pw0Var = this.b;
        switch (b) {
            case 0:
                lw0 lw0Var = pw0Var.a;
                if (lw0Var != null) {
                    lw0Var.c(str);
                    break;
                }
                break;
            default:
                pw0Var.O = false;
                pw0Var.Q = 0L;
                pw0Var.U = false;
                pw0Var.b = str;
                pw0Var.a();
                lw0 lw0Var2 = pw0Var.a;
                if (lw0Var2 != null) {
                    lw0Var2.onResume();
                    pw0Var.a.loadUrl(str);
                    break;
                }
                break;
        }
    }
}
