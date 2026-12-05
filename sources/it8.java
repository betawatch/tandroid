// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class it8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt8 b;

    public /* synthetic */ it8(nt8 nt8Var, byte b) {
        this.a = b;
        this.b = nt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nt8 nt8Var = this.b;
        switch (b) {
            case 0:
                tl2 tl2Var = nt8Var.h;
                if (tl2Var != null) {
                    tl2Var.close();
                    break;
                }
                break;
            default:
                nt8Var.a();
                break;
        }
    }
}
