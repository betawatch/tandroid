// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class to5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep5 b;

    public /* synthetic */ to5(ep5 ep5Var, byte b) {
        this.a = b;
        this.b = ep5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ep5 ep5Var = this.b;
        switch (b) {
            case 0:
                ep5Var.finishFragment();
                break;
            case 1:
                ep5Var.r0();
                ep5Var.n0();
                break;
            case 2:
                ep5Var.getClass();
                ep5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                ep5Var.n.postOnAnimation(new to5(ep5Var, (byte) 1));
                break;
        }
    }
}
