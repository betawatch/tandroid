// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class je8 extends ReplacementSpan {
    public final /* synthetic */ byte a;
    public int b;
    public final Object c;

    public je8(int i) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.c = paint;
        this.b = i;
        paint.setColor(yle.q1(0.3f, yle.v0(null, yle.Yd, false)));
    }

    public final void a(int i) {
        ge8 ge8Var = (ge8) this.c;
        if (ge8Var != null) {
            ge8Var.a = i / 2.0f;
            ge8Var.d();
            this.b = i;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ge8 ge8Var = (ge8) obj;
                if (ge8Var != null) {
                    int i6 = (i3 + i5) / 2;
                    int i7 = this.b;
                    ge8Var.setBounds((int) (nm.M(3.0f) + f), i6 - this.b, (int) (f + nm.M(5.0f) + i7), i6 + i7);
                    ge8Var.draw(canvas);
                    break;
                }
                break;
            default:
                float M = ((i3 + i5) / 2.0f) + nm.M(1.33f);
                float M2 = nm.M(6.66f);
                RectF rectF = nm.P;
                float f2 = M2 / 2.0f;
                rectF.set(f, M - f2, this.b + f, M + f2);
                Paint paint2 = (Paint) obj;
                paint2.setColor(yle.q1(0.3f, yle.v0(null, yle.Yd, false)));
                canvas.drawRoundRect(rectF, f2, f2, paint2);
                break;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return nm.M(3.0f) + nm.M(3.0f) + this.b;
            default:
                return this.b;
        }
    }

    public je8(boolean z, int i, int i2) {
        this.a = (byte) 0;
        this.b = nm.M(21.0f);
        this.c = z ? ge8.c(i, i2) : ge8.a(i, i2);
    }
}
