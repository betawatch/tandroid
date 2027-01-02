// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a86 extends y34 {
    public final p76 v0;
    public int w0;
    public int x0;
    public boolean y0;
    public o76 z0;

    public a86(Context context, PointF pointF, int i, o76 o76Var, float f, int i2) {
        super(context, pointF);
        p76 p76Var = new p76(context, f);
        this.v0 = p76Var;
        p76Var.setMaxWidth(i2);
        this.z0 = o76Var;
        p76Var.b(i, o76Var, false);
        m();
        this.x0 = 3;
        p76Var.c(3, this.w0);
        addView(p76Var, f2i.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // y34
    public final x34 a() {
        return new z76(this, getContext());
    }

    public int getColor() {
        return this.w0;
    }

    @Override // y34
    public float getMaxScale() {
        return 1.5f;
    }

    public int getNextType() {
        int i = this.x0 + 1;
        return i == 4 ? !this.y0 ? 1 : 0 : i;
    }

    @Override // y34
    public z69 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new z69();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (pm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (pm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = dja.e(M, 2.0f, getPositionX(), scaleX);
        return new z69(e, dja.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // y34
    public float getStickyPaddingBottom() {
        return this.v0.h;
    }

    @Override // y34
    public float getStickyPaddingLeft() {
        return this.v0.f;
    }

    @Override // y34
    public float getStickyPaddingRight() {
        return this.v0.f;
    }

    @Override // y34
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
