// default package

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rl8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jn8 b;

    public /* synthetic */ rl8(jn8 jn8Var, byte b) {
        this.a = b;
        this.b = jn8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        jn8 jn8Var = this.b;
        switch (b) {
            case 0:
                jn8Var.b0(true);
                break;
            case 1:
                jn8Var.R0(false);
                pq7.f1().edit().putInt("taptostorysoundhint", pq7.f1().getInt("taptostorysoundhint", 0) + 1).apply();
                break;
            case 2:
                jn8Var.N1.setVisibility(8);
                break;
            case 3:
                if (!jn8Var.n0.K0) {
                    jn8Var.d3 = null;
                    if (jn8Var.l0 == null) {
                        ws5 ws5Var = new ws5(jn8Var.getContext(), 3);
                        ws5Var.p(1.0f, -22.0f);
                        jn8Var.l0 = ws5Var;
                        ws5Var.i(or2.p(or2.f(0.13f, -16777216, -1), 240));
                        ws5 ws5Var2 = jn8Var.l0;
                        ws5Var2.b0 = false;
                        ws5Var2.v(xo6.M0(2131745960, null));
                        jn8Var.l0.setPadding(cn.M(8.0f), 0, cn.M(8.0f), cn.M(1.0f));
                        jn8Var.G0.addView(jn8Var.l0, mgf.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, jn8Var.b2 ? 0.0f : 56.0f));
                    }
                    jn8Var.l0.y();
                    yxa.I(true);
                    break;
                }
                break;
            case 4:
                jn8Var.E0();
                break;
            case 5:
                ((cwb) jn8Var.u1).b(true);
                break;
            case 6:
                jn8Var.B0();
                break;
            case 7:
                jn8Var.o3 = 0L;
                dm8 dm8Var = jn8Var.F1;
                if (dm8Var != null) {
                    dm8Var.R(true);
                    jn8Var.F1.Q2();
                    jn8Var.b0(true);
                    break;
                }
                break;
            case 8:
                Activity X = cn.X(jn8Var.getContext());
                if (X != null) {
                    bj8 bj8Var = new bj8(jn8Var, X, (byte) 4);
                    lwb lwbVar = ((cwb) jn8Var.u1).d;
                    kwb kwbVar = lwbVar.D0;
                    if (kwbVar != null) {
                        z = kwbVar.release(bj8Var);
                        lwbVar.D0 = null;
                    }
                    if (!z) {
                        cn.h3(bj8Var, 80L);
                        break;
                    }
                }
                break;
            case 9:
                lwb lwbVar2 = ((cwb) jn8Var.u1).d;
                lwbVar2.l1 = false;
                lwbVar2.U();
                break;
            case 10:
                jn8Var.y0(null);
                break;
            case 11:
                lwb lwbVar3 = jn8Var.n0;
                if (lwbVar3 != null) {
                    lwbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            default:
                jn8Var.x3 = true;
                jn8Var.setActive(false);
                break;
        }
    }
}
