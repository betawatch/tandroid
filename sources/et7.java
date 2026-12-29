// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class et7 extends uwa implements ct7, View.OnLayoutChangeListener {
    public final ua9 a0;
    public View b0;
    public dt7 c0;
    public bz0 d0;
    public int e0;
    public boolean f0;

    public et7(Context context) {
        super(context, null);
        this.a0 = new ua9((byte) 3);
    }

    public final void Q() {
        View view = this.b0;
        if (view == null || this.c0 == null) {
            return;
        }
        this.e0 = (view.getMeasuredHeight() - this.b0.getPaddingBottom()) - this.c0.getMeasuredHeight();
    }

    @Override // bt7
    public final void k(int i, View view) {
        this.a0.b = 0;
        bz0 bz0Var = this.d0;
        if (bz0Var != null) {
            bz0Var.onStopNestedScroll(view);
        }
    }

    @Override // ct7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        dt7 dt7Var;
        if (view != this.b0 || (dt7Var = this.c0) == null || ((q91) dt7Var).getListView() == null) {
            return;
        }
        ch9 listView = ((q91) this.c0).getListView();
        if (this.c0.getTop() == this.e0) {
            iArr[1] = i4;
            listView.scrollBy(0, i4);
        }
    }

    @Override // bt7
    public final boolean n(View view, View view2, int i, int i2) {
        return view.isAttachedToWindow() && i == 2;
    }

    @Override // uwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f0 = true;
        dt7 dt7Var = this.c0;
        if (dt7Var != null) {
            dt7Var.addOnLayoutChangeListener(this);
        }
    }

    @Override // uwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f0 = false;
        dt7 dt7Var = this.c0;
        if (dt7Var != null) {
            dt7Var.removeOnLayoutChangeListener(this);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Q();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Q();
    }

    @Override // bt7
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    @Override // bt7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        dt7 dt7Var;
        if (view != this.b0 || (dt7Var = this.c0) == null || ((q91) dt7Var).getListView() == null) {
            return;
        }
        int top = this.c0.getTop();
        if (i2 >= 0) {
            bz0 bz0Var = this.d0;
            if (bz0Var != null) {
                bz0Var.onNestedPreScroll(view, i, i2, iArr);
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
        ch9 listView = ((q91) this.c0).getListView();
        int K0 = ((xb6) listView.getLayoutManager()).K0();
        if (K0 != -1) {
            ci9 N = listView.N(K0);
            int top2 = N != null ? N.a.getTop() : -1;
            int paddingTop = listView.getPaddingTop();
            if (top2 == paddingTop && K0 == 0) {
                return;
            }
            iArr[1] = K0 != 0 ? i2 : Math.max(i2, top2 - paddingTop);
            listView.scrollBy(0, i2);
        }
    }

    public void setBottomSheetContainerView(bz0 bz0Var) {
        this.d0 = bz0Var;
    }

    public void setChildLayout(dt7 dt7Var) {
        if (this.c0 != dt7Var) {
            this.c0 = dt7Var;
            if (this.f0 && dt7Var != null) {
                q91 q91Var = (q91) dt7Var;
                if (q91Var.getListView() != null) {
                    q91Var.getListView().addOnLayoutChangeListener(this);
                }
            }
        }
        Q();
    }

    public void setTargetListView(View view) {
        this.b0 = view;
        Q();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
    }

    @Override // bt7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
