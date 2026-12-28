// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nd6 extends n74 {
    public final cd6 v0;
    public int w0;
    public int x0;
    public boolean y0;
    public bd6 z0;

    public nd6(Context context, PointF pointF, int i, bd6 bd6Var, float f, int i2) {
        super(context, pointF);
        cd6 cd6Var = new cd6(context, f);
        this.v0 = cd6Var;
        cd6Var.setMaxWidth(i2);
        this.z0 = bd6Var;
        cd6Var.b(i, bd6Var, false);
        m();
        this.x0 = 3;
        cd6Var.c(3, this.w0);
        addView(cd6Var, nqh.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // n74
    public final m74 a() {
        return new md6(this, getContext());
    }

    public int getColor() {
        return this.w0;
    }

    @Override // n74
    public float getMaxScale() {
        return 1.5f;
    }

    public int getNextType() {
        int i = this.x0 + 1;
        return i == 4 ? !this.y0 ? 1 : 0 : i;
    }

    @Override // n74
    public ie9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new ie9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (nm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (nm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float u = g59.u(M, 2.0f, getPositionX(), scaleX);
        return new ie9(u, g59.u(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + u) - u, M2 * scaleX);
    }

    @Override // n74
    public float getStickyPaddingBottom() {
        return this.v0.h;
    }

    @Override // n74
    public float getStickyPaddingLeft() {
        return this.v0.f;
    }

    @Override // n74
    public float getStickyPaddingRight() {
        return this.v0.f;
    }

    @Override // n74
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
