// default package

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class id8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf8 b;

    public /* synthetic */ id8(bf8 bf8Var, byte b) {
        this.a = b;
        this.b = bf8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        byte b2 = 1;
        bf8 bf8Var = this.b;
        switch (b) {
            case 0:
                bf8Var.b0(true);
                break;
            case 1:
                bf8Var.R0(false);
                gj7.g1().edit().putInt("taptostorysoundhint", gj7.g1().getInt("taptostorysoundhint", 0) + 1).apply();
                break;
            case 2:
                bf8Var.N1.setVisibility(8);
                break;
            case 3:
                if (!bf8Var.n0.K0) {
                    bf8Var.d3 = null;
                    if (bf8Var.l0 == null) {
                        ym5 ym5Var = new ym5(bf8Var.getContext(), 3);
                        ym5Var.p(1.0f, -22.0f);
                        bf8Var.l0 = ym5Var;
                        ym5Var.i(ro2.p(ro2.f(0.13f, -16777216, -1), yv7.P3));
                        ym5 ym5Var2 = bf8Var.l0;
                        ym5Var2.b0 = false;
                        ym5Var2.v(ki6.M0(2131745963, null));
                        bf8Var.l0.setPadding(nm.M(8.0f), 0, nm.M(8.0f), nm.M(1.0f));
                        bf8Var.G0.addView(bf8Var.l0, nqh.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, bf8Var.b2 ? 0.0f : 56.0f));
                    }
                    bf8Var.l0.y();
                    fna.I(true);
                    break;
                }
                break;
            case 4:
                bf8Var.E0();
                break;
            case 5:
                ((hkb) bf8Var.u1).b(true);
                break;
            case 6:
                bf8Var.B0();
                break;
            case 7:
                bf8Var.o3 = 0L;
                vd8 vd8Var = bf8Var.F1;
                if (vd8Var != null) {
                    vd8Var.Q(true);
                    bf8Var.F1.Q2();
                    bf8Var.b0(true);
                    break;
                }
                break;
            case 8:
                Activity X = nm.X(bf8Var.getContext());
                if (X != null) {
                    nd8 nd8Var = new nd8(bf8Var, X, b2);
                    qkb qkbVar = ((hkb) bf8Var.u1).d;
                    pkb pkbVar = qkbVar.D0;
                    if (pkbVar != null) {
                        z = pkbVar.release(nd8Var);
                        qkbVar.D0 = null;
                    }
                    if (!z) {
                        nm.i3(nd8Var, 80L);
                        break;
                    }
                }
                break;
            case 9:
                qkb qkbVar2 = ((hkb) bf8Var.u1).d;
                qkbVar2.l1 = false;
                qkbVar2.U();
                break;
            case 10:
                bf8Var.y0(null);
                break;
            case 11:
                qkb qkbVar3 = bf8Var.n0;
                if (qkbVar3 != null) {
                    qkbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            default:
                bf8Var.x3 = true;
                bf8Var.setActive(false);
                break;
        }
    }
}
