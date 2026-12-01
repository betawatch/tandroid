// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class a14 extends tb9 {
    public boolean f3;
    public boolean g3;
    public final /* synthetic */ x34 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a14(x34 x34Var, Context context) {
        super(context, null);
        this.h3 = x34Var;
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        vx2 e = vx2.e();
        x34 x34Var = this.h3;
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, x34Var.i0, x34Var.h2, this.o2);
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        x34 x34Var = this.h3;
        if (x34Var.r0 && x34Var.o0.H > 1) {
            this.f3 = true;
            x34Var.j0.g1(0, 0);
            x34Var.p0.setVisibility(0);
            x34Var.q0.k(0, 0);
            x34Var.r0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        x34Var.k(true);
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.g3) {
            return;
        }
        this.h3.o0.f();
        this.g3 = true;
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3) {
            return;
        }
        super.requestLayout();
    }
}
