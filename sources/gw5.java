// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iw5 b;
    public final /* synthetic */ w98 c;

    public /* synthetic */ gw5(iw5 iw5Var, w98 w98Var, byte b) {
        this.a = b;
        this.b = iw5Var;
        this.c = w98Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w98 w98Var = this.c;
        iw5 iw5Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new gw5(iw5Var, w98Var, (byte) 1));
                break;
            default:
                iw5Var.i = w98Var.a;
                break;
        }
    }
}
