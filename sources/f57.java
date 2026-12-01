// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class f57 extends tb9 {
    public boolean f3;
    public boolean g3;
    public int h3;
    public int i3;
    public final /* synthetic */ g57 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f57(g57 g57Var, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.j3 = g57Var;
        setOnScrollListener(new tp2(this, (byte) 25));
        i(new e57(this));
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        g57 g57Var = this.j3;
        g57Var.invalidate();
        g57Var.b();
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        g57 g57Var = this.j3;
        w47 w47Var = g57Var.f;
        bz7 bz7Var = g57Var.e;
        boolean z = g57Var.c.t;
        boolean z2 = this.g3;
        if (!z ? z2 || bz7Var == null || bz7Var.e == null || !bz7Var.f || motionEvent.getY() >= bz7Var.e.getBottom() : z2 || bz7Var == null || bz7Var.e == null || !bz7Var.f || motionEvent.getY() <= bz7Var.e.getTop()) {
            boolean z3 = !this.f3 && vx2.e().h(motionEvent, g57Var.b, null, this.o2);
            if (((w47Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && w47Var.N()) {
                if (w47Var.o0 == null) {
                    q14 q14Var = new q14(w47Var, w47Var.f, w47Var.n, w47Var.r, (byte) 1);
                    w47Var.o0 = q14Var;
                    q14Var.a();
                }
                w47Var.o0.b();
            }
            if (super.onInterceptTouchEvent(motionEvent) || z3) {
                return true;
            }
        }
        return false;
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = i4 - i2;
        g57 g57Var = this.j3;
        boolean g = g57Var.g();
        b86 currentLayoutManager = g57Var.getCurrentLayoutManager();
        int K0 = g ? currentLayoutManager.K0() : currentLayoutManager.M0();
        View m = currentLayoutManager.m(K0);
        if (m != null) {
            i5 = m.getTop() - (g ? 0 : this.i3 - i7);
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (g57Var.J) {
            g57Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            g57Var.I = false;
            g57Var.J = false;
        } else if (K0 != -1 && i6 == this.h3 && i7 - this.i3 != 0) {
            g57Var.I = true;
            currentLayoutManager.h1(K0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            g57Var.I = false;
        }
        this.i3 = i7;
        this.h3 = i6;
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        g57 g57Var = this.j3;
        bz7 bz7Var = g57Var.e;
        if (bz7Var != null) {
            bz7Var.d = Integer.valueOf(size);
            sb sbVar = bz7Var.e;
            if (sbVar != null) {
                sbVar.requestLayout();
            }
        }
        float min = (int) Math.min(gl.M(126.0f), gl.q.y * 0.22f);
        g57Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), TLObject.FLAG_30));
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        g57 g57Var = this.j3;
        bz7 bz7Var = g57Var.e;
        boolean z = g57Var.c.t;
        boolean z2 = this.g3;
        if (z) {
            if (!z2 && bz7Var != null && bz7Var.e != null && bz7Var.f && motionEvent.getY() > bz7Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && bz7Var != null && bz7Var.e != null && bz7Var.f && motionEvent.getY() < bz7Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j3.I) {
            return;
        }
        super.requestLayout();
    }

    @Override // tb9, android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        g57 g57Var = this.j3;
        g57Var.invalidate();
        g57Var.b();
    }
}
