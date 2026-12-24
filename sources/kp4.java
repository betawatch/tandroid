// default package

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kp4 extends lp9 {
    public final /* synthetic */ xp4 a;

    public kp4(xp4 xp4Var) {
        this.a = xp4Var;
    }

    @Override // lp9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            cn.x1(this.a.O.getCurrentFocus());
        }
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        xp4 xp4Var = this.a;
        np4 np4Var = xp4Var.q0;
        di6 di6Var = xp4Var.n0;
        fp0 fp0Var = xp4Var.a;
        dp4 dp4Var = xp4Var.r0;
        if (recyclerView.getAdapter() == null || xp4Var.d == null) {
            return;
        }
        int K0 = di6Var.K0();
        int M0 = di6Var.M0();
        int abs = Math.abs(M0 - K0) + 1;
        int b = recyclerView.getAdapter().b();
        if (!xp4Var.Q && abs > 0 && M0 >= b - 10 && !xp4Var.R) {
            cn.g3(new dp4(this, (byte) 1));
        }
        if (xp4Var.d != xp4Var.b0) {
            View pinnedHeader = xp4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof vh5) {
                vh5 vh5Var = (vh5) pinnedHeader;
                CharSequence text = vh5Var.getText();
                if (!TextUtils.isEmpty(text) && vh5Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(np4Var.c, charSequence)) {
                        np4Var.c = charSequence;
                        np4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        cn.r(dp4Var);
                        cn.h3(dp4Var, 1650L);
                        fp0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            cn.r(dp4Var);
            fp0Var.a(false, true);
            return;
        }
        if (i2 != 0 && !xp4Var.f.isEmpty() && TextUtils.isEmpty(xp4Var.U)) {
            cn.r(dp4Var);
            cn.h3(dp4Var, 1650L);
            fp0Var.a(true, true);
        }
        vp9 N = recyclerView.N(K0);
        if (N == null || N.f != 0) {
            return;
        }
        View view = N.a;
        if (view instanceof e2b) {
            e2b e2bVar = (e2b) view;
            fi7 fi7Var = e2bVar.e <= 0 ? null : e2bVar.b[0];
            if (fi7Var != null) {
                int i3 = fi7Var.k.date;
                np4Var.getClass();
                String u = xo6.u(i3, false);
                if (TextUtils.equals(np4Var.c, u)) {
                    return;
                }
                np4Var.c = u;
                np4Var.a.t(u, true, true);
            }
        }
    }
}
