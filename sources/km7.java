// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class km7 extends gla implements im7, View.OnLayoutChangeListener {
    public final a29 a0;
    public View b0;
    public jm7 c0;
    public ly0 d0;
    public int e0;
    public boolean f0;

    public km7(Context context) {
        super(context, null);
        this.a0 = new a29((byte) 4);
    }

    public final void Q() {
        View view = this.b0;
        if (view == null || this.c0 == null) {
            return;
        }
        this.e0 = (view.getMeasuredHeight() - this.b0.getPaddingBottom()) - this.c0.getMeasuredHeight();
    }

    @Override // hm7
    public final void k(int i, View view) {
        this.a0.b = 0;
        ly0 ly0Var = this.d0;
        if (ly0Var != null) {
            ly0Var.onStopNestedScroll(view);
        }
    }

    @Override // im7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        jm7 jm7Var;
        if (view != this.b0 || (jm7Var = this.c0) == null || ((y81) jm7Var).getListView() == null) {
            return;
        }
        a89 listView = ((y81) this.c0).getListView();
        if (this.c0.getTop() == this.e0) {
            iArr[1] = i4;
            listView.scrollBy(0, i4);
        }
    }

    @Override // hm7
    public final boolean n(View view, View view2, int i, int i2) {
        return view.isAttachedToWindow() && i == 2;
    }

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f0 = true;
        jm7 jm7Var = this.c0;
        if (jm7Var != null) {
            jm7Var.addOnLayoutChangeListener(this);
        }
    }

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f0 = false;
        jm7 jm7Var = this.c0;
        if (jm7Var != null) {
            jm7Var.removeOnLayoutChangeListener(this);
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

    @Override // hm7
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    @Override // hm7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        jm7 jm7Var;
        if (view != this.b0 || (jm7Var = this.c0) == null || ((y81) jm7Var).getListView() == null) {
            return;
        }
        int top = this.c0.getTop();
        if (i2 >= 0) {
            ly0 ly0Var = this.d0;
            if (ly0Var != null) {
                ly0Var.onNestedPreScroll(view, i, i2, iArr);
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
        a89 listView = ((y81) this.c0).getListView();
        int K0 = ((h66) listView.getLayoutManager()).K0();
        if (K0 != -1) {
            z89 N = listView.N(K0);
            int top2 = N != null ? N.a.getTop() : -1;
            int paddingTop = listView.getPaddingTop();
            if (top2 == paddingTop && K0 == 0) {
                return;
            }
            iArr[1] = K0 != 0 ? i2 : Math.max(i2, top2 - paddingTop);
            listView.scrollBy(0, i2);
        }
    }

    public void setBottomSheetContainerView(ly0 ly0Var) {
        this.d0 = ly0Var;
    }

    public void setChildLayout(jm7 jm7Var) {
        if (this.c0 != jm7Var) {
            this.c0 = jm7Var;
            if (this.f0 && jm7Var != null) {
                y81 y81Var = (y81) jm7Var;
                if (y81Var.getListView() != null) {
                    y81Var.getListView().addOnLayoutChangeListener(this);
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

    @Override // hm7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
