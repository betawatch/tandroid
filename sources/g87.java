// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class g87 extends eg9 {
    public boolean g3;
    public boolean h3;
    public int i3;
    public int j3;
    public final /* synthetic */ h87 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g87(h87 h87Var, Context context, ayb aybVar) {
        super(context, aybVar);
        this.k3 = h87Var;
        setOnScrollListener(new br2(this, (byte) 26));
        i(new f87(this));
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        h87 h87Var = this.k3;
        x77 x77Var = h87Var.f;
        g38 g38Var = h87Var.e;
        boolean z = h87Var.c.t;
        boolean z2 = this.h3;
        if (!z ? z2 || g38Var == null || g38Var.e == null || !g38Var.f || motionEvent.getY() >= g38Var.e.getBottom() : z2 || g38Var == null || g38Var.e == null || !g38Var.f || motionEvent.getY() <= g38Var.e.getTop()) {
            boolean z3 = !this.g3 && iz2.e().h(motionEvent, h87Var.b, null, this.o2);
            if (((x77Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && x77Var.N()) {
                if (x77Var.o0 == null) {
                    i34 i34Var = new i34(x77Var, x77Var.f, x77Var.n, x77Var.r, (byte) 1);
                    x77Var.o0 = i34Var;
                    i34Var.a();
                }
                x77Var.o0.b();
            }
            if (super.onInterceptTouchEvent(motionEvent) || z3) {
                return true;
            }
        }
        return false;
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = i4 - i2;
        h87 h87Var = this.k3;
        boolean g = h87Var.g();
        ob6 currentLayoutManager = h87Var.getCurrentLayoutManager();
        int K0 = g ? currentLayoutManager.K0() : currentLayoutManager.M0();
        View m = currentLayoutManager.m(K0);
        if (m != null) {
            i5 = m.getTop() - (g ? 0 : this.j3 - i7);
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (h87Var.J) {
            h87Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            h87Var.I = false;
            h87Var.J = false;
        } else if (K0 != -1 && i6 == this.i3 && i7 - this.j3 != 0) {
            h87Var.I = true;
            currentLayoutManager.h1(K0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            h87Var.I = false;
        }
        this.j3 = i7;
        this.i3 = i6;
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        h87 h87Var = this.k3;
        g38 g38Var = h87Var.e;
        if (g38Var != null) {
            g38Var.d = Integer.valueOf(size);
            wb wbVar = g38Var.e;
            if (wbVar != null) {
                wbVar.requestLayout();
            }
        }
        float min = (int) Math.min(bm.M(126.0f), bm.q.y * 0.22f);
        h87Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), TLObject.FLAG_30));
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        h87 h87Var = this.k3;
        g38 g38Var = h87Var.e;
        boolean z = h87Var.c.t;
        boolean z2 = this.h3;
        if (z) {
            if (!z2 && g38Var != null && g38Var.e != null && g38Var.f && motionEvent.getY() > g38Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && g38Var != null && g38Var.e != null && g38Var.f && motionEvent.getY() < g38Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        h87 h87Var = this.k3;
        h87Var.invalidate();
        h87Var.b();
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.k3.I) {
            return;
        }
        super.requestLayout();
    }

    @Override // eg9, android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        h87 h87Var = this.k3;
        h87Var.invalidate();
        h87Var.b();
    }
}
