// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej5 b;

    public /* synthetic */ ti5(ej5 ej5Var, byte b) {
        this.a = b;
        this.b = ej5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ej5 ej5Var = this.b;
        switch (b) {
            case 0:
                ej5Var.finishFragment();
                break;
            case 1:
                ej5Var.l0();
                ej5Var.h0();
                break;
            case 2:
                ej5Var.getClass();
                ej5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                ej5Var.n.postOnAnimation(new ti5(ej5Var, (byte) 1));
                break;
        }
    }
}
