// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class jn7 extends rpa implements hn7, View.OnLayoutChangeListener {
    public final b39 m0;
    public View n0;
    public in7 o0;
    public ky0 p0;
    public int q0;
    public boolean r0;

    public jn7(Context context) {
        super(context, null);
        this.m0 = new b39((byte) 3);
    }

    public final void X() {
        View view = this.n0;
        if (view == null || this.o0 == null) {
            return;
        }
        this.q0 = (view.getMeasuredHeight() - this.n0.getPaddingBottom()) - this.o0.getMeasuredHeight();
    }

    @Override // gn7
    public final void k(int i, View view) {
        this.m0.b = 0;
        ky0 ky0Var = this.p0;
        if (ky0Var != null) {
            ky0Var.onStopNestedScroll(view);
        }
    }

    @Override // hn7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        in7 in7Var;
        if (view != this.n0 || (in7Var = this.o0) == null || ((x81) in7Var).getListView() == null) {
            return;
        }
        u99 listView = ((x81) this.o0).getListView();
        if (this.o0.getTop() == this.q0) {
            iArr[1] = i4;
            listView.scrollBy(0, i4);
        }
    }

    @Override // gn7
    public final boolean n(View view, View view2, int i, int i2) {
        return view.isAttachedToWindow() && i == 2;
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r0 = true;
        in7 in7Var = this.o0;
        if (in7Var != null) {
            in7Var.addOnLayoutChangeListener(this);
        }
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r0 = false;
        in7 in7Var = this.o0;
        if (in7Var != null) {
            in7Var.removeOnLayoutChangeListener(this);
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

    @Override // gn7
    public final void q(View view, View view2, int i, int i2) {
        this.m0.b = i;
    }

    @Override // gn7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        in7 in7Var;
        if (view != this.n0 || (in7Var = this.o0) == null || ((x81) in7Var).getListView() == null) {
            return;
        }
        int top = this.o0.getTop();
        if (i2 >= 0) {
            ky0 ky0Var = this.p0;
            if (ky0Var != null) {
                ky0Var.onNestedPreScroll(view, i, i2, iArr);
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
        u99 listView = ((x81) this.o0).getListView();
        int K0 = ((v66) listView.getLayoutManager()).K0();
        if (K0 != -1) {
            xa9 L = listView.L(K0);
            int top2 = L != null ? L.a.getTop() : -1;
            int paddingTop = listView.getPaddingTop();
            if (top2 == paddingTop && K0 == 0) {
                return;
            }
            iArr[1] = K0 != 0 ? i2 : Math.max(i2, top2 - paddingTop);
            listView.scrollBy(0, i2);
        }
    }

    public void setBottomSheetContainerView(ky0 ky0Var) {
        this.p0 = ky0Var;
    }

    public void setChildLayout(in7 in7Var) {
        if (this.o0 != in7Var) {
            this.o0 = in7Var;
            if (this.r0 && in7Var != null) {
                x81 x81Var = (x81) in7Var;
                if (x81Var.getListView() != null) {
                    x81Var.getListView().addOnLayoutChangeListener(this);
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

    @Override // gn7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
