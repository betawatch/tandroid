// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kx4 b;

    public /* synthetic */ hx4(kx4 kx4Var, byte b) {
        this.a = b;
        this.b = kx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kx4 kx4Var = this.b;
        switch (b) {
            case 0:
                kx4Var.dismiss();
                break;
            default:
                kx4Var.z0();
                break;
        }
    }
}
