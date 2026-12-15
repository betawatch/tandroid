// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
