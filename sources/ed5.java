// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd5 b;

    public /* synthetic */ ed5(pd5 pd5Var, byte b) {
        this.a = b;
        this.b = pd5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pd5 pd5Var = this.b;
        switch (b) {
            case 0:
                pd5Var.finishFragment();
                break;
            case 1:
                pd5Var.i0();
                pd5Var.e0();
                break;
            case 2:
                pd5Var.getClass();
                pd5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                pd5Var.n.postOnAnimation(new ed5(pd5Var, (byte) 1));
                break;
        }
    }
}
