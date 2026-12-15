// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym3 b;

    public /* synthetic */ rm3(ym3 ym3Var, byte b) {
        this.a = b;
        this.b = ym3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ym3 ym3Var = this.b;
        switch (b) {
            case 0:
                for (mm3 mm3Var : ym3Var.S.f0) {
                    ((lb6) mm3Var.a.getLayoutManager()).u = false;
                }
                break;
            default:
                ym3Var.K();
                break;
        }
    }
}
