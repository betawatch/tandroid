// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv2 b;

    public /* synthetic */ mv2(yv2 yv2Var, byte b) {
        this.a = b;
        this.b = yv2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yv2 yv2Var = this.b;
        switch (b) {
            case 0:
                yv2Var.e0();
                break;
            case 1:
                if (yv2Var.K) {
                    yv2Var.d.d.requestFocus();
                    ol.F3(yv2Var.d.d);
                    break;
                }
                break;
            default:
                yv2Var.presentFragment(bw1.ga(yv2Var.I), true);
                break;
        }
    }
}
