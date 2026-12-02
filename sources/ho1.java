// default package

import android.os.SystemClock;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ ho1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a8 a8Var;
        fk5 fk5Var;
        byte b = this.a;
        byte b2 = 8;
        byte b3 = 4;
        byte b4 = 3;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.Pc(false);
                break;
            case 1:
                bw1Var.Z4();
                break;
            case 2:
                bw1Var.a = (bw1Var.a + 1) % 3;
                break;
            case 3:
                bw1Var.b = !bw1Var.b;
                break;
            case 4:
                bw1Var.Y5 = null;
                bw1Var.D6();
                break;
            case 5:
                bw1Var.Y5 = null;
                bw1Var.D6();
                break;
            case 6:
                bw1Var.getClass();
                pd pdVar = new pd(3, bw1Var.Da, bw1Var.getParentActivity());
                bw1Var.ic = pdVar;
                pdVar.setOnShowListener(new sm1(bw1Var, (byte) 1));
                bw1Var.ic.setOnCancelListener(bw1Var.La);
                bw1Var.ic.q(500L);
                break;
            case 7:
                bw1Var.finishFragment();
                break;
            case 8:
                bw1Var.Hc(true);
                bw1Var.yd(true);
                b41.z(bw1Var, 4, 0, bw1Var.Da).j();
                break;
            case 9:
                bw1Var.ac = null;
                break;
            case 10:
                ns1 ns1Var = bw1Var.a0;
                if (ns1Var != null && bw1Var.Cd != null) {
                    boolean U0 = ns1Var.U0();
                    ns1 ns1Var2 = bw1Var.a0;
                    if (!U0) {
                        ns1Var2.G1(false, false, false);
                        bw1Var.a0.h2();
                        ((cn0) bw1Var.Cd.b.b).a(true, true);
                        break;
                    } else {
                        ns1Var2.N0(false);
                        ol.F3(bw1Var.Cd.a);
                        ((cn0) bw1Var.Cd.b.b).a(false, true);
                        break;
                    }
                }
                break;
            case 11:
                bw1Var.Ja();
                break;
            case 12:
                bw1Var.M5(true);
                break;
            case 13:
                bw1Var.M5(true);
                break;
            case 14:
                bw1Var.M5(false);
                dq8 dq8Var = new dq8((e) bw1Var, 24, true);
                dq8Var.n0 = false;
                dq8Var.G0 = new lm1(bw1Var, b2);
                dq8Var.show();
                break;
            case 15:
                bw1Var.y6(false, true, 0.0f);
                break;
            case 16:
                a8[] a8VarArr = bw1Var.m9;
                if (a8VarArr != null && a8VarArr.length > 0 && (a8Var = a8VarArr[0]) != null) {
                    a8Var.requestFocus();
                    bw1Var.m9[0].performAccessibilityAction(64, null);
                    bw1Var.m9[0].sendAccessibilityEvent(8);
                    break;
                }
                break;
            case 17:
                bw1Var.N7();
                bw1Var.P7();
                bw1Var.D5();
                bw1Var.F5();
                break;
            case 18:
                bw1Var.D0.N.clear();
                ku1 ku1Var = bw1Var.D0;
                ku1Var.M = false;
                ku1Var.J(true);
                bw1Var.sc(false);
                break;
            case 19:
                bw1Var.y6(false, true, 0.0f);
                break;
            case 20:
                bw1Var.y6(false, true, 0.0f);
                break;
            case 21:
                bw1Var.M5(true);
                wt2.v(null, 2131743611, b41.b0(bw1Var), R.raw.chats_infotip, 36);
                break;
            case 22:
                bw1Var.D0.N.clear();
                ku1 ku1Var2 = bw1Var.D0;
                ku1Var2.M = false;
                ku1Var2.J(true);
                bw1Var.sc(false);
                break;
            case 23:
                bw1Var.hd = 0;
                bw1Var.id = false;
                bw1Var.A0.m1();
                break;
            case 24:
                bw1Var.Xa = false;
                bw1Var.cd();
                break;
            case 25:
                qs1 qs1Var = bw1Var.g3;
                if ((qs1Var == null || qs1Var.getVisibility() != 0) && (fk5Var = bw1Var.L1) != null) {
                    fk5Var.w();
                    break;
                }
                break;
            case 26:
                bw1Var.w5();
                break;
            case 27:
                bw1Var.gd(0, bw1Var.h6 != 0 && SystemClock.elapsedRealtime() >= bw1Var.h6 + 150);
                break;
            case 28:
                bw1Var.d6 = null;
                if (bw1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var.Da, bw1Var.getParentActivity());
                    boolean T = ne2.T(bw1Var.e);
                    pd pdVar2 = alertDialog$Builder.a;
                    if (!T || bw1Var.e.megagroup) {
                        pdVar2.U = pf6.M0(2131748829, null);
                        pdVar2.S = pf6.M0(2131748828, null);
                    } else {
                        pdVar2.U = pf6.M0(2131748831, null);
                        pdVar2.S = pf6.M0(2131748830, null);
                    }
                    alertDialog$Builder.j(pf6.M0(2131748827, null), new vp1(bw1Var, b4));
                    alertDialog$Builder.g(pf6.M0(2131752562, null), new vp1(bw1Var, b3));
                    bw1Var.showDialog(pdVar2);
                    break;
                }
                break;
            default:
                bw1Var.k5();
                break;
        }
    }
}
