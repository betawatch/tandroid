// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fo4 extends ReplacementSpan {
    public final h8c a;
    public final Paint b;
    public final int c;
    public final z4c d;

    public fo4(String str, int i, h8c h8cVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.a = h8cVar;
        this.c = i;
        this.d = new z4c(str, 9.33f, cn.o());
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int u0 = l8c.u0(this.c, this.a);
        int q1 = l8c.q1(0.15f, u0);
        Paint paint2 = this.b;
        paint2.setColor(q1);
        float f2 = (i5 + i3) / 2.0f;
        float M = cn.M(14.66f);
        RectF rectF = cn.P;
        float f3 = M / 2.0f;
        rectF.set(f, f2 - f3, this.d.j() + f + cn.M(9.33f), f3 + f2);
        canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), paint2);
        this.d.c(f + cn.M(4.66f), f2, 1.0f, u0, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.d.j() + cn.M(9.33f));
    }
}
