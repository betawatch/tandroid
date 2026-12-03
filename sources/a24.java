// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class a24 extends pc9 {
    public boolean g3;
    public final /* synthetic */ s44 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a24(s44 s44Var, Context context) {
        super(context, null);
        this.h3 = s44Var;
    }

    @Override // pc9, mc9, android.view.ViewGroup, android.view.View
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

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        s44 s44Var = this.h3;
        if (s44Var.f) {
            return false;
        }
        py2 e = py2.e();
        a24 a24Var = s44Var.E0;
        s44Var.getMeasuredHeight();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, a24Var, s44Var.h2, this.o2);
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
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

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
