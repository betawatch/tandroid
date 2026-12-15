// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g98 implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k98 b;

    public /* synthetic */ g98(k98 k98Var, byte b) {
        this.a = b;
        this.b = k98Var;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        k98 k98Var = this.b;
        switch (b) {
            case 0:
                k98Var.c(true);
                k98Var.R.O1(null, 0, true);
                break;
            default:
                k98Var.c(true);
                k98Var.R.finishFragment();
                break;
        }
    }
}
