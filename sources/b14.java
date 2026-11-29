// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b14 extends w99 {
    public boolean g3;
    public final /* synthetic */ t34 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b14(t34 t34Var, Context context) {
        super(context, null);
        this.h3 = t34Var;
    }

    @Override // w99, u99, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.h3.n2.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void n0(int i) {
        t34 t34Var = this.h3;
        o34 o34Var = t34Var.A0;
        byte b = 0;
        if (t34Var.D0 != null) {
            t34Var.C0.setUnderlineHeight(t34Var.E0.canScrollVertically(-1) ? hm.e1() : 0);
        }
        if (o34Var != null && getAdapter() == o34Var && o34Var.d == 0) {
            o34 o34Var2 = o34Var.P.x;
            if (o34Var2.R.H0.G || o34Var2.E) {
                return;
            }
            if (t34Var.F0.M0() + 50 > o34Var.b()) {
                n34 n34Var = o34Var.P;
                Objects.requireNonNull(n34Var);
                hm.c3(new a14(n34Var, b));
            }
        }
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        t34 t34Var = this.h3;
        if (t34Var.f) {
            return false;
        }
        xx2 e = xx2.e();
        b14 b14Var = t34Var.E0;
        t34Var.getMeasuredHeight();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, b14Var, t34Var.h2, this.o2);
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        t34 t34Var = this.h3;
        if (t34Var.J0 && t34Var.z0.b() > 0) {
            this.g3 = true;
            t34Var.F0.g1(0, 0);
            t34Var.J0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        t34Var.n(true);
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
