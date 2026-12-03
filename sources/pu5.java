// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class pu5 extends bf0 {
    public final hf1 H;
    public final /* synthetic */ Paint I;
    public final /* synthetic */ r J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu5(r rVar, Context context, Paint paint) {
        super(context);
        this.J = rVar;
        this.I = paint;
        this.H = new hf1();
    }

    @Override // bf0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.J.o0) {
            float min = Math.min(getWidth(), getHeight()) * 0.5f;
            RectF rectF = pl.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawRoundRect(rectF, min, min, this.I);
            rectF.inset(pl.M(1.0f), pl.M(1.0f));
            int width = getWidth();
            hf1 hf1Var = this.H;
            hf1Var.f = width;
            hf1Var.a(min, canvas, rectF, null);
            invalidate();
        }
    }
}
