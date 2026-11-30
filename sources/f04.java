// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f04 extends n99 {
    public boolean g3;
    public final /* synthetic */ x24 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f04(x24 x24Var, Context context) {
        super(context, null);
        this.h3 = x24Var;
    }

    @Override // n99, l99, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.h3.n2.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        x24 x24Var = this.h3;
        s24 s24Var = x24Var.A0;
        byte b = 0;
        if (x24Var.D0 != null) {
            x24Var.C0.setUnderlineHeight(x24Var.E0.canScrollVertically(-1) ? gl.f1() : 0);
        }
        if (s24Var != null && getAdapter() == s24Var && s24Var.d == 0) {
            s24 s24Var2 = s24Var.P.x;
            if (s24Var2.R.H0.G || s24Var2.E) {
                return;
            }
            if (x24Var.F0.M0() + 50 > s24Var.b()) {
                r24 r24Var = s24Var.P;
                Objects.requireNonNull(r24Var);
                gl.d3(new e04(r24Var, b));
            }
        }
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        x24 x24Var = this.h3;
        if (x24Var.f) {
            return false;
        }
        ax2 e = ax2.e();
        f04 f04Var = x24Var.E0;
        x24Var.getMeasuredHeight();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, f04Var, x24Var.h2, this.o2);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        x24 x24Var = this.h3;
        if (x24Var.J0 && x24Var.z0.b() > 0) {
            this.g3 = true;
            x24Var.F0.g1(0, 0);
            x24Var.J0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        x24Var.n(true);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
