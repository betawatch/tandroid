// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cj5 b;

    public /* synthetic */ ri5(cj5 cj5Var, byte b) {
        this.a = b;
        this.b = cj5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cj5 cj5Var = this.b;
        switch (b) {
            case 0:
                cj5Var.finishFragment();
                break;
            case 1:
                cj5Var.l0();
                cj5Var.h0();
                break;
            case 2:
                cj5Var.getClass();
                cj5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                cj5Var.n.postOnAnimation(new ri5(cj5Var, (byte) 1));
                break;
        }
    }
}
