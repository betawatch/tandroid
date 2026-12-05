// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class a24 extends vd9 {
    public boolean g3;
    public final /* synthetic */ s44 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a24(s44 s44Var, Context context) {
        super(context, null);
        this.h3 = s44Var;
    }

    @Override // vd9, td9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.h3.n2.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        s44 s44Var = this.h3;
        n44 n44Var = s44Var.A0;
        byte b = 0;
        if (s44Var.D0 != null) {
            s44Var.C0.setUnderlineHeight(s44Var.E0.canScrollVertically(-1) ? pl.g1() : 0);
        }
        if (n44Var != null && getAdapter() == n44Var && n44Var.d == 0) {
            n44 n44Var2 = n44Var.P.x;
            if (n44Var2.R.H0.G || n44Var2.E) {
                return;
            }
            if (s44Var.F0.M0() + 50 > n44Var.b()) {
                m44 m44Var = n44Var.P;
                Objects.requireNonNull(m44Var);
                pl.e3(new z14(m44Var, b));
            }
        }
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        s44 s44Var = this.h3;
        if (s44Var.f) {
            return false;
        }
        oy2 e = oy2.e();
        a24 a24Var = s44Var.E0;
        s44Var.getMeasuredHeight();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, a24Var, s44Var.h2, this.o2);
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        s44 s44Var = this.h3;
        if (s44Var.J0 && s44Var.z0.b() > 0) {
            this.g3 = true;
            s44Var.F0.g1(0, 0);
            s44Var.J0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        s44Var.n(true);
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
