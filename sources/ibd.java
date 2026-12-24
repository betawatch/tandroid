// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ibd extends e74 {
    public final tk6 s0;
    public boolean t0;
    public int u0;
    public int v0;
    public final fbd w0;

    public ibd(Context context, PointF pointF, int i, fbd fbdVar, float f, int i2) {
        super(context, pointF);
        tk6 tk6Var = new tk6(context, f);
        this.s0 = tk6Var;
        tk6Var.setMaxWidth(i2);
        tk6Var.e(0, this.u0);
        this.w0 = fbdVar;
        String str = fbdVar.c;
        String a = fbdVar.a();
        tk6Var.d(i, str);
        tk6Var.setText(a);
        m();
        addView(tk6Var, n6f.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    @Override // e74
    public final d74 a() {
        return new hbd(this, getContext());
    }

    public int getColor() {
        return this.u0;
    }

    @Override // e74
    public float getMaxScale() {
        return 1.5f;
    }

    @Override // e74
    public yg9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new yg9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (bm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (bm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = nu9.e(M, 2.0f, getPositionX(), scaleX);
        return new yg9(e, nu9.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // e74
    public float getStickyPaddingBottom() {
        return this.s0.K;
    }

    @Override // e74
    public float getStickyPaddingLeft() {
        return this.s0.J;
    }

    @Override // e74
    public float getStickyPaddingRight() {
        return this.s0.J;
    }

    @Override // e74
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

    @Override // e74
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
