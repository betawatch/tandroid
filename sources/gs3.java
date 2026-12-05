// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs3 b;

    public /* synthetic */ gs3(hs3 hs3Var, byte b) {
        this.a = b;
        this.b = hs3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hs3 hs3Var = this.b;
        switch (b) {
            case 0:
                if (hs3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) hs3Var.getParent()).removeView(hs3Var);
                    break;
                }
                break;
            default:
                hs3Var.a();
                break;
        }
    }
}
