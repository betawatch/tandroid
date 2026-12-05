// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class j67 extends td9 {
    public boolean f3;
    public boolean g3;
    public int h3;
    public int i3;
    public final /* synthetic */ k67 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j67(k67 k67Var, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.j3 = k67Var;
        setOnScrollListener(new hq2(this, (byte) 25));
        i(new i67(this));
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        k67 k67Var = this.j3;
        k67Var.invalidate();
        k67Var.b();
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        k67 k67Var = this.j3;
        a67 a67Var = k67Var.f;
        z08 z08Var = k67Var.e;
        boolean z = k67Var.c.t;
        boolean z2 = this.g3;
        if (!z ? z2 || z08Var == null || z08Var.e == null || !z08Var.f || motionEvent.getY() >= z08Var.e.getBottom() : z2 || z08Var == null || z08Var.e == null || !z08Var.f || motionEvent.getY() <= z08Var.e.getTop()) {
            boolean z3 = !this.f3 && oy2.e().h(motionEvent, k67Var.b, null, this.o2);
            if (((a67Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && a67Var.N()) {
                if (a67Var.o0 == null) {
                    l24 l24Var = new l24(a67Var, a67Var.f, a67Var.n, a67Var.r, (byte) 1);
                    a67Var.o0 = l24Var;
                    l24Var.a();
                }
                a67Var.o0.b();
            }
            if (super.onInterceptTouchEvent(motionEvent) || z3) {
                return true;
            }
        }
        return false;
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = i4 - i2;
        k67 k67Var = this.j3;
        boolean g = k67Var.g();
        g96 currentLayoutManager = k67Var.getCurrentLayoutManager();
        int K0 = g ? currentLayoutManager.K0() : currentLayoutManager.M0();
        View m = currentLayoutManager.m(K0);
        if (m != null) {
            i5 = m.getTop() - (g ? 0 : this.i3 - i7);
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (k67Var.J) {
            k67Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            k67Var.I = false;
            k67Var.J = false;
        } else if (K0 != -1 && i6 == this.h3 && i7 - this.i3 != 0) {
            k67Var.I = true;
            currentLayoutManager.h1(K0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            k67Var.I = false;
        }
        this.i3 = i7;
        this.h3 = i6;
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        k67 k67Var = this.j3;
        z08 z08Var = k67Var.e;
        if (z08Var != null) {
            z08Var.d = Integer.valueOf(size);
            tb tbVar = z08Var.e;
            if (tbVar != null) {
                tbVar.requestLayout();
            }
        }
        float min = (int) Math.min(pl.M(126.0f), pl.q.y * 0.22f);
        k67Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), TLObject.FLAG_30));
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        k67 k67Var = this.j3;
        z08 z08Var = k67Var.e;
        boolean z = k67Var.c.t;
        boolean z2 = this.g3;
        if (z) {
            if (!z2 && z08Var != null && z08Var.e != null && z08Var.f && motionEvent.getY() > z08Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && z08Var != null && z08Var.e != null && z08Var.f && motionEvent.getY() < z08Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j3.I) {
            return;
        }
        super.requestLayout();
    }

    @Override // td9, android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        k67 k67Var = this.j3;
        k67Var.invalidate();
        k67Var.b();
    }
}
