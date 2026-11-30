// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class a04 extends l99 {
    public boolean f3;
    public boolean g3;
    public final /* synthetic */ x24 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a04(x24 x24Var, Context context) {
        super(context, null);
        this.h3 = x24Var;
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ax2 e = ax2.e();
        x24 x24Var = this.h3;
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, x24Var.i0, x24Var.h2, this.o2);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        x24 x24Var = this.h3;
        if (x24Var.r0 && x24Var.o0.H > 1) {
            this.f3 = true;
            x24Var.j0.g1(0, 0);
            x24Var.p0.setVisibility(0);
            x24Var.q0.k(0, 0);
            x24Var.r0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        x24Var.k(true);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.g3) {
            return;
        }
        this.h3.o0.f();
        this.g3 = true;
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3) {
            return;
        }
        super.requestLayout();
    }
}
