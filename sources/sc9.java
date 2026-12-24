// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sc9 extends c5c {
    public final ojb e0;
    public final int f0;
    public final h99 g0;

    public sc9(int i, h8c h8cVar, Context context) {
        super(context, h8cVar);
        this.e0 = new ojb(1, 15);
        this.g0 = new h99(this, (byte) 4);
        this.f0 = i == 1 ? l8c.Ok : l8c.vk;
    }

    @Override // c5c, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean e = ol6.e(131072);
        h99 h99Var = this.g0;
        if (e) {
            ojb ojbVar = this.e0;
            ojbVar.d();
            ojbVar.a(canvas, l8c.v0(null, this.f0, false));
            zl2.e().a(15, h99Var);
        } else {
            zl2.e().h(h99Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override // c5c, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zl2.e().h(this.g0);
    }

    @Override // c5c, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        yj9 yj9Var = this.e;
        float width = (yj9Var.getWidth() / 2.0f) + yj9Var.getX();
        float height = ((yj9Var.getHeight() / 2.0f) + (yj9Var.getY() + yj9Var.getPaddingTop())) - cn.M(3.0f);
        RectF rectF = cn.P;
        rectF.set(width - cn.M(16.0f), height - cn.M(16.0f), width + cn.M(16.0f), height + cn.M(16.0f));
        this.e0.g(rectF);
    }
}
