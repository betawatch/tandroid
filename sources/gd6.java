// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gd6 extends e74 {
    public final vc6 s0;
    public int t0;
    public int u0;
    public boolean v0;
    public uc6 w0;

    public gd6(Context context, PointF pointF, int i, uc6 uc6Var, float f, int i2) {
        super(context, pointF);
        vc6 vc6Var = new vc6(context, f);
        this.s0 = vc6Var;
        vc6Var.setMaxWidth(i2);
        this.w0 = uc6Var;
        vc6Var.b(i, uc6Var, false);
        m();
        this.u0 = 3;
        vc6Var.c(3, this.t0);
        addView(vc6Var, x2f.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // e74
    public final d74 a() {
        return new fd6(this, getContext());
    }

    public int getColor() {
        return this.t0;
    }

    @Override // e74
    public float getMaxScale() {
        return 1.5f;
    }

    public int getNextType() {
        int i = this.u0 + 1;
        return i == 4 ? !this.v0 ? 1 : 0 : i;
    }

    @Override // e74
    public xe9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new xe9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (bm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (bm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = ms9.e(M, 2.0f, getPositionX(), scaleX);
        return new xe9(e, ms9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // e74
    public float getStickyPaddingBottom() {
        return this.s0.h;
    }

    @Override // e74
    public float getStickyPaddingLeft() {
        return this.s0.f;
    }

    @Override // e74
    public float getStickyPaddingRight() {
        return this.s0.f;
    }

    @Override // e74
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
