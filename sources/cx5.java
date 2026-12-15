// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cx5 extends mf0 {
    public final tf1 H;
    public final /* synthetic */ Paint I;
    public final /* synthetic */ r J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx5(r rVar, Context context, Paint paint) {
        super(context);
        this.J = rVar;
        this.I = paint;
        this.H = new tf1();
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.J.o0) {
            float min = Math.min(getWidth(), getHeight()) * 0.5f;
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawRoundRect(rectF, min, min, this.I);
            rectF.inset(bm.M(1.0f), bm.M(1.0f));
            int width = getWidth();
            tf1 tf1Var = this.H;
            tf1Var.f = width;
            tf1Var.a(min, canvas, rectF, null);
            invalidate();
        }
    }
}
