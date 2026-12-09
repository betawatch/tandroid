// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class th5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ei5 b;

    public /* synthetic */ th5(ei5 ei5Var, byte b) {
        this.a = b;
        this.b = ei5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ei5 ei5Var = this.b;
        switch (b) {
            case 0:
                ei5Var.finishFragment();
                break;
            case 1:
                ei5Var.k0();
                ei5Var.g0();
                break;
            case 2:
                ei5Var.getClass();
                ei5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                ei5Var.n.postOnAnimation(new th5(ei5Var, (byte) 1));
                break;
        }
    }
}
