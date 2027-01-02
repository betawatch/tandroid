// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m32 extends t02 {
    public final d24 M;
    public final a89 N;
    public final h66 O;
    public final HorizontalScrollView P;
    public final boolean Q;

    public m32(f12 f12Var, Context context, ave aveVar, boolean z) {
        super(f12Var, aveVar, context);
        this.Q = z;
        this.n = true;
        e eVar = f12Var.n1;
        boolean z2 = !z;
        d24 d24Var = new d24(eVar, z2, z, false, getContext(), true, null, null, false, aveVar, false, true);
        this.M = d24Var;
        d24Var.A0 = false;
        d24Var.G(z2, z, false, false);
        d24Var.q2 = true;
        e7 e7Var = d24Var.y;
        if (e7Var != null) {
            e7Var.setVisibility(8);
        }
        d24Var.r2 = true;
        ImageView imageView = d24Var.H;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        d24Var.U2 = true;
        addView(d24Var, f2i.c(-1.0f, -1));
        HorizontalScrollView w = d24Var.w(z2 ? 1 : 0);
        this.P = w;
        a89 v = d24Var.v(z2 ? 1 : 0);
        this.N = v;
        v.l(new x(this, (byte) 22));
        this.O = (h66) v.getLayoutManager();
        a(v);
        w.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // t02
    public final void M(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        f12 f12Var = this.d;
        layoutParams.topMargin = f12Var.N0();
        int M = (f12Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - pm.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = pm.M(36.0f) + M;
        a89 a89Var = this.N;
        if (a89Var.getPaddingTop() != M2) {
            a89Var.setPadding(pm.M(6.0f), M2, pm.M(6.0f), pm.M(48.0f));
        }
    }

    @Override // t02
    public final void T(t02 t02Var) {
        try {
            this.d.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(md6.M0(this.Q ? 2131745175 : 2131745181, null));
        this.O.g1(0, 0);
    }

    @Override // t02
    public final void V() {
        this.N.E0(0);
    }

    @Override // t02
    public int getCurrentItemTop() {
        a89 a89Var = this.N;
        if (a89Var.getChildCount() <= 0) {
            a89Var.setTopGlowOffset(a89Var.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = a89Var.getChildAt(0);
        k79 k79Var = (k79) a89Var.J(childAt);
        int top = childAt.getTop() - pm.M(36.0f);
        int M = pm.M(7.0f);
        if (top < pm.M(7.0f) || k79Var == null || k79Var.b() != 0) {
            top = M;
        }
        a89Var.setTopGlowOffset(top);
        return top;
    }

    @Override // t02
    public int getFirstOffset() {
        return pm.M(56.0f) + getListTopPadding();
    }

    @Override // t02
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override // t02
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.P.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // t02
    public final int r() {
        return 1;
    }

    public void setDelegate(i14 i14Var) {
        this.M.setDelegate(i14Var);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
