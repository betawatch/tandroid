// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oe7 extends pn9 {
    public boolean i3;
    public boolean j3;
    public int k3;
    public int l3;
    public final /* synthetic */ pe7 m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe7(pe7 pe7Var, Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.m3 = pe7Var;
        setOnScrollListener(new ss2(this, (byte) 27));
        i(new kt(this, (byte) 9));
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        pe7 pe7Var = this.m3;
        ge7 ge7Var = pe7Var.f;
        ha8 ha8Var = pe7Var.e;
        boolean z = pe7Var.c.t;
        boolean z2 = this.j3;
        if (!z ? z2 || ha8Var == null || ha8Var.e == null || !ha8Var.f || motionEvent.getY() >= ha8Var.e.getBottom() : z2 || ha8Var == null || ha8Var.e == null || !ha8Var.f || motionEvent.getY() <= ha8Var.e.getTop()) {
            boolean z3 = !this.i3 && g13.e().h(motionEvent, pe7Var.b, null, this.r2);
            if (((ge7Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && ge7Var.N()) {
                if (ge7Var.r0 == null) {
                    c74 c74Var = new c74(ge7Var, ge7Var.f, ge7Var.n, ge7Var.r, (byte) 1);
                    ge7Var.r0 = c74Var;
                    c74Var.a();
                }
                ge7Var.r0.b();
            }
            if (super.onInterceptTouchEvent(motionEvent) || z3) {
                return true;
            }
        }
        return false;
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = i4 - i2;
        pe7 pe7Var = this.m3;
        boolean g = pe7Var.g();
        vh6 currentLayoutManager = pe7Var.getCurrentLayoutManager();
        int K0 = g ? currentLayoutManager.K0() : currentLayoutManager.M0();
        View m = currentLayoutManager.m(K0);
        if (m != null) {
            i5 = m.getTop() - (g ? 0 : this.l3 - i7);
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (pe7Var.M) {
            pe7Var.L = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            pe7Var.L = false;
            pe7Var.M = false;
        } else if (K0 != -1 && i6 == this.k3 && i7 - this.l3 != 0) {
            pe7Var.L = true;
            currentLayoutManager.h1(K0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            pe7Var.L = false;
        }
        this.l3 = i7;
        this.k3 = i6;
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        pe7 pe7Var = this.m3;
        ha8 ha8Var = pe7Var.e;
        if (ha8Var != null) {
            ha8Var.d = Integer.valueOf(size);
            wb wbVar = ha8Var.e;
            if (wbVar != null) {
                wbVar.requestLayout();
            }
        }
        float min = (int) Math.min(an.M(126.0f), an.q.y * 0.22f);
        pe7Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), TLObject.FLAG_30));
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pe7 pe7Var = this.m3;
        ha8 ha8Var = pe7Var.e;
        boolean z = pe7Var.c.t;
        boolean z2 = this.j3;
        if (z) {
            if (!z2 && ha8Var != null && ha8Var.e != null && ha8Var.f && motionEvent.getY() > ha8Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && ha8Var != null && ha8Var.e != null && ha8Var.f && motionEvent.getY() < ha8Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        pe7 pe7Var = this.m3;
        pe7Var.invalidate();
        pe7Var.b();
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m3.L) {
            return;
        }
        super.requestLayout();
    }

    @Override // pn9, android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        pe7 pe7Var = this.m3;
        pe7Var.invalidate();
        pe7Var.b();
    }
}
