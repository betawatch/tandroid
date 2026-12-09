// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class j24 extends jf9 {
    public boolean h3;
    public final /* synthetic */ a54 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j24(a54 a54Var, Context context) {
        super(context, null);
        this.i3 = a54Var;
    }

    @Override // jf9, hf9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.i3.n2.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        a54 a54Var = this.i3;
        v44 v44Var = a54Var.A0;
        byte b = 0;
        if (a54Var.D0 != null) {
            a54Var.C0.setUnderlineHeight(a54Var.E0.canScrollVertically(-1) ? bm.h1() : 0);
        }
        if (v44Var != null && getAdapter() == v44Var && v44Var.d == 0) {
            v44 v44Var2 = v44Var.P.x;
            if (v44Var2.R.H0.G || v44Var2.E) {
                return;
            }
            if (a54Var.F0.M0() + 50 > v44Var.b()) {
                u44 u44Var = v44Var.P;
                Objects.requireNonNull(u44Var);
                bm.f3(new i24(u44Var, b));
            }
        }
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a54 a54Var = this.i3;
        if (a54Var.f) {
            return false;
        }
        yy2 e = yy2.e();
        j24 j24Var = a54Var.E0;
        a54Var.getMeasuredHeight();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, j24Var, a54Var.h2, this.o2);
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a54 a54Var = this.i3;
        if (a54Var.J0 && a54Var.z0.b() > 0) {
            this.h3 = true;
            a54Var.F0.g1(0, 0);
            a54Var.J0 = false;
            this.h3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        a54Var.n(true);
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h3) {
            return;
        }
        super.requestLayout();
    }
}
