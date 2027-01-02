// default package

import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;

    public /* synthetic */ sn1(ku1 ku1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c8 c8Var;
        yh5 yh5Var;
        byte b = this.a;
        byte b2 = 8;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                ku1Var.Za = null;
                ku1Var.Ya = -1;
                View view = ku1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    break;
                }
                break;
            case 1:
                ku1Var.getClass();
                bf bfVar = new bf(3, ku1Var.Na, ku1Var.getParentActivity());
                ku1Var.zc = bfVar;
                bfVar.setOnShowListener(new dm1(ku1Var, (byte) 1));
                ku1Var.zc.setOnCancelListener(ku1Var.Va);
                ku1Var.zc.r(500L);
                break;
            case 2:
                ku1Var.K9();
                break;
            case 3:
                ku1Var.C1.d(true);
                break;
            case 4:
                ku1Var.g5();
                break;
            case 5:
                ku1Var.d6 = null;
                ku1Var.L6();
                break;
            case 6:
                ku1Var.d6 = null;
                ku1Var.L6();
                break;
            case 7:
                ku1Var.hd(false);
                break;
            case 8:
                ku1Var.a = (ku1Var.a + 1) % 3;
                break;
            case 9:
                ku1Var.b = !ku1Var.b;
                break;
            case 10:
                ku1Var.Zc(true);
                ku1Var.Td(true);
                d41.z(ku1Var, 4, 0, ku1Var.Na).j();
                break;
            case 11:
                ku1Var.pc = null;
                break;
            case 12:
                pr1 pr1Var = ku1Var.e0;
                if (pr1Var != null && ku1Var.Wd != null) {
                    boolean a1 = pr1Var.a1();
                    pr1 pr1Var2 = ku1Var.e0;
                    if (!a1) {
                        pr1Var2.N1(false, false, false);
                        ku1Var.e0.o2();
                        ((wn0) ku1Var.Wd.b.b).a(true, true);
                        break;
                    } else {
                        pr1Var2.R0(false);
                        pm.J3(ku1Var.Wd.a);
                        ((wn0) ku1Var.Wd.b.b).a(false, true);
                        break;
                    }
                }
                break;
            case 13:
                ku1Var.Ua();
                break;
            case 14:
                ku1Var.T5(true);
                break;
            case 15:
                ku1Var.T5(true);
                break;
            case 16:
                ku1Var.T5(false);
                gn8 gn8Var = new gn8((e) ku1Var, 24, true);
                gn8Var.q0 = false;
                gn8Var.J0 = new ul1(ku1Var, b2);
                gn8Var.show();
                break;
            case 17:
                c8[] c8VarArr = ku1Var.t9;
                if (c8VarArr != null && c8VarArr.length > 0 && (c8Var = c8VarArr[0]) != null) {
                    c8Var.requestFocus();
                    ku1Var.t9[0].performAccessibilityAction(64, null);
                    ku1Var.t9[0].sendAccessibilityEvent(8);
                    break;
                }
                break;
            case 18:
                ku1Var.F6(false, true, 0.0f);
                break;
            case 19:
                ku1Var.F6(false, true, 0.0f);
                break;
            case 20:
                ku1Var.W7();
                ku1Var.Y7();
                ku1Var.K5();
                ku1Var.M5();
                break;
            case 21:
                ku1Var.hb = false;
                ku1Var.xd();
                break;
            case 22:
                ku1Var.H0.Q.clear();
                et1 et1Var = ku1Var.H0;
                et1Var.P = false;
                et1Var.J(true);
                ku1Var.Jc(false);
                break;
            case 23:
                ku1Var.F6(false, true, 0.0f);
                break;
            case 24:
                ku1Var.T5(true);
                sr2.u(null, 2131743321, d41.b0(ku1Var), R.raw.chats_infotip, 36);
                break;
            case 25:
                ku1Var.H0.Q.clear();
                et1 et1Var2 = ku1Var.H0;
                et1Var2.P = false;
                et1Var2.J(true);
                ku1Var.Jc(false);
                break;
            case 26:
                ku1Var.yd = 0;
                ku1Var.zd = false;
                ku1Var.E0.n1();
                break;
            case 27:
                qq1 qq1Var = ku1Var.k3;
                if ((qq1Var == null || qq1Var.getVisibility() != 0) && (yh5Var = ku1Var.P1) != null) {
                    yh5Var.y();
                    break;
                }
                break;
            case 28:
                ku1Var.D5();
                break;
            default:
                ku1Var.Bd(0, ku1Var.m6 != 0 && SystemClock.elapsedRealtime() >= ku1Var.m6 + 150);
                break;
        }
    }
}
