// default package

import android.os.SystemClock;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class un1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;

    public /* synthetic */ un1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a8 a8Var;
        lj5 lj5Var;
        byte b = this.a;
        byte b2 = 8;
        byte b3 = 4;
        byte b4 = 3;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.Nc(false);
                break;
            case 1:
                ov1Var.Y4();
                break;
            case 2:
                ov1Var.a = (ov1Var.a + 1) % 3;
                break;
            case 3:
                ov1Var.b = !ov1Var.b;
                break;
            case 4:
                ov1Var.Y5 = null;
                ov1Var.C6();
                break;
            case 5:
                ov1Var.Y5 = null;
                ov1Var.C6();
                break;
            case 6:
                ov1Var.getClass();
                hd hdVar = new hd(3, ov1Var.Da, ov1Var.getParentActivity());
                ov1Var.ic = hdVar;
                hdVar.setOnShowListener(new fm1(ov1Var, (byte) 1));
                ov1Var.ic.setOnCancelListener(ov1Var.La);
                ov1Var.ic.q(500L);
                break;
            case 7:
                ov1Var.finishFragment();
                break;
            case 8:
                ov1Var.Fc(true);
                ov1Var.wd(true);
                p31.z(ov1Var, 4, 0, ov1Var.Da).j();
                break;
            case 9:
                ov1Var.ac = null;
                break;
            case 10:
                as1 as1Var = ov1Var.a0;
                if (as1Var != null && ov1Var.Cd != null) {
                    boolean U0 = as1Var.U0();
                    as1 as1Var2 = ov1Var.a0;
                    if (!U0) {
                        as1Var2.G1(false, false, false);
                        ov1Var.a0.h2();
                        ((qm0) ov1Var.Cd.b.b).a(true, true);
                        break;
                    } else {
                        as1Var2.N0(false);
                        gl.F3(ov1Var.Cd.a);
                        ((qm0) ov1Var.Cd.b.b).a(false, true);
                        break;
                    }
                }
                break;
            case 11:
                ov1Var.Ia();
                break;
            case 12:
                ov1Var.L5(true);
                break;
            case 13:
                ov1Var.L5(true);
                break;
            case 14:
                ov1Var.L5(false);
                np8 np8Var = new np8((e) ov1Var, 24, true);
                np8Var.n0 = false;
                np8Var.G0 = new yl1(ov1Var, b2);
                np8Var.show();
                break;
            case 15:
                ov1Var.x6(false, true, 0.0f);
                break;
            case 16:
                a8[] a8VarArr = ov1Var.m9;
                if (a8VarArr != null && a8VarArr.length > 0 && (a8Var = a8VarArr[0]) != null) {
                    a8Var.requestFocus();
                    ov1Var.m9[0].performAccessibilityAction(64, null);
                    ov1Var.m9[0].sendAccessibilityEvent(8);
                    break;
                }
                break;
            case 17:
                ov1Var.M7();
                ov1Var.O7();
                ov1Var.C5();
                ov1Var.E5();
                break;
            case 18:
                ov1Var.D0.N.clear();
                xt1 xt1Var = ov1Var.D0;
                xt1Var.M = false;
                xt1Var.J(true);
                ov1Var.qc(false);
                break;
            case 19:
                ov1Var.x6(false, true, 0.0f);
                break;
            case 20:
                ov1Var.x6(false, true, 0.0f);
                break;
            case 21:
                ov1Var.L5(true);
                et2.u(null, 2131743617, p31.b0(ov1Var), R.raw.chats_infotip, 36);
                break;
            case 22:
                ov1Var.D0.N.clear();
                xt1 xt1Var2 = ov1Var.D0;
                xt1Var2.M = false;
                xt1Var2.J(true);
                ov1Var.qc(false);
                break;
            case 23:
                ov1Var.hd = 0;
                ov1Var.id = false;
                ov1Var.A0.l1();
                break;
            case 24:
                ov1Var.Xa = false;
                ov1Var.ad();
                break;
            case 25:
                ds1 ds1Var = ov1Var.g3;
                if ((ds1Var == null || ds1Var.getVisibility() != 0) && (lj5Var = ov1Var.L1) != null) {
                    lj5Var.w();
                    break;
                }
                break;
            case 26:
                ov1Var.v5();
                break;
            case 27:
                ov1Var.ed(0, ov1Var.h6 != 0 && SystemClock.elapsedRealtime() >= ov1Var.h6 + 150);
                break;
            case 28:
                ov1Var.d6 = null;
                if (ov1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ov1Var.Da, ov1Var.getParentActivity());
                    boolean T = ae2.T(ov1Var.e);
                    hd hdVar2 = alertDialog$Builder.a;
                    if (!T || ov1Var.e.megagroup) {
                        hdVar2.U = ve6.M0(2131748829, null);
                        hdVar2.S = ve6.M0(2131748828, null);
                    } else {
                        hdVar2.U = ve6.M0(2131748831, null);
                        hdVar2.S = ve6.M0(2131748830, null);
                    }
                    alertDialog$Builder.j(ve6.M0(2131748827, null), new ip1(ov1Var, b4));
                    alertDialog$Builder.g(ve6.M0(2131752562, null), new ip1(ov1Var, b3));
                    ov1Var.showDialog(hdVar2);
                    break;
                }
                break;
            default:
                ov1Var.j5();
                break;
        }
    }
}
