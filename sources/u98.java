// default package

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob8 b;

    public /* synthetic */ u98(ob8 ob8Var, byte b) {
        this.a = b;
        this.b = ob8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        ob8 ob8Var = this.b;
        switch (b) {
            case 0:
                ob8Var.j0(true);
                break;
            case 1:
                ob8Var.Z0(false);
                ah7.e1().edit().putInt("taptostorysoundhint", ah7.e1().getInt("taptostorysoundhint", 0) + 1).apply();
                break;
            case 2:
                ob8Var.d2.setVisibility(8);
                break;
            case 3:
                if (!ob8Var.D0.H0) {
                    ob8Var.t3 = null;
                    if (ob8Var.B0 == null) {
                        gk5 gk5Var = new gk5(ob8Var.getContext(), 3);
                        gk5Var.o(1.0f, -22.0f);
                        ob8Var.B0 = gk5Var;
                        gk5Var.i(mo2.o(mo2.f(0.13f, -16777216, -1), es7.O3));
                        gk5 gk5Var2 = ob8Var.B0;
                        gk5Var2.V = false;
                        gk5Var2.u(qf6.M0(2131746113, null));
                        ob8Var.B0.setPadding(pl.M(8.0f), 0, pl.M(8.0f), pl.M(1.0f));
                        ob8Var.W0.addView(ob8Var.B0, sye.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, ob8Var.r2 ? 0.0f : 56.0f));
                    }
                    ob8Var.B0.w();
                    mka.G(true);
                    break;
                }
                break;
            case 4:
                ob8Var.M0();
                break;
            case 5:
                ((yhb) ob8Var.K1).b(true);
                break;
            case 6:
                ob8Var.J0();
                break;
            case 7:
                ob8Var.E3 = 0L;
                ga8 ga8Var = ob8Var.V1;
                if (ga8Var != null) {
                    ga8Var.Q(true);
                    ob8Var.V1.I2();
                    ob8Var.j0(true);
                    break;
                }
                break;
            case 8:
                Activity X = pl.X(ob8Var.getContext());
                if (X != null) {
                    d78 d78Var = new d78(ob8Var, X, (byte) 5);
                    hib hibVar = ((yhb) ob8Var.K1).d;
                    gib gibVar = hibVar.A0;
                    if (gibVar != null) {
                        z = gibVar.release(d78Var);
                        hibVar.A0 = null;
                    }
                    if (!z) {
                        pl.f3(d78Var, 80L);
                        break;
                    }
                }
                break;
            case 9:
                hib hibVar2 = ((yhb) ob8Var.K1).d;
                hibVar2.i1 = false;
                hibVar2.U();
                break;
            case 10:
                ob8Var.G0(null);
                break;
            case 11:
                hib hibVar3 = ob8Var.D0;
                if (hibVar3 != null) {
                    hibVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            default:
                ob8Var.N3 = true;
                ob8Var.setActive(false);
                break;
        }
    }
}
