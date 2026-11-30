// default package

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t98 b;

    public /* synthetic */ a88(t98 t98Var, byte b) {
        this.a = b;
        this.b = t98Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        t98 t98Var = this.b;
        switch (b) {
            case 0:
                t98Var.h0(true);
                break;
            case 1:
                t98Var.X0(false);
                ef7.e1().edit().putInt("taptostorysoundhint", ef7.e1().getInt("taptostorysoundhint", 0) + 1).apply();
                break;
            case 2:
                t98Var.Z1.setVisibility(8);
                break;
            case 3:
                if (!t98Var.z0.H0) {
                    t98Var.p3 = null;
                    if (t98Var.x0 == null) {
                        ni5 ni5Var = new ni5(t98Var.getContext(), 3);
                        ni5Var.o(1.0f, -22.0f);
                        t98Var.x0 = ni5Var;
                        ni5Var.i(fn2.o(fn2.f(0.13f, -16777216, -1), lq7.O3));
                        ni5 ni5Var2 = t98Var.x0;
                        ni5Var2.V = false;
                        ni5Var2.u(xd6.M0(2131746118, null));
                        t98Var.x0.setPadding(hl.M(8.0f), 0, hl.M(8.0f), hl.M(1.0f));
                        t98Var.S0.addView(t98Var.x0, rwe.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, t98Var.n2 ? 0.0f : 56.0f));
                    }
                    t98Var.x0.w();
                    qia.G(true);
                    break;
                }
                break;
            case 4:
                t98Var.K0();
                break;
            case 5:
                ((agb) t98Var.G1).b(true);
                break;
            case 6:
                t98Var.H0();
                break;
            case 7:
                t98Var.A3 = 0L;
                m88 m88Var = t98Var.R1;
                if (m88Var != null) {
                    m88Var.P(true);
                    t98Var.R1.K2();
                    t98Var.h0(true);
                    break;
                }
                break;
            case 8:
                Activity X = hl.X(t98Var.getContext());
                if (X != null) {
                    i58 i58Var = new i58(t98Var, X, (byte) 5);
                    jgb jgbVar = ((agb) t98Var.G1).d;
                    igb igbVar = jgbVar.A0;
                    if (igbVar != null) {
                        z = igbVar.release(i58Var);
                        jgbVar.A0 = null;
                    }
                    if (!z) {
                        hl.e3(i58Var, 80L);
                        break;
                    }
                }
                break;
            case 9:
                jgb jgbVar2 = ((agb) t98Var.G1).d;
                jgbVar2.i1 = false;
                jgbVar2.U();
                break;
            case 10:
                t98Var.E0(null);
                break;
            case 11:
                jgb jgbVar3 = t98Var.z0;
                if (jgbVar3 != null) {
                    jgbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            default:
                t98Var.J3 = true;
                t98Var.setActive(false);
                break;
        }
    }
}
