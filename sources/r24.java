// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class r24 extends dg9 {
    public boolean g3;
    public boolean h3;
    public final /* synthetic */ o54 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r24(o54 o54Var, Context context) {
        super(context, null);
        this.i3 = o54Var;
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        iz2 e = iz2.e();
        o54 o54Var = this.i3;
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, o54Var.i0, o54Var.h2, this.o2);
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        o54 o54Var = this.i3;
        if (o54Var.r0 && o54Var.o0.H > 1) {
            this.g3 = true;
            o54Var.j0.g1(0, 0);
            o54Var.p0.setVisibility(0);
            o54Var.q0.k(0, 0);
            o54Var.r0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        o54Var.k(true);
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.h3) {
            return;
        }
        this.i3.o0.f();
        this.h3 = true;
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
