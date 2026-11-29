// default package

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class sh4 extends na9 {
    public final /* synthetic */ fi4 a;

    public sh4(fi4 fi4Var) {
        this.a = fi4Var;
    }

    @Override // na9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            hm.t1(this.a.L.getCurrentFocus());
        }
    }

    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        fi4 fi4Var = this.a;
        vh4 vh4Var = fi4Var.n0;
        v66 v66Var = fi4Var.k0;
        fn0 fn0Var = fi4Var.a;
        zw3 zw3Var = fi4Var.o0;
        if (recyclerView.getAdapter() == null || fi4Var.d == null) {
            return;
        }
        int K0 = v66Var.K0();
        int M0 = v66Var.M0();
        int abs = Math.abs(M0 - K0) + 1;
        int b = recyclerView.getAdapter().b();
        if (!fi4Var.N && abs > 0 && M0 >= b - 10 && !fi4Var.O) {
            hm.c3(new zw3(this, (byte) 27));
        }
        if (fi4Var.d != fi4Var.V) {
            View pinnedHeader = fi4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof h75) {
                h75 h75Var = (h75) pinnedHeader;
                CharSequence text = h75Var.getText();
                if (!TextUtils.isEmpty(text) && h75Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(vh4Var.c, charSequence)) {
                        vh4Var.c = charSequence;
                        vh4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        hm.r(zw3Var);
                        hm.d3(zw3Var, 1650L);
                        fn0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            hm.r(zw3Var);
            fn0Var.a(false, true);
            return;
        }
        if (i2 != 0 && !fi4Var.f.isEmpty() && TextUtils.isEmpty(fi4Var.R)) {
            hm.r(zw3Var);
            hm.d3(zw3Var, 1650L);
            fn0Var.a(true, true);
        }
        xa9 L = recyclerView.L(K0);
        if (L == null || L.f != 0) {
            return;
        }
        View view = L.a;
        if (view instanceof ema) {
            ema emaVar = (ema) view;
            s67 s67Var = emaVar.e <= 0 ? null : emaVar.b[0];
            if (s67Var != null) {
                int i3 = s67Var.k.date;
                vh4Var.getClass();
                String u = nd6.u(i3, false);
                if (TextUtils.equals(vh4Var.c, u)) {
                    return;
                }
                vh4Var.c = u;
                vh4Var.a.t(u, true, true);
            }
        }
    }
}
