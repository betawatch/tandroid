// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o64 extends oo9 {
    public boolean i3;
    public boolean j3;
    public final /* synthetic */ j94 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o64(j94 j94Var, Context context) {
        super(context, null);
        this.k3 = j94Var;
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        h13 e = h13.e();
        j94 j94Var = this.k3;
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, j94Var.l0, j94Var.j2, this.r2);
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        j94 j94Var = this.k3;
        if (j94Var.u0 && j94Var.r0.K > 1) {
            this.i3 = true;
            j94Var.m0.g1(0, 0);
            j94Var.s0.setVisibility(0);
            j94Var.t0.k(0, 0);
            j94Var.u0 = false;
            this.i3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        j94Var.k(true);
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.j3) {
            return;
        }
        this.k3.r0.f();
        this.j3 = true;
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.i3) {
            return;
        }
        super.requestLayout();
    }
}
