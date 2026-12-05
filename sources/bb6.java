// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bb6 extends j64 {
    public final qa6 s0;
    public int t0;
    public int u0;
    public boolean v0;
    public pa6 w0;

    public bb6(Context context, PointF pointF, int i, pa6 pa6Var, float f, int i2) {
        super(context, pointF);
        qa6 qa6Var = new qa6(context, f);
        this.s0 = qa6Var;
        qa6Var.setMaxWidth(i2);
        this.w0 = pa6Var;
        qa6Var.b(i, pa6Var, false);
        m();
        this.u0 = 3;
        qa6Var.c(3, this.t0);
        addView(qa6Var, j0f.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // j64
    public final i64 a() {
        return new ab6(this, getContext());
    }

    public int getColor() {
        return this.t0;
    }

    @Override // j64
    public float getMaxScale() {
        return 1.5f;
    }

    public int getNextType() {
        int i = this.u0 + 1;
        return i == 4 ? !this.v0 ? 1 : 0 : i;
    }

    @Override // j64
    public rc9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new rc9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (pl.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (pl.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = io9.e(M, 2.0f, getPositionX(), scaleX);
        return new rc9(e, io9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // j64
    public float getStickyPaddingBottom() {
        return this.s0.h;
    }

    @Override // j64
    public float getStickyPaddingLeft() {
        return this.s0.f;
    }

    @Override // j64
    public float getStickyPaddingRight() {
        return this.s0.f;
    }

    @Override // j64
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
