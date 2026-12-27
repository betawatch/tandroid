// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class oc9 extends hod {
    public final hjb e0;
    public final int f0;
    public final d99 g0;

    public oc9(int i, krd krdVar, Context context) {
        super(context, krdVar);
        this.e0 = new hjb(1, 15);
        this.g0 = new d99(this, (byte) 4);
        this.f0 = i == 1 ? ord.Ok : ord.vk;
    }

    @Override // hod, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean e = il6.e(131072);
        d99 d99Var = this.g0;
        if (e) {
            hjb hjbVar = this.e0;
            hjbVar.d();
            hjbVar.a(canvas, ord.v0(null, this.f0, false));
            ql2.e().a(15, d99Var);
        } else {
            ql2.e().h(d99Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override // hod, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ql2.e().h(this.g0);
    }

    @Override // hod, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        tj9 tj9Var = this.e;
        float width = (tj9Var.getWidth() / 2.0f) + tj9Var.getX();
        float height = ((tj9Var.getHeight() / 2.0f) + (tj9Var.getY() + tj9Var.getPaddingTop())) - an.M(3.0f);
        RectF rectF = an.P;
        rectF.set(width - an.M(16.0f), height - an.M(16.0f), width + an.M(16.0f), height + an.M(16.0f));
        this.e0.g(rectF);
    }
}
