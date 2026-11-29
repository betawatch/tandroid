// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ae5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ le5 b;

    public /* synthetic */ ae5(le5 le5Var, byte b) {
        this.a = b;
        this.b = le5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        le5 le5Var = this.b;
        switch (b) {
            case 0:
                le5Var.finishFragment();
                break;
            case 1:
                le5Var.k0();
                le5Var.g0();
                break;
            case 2:
                le5Var.getClass();
                le5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                le5Var.n.postOnAnimation(new ae5(le5Var, (byte) 1));
                break;
        }
    }
}
