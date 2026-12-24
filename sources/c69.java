// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class c69 extends gxb {
    public final qbb b0;
    public final int c0;
    public final zm8 d0;

    public c69(int i, k0c k0cVar, Context context) {
        super(context, k0cVar);
        this.b0 = new qbb(1, 15);
        this.d0 = new zm8(this, (byte) 27);
        this.c0 = i == 1 ? p0c.Ok : p0c.vk;
    }

    @Override // gxb, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean e = nf6.e(131072);
        zm8 zm8Var = this.d0;
        if (e) {
            qbb qbbVar = this.b0;
            qbbVar.d();
            qbbVar.a(canvas, p0c.v0(null, this.c0, false));
            tj2.e().a(15, zm8Var);
        } else {
            tj2.e().h(zm8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override // gxb, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tj2.e().h(this.d0);
    }

    @Override // gxb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        fd9 fd9Var = this.e;
        float width = (fd9Var.getWidth() / 2.0f) + fd9Var.getX();
        float height = ((fd9Var.getHeight() / 2.0f) + (fd9Var.getY() + fd9Var.getPaddingTop())) - bm.M(3.0f);
        RectF rectF = bm.P;
        rectF.set(width - bm.M(16.0f), height - bm.M(16.0f), width + bm.M(16.0f), height + bm.M(16.0f));
        this.b0.g(rectF);
    }
}
