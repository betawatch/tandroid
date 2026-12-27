// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n64 extends pn9 {
    public boolean i3;
    public boolean j3;
    public final /* synthetic */ i94 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n64(i94 i94Var, Context context) {
        super(context, null);
        this.k3 = i94Var;
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        g13 e = g13.e();
        i94 i94Var = this.k3;
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, i94Var.l0, i94Var.j2, this.r2);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        i94 i94Var = this.k3;
        if (i94Var.u0 && i94Var.r0.K > 1) {
            this.i3 = true;
            i94Var.m0.g1(0, 0);
            i94Var.s0.setVisibility(0);
            i94Var.t0.k(0, 0);
            i94Var.u0 = false;
            this.i3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        i94Var.k(true);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.j3) {
            return;
        }
        this.k3.r0.f();
        this.j3 = true;
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.i3) {
            return;
        }
        super.requestLayout();
    }
}
