// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qy0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz0 b;

    public /* synthetic */ qy0(dz0 dz0Var, byte b) {
        this.a = b;
        this.b = dz0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dz0 dz0Var = this.b;
        switch (b) {
            case 0:
                uy0 uy0Var = dz0Var.c;
                nm.F2(uy0Var);
                dz0Var.i1.getLayoutContainer().addView(uy0Var);
                break;
            case 1:
                dz0Var.dismiss();
                break;
            case 2:
                try {
                    dz0Var.C();
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 3:
                dz0Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    break;
                }
                break;
            case 4:
                dz0Var.dismiss();
                yv7.f(b6f.w0).k(yv7.W2, new Object[0]);
                nm.i3(new yt6((byte) 16), 220L);
                break;
            default:
                dz0Var.e0 = true;
                dz0Var.f0 = true;
                break;
        }
    }
}
