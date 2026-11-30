// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te5 b;

    public /* synthetic */ ie5(te5 te5Var, byte b) {
        this.a = b;
        this.b = te5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        te5 te5Var = this.b;
        switch (b) {
            case 0:
                te5Var.finishFragment();
                break;
            case 1:
                te5Var.j0();
                te5Var.f0();
                break;
            case 2:
                te5Var.getClass();
                te5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                te5Var.n.postOnAnimation(new ie5(te5Var, (byte) 1));
                break;
        }
    }
}
