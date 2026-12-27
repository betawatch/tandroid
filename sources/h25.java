// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i25 b;

    public /* synthetic */ h25(i25 i25Var, byte b) {
        this.a = b;
        this.b = i25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i25 i25Var = this.b;
        switch (b) {
            case 0:
                if (i25Var.d.N == i25Var) {
                    i25Var.d.d0 = false;
                    i25Var.d.e0 = null;
                    i25Var.d.h();
                    break;
                }
                break;
            default:
                if (i25Var.d.N == i25Var && !i25Var.b) {
                    i25Var.d.d0 = true;
                    Runnable runnable = i25Var.d.e0;
                    i25Var.d.e0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
