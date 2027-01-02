// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny0 b;

    public /* synthetic */ ay0(ny0 ny0Var, byte b) {
        this.a = b;
        this.b = ny0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ny0 ny0Var = this.b;
        switch (b) {
            case 0:
                ey0 ey0Var = ny0Var.c;
                pm.F2(ey0Var);
                ny0Var.i1.getLayoutContainer().addView(ey0Var);
                break;
            case 1:
                ny0Var.dismiss();
                break;
            case 2:
                try {
                    ny0Var.C();
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 3:
                ny0Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    break;
                }
                break;
            case 4:
                ny0Var.dismiss();
                jq7.f(yhf.w0).k(jq7.W2, new Object[0]);
                pm.i3(new ph6((byte) 20), 220L);
                break;
            default:
                ny0Var.e0 = true;
                ny0Var.f0 = true;
                break;
        }
    }
}
