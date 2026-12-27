// default package

import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;

    public /* synthetic */ aq1(qx1 qx1Var, byte b) {
        this.a = b;
        this.b = qx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c8 c8Var;
        ls5 ls5Var;
        byte b = this.a;
        byte b2 = 8;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                qx1Var.Za = null;
                qx1Var.Ya = -1;
                View view = qx1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    break;
                }
                break;
            case 1:
                qx1Var.getClass();
                df dfVar = new df(3, qx1Var.Na, qx1Var.getParentActivity());
                qx1Var.zc = dfVar;
                dfVar.setOnShowListener(new mo1(qx1Var, (byte) 1));
                qx1Var.zc.setOnCancelListener(qx1Var.Va);
                qx1Var.zc.r(500L);
                break;
            case 2:
                qx1Var.K9();
                break;
            case 3:
                qx1Var.C1.d(true);
                break;
            case 4:
                qx1Var.fd(false);
                break;
            case 5:
                qx1Var.g5();
                break;
            case 6:
                qx1Var.d6 = null;
                qx1Var.L6();
                break;
            case 7:
                qx1Var.d6 = null;
                qx1Var.L6();
                break;
            case 8:
                qx1Var.a = (qx1Var.a + 1) % 3;
                break;
            case 9:
                qx1Var.b = !qx1Var.b;
                break;
            case 10:
                qx1Var.Xc(true);
                qx1Var.Rd(true);
                w51.z(qx1Var, 4, 0, qx1Var.Na).j();
                break;
            case 11:
                qx1Var.pc = null;
                break;
            case 12:
                du1 du1Var = qx1Var.e0;
                if (du1Var != null && qx1Var.Wd != null) {
                    boolean Z0 = du1Var.Z0();
                    du1 du1Var2 = qx1Var.e0;
                    if (!Z0) {
                        du1Var2.M1(false, false, false);
                        qx1Var.e0.n2();
                        ((bp0) qx1Var.Wd.b.c).a(true, true);
                        break;
                    } else {
                        du1Var2.Q0(false);
                        an.J3(qx1Var.Wd.a);
                        ((bp0) qx1Var.Wd.b.c).a(false, true);
                        break;
                    }
                }
                break;
            case 13:
                qx1Var.Ua();
                break;
            case 14:
                qx1Var.T5(true);
                break;
            case 15:
                qx1Var.T5(true);
                break;
            case 16:
                qx1Var.T5(false);
                w09 w09Var = new w09((e) qx1Var, 24, true);
                w09Var.q0 = false;
                w09Var.J0 = new do1(qx1Var, b2);
                w09Var.show();
                break;
            case 17:
                qx1Var.F6(false, true, 0.0f);
                break;
            case 18:
                qx1Var.H0.Q.clear();
                yv1 yv1Var = qx1Var.H0;
                yv1Var.P = false;
                yv1Var.J(true);
                qx1Var.Hc(false);
                break;
            case 19:
                qx1Var.W7();
                qx1Var.Y7();
                qx1Var.K5();
                qx1Var.M5();
                break;
            case 20:
                qx1Var.hb = false;
                qx1Var.vd();
                break;
            case 21:
                qx1Var.F6(false, true, 0.0f);
                break;
            case 22:
                qx1Var.F6(false, true, 0.0f);
                break;
            case 23:
                c8[] c8VarArr = qx1Var.t9;
                if (c8VarArr != null && c8VarArr.length > 0 && (c8Var = c8VarArr[0]) != null) {
                    c8Var.requestFocus();
                    qx1Var.t9[0].performAccessibilityAction(64, null);
                    qx1Var.t9[0].sendAccessibilityEvent(8);
                    break;
                }
                break;
            case 24:
                qx1Var.T5(true);
                rw2.v(null, 2131743419, w51.b0(qx1Var), R.raw.chats_infotip, 36);
                break;
            case 25:
                qx1Var.H0.Q.clear();
                yv1 yv1Var2 = qx1Var.H0;
                yv1Var2.P = false;
                yv1Var2.J(true);
                qx1Var.Hc(false);
                break;
            case 26:
                qx1Var.yd = 0;
                qx1Var.zd = false;
                qx1Var.E0.n1();
                break;
            case 27:
                gu1 gu1Var = qx1Var.k3;
                if ((gu1Var == null || gu1Var.getVisibility() != 0) && (ls5Var = qx1Var.P1) != null) {
                    ls5Var.y();
                    break;
                }
                break;
            case 28:
                qx1Var.D5();
                break;
            default:
                qx1Var.zd(0, qx1Var.m6 != 0 && SystemClock.elapsedRealtime() >= qx1Var.m6 + 150);
                break;
        }
    }
}
