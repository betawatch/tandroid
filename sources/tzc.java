// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tzc extends q44 {
    public final pe6 s0;
    public boolean t0;
    public int u0;
    public int v0;
    public final qzc w0;

    public tzc(Context context, PointF pointF, int i, qzc qzcVar, float f, int i2) {
        super(context, pointF);
        pe6 pe6Var = new pe6(context, f);
        this.s0 = pe6Var;
        pe6Var.setMaxWidth(i2);
        pe6Var.e(0, this.u0);
        this.w0 = qzcVar;
        String str = qzcVar.c;
        String a = qzcVar.a();
        pe6Var.d(i, str);
        pe6Var.setText(a);
        m();
        addView(pe6Var, que.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // q44
    public final p44 a() {
        return new szc(this, getContext());
    }

    public int getColor() {
        return this.u0;
    }

    @Override // q44
    public float getMaxScale() {
        return 1.5f;
    }

    @Override // q44
    public i89 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new i89();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (gl.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (gl.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = ck9.e(M, 2.0f, getPositionX(), scaleX);
        return new i89(e, ck9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // q44
    public float getStickyPaddingBottom() {
        return this.s0.K;
    }

    @Override // q44
    public float getStickyPaddingLeft() {
        return this.s0.J;
    }

    @Override // q44
    public float getStickyPaddingRight() {
        return this.s0.J;
    }

    @Override // q44
    public float getStickyPaddingTop() {
        return this.s0.K;
    }

    public int getType() {
        return this.v0;
    }

    public int getTypesCount() {
        return this.s0.getTypesCount() - (!this.t0 ? 1 : 0);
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
        this.t0 = true;
        this.u0 = i;
    }

    @Override // q44
    public void setIsVideo(boolean z) {
        this.s0.setIsVideo(true);
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setType(int i) {
        this.v0 = i;
        this.s0.e(i, this.u0);
    }
}
