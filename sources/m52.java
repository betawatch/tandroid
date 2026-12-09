// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m52 extends t22 {
    public final a54 J;
    public final hf9 K;
    public final ra6 L;
    public final HorizontalScrollView M;
    public final boolean N;

    public m52(f32 f32Var, Context context, iwb iwbVar, boolean z) {
        super(f32Var, iwbVar, context);
        this.N = z;
        this.n = true;
        e eVar = f32Var.k1;
        boolean z2 = !z;
        a54 a54Var = new a54(eVar, z2, z, false, getContext(), true, null, null, false, iwbVar, false, true);
        this.J = a54Var;
        a54Var.x0 = false;
        a54Var.I(z2, z, false, false);
        a54Var.o2 = true;
        q24 q24Var = a54Var.y;
        if (q24Var != null) {
            q24Var.setVisibility(8);
        }
        a54Var.p2 = true;
        ImageView imageView = a54Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        a54Var.S2 = true;
        addView(a54Var, k1f.c(-1.0f, -1));
        HorizontalScrollView x = a54Var.x(z2 ? 1 : 0);
        this.M = x;
        hf9 w = a54Var.w(z2 ? 1 : 0);
        this.K = w;
        w.j(new y(this, (byte) 21));
        this.L = (ra6) w.getLayoutManager();
        a(w);
        x.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // t22
    public final void N(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        f32 f32Var = this.d;
        layoutParams.topMargin = f32Var.N0();
        int M = (f32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - bm.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = bm.M(36.0f) + M;
        hf9 hf9Var = this.K;
        if (hf9Var.getPaddingTop() != M2) {
            hf9Var.setPadding(bm.M(6.0f), M2, bm.M(6.0f), bm.M(48.0f));
        }
    }

    @Override // t22
    public final void T(t22 t22Var) {
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(kh6.M0(this.N ? 2131745316 : 2131745322, null));
        this.L.g1(0, 0);
    }

    @Override // t22
    public final void V() {
        this.K.C0(0);
    }

    @Override // t22
    public int getCurrentItemTop() {
        hf9 hf9Var = this.K;
        if (hf9Var.getChildCount() <= 0) {
            hf9Var.setTopGlowOffset(hf9Var.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = hf9Var.getChildAt(0);
        re9 re9Var = (re9) hf9Var.H(childAt);
        int top = childAt.getTop() - bm.M(36.0f);
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || re9Var == null || re9Var.b() != 0) {
            top = M;
        }
        hf9Var.setTopGlowOffset(top);
        return top;
    }

    @Override // t22
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
    }

    @Override // t22
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    @Override // t22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.J);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.M.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // t22
    public final int q() {
        return 1;
    }

    public void setDelegate(b44 b44Var) {
        this.J.setDelegate(b44Var);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
