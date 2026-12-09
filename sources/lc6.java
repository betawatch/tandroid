// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lc6 extends r64 {
    public final ac6 s0;
    public int t0;
    public int u0;
    public boolean v0;
    public zb6 w0;

    public lc6(Context context, PointF pointF, int i, zb6 zb6Var, float f, int i2) {
        super(context, pointF);
        ac6 ac6Var = new ac6(context, f);
        this.s0 = ac6Var;
        ac6Var.setMaxWidth(i2);
        this.w0 = zb6Var;
        ac6Var.b(i, zb6Var, false);
        m();
        this.u0 = 3;
        ac6Var.c(3, this.t0);
        addView(ac6Var, k1f.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // r64
    public final q64 a() {
        return new kc6(this, getContext());
    }

    public int getColor() {
        return this.t0;
    }

    @Override // r64
    public float getMaxScale() {
        return 1.5f;
    }

    public int getNextType() {
        int i = this.u0 + 1;
        return i == 4 ? !this.v0 ? 1 : 0 : i;
    }

    @Override // r64
    public ee9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new ee9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (bm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (bm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = op9.e(M, 2.0f, getPositionX(), scaleX);
        return new ee9(e, op9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // r64
    public float getStickyPaddingBottom() {
        return this.s0.h;
    }

    @Override // r64
    public float getStickyPaddingLeft() {
        return this.s0.f;
    }

    @Override // r64
    public float getStickyPaddingRight() {
        return this.s0.f;
    }

    @Override // r64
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
