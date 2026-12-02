// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class jh4 extends ReplacementSpan {
    public final TextPaint a;
    public final Paint b;
    public StaticLayout c;
    public float d;
    public float e;
    public int f;
    public final int h;
    public boolean n;
    public int r;
    public atb s;
    public String w;

    public jh4(int i) {
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        Paint paint = new Paint(1);
        this.b = paint;
        this.w = "NEW";
        this.h = i;
        textPaint.setTypeface(gl.o());
        paint.setStyle(Paint.Style.FILL);
        textPaint.setTextSize(gl.M(i < 0 ? 12.0f : i));
    }

    public final void a() {
        if (this.c == null) {
            StaticLayout staticLayout = new StaticLayout(this.w, this.a, gl.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.c = staticLayout;
            this.d = staticLayout.getLineWidth(0);
            this.e = this.c.getHeight();
        }
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        a();
        if (this.n) {
            this.f = etb.v0(this.r, this.s);
        }
        int i6 = this.f;
        if (i6 == 0) {
            i6 = paint.getColor();
        }
        Paint paint2 = this.b;
        paint2.setColor(i6);
        int i7 = gl.B(i6) > 0.721f ? -16777216 : -1;
        TextPaint textPaint = this.a;
        textPaint.setColor(i7);
        paint2.setAlpha((int) (paint2.getAlpha() * 1.0f));
        textPaint.setAlpha((int) (textPaint.getAlpha() * 1.0f));
        float M = f + gl.M(2.0f);
        float M2 = (i4 - this.e) + gl.M(1.0f);
        RectF rectF = gl.P;
        rectF.set(M, M2, this.d + M, this.e + M2);
        float M3 = gl.M(4.4f);
        rectF.inset(gl.M(-4.0f), gl.M(this.h == 8 ? -3.66f : -2.33f));
        canvas.drawRoundRect(rectF, M3, M3, paint2);
        canvas.save();
        canvas.translate(M, M2);
        this.c.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        a();
        return (int) (gl.M(10.0f) + this.d);
    }

    public jh4() {
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        Paint paint = new Paint(1);
        this.b = paint;
        this.w = "NEW";
        textPaint.setTypeface(gl.o());
        paint.setStyle(Paint.Style.FILL);
        textPaint.setTextSize(gl.M(10.0f));
    }
}
