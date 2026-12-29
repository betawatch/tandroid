// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj5 b;

    public /* synthetic */ bj5(lj5 lj5Var, byte b) {
        this.a = b;
        this.b = lj5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lj5 lj5Var = this.b;
        switch (b) {
            case 0:
                lj5Var.finishFragment();
                break;
            case 1:
                lj5Var.s0();
                lj5Var.o0();
                break;
            case 2:
                lj5Var.getClass();
                lj5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                lj5Var.n.postOnAnimation(new bj5(lj5Var, (byte) 1));
                break;
        }
    }
}
