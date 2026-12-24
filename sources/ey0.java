// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ry0 b;

    public /* synthetic */ ey0(ry0 ry0Var, byte b) {
        this.a = b;
        this.b = ry0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ry0 ry0Var = this.b;
        switch (b) {
            case 0:
                iy0 iy0Var = ry0Var.c;
                bm.F2(iy0Var);
                ry0Var.f1.getLayoutContainer().addView(iy0Var);
                break;
            case 1:
                ry0Var.dismiss();
                break;
            case 2:
                try {
                    ry0Var.E();
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 3:
                ry0Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    break;
                }
                break;
            case 4:
                ry0Var.dismiss();
                xw7.f(znc.t0).k(xw7.W2, new Object[0]);
                bm.h3(new ft6((byte) 17), 220L);
                break;
            default:
                ry0Var.b0 = true;
                ry0Var.c0 = true;
                break;
        }
    }
}
