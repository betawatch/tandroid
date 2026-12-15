// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
