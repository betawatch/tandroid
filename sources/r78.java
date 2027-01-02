// default package

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class r78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f98 b;

    public /* synthetic */ r78(f98 f98Var, byte b) {
        this.a = b;
        this.b = f98Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        f98 f98Var = this.b;
        switch (b) {
            case 0:
                f98Var.b0(true);
                break;
            case 1:
                f98Var.R0(false);
                rd7.g1().edit().putInt("taptostorysoundhint", rd7.g1().getInt("taptostorysoundhint", 0) + 1).apply();
                break;
            case 2:
                f98Var.N1.setVisibility(8);
                break;
            case 3:
                if (!f98Var.n0.K0) {
                    f98Var.d3 = null;
                    if (f98Var.l0 == null) {
                        yh5 yh5Var = new yh5(f98Var.getContext(), 3);
                        yh5Var.p(1.0f, -22.0f);
                        f98Var.l0 = yh5Var;
                        yh5Var.i(im2.p(im2.f(0.13f, -16777216, -1), 240));
                        yh5 yh5Var2 = f98Var.l0;
                        yh5Var2.b0 = false;
                        yh5Var2.v(md6.M0(2131745930, null));
                        f98Var.l0.setPadding(pm.M(8.0f), 0, pm.M(8.0f), pm.M(1.0f));
                        f98Var.G0.addView(f98Var.l0, f2i.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, f98Var.b2 ? 0.0f : 56.0f));
                    }
                    f98Var.l0.y();
                    yda.I(true);
                    break;
                }
                break;
            case 4:
                f98Var.E0();
                break;
            case 5:
                ((n9b) f98Var.u1).b(true);
                break;
            case 6:
                f98Var.B0();
                break;
            case 7:
                f98Var.o3 = 0L;
                d88 d88Var = f98Var.F1;
                if (d88Var != null) {
                    d88Var.Q(true);
                    f98Var.F1.S2();
                    f98Var.b0(true);
                    break;
                }
                break;
            case 8:
                Activity X = pm.X(f98Var.getContext());
                if (X != null) {
                    j58 j58Var = new j58(f98Var, X, (byte) 6);
                    v9b v9bVar = ((n9b) f98Var.u1).d;
                    u9b u9bVar = v9bVar.D0;
                    if (u9bVar != null) {
                        z = u9bVar.release(j58Var);
                        v9bVar.D0 = null;
                    }
                    if (!z) {
                        pm.i3(j58Var, 80L);
                        break;
                    }
                }
                break;
            case 9:
                v9b v9bVar2 = ((n9b) f98Var.u1).d;
                v9bVar2.l1 = false;
                v9bVar2.U();
                break;
            case 10:
                f98Var.y0(null);
                break;
            case 11:
                v9b v9bVar3 = f98Var.n0;
                if (v9bVar3 != null) {
                    v9bVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            default:
                f98Var.x3 = true;
                f98Var.setActive(false);
                break;
        }
    }
}
