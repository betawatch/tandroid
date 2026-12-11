// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c24 extends ye9 {
    public boolean g3;
    public boolean h3;
    public final /* synthetic */ y44 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c24(y44 y44Var, Context context) {
        super(context, null);
        this.i3 = y44Var;
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        vy2 e = vy2.e();
        y44 y44Var = this.i3;
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, y44Var.i0, y44Var.h2, this.o2);
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        y44 y44Var = this.i3;
        if (y44Var.r0 && y44Var.o0.H > 1) {
            this.g3 = true;
            y44Var.j0.g1(0, 0);
            y44Var.p0.setVisibility(0);
            y44Var.q0.k(0, 0);
            y44Var.r0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        y44Var.k(true);
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.h3) {
            return;
        }
        this.i3.o0.f();
        this.h3 = true;
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
