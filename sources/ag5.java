// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lg5 b;

    public /* synthetic */ ag5(lg5 lg5Var, byte b) {
        this.a = b;
        this.b = lg5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lg5 lg5Var = this.b;
        switch (b) {
            case 0:
                lg5Var.finishFragment();
                break;
            case 1:
                lg5Var.k0();
                lg5Var.g0();
                break;
            case 2:
                lg5Var.getClass();
                lg5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                lg5Var.n.postOnAnimation(new ag5(lg5Var, (byte) 1));
                break;
        }
    }
}
