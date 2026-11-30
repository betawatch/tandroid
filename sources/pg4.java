// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pg4 extends ReplacementSpan {
    public final trb a;
    public final Paint b;
    public final int c;
    public final mob d;

    public pg4(String str, int i, trb trbVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.a = trbVar;
        this.c = i;
        this.d = new mob(str, 9.33f, hl.o());
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int v0 = xrb.v0(this.c, this.a);
        int p1 = xrb.p1(0.15f, v0);
        Paint paint2 = this.b;
        paint2.setColor(p1);
        float f2 = (i5 + i3) / 2.0f;
        float M = hl.M(14.66f);
        RectF rectF = hl.P;
        float f3 = M / 2.0f;
        rectF.set(f, f2 - f3, this.d.j() + f + hl.M(9.33f), f3 + f2);
        canvas.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint2);
        this.d.c(f + hl.M(4.66f), f2, 1.0f, v0, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.d.j() + hl.M(9.33f));
    }
}
