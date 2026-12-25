// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ex0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly0 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ex0(ly0 ly0Var, String str, byte b) {
        this.a = b;
        this.b = ly0Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ly0 ly0Var = this.b;
        switch (b) {
            case 0:
                gy0 gy0Var = ly0Var.a;
                if (gy0Var != null) {
                    gy0Var.c(str);
                    break;
                }
                break;
            default:
                ly0Var.R = false;
                ly0Var.T = 0L;
                ly0Var.a0 = false;
                ly0Var.b = str;
                ly0Var.a();
                gy0 gy0Var2 = ly0Var.a;
                if (gy0Var2 != null) {
                    gy0Var2.onResume();
                    ly0Var.a.loadUrl(str);
                    break;
                }
                break;
        }
    }
}
