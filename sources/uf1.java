// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uf1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf1 b;

    public /* synthetic */ uf1(vf1 vf1Var, byte b) {
        this.a = b;
        this.b = vf1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vf1 vf1Var = this.b;
        switch (b) {
            case 0:
                n51 n51Var = vf1Var.a;
                if (n51Var != null) {
                    n51Var.d.requestFocus();
                    bm.H3(vf1Var.a.d);
                    break;
                }
                break;
            default:
                vf1Var.a0();
                break;
        }
    }
}
