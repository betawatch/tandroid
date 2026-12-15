// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zi5 b;

    public /* synthetic */ oi5(zi5 zi5Var, byte b) {
        this.a = b;
        this.b = zi5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zi5 zi5Var = this.b;
        switch (b) {
            case 0:
                zi5Var.finishFragment();
                break;
            case 1:
                zi5Var.l0();
                zi5Var.h0();
                break;
            case 2:
                zi5Var.getClass();
                zi5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                zi5Var.n.postOnAnimation(new oi5(zi5Var, (byte) 1));
                break;
        }
    }
}
