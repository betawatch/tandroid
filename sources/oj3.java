// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ak3 b;

    public /* synthetic */ oj3(ak3 ak3Var, byte b) {
        this.a = b;
        this.b = ak3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ak3 ak3Var = this.b;
        switch (b) {
            case 0:
                ak3Var.p(true, false);
                break;
            case 1:
                an5 an5Var = ak3Var.N;
                if (an5Var != null) {
                    an5Var.f(true);
                }
                ak3Var.i0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                ak3Var.c();
                break;
        }
    }
}
