// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a37 extends a89 {
    public boolean i3;
    public boolean j3;
    public int k3;
    public int l3;
    public final /* synthetic */ b37 m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a37(b37 b37Var, Context context, ave aveVar) {
        super(context, aveVar);
        this.m3 = b37Var;
        setOnScrollListener(new un2(this, (byte) 29));
        i(new ys(this, (byte) 10));
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        b37 b37Var = this.m3;
        u27 u27Var = b37Var.f;
        hy7 hy7Var = b37Var.e;
        boolean z = b37Var.c.t;
        boolean z2 = this.j3;
        if (!z ? z2 || hy7Var == null || hy7Var.e == null || !hy7Var.f || motionEvent.getY() >= hy7Var.e.getBottom() : z2 || hy7Var == null || hy7Var.e == null || !hy7Var.f || motionEvent.getY() <= hy7Var.e.getTop()) {
            boolean z3 = !this.i3 && aw2.e().h(motionEvent, b37Var.b, null, this.r2);
            if (((u27Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && u27Var.N()) {
                if (u27Var.r0 == null) {
                    j04 j04Var = new j04(u27Var, u27Var.f, u27Var.n, u27Var.r, (byte) 1);
                    u27Var.r0 = j04Var;
                    j04Var.a();
                }
                u27Var.r0.b();
            }
            if (super.onInterceptTouchEvent(motionEvent) || z3) {
                return true;
            }
        }
        return false;
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = i4 - i2;
        b37 b37Var = this.m3;
        boolean g = b37Var.g();
        h66 currentLayoutManager = b37Var.getCurrentLayoutManager();
        int K0 = g ? currentLayoutManager.K0() : currentLayoutManager.M0();
        View m = currentLayoutManager.m(K0);
        if (m != null) {
            i5 = m.getTop() - (g ? 0 : this.l3 - i7);
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (b37Var.M) {
            b37Var.L = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            b37Var.L = false;
            b37Var.M = false;
        } else if (K0 != -1 && i6 == this.k3 && i7 - this.l3 != 0) {
            b37Var.L = true;
            currentLayoutManager.h1(K0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            b37Var.L = false;
        }
        this.l3 = i7;
        this.k3 = i6;
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        b37 b37Var = this.m3;
        hy7 hy7Var = b37Var.e;
        if (hy7Var != null) {
            hy7Var.d = Integer.valueOf(size);
            wb wbVar = hy7Var.e;
            if (wbVar != null) {
                wbVar.requestLayout();
            }
        }
        float min = (int) Math.min(pm.M(126.0f), pm.q.y * 0.22f);
        b37Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), TLObject.FLAG_30));
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        b37 b37Var = this.m3;
        hy7 hy7Var = b37Var.e;
        boolean z = b37Var.c.t;
        boolean z2 = this.j3;
        if (z) {
            if (!z2 && hy7Var != null && hy7Var.e != null && hy7Var.f && motionEvent.getY() > hy7Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && hy7Var != null && hy7Var.e != null && hy7Var.f && motionEvent.getY() < hy7Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        b37 b37Var = this.m3;
        b37Var.invalidate();
        b37Var.b();
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m3.L) {
            return;
        }
        super.requestLayout();
    }

    @Override // a89, android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        b37 b37Var = this.m3;
        b37Var.invalidate();
        b37Var.b();
    }
}
