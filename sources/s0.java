// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s0 extends ReplacementSpan {
    public static final /* synthetic */ int d = 0;
    public final /* synthetic */ byte a = 0;
    public final Paint b = new Paint(1);
    public final vmd c;

    public s0() {
        vmd vmdVar = new vmd("x50", 13.0f, an.r1("fonts/num.otf"));
        this.c = vmdVar;
        vmdVar.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Paint paint2 = this.b;
        vmd vmdVar = this.c;
        switch (b) {
            case 0:
                float f2 = (i3 + i5) / 2.0f;
                RectF rectF = an.P;
                rectF.set(f, f2 - an.M(7.66f), vmdVar.c + f + an.M(6.66f), an.M(7.66f) + f2);
                canvas.saveLayerAlpha(rectF, q28.d4, 31);
                paint2.setColor(paint.getColor());
                canvas.drawRoundRect(rectF, an.M(5.0f), an.M(5.0f), paint2);
                this.c.c(f + an.M(3.33f), f2, 1.0f, -1, canvas);
                canvas.restore();
                break;
            default:
                float O = an.O(14.66f);
                float f3 = (i3 + i5) / 2.0f;
                RectF rectF2 = an.P;
                float f4 = O / 2.0f;
                rectF2.set(f, f3 - f4, ((int) (vmdVar.c + an.M(10.0f))) + f, f4 + f3);
                int i6 = fqd.t6;
                paint2.setColor(fqd.q1(0.15f, fqd.v0(null, i6, false)));
                canvas.drawRoundRect(rectF2, an.M(4.0f), an.M(4.0f), paint2);
                this.c.c(f + an.M(5.0f), f3, Utilities.i((paint.getAlpha() << 1) / 255.0f, 1.0f, 0.0f), fqd.v0(null, i6, false), canvas);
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
                M = an.M(6.66f);
                break;
            default:
                f = this.c.c;
                M = an.M(10.0f);
                break;
        }
        return (int) (f + M);
    }

    public s0(int i) {
        this.c = new vmd(oo6.G(i, "BusinessRepliesMore", new Object[0]), 9.33f, an.o());
    }
}
