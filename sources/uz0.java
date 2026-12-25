// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class uz0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h01 b;

    public /* synthetic */ uz0(h01 h01Var, byte b) {
        this.a = b;
        this.b = h01Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h01 h01Var = this.b;
        switch (b) {
            case 0:
                yz0 yz0Var = h01Var.c;
                cn.F2(yz0Var);
                h01Var.i1.getLayoutContainer().addView(yz0Var);
                break;
            case 1:
                h01Var.dismiss();
                break;
            case 2:
                try {
                    h01Var.D();
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 3:
                h01Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    break;
                }
                break;
            case 4:
                h01Var.dismiss();
                v28.f(yuc.w0).k(v28.W2, new Object[0]);
                cn.h3(new sy6((byte) 17), 220L);
                break;
            default:
                h01Var.e0 = true;
                h01Var.f0 = true;
                break;
        }
    }
}
