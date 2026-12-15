// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tw2 b;

    public /* synthetic */ gw2(tw2 tw2Var, byte b) {
        this.a = b;
        this.b = tw2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tw2 tw2Var = this.b;
        switch (b) {
            case 0:
                tw2Var.f0();
                break;
            case 1:
                if (tw2Var.K) {
                    tw2Var.d.d.requestFocus();
                    bm.H3(tw2Var.d.d);
                    break;
                }
                break;
            default:
                tw2Var.presentFragment(gw1.da(tw2Var.I), true);
                break;
        }
    }
}
