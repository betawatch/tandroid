// default package

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class kb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd8 b;

    public /* synthetic */ kb8(dd8 dd8Var, byte b) {
        this.a = b;
        this.b = dd8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        dd8 dd8Var = this.b;
        switch (b) {
            case 0:
                dd8Var.b0(true);
                break;
            case 1:
                dd8Var.R0(false);
                qh7.e1().edit().putInt("taptostorysoundhint", qh7.e1().getInt("taptostorysoundhint", 0) + 1).apply();
                break;
            case 2:
                dd8Var.J1.setVisibility(8);
                break;
            case 3:
                if (!dd8Var.j0.H0) {
                    dd8Var.Z2 = null;
                    if (dd8Var.h0 == null) {
                        uk5 uk5Var = new uk5(dd8Var.getContext(), 3);
                        uk5Var.o(1.0f, -22.0f);
                        dd8Var.h0 = uk5Var;
                        uk5Var.i(qo2.o(qo2.f(0.13f, -16777216, -1), yt7.O3));
                        uk5 uk5Var2 = dd8Var.h0;
                        uk5Var2.V = false;
                        uk5Var2.u(fg6.M0(2131746074, null));
                        dd8Var.h0.setPadding(ul.M(8.0f), 0, ul.M(8.0f), ul.M(1.0f));
                        dd8Var.C0.addView(dd8Var.h0, n0f.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, dd8Var.X1 ? 0.0f : 56.0f));
                    }
                    dd8Var.h0.w();
                    fma.G(true);
                    break;
                }
                break;
            case 4:
                dd8Var.E0();
                break;
            case 5:
                ((ujb) dd8Var.q1).b(true);
                break;
            case 6:
                dd8Var.B0();
                break;
            case 7:
                dd8Var.k3 = 0L;
                wb8 wb8Var = dd8Var.B1;
                if (wb8Var != null) {
                    wb8Var.Q(true);
                    dd8Var.B1.H2();
                    dd8Var.b0(true);
                    break;
                }
                break;
            case 8:
                Activity X = ul.X(dd8Var.getContext());
                if (X != null) {
                    b58 b58Var = new b58(dd8Var, X, (byte) 15);
                    dkb dkbVar = ((ujb) dd8Var.q1).d;
                    ckb ckbVar = dkbVar.A0;
                    if (ckbVar != null) {
                        z = ckbVar.release(b58Var);
                        dkbVar.A0 = null;
                    }
                    if (!z) {
                        ul.f3(b58Var, 80L);
                        break;
                    }
                }
                break;
            case 9:
                dkb dkbVar2 = ((ujb) dd8Var.q1).d;
                dkbVar2.i1 = false;
                dkbVar2.U();
                break;
            case 10:
                dd8Var.y0(null);
                break;
            case 11:
                dkb dkbVar3 = dd8Var.j0;
                if (dkbVar3 != null) {
                    dkbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            default:
                dd8Var.t3 = true;
                dd8Var.setActive(false);
                break;
        }
    }
}
