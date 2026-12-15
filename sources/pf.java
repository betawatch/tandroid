// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nl7 b;

    public /* synthetic */ pf(nl7 nl7Var, byte b) {
        this.a = b;
        this.b = nl7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nl7 nl7Var = this.b;
        switch (b) {
            case 0:
                nl7Var.n(false);
                break;
            case 1:
                nl7Var.n(false);
                break;
            default:
                nl7Var.n(true);
                break;
        }
    }
}
