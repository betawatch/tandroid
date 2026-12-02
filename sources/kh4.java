// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class kh4 extends ReplacementSpan {
    public final atb a;
    public final Paint b;
    public final int c;
    public final upb d;

    public kh4(String str, int i, atb atbVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.a = atbVar;
        this.c = i;
        this.d = new upb(str, 9.33f, gl.o());
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int v0 = etb.v0(this.c, this.a);
        int p1 = etb.p1(0.15f, v0);
        Paint paint2 = this.b;
        paint2.setColor(p1);
        float f2 = (i5 + i3) / 2.0f;
        float M = gl.M(14.66f);
        RectF rectF = gl.P;
        float f3 = M / 2.0f;
        rectF.set(f, f2 - f3, this.d.j() + f + gl.M(9.33f), f3 + f2);
        canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint2);
        this.d.c(f + gl.M(4.66f), f2, 1.0f, v0, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.d.j() + gl.M(9.33f));
    }
}
