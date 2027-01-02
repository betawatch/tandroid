// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eg4 extends ReplacementSpan {
    public final ave a;
    public final Paint b;
    public final int c;
    public final tre d;

    public eg4(String str, int i, ave aveVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.a = aveVar;
        this.c = i;
        this.d = new tre(str, 9.33f, pm.o());
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int u0 = eve.u0(this.c, this.a);
        int q1 = eve.q1(0.15f, u0);
        Paint paint2 = this.b;
        paint2.setColor(q1);
        float f2 = (i5 + i3) / 2.0f;
        float M = pm.M(14.66f);
        RectF rectF = pm.P;
        float f3 = M / 2.0f;
        rectF.set(f, f2 - f3, this.d.j() + f + pm.M(9.33f), f3 + f2);
        canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint2);
        this.d.c(f + pm.M(4.66f), f2, 1.0f, u0, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.d.j() + pm.M(9.33f));
    }
}
