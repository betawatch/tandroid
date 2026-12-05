// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                    pl.G3(yv2Var.d.d);
                    break;
                }
                break;
            default:
                yv2Var.presentFragment(bw1.ga(yv2Var.I), true);
                break;
        }
    }
}
