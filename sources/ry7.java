// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ry7 extends c5b implements py7, View.OnLayoutChangeListener {
    public final bh9 a0;
    public View b0;
    public qy7 c0;
    public b01 d0;
    public int e0;
    public boolean f0;

    public ry7(Context context) {
        super(context, null);
        this.a0 = new bh9((byte) 3);
    }

    public final void R() {
        View view = this.b0;
        if (view == null || this.c0 == null) {
            return;
        }
        this.e0 = (view.getMeasuredHeight() - this.b0.getPaddingBottom()) - this.c0.getMeasuredHeight();
    }

    @Override // oy7
    public final void k(int i, View view) {
        this.a0.b = 0;
        b01 b01Var = this.d0;
        if (b01Var != null) {
            b01Var.onStopNestedScroll(view);
        }
    }

    @Override // py7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        qy7 qy7Var;
        if (view != this.b0 || (qy7Var = this.c0) == null || ((ta1) qy7Var).getListView() == null) {
            return;
        }
        pn9 listView = ((ta1) this.c0).getListView();
        if (this.c0.getTop() == this.e0) {
            iArr[1] = i4;
            listView.scrollBy(0, i4);
        }
    }

    @Override // oy7
    public final boolean n(View view, View view2, int i, int i2) {
        return view.isAttachedToWindow() && i == 2;
    }

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f0 = true;
        qy7 qy7Var = this.c0;
        if (qy7Var != null) {
            qy7Var.addOnLayoutChangeListener(this);
        }
    }

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f0 = false;
        qy7 qy7Var = this.c0;
        if (qy7Var != null) {
            qy7Var.removeOnLayoutChangeListener(this);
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

    @Override // oy7
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    @Override // oy7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        qy7 qy7Var;
        if (view != this.b0 || (qy7Var = this.c0) == null || ((ta1) qy7Var).getListView() == null) {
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
        pn9 listView = ((ta1) this.c0).getListView();
        int K0 = ((vh6) listView.getLayoutManager()).K0();
        if (K0 != -1) {
            qo9 N = listView.N(K0);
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

    public void setChildLayout(qy7 qy7Var) {
        if (this.c0 != qy7Var) {
            this.c0 = qy7Var;
            if (this.f0 && qy7Var != null) {
                ta1 ta1Var = (ta1) qy7Var;
                if (ta1Var.getListView() != null) {
                    ta1Var.getListView().addOnLayoutChangeListener(this);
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

    @Override // oy7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
