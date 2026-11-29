// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class a35 extends c61 {
    public final RectF m0;
    public boolean n0;
    public float o0;
    public final ff1 p0;

    public a35(Context context, wqb wqbVar) {
        super(wqbVar, context, true);
        this.m0 = new RectF();
        ff1 ff1Var = new ff1();
        this.p0 = ff1Var;
        ff1Var.n = 1.2f;
        ff1Var.k = false;
        ff1Var.m = 4.0f;
    }

    @Override // c61, android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z = this.n0;
        float f = this.o0;
        if (z) {
            float f2 = f + 0.016f;
            this.o0 = f2;
            if (f2 > 3.0f) {
                this.n0 = false;
            }
        } else {
            float f3 = f - 0.016f;
            this.o0 = f3;
            if (f3 < 1.0f) {
                this.n0 = true;
            }
        }
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = this.m0;
        rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        nn8.d().f((-getMeasuredWidth()) * 0.1f * this.o0, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, hm.L(8.0f), hm.L(8.0f), nn8.d().e());
        int measuredWidth2 = getMeasuredWidth();
        ff1 ff1Var = this.p0;
        ff1Var.f = measuredWidth2;
        ff1Var.a(hm.L(8.0f), canvas, rectF, null);
        super.onDraw(canvas);
        invalidate();
    }
}
