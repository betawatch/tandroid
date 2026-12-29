// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class k59 extends pie {
    public final w9b e0;
    public final int f0;
    public final gz8 g0;

    public k59(int i, ule uleVar, Context context) {
        super(context, uleVar);
        this.e0 = new w9b(1, 15);
        this.g0 = new gz8(this, (byte) 9);
        this.f0 = i == 1 ? yle.Ok : yle.vk;
    }

    @Override // pie, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean e = tuh.e(131072);
        gz8 gz8Var = this.g0;
        if (e) {
            w9b w9bVar = this.e0;
            w9bVar.d();
            w9bVar.a(canvas, yle.v0(null, this.f0, false));
            ej2.e().a(15, gz8Var);
        } else {
            ej2.e().h(gz8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override // pie, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ej2.e().h(this.g0);
    }

    @Override // pie, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        lc9 lc9Var = this.e;
        float width = (lc9Var.getWidth() / 2.0f) + lc9Var.getX();
        float height = ((lc9Var.getHeight() / 2.0f) + (lc9Var.getY() + lc9Var.getPaddingTop())) - nm.M(3.0f);
        RectF rectF = nm.P;
        rectF.set(width - nm.M(16.0f), height - nm.M(16.0f), width + nm.M(16.0f), height + nm.M(16.0f));
        this.e0.g(rectF);
    }
}
