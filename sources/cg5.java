// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ng5 b;

    public /* synthetic */ cg5(ng5 ng5Var, byte b) {
        this.a = b;
        this.b = ng5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ng5 ng5Var = this.b;
        switch (b) {
            case 0:
                ng5Var.finishFragment();
                break;
            case 1:
                ng5Var.k0();
                ng5Var.g0();
                break;
            case 2:
                ng5Var.getClass();
                ng5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                ng5Var.n.postOnAnimation(new cg5(ng5Var, (byte) 1));
                break;
        }
    }
}
