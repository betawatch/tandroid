// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pa6 extends j64 {
    public final ea6 s0;
    public int t0;
    public int u0;
    public boolean v0;
    public da6 w0;

    public pa6(Context context, PointF pointF, int i, da6 da6Var, float f, int i2) {
        super(context, pointF);
        ea6 ea6Var = new ea6(context, f);
        this.s0 = ea6Var;
        ea6Var.setMaxWidth(i2);
        this.w0 = da6Var;
        ea6Var.b(i, da6Var, false);
        m();
        this.u0 = 3;
        ea6Var.c(3, this.t0);
        addView(ea6Var, sye.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // j64
    public final i64 a() {
        return new oa6(this, getContext());
    }

    public int getColor() {
        return this.t0;
    }

    @Override // j64
    public float getMaxScale() {
        return 1.5f;
    }

    public int getNextType() {
        int i = this.u0 + 1;
        return i == 4 ? !this.v0 ? 1 : 0 : i;
    }

    @Override // j64
    public ib9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new ib9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (ol.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (ol.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = cn9.e(M, 2.0f, getPositionX(), scaleX);
        return new ib9(e, cn9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // j64
    public float getStickyPaddingBottom() {
        return this.s0.h;
    }

    @Override // j64
    public float getStickyPaddingLeft() {
        return this.s0.f;
    }

    @Override // j64
    public float getStickyPaddingRight() {
        return this.s0.f;
    }

    @Override // j64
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
