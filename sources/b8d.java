// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class b8d extends h74 {
    public final hk6 s0;
    public boolean t0;
    public int u0;
    public int v0;
    public final y7d w0;

    public b8d(Context context, PointF pointF, int i, y7d y7dVar, float f, int i2) {
        super(context, pointF);
        hk6 hk6Var = new hk6(context, f);
        this.s0 = hk6Var;
        hk6Var.setMaxWidth(i2);
        hk6Var.e(0, this.u0);
        this.w0 = y7dVar;
        String str = y7dVar.c;
        String a = y7dVar.a();
        hk6Var.d(i, str);
        hk6Var.setText(a);
        m();
        addView(hk6Var, l3f.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // h74
    public final g74 a() {
        return new a8d(this, getContext());
    }

    public int getColor() {
        return this.u0;
    }

    @Override // h74
    public float getMaxScale() {
        return 1.5f;
    }

    @Override // h74
    public df9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new df9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (bm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (bm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = ss9.e(M, 2.0f, getPositionX(), scaleX);
        return new df9(e, ss9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // h74
    public float getStickyPaddingBottom() {
        return this.s0.K;
    }

    @Override // h74
    public float getStickyPaddingLeft() {
        return this.s0.J;
    }

    @Override // h74
    public float getStickyPaddingRight() {
        return this.s0.J;
    }

    @Override // h74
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

    @Override // h74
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
