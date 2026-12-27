// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qj6 extends cb4 {
    public final fj6 v0;
    public int w0;
    public int x0;
    public boolean y0;
    public ej6 z0;

    public qj6(Context context, PointF pointF, int i, ej6 ej6Var, float f, int i2) {
        super(context, pointF);
        fj6 fj6Var = new fj6(context, f);
        this.v0 = fj6Var;
        fj6Var.setMaxWidth(i2);
        this.z0 = ej6Var;
        fj6Var.b(i, ej6Var, false);
        m();
        this.x0 = 3;
        fj6Var.c(3, this.w0);
        addView(fj6Var, hyg.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // cb4
    public final bb4 a() {
        return new pj6(this, getContext());
    }

    public int getColor() {
        return this.w0;
    }

    @Override // cb4
    public float getMaxScale() {
        return 1.5f;
    }

    public int getNextType() {
        int i = this.x0 + 1;
        return i == 4 ? !this.y0 ? 1 : 0 : i;
    }

    @Override // cb4
    public nm9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new nm9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (an.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (an.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float u = dd9.u(M, 2.0f, getPositionX(), scaleX);
        return new nm9(u, dd9.u(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + u) - u, M2 * scaleX);
    }

    @Override // cb4
    public float getStickyPaddingBottom() {
        return this.v0.h;
    }

    @Override // cb4
    public float getStickyPaddingLeft() {
        return this.v0.f;
    }

    @Override // cb4
    public float getStickyPaddingRight() {
        return this.v0.f;
    }

    @Override // cb4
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
