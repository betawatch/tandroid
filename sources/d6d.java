// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class d6d extends r64 {
    public final hj6 s0;
    public boolean t0;
    public int u0;
    public int v0;
    public final a6d w0;

    public d6d(Context context, PointF pointF, int i, a6d a6dVar, float f, int i2) {
        super(context, pointF);
        hj6 hj6Var = new hj6(context, f);
        this.s0 = hj6Var;
        hj6Var.setMaxWidth(i2);
        hj6Var.e(0, this.u0);
        this.w0 = a6dVar;
        String str = a6dVar.c;
        String a = a6dVar.a();
        hj6Var.d(i, str);
        hj6Var.setText(a);
        m();
        addView(hj6Var, k1f.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // r64
    public final q64 a() {
        return new c6d(this, getContext());
    }

    public int getColor() {
        return this.u0;
    }

    @Override // r64
    public float getMaxScale() {
        return 1.5f;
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
        return this.s0.K;
    }

    @Override // r64
    public float getStickyPaddingLeft() {
        return this.s0.J;
    }

    @Override // r64
    public float getStickyPaddingRight() {
        return this.s0.J;
    }

    @Override // r64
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

    @Override // r64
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
