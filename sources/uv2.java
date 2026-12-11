// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw2 b;

    public /* synthetic */ uv2(gw2 gw2Var, byte b) {
        this.a = b;
        this.b = gw2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gw2 gw2Var = this.b;
        switch (b) {
            case 0:
                gw2Var.f0();
                break;
            case 1:
                if (gw2Var.K) {
                    gw2Var.d.d.requestFocus();
                    am.H3(gw2Var.d.d);
                    break;
                }
                break;
            default:
                gw2Var.presentFragment(hw1.ha(gw2Var.I), true);
                break;
        }
    }
}
