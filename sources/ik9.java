// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ik9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kk9 b;

    public /* synthetic */ ik9(kk9 kk9Var, byte b) {
        this.a = b;
        this.b = kk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kk9 kk9Var = this.b;
        switch (b) {
            case 0:
                int i = kk9Var.a;
                lk9 lk9Var = kk9Var.w;
                if (i != 0) {
                    lk9Var.onBackPressed();
                    break;
                } else {
                    lk9Var.dismiss();
                    break;
                }
            default:
                bm.H3(kk9Var.n.d);
                break;
        }
    }
}
