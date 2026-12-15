// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class ur7 extends pwa implements sr7, View.OnLayoutChangeListener {
    public final r99 U;
    public View V;
    public tr7 W;
    public ty0 a0;
    public int b0;
    public boolean c0;

    public ur7(Context context) {
        super(context, null);
        this.U = new r99((byte) 3);
    }

    public final void R() {
        View view = this.V;
        if (view == null || this.W == null) {
            return;
        }
        this.b0 = (view.getMeasuredHeight() - this.V.getPaddingBottom()) - this.W.getMeasuredHeight();
    }

    @Override // rr7
    public final void k(int i, View view) {
        this.U.b = 0;
        ty0 ty0Var = this.a0;
        if (ty0Var != null) {
            ty0Var.onStopNestedScroll(view);
        }
    }

    @Override // sr7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        tr7 tr7Var;
        if (view != this.V || (tr7Var = this.W) == null || ((j91) tr7Var).getListView() == null) {
            return;
        }
        gg9 listView = ((j91) this.W).getListView();
        if (this.W.getTop() == this.b0) {
            iArr[1] = i4;
            listView.scrollBy(0, i4);
        }
    }

    @Override // rr7
    public final boolean n(View view, View view2, int i, int i2) {
        return view.isAttachedToWindow() && i == 2;
    }

    @Override // pwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c0 = true;
        tr7 tr7Var = this.W;
        if (tr7Var != null) {
            tr7Var.addOnLayoutChangeListener(this);
        }
    }

    @Override // pwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c0 = false;
        tr7 tr7Var = this.W;
        if (tr7Var != null) {
            tr7Var.removeOnLayoutChangeListener(this);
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

    @Override // rr7
    public final void q(View view, View view2, int i, int i2) {
        this.U.b = i;
    }

    @Override // rr7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        tr7 tr7Var;
        if (view != this.V || (tr7Var = this.W) == null || ((j91) tr7Var).getListView() == null) {
            return;
        }
        int top = this.W.getTop();
        if (i2 >= 0) {
            ty0 ty0Var = this.a0;
            if (ty0Var != null) {
                ty0Var.onNestedPreScroll(view, i, i2, iArr);
                return;
            }
            return;
        }
        if (top > this.b0) {
            if (this.a0 == null || this.V.canScrollVertically(i2)) {
                return;
            }
            this.a0.onNestedScroll(view, 0, 0, i, i2);
            return;
        }
        gg9 listView = ((j91) this.W).getListView();
        int K0 = ((qb6) listView.getLayoutManager()).K0();
        if (K0 != -1) {
            hh9 M = listView.M(K0);
            int top2 = M != null ? M.a.getTop() : -1;
            int paddingTop = listView.getPaddingTop();
            if (top2 == paddingTop && K0 == 0) {
                return;
            }
            iArr[1] = K0 != 0 ? i2 : Math.max(i2, top2 - paddingTop);
            listView.scrollBy(0, i2);
        }
    }

    public void setBottomSheetContainerView(ty0 ty0Var) {
        this.a0 = ty0Var;
    }

    public void setChildLayout(tr7 tr7Var) {
        if (this.W != tr7Var) {
            this.W = tr7Var;
            if (this.c0 && tr7Var != null) {
                j91 j91Var = (j91) tr7Var;
                if (j91Var.getListView() != null) {
                    j91Var.getListView().addOnLayoutChangeListener(this);
                }
            }
        }
        R();
    }

    public void setTargetListView(View view) {
        this.V = view;
        R();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
    }

    @Override // rr7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
