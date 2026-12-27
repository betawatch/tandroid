// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pb9 extends ymd {
    public final iib e0;
    public final int f0;
    public final e89 g0;

    public pb9(int i, bqd bqdVar, Context context) {
        super(context, bqdVar);
        this.e0 = new iib(1, 15);
        this.g0 = new e89(this, (byte) 4);
        this.f0 = i == 1 ? fqd.Ok : fqd.vk;
    }

    @Override // ymd, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean e = gl6.e(131072);
        e89 e89Var = this.g0;
        if (e) {
            iib iibVar = this.e0;
            iibVar.d();
            iibVar.a(canvas, fqd.v0(null, this.f0, false));
            pl2.e().a(15, e89Var);
        } else {
            pl2.e().h(e89Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override // ymd, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pl2.e().h(this.g0);
    }

    @Override // ymd, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ti9 ti9Var = this.e;
        float width = (ti9Var.getWidth() / 2.0f) + ti9Var.getX();
        float height = ((ti9Var.getHeight() / 2.0f) + (ti9Var.getY() + ti9Var.getPaddingTop())) - an.M(3.0f);
        RectF rectF = an.P;
        rectF.set(width - an.M(16.0f), height - an.M(16.0f), width + an.M(16.0f), height + an.M(16.0f));
        this.e0.g(rectF);
    }
}
