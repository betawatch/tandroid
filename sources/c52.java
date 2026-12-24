// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class c52 extends i22 {
    public final n54 J;
    public final bi9 K;
    public final cc6 L;
    public final HorizontalScrollView M;
    public final boolean N;

    public c52(u22 u22Var, Context context, k0c k0cVar, boolean z) {
        super(u22Var, k0cVar, context);
        this.N = z;
        this.n = true;
        e eVar = u22Var.k1;
        boolean z2 = !z;
        n54 n54Var = new n54(eVar, z2, z, false, getContext(), true, null, null, false, k0cVar, false, true);
        this.J = n54Var;
        n54Var.x0 = false;
        n54Var.H(z2, z, false, false);
        n54Var.n2 = true;
        e34 e34Var = n54Var.y;
        if (e34Var != null) {
            e34Var.setVisibility(8);
        }
        n54Var.o2 = true;
        ImageView imageView = n54Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        n54Var.R2 = true;
        addView(n54Var, n6f.c(-1.0f, -1));
        HorizontalScrollView w = n54Var.w(z2 ? 1 : 0);
        this.M = w;
        bi9 v = n54Var.v(z2 ? 1 : 0);
        this.K = v;
        v.l(new y(this, (byte) 21));
        this.L = (cc6) v.getLayoutManager();
        a(v);
        w.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // i22
    public final void N(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        u22 u22Var = this.d;
        layoutParams.topMargin = u22Var.N0();
        int M = (u22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - bm.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = bm.M(36.0f) + M;
        bi9 bi9Var = this.K;
        if (bi9Var.getPaddingTop() != M2) {
            bi9Var.setPadding(bm.M(6.0f), M2, bm.M(6.0f), bm.M(48.0f));
        }
    }

    @Override // i22
    public final void T(i22 i22Var) {
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(wi6.M0(this.N ? 2131745236 : 2131745242, null));
        this.L.g1(0, 0);
    }

    @Override // i22
    public final void V() {
        this.K.E0(0);
    }

    @Override // i22
    public int getCurrentItemTop() {
        bi9 bi9Var = this.K;
        if (bi9Var.getChildCount() <= 0) {
            bi9Var.setTopGlowOffset(bi9Var.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = bi9Var.getChildAt(0);
        lh9 lh9Var = (lh9) bi9Var.J(childAt);
        int top = childAt.getTop() - bm.M(36.0f);
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || lh9Var == null || lh9Var.b() != 0) {
            top = M;
        }
        bi9Var.setTopGlowOffset(top);
        return top;
    }

    @Override // i22
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
    }

    @Override // i22
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    @Override // i22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.J);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.M.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // i22
    public final int r() {
        return 1;
    }

    public void setDelegate(o44 o44Var) {
        this.J.setDelegate(o44Var);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
