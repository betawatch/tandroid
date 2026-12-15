// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gy4 b;

    public /* synthetic */ dy4(gy4 gy4Var, byte b) {
        this.a = b;
        this.b = gy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gy4 gy4Var = this.b;
        switch (b) {
            case 0:
                gy4Var.dismiss();
                break;
            default:
                gy4Var.z0();
                break;
        }
    }
}
