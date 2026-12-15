// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bj5 b;

    public /* synthetic */ qi5(bj5 bj5Var, byte b) {
        this.a = b;
        this.b = bj5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bj5 bj5Var = this.b;
        switch (b) {
            case 0:
                bj5Var.finishFragment();
                break;
            case 1:
                bj5Var.l0();
                bj5Var.h0();
                break;
            case 2:
                bj5Var.getClass();
                bj5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                bj5Var.n.postOnAnimation(new qi5(bj5Var, (byte) 1));
                break;
        }
    }
}
