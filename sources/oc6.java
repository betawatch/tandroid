// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc6 b;

    public /* synthetic */ oc6(sc6 sc6Var, byte b) {
        this.a = b;
        this.b = sc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sc6 sc6Var = this.b;
        switch (b) {
            case 0:
                sc6Var.b();
                break;
            case 1:
                sc6Var.v(new z0d(), false);
                break;
            default:
                sc6Var.c();
                break;
        }
    }
}
