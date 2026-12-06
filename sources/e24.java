// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class e24 extends ee9 {
    public boolean h3;
    public final /* synthetic */ w44 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e24(w44 w44Var, Context context) {
        super(context, null);
        this.i3 = w44Var;
    }

    @Override // ee9, ce9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.i3.n2.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        w44 w44Var = this.i3;
        r44 r44Var = w44Var.A0;
        byte b = 0;
        if (w44Var.D0 != null) {
            w44Var.C0.setUnderlineHeight(w44Var.E0.canScrollVertically(-1) ? ul.g1() : 0);
        }
        if (r44Var != null && getAdapter() == r44Var && r44Var.d == 0) {
            r44 r44Var2 = r44Var.P.x;
            if (r44Var2.R.H0.G || r44Var2.E) {
                return;
            }
            if (w44Var.F0.M0() + 50 > r44Var.b()) {
                q44 q44Var = r44Var.P;
                Objects.requireNonNull(q44Var);
                ul.e3(new d24(q44Var, b));
            }
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        w44 w44Var = this.i3;
        if (w44Var.f) {
            return false;
        }
        ty2 e = ty2.e();
        e24 e24Var = w44Var.E0;
        w44Var.getMeasuredHeight();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, e24Var, w44Var.h2, this.o2);
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        w44 w44Var = this.i3;
        if (w44Var.J0 && w44Var.z0.b() > 0) {
            this.h3 = true;
            w44Var.F0.g1(0, 0);
            w44Var.J0 = false;
            this.h3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        w44Var.n(true);
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h3) {
            return;
        }
        super.requestLayout();
    }
}
