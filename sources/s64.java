// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s64 extends un9 {
    public boolean i3;
    public boolean j3;
    public final /* synthetic */ n94 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s64(n94 n94Var, Context context) {
        super(context, null);
        this.k3 = n94Var;
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        n13 e = n13.e();
        n94 n94Var = this.k3;
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, n94Var.l0, n94Var.j2, this.r2);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        n94 n94Var = this.k3;
        if (n94Var.u0 && n94Var.r0.K > 1) {
            this.i3 = true;
            n94Var.m0.g1(0, 0);
            n94Var.s0.setVisibility(0);
            n94Var.t0.k(0, 0);
            n94Var.u0 = false;
            this.i3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        n94Var.k(true);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.j3) {
            return;
        }
        this.k3.r0.f();
        this.j3 = true;
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.i3) {
            return;
        }
        super.requestLayout();
    }
}
