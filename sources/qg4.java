// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qg4 extends ReplacementSpan {
    public final wqb a;
    public final Paint b;
    public final int c;
    public final qnb d;

    public qg4(String str, int i, wqb wqbVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.a = wqbVar;
        this.c = i;
        this.d = new qnb(str, 9.33f, hm.o());
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int v0 = brb.v0(this.c, this.a);
        int p1 = brb.p1(0.15f, v0);
        Paint paint2 = this.b;
        paint2.setColor(p1);
        float f2 = (i5 + i3) / 2.0f;
        float L = hm.L(14.66f);
        RectF rectF = hm.P;
        float f3 = L / 2.0f;
        rectF.set(f, f2 - f3, this.d.j() + f + hm.L(9.33f), f3 + f2);
        canvas.drawRoundRect(rectF, hm.L(4.0f), hm.L(4.0f), paint2);
        this.d.c(f + hm.L(4.66f), f2, 1.0f, v0, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.d.j() + hm.L(9.33f));
    }
}
