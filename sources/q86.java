// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class q86 extends m54 {
    public final f86 s0;
    public int t0;
    public int u0;
    public boolean v0;
    public e86 w0;

    public q86(Context context, PointF pointF, int i, e86 e86Var, float f, int i2) {
        super(context, pointF);
        f86 f86Var = new f86(context, f);
        this.s0 = f86Var;
        f86Var.setMaxWidth(i2);
        this.w0 = e86Var;
        f86Var.b(i, e86Var, false);
        m();
        this.u0 = 3;
        f86Var.c(3, this.t0);
        addView(f86Var, dve.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // m54
    public final l54 a() {
        return new p86(this, getContext());
    }

    public int getColor() {
        return this.t0;
    }

    @Override // m54
    public float getMaxScale() {
        return 1.5f;
    }

    public int getNextType() {
        int i = this.u0 + 1;
        return i == 4 ? !this.v0 ? 1 : 0 : i;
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
        return this.s0.h;
    }

    @Override // m54
    public float getStickyPaddingLeft() {
        return this.s0.f;
    }

    @Override // m54
    public float getStickyPaddingRight() {
        return this.s0.f;
    }

    @Override // m54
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
