// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class m68 extends ReplacementSpan {
    public final /* synthetic */ byte a;
    public int b;
    public final Object c;

    public m68(int i) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.c = paint;
        this.b = i;
        paint.setColor(brb.p1(0.3f, brb.w0(null, brb.ee, false)));
    }

    public final void a(int i) {
        j68 j68Var = (j68) this.c;
        if (j68Var != null) {
            j68Var.a = i / 2.0f;
            j68Var.d();
            this.b = i;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                j68 j68Var = (j68) obj;
                if (j68Var != null) {
                    int i6 = (i3 + i5) / 2;
                    int i7 = this.b;
                    j68Var.setBounds((int) (hm.L(3.0f) + f), i6 - this.b, (int) (f + hm.L(5.0f) + i7), i6 + i7);
                    j68Var.draw(canvas);
                    break;
                }
                break;
            default:
                float L = ((i3 + i5) / 2.0f) + hm.L(1.33f);
                float L2 = hm.L(6.66f);
                RectF rectF = hm.P;
                float f2 = L2 / 2.0f;
                rectF.set(f, L - f2, this.b + f, L + f2);
                Paint paint2 = (Paint) obj;
                paint2.setColor(brb.p1(0.3f, brb.w0(null, brb.ee, false)));
                canvas.drawRoundRect(rectF, f2, f2, paint2);
                break;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return hm.L(3.0f) + hm.L(3.0f) + this.b;
            default:
                return this.b;
        }
    }

    public m68(boolean z, int i, int i2) {
        this.a = (byte) 0;
        this.b = hm.L(21.0f);
        this.c = z ? j68.c(i, i2) : j68.a(i, i2);
    }
}
