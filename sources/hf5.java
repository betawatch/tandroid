// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hf5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sf5 b;

    public /* synthetic */ hf5(sf5 sf5Var, byte b) {
        this.a = b;
        this.b = sf5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sf5 sf5Var = this.b;
        switch (b) {
            case 0:
                sf5Var.finishFragment();
                break;
            case 1:
                sf5Var.j0();
                sf5Var.f0();
                break;
            case 2:
                sf5Var.getClass();
                sf5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                sf5Var.n.postOnAnimation(new hf5(sf5Var, (byte) 1));
                break;
        }
    }
}
