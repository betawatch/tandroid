// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pi6 extends ca4 {
    public final ei6 v0;
    public int w0;
    public int x0;
    public boolean y0;
    public di6 z0;

    public pi6(Context context, PointF pointF, int i, di6 di6Var, float f, int i2) {
        super(context, pointF);
        ei6 ei6Var = new ei6(context, f);
        this.v0 = ei6Var;
        ei6Var.setMaxWidth(i2);
        this.z0 = di6Var;
        ei6Var.b(i, di6Var, false);
        m();
        this.x0 = 3;
        ei6Var.c(3, this.w0);
        addView(ei6Var, zdf.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // ca4
    public final ba4 a() {
        return new oi6(this, getContext());
    }

    public int getColor() {
        return this.w0;
    }

    @Override // ca4
    public float getMaxScale() {
        return 1.5f;
    }

    public int getNextType() {
        int i = this.x0 + 1;
        return i == 4 ? !this.y0 ? 1 : 0 : i;
    }

    @Override // ca4
    public yl9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new yl9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (cm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (cm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float v = le9.v(M, 2.0f, getPositionX(), scaleX);
        return new yl9(v, le9.v(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + v) - v, M2 * scaleX);
    }

    @Override // ca4
    public float getStickyPaddingBottom() {
        return this.v0.h;
    }

    @Override // ca4
    public float getStickyPaddingLeft() {
        return this.v0.f;
    }

    @Override // ca4
    public float getStickyPaddingRight() {
        return this.v0.f;
    }

    @Override // ca4
    public float getStickyPaddingTop() {
        return this.v0.h;
    }

    public int getType() {
        return this.x0;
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
        this.y0 = true;
        this.w0 = i;
    }

    public void setMaxWidth(int i) {
        this.v0.setMaxWidth(i);
    }

    public void setType(int i) {
        this.x0 = i;
        this.v0.c(i, this.w0);
    }
}
