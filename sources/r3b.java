// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class r3b extends ReplacementSpan {
    public final Paint a;
    public final upb b;
    public final /* synthetic */ int c;

    public r3b(int i, String str) {
        this.c = i;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(etb.p1(0.1f, i));
        this.b = new upb(str, 13.0f, gl.o());
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        RectF rectF = gl.P;
        rectF.set(f, (r12 - gl.M(20.0f)) / 2.0f, gl.M(12.0f) + f + this.b.c, (gl.M(20.0f) + r12) / 2.0f);
        canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), this.a);
        int i6 = this.c;
        this.b.c(f + gl.M(6.0f), (i3 + i5) / 2.0f, 1.0f, i6, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (gl.M(12.0f) + this.b.c);
    }
}
