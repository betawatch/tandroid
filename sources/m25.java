// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class m25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n25 b;

    public /* synthetic */ m25(n25 n25Var, byte b) {
        this.a = b;
        this.b = n25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n25 n25Var = this.b;
        switch (b) {
            case 0:
                if (n25Var.d.N == n25Var) {
                    n25Var.d.d0 = false;
                    n25Var.d.e0 = null;
                    n25Var.d.h();
                    break;
                }
                break;
            default:
                if (n25Var.d.N == n25Var && !n25Var.b) {
                    n25Var.d.d0 = true;
                    Runnable runnable = n25Var.d.e0;
                    n25Var.d.e0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
