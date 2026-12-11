// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kc6 extends p64 {
    public final zb6 s0;
    public int t0;
    public int u0;
    public boolean v0;
    public yb6 w0;

    public kc6(Context context, PointF pointF, int i, yb6 yb6Var, float f, int i2) {
        super(context, pointF);
        zb6 zb6Var = new zb6(context, f);
        this.s0 = zb6Var;
        zb6Var.setMaxWidth(i2);
        this.w0 = yb6Var;
        zb6Var.b(i, yb6Var, false);
        m();
        this.u0 = 3;
        zb6Var.c(3, this.t0);
        addView(zb6Var, b1f.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // p64
    public final o64 a() {
        return new jc6(this, getContext());
    }

    public int getColor() {
        return this.t0;
    }

    @Override // p64
    public float getMaxScale() {
        return 1.5f;
    }

    public int getNextType() {
        int i = this.u0 + 1;
        return i == 4 ? !this.v0 ? 1 : 0 : i;
    }

    @Override // p64
    public vd9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new vd9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (am.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (am.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = gp9.e(M, 2.0f, getPositionX(), scaleX);
        return new vd9(e, gp9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // p64
    public float getStickyPaddingBottom() {
        return this.s0.h;
    }

    @Override // p64
    public float getStickyPaddingLeft() {
        return this.s0.f;
    }

    @Override // p64
    public float getStickyPaddingRight() {
        return this.s0.f;
    }

    @Override // p64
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
