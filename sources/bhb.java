// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class bhb extends ReplacementSpan {
    public final Paint a;
    public final vmd b;
    public final /* synthetic */ int c;

    public bhb(int i, String str) {
        this.c = i;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(fqd.q1(0.1f, i));
        this.b = new vmd(str, 13.0f, an.o());
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        RectF rectF = an.P;
        rectF.set(f, (r12 - an.M(20.0f)) / 2.0f, an.M(12.0f) + f + this.b.c, (an.M(20.0f) + r12) / 2.0f);
        canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), this.a);
        int i6 = this.c;
        this.b.c(f + an.M(6.0f), (i3 + i5) / 2.0f, 1.0f, i6, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (an.M(12.0f) + this.b.c);
    }
}
