// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class s39 extends tfe {
    public final d8b e0;
    public final int f0;
    public final qy8 g0;

    public s39(int i, wie wieVar, Context context) {
        super(context, wieVar);
        this.e0 = new d8b(1, 15);
        this.g0 = new qy8(this, (byte) 7);
        this.f0 = i == 1 ? aje.Ok : aje.vk;
    }

    @Override // tfe, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean e = crh.e(131072);
        qy8 qy8Var = this.g0;
        if (e) {
            d8b d8bVar = this.e0;
            d8bVar.d();
            d8bVar.a(canvas, aje.v0(null, this.f0, false));
            dj2.e().a(15, qy8Var);
        } else {
            dj2.e().h(qy8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override // tfe, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dj2.e().h(this.g0);
    }

    @Override // tfe, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        sa9 sa9Var = this.e;
        float width = (sa9Var.getWidth() / 2.0f) + sa9Var.getX();
        float height = ((sa9Var.getHeight() / 2.0f) + (sa9Var.getY() + sa9Var.getPaddingTop())) - nm.M(3.0f);
        RectF rectF = nm.P;
        rectF.set(width - nm.M(16.0f), height - nm.M(16.0f), width + nm.M(16.0f), height + nm.M(16.0f));
        this.e0.g(rectF);
    }
}
