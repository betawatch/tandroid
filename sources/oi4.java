// default package

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class oi4 extends oc9 {
    public final /* synthetic */ aj4 a;

    public oi4(aj4 aj4Var) {
        this.a = aj4Var;
    }

    @Override // oc9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            gl.u1(this.a.L.getCurrentFocus());
        }
    }

    @Override // oc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        aj4 aj4Var = this.a;
        ri4 ri4Var = aj4Var.n0;
        b86 b86Var = aj4Var.k0;
        qm0 qm0Var = aj4Var.a;
        px3 px3Var = aj4Var.o0;
        if (recyclerView.getAdapter() == null || aj4Var.d == null) {
            return;
        }
        int K0 = b86Var.K0();
        int M0 = b86Var.M0();
        int abs = Math.abs(M0 - K0) + 1;
        int b = recyclerView.getAdapter().b();
        if (!aj4Var.N && abs > 0 && M0 >= b - 10 && !aj4Var.O) {
            gl.d3(new px3(this, (byte) 25));
        }
        if (aj4Var.d != aj4Var.V) {
            View pinnedHeader = aj4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof n85) {
                n85 n85Var = (n85) pinnedHeader;
                CharSequence text = n85Var.getText();
                if (!TextUtils.isEmpty(text) && n85Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(ri4Var.c, charSequence)) {
                        ri4Var.c = charSequence;
                        ri4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        gl.r(px3Var);
                        gl.e3(px3Var, 1650L);
                        qm0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            gl.r(px3Var);
            qm0Var.a(false, true);
            return;
        }
        if (i2 != 0 && !aj4Var.f.isEmpty() && TextUtils.isEmpty(aj4Var.R)) {
            gl.r(px3Var);
            gl.e3(px3Var, 1650L);
            qm0Var.a(true, true);
        }
        yc9 L = recyclerView.L(K0);
        if (L == null || L.f != 0) {
            return;
        }
        View view = L.a;
        if (view instanceof joa) {
            joa joaVar = (joa) view;
            a87 a87Var = joaVar.e <= 0 ? null : joaVar.b[0];
            if (a87Var != null) {
                int i3 = a87Var.k.date;
                ri4Var.getClass();
                String u = ve6.u(i3, false);
                if (TextUtils.equals(ri4Var.c, u)) {
                    return;
                }
                ri4Var.c = u;
                ri4Var.a.t(u, true, true);
            }
        }
    }
}
