// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cd4 b;

    public /* synthetic */ qc4(cd4 cd4Var, byte b) {
        this.a = b;
        this.b = cd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cd4 cd4Var = this.b;
        switch (b) {
            case 0:
                cd4Var.C();
                break;
            default:
                cd4Var.requestLayout();
                break;
        }
    }
}
