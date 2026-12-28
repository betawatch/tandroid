// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nuf extends n74 {
    public final hk6 v0;
    public boolean w0;
    public int x0;
    public int y0;
    public final kuf z0;

    public nuf(Context context, PointF pointF, int i, kuf kufVar, float f, int i2) {
        super(context, pointF);
        hk6 hk6Var = new hk6(context, f);
        this.v0 = hk6Var;
        hk6Var.setMaxWidth(i2);
        hk6Var.e(0, this.x0);
        this.z0 = kufVar;
        String str = kufVar.c;
        String a = kufVar.a();
        hk6Var.d(i, str);
        hk6Var.setText(a);
        m();
        addView(hk6Var, nqh.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // n74
    public final m74 a() {
        return new muf(this, getContext());
    }

    public int getColor() {
        return this.x0;
    }

    @Override // n74
    public float getMaxScale() {
        return 1.5f;
    }

    @Override // n74
    public ie9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new ie9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (nm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (nm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float u = g59.u(M, 2.0f, getPositionX(), scaleX);
        return new ie9(u, g59.u(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + u) - u, M2 * scaleX);
    }

    @Override // n74
    public float getStickyPaddingBottom() {
        return this.v0.N;
    }

    @Override // n74
    public float getStickyPaddingLeft() {
        return this.v0.M;
    }

    @Override // n74
    public float getStickyPaddingRight() {
        return this.v0.M;
    }

    @Override // n74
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

    @Override // n74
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
