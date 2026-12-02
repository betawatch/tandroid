// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk3 b;

    public /* synthetic */ hi3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                yk3Var.fragmentView.dispatchTouchEvent(gl.S());
                break;
            case 1:
                yk3Var.presentFragment(new ThemeActivity(1));
                break;
            case 2:
                yk3Var.getMessagesController().W4(yk3Var.x3(), false);
                break;
            case 3:
                if (LaunchActivity.Q() != null) {
                    yk3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            case 4:
                xk3[] xk3VarArr = yk3Var.f0;
                if (xk3VarArr != null) {
                    for (xk3 xk3Var : xk3VarArr) {
                        xk3Var.a.requestLayout();
                    }
                }
                yk3Var.o5();
                View view = yk3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 5:
                fk3 fk3Var = yk3Var.D0;
                if (fk3Var == null || !fk3Var.B0) {
                    yk3Var.Y.r.getText().clear();
                    gl.u1(yk3Var.Y.r);
                    yk3Var.Y.r.clearFocus();
                    yk3Var.Z.b(false);
                    break;
                } else {
                    fk3Var.R(false);
                    break;
                }
            case 6:
                if (yk3Var.T0 != 10) {
                    yk3Var.B3(false);
                }
                if (!yk3Var.M || !yk3Var.v3().H()) {
                    yk3Var.R4(true, true);
                    break;
                } else {
                    yk3Var.F0.h();
                    break;
                }
                break;
            case 7:
                bb2 bb2Var = yk3Var.A1;
                if (bb2Var != null) {
                    bb2Var.d();
                }
                yk3Var.O2();
                yk3Var.P2();
                ij3 ij3Var = yk3Var.E1;
                if (ij3Var != null) {
                    ij3Var.setTranslationY(-yk3Var.w.d());
                    break;
                }
                break;
            case 8:
                yk3Var.w4();
                break;
            case 9:
                yk3Var.U3();
                break;
            case 10:
                yk3Var.getNotificationCenter().k(24, new Object[0]);
                break;
            case 11:
                yk3Var.i3();
                break;
            case 12:
                yk3Var.q5();
                break;
            case 13:
                yk3Var.Q3();
                break;
            case 14:
                yk3Var.L3();
                break;
            case 15:
                yk3Var.getMessagesController().v4(0L, "SETUP_LOGIN_EMAIL");
                break;
            case 16:
                kj5 kj5Var = yk3Var.r0;
                if (kj5Var != null) {
                    kj5Var.f(true);
                }
                yk3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            case 17:
                yk3Var.f0[0].a.requestLayout();
                qj3 qj3Var = yk3Var.H3;
                y4c y4cVar = (qj3Var == null || !(qj3Var.getFragment() instanceof y4c)) ? null : (y4c) yk3Var.H3.getFragment();
                if (y4cVar != null) {
                    y4cVar.C0();
                }
                yk3Var.c3(false);
                yk3Var.o5();
                fk3 fk3Var2 = yk3Var.D0;
                if (fk3Var2 != null) {
                    fk3Var2.invalidate();
                    break;
                }
                break;
            case 18:
                yk3Var.y5();
                break;
            default:
                h31.e();
                yk3Var.presentFragment(new SessionsActivity(0));
                break;
        }
    }
}
