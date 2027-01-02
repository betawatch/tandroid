// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s0 extends ReplacementSpan {
    public static final /* synthetic */ int d = 0;
    public final /* synthetic */ byte a = 0;
    public final Paint b = new Paint(1);
    public final tre c;

    public s0() {
        tre treVar = new tre("x50", 13.0f, pm.r1("fonts/num.otf"));
        this.c = treVar;
        treVar.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Paint paint2 = this.b;
        tre treVar = this.c;
        switch (b) {
            case 0:
                float f2 = (i3 + i5) / 2.0f;
                RectF rectF = pm.P;
                rectF.set(f, f2 - pm.M(7.66f), treVar.c + f + pm.M(6.66f), pm.M(7.66f) + f2);
                canvas.saveLayerAlpha(rectF, jq7.d4, 31);
                paint2.setColor(paint.getColor());
                canvas.drawRoundRect(rectF, pm.M(5.0f), pm.M(5.0f), paint2);
                this.c.c(f + pm.M(3.33f), f2, 1.0f, -1, canvas);
                canvas.restore();
                break;
            default:
                float O = pm.O(14.66f);
                float f3 = (i3 + i5) / 2.0f;
                RectF rectF2 = pm.P;
                float f4 = O / 2.0f;
                rectF2.set(f, f3 - f4, ((int) (treVar.c + pm.M(10.0f))) + f, f4 + f3);
                int i6 = eve.t6;
                paint2.setColor(eve.q1(0.15f, eve.v0(null, i6, false)));
                canvas.drawRoundRect(rectF2, pm.M(4.0f), pm.M(4.0f), paint2);
                this.c.c(f + pm.M(5.0f), f3, Utilities.i((paint.getAlpha() << 1) / 255.0f, 1.0f, 0.0f), eve.v0(null, i6, false), canvas);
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
                M = pm.M(6.66f);
                break;
            default:
                f = this.c.c;
                M = pm.M(10.0f);
                break;
        }
        return (int) (f + M);
    }

    public s0(int i) {
        this.c = new tre(md6.G(i, "BusinessRepliesMore", new Object[0]), 9.33f, pm.o());
    }
}
