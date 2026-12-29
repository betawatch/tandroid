// default package

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class bf8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg8 b;

    public /* synthetic */ bf8(tg8 tg8Var, byte b) {
        this.a = b;
        this.b = tg8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        tg8 tg8Var = this.b;
        switch (b) {
            case 0:
                tg8Var.b0(true);
                break;
            case 1:
                tg8Var.R0(false);
                mk7.g1().edit().putInt("taptostorysoundhint", mk7.g1().getInt("taptostorysoundhint", 0) + 1).apply();
                break;
            case 2:
                tg8Var.N1.setVisibility(8);
                break;
            case 3:
                if (!tg8Var.n0.K0) {
                    tg8Var.d3 = null;
                    if (tg8Var.l0 == null) {
                        an5 an5Var = new an5(tg8Var.getContext(), 3);
                        an5Var.p(1.0f, -22.0f);
                        tg8Var.l0 = an5Var;
                        an5Var.i(so2.p(so2.f(0.13f, -16777216, -1), 240));
                        an5 an5Var2 = tg8Var.l0;
                        an5Var2.b0 = false;
                        an5Var2.v(fj6.M0(2131745930, null));
                        tg8Var.l0.setPadding(nm.M(8.0f), 0, nm.M(8.0f), nm.M(1.0f));
                        tg8Var.G0.addView(tg8Var.l0, euh.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, tg8Var.b2 ? 0.0f : 56.0f));
                    }
                    tg8Var.l0.y();
                    apa.I(true);
                    break;
                }
                break;
            case 4:
                tg8Var.E0();
                break;
            case 5:
                ((cmb) tg8Var.u1).b(true);
                break;
            case 6:
                tg8Var.B0();
                break;
            case 7:
                tg8Var.o3 = 0L;
                nf8 nf8Var = tg8Var.F1;
                if (nf8Var != null) {
                    nf8Var.Q(true);
                    tg8Var.F1.Q2();
                    tg8Var.b0(true);
                    break;
                }
                break;
            case 8:
                Activity X = nm.X(tg8Var.getContext());
                if (X != null) {
                    oc8 oc8Var = new oc8(tg8Var, X, (byte) 6);
                    lmb lmbVar = ((cmb) tg8Var.u1).d;
                    kmb kmbVar = lmbVar.D0;
                    if (kmbVar != null) {
                        z = kmbVar.release(oc8Var);
                        lmbVar.D0 = null;
                    }
                    if (!z) {
                        nm.i3(oc8Var, 80L);
                        break;
                    }
                }
                break;
            case 9:
                lmb lmbVar2 = ((cmb) tg8Var.u1).d;
                lmbVar2.l1 = false;
                lmbVar2.U();
                break;
            case 10:
                tg8Var.y0(null);
                break;
            case 11:
                lmb lmbVar3 = tg8Var.n0;
                if (lmbVar3 != null) {
                    lmbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            default:
                tg8Var.x3 = true;
                tg8Var.setActive(false);
                break;
        }
    }
}
