// default package

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hj4 extends ed9 {
    public final /* synthetic */ tj4 a;

    public hj4(tj4 tj4Var) {
        this.a = tj4Var;
    }

    @Override // ed9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            ol.u1(this.a.L.getCurrentFocus());
        }
    }

    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        tj4 tj4Var = this.a;
        kj4 kj4Var = tj4Var.n0;
        u86 u86Var = tj4Var.k0;
        cn0 cn0Var = tj4Var.a;
        xx3 xx3Var = tj4Var.o0;
        if (recyclerView.getAdapter() == null || tj4Var.d == null) {
            return;
        }
        int K0 = u86Var.K0();
        int M0 = u86Var.M0();
        int abs = Math.abs(M0 - K0) + 1;
        int b = recyclerView.getAdapter().b();
        if (!tj4Var.N && abs > 0 && M0 >= b - 10 && !tj4Var.O) {
            ol.d3(new xx3(this, (byte) 26));
        }
        if (tj4Var.d != tj4Var.V) {
            View pinnedHeader = tj4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof g95) {
                g95 g95Var = (g95) pinnedHeader;
                CharSequence text = g95Var.getText();
                if (!TextUtils.isEmpty(text) && g95Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(kj4Var.c, charSequence)) {
                        kj4Var.c = charSequence;
                        kj4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        ol.r(xx3Var);
                        ol.e3(xx3Var, 1650L);
                        cn0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            ol.r(xx3Var);
            cn0Var.a(false, true);
            return;
        }
        if (i2 != 0 && !tj4Var.f.isEmpty() && TextUtils.isEmpty(tj4Var.R)) {
            ol.r(xx3Var);
            ol.e3(xx3Var, 1650L);
            cn0Var.a(true, true);
        }
        od9 L = recyclerView.L(K0);
        if (L == null || L.f != 0) {
            return;
        }
        View view = L.a;
        if (view instanceof yoa) {
            yoa yoaVar = (yoa) view;
            s87 s87Var = yoaVar.e <= 0 ? null : yoaVar.b[0];
            if (s87Var != null) {
                int i3 = s87Var.k.date;
                kj4Var.getClass();
                String u = of6.u(i3, false);
                if (TextUtils.equals(kj4Var.c, u)) {
                    return;
                }
                kj4Var.c = u;
                kj4Var.a.t(u, true, true);
            }
        }
    }
}
