// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class gi4 extends ReplacementSpan {
    public final stb a;
    public final Paint b;
    public final int c;
    public final nqb d;

    public gi4(String str, int i, stb stbVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.a = stbVar;
        this.c = i;
        this.d = new nqb(str, 9.33f, pl.o());
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int v0 = wtb.v0(this.c, this.a);
        int p1 = wtb.p1(0.15f, v0);
        Paint paint2 = this.b;
        paint2.setColor(p1);
        float f2 = (i5 + i3) / 2.0f;
        float M = pl.M(14.66f);
        RectF rectF = pl.P;
        float f3 = M / 2.0f;
        rectF.set(f, f2 - f3, this.d.j() + f + pl.M(9.33f), f3 + f2);
        canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), paint2);
        this.d.c(f + pl.M(4.66f), f2, 1.0f, v0, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.d.j() + pl.M(9.33f));
    }
}
