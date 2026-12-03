// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class fp7 extends osa implements dp7, View.OnLayoutChangeListener {
    public final v59 q0;
    public View r0;
    public ep7 s0;
    public iy0 t0;
    public int u0;
    public boolean v0;

    public fp7(Context context) {
        super(context, null);
        this.q0 = new v59((byte) 3);
    }

    public final void Z() {
        View view = this.r0;
        if (view == null || this.s0 == null) {
            return;
        }
        this.u0 = (view.getMeasuredHeight() - this.r0.getPaddingBottom()) - this.s0.getMeasuredHeight();
    }

    @Override // cp7
    public final void k(int i, View view) {
        this.q0.b = 0;
        iy0 iy0Var = this.t0;
        if (iy0Var != null) {
            iy0Var.onStopNestedScroll(view);
        }
    }

    @Override // dp7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ep7 ep7Var;
        if (view != this.r0 || (ep7Var = this.s0) == null || ((u81) ep7Var).getListView() == null) {
            return;
        }
        lc9 listView = ((u81) this.s0).getListView();
        if (this.s0.getTop() == this.u0) {
            iArr[1] = i4;
            listView.scrollBy(0, i4);
        }
    }

    @Override // cp7
    public final boolean n(View view, View view2, int i, int i2) {
        return view.isAttachedToWindow() && i == 2;
    }

    @Override // osa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.v0 = true;
        ep7 ep7Var = this.s0;
        if (ep7Var != null) {
            ep7Var.addOnLayoutChangeListener(this);
        }
    }

    @Override // osa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.v0 = false;
        ep7 ep7Var = this.s0;
        if (ep7Var != null) {
            ep7Var.removeOnLayoutChangeListener(this);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Z();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Z();
    }

    @Override // cp7
    public final void q(View view, View view2, int i, int i2) {
        this.q0.b = i;
    }

    @Override // cp7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        ep7 ep7Var;
        if (view != this.r0 || (ep7Var = this.s0) == null || ((u81) ep7Var).getListView() == null) {
            return;
        }
        int top = this.s0.getTop();
        if (i2 >= 0) {
            iy0 iy0Var = this.t0;
            if (iy0Var != null) {
                iy0Var.onNestedPreScroll(view, i, i2, iArr);
                return;
            }
            return;
        }
        if (top > this.u0) {
            if (this.t0 == null || this.r0.canScrollVertically(i2)) {
                return;
            }
            this.t0.onNestedScroll(view, 0, 0, i, i2);
            return;
        }
        lc9 listView = ((u81) this.s0).getListView();
        int K0 = ((u86) listView.getLayoutManager()).K0();
        if (K0 != -1) {
            od9 L = listView.L(K0);
            int top2 = L != null ? L.a.getTop() : -1;
            int paddingTop = listView.getPaddingTop();
            if (top2 == paddingTop && K0 == 0) {
                return;
            }
            iArr[1] = K0 != 0 ? i2 : Math.max(i2, top2 - paddingTop);
            listView.scrollBy(0, i2);
        }
    }

    public void setBottomSheetContainerView(iy0 iy0Var) {
        this.t0 = iy0Var;
    }

    public void setChildLayout(ep7 ep7Var) {
        if (this.s0 != ep7Var) {
            this.s0 = ep7Var;
            if (this.v0 && ep7Var != null) {
                u81 u81Var = (u81) ep7Var;
                if (u81Var.getListView() != null) {
                    u81Var.getListView().addOnLayoutChangeListener(this);
                }
            }
        }
        Z();
    }

    public void setTargetListView(View view) {
        this.r0 = view;
        Z();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
    }

    @Override // cp7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
