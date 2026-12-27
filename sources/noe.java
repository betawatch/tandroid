// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class noe extends ReplacementSpan {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public noe(View[] viewArr) {
        this.a = (byte) 0;
        this.b = new c93(0.33d, 0.0d, 0.67d, 1.0d);
        this.c = viewArr;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                c93 c93Var = (c93) obj;
                canvas.save();
                canvas.translate(f + an.M(4.0f), i4 / 2.0f);
                long uptimeMillis = (SystemClock.uptimeMillis() % 250) + 500;
                for (int i6 = 0; i6 < 3; i6++) {
                    float min = Math.min(1.0f, (((i6 * 250) + uptimeMillis) % 750) / 667.0f);
                    canvas.drawCircle(an.O((c93Var.getInterpolation(min) * 16.0f) + 1.667f), an.M(3.0f), an.O((min <= 0.425f ? c93Var.getInterpolation(min / 0.425f) : 1.0f - c93Var.getInterpolation((min - 0.425f) / 0.575f)) * 2.0f), paint);
                }
                canvas.restore();
                for (View view : (View[]) obj2) {
                    view.invalidate();
                }
                break;
            default:
                Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                float x = jl4.x(fontMetrics.ascent, fontMetrics.descent, 2.0f, i4);
                float M = f + an.M(8.0f);
                Paint paint2 = (Paint) obj2;
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setStrokeWidth(an.M(1.1f));
                paint2.setColor(paint.getColor());
                canvas.drawCircle(M, x, an.M(7.5f), paint2);
                TextPaint textPaint = (TextPaint) obj;
                textPaint.setColor(paint.getColor());
                textPaint.setTextSize(an.M(10.5f));
                textPaint.setTextAlign(Paint.Align.CENTER);
                Paint.FontMetrics fontMetrics2 = textPaint.getFontMetrics();
                canvas.drawText(charSequence, i, i2, M, rw2.B(fontMetrics2.ascent, fontMetrics2.descent, 2.0f, x), textPaint);
                break;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return an.M(20.0f);
            default:
                return an.M(18.0f);
        }
    }

    public noe() {
        this.a = (byte) 1;
        this.b = new TextPaint(1);
        this.c = new Paint(1);
    }
}
