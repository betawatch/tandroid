// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kyf extends o74 {
    public final cl6 v0;
    public boolean w0;
    public int x0;
    public int y0;
    public final hyf z0;

    public kyf(Context context, PointF pointF, int i, hyf hyfVar, float f, int i2) {
        super(context, pointF);
        cl6 cl6Var = new cl6(context, f);
        this.v0 = cl6Var;
        cl6Var.setMaxWidth(i2);
        cl6Var.e(0, this.x0);
        this.z0 = hyfVar;
        String str = hyfVar.c;
        String a = hyfVar.a();
        cl6Var.d(i, str);
        cl6Var.setText(a);
        m();
        addView(cl6Var, euh.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // o74
    public final n74 a() {
        return new jyf(this, getContext());
    }

    public int getColor() {
        return this.x0;
    }

    @Override // o74
    public float getMaxScale() {
        return 1.5f;
    }

    @Override // o74
    public ag9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new ag9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (nm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (nm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float u = y69.u(M, 2.0f, getPositionX(), scaleX);
        return new ag9(u, y69.u(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + u) - u, M2 * scaleX);
    }

    @Override // o74
    public float getStickyPaddingBottom() {
        return this.v0.N;
    }

    @Override // o74
    public float getStickyPaddingLeft() {
        return this.v0.M;
    }

    @Override // o74
    public float getStickyPaddingRight() {
        return this.v0.M;
    }

    @Override // o74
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

    @Override // o74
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
