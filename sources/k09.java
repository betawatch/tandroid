// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class k09 extends qqb {
    public final q5b a0;
    public final int b0;
    public final rj8 c0;

    public k09(int i, stb stbVar, Context context) {
        super(context, stbVar);
        this.a0 = new q5b(1, 15);
        this.c0 = new rj8(this, (byte) 18);
        this.b0 = i == 1 ? xtb.Wk : xtb.Dk;
    }

    @Override // qqb, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean e = gc6.e(131072);
        rj8 rj8Var = this.c0;
        if (e) {
            q5b q5bVar = this.a0;
            q5bVar.d();
            q5bVar.a(canvas, xtb.w0(null, this.b0, false));
            yi2.d().a(15, rj8Var);
        } else {
            yi2.d().g(rj8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override // qqb, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yi2.d().g(this.c0);
    }

    @Override // qqb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        o79 o79Var = this.e;
        float width = (o79Var.getWidth() / 2.0f) + o79Var.getX();
        float height = ((o79Var.getHeight() / 2.0f) + (o79Var.getY() + o79Var.getPaddingTop())) - ol.M(3.0f);
        RectF rectF = ol.P;
        rectF.set(width - ol.M(16.0f), height - ol.M(16.0f), width + ol.M(16.0f), height + ol.M(16.0f));
        this.a0.g(rectF);
    }
}
