// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg5 b;

    public /* synthetic */ bg5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mg5 mg5Var = this.b;
        switch (b) {
            case 0:
                mg5Var.finishFragment();
                break;
            case 1:
                mg5Var.k0();
                mg5Var.g0();
                break;
            case 2:
                mg5Var.getClass();
                mg5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                mg5Var.n.postOnAnimation(new bg5(mg5Var, (byte) 1));
                break;
        }
    }
}
