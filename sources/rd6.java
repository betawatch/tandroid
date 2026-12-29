// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rd6 extends o74 {
    public final gd6 v0;
    public int w0;
    public int x0;
    public boolean y0;
    public fd6 z0;

    public rd6(Context context, PointF pointF, int i, fd6 fd6Var, float f, int i2) {
        super(context, pointF);
        gd6 gd6Var = new gd6(context, f);
        this.v0 = gd6Var;
        gd6Var.setMaxWidth(i2);
        this.z0 = fd6Var;
        gd6Var.b(i, fd6Var, false);
        m();
        this.x0 = 3;
        gd6Var.c(3, this.w0);
        addView(gd6Var, euh.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // o74
    public final n74 a() {
        return new qd6(this, getContext());
    }

    public int getColor() {
        return this.w0;
    }

    @Override // o74
    public float getMaxScale() {
        return 1.5f;
    }

    public int getNextType() {
        int i = this.x0 + 1;
        return i == 4 ? !this.y0 ? 1 : 0 : i;
    }

    @Override // o74
    public ag9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new ag9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (nm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (nm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float u = y69.u(M, 2.0f, getPositionX(), scaleX);
        return new ag9(u, y69.u(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + u) - u, M2 * scaleX);
    }

    @Override // o74
    public float getStickyPaddingBottom() {
        return this.v0.h;
    }

    @Override // o74
    public float getStickyPaddingLeft() {
        return this.v0.f;
    }

    @Override // o74
    public float getStickyPaddingRight() {
        return this.v0.f;
    }

    @Override // o74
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
