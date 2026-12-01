// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gf5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rf5 b;

    public /* synthetic */ gf5(rf5 rf5Var, byte b) {
        this.a = b;
        this.b = rf5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rf5 rf5Var = this.b;
        switch (b) {
            case 0:
                rf5Var.finishFragment();
                break;
            case 1:
                rf5Var.k0();
                rf5Var.g0();
                break;
            case 2:
                rf5Var.getClass();
                rf5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                rf5Var.n.postOnAnimation(new gf5(rf5Var, (byte) 1));
                break;
        }
    }
}
