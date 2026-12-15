// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class g49 extends yub {
    public final v9b b0;
    public final int c0;
    public final hl8 d0;

    public g49(Context context, int i, l09 l09Var) {
        super(context, l09Var);
        this.b0 = new v9b(1, 15);
        this.d0 = new hl8(this, (byte) 28);
        this.c0 = i == 1 ? eyb.Ok : eyb.vk;
    }

    @Override // yub, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean e = ze6.e(131072);
        hl8 hl8Var = this.d0;
        if (e) {
            v9b v9bVar = this.b0;
            v9bVar.d();
            v9bVar.a(canvas, eyb.v0(null, this.c0, false));
            tj2.d().a(15, hl8Var);
        } else {
            tj2.d().g(hl8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override // yub, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tj2.d().g(this.d0);
    }

    @Override // yub, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        hb9 hb9Var = this.e;
        float width = (hb9Var.getWidth() / 2.0f) + hb9Var.getX();
        float height = ((hb9Var.getHeight() / 2.0f) + (hb9Var.getY() + hb9Var.getPaddingTop())) - bm.M(3.0f);
        RectF rectF = bm.P;
        rectF.set(width - bm.M(16.0f), height - bm.M(16.0f), width + bm.M(16.0f), height + bm.M(16.0f));
        this.b0.g(rectF);
    }
}
