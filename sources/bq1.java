// default package

import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;

    public /* synthetic */ bq1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c8 c8Var;
        ns5 ns5Var;
        byte b = this.a;
        byte b2 = 8;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.Za = null;
                rx1Var.Ya = -1;
                View view = rx1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    break;
                }
                break;
            case 1:
                rx1Var.getClass();
                df dfVar = new df(3, rx1Var.Na, rx1Var.getParentActivity());
                rx1Var.zc = dfVar;
                dfVar.setOnShowListener(new no1(rx1Var, (byte) 1));
                rx1Var.zc.setOnCancelListener(rx1Var.Va);
                rx1Var.zc.r(500L);
                break;
            case 2:
                rx1Var.K9();
                break;
            case 3:
                rx1Var.C1.d(true);
                break;
            case 4:
                rx1Var.fd(false);
                break;
            case 5:
                rx1Var.g5();
                break;
            case 6:
                rx1Var.d6 = null;
                rx1Var.L6();
                break;
            case 7:
                rx1Var.d6 = null;
                rx1Var.L6();
                break;
            case 8:
                rx1Var.a = (rx1Var.a + 1) % 3;
                break;
            case 9:
                rx1Var.b = !rx1Var.b;
                break;
            case 10:
                rx1Var.Xc(true);
                rx1Var.Rd(true);
                x51.z(rx1Var, 4, 0, rx1Var.Na).j();
                break;
            case 11:
                rx1Var.pc = null;
                break;
            case 12:
                eu1 eu1Var = rx1Var.e0;
                if (eu1Var != null && rx1Var.Wd != null) {
                    boolean Z0 = eu1Var.Z0();
                    eu1 eu1Var2 = rx1Var.e0;
                    if (!Z0) {
                        eu1Var2.M1(false, false, false);
                        rx1Var.e0.n2();
                        ((bp0) rx1Var.Wd.b.c).a(true, true);
                        break;
                    } else {
                        eu1Var2.Q0(false);
                        an.J3(rx1Var.Wd.a);
                        ((bp0) rx1Var.Wd.b.c).a(false, true);
                        break;
                    }
                }
                break;
            case 13:
                rx1Var.Ua();
                break;
            case 14:
                rx1Var.T5(true);
                break;
            case 15:
                rx1Var.T5(true);
                break;
            case 16:
                rx1Var.T5(false);
                w19 w19Var = new w19((e) rx1Var, 24, true);
                w19Var.q0 = false;
                w19Var.J0 = new eo1(rx1Var, b2);
                w19Var.show();
                break;
            case 17:
                rx1Var.F6(false, true, 0.0f);
                break;
            case 18:
                rx1Var.H0.Q.clear();
                zv1 zv1Var = rx1Var.H0;
                zv1Var.P = false;
                zv1Var.J(true);
                rx1Var.Hc(false);
                break;
            case 19:
                rx1Var.W7();
                rx1Var.Y7();
                rx1Var.K5();
                rx1Var.M5();
                break;
            case 20:
                rx1Var.hb = false;
                rx1Var.vd();
                break;
            case 21:
                rx1Var.F6(false, true, 0.0f);
                break;
            case 22:
                rx1Var.F6(false, true, 0.0f);
                break;
            case 23:
                c8[] c8VarArr = rx1Var.t9;
                if (c8VarArr != null && c8VarArr.length > 0 && (c8Var = c8VarArr[0]) != null) {
                    c8Var.requestFocus();
                    rx1Var.t9[0].performAccessibilityAction(64, null);
                    rx1Var.t9[0].sendAccessibilityEvent(8);
                    break;
                }
                break;
            case 24:
                rx1Var.T5(true);
                sw2.v(null, 2131743419, x51.b0(rx1Var), R.raw.chats_infotip, 36);
                break;
            case 25:
                rx1Var.H0.Q.clear();
                zv1 zv1Var2 = rx1Var.H0;
                zv1Var2.P = false;
                zv1Var2.J(true);
                rx1Var.Hc(false);
                break;
            case 26:
                rx1Var.yd = 0;
                rx1Var.zd = false;
                rx1Var.E0.n1();
                break;
            case 27:
                hu1 hu1Var = rx1Var.k3;
                if ((hu1Var == null || hu1Var.getVisibility() != 0) && (ns5Var = rx1Var.P1) != null) {
                    ns5Var.y();
                    break;
                }
                break;
            case 28:
                rx1Var.D5();
                break;
            default:
                rx1Var.zd(0, rx1Var.m6 != 0 && SystemClock.elapsedRealtime() >= rx1Var.m6 + 150);
                break;
        }
    }
}
