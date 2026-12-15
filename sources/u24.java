// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class u24 extends cg9 {
    public boolean h3;
    public final /* synthetic */ m54 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u24(m54 m54Var, Context context) {
        super(context, null);
        this.i3 = m54Var;
    }

    @Override // cg9, ag9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.i3.n2.g();
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        m54 m54Var = this.i3;
        if (m54Var.f) {
            return false;
        }
        iz2 e = iz2.e();
        u24 u24Var = m54Var.E0;
        m54Var.getMeasuredHeight();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, u24Var, m54Var.h2, this.o2);
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m54 m54Var = this.i3;
        if (m54Var.J0 && m54Var.z0.b() > 0) {
            this.h3 = true;
            m54Var.F0.g1(0, 0);
            m54Var.J0 = false;
            this.h3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        m54Var.n(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        m54 m54Var = this.i3;
        h54 h54Var = m54Var.A0;
        byte b = 0;
        if (m54Var.D0 != null) {
            m54Var.C0.setUnderlineHeight(m54Var.E0.canScrollVertically(-1) ? bm.h1() : 0);
        }
        if (h54Var != null && getAdapter() == h54Var && h54Var.d == 0) {
            h54 h54Var2 = h54Var.P.x;
            if (h54Var2.R.H0.G || h54Var2.E) {
                return;
            }
            if (m54Var.F0.M0() + 50 > h54Var.b()) {
                g54 g54Var = h54Var.P;
                Objects.requireNonNull(g54Var);
                bm.f3(new t24(g54Var, b));
            }
        }
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h3) {
            return;
        }
        super.requestLayout();
    }
}
