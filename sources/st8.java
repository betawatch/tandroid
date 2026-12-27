// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class st8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut8 b;

    public /* synthetic */ st8(ut8 ut8Var, byte b) {
        this.a = b;
        this.b = ut8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ut8 ut8Var = this.b;
        switch (b) {
            case 0:
                ut8Var.d.a(false);
                break;
            default:
                Runnable runnable = ut8Var.L;
                ut8Var.L = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = ut8Var.M;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
