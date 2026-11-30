// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jg4 extends ReplacementSpan {
    public final kqb a;
    public final Paint b;
    public final int c;
    public final enb d;

    public jg4(String str, int i, kqb kqbVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.a = kqbVar;
        this.c = i;
        this.d = new enb(str, 9.33f, gl.o());
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int v0 = pqb.v0(this.c, this.a);
        int p1 = pqb.p1(0.15f, v0);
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
