// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l39 extends gtb {
    public final j8b a0;
    public final int b0;
    public final mk8 c0;

    public l39(Context context, int i, nz8 nz8Var) {
        super(context, nz8Var);
        this.a0 = new j8b(1, 15);
        this.c0 = new mk8(this, (byte) 28);
        this.b0 = i == 1 ? nwb.Uk : nwb.Bk;
    }

    @Override // gtb, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean e = be6.e(131072);
        mk8 mk8Var = this.c0;
        if (e) {
            j8b j8bVar = this.a0;
            j8bVar.d();
            j8bVar.a(canvas, nwb.x0(null, this.b0, false));
            hj2.d().a(15, mk8Var);
        } else {
            hj2.d().g(mk8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override // gtb, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hj2.d().g(this.c0);
    }

    @Override // gtb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        la9 la9Var = this.e;
        float width = (la9Var.getWidth() / 2.0f) + la9Var.getX();
        float height = ((la9Var.getHeight() / 2.0f) + (la9Var.getY() + la9Var.getPaddingTop())) - bm.M(3.0f);
        RectF rectF = bm.P;
        rectF.set(width - bm.M(16.0f), height - bm.M(16.0f), width + bm.M(16.0f), height + bm.M(16.0f));
        this.a0.g(rectF);
    }
}
