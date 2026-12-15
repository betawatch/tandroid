// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class t0 extends ReplacementSpan {
    public static final /* synthetic */ int d = 0;
    public final /* synthetic */ byte a = 0;
    public final Paint b = new Paint(1);
    public final tub c;

    public t0() {
        tub tubVar = new tub("x50", 13.0f, bm.q1("fonts/num.otf"));
        this.c = tubVar;
        tubVar.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Paint paint2 = this.b;
        tub tubVar = this.c;
        switch (b) {
            case 0:
                float f2 = (i3 + i5) / 2.0f;
                RectF rectF = bm.P;
                rectF.set(f, f2 - bm.M(7.66f), tubVar.c + f + bm.M(6.66f), bm.M(7.66f) + f2);
                canvas.saveLayerAlpha(rectF, rv7.d4, 31);
                paint2.setColor(paint.getColor());
                canvas.drawRoundRect(rectF, bm.M(5.0f), bm.M(5.0f), paint2);
                this.c.c(f + bm.M(3.33f), f2, 1.0f, -1, canvas);
                canvas.restore();
                break;
            default:
                float O = bm.O(14.66f);
                float f3 = (i3 + i5) / 2.0f;
                RectF rectF2 = bm.P;
                float f4 = O / 2.0f;
                rectF2.set(f, f3 - f4, ((int) (tubVar.c + bm.M(10.0f))) + f, f4 + f3);
                int i6 = cyb.t6;
                paint2.setColor(cyb.p1(0.15f, cyb.v0(null, i6, false)));
                canvas.drawRoundRect(rectF2, bm.M(4.0f), bm.M(4.0f), paint2);
                this.c.c(f + bm.M(5.0f), f3, Utilities.i((paint.getAlpha() << 1) / 255.0f, 1.0f, 0.0f), cyb.v0(null, i6, false), canvas);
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
                M = bm.M(6.66f);
                break;
            default:
                f = this.c.c;
                M = bm.M(10.0f);
                break;
        }
        return (int) (f + M);
    }

    public t0(int i) {
        this.c = new tub(hi6.G(i, "BusinessRepliesMore", new Object[0]), 9.33f, bm.o());
    }
}
