// default package

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jh4 extends da9 {
    public final /* synthetic */ vh4 a;

    public jh4(vh4 vh4Var) {
        this.a = vh4Var;
    }

    @Override // da9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            gl.u1(this.a.L.getCurrentFocus());
        }
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        vh4 vh4Var = this.a;
        mh4 mh4Var = vh4Var.n0;
        a66 a66Var = vh4Var.k0;
        fm0 fm0Var = vh4Var.a;
        uw3 uw3Var = vh4Var.o0;
        if (recyclerView.getAdapter() == null || vh4Var.d == null) {
            return;
        }
        int K0 = a66Var.K0();
        int M0 = a66Var.M0();
        int abs = Math.abs(M0 - K0) + 1;
        int b = recyclerView.getAdapter().b();
        if (!vh4Var.N && abs > 0 && M0 >= b - 10 && !vh4Var.O) {
            gl.d3(new uw3(this, (byte) 24));
        }
        if (vh4Var.d != vh4Var.V) {
            View pinnedHeader = vh4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof m65) {
                m65 m65Var = (m65) pinnedHeader;
                CharSequence text = m65Var.getText();
                if (!TextUtils.isEmpty(text) && m65Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(mh4Var.c, charSequence)) {
                        mh4Var.c = charSequence;
                        mh4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        gl.r(uw3Var);
                        gl.e3(uw3Var, 1650L);
                        fm0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            gl.r(uw3Var);
            fm0Var.a(false, true);
            return;
        }
        if (i2 != 0 && !vh4Var.f.isEmpty() && TextUtils.isEmpty(vh4Var.R)) {
            gl.r(uw3Var);
            gl.e3(uw3Var, 1650L);
            fm0Var.a(true, true);
        }
        na9 L = recyclerView.L(K0);
        if (L == null || L.f != 0) {
            return;
        }
        View view = L.a;
        if (view instanceof wla) {
            wla wlaVar = (wla) view;
            y57 y57Var = wlaVar.e <= 0 ? null : wlaVar.b[0];
            if (y57Var != null) {
                int i3 = y57Var.k.date;
                mh4Var.getClass();
                String u = sc6.u(i3, false);
                if (TextUtils.equals(mh4Var.c, u)) {
                    return;
                }
                mh4Var.c = u;
                mh4Var.a.t(u, true, true);
            }
        }
    }
}
