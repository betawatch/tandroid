// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nc8 b;

    public /* synthetic */ cc8(nc8 nc8Var, byte b) {
        this.a = b;
        this.b = nc8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nc8 nc8Var = this.b;
        switch (b) {
            case 0:
                if (nc8Var.H) {
                    nc8Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                nc8Var.h();
                break;
            default:
                int i = nc8.r0;
                nc8Var.h();
                break;
        }
    }
}
