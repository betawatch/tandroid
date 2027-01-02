// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.SweepGradient;
import android.os.Build;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d25 {
    public static final ou4 h = new ou4(TLObject.FLAG_22, (byte) 1);
    public static final float[] i = new float[8];
    public static final c25 j = new c25();
    public final long[] a = new long[4];
    public final b25[] b = new b25[4];
    public final int[] c = new int[4];
    public final PorterDuffColorFilter[] d = new PorterDuffColorFilter[4];
    public final Paint e = new Paint(2);
    public final float[] f = new float[8];
    public final Rect g = new Rect();

    public static void b(Canvas canvas, Path path, float f, Paint paint) {
        canvas.save();
        canvas.clipPath(path);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f * 2.0f);
        paint.setStrokeJoin(Paint.Join.ROUND);
        canvas.drawPath(path, paint);
        canvas.restore();
    }

    public static float e(float f, float f2, float f3) {
        return (f3 <= f2 || f3 <= 0.0f) ? f : Math.min(f, f2 / f3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static c25 f(int i2, a25 a25Var, float[] fArr, int i3, int i4) {
        c25 c25Var = j;
        c25Var.a = i2;
        for (int i5 = 0; i5 < 8; i5++) {
            c25Var.b[i5] = Math.round(fArr[i5] * 4.0f);
        }
        a25Var.getClass();
        if (i2 == 3) {
            c25Var.d = 0.0f;
            c25Var.c = 0.0f;
            c25Var.l = Math.round(a25Var.k * 16.0f);
            c25Var.q = 0;
            c25Var.p = 0;
            c25Var.o = 0;
            c25Var.n = 0;
            c25Var.m = 0;
        } else if (i2 == 2) {
            c25Var.d = 0.0f;
            c25Var.c = 0.0f;
            c25Var.l = Math.round(a25Var.e * 16.0f);
            c25Var.m = 0;
            c25Var.n = Math.round(a25Var.g * 1000.0f);
            c25Var.o = Math.round(a25Var.h * 1000.0f);
            c25Var.p = Math.round(a25Var.i * 1000.0f);
            c25Var.q = a25Var.b() ? 0 : Math.round(a25Var.j * 1000.0f);
        } else {
            float f = i2 == 0 ? a25Var.a : -a25Var.c;
            c25Var.c = Math.round((0.0f * f) * 8.0f) / 8.0f;
            c25Var.d = Math.round((1.0f * f) * 8.0f) / 8.0f;
            c25Var.q = 0;
            c25Var.p = 0;
            c25Var.o = 0;
            c25Var.n = 0;
            c25Var.m = 0;
            c25Var.l = 0;
        }
        float abs = Math.abs(c25Var.c);
        float abs2 = Math.abs(c25Var.d);
        c25Var.e = ((int) Math.ceil(Math.max(fArr[0], fArr[6]) + abs)) + 1;
        c25Var.g = ((int) Math.ceil(Math.max(fArr[2], fArr[4]) + abs)) + 1;
        c25Var.f = ((int) Math.ceil(Math.max(fArr[1], fArr[3]) + abs2)) + 1;
        int ceil = ((int) Math.ceil(Math.max(fArr[5], fArr[7]) + abs2)) + 1;
        int i6 = c25Var.e + c25Var.g + 2;
        boolean z = i3 >= i6;
        c25Var.j = z;
        int i7 = c25Var.f + ceil + 2;
        boolean z2 = i4 >= i7;
        c25Var.k = z2;
        if (z) {
            i3 = i6;
        }
        c25Var.h = i3;
        if (z2) {
            i4 = i7;
        }
        c25Var.i = i4;
        return c25Var;
    }

    public static SweepGradient g(a25 a25Var, RectF rectF) {
        int[] iArr = new int[73];
        float[] fArr = new float[73];
        for (int i2 = 0; i2 < 73; i2++) {
            double radians = Math.toRadians(i2 * 5);
            float pow = (float) Math.pow(Math.abs(Math.cos(radians)), a25Var.j);
            float f = Math.sin(radians) < 0.0d ? a25Var.g : a25Var.h;
            iArr[i2] = (Math.round(Math.max(0.0f, Math.min(1.0f, ((a25Var.i - f) * pow) + f)) * 255.0f) << 24) | 16777215;
            fArr[i2] = i2 / 72.0f;
        }
        SweepGradient sweepGradient = new SweepGradient(0.0f, 0.0f, iArr, fArr);
        Matrix matrix = new Matrix();
        a25Var.getClass();
        matrix.setRotate(-0.0f);
        matrix.postScale(rectF.width() / Math.max(1.0f, rectF.height()), 1.0f);
        matrix.postTranslate(rectF.centerX(), rectF.centerY());
        sweepGradient.setLocalMatrix(matrix);
        return sweepGradient;
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, float[] fArr, a25 a25Var, float f5) {
        float f6 = f3 - f;
        float f7 = f4 - f2;
        if (f6 < 1.0f || f7 < 1.0f || f5 <= 0.0f) {
            return;
        }
        float e = e(e(e(e(1.0f, f6, fArr[0] + fArr[2]), f6, fArr[6] + fArr[4]), f7, fArr[1] + fArr[7]), f7, fArr[3] + fArr[5]);
        for (int i2 = 0; i2 < 8; i2++) {
            this.f[i2] = Math.max(0.0f, fArr[i2]) * e;
        }
        if (a25Var.a()) {
            c(canvas, 2, f, f2, f3, f4, a25Var, a25Var.f, f5);
        }
        if (a25Var.a > 0.05f) {
            int i3 = a25Var.b;
            if ((i3 >>> 24) != 0) {
                c(canvas, 0, f, f2, f3, f4, a25Var, i3, f5);
            }
        }
        if (a25Var.c > 0.05f) {
            int i4 = a25Var.d;
            if ((i4 >>> 24) != 0) {
                c(canvas, 1, f, f2, f3, f4, a25Var, i4, f5);
            }
        }
        if (a25Var.k > 0.05f) {
            int i5 = a25Var.l;
            if ((i5 >>> 24) != 0) {
                c(canvas, 3, f, f2, f3, f4, a25Var, i5, f5);
            }
        }
    }

    public final void c(Canvas canvas, int i2, float f, float f2, float f3, float f4, a25 a25Var, int i3, float f5) {
        long j2;
        b25[] b25VarArr;
        long[] jArr;
        int i4;
        int i5;
        c25 f6 = f(i2, a25Var, this.f, Math.round(f3 - f), Math.round(f4 - f2));
        float f7 = a25Var.e;
        long a = f6.a();
        b25[] b25VarArr2 = this.b;
        b25 b25Var = b25VarArr2[i2];
        long[] jArr2 = this.a;
        if (b25Var == null || jArr2[i2] != a) {
            Long valueOf = Long.valueOf(a);
            ou4 ou4Var = h;
            b25Var = (b25) ou4Var.get(valueOf);
            if (b25Var == null) {
                int ceil = i2 == 2 ? ((int) Math.ceil(f7)) + 2 : 1;
                int i6 = ceil << 1;
                Bitmap createBitmap = Bitmap.createBitmap(f6.h + i6, f6.i + i6, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap);
                float f8 = ceil;
                j2 = a;
                RectF rectF = new RectF(f8, f8, f6.h + ceil, f6.i + ceil);
                float[] fArr = new float[8];
                for (int i7 = 0; i7 < 8; i7++) {
                    fArr[i7] = f6.b[i7] / 4.0f;
                }
                Paint paint = new Paint(1);
                paint.setColor(-1);
                if (i2 == 2) {
                    RectF rectF2 = new RectF(rectF);
                    float f9 = (-f7) / 2.0f;
                    rectF2.inset(f9, f9);
                    b25VarArr = b25VarArr2;
                    float[] fArr2 = new float[8];
                    jArr = jArr2;
                    for (int i8 = 0; i8 < 8; i8++) {
                        float f10 = fArr[i8];
                        float f11 = 0.0f;
                        if (f10 > 0.0f) {
                            f11 = (f7 / 2.0f) + f10;
                        }
                        fArr2[i8] = f11;
                    }
                    Path path = new Path();
                    path.addRoundRect(rectF2, fArr2, Path.Direction.CW);
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(f7);
                    if (a25Var.b()) {
                        paint.setAlpha(Math.round(Math.min(1.0f, a25Var.i) * 255.0f));
                    } else {
                        paint.setShader(g(a25Var, rectF));
                    }
                    canvas2.drawPath(path, paint);
                } else {
                    b25VarArr = b25VarArr2;
                    jArr = jArr2;
                    if (i2 == 3) {
                        Path path2 = new Path();
                        path2.addRoundRect(rectF, fArr, Path.Direction.CW);
                        b(canvas2, path2, a25Var.k, paint);
                    } else {
                        Path path3 = new Path();
                        Path.Direction direction = Path.Direction.CW;
                        path3.addRoundRect(rectF, fArr, direction);
                        Path path4 = new Path();
                        float f12 = rectF.left;
                        float f13 = f6.c;
                        float f14 = f12 + f13;
                        float f15 = rectF.top;
                        float f16 = f6.d;
                        path4.addRoundRect(f14, f15 + f16, rectF.right + f13, rectF.bottom + f16, fArr, direction);
                        canvas2.save();
                        if (Build.VERSION.SDK_INT >= 26) {
                            canvas2.clipOutPath(path4);
                        } else {
                            canvas2.clipPath(path4, Region.Op.DIFFERENCE);
                        }
                        canvas2.drawPath(path3, paint);
                        canvas2.restore();
                    }
                }
                createBitmap.prepareToDraw();
                boolean z = f6.j;
                if (z) {
                    i5 = f6.e + ceil;
                    i4 = 2;
                } else {
                    i4 = 2;
                    i5 = (f6.h / 2) + ceil;
                }
                int i9 = i5;
                boolean z2 = f6.k;
                int i10 = z2 ? f6.f + ceil : (f6.i / 2) + ceil;
                b25 b25Var2 = new b25(new NinePatch(createBitmap, n5i.c(i9, i9 + (z ? i4 : 1), i10, i10 + (z2 ? i4 : 1), 0, 0, 0, 0, 1).array(), null), null, ceil, createBitmap.getByteCount());
                ou4Var.put(Long.valueOf(j2), b25Var2);
                b25Var = b25Var2;
            } else {
                j2 = a;
                b25VarArr = b25VarArr2;
                jArr = jArr2;
            }
            jArr[i2] = j2;
            b25VarArr[i2] = b25Var;
        }
        int i11 = b25Var.c;
        int i12 = i3 | (-16777216);
        PorterDuffColorFilter[] porterDuffColorFilterArr = this.d;
        PorterDuffColorFilter porterDuffColorFilter = porterDuffColorFilterArr[i2];
        int[] iArr = this.c;
        if (porterDuffColorFilter == null || iArr[i2] != i12) {
            iArr[i2] = i12;
            porterDuffColorFilterArr[i2] = new PorterDuffColorFilter(i12, PorterDuff.Mode.SRC_IN);
        }
        PorterDuffColorFilter porterDuffColorFilter2 = porterDuffColorFilterArr[i2];
        Paint paint2 = this.e;
        paint2.setColorFilter(porterDuffColorFilter2);
        paint2.setAlpha(Math.round(Math.min(1.0f, f5) * Color.alpha(i3)));
        int round = Math.round(f) - i11;
        int round2 = Math.round(f2) - i11;
        int round3 = Math.round(f3) + i11;
        int round4 = Math.round(f4) + i11;
        Rect rect = this.g;
        rect.set(round, round2, round3, round4);
        b25Var.a.draw(canvas, rect, paint2);
    }

    public final void d(Canvas canvas, int i2, Path path, long j2, float f, float f2, float f3, float f4, a25 a25Var, int i3, float f5) {
        long[] jArr;
        int round = Math.round(f3 - f);
        int round2 = Math.round(f4 - f2);
        c25 f6 = f(i2, a25Var, i, round, round2);
        float f7 = a25Var.e;
        long a = (((((f6.a() ^ j2) * 1099511628211L) ^ round) * 1099511628211L) ^ round2) * 1099511628211L;
        b25[] b25VarArr = this.b;
        b25 b25Var = b25VarArr[i2];
        long[] jArr2 = this.a;
        if (b25Var == null || jArr2[i2] != a) {
            Long valueOf = Long.valueOf(a);
            ou4 ou4Var = h;
            b25Var = (b25) ou4Var.get(valueOf);
            if (b25Var == null) {
                int round3 = Math.round(f);
                int round4 = Math.round(f2);
                jArr = jArr2;
                int ceil = i2 == 2 ? ((int) Math.ceil(f7)) + 2 : 1;
                int i4 = ceil << 1;
                Bitmap createBitmap = Bitmap.createBitmap(round + i4, i4 + round2, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap);
                Path path2 = new Path(path);
                path2.offset(ceil - round3, ceil - round4);
                Paint paint = new Paint(1);
                paint.setColor(-1);
                canvas2.save();
                if (i2 == 2) {
                    float f8 = ceil;
                    RectF rectF = new RectF(f8, f8, ceil + round, ceil + round2);
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(2.0f * f7);
                    paint.setStrokeJoin(Paint.Join.ROUND);
                    if (a25Var.b()) {
                        paint.setAlpha(Math.round(Math.min(1.0f, a25Var.i) * 255.0f));
                    } else {
                        paint.setShader(g(a25Var, rectF));
                    }
                    if (Build.VERSION.SDK_INT >= 26) {
                        canvas2.clipOutPath(path2);
                    } else {
                        canvas2.clipPath(path2, Region.Op.DIFFERENCE);
                    }
                    canvas2.drawPath(path2, paint);
                } else if (i2 == 3) {
                    b(canvas2, path2, a25Var.k, paint);
                } else {
                    Path path3 = new Path(path2);
                    path3.offset(f6.c, f6.d);
                    if (Build.VERSION.SDK_INT >= 26) {
                        canvas2.clipOutPath(path3);
                    } else {
                        canvas2.clipPath(path3, Region.Op.DIFFERENCE);
                    }
                    canvas2.drawPath(path2, paint);
                }
                canvas2.restore();
                createBitmap.prepareToDraw();
                b25 b25Var2 = new b25(null, createBitmap, ceil, createBitmap.getByteCount());
                ou4Var.put(Long.valueOf(a), b25Var2);
                b25Var = b25Var2;
            } else {
                jArr = jArr2;
            }
            jArr[i2] = a;
            b25VarArr[i2] = b25Var;
        }
        int i5 = b25Var.c;
        int i6 = i3 | (-16777216);
        PorterDuffColorFilter[] porterDuffColorFilterArr = this.d;
        PorterDuffColorFilter porterDuffColorFilter = porterDuffColorFilterArr[i2];
        int[] iArr = this.c;
        if (porterDuffColorFilter == null || iArr[i2] != i6) {
            iArr[i2] = i6;
            porterDuffColorFilterArr[i2] = new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN);
        }
        PorterDuffColorFilter porterDuffColorFilter2 = porterDuffColorFilterArr[i2];
        Paint paint2 = this.e;
        paint2.setColorFilter(porterDuffColorFilter2);
        paint2.setAlpha(Math.round(Math.min(1.0f, f5) * Color.alpha(i3)));
        if (paint2.getAlpha() > 0) {
            canvas.drawBitmap(b25Var.b, Math.round(f) - i5, Math.round(f2) - i5, paint2);
        }
    }
}
