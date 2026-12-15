// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gx4 b;

    public /* synthetic */ fx4(gx4 gx4Var, byte b) {
        this.a = b;
        this.b = gx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gx4 gx4Var = this.b;
        switch (b) {
            case 0:
                if (gx4Var.d.K == gx4Var) {
                    gx4Var.d.a0 = false;
                    gx4Var.d.b0 = null;
                    gx4Var.d.h();
                    break;
                }
                break;
            default:
                if (gx4Var.d.K == gx4Var && !gx4Var.b) {
                    gx4Var.d.a0 = true;
                    Runnable runnable = gx4Var.d.b0;
                    gx4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
