// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class tm2 extends Drawable {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Path d;
    public final float[] e;
    public final boolean f;

    public tm2(sm2 sm2Var, boolean z) {
        sm2 sm2Var2 = sm2Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        Path path = new Path();
        this.d = path;
        this.e = new float[8];
        this.f = z;
        paint.setColor(-1);
        float O = pl.O(13.333333f);
        float O2 = pl.O(18.666666f);
        float O3 = pl.O(3.0f);
        float O4 = pl.O(10.0f);
        float O5 = pl.O(15.333333f);
        float O6 = pl.O(1.0f);
        float f = 1.33f;
        float O7 = pl.O(1.33f);
        path.setFillType(Path.FillType.EVEN_ODD);
        RectF rectF = pl.P;
        float f2 = 2.0f;
        rectF.set((-O) / 2.0f, (-O2) / 2.0f, O / 2.0f, O2 / 2.0f);
        path.addRoundRect(rectF, O3, O3, Path.Direction.CW);
        ArrayList arrayList = sm2Var2.e;
        int i = sm2Var2.c;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            int i4 = i3 + 1;
            rm2 rm2Var = (rm2) obj;
            int[] iArr = sm2Var2.d;
            float f3 = f;
            int i5 = rm2Var.c;
            int i6 = rm2Var.b;
            int i7 = iArr[i5];
            float f4 = f2;
            int i8 = i7 - 1;
            float max = (O4 - (Math.max(i2, i8) * O7)) / i7;
            int i9 = i - 1;
            int i10 = i2;
            float max2 = (O5 - (Math.max(i2, i9) * O7)) / i;
            RectF rectF2 = pl.P;
            ArrayList arrayList2 = arrayList;
            float f5 = (-O4) / f4;
            int i11 = i;
            float f6 = i6;
            float f7 = (max * f6) + f5;
            float f8 = f6 * O7;
            int i12 = size;
            float f9 = (-O5) / f4;
            float f10 = O4;
            float f11 = i5;
            float f12 = (max2 * f11) + f9;
            float f13 = f11 * O7;
            float f14 = O5;
            float f15 = f13 + f12;
            float f16 = O6;
            rectF2.set(f8 + f7, f15, zt2.h(max, i6 + 1, f5, f8), zt2.h(max2, i5 + 1, f9, f13));
            float[] fArr = this.e;
            float f17 = 0.0f;
            float f18 = (i6 == 0 && i5 == 0) ? f16 : 0.0f;
            fArr[1] = f18;
            fArr[i10] = f18;
            float f19 = (i6 == i8 && i5 == 0) ? f16 : 0.0f;
            fArr[3] = f19;
            fArr[2] = f19;
            float f20 = (i6 == i8 && i5 == i9) ? f16 : 0.0f;
            fArr[5] = f20;
            fArr[4] = f20;
            if (i6 == 0 && i5 == i9) {
                f17 = f16;
            }
            fArr[7] = f17;
            fArr[6] = f17;
            this.d.addRoundRect(rectF2, fArr, Path.Direction.CW);
            sm2Var2 = sm2Var;
            f = f3;
            f2 = f4;
            i2 = i10;
            arrayList = arrayList2;
            i = i11;
            i3 = i4;
            size = i12;
            O4 = f10;
            O6 = f16;
            O5 = f14;
        }
        Paint paint2 = this.b;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.b.setStrokeWidth(pl.M(3.33f));
        this.b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.c.setStyle(style);
        this.c.setStrokeWidth(pl.M(f));
        this.c.setColor(-1);
        this.c.setStrokeCap(Paint.Cap.ROUND);
        this.c.setStrokeJoin(Paint.Join.ROUND);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z = this.f;
        if (z) {
            canvas.saveLayerAlpha(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom, es7.d4, 31);
        } else {
            canvas.save();
        }
        canvas.translate(getBounds().centerX(), getBounds().centerY());
        canvas.drawPath(this.d, this.a);
        if (z) {
            canvas.drawLine(-pl.M(8.66f), -pl.M(8.66f), pl.M(8.66f), pl.M(8.66f), this.b);
            canvas.drawLine(-pl.M(8.66f), -pl.M(8.66f), pl.M(8.66f), pl.M(8.66f), this.c);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return pl.M(32.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return pl.M(32.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }
}
