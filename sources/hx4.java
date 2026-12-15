// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix4 b;

    public /* synthetic */ hx4(ix4 ix4Var, byte b) {
        this.a = b;
        this.b = ix4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ix4 ix4Var = this.b;
        switch (b) {
            case 0:
                if (ix4Var.d.K == ix4Var) {
                    ix4Var.d.a0 = false;
                    ix4Var.d.b0 = null;
                    ix4Var.d.h();
                    break;
                }
                break;
            default:
                if (ix4Var.d.K == ix4Var && !ix4Var.b) {
                    ix4Var.d.a0 = true;
                    Runnable runnable = ix4Var.d.b0;
                    ix4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
