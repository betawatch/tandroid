// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class s45 extends a61 {
    public final RectF m0;
    public boolean n0;
    public float o0;
    public final gf1 p0;

    public s45(Context context, stb stbVar) {
        super(stbVar, context, true);
        this.m0 = new RectF();
        gf1 gf1Var = new gf1();
        this.p0 = gf1Var;
        gf1Var.n = 1.2f;
        gf1Var.k = false;
        gf1Var.m = 4.0f;
    }

    @Override // a61, android.view.View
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
        hq8.d().f((-getMeasuredWidth()) * 0.1f * this.o0, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, ol.M(8.0f), ol.M(8.0f), hq8.d().e());
        int measuredWidth2 = getMeasuredWidth();
        gf1 gf1Var = this.p0;
        gf1Var.f = measuredWidth2;
        gf1Var.a(ol.M(8.0f), canvas, rectF, null);
        super.onDraw(canvas);
        invalidate();
    }
}
