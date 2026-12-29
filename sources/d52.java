// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d52 extends k22 {
    public final u54 M;
    public final ch9 N;
    public final xb6 O;
    public final HorizontalScrollView P;
    public final boolean Q;

    public d52(w22 w22Var, Context context, ule uleVar, boolean z) {
        super(w22Var, uleVar, context);
        this.Q = z;
        this.n = true;
        e eVar = w22Var.n1;
        boolean z2 = !z;
        u54 u54Var = new u54(eVar, z2, z, false, getContext(), true, null, null, false, uleVar, false, true);
        this.M = u54Var;
        u54Var.A0 = false;
        u54Var.H(z2, z, false, false);
        u54Var.q2 = true;
        c7 c7Var = u54Var.y;
        if (c7Var != null) {
            c7Var.setVisibility(8);
        }
        u54Var.r2 = true;
        ImageView imageView = u54Var.H;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        u54Var.U2 = true;
        addView(u54Var, euh.c(-1.0f, -1));
        HorizontalScrollView w = u54Var.w(z2 ? 1 : 0);
        this.P = w;
        ch9 v = u54Var.v(z2 ? 1 : 0);
        this.N = v;
        v.l(new x(this, (byte) 22));
        this.O = (xb6) v.getLayoutManager();
        a(v);
        w.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // k22
    public final void M(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        w22 w22Var = this.d;
        layoutParams.topMargin = w22Var.N0();
        int M = (w22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - nm.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = nm.M(36.0f) + M;
        ch9 ch9Var = this.N;
        if (ch9Var.getPaddingTop() != M2) {
            ch9Var.setPadding(nm.M(6.0f), M2, nm.M(6.0f), nm.M(48.0f));
        }
    }

    @Override // k22
    public final void T(k22 k22Var) {
        try {
            this.d.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(fj6.M0(this.Q ? 2131745175 : 2131745181, null));
        this.O.g1(0, 0);
    }

    @Override // k22
    public final void W() {
        this.N.E0(0);
    }

    @Override // k22
    public int getCurrentItemTop() {
        ch9 ch9Var = this.N;
        if (ch9Var.getChildCount() <= 0) {
            ch9Var.setTopGlowOffset(ch9Var.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = ch9Var.getChildAt(0);
        mg9 mg9Var = (mg9) ch9Var.J(childAt);
        int top = childAt.getTop() - nm.M(36.0f);
        int M = nm.M(7.0f);
        if (top < nm.M(7.0f) || mg9Var == null || mg9Var.b() != 0) {
            top = M;
        }
        ch9Var.setTopGlowOffset(top);
        return top;
    }

    @Override // k22
    public int getFirstOffset() {
        return nm.M(56.0f) + getListTopPadding();
    }

    @Override // k22
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override // k22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.P.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // k22
    public final int r() {
        return 1;
    }

    public void setDelegate(w44 w44Var) {
        this.M.setDelegate(w44Var);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
