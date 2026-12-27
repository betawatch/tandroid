// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d01 b;

    public /* synthetic */ qz0(d01 d01Var, byte b) {
        this.a = b;
        this.b = d01Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d01 d01Var = this.b;
        switch (b) {
            case 0:
                uz0 uz0Var = d01Var.c;
                an.F2(uz0Var);
                d01Var.i1.getLayoutContainer().addView(uz0Var);
                break;
            case 1:
                d01Var.dismiss();
                break;
            case 2:
                try {
                    d01Var.C();
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 3:
                d01Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    break;
                }
                break;
            case 4:
                d01Var.dismiss();
                e38.f(mfe.w0).k(e38.W2, new Object[0]);
                an.i3(new w07((byte) 16), 220L);
                break;
            default:
                d01Var.e0 = true;
                d01Var.f0 = true;
                break;
        }
    }
}
