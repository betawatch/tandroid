// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vo5 b;

    public /* synthetic */ ko5(vo5 vo5Var, byte b) {
        this.a = b;
        this.b = vo5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vo5 vo5Var = this.b;
        switch (b) {
            case 0:
                vo5Var.finishFragment();
                break;
            case 1:
                vo5Var.s0();
                vo5Var.o0();
                break;
            case 2:
                vo5Var.getClass();
                vo5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                vo5Var.n.postOnAnimation(new ko5(vo5Var, (byte) 1));
                break;
        }
    }
}
