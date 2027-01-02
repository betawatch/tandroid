// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;

    public /* synthetic */ uh3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                dk3Var.fragmentView.dispatchTouchEvent(pm.S());
                break;
            case 1:
                dk3Var.presentFragment(new ThemeActivity(1));
                break;
            case 2:
                dk3Var.getMessagesController().b5(dk3Var.E3(), false);
                break;
            case 3:
                if (LaunchActivity.R() != null) {
                    dk3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            case 4:
                ck3[] ck3VarArr = dk3Var.i0;
                if (ck3VarArr != null) {
                    for (ck3 ck3Var : ck3VarArr) {
                        ck3Var.a.requestLayout();
                    }
                }
                dk3Var.y5();
                View view = dk3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 5:
                mj3 mj3Var = dk3Var.G0;
                if (mj3Var == null || !mj3Var.E0) {
                    dk3Var.b0.r.getText().clear();
                    pm.x1(dk3Var.b0.r);
                    dk3Var.b0.r.clearFocus();
                    dk3Var.c0.b(false);
                    break;
                } else {
                    mj3Var.R(false);
                    break;
                }
            case 6:
                if (dk3Var.W0 != 10) {
                    dk3Var.I3(false);
                }
                if (!dk3Var.P || !dk3Var.C3().H()) {
                    dk3Var.Z4(true, true);
                    break;
                } else {
                    dk3Var.I0.h();
                    break;
                }
                break;
            case 7:
                r92 r92Var = dk3Var.D1;
                if (r92Var != null) {
                    r92Var.d();
                }
                dk3Var.V2();
                dk3Var.W2();
                si3 si3Var = dk3Var.H1;
                if (si3Var != null) {
                    si3Var.setTranslationY(-dk3Var.w.d());
                    break;
                }
                break;
            case 8:
                dk3Var.E4();
                break;
            case 9:
                dk3Var.c4();
                break;
            case 10:
                dk3Var.getNotificationCenter().k(24, new Object[0]);
                break;
            case 11:
                dk3Var.p3();
                break;
            case 12:
                dk3Var.A5();
                break;
            case 13:
                dk3Var.Y3();
                break;
            case 14:
                dk3Var.T3();
                break;
            case 15:
                dk3Var.getMessagesController().A4(0L, "SETUP_LOGIN_EMAIL");
                break;
            case 16:
                yh5 yh5Var = dk3Var.u0;
                if (yh5Var != null) {
                    yh5Var.f(true);
                }
                dk3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            case 17:
                dk3Var.i0[0].a.requestLayout();
                aj3 aj3Var = dk3Var.K3;
                n6f n6fVar = (aj3Var == null || !(aj3Var.getFragment() instanceof n6f)) ? null : (n6f) dk3Var.K3.getFragment();
                if (n6fVar != null) {
                    n6fVar.K0();
                }
                dk3Var.j3(false);
                dk3Var.y5();
                mj3 mj3Var2 = dk3Var.G0;
                if (mj3Var2 != null) {
                    mj3Var2.invalidate();
                    break;
                }
                break;
            case 18:
                dk3Var.I5();
                break;
            default:
                w31.e();
                dk3Var.presentFragment(new SessionsActivity(0));
                break;
        }
    }
}
