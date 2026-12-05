// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk8 b;

    public /* synthetic */ kk8(mk8 mk8Var, byte b) {
        this.a = b;
        this.b = mk8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mk8 mk8Var = this.b;
        switch (b) {
            case 0:
                mk8Var.d.a(false);
                break;
            default:
                Runnable runnable = mk8Var.I;
                mk8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = mk8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
