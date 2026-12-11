// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class sq7 extends bva implements qq7, View.OnLayoutChangeListener {
    public final k89 T;
    public View U;
    public rq7 V;
    public ty0 W;
    public int a0;
    public boolean b0;

    public sq7(Context context) {
        super(context, null);
        this.T = new k89((byte) 3);
    }

    public final void R() {
        View view = this.U;
        if (view == null || this.V == null) {
            return;
        }
        this.a0 = (view.getMeasuredHeight() - this.U.getPaddingBottom()) - this.V.getMeasuredHeight();
    }

    @Override // pq7
    public final void k(int i, View view) {
        this.T.b = 0;
        ty0 ty0Var = this.W;
        if (ty0Var != null) {
            ty0Var.onStopNestedScroll(view);
        }
    }

    @Override // qq7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        rq7 rq7Var;
        if (view != this.U || (rq7Var = this.V) == null || ((g91) rq7Var).getListView() == null) {
            return;
        }
        ye9 listView = ((g91) this.V).getListView();
        if (this.V.getTop() == this.a0) {
            iArr[1] = i4;
            listView.scrollBy(0, i4);
        }
    }

    @Override // pq7
    public final boolean n(View view, View view2, int i, int i2) {
        return view.isAttachedToWindow() && i == 2;
    }

    @Override // bva, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b0 = true;
        rq7 rq7Var = this.V;
        if (rq7Var != null) {
            rq7Var.addOnLayoutChangeListener(this);
        }
    }

    @Override // bva, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b0 = false;
        rq7 rq7Var = this.V;
        if (rq7Var != null) {
            rq7Var.removeOnLayoutChangeListener(this);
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

    @Override // pq7
    public final void q(View view, View view2, int i, int i2) {
        this.T.b = i;
    }

    @Override // pq7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        rq7 rq7Var;
        if (view != this.U || (rq7Var = this.V) == null || ((g91) rq7Var).getListView() == null) {
            return;
        }
        int top = this.V.getTop();
        if (i2 >= 0) {
            ty0 ty0Var = this.W;
            if (ty0Var != null) {
                ty0Var.onNestedPreScroll(view, i, i2, iArr);
                return;
            }
            return;
        }
        if (top > this.a0) {
            if (this.W == null || this.U.canScrollVertically(i2)) {
                return;
            }
            this.W.onNestedScroll(view, 0, 0, i, i2);
            return;
        }
        ye9 listView = ((g91) this.V).getListView();
        int K0 = ((pa6) listView.getLayoutManager()).K0();
        if (K0 != -1) {
            zf9 L = listView.L(K0);
            int top2 = L != null ? L.a.getTop() : -1;
            int paddingTop = listView.getPaddingTop();
            if (top2 == paddingTop && K0 == 0) {
                return;
            }
            iArr[1] = K0 != 0 ? i2 : Math.max(i2, top2 - paddingTop);
            listView.scrollBy(0, i2);
        }
    }

    public void setBottomSheetContainerView(ty0 ty0Var) {
        this.W = ty0Var;
    }

    public void setChildLayout(rq7 rq7Var) {
        if (this.V != rq7Var) {
            this.V = rq7Var;
            if (this.b0 && rq7Var != null) {
                g91 g91Var = (g91) rq7Var;
                if (g91Var.getListView() != null) {
                    g91Var.getListView().addOnLayoutChangeListener(this);
                }
            }
        }
        R();
    }

    public void setTargetListView(View view) {
        this.U = view;
        R();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
    }

    @Override // pq7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
