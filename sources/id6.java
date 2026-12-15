// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class id6 extends g74 {
    public final xc6 s0;
    public int t0;
    public int u0;
    public boolean v0;
    public wc6 w0;

    public id6(Context context, PointF pointF, int i, wc6 wc6Var, float f, int i2) {
        super(context, pointF);
        xc6 xc6Var = new xc6(context, f);
        this.s0 = xc6Var;
        xc6Var.setMaxWidth(i2);
        this.w0 = wc6Var;
        xc6Var.b(i, wc6Var, false);
        m();
        this.u0 = 3;
        xc6Var.c(3, this.t0);
        addView(xc6Var, h3f.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // g74
    public final f74 a() {
        return new hd6(this, getContext());
    }

    public int getColor() {
        return this.t0;
    }

    @Override // g74
    public float getMaxScale() {
        return 1.5f;
    }

    public int getNextType() {
        int i = this.u0 + 1;
        return i == 4 ? !this.v0 ? 1 : 0 : i;
    }

    @Override // g74
    public af9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new af9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (bm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (bm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = ps9.e(M, 2.0f, getPositionX(), scaleX);
        return new af9(e, ps9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // g74
    public float getStickyPaddingBottom() {
        return this.s0.h;
    }

    @Override // g74
    public float getStickyPaddingLeft() {
        return this.s0.f;
    }

    @Override // g74
    public float getStickyPaddingRight() {
        return this.s0.f;
    }

    @Override // g74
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
