// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class c52 extends j22 {
    public final t54 M;
    public final kf9 N;
    public final tb6 O;
    public final HorizontalScrollView P;
    public final boolean Q;

    public c52(v22 v22Var, Context context, wie wieVar, boolean z) {
        super(v22Var, wieVar, context);
        this.Q = z;
        this.n = true;
        e eVar = v22Var.n1;
        boolean z2 = !z;
        t54 t54Var = new t54(eVar, z2, z, false, getContext(), true, null, null, false, wieVar, false, true);
        this.M = t54Var;
        t54Var.A0 = false;
        t54Var.H(z2, z, false, false);
        t54Var.q2 = true;
        c7 c7Var = t54Var.y;
        if (c7Var != null) {
            c7Var.setVisibility(8);
        }
        t54Var.r2 = true;
        ImageView imageView = t54Var.H;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        t54Var.U2 = true;
        addView(t54Var, nqh.c(-1.0f, -1));
        HorizontalScrollView w = t54Var.w(z2 ? 1 : 0);
        this.P = w;
        kf9 v = t54Var.v(z2 ? 1 : 0);
        this.N = v;
        v.l(new x(this, (byte) 22));
        this.O = (tb6) v.getLayoutManager();
        a(v);
        w.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // j22
    public final void M(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        v22 v22Var = this.d;
        layoutParams.topMargin = v22Var.N0();
        int M = (v22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - nm.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = nm.M(36.0f) + M;
        kf9 kf9Var = this.N;
        if (kf9Var.getPaddingTop() != M2) {
            kf9Var.setPadding(nm.M(6.0f), M2, nm.M(6.0f), nm.M(48.0f));
        }
    }

    @Override // j22
    public final void T(j22 j22Var) {
        try {
            this.d.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(ki6.M0(this.Q ? 2131745208 : 2131745214, null));
        this.O.g1(0, 0);
    }

    @Override // j22
    public final void V() {
        this.N.E0(0);
    }

    @Override // j22
    public int getCurrentItemTop() {
        kf9 kf9Var = this.N;
        if (kf9Var.getChildCount() <= 0) {
            kf9Var.setTopGlowOffset(kf9Var.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = kf9Var.getChildAt(0);
        ue9 ue9Var = (ue9) kf9Var.J(childAt);
        int top = childAt.getTop() - nm.M(36.0f);
        int M = nm.M(7.0f);
        if (top < nm.M(7.0f) || ue9Var == null || ue9Var.b() != 0) {
            top = M;
        }
        kf9Var.setTopGlowOffset(top);
        return top;
    }

    @Override // j22
    public int getFirstOffset() {
        return nm.M(56.0f) + getListTopPadding();
    }

    @Override // j22
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override // j22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.P.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // j22
    public final int r() {
        return 1;
    }

    public void setDelegate(v44 v44Var) {
        this.M.setDelegate(v44Var);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
