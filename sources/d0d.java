// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d0d extends m54 {
    public final kf6 s0;
    public boolean t0;
    public int u0;
    public int v0;
    public final a0d w0;

    public d0d(Context context, PointF pointF, int i, a0d a0dVar, float f, int i2) {
        super(context, pointF);
        kf6 kf6Var = new kf6(context, f);
        this.s0 = kf6Var;
        kf6Var.setMaxWidth(i2);
        kf6Var.e(0, this.u0);
        this.w0 = a0dVar;
        String str = a0dVar.c;
        String a = a0dVar.a();
        kf6Var.d(i, str);
        kf6Var.setText(a);
        m();
        addView(kf6Var, dve.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // m54
    public final l54 a() {
        return new c0d(this, getContext());
    }

    public int getColor() {
        return this.u0;
    }

    @Override // m54
    public float getMaxScale() {
        return 1.5f;
    }

    @Override // m54
    public p89 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new p89();
        }
        float scaleX = viewGroup.getScaleX();
        float L = (hm.L(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float L2 = (hm.L(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = mk9.e(L, 2.0f, getPositionX(), scaleX);
        return new p89(e, mk9.e(L2, 2.0f, getPositionY(), scaleX), ((L * scaleX) + e) - e, L2 * scaleX);
    }

    @Override // m54
    public float getStickyPaddingBottom() {
        return this.s0.K;
    }

    @Override // m54
    public float getStickyPaddingLeft() {
        return this.s0.J;
    }

    @Override // m54
    public float getStickyPaddingRight() {
        return this.s0.J;
    }

    @Override // m54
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

    @Override // m54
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
