// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class po5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap5 b;

    public /* synthetic */ po5(ap5 ap5Var, byte b) {
        this.a = b;
        this.b = ap5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ap5 ap5Var = this.b;
        switch (b) {
            case 0:
                ap5Var.finishFragment();
                break;
            case 1:
                ap5Var.r0();
                ap5Var.n0();
                break;
            case 2:
                ap5Var.getClass();
                ap5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                ap5Var.n.postOnAnimation(new po5(ap5Var, (byte) 1));
                break;
        }
    }
}
