// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class i04 extends ta9 {
    public boolean g3;
    public final /* synthetic */ a34 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i04(a34 a34Var, Context context) {
        super(context, null);
        this.h3 = a34Var;
    }

    @Override // ta9, ra9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.h3.n2.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        a34 a34Var = this.h3;
        v24 v24Var = a34Var.A0;
        byte b = 0;
        if (a34Var.D0 != null) {
            a34Var.C0.setUnderlineHeight(a34Var.E0.canScrollVertically(-1) ? hl.f1() : 0);
        }
        if (v24Var != null && getAdapter() == v24Var && v24Var.d == 0) {
            v24 v24Var2 = v24Var.P.x;
            if (v24Var2.R.H0.G || v24Var2.E) {
                return;
            }
            if (a34Var.F0.M0() + 50 > v24Var.b()) {
                u24 u24Var = v24Var.P;
                Objects.requireNonNull(u24Var);
                hl.d3(new h04(u24Var, b));
            }
        }
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a34 a34Var = this.h3;
        if (a34Var.f) {
            return false;
        }
        cx2 e = cx2.e();
        i04 i04Var = a34Var.E0;
        a34Var.getMeasuredHeight();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, i04Var, a34Var.h2, this.o2);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a34 a34Var = this.h3;
        if (a34Var.J0 && a34Var.z0.b() > 0) {
            this.g3 = true;
            a34Var.F0.g1(0, 0);
            a34Var.J0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        a34Var.n(true);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
