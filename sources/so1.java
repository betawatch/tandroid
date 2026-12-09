// default package

import android.os.SystemClock;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;

    public /* synthetic */ so1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c8 c8Var;
        yl5 yl5Var;
        byte b = this.a;
        byte b2 = 8;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.getClass();
                de deVar = new de(3, kw1Var.Da, kw1Var.getParentActivity());
                kw1Var.nc = deVar;
                deVar.setOnShowListener(new en1(kw1Var, (byte) 1));
                kw1Var.nc.setOnCancelListener(kw1Var.La);
                kw1Var.nc.r(500L);
                break;
            case 1:
                kw1Var.z9();
                break;
            case 2:
                kw1Var.y1.d(true);
                break;
            case 3:
                kw1Var.Z4();
                break;
            case 4:
                kw1Var.Y5 = null;
                kw1Var.D6();
                break;
            case 5:
                kw1Var.Y5 = null;
                kw1Var.D6();
                break;
            case 6:
                kw1Var.Qc(false);
                break;
            case 7:
                kw1Var.a = (kw1Var.a + 1) % 3;
                break;
            case 8:
                kw1Var.b = !kw1Var.b;
                break;
            case 9:
                kw1Var.Ic(true);
                kw1Var.Ad(true);
                m41.z(kw1Var, 4, 0, kw1Var.Da).j();
                break;
            case 10:
                kw1Var.fc = null;
                break;
            case 11:
                ys1 ys1Var = kw1Var.a0;
                if (ys1Var != null && kw1Var.Kd != null) {
                    boolean T0 = ys1Var.T0();
                    ys1 ys1Var2 = kw1Var.a0;
                    if (!T0) {
                        ys1Var2.F1(false, false, false);
                        kw1Var.a0.g2();
                        ((nn0) kw1Var.Kd.b.b).a(true, true);
                        break;
                    } else {
                        ys1Var2.M0(false);
                        bm.H3(kw1Var.Kd.a);
                        ((nn0) kw1Var.Kd.b.b).a(false, true);
                        break;
                    }
                }
                break;
            case 12:
                kw1Var.Ja();
                break;
            case 13:
                kw1Var.M5(true);
                break;
            case 14:
                kw1Var.M5(true);
                break;
            case 15:
                kw1Var.M5(false);
                ys8 ys8Var = new ys8((e) kw1Var, 24, true);
                ys8Var.n0 = false;
                ys8Var.G0 = new vm1(kw1Var, b2);
                ys8Var.show();
                break;
            case 16:
                kw1Var.y6(false, true, 0.0f);
                break;
            case 17:
                kw1Var.y6(false, true, 0.0f);
                break;
            case 18:
                kw1Var.D0.N.clear();
                tu1 tu1Var = kw1Var.D0;
                tu1Var.M = false;
                tu1Var.J(true);
                kw1Var.tc(false);
                break;
            case 19:
                kw1Var.y6(false, true, 0.0f);
                break;
            case 20:
                kw1Var.N7();
                kw1Var.P7();
                kw1Var.D5();
                kw1Var.F5();
                break;
            case 21:
                kw1Var.Xa = false;
                kw1Var.ed();
                break;
            case 22:
                c8[] c8VarArr = kw1Var.m9;
                if (c8VarArr != null && c8VarArr.length > 0 && (c8Var = c8VarArr[0]) != null) {
                    c8Var.requestFocus();
                    kw1Var.m9[0].performAccessibilityAction(64, null);
                    kw1Var.m9[0].sendAccessibilityEvent(8);
                    break;
                }
                break;
            case 23:
                kw1Var.M5(true);
                lu2.u(null, 2131743558, m41.b0(kw1Var), R.raw.chats_infotip, 36);
                break;
            case 24:
                kw1Var.D0.N.clear();
                tu1 tu1Var2 = kw1Var.D0;
                tu1Var2.M = false;
                tu1Var2.J(true);
                kw1Var.tc(false);
                break;
            case 25:
                kw1Var.md = 0;
                kw1Var.nd = false;
                kw1Var.A0.m1();
                break;
            case 26:
                bt1 bt1Var = kw1Var.g3;
                if ((bt1Var == null || bt1Var.getVisibility() != 0) && (yl5Var = kw1Var.L1) != null) {
                    yl5Var.w();
                    break;
                }
                break;
            case 27:
                kw1Var.w5();
                break;
            case 28:
                kw1Var.id(0, kw1Var.h6 != 0 && SystemClock.elapsedRealtime() >= kw1Var.h6 + 150);
                break;
            default:
                kw1Var.d6 = null;
                if (kw1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kw1Var.Da, kw1Var.getParentActivity());
                    boolean T = we2.T(kw1Var.e);
                    de deVar2 = alertDialog$Builder.a;
                    if (!T || kw1Var.e.megagroup) {
                        deVar2.U = kh6.M0(2131748821, null);
                        deVar2.S = kh6.M0(2131748820, null);
                    } else {
                        deVar2.U = kh6.M0(2131748823, null);
                        deVar2.S = kh6.M0(2131748822, null);
                    }
                    alertDialog$Builder.j(kh6.M0(2131748819, null), new sm1(kw1Var, (byte) 5));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), new sm1(kw1Var, (byte) 6));
                    kw1Var.showDialog(deVar2);
                    break;
                }
                break;
        }
    }
}
