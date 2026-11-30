// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class qn7 extends rqa implements on7, View.OnLayoutChangeListener {
    public final a49 m0;
    public View n0;
    public pn7 o0;
    public lx0 p0;
    public int q0;
    public boolean r0;

    public qn7(Context context) {
        super(context, null);
        this.m0 = new a49((byte) 3);
    }

    public final void X() {
        View view = this.n0;
        if (view == null || this.o0 == null) {
            return;
        }
        this.q0 = (view.getMeasuredHeight() - this.n0.getPaddingBottom()) - this.o0.getMeasuredHeight();
    }

    @Override // nn7
    public final void k(int i, View view) {
        this.m0.b = 0;
        lx0 lx0Var = this.p0;
        if (lx0Var != null) {
            lx0Var.onStopNestedScroll(view);
        }
    }

    @Override // on7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        pn7 pn7Var;
        if (view != this.n0 || (pn7Var = this.o0) == null || ((x71) pn7Var).getListView() == null) {
            return;
        }
        ra9 listView = ((x71) this.o0).getListView();
        if (this.o0.getTop() == this.q0) {
            iArr[1] = i4;
            listView.scrollBy(0, i4);
        }
    }

    @Override // nn7
    public final boolean n(View view, View view2, int i, int i2) {
        return view.isAttachedToWindow() && i == 2;
    }

    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r0 = true;
        pn7 pn7Var = this.o0;
        if (pn7Var != null) {
            pn7Var.addOnLayoutChangeListener(this);
        }
    }

    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r0 = false;
        pn7 pn7Var = this.o0;
        if (pn7Var != null) {
            pn7Var.removeOnLayoutChangeListener(this);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        X();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        X();
    }

    @Override // nn7
    public final void q(View view, View view2, int i, int i2) {
        this.m0.b = i;
    }

    @Override // nn7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        pn7 pn7Var;
        if (view != this.n0 || (pn7Var = this.o0) == null || ((x71) pn7Var).getListView() == null) {
            return;
        }
        int top = this.o0.getTop();
        if (i2 >= 0) {
            lx0 lx0Var = this.p0;
            if (lx0Var != null) {
                lx0Var.onNestedPreScroll(view, i, i2, iArr);
                return;
            }
            return;
        }
        if (top > this.q0) {
            if (this.p0 == null || this.n0.canScrollVertically(i2)) {
                return;
            }
            this.p0.onNestedScroll(view, 0, 0, i, i2);
            return;
        }
        ra9 listView = ((x71) this.o0).getListView();
        int K0 = ((e76) listView.getLayoutManager()).K0();
        if (K0 != -1) {
            ub9 L = listView.L(K0);
            int top2 = L != null ? L.a.getTop() : -1;
            int paddingTop = listView.getPaddingTop();
            if (top2 == paddingTop && K0 == 0) {
                return;
            }
            iArr[1] = K0 != 0 ? i2 : Math.max(i2, top2 - paddingTop);
            listView.scrollBy(0, i2);
        }
    }

    public void setBottomSheetContainerView(lx0 lx0Var) {
        this.p0 = lx0Var;
    }

    public void setChildLayout(pn7 pn7Var) {
        if (this.o0 != pn7Var) {
            this.o0 = pn7Var;
            if (this.r0 && pn7Var != null) {
                x71 x71Var = (x71) pn7Var;
                if (x71Var.getListView() != null) {
                    x71Var.getListView().addOnLayoutChangeListener(this);
                }
            }
        }
        X();
    }

    public void setTargetListView(View view) {
        this.n0 = view;
        X();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
    }

    @Override // nn7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
