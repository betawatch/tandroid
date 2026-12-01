// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sz8 extends vpb {
    public final w4b a0;
    public final int b0;
    public final dl8 c0;

    public sz8(int i, ysb ysbVar, Context context) {
        super(context, ysbVar);
        this.a0 = new w4b(1, 15);
        this.c0 = new dl8(this, (byte) 17);
        this.b0 = i == 1 ? ctb.Wk : ctb.Dk;
    }

    @Override // vpb, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean e = mb6.e(131072);
        dl8 dl8Var = this.c0;
        if (e) {
            w4b w4bVar = this.a0;
            w4bVar.d();
            w4bVar.a(canvas, ctb.w0(null, this.b0, false));
            li2.d().a(15, dl8Var);
        } else {
            li2.d().g(dl8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override // vpb, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        li2.d().g(this.c0);
    }

    @Override // vpb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        u69 u69Var = this.e;
        float width = (u69Var.getWidth() / 2.0f) + u69Var.getX();
        float height = ((u69Var.getHeight() / 2.0f) + (u69Var.getY() + u69Var.getPaddingTop())) - gl.M(3.0f);
        RectF rectF = gl.P;
        rectF.set(width - gl.M(16.0f), height - gl.M(16.0f), width + gl.M(16.0f), height + gl.M(16.0f));
        this.a0.g(rectF);
    }
}
