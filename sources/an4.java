// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class an4 extends ReplacementSpan {
    public final f6c a;
    public final Paint b;
    public final int c;
    public final y2c d;

    public an4(String str, int i, f6c f6cVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.a = f6cVar;
        this.c = i;
        this.d = new y2c(str, 9.33f, cm.o());
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int u0 = j6c.u0(this.c, this.a);
        int p1 = j6c.p1(0.15f, u0);
        Paint paint2 = this.b;
        paint2.setColor(p1);
        float f2 = (i5 + i3) / 2.0f;
        float M = cm.M(14.66f);
        RectF rectF = cm.P;
        float f3 = M / 2.0f;
        rectF.set(f, f2 - f3, this.d.j() + f + cm.M(9.33f), f3 + f2);
        canvas.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint2);
        this.d.c(f + cm.M(4.66f), f2, 1.0f, u0, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.d.j() + cm.M(9.33f));
    }
}
