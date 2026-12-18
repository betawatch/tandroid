// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp3 b;

    public /* synthetic */ lm3(bp3 bp3Var, byte b) {
        this.a = b;
        this.b = bp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bp3 bp3Var = this.b;
        switch (b) {
            case 0:
                bp3Var.fragmentView.dispatchTouchEvent(cm.S());
                break;
            case 1:
                bp3Var.presentFragment(new ThemeActivity(1));
                break;
            case 2:
                bp3Var.getMessagesController().X4(bp3Var.E3(), false);
                break;
            case 3:
                if (LaunchActivity.Q() != null) {
                    bp3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            case 4:
                ap3[] ap3VarArr = bp3Var.i0;
                if (ap3VarArr != null) {
                    for (ap3 ap3Var : ap3VarArr) {
                        ap3Var.a.requestLayout();
                    }
                }
                bp3Var.x5();
                View view = bp3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 5:
                io3 io3Var = bp3Var.G0;
                if (io3Var == null || !io3Var.E0) {
                    bp3Var.b0.r.getText().clear();
                    cm.w1(bp3Var.b0.r);
                    bp3Var.b0.r.clearFocus();
                    bp3Var.c0.b(false);
                    break;
                } else {
                    io3Var.R(false);
                    break;
                }
            case 6:
                if (bp3Var.W0 != 10) {
                    bp3Var.I3(false);
                }
                if (!bp3Var.P || !bp3Var.C3().H()) {
                    bp3Var.Z4(true, true);
                    break;
                } else {
                    bp3Var.I0.h();
                    break;
                }
                break;
            case 7:
                dd2 dd2Var = bp3Var.D1;
                if (dd2Var != null) {
                    dd2Var.d();
                }
                bp3Var.V2();
                bp3Var.W2();
                ln3 ln3Var = bp3Var.H1;
                if (ln3Var != null) {
                    ln3Var.setTranslationY(-bp3Var.w.d());
                    break;
                }
                break;
            case 8:
                bp3Var.E4();
                break;
            case 9:
                bp3Var.c4();
                break;
            case 10:
                bp3Var.getNotificationCenter().k(24, new Object[0]);
                break;
            case 11:
                bp3Var.p3();
                break;
            case 12:
                bp3Var.z5();
                break;
            case 13:
                bp3Var.Y3();
                break;
            case 14:
                bp3Var.T3();
                break;
            case 15:
                bp3Var.getMessagesController().w4(0L, "SETUP_LOGIN_EMAIL");
                break;
            case 16:
                pr5 pr5Var = bp3Var.u0;
                if (pr5Var != null) {
                    pr5Var.f(true);
                }
                bp3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            case 17:
                bp3Var.i0[0].a.requestLayout();
                tn3 tn3Var = bp3Var.K3;
                lic licVar = (tn3Var == null || !(tn3Var.getFragment() instanceof lic)) ? null : (lic) bp3Var.K3.getFragment();
                if (licVar != null) {
                    licVar.K0();
                }
                bp3Var.j3(false);
                bp3Var.x5();
                io3 io3Var2 = bp3Var.G0;
                if (io3Var2 != null) {
                    io3Var2.invalidate();
                    break;
                }
                break;
            case 18:
                bp3Var.H5();
                break;
            default:
                w41.e();
                bp3Var.presentFragment(new SessionsActivity(0));
                break;
        }
    }
}
