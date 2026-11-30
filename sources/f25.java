// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f25 extends d51 {
    public final RectF m0;
    public boolean n0;
    public float o0;
    public final he1 p0;

    public f25(Context context, kqb kqbVar) {
        super(kqbVar, context, true);
        this.m0 = new RectF();
        he1 he1Var = new he1();
        this.p0 = he1Var;
        he1Var.n = 1.2f;
        he1Var.k = false;
        he1Var.m = 4.0f;
    }

    @Override // d51, android.view.View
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
        en8.d().f((-getMeasuredWidth()) * 0.1f * this.o0, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, gl.M(8.0f), gl.M(8.0f), en8.d().e());
        int measuredWidth2 = getMeasuredWidth();
        he1 he1Var = this.p0;
        he1Var.f = measuredWidth2;
        he1Var.a(gl.M(8.0f), canvas, rectF, null);
        super.onDraw(canvas);
        invalidate();
    }
}
