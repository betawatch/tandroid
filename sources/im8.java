// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class im8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ km8 b;

    public /* synthetic */ im8(km8 km8Var, byte b) {
        this.a = b;
        this.b = km8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        km8 km8Var = this.b;
        switch (b) {
            case 0:
                km8Var.d.a(false);
                break;
            default:
                Runnable runnable = km8Var.L;
                km8Var.L = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = km8Var.M;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
