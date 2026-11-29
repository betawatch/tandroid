// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class m1b extends ReplacementSpan {
    public final Paint a;
    public final qnb b;
    public final /* synthetic */ int c;

    public m1b(int i, String str) {
        this.c = i;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(brb.p1(0.1f, i));
        this.b = new qnb(str, 13.0f, hm.o());
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        RectF rectF = hm.P;
        rectF.set(f, (r12 - hm.L(20.0f)) / 2.0f, hm.L(12.0f) + f + this.b.c, (hm.L(20.0f) + r12) / 2.0f);
        canvas.drawRoundRect(rectF, hm.L(4.0f), hm.L(4.0f), this.a);
        int i6 = this.c;
        this.b.c(f + hm.L(6.0f), (i3 + i5) / 2.0f, 1.0f, i6, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (hm.L(12.0f) + this.b.c);
    }
}
