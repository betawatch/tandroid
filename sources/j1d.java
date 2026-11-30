// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class j1d extends t44 {
    public final uf6 s0;
    public boolean t0;
    public int u0;
    public int v0;
    public final g1d w0;

    public j1d(Context context, PointF pointF, int i, g1d g1dVar, float f, int i2) {
        super(context, pointF);
        uf6 uf6Var = new uf6(context, f);
        this.s0 = uf6Var;
        uf6Var.setMaxWidth(i2);
        uf6Var.e(0, this.u0);
        this.w0 = g1dVar;
        String str = g1dVar.c;
        String a = g1dVar.a();
        uf6Var.d(i, str);
        uf6Var.setText(a);
        m();
        addView(uf6Var, rwe.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // t44
    public final s44 a() {
        return new i1d(this, getContext());
    }

    public int getColor() {
        return this.u0;
    }

    @Override // t44
    public float getMaxScale() {
        return 1.5f;
    }

    @Override // t44
    public o99 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new o99();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (hl.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (hl.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = jl9.e(M, 2.0f, getPositionX(), scaleX);
        return new o99(e, jl9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // t44
    public float getStickyPaddingBottom() {
        return this.s0.K;
    }

    @Override // t44
    public float getStickyPaddingLeft() {
        return this.s0.J;
    }

    @Override // t44
    public float getStickyPaddingRight() {
        return this.s0.J;
    }

    @Override // t44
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

    @Override // t44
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
