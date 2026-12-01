// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class qo7 extends wra implements oo7, View.OnLayoutChangeListener {
    public final e59 m0;
    public View n0;
    public po7 o0;
    public wx0 p0;
    public int q0;
    public boolean r0;

    public qo7(Context context) {
        super(context, null);
        this.m0 = new e59((byte) 3);
    }

    public final void X() {
        View view = this.n0;
        if (view == null || this.o0 == null) {
            return;
        }
        this.q0 = (view.getMeasuredHeight() - this.n0.getPaddingBottom()) - this.o0.getMeasuredHeight();
    }

    @Override // no7
    public final void k(int i, View view) {
        this.m0.b = 0;
        wx0 wx0Var = this.p0;
        if (wx0Var != null) {
            wx0Var.onStopNestedScroll(view);
        }
    }

    @Override // oo7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        po7 po7Var;
        if (view != this.n0 || (po7Var = this.o0) == null || ((i81) po7Var).getListView() == null) {
            return;
        }
        ub9 listView = ((i81) this.o0).getListView();
        if (this.o0.getTop() == this.q0) {
            iArr[1] = i4;
            listView.scrollBy(0, i4);
        }
    }

    @Override // no7
    public final boolean n(View view, View view2, int i, int i2) {
        return view.isAttachedToWindow() && i == 2;
    }

    @Override // wra, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r0 = true;
        po7 po7Var = this.o0;
        if (po7Var != null) {
            po7Var.addOnLayoutChangeListener(this);
        }
    }

    @Override // wra, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r0 = false;
        po7 po7Var = this.o0;
        if (po7Var != null) {
            po7Var.removeOnLayoutChangeListener(this);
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

    @Override // no7
    public final void q(View view, View view2, int i, int i2) {
        this.m0.b = i;
    }

    @Override // no7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        po7 po7Var;
        if (view != this.n0 || (po7Var = this.o0) == null || ((i81) po7Var).getListView() == null) {
            return;
        }
        int top = this.o0.getTop();
        if (i2 >= 0) {
            wx0 wx0Var = this.p0;
            if (wx0Var != null) {
                wx0Var.onNestedPreScroll(view, i, i2, iArr);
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
        ub9 listView = ((i81) this.o0).getListView();
        int K0 = ((a86) listView.getLayoutManager()).K0();
        if (K0 != -1) {
            zc9 L = listView.L(K0);
            int top2 = L != null ? L.a.getTop() : -1;
            int paddingTop = listView.getPaddingTop();
            if (top2 == paddingTop && K0 == 0) {
                return;
            }
            iArr[1] = K0 != 0 ? i2 : Math.max(i2, top2 - paddingTop);
            listView.scrollBy(0, i2);
        }
    }

    public void setBottomSheetContainerView(wx0 wx0Var) {
        this.p0 = wx0Var;
    }

    public void setChildLayout(po7 po7Var) {
        if (this.o0 != po7Var) {
            this.o0 = po7Var;
            if (this.r0 && po7Var != null) {
                i81 i81Var = (i81) po7Var;
                if (i81Var.getListView() != null) {
                    i81Var.getListView().addOnLayoutChangeListener(this);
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

    @Override // no7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
