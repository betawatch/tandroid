// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u64 extends uo9 {
    public boolean i3;
    public boolean j3;
    public final /* synthetic */ p94 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u64(p94 p94Var, Context context) {
        super(context, null);
        this.k3 = p94Var;
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        p13 e = p13.e();
        p94 p94Var = this.k3;
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, p94Var.l0, p94Var.j2, this.r2);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        p94 p94Var = this.k3;
        if (p94Var.u0 && p94Var.r0.K > 1) {
            this.i3 = true;
            p94Var.m0.g1(0, 0);
            p94Var.s0.setVisibility(0);
            p94Var.t0.k(0, 0);
            p94Var.u0 = false;
            this.i3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        p94Var.k(true);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.j3) {
            return;
        }
        this.k3.r0.f();
        this.j3 = true;
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.i3) {
            return;
        }
        super.requestLayout();
    }
}
