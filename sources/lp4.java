// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class lp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rp4 b;

    public /* synthetic */ lp4(rp4 rp4Var, byte b) {
        this.a = b;
        this.b = rp4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rp4 rp4Var = this.b;
        switch (b) {
            case 0:
                rp4Var.t();
                if (rp4Var.b.k()) {
                    bm.g3(this, 500L);
                    break;
                }
                break;
            default:
                if (!rp4Var.b.U()) {
                    rp4Var.x = false;
                    rp4Var.q(false);
                    rp4Var.z = false;
                    break;
                } else {
                    bm.g3(this, 1500L);
                    break;
                }
        }
    }
}
