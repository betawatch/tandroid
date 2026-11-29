// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.os.Build;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kp9 {
    public static float i;
    public static float j;
    public final Paint a = new Paint(1);
    public final Paint b;
    public final SweepGradient[] c;
    public int d;
    public final Matrix e;
    private final Path f;
    public final RectF g;
    public final RectF h;

    public kp9() {
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new SweepGradient[4];
        this.d = -1;
        this.e = new Matrix();
        this.f = new Path();
        this.g = new RectF();
        this.h = new RectF();
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void a(float f, float f2, int i2, Canvas canvas, RectF rectF) {
        float f3;
        float f4;
        float f5 = 0.004f;
        if (f2 <= 0.004f || u19.a(f, f2, i2, canvas, rectF)) {
            return;
        }
        int i3 = this.d;
        float[][] fArr = okd.a;
        int i4 = 4;
        SweepGradient[] sweepGradientArr = this.c;
        int i5 = 1;
        if (i3 != 1) {
            this.d = 1;
            int i6 = 0;
            while (i6 < i4) {
                float[] fArr2 = fArr[i6];
                int[] iArr = new int[73];
                float f6 = f5;
                float[] fArr3 = new float[73];
                int i7 = i4;
                int i8 = 0;
                for (int i9 = 73; i8 < i9; i9 = 73) {
                    int i10 = i5;
                    double radians = Math.toRadians(i8 * 5);
                    int[] iArr2 = iArr;
                    SweepGradient[] sweepGradientArr2 = sweepGradientArr;
                    float pow = (float) Math.pow(Math.abs(Math.cos(radians)), fArr2[6]);
                    float f7 = (((float) Math.sin(radians)) < 0.0f ? fArr2[11] : fArr2[12]) / 100.0f;
                    iArr2[i8] = ((int) ((Math.max(0.0f, Math.min(1.0f, (((fArr2[5] / 100.0f) - f7) * pow) + f7)) * 255.0f) + 0.5f)) << 24;
                    fArr3[i8] = i8 / 72.0f;
                    i8++;
                    i5 = i10;
                    iArr = iArr2;
                    sweepGradientArr = sweepGradientArr2;
                }
                SweepGradient[] sweepGradientArr3 = sweepGradientArr;
                sweepGradientArr3[i6] = new SweepGradient(0.0f, 0.0f, iArr, fArr3);
                i6++;
                f5 = f6;
                i4 = i7;
                sweepGradientArr = sweepGradientArr3;
            }
        }
        float f8 = f5;
        int i11 = i4;
        SweepGradient[] sweepGradientArr4 = sweepGradientArr;
        int i12 = i5;
        float[] fArr4 = fArr[i2];
        float f9 = i;
        float f10 = j;
        float N = hm.N(fArr4[8]);
        RectF rectF2 = this.g;
        rectF2.set(rectF);
        rectF2.inset(N, N);
        float max = Math.max(0.0f, f - N);
        Matrix matrix = this.e;
        matrix.setRotate(f9);
        matrix.postScale(rectF2.width() / Math.max(1.0f, rectF2.height()), 1.0f);
        matrix.postTranslate(rectF2.centerX(), rectF2.centerY());
        float N2 = hm.N(fArr4[i11]);
        RectF rectF3 = this.h;
        if (N2 > 0.05f) {
            sweepGradientArr4[i2].setLocalMatrix(matrix);
            SweepGradient sweepGradient = sweepGradientArr4[i2];
            Paint paint = this.b;
            paint.setShader(sweepGradient);
            paint.setColor(-1);
            paint.setAlpha((int) (f2 * 255.0f));
            paint.setStrokeWidth(N2);
            rectF3.set(rectF2);
            float f11 = (-N2) / 2.0f;
            rectF3.inset(f11, f11);
            float f12 = (N2 / 2.0f) + max;
            canvas.drawRoundRect(rectF3, f12, f12, paint);
            paint.setShader(null);
        }
        double radians2 = Math.toRadians(f9);
        float f13 = (float) (-Math.sin(radians2));
        float cos = (float) Math.cos(radians2);
        float N3 = hm.N(fArr4[0]);
        float N4 = hm.N(fArr4[2]);
        float min = Math.min(1.0f, (fArr4[i12] / 100.0f) * (f10 + 1.0f));
        float min2 = Math.min(1.0f, (1.0f - f10) * (fArr4[3] / 100.0f));
        int i13 = Build.VERSION.SDK_INT >= 29 ? i12 : 0;
        float min3 = Math.min(max, Math.min(rectF2.width(), rectF2.height()) / 2.0f);
        int i14 = 0;
        for (int i15 = 2; i14 < i15; i15 = 2) {
            if (i14 == 0) {
                f3 = N3;
                f4 = min;
            } else {
                f3 = -N4;
                f4 = min2;
            }
            if (f4 > f8 && Math.abs(f3) >= 0.1f) {
                rectF3.set(rectF2);
                rectF3.offset(f13 * f3, f3 * cos);
                this.f.rewind();
                this.f.addRoundRect(rectF3, min3, min3, Path.Direction.CW);
                canvas.save();
                y00.d(canvas, this.f);
                Paint paint2 = this.a;
                if (i13 != 0) {
                    int round = Math.round(Math.min(1.0f, f4) * 255.0f);
                    paint2.setColor((round << 16) | (-16777216) | (round << 8) | round);
                    paint2.setAlpha((int) (f2 * 255.0f));
                    y00.u(i12, paint2);
                } else {
                    paint2.setColor(-1);
                    paint2.setAlpha((int) (f4 * 255.0f * f2));
                }
                canvas.drawRoundRect(rectF2, min3, min3, paint2);
                if (i13 != 0) {
                    y00.u(0, paint2);
                }
                canvas.restore();
            }
            i14++;
        }
    }
}
