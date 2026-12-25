// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s0 extends ReplacementSpan {
    public static final /* synthetic */ int d = 0;
    public final /* synthetic */ byte a = 0;
    public final Paint b = new Paint(1);
    public final t3c c;

    public s0() {
        t3c t3cVar = new t3c("x50", 13.0f, cn.r1("fonts/num.otf"));
        this.c = t3cVar;
        t3cVar.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Paint paint2 = this.b;
        t3c t3cVar = this.c;
        switch (b) {
            case 0:
                float f2 = (i3 + i5) / 2.0f;
                RectF rectF = cn.P;
                rectF.set(f, f2 - cn.M(7.66f), t3cVar.c + f + cn.M(6.66f), cn.M(7.66f) + f2);
                canvas.saveLayerAlpha(rectF, v28.d4, 31);
                paint2.setColor(paint.getColor());
                canvas.drawRoundRect(rectF, cn.M(5.0f), cn.M(5.0f), paint2);
                this.c.c(f + cn.M(3.33f), f2, 1.0f, -1, canvas);
                canvas.restore();
                break;
            default:
                float O = cn.O(14.66f);
                float f3 = (i3 + i5) / 2.0f;
                RectF rectF2 = cn.P;
                float f4 = O / 2.0f;
                rectF2.set(f, f3 - f4, ((int) (t3cVar.c + cn.M(10.0f))) + f, f4 + f3);
                int i6 = d7c.t6;
                paint2.setColor(d7c.q1(0.15f, d7c.v0(null, i6, false)));
                canvas.drawRoundRect(rectF2, cn.M(4.0f), cn.M(4.0f), paint2);
                this.c.c(f + cn.M(5.0f), f3, Utilities.i((paint.getAlpha() << 1) / 255.0f, 1.0f, 0.0f), d7c.v0(null, i6, false), canvas);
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
                M = cn.M(6.66f);
                break;
            default:
                f = this.c.c;
                M = cn.M(10.0f);
                break;
        }
        return (int) (f + M);
    }

    public s0(int i) {
        this.c = new t3c(uo6.G(i, "BusinessRepliesMore", new Object[0]), 9.33f, cn.o());
    }
}
