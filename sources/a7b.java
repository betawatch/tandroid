// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class a7b extends ReplacementSpan {
    public final Paint a;
    public final dtb b;
    public final /* synthetic */ int c;

    public a7b(int i, String str) {
        this.c = i;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(nwb.r1(0.1f, i));
        this.b = new dtb(str, 13.0f, bm.o());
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
