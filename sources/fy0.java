// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy0 b;

    public /* synthetic */ fy0(sy0 sy0Var, byte b) {
        this.a = b;
        this.b = sy0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sy0 sy0Var = this.b;
        switch (b) {
            case 0:
                jy0 jy0Var = sy0Var.c;
                pm.F2(jy0Var);
                sy0Var.i1.getLayoutContainer().addView(jy0Var);
                break;
            case 1:
                sy0Var.dismiss();
                break;
            case 2:
                try {
                    sy0Var.C();
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 3:
                sy0Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    break;
                }
                break;
            case 4:
                sy0Var.dismiss();
                ws7.f(zhf.w0).k(ws7.W2, new Object[0]);
                pm.i3(new uj6((byte) 20), 220L);
                break;
            default:
                sy0Var.e0 = true;
                sy0Var.f0 = true;
                break;
        }
    }
}
