// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ej2 extends ReplacementSpan {
    public final /* synthetic */ byte a;
    public final Object b;

    public ej2(db9 db9Var) {
        this.a = (byte) 0;
        this.b = db9Var;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        switch (this.a) {
            case 0:
                Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                int i6 = ((fontMetricsInt.ascent + fontMetricsInt.descent) / 2) + i4;
                db9 db9Var = (db9) this.b;
                int i7 = (int) f;
                db9Var.setBounds(i7, i6 - bm.M(12.0f), bm.M(24.0f) + i7, bm.M(12.0f) + i6);
                db9Var.setAlpha(paint.getAlpha());
                db9Var.draw(canvas);
                break;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (fontMetricsInt != null) {
                    Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                    int i3 = fontMetricsInt2.ascent;
                    int i4 = (fontMetricsInt2.descent + i3) / 2;
                    int z = o40.z(12.0f, i4, i3);
                    fontMetricsInt.top = z;
                    fontMetricsInt.ascent = z;
                    int e = d37.e(12.0f, i4, fontMetricsInt2.descent);
                    fontMetricsInt.bottom = e;
                    fontMetricsInt.descent = e;
                }
                return bm.M(32.0f);
            case 1:
                return ((v97) obj).y;
            case 2:
                return (int) ((bp7) obj).e2;
            case 3:
                return ((ny3) obj).getSize(paint, charSequence, i, i2, fontMetricsInt);
            default:
                return (int) ((ylc) obj).j2;
        }
    }

    public /* synthetic */ ej2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }

    private final void b(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }

    private final void c(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }

    private final void d(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }
}
