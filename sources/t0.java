// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class t0 extends ReplacementSpan {
    public static final /* synthetic */ int d = 0;
    public final /* synthetic */ byte a = 0;
    public final Paint b = new Paint(1);
    public final ysb c;

    public t0() {
        ysb ysbVar = new ysb("x50", 13.0f, am.q1("fonts/num.otf"));
        this.c = ysbVar;
        ysbVar.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Paint paint2 = this.b;
        ysb ysbVar = this.c;
        switch (b) {
            case 0:
                float f2 = (i3 + i5) / 2.0f;
                RectF rectF = am.P;
                rectF.set(f, f2 - am.M(7.66f), ysbVar.c + f + am.M(6.66f), am.M(7.66f) + f2);
                canvas.saveLayerAlpha(rectF, ru7.d4, 31);
                paint2.setColor(paint.getColor());
                canvas.drawRoundRect(rectF, am.M(5.0f), am.M(5.0f), paint2);
                this.c.c(f + am.M(3.33f), f2, 1.0f, -1, canvas);
                canvas.restore();
                break;
            default:
                float O = am.O(14.66f);
                float f3 = (i3 + i5) / 2.0f;
                RectF rectF2 = am.P;
                float f4 = O / 2.0f;
                rectF2.set(f, f3 - f4, ((int) (ysbVar.c + am.M(10.0f))) + f, f4 + f3);
                int i6 = jwb.z6;
                paint2.setColor(jwb.r1(0.15f, jwb.x0(null, i6, false)));
                canvas.drawRoundRect(rectF2, am.M(4.0f), am.M(4.0f), paint2);
                this.c.c(f + am.M(5.0f), f3, Utilities.i((paint.getAlpha() << 1) / 255.0f, 1.0f, 0.0f), jwb.x0(null, i6, false), canvas);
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
                M = am.M(6.66f);
                break;
            default:
                f = this.c.c;
                M = am.M(10.0f);
                break;
        }
        return (int) (f + M);
    }

    public t0(int i) {
        this.c = new ysb(jh6.G(i, "BusinessRepliesMore", new Object[0]), 9.33f, am.o());
    }
}
