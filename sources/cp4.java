// default package

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cp4 extends fp9 {
    public final /* synthetic */ op4 a;

    public cp4(op4 op4Var) {
        this.a = op4Var;
    }

    @Override // fp9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            an.x1(this.a.O.getCurrentFocus());
        }
    }

    @Override // fp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        op4 op4Var = this.a;
        fp4 fp4Var = op4Var.q0;
        xh6 xh6Var = op4Var.n0;
        bp0 bp0Var = op4Var.a;
        g24 g24Var = op4Var.r0;
        if (recyclerView.getAdapter() == null || op4Var.d == null) {
            return;
        }
        int K0 = xh6Var.K0();
        int M0 = xh6Var.M0();
        int abs = Math.abs(M0 - K0) + 1;
        int b = recyclerView.getAdapter().b();
        if (!op4Var.Q && abs > 0 && M0 >= b - 10 && !op4Var.R) {
            an.h3(new bp4(this, (byte) 0));
        }
        if (op4Var.d != op4Var.b0) {
            View pinnedHeader = op4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof mh5) {
                mh5 mh5Var = (mh5) pinnedHeader;
                CharSequence text = mh5Var.getText();
                if (!TextUtils.isEmpty(text) && mh5Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(fp4Var.c, charSequence)) {
                        fp4Var.c = charSequence;
                        fp4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        an.r(g24Var);
                        an.i3(g24Var, 1650L);
                        bp0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            an.r(g24Var);
            bp0Var.a(false, true);
            return;
        }
        if (i2 != 0 && !op4Var.f.isEmpty() && TextUtils.isEmpty(op4Var.U)) {
            an.r(g24Var);
            an.i3(g24Var, 1650L);
            bp0Var.a(true, true);
        }
        pp9 N = recyclerView.N(K0);
        if (N == null || N.f != 0) {
            return;
        }
        View view = N.a;
        if (view instanceof w1b) {
            w1b w1bVar = (w1b) view;
            vh7 vh7Var = w1bVar.e <= 0 ? null : w1bVar.b[0];
            if (vh7Var != null) {
                int i3 = vh7Var.k.date;
                fp4Var.getClass();
                String u = qo6.u(i3, false);
                if (TextUtils.equals(fp4Var.c, u)) {
                    return;
                }
                fp4Var.c = u;
                fp4Var.a.t(u, true, true);
            }
        }
    }
}
