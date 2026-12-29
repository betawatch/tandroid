// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class k97 extends ch9 {
    public boolean i3;
    public boolean j3;
    public int k3;
    public int l3;
    public final /* synthetic */ l97 m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k97(l97 l97Var, Context context, ule uleVar) {
        super(context, uleVar);
        this.m3 = l97Var;
        setOnScrollListener(new fq2(this, (byte) 28));
        i(new ws(this, (byte) 9));
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        l97 l97Var = this.m3;
        d97 d97Var = l97Var.f;
        h58 h58Var = l97Var.e;
        boolean z = l97Var.c.t;
        boolean z2 = this.j3;
        if (!z ? z2 || h58Var == null || h58Var.e == null || !h58Var.f || motionEvent.getY() >= h58Var.e.getBottom() : z2 || h58Var == null || h58Var.e == null || !h58Var.f || motionEvent.getY() <= h58Var.e.getTop()) {
            boolean z3 = !this.i3 && oy2.e().h(motionEvent, l97Var.b, null, this.r2);
            if (((d97Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && d97Var.N()) {
                if (d97Var.r0 == null) {
                    t34 t34Var = new t34(d97Var, d97Var.f, d97Var.n, d97Var.r, (byte) 1);
                    d97Var.r0 = t34Var;
                    t34Var.a();
                }
                d97Var.r0.b();
            }
            if (super.onInterceptTouchEvent(motionEvent) || z3) {
                return true;
            }
        }
        return false;
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = i4 - i2;
        l97 l97Var = this.m3;
        boolean g = l97Var.g();
        xb6 currentLayoutManager = l97Var.getCurrentLayoutManager();
        int K0 = g ? currentLayoutManager.K0() : currentLayoutManager.M0();
        View m = currentLayoutManager.m(K0);
        if (m != null) {
            i5 = m.getTop() - (g ? 0 : this.l3 - i7);
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (l97Var.M) {
            l97Var.L = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            l97Var.L = false;
            l97Var.M = false;
        } else if (K0 != -1 && i6 == this.k3 && i7 - this.l3 != 0) {
            l97Var.L = true;
            currentLayoutManager.h1(K0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            l97Var.L = false;
        }
        this.l3 = i7;
        this.k3 = i6;
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        l97 l97Var = this.m3;
        h58 h58Var = l97Var.e;
        if (h58Var != null) {
            h58Var.d = Integer.valueOf(size);
            ub ubVar = h58Var.e;
            if (ubVar != null) {
                ubVar.requestLayout();
            }
        }
        float min = (int) Math.min(nm.M(126.0f), nm.q.y * 0.22f);
        l97Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), TLObject.FLAG_30));
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        l97 l97Var = this.m3;
        h58 h58Var = l97Var.e;
        boolean z = l97Var.c.t;
        boolean z2 = this.j3;
        if (z) {
            if (!z2 && h58Var != null && h58Var.e != null && h58Var.f && motionEvent.getY() > h58Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && h58Var != null && h58Var.e != null && h58Var.f && motionEvent.getY() < h58Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        l97 l97Var = this.m3;
        l97Var.invalidate();
        l97Var.b();
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m3.L) {
            return;
        }
        super.requestLayout();
    }

    @Override // ch9, android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        l97 l97Var = this.m3;
        l97Var.invalidate();
        l97Var.b();
    }
}
