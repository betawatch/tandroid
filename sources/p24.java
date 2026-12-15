// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class p24 extends ag9 {
    public boolean g3;
    public boolean h3;
    public final /* synthetic */ m54 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p24(m54 m54Var, Context context) {
        super(context, null);
        this.i3 = m54Var;
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        iz2 e = iz2.e();
        m54 m54Var = this.i3;
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, m54Var.i0, m54Var.h2, this.o2);
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m54 m54Var = this.i3;
        if (m54Var.r0 && m54Var.o0.H > 1) {
            this.g3 = true;
            m54Var.j0.g1(0, 0);
            m54Var.p0.setVisibility(0);
            m54Var.q0.k(0, 0);
            m54Var.r0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        m54Var.k(true);
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.h3) {
            return;
        }
        this.i3.o0.f();
        this.h3 = true;
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
