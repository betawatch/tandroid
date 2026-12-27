// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class d4f extends db4 {
    public final oq6 v0;
    public boolean w0;
    public int x0;
    public int y0;
    public final a4f z0;

    public d4f(Context context, PointF pointF, int i, a4f a4fVar, float f, int i2) {
        super(context, pointF);
        oq6 oq6Var = new oq6(context, f);
        this.v0 = oq6Var;
        oq6Var.setMaxWidth(i2);
        oq6Var.e(0, this.x0);
        this.z0 = a4fVar;
        String str = a4fVar.c;
        String a = a4fVar.a();
        oq6Var.d(i, str);
        oq6Var.setText(a);
        m();
        addView(oq6Var, tzg.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // db4
    public final cb4 a() {
        return new c4f(this, getContext());
    }

    public int getColor() {
        return this.x0;
    }

    @Override // db4
    public float getMaxScale() {
        return 1.5f;
    }

    @Override // db4
    public mn9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new mn9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (an.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (an.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float u = de9.u(M, 2.0f, getPositionX(), scaleX);
        return new mn9(u, de9.u(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + u) - u, M2 * scaleX);
    }

    @Override // db4
    public float getStickyPaddingBottom() {
        return this.v0.N;
    }

    @Override // db4
    public float getStickyPaddingLeft() {
        return this.v0.M;
    }

    @Override // db4
    public float getStickyPaddingRight() {
        return this.v0.M;
    }

    @Override // db4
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

    @Override // db4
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
