// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class so4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zo4 b;

    public /* synthetic */ so4(zo4 zo4Var, byte b) {
        this.a = b;
        this.b = zo4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zo4 zo4Var = this.b;
        switch (b) {
            case 0:
                zo4Var.t();
                if (zo4Var.b.g()) {
                    pl.f3(this, 500L);
                    break;
                }
                break;
            default:
                if (!zo4Var.b.B()) {
                    zo4Var.x = false;
                    zo4Var.q(false);
                    zo4Var.z = false;
                    break;
                } else {
                    pl.f3(this, 1500L);
                    break;
                }
        }
    }
}
