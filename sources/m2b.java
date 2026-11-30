// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class m2b extends ReplacementSpan {
    public final Paint a;
    public final mob b;
    public final /* synthetic */ int c;

    public m2b(int i, String str) {
        this.c = i;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(xrb.p1(0.1f, i));
        this.b = new mob(str, 13.0f, hl.o());
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        RectF rectF = hl.P;
        rectF.set(f, (r12 - hl.M(20.0f)) / 2.0f, hl.M(12.0f) + f + this.b.c, (hl.M(20.0f) + r12) / 2.0f);
        canvas.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), this.a);
        int i6 = this.c;
        this.b.c(f + hl.M(6.0f), (i3 + i5) / 2.0f, 1.0f, i6, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (hl.M(12.0f) + this.b.c);
    }
}
