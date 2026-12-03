// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class e52 extends l22 {
    public final s44 J;
    public final mc9 K;
    public final w86 L;
    public final HorizontalScrollView M;
    public final boolean N;

    public e52(x22 x22Var, Context context, stb stbVar, boolean z) {
        super(x22Var, stbVar, context);
        this.N = z;
        this.n = true;
        e eVar = x22Var.k1;
        boolean z2 = !z;
        s44 s44Var = new s44(eVar, z2, z, false, getContext(), true, null, null, false, stbVar, false, true);
        this.J = s44Var;
        s44Var.x0 = false;
        s44Var.I(z2, z, false, false);
        s44Var.o2 = true;
        i24 i24Var = s44Var.y;
        if (i24Var != null) {
            i24Var.setVisibility(8);
        }
        s44Var.p2 = true;
        ImageView imageView = s44Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        s44Var.S2 = true;
        addView(s44Var, sye.c(-1.0f, -1));
        HorizontalScrollView w = s44Var.w(z2 ? 1 : 0);
        this.M = w;
        mc9 v = s44Var.v(z2 ? 1 : 0);
        this.K = v;
        v.j(new y(this, (byte) 21));
        this.L = (w86) v.getLayoutManager();
        a(v);
        w.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // l22
    public final void N(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        x22 x22Var = this.d;
        layoutParams.topMargin = x22Var.N0();
        int M = (x22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - pl.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = pl.M(36.0f) + M;
        mc9 mc9Var = this.K;
        if (mc9Var.getPaddingTop() != M2) {
            mc9Var.setPadding(pl.M(6.0f), M2, pl.M(6.0f), pl.M(48.0f));
        }
    }

    @Override // l22
    public final void T(l22 l22Var) {
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(qf6.M0(this.N ? 2131745364 : 2131745370, null));
        this.L.g1(0, 0);
    }

    @Override // l22
    public final void V() {
        this.K.C0(0);
    }

    @Override // l22
    public int getCurrentItemTop() {
        mc9 mc9Var = this.K;
        if (mc9Var.getChildCount() <= 0) {
            mc9Var.setTopGlowOffset(mc9Var.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = mc9Var.getChildAt(0);
        wb9 wb9Var = (wb9) mc9Var.H(childAt);
        int top = childAt.getTop() - pl.M(36.0f);
        int M = pl.M(7.0f);
        if (top < pl.M(7.0f) || wb9Var == null || wb9Var.b() != 0) {
            top = M;
        }
        mc9Var.setTopGlowOffset(top);
        return top;
    }

    @Override // l22
    public int getFirstOffset() {
        return pl.M(56.0f) + getListTopPadding();
    }

    @Override // l22
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    @Override // l22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.J);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.M.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // l22
    public final int q() {
        return 1;
    }

    public void setDelegate(t34 t34Var) {
        this.J.setDelegate(t34Var);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
