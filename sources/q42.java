// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class q42 extends x12 {
    public final w34 J;
    public final ub9 K;
    public final a86 L;
    public final HorizontalScrollView M;
    public final boolean N;

    public q42(j22 j22Var, Context context, atb atbVar, boolean z) {
        super(j22Var, atbVar, context);
        this.N = z;
        this.n = true;
        e eVar = j22Var.k1;
        boolean z2 = !z;
        w34 w34Var = new w34(eVar, z2, z, false, getContext(), true, null, null, false, atbVar, false, true);
        this.J = w34Var;
        w34Var.x0 = false;
        w34Var.I(z2, z, false, false);
        w34Var.o2 = true;
        m14 m14Var = w34Var.y;
        if (m14Var != null) {
            m14Var.setVisibility(8);
        }
        w34Var.p2 = true;
        ImageView imageView = w34Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        w34Var.S2 = true;
        addView(w34Var, vxe.c(-1.0f, -1));
        HorizontalScrollView x = w34Var.x(z2 ? 1 : 0);
        this.M = x;
        ub9 w = w34Var.w(z2 ? 1 : 0);
        this.K = w;
        w.j(new y(this, (byte) 21));
        this.L = (a86) w.getLayoutManager();
        a(w);
        x.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // x12
    public final void N(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        j22 j22Var = this.d;
        layoutParams.topMargin = j22Var.N0();
        int M = (j22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - gl.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = gl.M(36.0f) + M;
        ub9 ub9Var = this.K;
        if (ub9Var.getPaddingTop() != M2) {
            ub9Var.setPadding(gl.M(6.0f), M2, gl.M(6.0f), gl.M(48.0f));
        }
    }

    @Override // x12
    public final void T(x12 x12Var) {
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(ue6.M0(this.N ? 2131745370 : 2131745376, null));
        this.L.g1(0, 0);
    }

    @Override // x12
    public final void V() {
        this.K.C0(0);
    }

    @Override // x12
    public int getCurrentItemTop() {
        ub9 ub9Var = this.K;
        if (ub9Var.getChildCount() <= 0) {
            ub9Var.setTopGlowOffset(ub9Var.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = ub9Var.getChildAt(0);
        eb9 eb9Var = (eb9) ub9Var.H(childAt);
        int top = childAt.getTop() - gl.M(36.0f);
        int M = gl.M(7.0f);
        if (top < gl.M(7.0f) || eb9Var == null || eb9Var.b() != 0) {
            top = M;
        }
        ub9Var.setTopGlowOffset(top);
        return top;
    }

    @Override // x12
    public int getFirstOffset() {
        return gl.M(56.0f) + getListTopPadding();
    }

    @Override // x12
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    @Override // x12
    public final void j(ArrayList arrayList) {
        arrayList.add(this.J);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.M.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // x12
    public final int q() {
        return 1;
    }

    public void setDelegate(x24 x24Var) {
        this.J.setDelegate(x24Var);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
