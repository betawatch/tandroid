// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn5 b;

    public /* synthetic */ mn5(xn5 xn5Var, byte b) {
        this.a = b;
        this.b = xn5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xn5 xn5Var = this.b;
        switch (b) {
            case 0:
                xn5Var.finishFragment();
                break;
            case 1:
                xn5Var.r0();
                xn5Var.n0();
                break;
            case 2:
                xn5Var.getClass();
                xn5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                xn5Var.n.postOnAnimation(new mn5(xn5Var, (byte) 1));
                break;
        }
    }
}
