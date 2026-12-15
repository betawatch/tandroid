// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class m8b extends ReplacementSpan {
    public final Paint a;
    public final vub b;
    public final /* synthetic */ int c;

    public m8b(int i, String str) {
        this.c = i;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(eyb.p1(0.1f, i));
        this.b = new vub(str, 13.0f, bm.o());
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        RectF rectF = bm.P;
        rectF.set(f, (r12 - bm.M(20.0f)) / 2.0f, bm.M(12.0f) + f + this.b.c, (bm.M(20.0f) + r12) / 2.0f);
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), this.a);
        int i6 = this.c;
        this.b.c(f + bm.M(6.0f), (i3 + i5) / 2.0f, 1.0f, i6, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (bm.M(12.0f) + this.b.c);
    }
}
