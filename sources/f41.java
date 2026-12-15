// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l31 b;

    public /* synthetic */ f41(l31 l31Var, byte b) {
        this.a = b;
        this.b = l31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l31 l31Var = this.b;
        switch (b) {
            case 0:
                l31Var.performHapticFeedback(3, 2);
                break;
            default:
                l31Var.performHapticFeedback(3, 2);
                break;
        }
    }
}
