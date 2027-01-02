// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e45 extends e61 {
    public final RectF p0;
    public boolean q0;
    public float r0;
    public final af1 s0;

    public e45(Context context, ave aveVar) {
        super(aveVar, context, true);
        this.p0 = new RectF();
        af1 af1Var = new af1();
        this.s0 = af1Var;
        af1Var.n = 1.2f;
        af1Var.k = false;
        af1Var.m = 4.0f;
    }

    @Override // e61, android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z = this.q0;
        float f = this.r0;
        if (z) {
            float f2 = f + 0.016f;
            this.r0 = f2;
            if (f2 > 3.0f) {
                this.q0 = false;
            }
        } else {
            float f3 = f - 0.016f;
            this.r0 = f3;
            if (f3 < 1.0f) {
                this.q0 = true;
            }
        }
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = this.p0;
        rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        kn8.d().f((-getMeasuredWidth()) * 0.1f * this.r0, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, pm.M(8.0f), pm.M(8.0f), kn8.d().e());
        int measuredWidth2 = getMeasuredWidth();
        af1 af1Var = this.s0;
        af1Var.f = measuredWidth2;
        af1Var.a(pm.M(8.0f), canvas, rectF, null);
        super.onDraw(canvas);
        invalidate();
    }
}
