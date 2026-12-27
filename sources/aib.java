// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class aib extends ReplacementSpan {
    public final Paint a;
    public final eod b;
    public final /* synthetic */ int c;

    public aib(int i, String str) {
        this.c = i;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(ord.q1(0.1f, i));
        this.b = new eod(str, 13.0f, an.o());
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        RectF rectF = an.P;
        rectF.set(f, (r12 - an.M(20.0f)) / 2.0f, an.M(12.0f) + f + this.b.c, (an.M(20.0f) + r12) / 2.0f);
        canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), this.a);
        int i6 = this.c;
        this.b.c(f + an.M(6.0f), (i3 + i5) / 2.0f, 1.0f, i6, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (an.M(12.0f) + this.b.c);
    }
}
