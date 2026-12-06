// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qy0 b;

    public /* synthetic */ dy0(qy0 qy0Var, byte b) {
        this.a = b;
        this.b = qy0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qy0 qy0Var = this.b;
        switch (b) {
            case 0:
                hy0 hy0Var = qy0Var.c;
                ul.D2(hy0Var);
                qy0Var.f1.getLayoutContainer().addView(hy0Var);
                break;
            case 1:
                qy0Var.dismiss();
                break;
            case 2:
                try {
                    qy0Var.E();
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 3:
                qy0Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    break;
                }
                break;
            case 4:
                qy0Var.dismiss();
                yt7.f(uic.t0).k(yt7.W2, new Object[0]);
                ul.f3(new hl6((byte) 18), 220L);
                break;
            default:
                qy0Var.b0 = true;
                qy0Var.c0 = true;
                break;
        }
    }
}
