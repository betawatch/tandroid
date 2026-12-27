// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class t64 extends qo9 {
    public boolean j3;
    public final /* synthetic */ j94 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t64(j94 j94Var, Context context) {
        super(context, null);
        this.k3 = j94Var;
    }

    @Override // qo9, oo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.k3.p2.g();
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        j94 j94Var = this.k3;
        if (j94Var.f) {
            return false;
        }
        h13 e = h13.e();
        t64 t64Var = j94Var.H0;
        j94Var.getMeasuredHeight();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, t64Var, j94Var.j2, this.r2);
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        j94 j94Var = this.k3;
        if (j94Var.M0 && j94Var.C0.b() > 0) {
            this.j3 = true;
            j94Var.I0.g1(0, 0);
            j94Var.M0 = false;
            this.j3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        j94Var.n(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        j94 j94Var = this.k3;
        e94 e94Var = j94Var.D0;
        byte b = 0;
        if (j94Var.G0 != null) {
            j94Var.F0.setUnderlineHeight(j94Var.H0.canScrollVertically(-1) ? an.i1() : 0);
        }
        if (e94Var != null && getAdapter() == e94Var && e94Var.d == 0) {
            e94 e94Var2 = e94Var.S.x;
            if (e94Var2.U.K0.J || e94Var2.H) {
                return;
            }
            if (j94Var.I0.M0() + 50 > e94Var.b()) {
                d94 d94Var = e94Var.S;
                Objects.requireNonNull(d94Var);
                an.h3(new s64(d94Var, b));
            }
        }
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j3) {
            return;
        }
        super.requestLayout();
    }
}
