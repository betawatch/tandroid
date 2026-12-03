// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ra6 extends k64 {
    public final ga6 s0;
    public int t0;
    public int u0;
    public boolean v0;
    public fa6 w0;

    public ra6(Context context, PointF pointF, int i, fa6 fa6Var, float f, int i2) {
        super(context, pointF);
        ga6 ga6Var = new ga6(context, f);
        this.s0 = ga6Var;
        ga6Var.setMaxWidth(i2);
        this.w0 = fa6Var;
        ga6Var.b(i, fa6Var, false);
        m();
        this.u0 = 3;
        ga6Var.c(3, this.t0);
        addView(ga6Var, sye.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // k64
    public final j64 a() {
        return new qa6(this, getContext());
    }

    public int getColor() {
        return this.t0;
    }

    @Override // k64
    public float getMaxScale() {
        return 1.5f;
    }

    public int getNextType() {
        int i = this.u0 + 1;
        return i == 4 ? !this.v0 ? 1 : 0 : i;
    }

    @Override // k64
    public jb9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new jb9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (pl.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (pl.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = ep9.e(M, 2.0f, getPositionX(), scaleX);
        return new jb9(e, ep9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // k64
    public float getStickyPaddingBottom() {
        return this.s0.h;
    }

    @Override // k64
    public float getStickyPaddingLeft() {
        return this.s0.f;
    }

    @Override // k64
    public float getStickyPaddingRight() {
        return this.s0.f;
    }

    @Override // k64
    public float getStickyPaddingTop() {
        return this.s0.h;
    }

    public int getType() {
        return this.u0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        k();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        k();
    }

    public void setColor(int i) {
        this.v0 = true;
        this.t0 = i;
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setType(int i) {
        this.u0 = i;
        this.s0.c(i, this.t0);
    }
}
