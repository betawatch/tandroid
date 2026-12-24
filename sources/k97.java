// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class k97 extends bi9 {
    public boolean f3;
    public boolean g3;
    public int h3;
    public int i3;
    public final /* synthetic */ l97 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k97(l97 l97Var, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.j3 = l97Var;
        setOnScrollListener(new zq2(this, (byte) 26));
        i(new j97(this));
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        l97 l97Var = this.j3;
        b97 b97Var = l97Var.f;
        x48 x48Var = l97Var.e;
        boolean z = l97Var.c.t;
        boolean z2 = this.g3;
        if (!z ? z2 || x48Var == null || x48Var.e == null || !x48Var.f || motionEvent.getY() >= x48Var.e.getBottom() : z2 || x48Var == null || x48Var.e == null || !x48Var.f || motionEvent.getY() <= x48Var.e.getTop()) {
            boolean z3 = !this.f3 && fz2.e().h(motionEvent, l97Var.b, null, this.o2);
            if (((b97Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && b97Var.N()) {
                if (b97Var.o0 == null) {
                    h34 h34Var = new h34(b97Var, b97Var.f, b97Var.n, b97Var.r, (byte) 1);
                    b97Var.o0 = h34Var;
                    h34Var.a();
                }
                b97Var.o0.b();
            }
            if (super.onInterceptTouchEvent(motionEvent) || z3) {
                return true;
            }
        }
        return false;
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = i4 - i2;
        l97 l97Var = this.j3;
        boolean g = l97Var.g();
        cc6 currentLayoutManager = l97Var.getCurrentLayoutManager();
        int K0 = g ? currentLayoutManager.K0() : currentLayoutManager.M0();
        View m = currentLayoutManager.m(K0);
        if (m != null) {
            i5 = m.getTop() - (g ? 0 : this.i3 - i7);
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (l97Var.J) {
            l97Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            l97Var.I = false;
            l97Var.J = false;
        } else if (K0 != -1 && i6 == this.h3 && i7 - this.i3 != 0) {
            l97Var.I = true;
            currentLayoutManager.h1(K0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            l97Var.I = false;
        }
        this.i3 = i7;
        this.h3 = i6;
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        l97 l97Var = this.j3;
        x48 x48Var = l97Var.e;
        if (x48Var != null) {
            x48Var.d = Integer.valueOf(size);
            wb wbVar = x48Var.e;
            if (wbVar != null) {
                wbVar.requestLayout();
            }
        }
        float min = (int) Math.min(bm.M(126.0f), bm.q.y * 0.22f);
        l97Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), TLObject.FLAG_30));
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        l97 l97Var = this.j3;
        x48 x48Var = l97Var.e;
        boolean z = l97Var.c.t;
        boolean z2 = this.g3;
        if (z) {
            if (!z2 && x48Var != null && x48Var.e != null && x48Var.f && motionEvent.getY() > x48Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && x48Var != null && x48Var.e != null && x48Var.f && motionEvent.getY() < x48Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        l97 l97Var = this.j3;
        l97Var.invalidate();
        l97Var.b();
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j3.I) {
            return;
        }
        super.requestLayout();
    }

    @Override // bi9, android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        l97 l97Var = this.j3;
        l97Var.invalidate();
        l97Var.b();
    }
}
