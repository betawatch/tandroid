// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wl3 b;

    public /* synthetic */ kl6(wl3 wl3Var, byte b) {
        this.a = b;
        this.b = wl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl3 wl3Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new kl6(wl3Var, (byte) 1));
                break;
            default:
                wl3Var.a("CANCELLED");
                break;
        }
    }
}
