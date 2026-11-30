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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class a42 extends k12 {
    public final a34 n;
    public final ra9 r;
    public final e76 s;
    public final HorizontalScrollView w;
    public final boolean x;

    public a42(s12 s12Var, Context context, trb trbVar, boolean z) {
        super(s12Var, trbVar, context);
        this.x = z;
        this.f = true;
        e eVar = s12Var.Z1;
        boolean z2 = !z;
        a34 a34Var = new a34(eVar, z2, z, false, getContext(), true, null, null, false, trbVar, false, true);
        this.n = a34Var;
        a34Var.x0 = false;
        a34Var.H(z2, z, false, false);
        a34Var.o2 = true;
        q04 q04Var = a34Var.y;
        if (q04Var != null) {
            q04Var.setVisibility(8);
        }
        a34Var.p2 = true;
        ImageView imageView = a34Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        a34Var.S2 = true;
        addView(a34Var, rwe.c(-1.0f, -1));
        HorizontalScrollView w = a34Var.w(z2 ? 1 : 0);
        this.w = w;
        ra9 v = a34Var.v(z2 ? 1 : 0);
        this.r = v;
        v.j(new y(this, (byte) 20));
        this.s = (e76) v.getLayoutManager();
        w.setTranslationY(Math.max(0, getCurrentItemTop()));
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
        ra9 ra9Var;
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        if (!hl.P1()) {
            Point point = hl.q;
            if (point.x > point.y) {
                i3 = (int) (i2 / 3.5f);
                M = i3 - hl.M(52.0f);
                if (M < 0) {
                    M = 0;
                }
                M2 = hl.M(36.0f) + M;
                ra9Var = this.r;
                if (ra9Var.getPaddingTop() == M2) {
                    ra9Var.setPadding(hl.M(6.0f), M2, hl.M(6.0f), hl.M(48.0f));
                    return;
                }
                return;
            }
        }
        i3 = (i2 / 5) << 1;
        M = i3 - hl.M(52.0f);
        if (M < 0) {
        }
        M2 = hl.M(36.0f) + M;
        ra9Var = this.r;
        if (ra9Var.getPaddingTop() == M2) {
        }
    }

    @Override // k12
    public final void H(k12 k12Var) {
        s12 s12Var = this.b;
        try {
            s12Var.U2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        s12Var.U2.setTitle(xd6.M0(this.x ? 2131745372 : 2131745378, null));
        this.s.g1(0, 0);
    }

    @Override // k12
    public final void J() {
        this.r.B0(0);
    }

    @Override // k12
    public int getCurrentItemTop() {
        ra9 ra9Var = this.r;
        if (ra9Var.getChildCount() <= 0) {
            ra9Var.setTopGlowOffset(ra9Var.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = ra9Var.getChildAt(0);
        ba9 ba9Var = (ba9) ra9Var.H(childAt);
        int top = childAt.getTop() - hl.M(36.0f);
        int M = hl.M(7.0f);
        if (top < hl.M(7.0f) || ba9Var == null || ba9Var.b() != 0) {
            top = M;
        }
        ra9Var.setTopGlowOffset(top);
        return top;
    }

    @Override // k12
    public int getFirstOffset() {
        return hl.M(56.0f) + getListTopPadding();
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

    public void setDelegate(b24 b24Var) {
        this.n.setDelegate(b24Var);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
        invalidate();
    }
}
