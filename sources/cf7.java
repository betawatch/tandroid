// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cf7 extends oo9 {
    public boolean i3;
    public boolean j3;
    public int k3;
    public int l3;
    public final /* synthetic */ df7 m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf7(df7 df7Var, Context context, krd krdVar) {
        super(context, krdVar);
        this.m3 = df7Var;
        setOnScrollListener(new ts2(this, (byte) 27));
        i(new kt(this, (byte) 9));
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        df7 df7Var = this.m3;
        ue7 ue7Var = df7Var.f;
        hb8 hb8Var = df7Var.e;
        boolean z = df7Var.c.t;
        boolean z2 = this.j3;
        if (!z ? z2 || hb8Var == null || hb8Var.e == null || !hb8Var.f || motionEvent.getY() >= hb8Var.e.getBottom() : z2 || hb8Var == null || hb8Var.e == null || !hb8Var.f || motionEvent.getY() <= hb8Var.e.getTop()) {
            boolean z3 = !this.i3 && h13.e().h(motionEvent, df7Var.b, null, this.r2);
            if (((ue7Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && ue7Var.N()) {
                if (ue7Var.r0 == null) {
                    d74 d74Var = new d74(ue7Var, ue7Var.f, ue7Var.n, ue7Var.r, (byte) 1);
                    ue7Var.r0 = d74Var;
                    d74Var.a();
                }
                ue7Var.r0.b();
            }
            if (super.onInterceptTouchEvent(motionEvent) || z3) {
                return true;
            }
        }
        return false;
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = i4 - i2;
        df7 df7Var = this.m3;
        boolean g = df7Var.g();
        xh6 currentLayoutManager = df7Var.getCurrentLayoutManager();
        int K0 = g ? currentLayoutManager.K0() : currentLayoutManager.M0();
        View m = currentLayoutManager.m(K0);
        if (m != null) {
            i5 = m.getTop() - (g ? 0 : this.l3 - i7);
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (df7Var.M) {
            df7Var.L = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            df7Var.L = false;
            df7Var.M = false;
        } else if (K0 != -1 && i6 == this.k3 && i7 - this.l3 != 0) {
            df7Var.L = true;
            currentLayoutManager.h1(K0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            df7Var.L = false;
        }
        this.l3 = i7;
        this.k3 = i6;
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        df7 df7Var = this.m3;
        hb8 hb8Var = df7Var.e;
        if (hb8Var != null) {
            hb8Var.d = Integer.valueOf(size);
            wb wbVar = hb8Var.e;
            if (wbVar != null) {
                wbVar.requestLayout();
            }
        }
        float min = (int) Math.min(an.M(126.0f), an.q.y * 0.22f);
        df7Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), TLObject.FLAG_30));
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        df7 df7Var = this.m3;
        hb8 hb8Var = df7Var.e;
        boolean z = df7Var.c.t;
        boolean z2 = this.j3;
        if (z) {
            if (!z2 && hb8Var != null && hb8Var.e != null && hb8Var.f && motionEvent.getY() > hb8Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && hb8Var != null && hb8Var.e != null && hb8Var.f && motionEvent.getY() < hb8Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        df7 df7Var = this.m3;
        df7Var.invalidate();
        df7Var.b();
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m3.L) {
            return;
        }
        super.requestLayout();
    }

    @Override // oo9, android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        df7 df7Var = this.m3;
        df7Var.invalidate();
        df7Var.b();
    }
}
