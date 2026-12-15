// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class an3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn3 b;

    public /* synthetic */ an3(fn3 fn3Var, byte b) {
        this.a = b;
        this.b = fn3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fn3 fn3Var = this.b;
        switch (b) {
            case 0:
                fn3Var.X(false);
                break;
            default:
                fn3Var.O(true);
                break;
        }
    }
}
