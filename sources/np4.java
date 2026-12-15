// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class np4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp4 b;

    public /* synthetic */ np4(tp4 tp4Var, byte b) {
        this.a = b;
        this.b = tp4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tp4 tp4Var = this.b;
        switch (b) {
            case 0:
                tp4Var.t();
                if (tp4Var.b.k()) {
                    bm.g3(this, 500L);
                    break;
                }
                break;
            default:
                if (!tp4Var.b.U()) {
                    tp4Var.x = false;
                    tp4Var.q(false);
                    tp4Var.z = false;
                    break;
                } else {
                    bm.g3(this, 1500L);
                    break;
                }
        }
    }
}
