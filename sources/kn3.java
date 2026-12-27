// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp3 b;

    public /* synthetic */ kn3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                zp3Var.fragmentView.dispatchTouchEvent(an.S());
                break;
            case 1:
                zp3Var.presentFragment(new ThemeActivity(1));
                break;
            case 2:
                zp3Var.getMessagesController().d5(zp3Var.E3(), false);
                break;
            case 3:
                if (LaunchActivity.R() != null) {
                    zp3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            case 4:
                yp3[] yp3VarArr = zp3Var.i0;
                if (yp3VarArr != null) {
                    for (yp3 yp3Var : yp3VarArr) {
                        yp3Var.a.requestLayout();
                    }
                }
                zp3Var.w5();
                View view = zp3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 5:
                gp3 gp3Var = zp3Var.G0;
                if (gp3Var == null || !gp3Var.E0) {
                    zp3Var.b0.r.getText().clear();
                    an.x1(zp3Var.b0.r);
                    zp3Var.b0.r.clearFocus();
                    zp3Var.c0.b(false);
                    break;
                } else {
                    gp3Var.R(false);
                    break;
                }
            case 6:
                if (zp3Var.W0 != 10) {
                    zp3Var.I3(false);
                }
                if (!zp3Var.P || !zp3Var.C3().H()) {
                    zp3Var.Z4(true, true);
                    break;
                } else {
                    zp3Var.I0.h();
                    break;
                }
                break;
            case 7:
                wd2 wd2Var = zp3Var.D1;
                if (wd2Var != null) {
                    wd2Var.d();
                }
                zp3Var.V2();
                zp3Var.W2();
                jo3 jo3Var = zp3Var.H1;
                if (jo3Var != null) {
                    jo3Var.setTranslationY(-zp3Var.w.d());
                    break;
                }
                break;
            case 8:
                zp3Var.E4();
                break;
            case 9:
                zp3Var.c4();
                break;
            case 10:
                zp3Var.getNotificationCenter().k(24, new Object[0]);
                break;
            case 11:
                zp3Var.p3();
                break;
            case 12:
                zp3Var.y5();
                break;
            case 13:
                zp3Var.Y3();
                break;
            case 14:
                zp3Var.T3();
                break;
            case 15:
                zp3Var.getMessagesController().C4(0L, "SETUP_LOGIN_EMAIL");
                break;
            case 16:
                ns5 ns5Var = zp3Var.u0;
                if (ns5Var != null) {
                    ns5Var.f(true);
                }
                zp3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            case 17:
                zp3Var.i0[0].a.requestLayout();
                ro3 ro3Var = zp3Var.K3;
                u3e u3eVar = (ro3Var == null || !(ro3Var.getFragment() instanceof u3e)) ? null : (u3e) zp3Var.K3.getFragment();
                if (u3eVar != null) {
                    u3eVar.K0();
                }
                zp3Var.j3(false);
                zp3Var.w5();
                gp3 gp3Var2 = zp3Var.G0;
                if (gp3Var2 != null) {
                    gp3Var2.invalidate();
                    break;
                }
                break;
            case 18:
                zp3Var.G5();
                break;
            default:
                q51.e();
                zp3Var.presentFragment(new SessionsActivity(0));
                break;
        }
    }
}
