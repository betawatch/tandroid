// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah5 b;

    public /* synthetic */ pg5(ah5 ah5Var, byte b) {
        this.a = b;
        this.b = ah5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ah5 ah5Var = this.b;
        switch (b) {
            case 0:
                ah5Var.finishFragment();
                break;
            case 1:
                ah5Var.k0();
                ah5Var.g0();
                break;
            case 2:
                ah5Var.getClass();
                ah5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                ah5Var.n.postOnAnimation(new pg5(ah5Var, (byte) 1));
                break;
        }
    }
}
