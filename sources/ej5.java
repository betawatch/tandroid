// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ej5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj5 b;

    public /* synthetic */ ej5(pj5 pj5Var, byte b) {
        this.a = b;
        this.b = pj5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pj5 pj5Var = this.b;
        switch (b) {
            case 0:
                pj5Var.finishFragment();
                break;
            case 1:
                pj5Var.k0();
                pj5Var.g0();
                break;
            case 2:
                pj5Var.getClass();
                pj5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                pj5Var.n.postOnAnimation(new ej5(pj5Var, (byte) 1));
                break;
        }
    }
}
