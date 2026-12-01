// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class tt5 extends ne0 {
    public final te1 H;
    public final /* synthetic */ Paint I;
    public final /* synthetic */ r J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt5(r rVar, Context context, Paint paint) {
        super(context);
        this.J = rVar;
        this.I = paint;
        this.H = new te1();
    }

    @Override // ne0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.J.o0) {
            float min = Math.min(getWidth(), getHeight()) * 0.5f;
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawRoundRect(rectF, min, min, this.I);
            rectF.inset(gl.M(1.0f), gl.M(1.0f));
            int width = getWidth();
            te1 te1Var = this.H;
            te1Var.f = width;
            te1Var.a(min, canvas, rectF, null);
            invalidate();
        }
    }
}
