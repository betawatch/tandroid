// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ to5 b;

    public /* synthetic */ io5(to5 to5Var, byte b) {
        this.a = b;
        this.b = to5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        to5 to5Var = this.b;
        switch (b) {
            case 0:
                to5Var.finishFragment();
                break;
            case 1:
                to5Var.s0();
                to5Var.o0();
                break;
            case 2:
                to5Var.getClass();
                to5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                to5Var.n.postOnAnimation(new io5(to5Var, (byte) 1));
                break;
        }
    }
}
