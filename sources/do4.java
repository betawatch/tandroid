// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class do4 extends ReplacementSpan {
    public final z6c a;
    public final Paint b;
    public final int c;
    public final t3c d;

    public do4(String str, int i, z6c z6cVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.a = z6cVar;
        this.c = i;
        this.d = new t3c(str, 9.33f, cn.o());
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int u0 = d7c.u0(this.c, this.a);
        int q1 = d7c.q1(0.15f, u0);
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
