// default package

import android.os.SystemClock;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class po1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;

    public /* synthetic */ po1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c8 c8Var;
        xl5 xl5Var;
        byte b = this.a;
        byte b2 = 8;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                hw1Var.getClass();
                ce ceVar = new ce(3, hw1Var.Ha, hw1Var.getParentActivity());
                hw1Var.rc = ceVar;
                ceVar.setOnShowListener(new bn1(hw1Var, (byte) 1));
                hw1Var.rc.setOnCancelListener(hw1Var.Pa);
                hw1Var.rc.r(500L);
                break;
            case 1:
                hw1Var.A9();
                break;
            case 2:
                hw1Var.y1.d(true);
                break;
            case 3:
                hw1Var.a5();
                break;
            case 4:
                hw1Var.Y5 = null;
                hw1Var.E6();
                break;
            case 5:
                hw1Var.Y5 = null;
                hw1Var.E6();
                break;
            case 6:
                hw1Var.Rc(false);
                break;
            case 7:
                hw1Var.a = (hw1Var.a + 1) % 3;
                break;
            case 8:
                hw1Var.b = !hw1Var.b;
                break;
            case 9:
                hw1Var.Jc(true);
                hw1Var.Bd(true);
                m41.z(hw1Var, 4, 0, hw1Var.Ha).j();
                break;
            case 10:
                hw1Var.jc = null;
                break;
            case 11:
                ws1 ws1Var = hw1Var.a0;
                if (ws1Var != null && hw1Var.Od != null) {
                    boolean T0 = ws1Var.T0();
                    ws1 ws1Var2 = hw1Var.a0;
                    if (!T0) {
                        ws1Var2.F1(false, false, false);
                        hw1Var.a0.g2();
                        ((on0) hw1Var.Od.b.b).a(true, true);
                        break;
                    } else {
                        ws1Var2.M0(false);
                        am.H3(hw1Var.Od.a);
                        ((on0) hw1Var.Od.b.b).a(false, true);
                        break;
                    }
                }
                break;
            case 12:
                hw1Var.Ka();
                break;
            case 13:
                hw1Var.N5(true);
                break;
            case 14:
                hw1Var.N5(true);
                break;
            case 15:
                hw1Var.N5(false);
                os8 os8Var = new os8((e) hw1Var, 24, true);
                os8Var.n0 = false;
                os8Var.G0 = new sm1(hw1Var, b2);
                os8Var.show();
                break;
            case 16:
                hw1Var.z6(false, true, 0.0f);
                break;
            case 17:
                hw1Var.z6(false, true, 0.0f);
                break;
            case 18:
                hw1Var.D0.N.clear();
                qu1 qu1Var = hw1Var.D0;
                qu1Var.M = false;
                qu1Var.J(true);
                hw1Var.uc(false);
                break;
            case 19:
                hw1Var.z6(false, true, 0.0f);
                break;
            case 20:
                hw1Var.O7();
                hw1Var.Q7();
                hw1Var.E5();
                hw1Var.G5();
                break;
            case 21:
                hw1Var.bb = false;
                hw1Var.fd();
                break;
            case 22:
                c8[] c8VarArr = hw1Var.m9;
                if (c8VarArr != null && c8VarArr.length > 0 && (c8Var = c8VarArr[0]) != null) {
                    c8Var.requestFocus();
                    hw1Var.m9[0].performAccessibilityAction(64, null);
                    hw1Var.m9[0].sendAccessibilityEvent(8);
                    break;
                }
                break;
            case 23:
                hw1Var.N5(true);
                ku2.u(null, 2131743544, m41.b0(hw1Var), R.raw.chats_infotip, 36);
                break;
            case 24:
                hw1Var.D0.N.clear();
                qu1 qu1Var2 = hw1Var.D0;
                qu1Var2.M = false;
                qu1Var2.J(true);
                hw1Var.uc(false);
                break;
            case 25:
                hw1Var.qd = 0;
                hw1Var.rd = false;
                hw1Var.A0.m1();
                break;
            case 26:
                zs1 zs1Var = hw1Var.g3;
                if ((zs1Var == null || zs1Var.getVisibility() != 0) && (xl5Var = hw1Var.L1) != null) {
                    xl5Var.w();
                    break;
                }
                break;
            case 27:
                hw1Var.x5();
                break;
            case 28:
                hw1Var.jd(0, hw1Var.h6 != 0 && SystemClock.elapsedRealtime() >= hw1Var.h6 + 150);
                break;
            default:
                hw1Var.d6 = null;
                if (hw1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hw1Var.Ha, hw1Var.getParentActivity());
                    boolean T = ve2.T(hw1Var.e);
                    ce ceVar2 = alertDialog$Builder.a;
                    if (!T || hw1Var.e.megagroup) {
                        ceVar2.U = jh6.M0(2131748813, null);
                        ceVar2.S = jh6.M0(2131748812, null);
                    } else {
                        ceVar2.U = jh6.M0(2131748815, null);
                        ceVar2.S = jh6.M0(2131748814, null);
                    }
                    alertDialog$Builder.j(jh6.M0(2131748811, null), new pm1(hw1Var, (byte) 5));
                    alertDialog$Builder.g(jh6.M0(2131752564, null), new pm1(hw1Var, (byte) 6));
                    hw1Var.showDialog(ceVar2);
                    break;
                }
                break;
        }
    }
}
