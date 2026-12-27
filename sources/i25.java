// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j25 b;

    public /* synthetic */ i25(j25 j25Var, byte b) {
        this.a = b;
        this.b = j25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j25 j25Var = this.b;
        switch (b) {
            case 0:
                if (j25Var.d.N == j25Var) {
                    j25Var.d.d0 = false;
                    j25Var.d.e0 = null;
                    j25Var.d.h();
                    break;
                }
                break;
            default:
                if (j25Var.d.N == j25Var && !j25Var.b) {
                    j25Var.d.d0 = true;
                    Runnable runnable = j25Var.d.e0;
                    j25Var.d.e0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
