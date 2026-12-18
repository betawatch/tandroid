// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class s54 extends dn9 {
    public boolean k3;
    public final /* synthetic */ i84 l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s54(i84 i84Var, Context context) {
        super(context, null);
        this.l3 = i84Var;
    }

    @Override // dn9, bn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.l3.p2.g();
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        i84 i84Var = this.l3;
        if (i84Var.f) {
            return false;
        }
        n03 e = n03.e();
        s54 s54Var = i84Var.H0;
        i84Var.getMeasuredHeight();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, s54Var, i84Var.j2, this.r2);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        i84 i84Var = this.l3;
        if (i84Var.M0 && i84Var.C0.b() > 0) {
            this.k3 = true;
            i84Var.I0.g1(0, 0);
            i84Var.M0 = false;
            this.k3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        i84Var.n(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        i84 i84Var = this.l3;
        d84 d84Var = i84Var.D0;
        byte b = 0;
        if (i84Var.G0 != null) {
            i84Var.F0.setUnderlineHeight(i84Var.H0.canScrollVertically(-1) ? cm.h1() : 0);
        }
        if (d84Var == null || getAdapter() != d84Var || d84Var.d != 0 || d84Var.S.a() || d84Var.S.x.H) {
            return;
        }
        if (i84Var.I0.M0() + 50 > d84Var.b()) {
            c84 c84Var = d84Var.S;
            Objects.requireNonNull(c84Var);
            cm.f3(new r54(c84Var, b));
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.k3) {
            return;
        }
        super.requestLayout();
    }
}
