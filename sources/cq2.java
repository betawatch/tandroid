// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iq2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ cq2(iq2 iq2Var, long j, byte b) {
        this.a = b;
        this.b = iq2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        iq2 iq2Var = this.b;
        switch (b) {
            case 0:
                iq2Var.b0(j);
                break;
            default:
                iq2Var.presentFragment(gw1.da(j));
                break;
        }
    }
}
