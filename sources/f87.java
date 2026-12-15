// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class f87 extends dg9 {
    public boolean g3;
    public boolean h3;
    public int i3;
    public int j3;
    public final /* synthetic */ g87 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f87(g87 g87Var, Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.k3 = g87Var;
        setOnScrollListener(new br2(this, (byte) 26));
        i(new e87(this));
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        g87 g87Var = this.k3;
        w77 w77Var = g87Var.f;
        f38 f38Var = g87Var.e;
        boolean z = g87Var.c.t;
        boolean z2 = this.h3;
        if (!z ? z2 || f38Var == null || f38Var.e == null || !f38Var.f || motionEvent.getY() >= f38Var.e.getBottom() : z2 || f38Var == null || f38Var.e == null || !f38Var.f || motionEvent.getY() <= f38Var.e.getTop()) {
            boolean z3 = !this.g3 && iz2.e().h(motionEvent, g87Var.b, null, this.o2);
            if (((w77Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && w77Var.N()) {
                if (w77Var.o0 == null) {
                    h34 h34Var = new h34(w77Var, w77Var.f, w77Var.n, w77Var.r, (byte) 1);
                    w77Var.o0 = h34Var;
                    h34Var.a();
                }
                w77Var.o0.b();
            }
            if (super.onInterceptTouchEvent(motionEvent) || z3) {
                return true;
            }
        }
        return false;
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = i4 - i2;
        g87 g87Var = this.k3;
        boolean g = g87Var.g();
        nb6 currentLayoutManager = g87Var.getCurrentLayoutManager();
        int K0 = g ? currentLayoutManager.K0() : currentLayoutManager.M0();
        View m = currentLayoutManager.m(K0);
        if (m != null) {
            i5 = m.getTop() - (g ? 0 : this.j3 - i7);
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (g87Var.J) {
            g87Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            g87Var.I = false;
            g87Var.J = false;
        } else if (K0 != -1 && i6 == this.i3 && i7 - this.j3 != 0) {
            g87Var.I = true;
            currentLayoutManager.h1(K0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            g87Var.I = false;
        }
        this.j3 = i7;
        this.i3 = i6;
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        g87 g87Var = this.k3;
        f38 f38Var = g87Var.e;
        if (f38Var != null) {
            f38Var.d = Integer.valueOf(size);
            wb wbVar = f38Var.e;
            if (wbVar != null) {
                wbVar.requestLayout();
            }
        }
        float min = (int) Math.min(bm.M(126.0f), bm.q.y * 0.22f);
        g87Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), TLObject.FLAG_30));
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        g87 g87Var = this.k3;
        f38 f38Var = g87Var.e;
        boolean z = g87Var.c.t;
        boolean z2 = this.h3;
        if (z) {
            if (!z2 && f38Var != null && f38Var.e != null && f38Var.f && motionEvent.getY() > f38Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && f38Var != null && f38Var.e != null && f38Var.f && motionEvent.getY() < f38Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        g87 g87Var = this.k3;
        g87Var.invalidate();
        g87Var.b();
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.k3.I) {
            return;
        }
        super.requestLayout();
    }

    @Override // dg9, android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        g87 g87Var = this.k3;
        g87Var.invalidate();
        g87Var.b();
    }
}
