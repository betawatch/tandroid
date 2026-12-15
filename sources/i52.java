// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class i52 extends p22 {
    public final m54 J;
    public final ag9 K;
    public final lb6 L;
    public final HorizontalScrollView M;
    public final boolean N;

    public i52(b32 b32Var, Context context, rxb rxbVar, boolean z) {
        super(b32Var, rxbVar, context);
        this.N = z;
        this.n = true;
        e eVar = b32Var.k1;
        boolean z2 = !z;
        m54 m54Var = new m54(eVar, z2, z, false, getContext(), true, null, null, false, rxbVar, false, true);
        this.J = m54Var;
        m54Var.x0 = false;
        m54Var.I(z2, z, false, false);
        m54Var.o2 = true;
        c34 c34Var = m54Var.y;
        if (c34Var != null) {
            c34Var.setVisibility(8);
        }
        m54Var.p2 = true;
        ImageView imageView = m54Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        m54Var.S2 = true;
        addView(m54Var, x2f.c(-1.0f, -1));
        HorizontalScrollView x = m54Var.x(z2 ? 1 : 0);
        this.M = x;
        ag9 v = m54Var.v(z2 ? 1 : 0);
        this.K = v;
        v.k(new y(this, (byte) 21));
        this.L = (lb6) v.getLayoutManager();
        a(v);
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
        ag9 ag9Var = this.K;
        if (ag9Var.getPaddingTop() != M2) {
            ag9Var.setPadding(bm.M(6.0f), M2, bm.M(6.0f), bm.M(48.0f));
        }
    }

    @Override // p22
    public final void U(p22 p22Var) {
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(fi6.M0(this.N ? 2131745286 : 2131745292, null));
        this.L.g1(0, 0);
    }

    @Override // p22
    public final void W() {
        this.K.D0(0);
    }

    @Override // p22
    public int getCurrentItemTop() {
        ag9 ag9Var = this.K;
        if (ag9Var.getChildCount() <= 0) {
            ag9Var.setTopGlowOffset(ag9Var.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = ag9Var.getChildAt(0);
        kf9 kf9Var = (kf9) ag9Var.I(childAt);
        int top = childAt.getTop() - bm.M(36.0f);
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || kf9Var == null || kf9Var.b() != 0) {
            top = M;
        }
        ag9Var.setTopGlowOffset(top);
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

    public void setDelegate(n44 n44Var) {
        this.J.setDelegate(n44Var);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
