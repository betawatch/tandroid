// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class e57 extends ub9 {
    public boolean f3;
    public boolean g3;
    public int h3;
    public int i3;
    public final /* synthetic */ f57 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e57(f57 f57Var, Context context, atb atbVar) {
        super(context, atbVar);
        this.j3 = f57Var;
        setOnScrollListener(new tp2(this, (byte) 25));
        i(new d57(this));
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        f57 f57Var = this.j3;
        f57Var.invalidate();
        f57Var.b();
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        f57 f57Var = this.j3;
        v47 v47Var = f57Var.f;
        cz7 cz7Var = f57Var.e;
        boolean z = f57Var.c.t;
        boolean z2 = this.g3;
        if (!z ? z2 || cz7Var == null || cz7Var.e == null || !cz7Var.f || motionEvent.getY() >= cz7Var.e.getBottom() : z2 || cz7Var == null || cz7Var.e == null || !cz7Var.f || motionEvent.getY() <= cz7Var.e.getTop()) {
            boolean z3 = !this.f3 && vx2.e().h(motionEvent, f57Var.b, null, this.o2);
            if (((v47Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && v47Var.N()) {
                if (v47Var.o0 == null) {
                    p14 p14Var = new p14(v47Var, v47Var.f, v47Var.n, v47Var.r, (byte) 1);
                    v47Var.o0 = p14Var;
                    p14Var.a();
                }
                v47Var.o0.b();
            }
            if (super.onInterceptTouchEvent(motionEvent) || z3) {
                return true;
            }
        }
        return false;
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = i4 - i2;
        f57 f57Var = this.j3;
        boolean g = f57Var.g();
        a86 currentLayoutManager = f57Var.getCurrentLayoutManager();
        int K0 = g ? currentLayoutManager.K0() : currentLayoutManager.M0();
        View m = currentLayoutManager.m(K0);
        if (m != null) {
            i5 = m.getTop() - (g ? 0 : this.i3 - i7);
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (f57Var.J) {
            f57Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            f57Var.I = false;
            f57Var.J = false;
        } else if (K0 != -1 && i6 == this.h3 && i7 - this.i3 != 0) {
            f57Var.I = true;
            currentLayoutManager.h1(K0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            f57Var.I = false;
        }
        this.i3 = i7;
        this.h3 = i6;
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        f57 f57Var = this.j3;
        cz7 cz7Var = f57Var.e;
        if (cz7Var != null) {
            cz7Var.d = Integer.valueOf(size);
            sb sbVar = cz7Var.e;
            if (sbVar != null) {
                sbVar.requestLayout();
            }
        }
        float min = (int) Math.min(gl.M(126.0f), gl.q.y * 0.22f);
        f57Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), TLObject.FLAG_30));
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        f57 f57Var = this.j3;
        cz7 cz7Var = f57Var.e;
        boolean z = f57Var.c.t;
        boolean z2 = this.g3;
        if (z) {
            if (!z2 && cz7Var != null && cz7Var.e != null && cz7Var.f && motionEvent.getY() > cz7Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && cz7Var != null && cz7Var.e != null && cz7Var.f && motionEvent.getY() < cz7Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j3.I) {
            return;
        }
        super.requestLayout();
    }

    @Override // ub9, android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        f57 f57Var = this.j3;
        f57Var.invalidate();
        f57Var.b();
    }
}
