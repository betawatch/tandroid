// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class d04 extends ra9 {
    public boolean f3;
    public boolean g3;
    public final /* synthetic */ a34 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d04(a34 a34Var, Context context) {
        super(context, null);
        this.h3 = a34Var;
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        cx2 e = cx2.e();
        a34 a34Var = this.h3;
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, a34Var.i0, a34Var.h2, this.o2);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a34 a34Var = this.h3;
        if (a34Var.r0 && a34Var.o0.H > 1) {
            this.f3 = true;
            a34Var.j0.g1(0, 0);
            a34Var.p0.setVisibility(0);
            a34Var.q0.k(0, 0);
            a34Var.r0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        a34Var.k(true);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.g3) {
            return;
        }
        this.h3.o0.f();
        this.g3 = true;
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3) {
            return;
        }
        super.requestLayout();
    }
}
