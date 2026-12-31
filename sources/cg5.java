// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg5 b;

    public /* synthetic */ cg5(mg5 mg5Var, byte b) {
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
                mg5Var.r0();
                mg5Var.n0();
                break;
            case 2:
                mg5Var.getClass();
                mg5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                mg5Var.n.postOnAnimation(new cg5(mg5Var, (byte) 1));
                break;
        }
    }
}
