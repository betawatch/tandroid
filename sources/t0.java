// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class t0 extends ReplacementSpan {
    public static final /* synthetic */ int d = 0;
    public final /* synthetic */ byte a = 0;
    public final Paint b = new Paint(1);
    public final mub c;

    public t0() {
        mub mubVar = new mub("x50", 13.0f, bm.q1("fonts/num.otf"));
        this.c = mubVar;
        mubVar.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Paint paint2 = this.b;
        mub mubVar = this.c;
        switch (b) {
            case 0:
                float f2 = (i3 + i5) / 2.0f;
                RectF rectF = bm.P;
                rectF.set(f, f2 - bm.M(7.66f), mubVar.c + f + bm.M(6.66f), bm.M(7.66f) + f2);
                canvas.saveLayerAlpha(rectF, ov7.d4, 31);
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
                rectF2.set(f, f3 - f4, ((int) (mubVar.c + bm.M(10.0f))) + f, f4 + f3);
                int i6 = vxb.t6;
                paint2.setColor(vxb.p1(0.15f, vxb.v0(null, i6, false)));
                canvas.drawRoundRect(rectF2, bm.M(4.0f), bm.M(4.0f), paint2);
                this.c.c(f + bm.M(5.0f), f3, Utilities.i((paint.getAlpha() << 1) / 255.0f, 1.0f, 0.0f), vxb.v0(null, i6, false), canvas);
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
        this.c = new mub(fi6.G(i, "BusinessRepliesMore", new Object[0]), 9.33f, bm.o());
    }
}
