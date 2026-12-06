// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class i5d extends n64 {
    public final ci6 s0;
    public boolean t0;
    public int u0;
    public int v0;
    public final f5d w0;

    public i5d(Context context, PointF pointF, int i, f5d f5dVar, float f, int i2) {
        super(context, pointF);
        ci6 ci6Var = new ci6(context, f);
        this.s0 = ci6Var;
        ci6Var.setMaxWidth(i2);
        ci6Var.e(0, this.u0);
        this.w0 = f5dVar;
        String str = f5dVar.c;
        String a = f5dVar.a();
        ci6Var.d(i, str);
        ci6Var.setText(a);
        m();
        addView(ci6Var, n0f.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // n64
    public final m64 a() {
        return new h5d(this, getContext());
    }

    public int getColor() {
        return this.u0;
    }

    @Override // n64
    public float getMaxScale() {
        return 1.5f;
    }

    @Override // n64
    public zc9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new zc9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (ul.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (ul.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = to9.e(M, 2.0f, getPositionX(), scaleX);
        return new zc9(e, to9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // n64
    public float getStickyPaddingBottom() {
        return this.s0.K;
    }

    @Override // n64
    public float getStickyPaddingLeft() {
        return this.s0.J;
    }

    @Override // n64
    public float getStickyPaddingRight() {
        return this.s0.J;
    }

    @Override // n64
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

    @Override // n64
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
