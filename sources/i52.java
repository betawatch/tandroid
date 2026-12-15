// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class i52 extends p22 {
    public final p54 J;
    public final gg9 K;
    public final qb6 L;
    public final HorizontalScrollView M;
    public final boolean N;

    public i52(b32 b32Var, Context context, cyb cybVar, boolean z) {
        super(b32Var, cybVar, context);
        this.N = z;
        this.n = true;
        e eVar = b32Var.k1;
        boolean z2 = !z;
        p54 p54Var = new p54(eVar, z2, z, false, getContext(), true, null, null, false, cybVar, false, true);
        this.J = p54Var;
        p54Var.x0 = false;
        p54Var.I(z2, z, false, false);
        p54Var.o2 = true;
        f34 f34Var = p54Var.y;
        if (f34Var != null) {
            f34Var.setVisibility(8);
        }
        p54Var.p2 = true;
        ImageView imageView = p54Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        p54Var.S2 = true;
        addView(p54Var, l3f.c(-1.0f, -1));
        HorizontalScrollView x = p54Var.x(z2 ? 1 : 0);
        this.M = x;
        gg9 w = p54Var.w(z2 ? 1 : 0);
        this.K = w;
        w.k(new y(this, (byte) 21));
        this.L = (qb6) w.getLayoutManager();
        a(w);
        x.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // p22
    public final void O(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        b32 b32Var = this.d;
        layoutParams.topMargin = b32Var.N0();
        int M = (b32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - bm.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = bm.M(36.0f) + M;
        gg9 gg9Var = this.K;
        if (gg9Var.getPaddingTop() != M2) {
            gg9Var.setPadding(bm.M(6.0f), M2, bm.M(6.0f), bm.M(48.0f));
        }
    }

    @Override // p22
    public final void U(p22 p22Var) {
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(ki6.M0(this.N ? 2131745286 : 2131745292, null));
        this.L.g1(0, 0);
    }

    @Override // p22
    public final void W() {
        this.K.D0(0);
    }

    @Override // p22
    public int getCurrentItemTop() {
        gg9 gg9Var = this.K;
        if (gg9Var.getChildCount() <= 0) {
            gg9Var.setTopGlowOffset(gg9Var.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = gg9Var.getChildAt(0);
        qf9 qf9Var = (qf9) gg9Var.I(childAt);
        int top = childAt.getTop() - bm.M(36.0f);
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || qf9Var == null || qf9Var.b() != 0) {
            top = M;
        }
        gg9Var.setTopGlowOffset(top);
        return top;
    }

    @Override // p22
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
    }

    @Override // p22
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    @Override // p22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.J);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.M.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // p22
    public final int r() {
        return 1;
    }

    public void setDelegate(q44 q44Var) {
        this.J.setDelegate(q44Var);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
