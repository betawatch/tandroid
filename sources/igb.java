// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class igb extends ReplacementSpan {
    public final Paint a;
    public final y2c b;
    public final /* synthetic */ int c;

    public igb(int i, String str) {
        this.c = i;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(j6c.p1(0.1f, i));
        this.b = new y2c(str, 13.0f, cm.o());
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        RectF rectF = cm.P;
        rectF.set(f, (r12 - cm.M(20.0f)) / 2.0f, cm.M(12.0f) + f + this.b.c, (cm.M(20.0f) + r12) / 2.0f);
        canvas.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), this.a);
        int i6 = this.c;
        this.b.c(f + cm.M(6.0f), (i3 + i5) / 2.0f, 1.0f, i6, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (cm.M(12.0f) + this.b.c);
    }
}
