// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class d52 extends k22 {
    public final r44 J;
    public final mc9 K;
    public final v86 L;
    public final HorizontalScrollView M;
    public final boolean N;

    public d52(w22 w22Var, Context context, stb stbVar, boolean z) {
        super(w22Var, stbVar, context);
        this.N = z;
        this.n = true;
        e eVar = w22Var.k1;
        boolean z2 = !z;
        r44 r44Var = new r44(eVar, z2, z, false, getContext(), true, null, null, false, stbVar, false, true);
        this.J = r44Var;
        r44Var.x0 = false;
        r44Var.I(z2, z, false, false);
        r44Var.o2 = true;
        h24 h24Var = r44Var.y;
        if (h24Var != null) {
            h24Var.setVisibility(8);
        }
        r44Var.p2 = true;
        ImageView imageView = r44Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        r44Var.S2 = true;
        addView(r44Var, tye.c(-1.0f, -1));
        HorizontalScrollView w = r44Var.w(z2 ? 1 : 0);
        this.M = w;
        mc9 v = r44Var.v(z2 ? 1 : 0);
        this.K = v;
        v.j(new y(this, (byte) 21));
        this.L = (v86) v.getLayoutManager();
        a(v);
        w.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // k22
    public final void N(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        w22 w22Var = this.d;
        layoutParams.topMargin = w22Var.N0();
        int M = (w22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - ol.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = ol.M(36.0f) + M;
        mc9 mc9Var = this.K;
        if (mc9Var.getPaddingTop() != M2) {
            mc9Var.setPadding(ol.M(6.0f), M2, ol.M(6.0f), ol.M(48.0f));
        }
    }

    @Override // k22
    public final void T(k22 k22Var) {
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(pf6.M0(this.N ? 2131745367 : 2131745373, null));
        this.L.g1(0, 0);
    }

    @Override // k22
    public final void V() {
        this.K.C0(0);
    }

    @Override // k22
    public int getCurrentItemTop() {
        mc9 mc9Var = this.K;
        if (mc9Var.getChildCount() <= 0) {
            mc9Var.setTopGlowOffset(mc9Var.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = mc9Var.getChildAt(0);
        wb9 wb9Var = (wb9) mc9Var.H(childAt);
        int top = childAt.getTop() - ol.M(36.0f);
        int M = ol.M(7.0f);
        if (top < ol.M(7.0f) || wb9Var == null || wb9Var.b() != 0) {
            top = M;
        }
        mc9Var.setTopGlowOffset(top);
        return top;
    }

    @Override // k22
    public int getFirstOffset() {
        return ol.M(56.0f) + getListTopPadding();
    }

    @Override // k22
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    @Override // k22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.J);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.M.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // k22
    public final int q() {
        return 1;
    }

    public void setDelegate(s34 s34Var) {
        this.J.setDelegate(s34Var);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
