// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class v14 extends mc9 {
    public boolean f3;
    public boolean g3;
    public final /* synthetic */ s44 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v14(s44 s44Var, Context context) {
        super(context, null);
        this.h3 = s44Var;
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        py2 e = py2.e();
        s44 s44Var = this.h3;
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, s44Var.i0, s44Var.h2, this.o2);
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        s44 s44Var = this.h3;
        if (s44Var.r0 && s44Var.o0.H > 1) {
            this.f3 = true;
            s44Var.j0.g1(0, 0);
            s44Var.p0.setVisibility(0);
            s44Var.q0.k(0, 0);
            s44Var.r0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        s44Var.k(true);
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.g3) {
            return;
        }
        this.h3.o0.f();
        this.g3 = true;
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3) {
            return;
        }
        super.requestLayout();
    }
}
