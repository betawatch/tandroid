// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ui4 extends ReplacementSpan {
    public final nvb a;
    public final Paint b;
    public final int c;
    public final hsb d;

    public ui4(String str, int i, nvb nvbVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.a = nvbVar;
        this.c = i;
        this.d = new hsb(str, 9.33f, ul.o());
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int w0 = svb.w0(this.c, this.a);
        int r1 = svb.r1(0.15f, w0);
        Paint paint2 = this.b;
        paint2.setColor(r1);
        float f2 = (i5 + i3) / 2.0f;
        float M = ul.M(14.66f);
        RectF rectF = ul.P;
        float f3 = M / 2.0f;
        rectF.set(f, f2 - f3, this.d.j() + f + ul.M(9.33f), f3 + f2);
        canvas.drawRoundRect(rectF, ul.M(4.0f), ul.M(4.0f), paint2);
        this.d.c(f + ul.M(4.66f), f2, 1.0f, w0, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.d.j() + ul.M(9.33f));
    }
}
