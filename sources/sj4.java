// default package

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sj4 extends ke9 {
    public final /* synthetic */ ek4 a;

    public sj4(ek4 ek4Var) {
        this.a = ek4Var;
    }

    @Override // ke9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            pl.v1(this.a.L.getCurrentFocus());
        }
    }

    @Override // ke9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ek4 ek4Var = this.a;
        vj4 vj4Var = ek4Var.n0;
        g96 g96Var = ek4Var.k0;
        dn0 dn0Var = ek4Var.a;
        zx3 zx3Var = ek4Var.o0;
        if (recyclerView.getAdapter() == null || ek4Var.d == null) {
            return;
        }
        int K0 = g96Var.K0();
        int M0 = g96Var.M0();
        int abs = Math.abs(M0 - K0) + 1;
        int b = recyclerView.getAdapter().b();
        if (!ek4Var.N && abs > 0 && M0 >= b - 10 && !ek4Var.O) {
            pl.e3(new zx3(this, (byte) 27));
        }
        if (ek4Var.d != ek4Var.V) {
            View pinnedHeader = ek4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof q95) {
                q95 q95Var = (q95) pinnedHeader;
                CharSequence text = q95Var.getText();
                if (!TextUtils.isEmpty(text) && q95Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(vj4Var.c, charSequence)) {
                        vj4Var.c = charSequence;
                        vj4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        pl.r(zx3Var);
                        pl.f3(zx3Var, 1650L);
                        dn0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            pl.r(zx3Var);
            dn0Var.a(false, true);
            return;
        }
        if (i2 != 0 && !ek4Var.f.isEmpty() && TextUtils.isEmpty(ek4Var.R)) {
            pl.r(zx3Var);
            pl.f3(zx3Var, 1650L);
            dn0Var.a(true, true);
        }
        ue9 L = recyclerView.L(K0);
        if (L == null || L.f != 0) {
            return;
        }
        View view = L.a;
        if (view instanceof gqa) {
            gqa gqaVar = (gqa) view;
            e97 e97Var = gqaVar.e <= 0 ? null : gqaVar.b[0];
            if (e97Var != null) {
                int i3 = e97Var.k.date;
                vj4Var.getClass();
                String u = ag6.u(i3, false);
                if (TextUtils.equals(vj4Var.c, u)) {
                    return;
                }
                vj4Var.c = u;
                vj4Var.a.t(u, true, true);
            }
        }
    }
}
