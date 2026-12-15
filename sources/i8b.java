// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class i8b extends ReplacementSpan {
    public final Paint a;
    public final mub b;
    public final /* synthetic */ int c;

    public i8b(int i, String str) {
        this.c = i;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(vxb.p1(0.1f, i));
        this.b = new mub(str, 13.0f, bm.o());
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        RectF rectF = bm.P;
        rectF.set(f, (r12 - bm.M(20.0f)) / 2.0f, bm.M(12.0f) + f + this.b.c, (bm.M(20.0f) + r12) / 2.0f);
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), this.a);
        int i6 = this.c;
        this.b.c(f + bm.M(6.0f), (i3 + i5) / 2.0f, 1.0f, i6, canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (bm.M(12.0f) + this.b.c);
    }
}
