// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
