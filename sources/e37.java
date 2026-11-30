// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class e37 extends l99 {
    public boolean f3;
    public boolean g3;
    public int h3;
    public int i3;
    public final /* synthetic */ f37 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e37(f37 f37Var, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.j3 = f37Var;
        setOnScrollListener(new cp2(this, (byte) 24));
        i(new d37(this));
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        f37 f37Var = this.j3;
        f37Var.invalidate();
        f37Var.b();
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        f37 f37Var = this.j3;
        v27 v27Var = f37Var.f;
        qw7 qw7Var = f37Var.e;
        boolean z = f37Var.c.t;
        boolean z2 = this.g3;
        if (!z ? z2 || qw7Var == null || qw7Var.e == null || !qw7Var.f || motionEvent.getY() >= qw7Var.e.getBottom() : z2 || qw7Var == null || qw7Var.e == null || !qw7Var.f || motionEvent.getY() <= qw7Var.e.getTop()) {
            boolean z3 = !this.f3 && ax2.e().h(motionEvent, f37Var.b, null, this.o2);
            if (((v27Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && v27Var.N()) {
                if (v27Var.o0 == null) {
                    q04 q04Var = new q04(v27Var, v27Var.f, v27Var.n, v27Var.r, (byte) 1);
                    v27Var.o0 = q04Var;
                    q04Var.a();
                }
                v27Var.o0.b();
            }
            if (super.onInterceptTouchEvent(motionEvent) || z3) {
                return true;
            }
        }
        return false;
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = i4 - i2;
        f37 f37Var = this.j3;
        boolean g = f37Var.g();
        a66 currentLayoutManager = f37Var.getCurrentLayoutManager();
        int K0 = g ? currentLayoutManager.K0() : currentLayoutManager.M0();
        View m = currentLayoutManager.m(K0);
        if (m != null) {
            i5 = m.getTop() - (g ? 0 : this.i3 - i7);
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (f37Var.J) {
            f37Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            f37Var.I = false;
            f37Var.J = false;
        } else if (K0 != -1 && i6 == this.h3 && i7 - this.i3 != 0) {
            f37Var.I = true;
            currentLayoutManager.h1(K0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            f37Var.I = false;
        }
        this.i3 = i7;
        this.h3 = i6;
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        f37 f37Var = this.j3;
        qw7 qw7Var = f37Var.e;
        if (qw7Var != null) {
            qw7Var.d = Integer.valueOf(size);
            sb sbVar = qw7Var.e;
            if (sbVar != null) {
                sbVar.requestLayout();
            }
        }
        float min = (int) Math.min(gl.M(126.0f), gl.q.y * 0.22f);
        f37Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), TLObject.FLAG_30));
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        f37 f37Var = this.j3;
        qw7 qw7Var = f37Var.e;
        boolean z = f37Var.c.t;
        boolean z2 = this.g3;
        if (z) {
            if (!z2 && qw7Var != null && qw7Var.e != null && qw7Var.f && motionEvent.getY() > qw7Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && qw7Var != null && qw7Var.e != null && qw7Var.f && motionEvent.getY() < qw7Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j3.I) {
            return;
        }
        super.requestLayout();
    }

    @Override // l99, android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        f37 f37Var = this.j3;
        f37Var.invalidate();
        f37Var.b();
    }
}
