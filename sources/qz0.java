// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                    lk4.g(e, true);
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
                q28.f(aee.w0).k(q28.W2, new Object[0]);
                an.i3(new i07((byte) 16), 220L);
                break;
            default:
                d01Var.e0 = true;
                d01Var.f0 = true;
                break;
        }
    }
}
