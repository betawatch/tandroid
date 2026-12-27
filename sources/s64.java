// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s64 extends rn9 {
    public boolean j3;
    public final /* synthetic */ i94 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s64(i94 i94Var, Context context) {
        super(context, null);
        this.k3 = i94Var;
    }

    @Override // rn9, pn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.k3.p2.g();
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        i94 i94Var = this.k3;
        if (i94Var.f) {
            return false;
        }
        g13 e = g13.e();
        s64 s64Var = i94Var.H0;
        i94Var.getMeasuredHeight();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, s64Var, i94Var.j2, this.r2);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        i94 i94Var = this.k3;
        if (i94Var.M0 && i94Var.C0.b() > 0) {
            this.j3 = true;
            i94Var.I0.g1(0, 0);
            i94Var.M0 = false;
            this.j3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        i94Var.n(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        i94 i94Var = this.k3;
        d94 d94Var = i94Var.D0;
        byte b = 0;
        if (i94Var.G0 != null) {
            i94Var.F0.setUnderlineHeight(i94Var.H0.canScrollVertically(-1) ? an.i1() : 0);
        }
        if (d94Var != null && getAdapter() == d94Var && d94Var.d == 0) {
            d94 d94Var2 = d94Var.S.x;
            if (d94Var2.U.K0.J || d94Var2.H) {
                return;
            }
            if (i94Var.I0.M0() + 50 > d94Var.b()) {
                c94 c94Var = d94Var.S;
                Objects.requireNonNull(c94Var);
                an.h3(new r64(c94Var, b));
            }
        }
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j3) {
            return;
        }
        super.requestLayout();
    }
}
