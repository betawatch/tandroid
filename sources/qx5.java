// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class qx5 extends mf0 {
    public final qf1 H;
    public final /* synthetic */ Paint I;
    public final /* synthetic */ r J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx5(r rVar, Context context, Paint paint) {
        super(context);
        this.J = rVar;
        this.I = paint;
        this.H = new qf1();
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
            qf1 qf1Var = this.H;
            qf1Var.f = width;
            qf1Var.a(min, canvas, rectF, null);
            invalidate();
        }
    }
}
