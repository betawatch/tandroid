// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class d87 extends j64 {
    public final Paint n;
    private Path r;

    public d87(e87 e87Var, Context context) {
        super(e87Var, context);
        Paint paint = new Paint(1);
        this.n = paint;
        this.r = new Path();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    @Override // j64
    public final int a(float f, float f2) {
        float M = pl.M(1.0f);
        float M2 = pl.M(19.5f);
        float f3 = M + M2;
        float f4 = f3 * 2.0f;
        float measuredWidth = getMeasuredWidth() - f4;
        float measuredHeight = getMeasuredHeight() - f4;
        float f5 = (measuredHeight / 2.0f) + f3;
        if (f > f3 - M2 && f2 > f5 - M2 && f < f3 + M2 && f2 < f5 + M2) {
            return 1;
        }
        float f6 = f3 + measuredWidth;
        if (f <= f6 - M2 || f2 <= f5 - M2 || f >= f6 + M2 || f2 >= f5 + M2) {
            return (f <= f3 || f >= measuredWidth || f2 <= f3 || f2 >= measuredHeight) ? 0 : 3;
        }
        return 2;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        int saveCount = canvas.getSaveCount();
        float showAlpha = getShowAlpha();
        if (showAlpha <= 0.0f) {
            return;
        }
        if (showAlpha < 1.0f) {
            int i = (int) (showAlpha * 255.0f);
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), i, 31);
        } else {
            canvas2 = canvas;
        }
        float M = pl.M(2.0f);
        float O = pl.O(5.66f);
        float M2 = M + O + pl.M(15.0f);
        float f = M2 * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        RectF rectF = pl.P;
        float f2 = M2 + measuredWidth;
        float f3 = M2 + measuredHeight;
        rectF.set(M2, M2, f2, f3);
        float M3 = pl.M(12.0f);
        float min = Math.min(M3, measuredWidth / 2.0f);
        float f4 = measuredHeight / 2.0f;
        float min2 = Math.min(M3, f4);
        this.r.rewind();
        float f5 = min * 2.0f;
        float f6 = M2 + f5;
        float f7 = 2.0f * min2;
        float f8 = M2 + f7;
        rectF.set(M2, M2, f6, f8);
        this.r.arcTo(rectF, 180.0f, 90.0f);
        float f9 = f2 - f5;
        rectF.set(f9, M2, f2, f8);
        this.r.arcTo(rectF, 270.0f, 90.0f);
        Path path = this.r;
        Paint paint = this.a;
        canvas2.drawPath(path, paint);
        this.r.rewind();
        float f10 = f3 - f7;
        rectF.set(M2, f10, f6, f3);
        this.r.arcTo(rectF, 180.0f, -90.0f);
        rectF.set(f9, f10, f2, f3);
        this.r.arcTo(rectF, 90.0f, -90.0f);
        canvas2.drawPath(this.r, paint);
        float f11 = M2 + f4;
        Paint paint2 = this.c;
        canvas2.drawCircle(M2, f11, O, paint2);
        Paint paint3 = this.b;
        canvas2.drawCircle(M2, f11, (O - pl.M(1.0f)) + 1.0f, paint3);
        canvas2.drawCircle(f2, f11, O, paint2);
        canvas2.drawCircle(f2, f11, (O - pl.M(1.0f)) + 1.0f, paint3);
        canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), es7.d4, 31);
        float f12 = M2 + min2;
        float f13 = f3 - min2;
        canvas.drawLine(M2, f12, M2, f13, paint);
        canvas.drawLine(f2, f12, f2, f13, paint);
        Paint paint4 = this.n;
        canvas.drawCircle(f2, f11, (pl.M(1.0f) + O) - 1.0f, paint4);
        canvas.drawCircle(M2, f11, (O + pl.M(1.0f)) - 1.0f, paint4);
        canvas.restoreToCount(saveCount);
    }
}
