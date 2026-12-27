// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uj8 extends ReplacementSpan {
    public final /* synthetic */ byte a;
    public int b;
    public final Object c;

    public uj8(int i) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.c = paint;
        this.b = i;
        paint.setColor(fqd.q1(0.3f, fqd.v0(null, fqd.Yd, false)));
    }

    public final void a(int i) {
        rj8 rj8Var = (rj8) this.c;
        if (rj8Var != null) {
            rj8Var.a = i / 2.0f;
            rj8Var.d();
            this.b = i;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                rj8 rj8Var = (rj8) obj;
                if (rj8Var != null) {
                    int i6 = (i3 + i5) / 2;
                    int i7 = this.b;
                    rj8Var.setBounds((int) (an.M(3.0f) + f), i6 - this.b, (int) (f + an.M(5.0f) + i7), i6 + i7);
                    rj8Var.draw(canvas);
                    break;
                }
                break;
            default:
                float M = ((i3 + i5) / 2.0f) + an.M(1.33f);
                float M2 = an.M(6.66f);
                RectF rectF = an.P;
                float f2 = M2 / 2.0f;
                rectF.set(f, M - f2, this.b + f, M + f2);
                Paint paint2 = (Paint) obj;
                paint2.setColor(fqd.q1(0.3f, fqd.v0(null, fqd.Yd, false)));
                canvas.drawRoundRect(rectF, f2, f2, paint2);
                break;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return an.M(3.0f) + an.M(3.0f) + this.b;
            default:
                return this.b;
        }
    }

    public uj8(boolean z, int i, int i2) {
        this.a = (byte) 0;
        this.b = an.M(21.0f);
        this.c = z ? rj8.c(i, i2) : rj8.a(i, i2);
    }
}
