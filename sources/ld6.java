// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ld6 extends h74 {
    public final ad6 s0;
    public int t0;
    public int u0;
    public boolean v0;
    public zc6 w0;

    public ld6(Context context, PointF pointF, int i, zc6 zc6Var, float f, int i2) {
        super(context, pointF);
        ad6 ad6Var = new ad6(context, f);
        this.s0 = ad6Var;
        ad6Var.setMaxWidth(i2);
        this.w0 = zc6Var;
        ad6Var.b(i, zc6Var, false);
        m();
        this.u0 = 3;
        ad6Var.c(3, this.t0);
        addView(ad6Var, l3f.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // h74
    public final g74 a() {
        return new kd6(this, getContext());
    }

    public int getColor() {
        return this.t0;
    }

    @Override // h74
    public float getMaxScale() {
        return 1.5f;
    }

    public int getNextType() {
        int i = this.u0 + 1;
        return i == 4 ? !this.v0 ? 1 : 0 : i;
    }

    @Override // h74
    public df9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new df9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (bm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (bm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = ss9.e(M, 2.0f, getPositionX(), scaleX);
        return new df9(e, ss9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // h74
    public float getStickyPaddingBottom() {
        return this.s0.h;
    }

    @Override // h74
    public float getStickyPaddingLeft() {
        return this.s0.f;
    }

    @Override // h74
    public float getStickyPaddingRight() {
        return this.s0.f;
    }

    @Override // h74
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
