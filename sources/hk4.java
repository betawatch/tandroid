// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hk4 extends ReplacementSpan {
    public final ule a;
    public final Paint b;
    public final int c;
    public final mie d;

    public hk4(String str, int i, ule uleVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.a = uleVar;
        this.c = i;
        this.d = new mie(str, 9.33f, nm.o());
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int u0 = yle.u0(this.c, this.a);
        int q1 = yle.q1(0.15f, u0);
        Paint paint2 = this.b;
        paint2.setColor(q1);
        float f2 = (i5 + i3) / 2.0f;
        float M = nm.M(14.66f);
        RectF rectF = nm.P;
        float f3 = M / 2.0f;
        rectF.set(f, f2 - f3, this.d.j() + f + nm.M(9.33f), f3 + f2);
        canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint2);
        this.d.c(f + nm.M(4.66f), f2, 1.0f, u0, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.d.j() + nm.M(9.33f));
    }
}
