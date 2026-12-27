// default package

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bp4 extends go9 {
    public final /* synthetic */ np4 a;

    public bp4(np4 np4Var) {
        this.a = np4Var;
    }

    @Override // go9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            an.x1(this.a.O.getCurrentFocus());
        }
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        np4 np4Var = this.a;
        ep4 ep4Var = np4Var.q0;
        vh6 vh6Var = np4Var.n0;
        bp0 bp0Var = np4Var.a;
        f24 f24Var = np4Var.r0;
        if (recyclerView.getAdapter() == null || np4Var.d == null) {
            return;
        }
        int K0 = vh6Var.K0();
        int M0 = vh6Var.M0();
        int abs = Math.abs(M0 - K0) + 1;
        int b = recyclerView.getAdapter().b();
        if (!np4Var.Q && abs > 0 && M0 >= b - 10 && !np4Var.R) {
            an.h3(new ap4(this, (byte) 0));
        }
        if (np4Var.d != np4Var.b0) {
            View pinnedHeader = np4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof kh5) {
                kh5 kh5Var = (kh5) pinnedHeader;
                CharSequence text = kh5Var.getText();
                if (!TextUtils.isEmpty(text) && kh5Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(ep4Var.c, charSequence)) {
                        ep4Var.c = charSequence;
                        ep4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        an.r(f24Var);
                        an.i3(f24Var, 1650L);
                        bp0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            an.r(f24Var);
            bp0Var.a(false, true);
            return;
        }
        if (i2 != 0 && !np4Var.f.isEmpty() && TextUtils.isEmpty(np4Var.U)) {
            an.r(f24Var);
            an.i3(f24Var, 1650L);
            bp0Var.a(true, true);
        }
        qo9 N = recyclerView.N(K0);
        if (N == null || N.f != 0) {
            return;
        }
        View view = N.a;
        if (view instanceof x0b) {
            x0b x0bVar = (x0b) view;
            hh7 hh7Var = x0bVar.e <= 0 ? null : x0bVar.b[0];
            if (hh7Var != null) {
                int i3 = hh7Var.k.date;
                ep4Var.getClass();
                String u = oo6.u(i3, false);
                if (TextUtils.equals(ep4Var.c, u)) {
                    return;
                }
                ep4Var.c = u;
                ep4Var.a.t(u, true, true);
            }
        }
    }
}
