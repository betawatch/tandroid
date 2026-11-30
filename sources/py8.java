// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class py8 extends pob {
    public final s3b a0;
    public final int b0;
    public final hk8 c0;

    public py8(int i, trb trbVar, Context context) {
        super(context, trbVar);
        this.a0 = new s3b(1, 15);
        this.c0 = new hk8(this, (byte) 15);
        this.b0 = i == 1 ? xrb.Wk : xrb.Dk;
    }

    @Override // pob, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean e = oa6.e(131072);
        hk8 hk8Var = this.c0;
        if (e) {
            s3b s3bVar = this.a0;
            s3bVar.d();
            s3bVar.a(canvas, xrb.w0(null, this.b0, false));
            sh2.d().a(15, hk8Var);
        } else {
            sh2.d().g(hk8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override // pob, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sh2.d().g(this.c0);
    }

    @Override // pob, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        s59 s59Var = this.e;
        float width = (s59Var.getWidth() / 2.0f) + s59Var.getX();
        float height = ((s59Var.getHeight() / 2.0f) + (s59Var.getY() + s59Var.getPaddingTop())) - hl.M(3.0f);
        RectF rectF = hl.P;
        rectF.set(width - hl.M(16.0f), height - hl.M(16.0f), width + hl.M(16.0f), height + hl.M(16.0f));
        this.a0.g(rectF);
    }
}
