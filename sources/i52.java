// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class i52 extends p22 {
    public final w44 J;
    public final ce9 K;
    public final l96 L;
    public final HorizontalScrollView M;
    public final boolean N;

    public i52(b32 b32Var, Context context, nvb nvbVar, boolean z) {
        super(b32Var, nvbVar, context);
        this.N = z;
        this.n = true;
        e eVar = b32Var.k1;
        boolean z2 = !z;
        w44 w44Var = new w44(eVar, z2, z, false, getContext(), true, null, null, false, nvbVar, false, true);
        this.J = w44Var;
        w44Var.x0 = false;
        w44Var.H(z2, z, false, false);
        w44Var.o2 = true;
        m24 m24Var = w44Var.y;
        if (m24Var != null) {
            m24Var.setVisibility(8);
        }
        w44Var.p2 = true;
        ImageView imageView = w44Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        w44Var.S2 = true;
        addView(w44Var, n0f.c(-1.0f, -1));
        HorizontalScrollView x = w44Var.x(z2 ? 1 : 0);
        this.M = x;
        ce9 w = w44Var.w(z2 ? 1 : 0);
        this.K = w;
        w.j(new y(this, (byte) 21));
        this.L = (l96) w.getLayoutManager();
        a(w);
        x.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // p22
    public final void N(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        b32 b32Var = this.d;
        layoutParams.topMargin = b32Var.N0();
        int M = (b32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - ul.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = ul.M(36.0f) + M;
        ce9 ce9Var = this.K;
        if (ce9Var.getPaddingTop() != M2) {
            ce9Var.setPadding(ul.M(6.0f), M2, ul.M(6.0f), ul.M(48.0f));
        }
    }

    @Override // p22
    public final void T(p22 p22Var) {
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(fg6.M0(this.N ? 2131745325 : 2131745331, null));
        this.L.g1(0, 0);
    }

    @Override // p22
    public final void V() {
        this.K.C0(0);
    }

    @Override // p22
    public int getCurrentItemTop() {
        ce9 ce9Var = this.K;
        if (ce9Var.getChildCount() <= 0) {
            ce9Var.setTopGlowOffset(ce9Var.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = ce9Var.getChildAt(0);
        md9 md9Var = (md9) ce9Var.H(childAt);
        int top = childAt.getTop() - ul.M(36.0f);
        int M = ul.M(7.0f);
        if (top < ul.M(7.0f) || md9Var == null || md9Var.b() != 0) {
            top = M;
        }
        ce9Var.setTopGlowOffset(top);
        return top;
    }

    @Override // p22
    public int getFirstOffset() {
        return ul.M(56.0f) + getListTopPadding();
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

    public void setDelegate(x34 x34Var) {
        this.J.setDelegate(x34Var);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
