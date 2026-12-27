// default package

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ml8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn8 b;

    public /* synthetic */ ml8(fn8 fn8Var, byte b) {
        this.a = b;
        this.b = fn8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        fn8 fn8Var = this.b;
        switch (b) {
            case 0:
                fn8Var.b0(true);
                break;
            case 1:
                fn8Var.R0(false);
                kq7.g1().edit().putInt("taptostorysoundhint", kq7.g1().getInt("taptostorysoundhint", 0) + 1).apply();
                break;
            case 2:
                fn8Var.N1.setVisibility(8);
                break;
            case 3:
                if (!fn8Var.n0.K0) {
                    fn8Var.d3 = null;
                    if (fn8Var.l0 == null) {
                        ns5 ns5Var = new ns5(fn8Var.getContext(), 3);
                        ns5Var.p(1.0f, -22.0f);
                        fn8Var.l0 = ns5Var;
                        ns5Var.i(gr2.p(gr2.f(0.13f, -16777216, -1), 240));
                        ns5 ns5Var2 = fn8Var.l0;
                        ns5Var2.b0 = false;
                        ns5Var2.v(qo6.M0(2131745963, null));
                        fn8Var.l0.setPadding(an.M(8.0f), 0, an.M(8.0f), an.M(1.0f));
                        fn8Var.G0.addView(fn8Var.l0, tzg.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, fn8Var.b2 ? 0.0f : 56.0f));
                    }
                    fn8Var.l0.y();
                    pxa.I(true);
                    break;
                }
                break;
            case 4:
                fn8Var.E0();
                break;
            case 5:
                ((vvb) fn8Var.u1).b(true);
                break;
            case 6:
                fn8Var.B0();
                break;
            case 7:
                fn8Var.o3 = 0L;
                yl8 yl8Var = fn8Var.F1;
                if (yl8Var != null) {
                    yl8Var.R(true);
                    fn8Var.F1.Q2();
                    fn8Var.b0(true);
                    break;
                }
                break;
            case 8:
                Activity X = an.X(fn8Var.getContext());
                if (X != null) {
                    wi8 wi8Var = new wi8(fn8Var, X, (byte) 4);
                    ewb ewbVar = ((vvb) fn8Var.u1).d;
                    dwb dwbVar = ewbVar.D0;
                    if (dwbVar != null) {
                        z = dwbVar.release(wi8Var);
                        ewbVar.D0 = null;
                    }
                    if (!z) {
                        an.i3(wi8Var, 80L);
                        break;
                    }
                }
                break;
            case 9:
                ewb ewbVar2 = ((vvb) fn8Var.u1).d;
                ewbVar2.l1 = false;
                ewbVar2.U();
                break;
            case 10:
                fn8Var.y0(null);
                break;
            case 11:
                ewb ewbVar3 = fn8Var.n0;
                if (ewbVar3 != null) {
                    ewbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            default:
                fn8Var.x3 = true;
                fn8Var.setActive(false);
                break;
        }
    }
}
