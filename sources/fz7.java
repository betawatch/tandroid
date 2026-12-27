// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class fz7 extends b6b implements dz7, View.OnLayoutChangeListener {
    public final ai9 a0;
    public View b0;
    public ez7 c0;
    public b01 d0;
    public int e0;
    public boolean f0;

    public fz7(Context context) {
        super(context, null);
        this.a0 = new ai9((byte) 3);
    }

    public final void R() {
        View view = this.b0;
        if (view == null || this.c0 == null) {
            return;
        }
        this.e0 = (view.getMeasuredHeight() - this.b0.getPaddingBottom()) - this.c0.getMeasuredHeight();
    }

    @Override // cz7
    public final void k(int i, View view) {
        this.a0.b = 0;
        b01 b01Var = this.d0;
        if (b01Var != null) {
            b01Var.onStopNestedScroll(view);
        }
    }

    @Override // dz7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ez7 ez7Var;
        if (view != this.b0 || (ez7Var = this.c0) == null || ((ua1) ez7Var).getListView() == null) {
            return;
        }
        oo9 listView = ((ua1) this.c0).getListView();
        if (this.c0.getTop() == this.e0) {
            iArr[1] = i4;
            listView.scrollBy(0, i4);
        }
    }

    @Override // cz7
    public final boolean n(View view, View view2, int i, int i2) {
        return view.isAttachedToWindow() && i == 2;
    }

    @Override // b6b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f0 = true;
        ez7 ez7Var = this.c0;
        if (ez7Var != null) {
            ez7Var.addOnLayoutChangeListener(this);
        }
    }

    @Override // b6b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f0 = false;
        ez7 ez7Var = this.c0;
        if (ez7Var != null) {
            ez7Var.removeOnLayoutChangeListener(this);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        R();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        R();
    }

    @Override // cz7
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    @Override // cz7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        ez7 ez7Var;
        if (view != this.b0 || (ez7Var = this.c0) == null || ((ua1) ez7Var).getListView() == null) {
            return;
        }
        int top = this.c0.getTop();
        if (i2 >= 0) {
            b01 b01Var = this.d0;
            if (b01Var != null) {
                b01Var.onNestedPreScroll(view, i, i2, iArr);
                return;
            }
            return;
        }
        if (top > this.e0) {
            if (this.d0 == null || this.b0.canScrollVertically(i2)) {
                return;
            }
            this.d0.onNestedScroll(view, 0, 0, i, i2);
            return;
        }
        oo9 listView = ((ua1) this.c0).getListView();
        int K0 = ((xh6) listView.getLayoutManager()).K0();
        if (K0 != -1) {
            pp9 N = listView.N(K0);
            int top2 = N != null ? N.a.getTop() : -1;
            int paddingTop = listView.getPaddingTop();
            if (top2 == paddingTop && K0 == 0) {
                return;
            }
            iArr[1] = K0 != 0 ? i2 : Math.max(i2, top2 - paddingTop);
            listView.scrollBy(0, i2);
        }
    }

    public void setBottomSheetContainerView(b01 b01Var) {
        this.d0 = b01Var;
    }

    public void setChildLayout(ez7 ez7Var) {
        if (this.c0 != ez7Var) {
            this.c0 = ez7Var;
            if (this.f0 && ez7Var != null) {
                ua1 ua1Var = (ua1) ez7Var;
                if (ua1Var.getListView() != null) {
                    ua1Var.getListView().addOnLayoutChangeListener(this);
                }
            }
        }
        R();
    }

    public void setTargetListView(View view) {
        this.b0 = view;
        R();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
    }

    @Override // cz7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
