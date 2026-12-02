// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class u14 extends mc9 {
    public boolean f3;
    public boolean g3;
    public final /* synthetic */ r44 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u14(r44 r44Var, Context context) {
        super(context, null);
        this.h3 = r44Var;
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        oy2 e = oy2.e();
        r44 r44Var = this.h3;
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, r44Var.i0, r44Var.h2, this.o2);
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        r44 r44Var = this.h3;
        if (r44Var.r0 && r44Var.o0.H > 1) {
            this.f3 = true;
            r44Var.j0.g1(0, 0);
            r44Var.p0.setVisibility(0);
            r44Var.q0.k(0, 0);
            r44Var.r0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        r44Var.k(true);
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
