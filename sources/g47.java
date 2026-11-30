// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g47 extends ra9 {
    public boolean f3;
    public boolean g3;
    public int h3;
    public int i3;
    public final /* synthetic */ h47 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g47(h47 h47Var, Context context, trb trbVar) {
        super(context, trbVar);
        this.j3 = h47Var;
        setOnScrollListener(new dp2(this, (byte) 24));
        i(new f47(this));
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        h47 h47Var = this.j3;
        h47Var.invalidate();
        h47Var.b();
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        h47 h47Var = this.j3;
        x37 x37Var = h47Var.f;
        xx7 xx7Var = h47Var.e;
        boolean z = h47Var.c.t;
        boolean z2 = this.g3;
        if (!z ? z2 || xx7Var == null || xx7Var.e == null || !xx7Var.f || motionEvent.getY() >= xx7Var.e.getBottom() : z2 || xx7Var == null || xx7Var.e == null || !xx7Var.f || motionEvent.getY() <= xx7Var.e.getTop()) {
            boolean z3 = !this.f3 && cx2.e().h(motionEvent, h47Var.b, null, this.o2);
            if (((x37Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && x37Var.N()) {
                if (x37Var.o0 == null) {
                    t04 t04Var = new t04(x37Var, x37Var.f, x37Var.n, x37Var.r, (byte) 1);
                    x37Var.o0 = t04Var;
                    t04Var.a();
                }
                x37Var.o0.b();
            }
            if (super.onInterceptTouchEvent(motionEvent) || z3) {
                return true;
            }
        }
        return false;
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = i4 - i2;
        h47 h47Var = this.j3;
        boolean g = h47Var.g();
        e76 currentLayoutManager = h47Var.getCurrentLayoutManager();
        int K0 = g ? currentLayoutManager.K0() : currentLayoutManager.M0();
        View m = currentLayoutManager.m(K0);
        if (m != null) {
            i5 = m.getTop() - (g ? 0 : this.i3 - i7);
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (h47Var.J) {
            h47Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            h47Var.I = false;
            h47Var.J = false;
        } else if (K0 != -1 && i6 == this.h3 && i7 - this.i3 != 0) {
            h47Var.I = true;
            currentLayoutManager.h1(K0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            h47Var.I = false;
        }
        this.i3 = i7;
        this.h3 = i6;
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        h47 h47Var = this.j3;
        xx7 xx7Var = h47Var.e;
        if (xx7Var != null) {
            xx7Var.d = Integer.valueOf(size);
            tb tbVar = xx7Var.e;
            if (tbVar != null) {
                tbVar.requestLayout();
            }
        }
        float min = (int) Math.min(hl.M(126.0f), hl.q.y * 0.22f);
        h47Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), TLObject.FLAG_30));
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        h47 h47Var = this.j3;
        xx7 xx7Var = h47Var.e;
        boolean z = h47Var.c.t;
        boolean z2 = this.g3;
        if (z) {
            if (!z2 && xx7Var != null && xx7Var.e != null && xx7Var.f && motionEvent.getY() > xx7Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && xx7Var != null && xx7Var.e != null && xx7Var.f && motionEvent.getY() < xx7Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j3.I) {
            return;
        }
        super.requestLayout();
    }

    @Override // ra9, android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        h47 h47Var = this.j3;
        h47Var.invalidate();
        h47Var.b();
    }
}
