// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lf7 extends uo9 {
    public boolean i3;
    public boolean j3;
    public int k3;
    public int l3;
    public final /* synthetic */ mf7 m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lf7(mf7 mf7Var, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.m3 = mf7Var;
        setOnScrollListener(new bt2(this, (byte) 27));
        i(new kf7(this));
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        mf7 mf7Var = this.m3;
        cf7 cf7Var = mf7Var.f;
        lb8 lb8Var = mf7Var.e;
        boolean z = mf7Var.c.t;
        boolean z2 = this.j3;
        if (!z ? z2 || lb8Var == null || lb8Var.e == null || !lb8Var.f || motionEvent.getY() >= lb8Var.e.getBottom() : z2 || lb8Var == null || lb8Var.e == null || !lb8Var.f || motionEvent.getY() <= lb8Var.e.getTop()) {
            boolean z3 = !this.i3 && p13.e().h(motionEvent, mf7Var.b, null, this.r2);
            if (((cf7Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && cf7Var.N()) {
                if (cf7Var.r0 == null) {
                    j74 j74Var = new j74(cf7Var, cf7Var.f, cf7Var.n, cf7Var.r, (byte) 1);
                    cf7Var.r0 = j74Var;
                    j74Var.a();
                }
                cf7Var.r0.b();
            }
            if (super.onInterceptTouchEvent(motionEvent) || z3) {
                return true;
            }
        }
        return false;
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = i4 - i2;
        mf7 mf7Var = this.m3;
        boolean g = mf7Var.g();
        di6 currentLayoutManager = mf7Var.getCurrentLayoutManager();
        int K0 = g ? currentLayoutManager.K0() : currentLayoutManager.M0();
        View m = currentLayoutManager.m(K0);
        if (m != null) {
            i5 = m.getTop() - (g ? 0 : this.l3 - i7);
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (mf7Var.M) {
            mf7Var.L = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            mf7Var.L = false;
            mf7Var.M = false;
        } else if (K0 != -1 && i6 == this.k3 && i7 - this.l3 != 0) {
            mf7Var.L = true;
            currentLayoutManager.h1(K0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            mf7Var.L = false;
        }
        this.l3 = i7;
        this.k3 = i6;
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        mf7 mf7Var = this.m3;
        lb8 lb8Var = mf7Var.e;
        if (lb8Var != null) {
            lb8Var.d = Integer.valueOf(size);
            wb wbVar = lb8Var.e;
            if (wbVar != null) {
                wbVar.requestLayout();
            }
        }
        float min = (int) Math.min(cn.M(126.0f), cn.q.y * 0.22f);
        mf7Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), TLObject.FLAG_30));
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mf7 mf7Var = this.m3;
        lb8 lb8Var = mf7Var.e;
        boolean z = mf7Var.c.t;
        boolean z2 = this.j3;
        if (z) {
            if (!z2 && lb8Var != null && lb8Var.e != null && lb8Var.f && motionEvent.getY() > lb8Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && lb8Var != null && lb8Var.e != null && lb8Var.f && motionEvent.getY() < lb8Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        mf7 mf7Var = this.m3;
        mf7Var.invalidate();
        mf7Var.b();
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m3.L) {
            return;
        }
        super.requestLayout();
    }

    @Override // uo9, android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        mf7 mf7Var = this.m3;
        mf7Var.invalidate();
        mf7Var.b();
    }
}
