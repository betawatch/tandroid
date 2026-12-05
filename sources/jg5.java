// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug5 b;

    public /* synthetic */ jg5(ug5 ug5Var, byte b) {
        this.a = b;
        this.b = ug5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ug5 ug5Var = this.b;
        switch (b) {
            case 0:
                ug5Var.finishFragment();
                break;
            case 1:
                ug5Var.k0();
                ug5Var.g0();
                break;
            case 2:
                ug5Var.getClass();
                ug5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                ug5Var.n.postOnAnimation(new jg5(ug5Var, (byte) 1));
                break;
        }
    }
}
