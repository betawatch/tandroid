// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class s0 extends ReplacementSpan {
    public static final /* synthetic */ int d = 0;
    public final /* synthetic */ byte a = 0;
    public final Paint b = new Paint(1);
    public final y2c c;

    public s0() {
        y2c y2cVar = new y2c("x50", 13.0f, cm.q1("fonts/num.otf"));
        this.c = y2cVar;
        y2cVar.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Paint paint2 = this.b;
        y2c y2cVar = this.c;
        switch (b) {
            case 0:
                float f2 = (i3 + i5) / 2.0f;
                RectF rectF = cm.P;
                rectF.set(f, f2 - cm.M(7.66f), y2cVar.c + f + cm.M(6.66f), cm.M(7.66f) + f2);
                canvas.saveLayerAlpha(rectF, v18.d4, 31);
                paint2.setColor(paint.getColor());
                canvas.drawRoundRect(rectF, cm.M(5.0f), cm.M(5.0f), paint2);
                this.c.c(f + cm.M(3.33f), f2, 1.0f, -1, canvas);
                canvas.restore();
                break;
            default:
                float O = cm.O(14.66f);
                float f3 = (i3 + i5) / 2.0f;
                RectF rectF2 = cm.P;
                float f4 = O / 2.0f;
                rectF2.set(f, f3 - f4, ((int) (y2cVar.c + cm.M(10.0f))) + f, f4 + f3);
                int i6 = j6c.t6;
                paint2.setColor(j6c.p1(0.15f, j6c.v0(null, i6, false)));
                canvas.drawRoundRect(rectF2, cm.M(4.0f), cm.M(4.0f), paint2);
                this.c.c(f + cm.M(5.0f), f3, Utilities.i((paint.getAlpha() << 1) / 255.0f, 1.0f, 0.0f), j6c.v0(null, i6, false), canvas);
                break;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        float f;
        int M;
        switch (this.a) {
            case 0:
                f = this.c.c;
                M = cm.M(6.66f);
                break;
            default:
                f = this.c.c;
                M = cm.M(10.0f);
                break;
        }
        return (int) (f + M);
    }

    public s0(int i) {
        this.c = new y2c(on6.G(i, "BusinessRepliesMore", new Object[0]), 9.33f, cm.o());
    }
}
