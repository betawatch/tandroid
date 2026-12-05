// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u38 b;

    public /* synthetic */ q38(u38 u38Var, byte b) {
        this.a = b;
        this.b = u38Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u38 u38Var = this.b;
        switch (b) {
            case 0:
                u38Var.c = null;
                vp8 vp8Var = u38Var.a;
                if (vp8Var != null) {
                    vp8Var.c0();
                    break;
                }
                break;
            default:
                u38Var.b();
                break;
        }
    }
}
