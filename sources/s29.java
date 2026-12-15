// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c39 b;

    public /* synthetic */ s29(c39 c39Var, byte b) {
        this.a = b;
        this.b = c39Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c39 c39Var = this.b;
        switch (b) {
            case 0:
                c39Var.c();
                break;
            case 1:
                c39Var.d();
                break;
            case 2:
                c39Var.g(false);
                break;
            default:
                c39Var.e();
                break;
        }
    }
}
