// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class l09 extends qqb {
    public final q5b a0;
    public final int b0;
    public final rj8 c0;

    public l09(int i, stb stbVar, Context context) {
        super(context, stbVar);
        this.a0 = new q5b(1, 15);
        this.c0 = new rj8(this, (byte) 19);
        this.b0 = i == 1 ? wtb.Wk : wtb.Dk;
    }

    @Override // qqb, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean e = hc6.e(131072);
        rj8 rj8Var = this.c0;
        if (e) {
            q5b q5bVar = this.a0;
            q5bVar.d();
            q5bVar.a(canvas, wtb.w0(null, this.b0, false));
            zi2.d().a(15, rj8Var);
        } else {
            zi2.d().g(rj8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override // qqb, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zi2.d().g(this.c0);
    }

    @Override // qqb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        o79 o79Var = this.e;
        float width = (o79Var.getWidth() / 2.0f) + o79Var.getX();
        float height = ((o79Var.getHeight() / 2.0f) + (o79Var.getY() + o79Var.getPaddingTop())) - pl.M(3.0f);
        RectF rectF = pl.P;
        rectF.set(width - pl.M(16.0f), height - pl.M(16.0f), width + pl.M(16.0f), height + pl.M(16.0f));
        this.a0.g(rectF);
    }
}
