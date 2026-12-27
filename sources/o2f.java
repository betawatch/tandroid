// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class o2f extends cb4 {
    public final mq6 v0;
    public boolean w0;
    public int x0;
    public int y0;
    public final l2f z0;

    public o2f(Context context, PointF pointF, int i, l2f l2fVar, float f, int i2) {
        super(context, pointF);
        mq6 mq6Var = new mq6(context, f);
        this.v0 = mq6Var;
        mq6Var.setMaxWidth(i2);
        mq6Var.e(0, this.x0);
        this.z0 = l2fVar;
        String str = l2fVar.c;
        String a = l2fVar.a();
        mq6Var.d(i, str);
        mq6Var.setText(a);
        m();
        addView(mq6Var, hyg.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // cb4
    public final bb4 a() {
        return new n2f(this, getContext());
    }

    public int getColor() {
        return this.x0;
    }

    @Override // cb4
    public float getMaxScale() {
        return 1.5f;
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
        return this.v0.N;
    }

    @Override // cb4
    public float getStickyPaddingLeft() {
        return this.v0.M;
    }

    @Override // cb4
    public float getStickyPaddingRight() {
        return this.v0.M;
    }

    @Override // cb4
    public float getStickyPaddingTop() {
        return this.v0.N;
    }

    public int getType() {
        return this.y0;
    }

    public int getTypesCount() {
        return this.v0.getTypesCount() - (!this.w0 ? 1 : 0);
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
        this.w0 = true;
        this.x0 = i;
    }

    @Override // cb4
    public void setIsVideo(boolean z) {
        this.v0.setIsVideo(true);
    }

    public void setMaxWidth(int i) {
        this.v0.setMaxWidth(i);
    }

    public void setType(int i) {
        this.y0 = i;
        this.v0.e(i, this.x0);
    }
}
