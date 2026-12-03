// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class m3d extends j64 {
    public final mh6 s0;
    public boolean t0;
    public int u0;
    public int v0;
    public final j3d w0;

    public m3d(Context context, PointF pointF, int i, j3d j3dVar, float f, int i2) {
        super(context, pointF);
        mh6 mh6Var = new mh6(context, f);
        this.s0 = mh6Var;
        mh6Var.setMaxWidth(i2);
        mh6Var.e(0, this.u0);
        this.w0 = j3dVar;
        String str = j3dVar.c;
        String a = j3dVar.a();
        mh6Var.d(i, str);
        mh6Var.setText(a);
        m();
        addView(mh6Var, tye.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // j64
    public final i64 a() {
        return new l3d(this, getContext());
    }

    public int getColor() {
        return this.u0;
    }

    @Override // j64
    public float getMaxScale() {
        return 1.5f;
    }

    @Override // j64
    public jb9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new jb9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (ol.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (ol.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = dn9.e(M, 2.0f, getPositionX(), scaleX);
        return new jb9(e, dn9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // j64
    public float getStickyPaddingBottom() {
        return this.s0.K;
    }

    @Override // j64
    public float getStickyPaddingLeft() {
        return this.s0.J;
    }

    @Override // j64
    public float getStickyPaddingRight() {
        return this.s0.J;
    }

    @Override // j64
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

    @Override // j64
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
