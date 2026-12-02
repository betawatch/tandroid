// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class k4b extends ReplacementSpan {
    public final Paint a;
    public final nqb b;
    public final /* synthetic */ int c;

    public k4b(int i, String str) {
        this.c = i;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(xtb.p1(0.1f, i));
        this.b = new nqb(str, 13.0f, ol.o());
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        RectF rectF = ol.P;
        rectF.set(f, (r12 - ol.M(20.0f)) / 2.0f, ol.M(12.0f) + f + this.b.c, (ol.M(20.0f) + r12) / 2.0f);
        canvas.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), this.a);
        int i6 = this.c;
        this.b.c(f + ol.M(6.0f), (i3 + i5) / 2.0f, 1.0f, i6, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (ol.M(12.0f) + this.b.c);
    }
}
