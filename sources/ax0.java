// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ax0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nx0 b;

    public /* synthetic */ ax0(nx0 nx0Var, byte b) {
        this.a = b;
        this.b = nx0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nx0 nx0Var = this.b;
        switch (b) {
            case 0:
                ex0 ex0Var = nx0Var.c;
                gl.C2(ex0Var);
                nx0Var.i1.getLayoutContainer().addView(ex0Var);
                break;
            case 1:
                nx0Var.dismiss();
                break;
            case 2:
                try {
                    nx0Var.H();
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 3:
                nx0Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    break;
                }
                break;
            case 4:
                nx0Var.dismiss();
                ep7.f(pdc.t0).k(ep7.V2, new Object[0]);
                gl.e3(new uh6((byte) 18), 220L);
                break;
            default:
                nx0Var.c0 = true;
                nx0Var.d0 = true;
                break;
        }
    }
}
