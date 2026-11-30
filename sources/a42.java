// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class a42 extends k12 {
    public final x24 n;
    public final l99 r;
    public final a66 s;
    public final HorizontalScrollView w;
    public final boolean x;

    public a42(s12 s12Var, Context context, kqb kqbVar, boolean z) {
        super(s12Var, kqbVar, context);
        this.x = z;
        this.f = true;
        e eVar = s12Var.Z1;
        boolean z2 = !z;
        x24 x24Var = new x24(eVar, z2, z, false, getContext(), true, null, null, false, kqbVar, false, true);
        this.n = x24Var;
        x24Var.x0 = false;
        x24Var.H(z2, z, false, false);
        x24Var.o2 = true;
        n04 n04Var = x24Var.y;
        if (n04Var != null) {
            n04Var.setVisibility(8);
        }
        x24Var.p2 = true;
        ImageView imageView = x24Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        x24Var.S2 = true;
        addView(x24Var, que.c(-1.0f, -1));
        HorizontalScrollView x = x24Var.x(z2 ? 1 : 0);
        this.w = x;
        l99 w = x24Var.w(z2 ? 1 : 0);
        this.r = w;
        w.j(new y(this, (byte) 20));
        this.s = (a66) w.getLayoutManager();
        x.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    @Override // k12
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(int i, int i2) {
        int i3;
        int M;
        int M2;
        l99 l99Var;
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        if (!gl.P1()) {
            Point point = gl.q;
            if (point.x > point.y) {
                i3 = (int) (i2 / 3.5f);
                M = i3 - gl.M(52.0f);
                if (M < 0) {
                    M = 0;
                }
                M2 = gl.M(36.0f) + M;
                l99Var = this.r;
                if (l99Var.getPaddingTop() == M2) {
                    l99Var.setPadding(gl.M(6.0f), M2, gl.M(6.0f), gl.M(48.0f));
                    return;
                }
                return;
            }
        }
        i3 = (i2 / 5) << 1;
        M = i3 - gl.M(52.0f);
        if (M < 0) {
        }
        M2 = gl.M(36.0f) + M;
        l99Var = this.r;
        if (l99Var.getPaddingTop() == M2) {
        }
    }

    @Override // k12
    public final void H(k12 k12Var) {
        s12 s12Var = this.b;
        try {
            s12Var.U2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        s12Var.U2.setTitle(sc6.M0(this.x ? 2131745372 : 2131745378, null));
        this.s.g1(0, 0);
    }

    @Override // k12
    public final void J() {
        this.r.B0(0);
    }

    @Override // k12
    public int getCurrentItemTop() {
        l99 l99Var = this.r;
        if (l99Var.getChildCount() <= 0) {
            l99Var.setTopGlowOffset(l99Var.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = l99Var.getChildAt(0);
        v89 v89Var = (v89) l99Var.H(childAt);
        int top = childAt.getTop() - gl.M(36.0f);
        int M = gl.M(7.0f);
        if (top < gl.M(7.0f) || v89Var == null || v89Var.b() != 0) {
            top = M;
        }
        l99Var.setTopGlowOffset(top);
        return top;
    }

    @Override // k12
    public int getFirstOffset() {
        return gl.M(56.0f) + getListTopPadding();
    }

    @Override // k12
    public int getListTopPadding() {
        return this.r.getPaddingTop();
    }

    @Override // k12
    public final int j() {
        return 1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.w.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    public void setDelegate(y14 y14Var) {
        this.n.setDelegate(y14Var);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
        invalidate();
    }
}
