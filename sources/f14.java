// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class f14 extends wb9 {
    public boolean g3;
    public final /* synthetic */ x34 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f14(x34 x34Var, Context context) {
        super(context, null);
        this.h3 = x34Var;
    }

    @Override // wb9, tb9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.h3.n2.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        x34 x34Var = this.h3;
        s34 s34Var = x34Var.A0;
        byte b = 0;
        if (x34Var.D0 != null) {
            x34Var.C0.setUnderlineHeight(x34Var.E0.canScrollVertically(-1) ? gl.f1() : 0);
        }
        if (s34Var != null && getAdapter() == s34Var && s34Var.d == 0) {
            s34 s34Var2 = s34Var.P.x;
            if (s34Var2.R.H0.G || s34Var2.E) {
                return;
            }
            if (x34Var.F0.M0() + 50 > s34Var.b()) {
                r34 r34Var = s34Var.P;
                Objects.requireNonNull(r34Var);
                gl.d3(new e14(r34Var, b));
            }
        }
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        x34 x34Var = this.h3;
        if (x34Var.f) {
            return false;
        }
        vx2 e = vx2.e();
        f14 f14Var = x34Var.E0;
        x34Var.getMeasuredHeight();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, f14Var, x34Var.h2, this.o2);
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        x34 x34Var = this.h3;
        if (x34Var.J0 && x34Var.z0.b() > 0) {
            this.g3 = true;
            x34Var.F0.g1(0, 0);
            x34Var.J0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        x34Var.n(true);
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
