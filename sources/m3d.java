// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class m3d extends k64 {
    public final nh6 s0;
    public boolean t0;
    public int u0;
    public int v0;
    public final j3d w0;

    public m3d(Context context, PointF pointF, int i, j3d j3dVar, float f, int i2) {
        super(context, pointF);
        nh6 nh6Var = new nh6(context, f);
        this.s0 = nh6Var;
        nh6Var.setMaxWidth(i2);
        nh6Var.e(0, this.u0);
        this.w0 = j3dVar;
        String str = j3dVar.c;
        String a = j3dVar.a();
        nh6Var.d(i, str);
        nh6Var.setText(a);
        m();
        addView(nh6Var, sye.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // k64
    public final j64 a() {
        return new l3d(this, getContext());
    }

    public int getColor() {
        return this.u0;
    }

    @Override // k64
    public float getMaxScale() {
        return 1.5f;
    }

    @Override // k64
    public jb9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new jb9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (pl.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (pl.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = ep9.e(M, 2.0f, getPositionX(), scaleX);
        return new jb9(e, ep9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // k64
    public float getStickyPaddingBottom() {
        return this.s0.K;
    }

    @Override // k64
    public float getStickyPaddingLeft() {
        return this.s0.J;
    }

    @Override // k64
    public float getStickyPaddingRight() {
        return this.s0.J;
    }

    @Override // k64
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

    @Override // k64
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
