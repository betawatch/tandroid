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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class im2 extends Drawable {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Path d;
    public final float[] e;
    public final boolean f;

    public im2(hm2 hm2Var, boolean z) {
        hm2 hm2Var2 = hm2Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        Path path = new Path();
        this.d = path;
        this.e = new float[8];
        this.f = z;
        paint.setColor(-1);
        float N = hm.N(13.333333f);
        float N2 = hm.N(18.666666f);
        float N3 = hm.N(3.0f);
        float N4 = hm.N(10.0f);
        float N5 = hm.N(15.333333f);
        float N6 = hm.N(1.0f);
        float f = 1.33f;
        float N7 = hm.N(1.33f);
        path.setFillType(Path.FillType.EVEN_ODD);
        RectF rectF = hm.P;
        float f2 = 2.0f;
        rectF.set((-N) / 2.0f, (-N2) / 2.0f, N / 2.0f, N2 / 2.0f);
        path.addRoundRect(rectF, N3, N3, Path.Direction.CW);
        ArrayList arrayList = hm2Var2.e;
        int i = hm2Var2.c;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            int i4 = i3 + 1;
            gm2 gm2Var = (gm2) obj;
            int[] iArr = hm2Var2.d;
            float f3 = f;
            int i5 = gm2Var.c;
            int i6 = gm2Var.b;
            int i7 = iArr[i5];
            float f4 = f2;
            int i8 = i7 - 1;
            float max = (N4 - (Math.max(i2, i8) * N7)) / i7;
            int i9 = i - 1;
            int i10 = i2;
            float max2 = (N5 - (Math.max(i2, i9) * N7)) / i;
            RectF rectF2 = hm.P;
            ArrayList arrayList2 = arrayList;
            float f5 = (-N4) / f4;
            int i11 = i;
            float f6 = i6;
            float f7 = (max * f6) + f5;
            float f8 = f6 * N7;
            int i12 = size;
            float f9 = (-N5) / f4;
            float f10 = N4;
            float f11 = i5;
            float f12 = (max2 * f11) + f9;
            float f13 = f11 * N7;
            float f14 = N5;
            float f15 = f13 + f12;
            float f16 = N6;
            rectF2.set(f8 + f7, f15, ht2.i(max, i6 + 1, f5, f8), ht2.i(max2, i5 + 1, f9, f13));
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
            hm2Var2 = hm2Var;
            f = f3;
            f2 = f4;
            i2 = i10;
            arrayList = arrayList2;
            i = i11;
            i3 = i4;
            size = i12;
            N4 = f10;
            N6 = f16;
            N5 = f14;
        }
        Paint paint2 = this.b;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.b.setStrokeWidth(hm.L(3.33f));
        this.b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.c.setStyle(style);
        this.c.setStrokeWidth(hm.L(f));
        this.c.setColor(-1);
        this.c.setStrokeCap(Paint.Cap.ROUND);
        this.c.setStrokeJoin(Paint.Join.ROUND);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z = this.f;
        if (z) {
            canvas.saveLayerAlpha(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom, op7.d4, 31);
        } else {
            canvas.save();
        }
        canvas.translate(getBounds().centerX(), getBounds().centerY());
        canvas.drawPath(this.d, this.a);
        if (z) {
            canvas.drawLine(-hm.L(8.66f), -hm.L(8.66f), hm.L(8.66f), hm.L(8.66f), this.b);
            canvas.drawLine(-hm.L(8.66f), -hm.L(8.66f), hm.L(8.66f), hm.L(8.66f), this.c);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return hm.L(32.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return hm.L(32.0f);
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
