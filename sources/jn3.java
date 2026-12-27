// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp3 b;

    public /* synthetic */ jn3(yp3 yp3Var, byte b) {
        this.a = b;
        this.b = yp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yp3 yp3Var = this.b;
        switch (b) {
            case 0:
                yp3Var.fragmentView.dispatchTouchEvent(an.S());
                break;
            case 1:
                yp3Var.presentFragment(new ThemeActivity(1));
                break;
            case 2:
                yp3Var.getMessagesController().d5(yp3Var.E3(), false);
                break;
            case 3:
                if (LaunchActivity.R() != null) {
                    yp3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            case 4:
                xp3[] xp3VarArr = yp3Var.i0;
                if (xp3VarArr != null) {
                    for (xp3 xp3Var : xp3VarArr) {
                        xp3Var.a.requestLayout();
                    }
                }
                yp3Var.w5();
                View view = yp3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 5:
                fp3 fp3Var = yp3Var.G0;
                if (fp3Var == null || !fp3Var.E0) {
                    yp3Var.b0.r.getText().clear();
                    an.x1(yp3Var.b0.r);
                    yp3Var.b0.r.clearFocus();
                    yp3Var.c0.b(false);
                    break;
                } else {
                    fp3Var.R(false);
                    break;
                }
            case 6:
                if (yp3Var.W0 != 10) {
                    yp3Var.I3(false);
                }
                if (!yp3Var.P || !yp3Var.C3().H()) {
                    yp3Var.Z4(true, true);
                    break;
                } else {
                    yp3Var.I0.h();
                    break;
                }
                break;
            case 7:
                vd2 vd2Var = yp3Var.D1;
                if (vd2Var != null) {
                    vd2Var.d();
                }
                yp3Var.V2();
                yp3Var.W2();
                io3 io3Var = yp3Var.H1;
                if (io3Var != null) {
                    io3Var.setTranslationY(-yp3Var.w.d());
                    break;
                }
                break;
            case 8:
                yp3Var.E4();
                break;
            case 9:
                yp3Var.c4();
                break;
            case 10:
                yp3Var.getNotificationCenter().k(24, new Object[0]);
                break;
            case 11:
                yp3Var.p3();
                break;
            case 12:
                yp3Var.y5();
                break;
            case 13:
                yp3Var.Y3();
                break;
            case 14:
                yp3Var.T3();
                break;
            case 15:
                yp3Var.getMessagesController().C4(0L, "SETUP_LOGIN_EMAIL");
                break;
            case 16:
                ls5 ls5Var = yp3Var.u0;
                if (ls5Var != null) {
                    ls5Var.f(true);
                }
                yp3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            case 17:
                yp3Var.i0[0].a.requestLayout();
                qo3 qo3Var = yp3Var.K3;
                h2e h2eVar = (qo3Var == null || !(qo3Var.getFragment() instanceof h2e)) ? null : (h2e) yp3Var.K3.getFragment();
                if (h2eVar != null) {
                    h2eVar.K0();
                }
                yp3Var.j3(false);
                yp3Var.w5();
                fp3 fp3Var2 = yp3Var.G0;
                if (fp3Var2 != null) {
                    fp3Var2.invalidate();
                    break;
                }
                break;
            case 18:
                yp3Var.G5();
                break;
            default:
                p51.e();
                yp3Var.presentFragment(new SessionsActivity(0));
                break;
        }
    }
}
