// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm3 b;

    public /* synthetic */ lj3(bm3 bm3Var, byte b) {
        this.a = b;
        this.b = bm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                bm3Var.fragmentView.dispatchTouchEvent(bm.S());
                break;
            case 1:
                bm3Var.presentFragment(new ThemeActivity(1));
                break;
            case 2:
                bm3Var.getMessagesController().X4(bm3Var.w3(), false);
                break;
            case 3:
                if (LaunchActivity.Q() != null) {
                    bm3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            case 4:
                am3[] am3VarArr = bm3Var.f0;
                if (am3VarArr != null) {
                    for (am3 am3Var : am3VarArr) {
                        am3Var.a.requestLayout();
                    }
                }
                bm3Var.o5();
                View view = bm3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 5:
                il3 il3Var = bm3Var.D0;
                if (il3Var == null || !il3Var.B0) {
                    bm3Var.Y.r.getText().clear();
                    bm.w1(bm3Var.Y.r);
                    bm3Var.Y.r.clearFocus();
                    bm3Var.Z.b(false);
                    break;
                } else {
                    il3Var.R(false);
                    break;
                }
            case 6:
                if (bm3Var.T0 != 10) {
                    bm3Var.A3(false);
                }
                if (!bm3Var.M || !bm3Var.u3().H()) {
                    bm3Var.R4(true, true);
                    break;
                } else {
                    bm3Var.F0.h();
                    break;
                }
                break;
            case 7:
                yb2 yb2Var = bm3Var.A1;
                if (yb2Var != null) {
                    yb2Var.d();
                }
                bm3Var.N2();
                bm3Var.O2();
                lk3 lk3Var = bm3Var.E1;
                if (lk3Var != null) {
                    lk3Var.setTranslationY(-bm3Var.w.d());
                    break;
                }
                break;
            case 8:
                bm3Var.w4();
                break;
            case 9:
                bm3Var.U3();
                break;
            case 10:
                bm3Var.getNotificationCenter().k(24, new Object[0]);
                break;
            case 11:
                bm3Var.h3();
                break;
            case 12:
                bm3Var.q5();
                break;
            case 13:
                bm3Var.Q3();
                break;
            case 14:
                bm3Var.L3();
                break;
            case 15:
                bm3Var.getMessagesController().w4(0L, "SETUP_LOGIN_EMAIL");
                break;
            case 16:
                yl5 yl5Var = bm3Var.r0;
                if (yl5Var != null) {
                    yl5Var.f(true);
                }
                bm3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            case 17:
                bm3Var.f0[0].a.requestLayout();
                tk3 tk3Var = bm3Var.H3;
                f8c f8cVar = (tk3Var == null || !(tk3Var.getFragment() instanceof f8c)) ? null : (f8c) bm3Var.H3.getFragment();
                if (f8cVar != null) {
                    f8cVar.C0();
                }
                bm3Var.b3(false);
                bm3Var.o5();
                il3 il3Var2 = bm3Var.D0;
                if (il3Var2 != null) {
                    il3Var2.invalidate();
                    break;
                }
                break;
            case 18:
                bm3Var.y5();
                break;
            default:
                e41.e();
                bm3Var.presentFragment(new SessionsActivity(0));
                break;
        }
    }
}
