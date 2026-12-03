// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fi4 extends ReplacementSpan {
    public final rtb a;
    public final Paint b;
    public final int c;
    public final mqb d;

    public fi4(String str, int i, rtb rtbVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.a = rtbVar;
        this.c = i;
        this.d = new mqb(str, 9.33f, ol.o());
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int v0 = wtb.v0(this.c, this.a);
        int p1 = wtb.p1(0.15f, v0);
        Paint paint2 = this.b;
        paint2.setColor(p1);
        float f2 = (i5 + i3) / 2.0f;
        float M = ol.M(14.66f);
        RectF rectF = ol.P;
        float f3 = M / 2.0f;
        rectF.set(f, f2 - f3, this.d.j() + f + ol.M(9.33f), f3 + f2);
        canvas.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint2);
        this.d.c(f + ol.M(4.66f), f2, 1.0f, v0, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.d.j() + ol.M(9.33f));
    }
}
