// default package

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.os.Build;
import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class o6d {
    public static final PorterDuff.Mode[] Y = {null, PorterDuff.Mode.SRC_IN, PorterDuff.Mode.SRC_OUT, PorterDuff.Mode.SRC_ATOP, PorterDuff.Mode.DST_OVER, PorterDuff.Mode.DST_IN, PorterDuff.Mode.DST_OUT, PorterDuff.Mode.DST_ATOP, PorterDuff.Mode.ADD, PorterDuff.Mode.SRC, PorterDuff.Mode.XOR, PorterDuff.Mode.MULTIPLY, PorterDuff.Mode.SCREEN, PorterDuff.Mode.OVERLAY, PorterDuff.Mode.DARKEN, PorterDuff.Mode.LIGHTEN};
    public float A;
    public float B;
    public float C;
    public float D;
    public int[] E;
    public float[] F;
    public int G;
    public int H;
    public float I;
    public float J;
    public float K;
    public float[] L;
    public int M;
    public int N;
    public int O;
    public String P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public boolean U;
    public boolean V;
    public volatile long W;
    public long X;
    public final Paint a = new Paint(3);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public final Paint d;
    private final Path e;
    private final Path f;
    public final Matrix g;
    public final Matrix h;
    public final float[] i;
    public final float[] j;
    public final float[] k;
    public final RectF l;
    public final Rect m;
    public final int n;
    public Bitmap o;
    public Bitmap p;
    public Canvas q;
    public int r;
    public int s;
    public int[] t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public o6d(int i) {
        Paint paint = new Paint();
        this.d = paint;
        this.e = new Path();
        this.f = new Path();
        this.g = new Matrix();
        this.h = new Matrix();
        this.i = new float[9];
        this.j = new float[6];
        this.k = new float[8];
        this.l = new RectF();
        this.m = new Rect();
        this.s = -1;
        this.n = i;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(int i, Paint paint) {
        PorterDuff.Mode mode;
        if (Build.VERSION.SDK_INT >= 29) {
            m6d.a(i, paint);
            return;
        }
        if (i > 0) {
            PorterDuff.Mode[] modeArr = Y;
            if (i < modeArr.length) {
                mode = modeArr[i];
                paint.setXfermode(mode != null ? new PorterDuffXfermode(mode) : null);
            }
        }
        mode = null;
        paint.setXfermode(mode != null ? new PorterDuffXfermode(mode) : null);
    }

    public final void a(Paint paint) {
        int[] iArr;
        if (this.x == 0 || (iArr = this.E) == null) {
            paint.setShader(null);
            paint.setColor(this.y);
            return;
        }
        float[] fArr = this.F;
        paint.setColor(-16777216);
        int i = this.x;
        float[] fArr2 = this.j;
        if (i == 1) {
            paint.setShader(new LinearGradient(fArr2[0], fArr2[1], fArr2[2], fArr2[3], iArr, fArr, Shader.TileMode.CLAMP));
            return;
        }
        if (i != 2) {
            SweepGradient sweepGradient = new SweepGradient(fArr2[1], fArr2[2], iArr, fArr);
            Matrix matrix = new Matrix();
            matrix.setRotate((float) Math.toDegrees(fArr2[0]), fArr2[1], fArr2[2]);
            sweepGradient.setLocalMatrix(matrix);
            paint.setShader(sweepGradient);
            return;
        }
        float f = fArr2[2];
        float max = Math.max(fArr2[5], 0.01f);
        if (f > 0.0f && f < max) {
            float[] fArr3 = new float[fArr.length];
            for (int i2 = 0; i2 < fArr.length; i2++) {
                float f2 = f / max;
                fArr3[i2] = en4.z(1.0f, f2, fArr[i2], f2);
            }
            fArr = fArr3;
        }
        paint.setShader(new RadialGradient(fArr2[3], fArr2[4], max, iArr, fArr, Shader.TileMode.CLAMP));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Canvas canvas, n6d n6dVar) {
        Bitmap image;
        boolean z;
        char c;
        char c2;
        char c3;
        char c4;
        Bitmap bitmap;
        float[] fArr = this.i;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 1.0f;
        Matrix matrix = this.g;
        matrix.setValues(fArr);
        Paint paint = this.a;
        paint.reset();
        paint.setFlags(3);
        canvas.save();
        int i = this.v;
        if (i == 1 || i == 2) {
            Matrix matrix2 = this.h;
            if (matrix.invert(matrix2)) {
                this.e.transform(matrix2);
                canvas.concat(matrix);
                a(paint);
                if (this.v == 2) {
                    paint.setStyle(Paint.Style.STROKE);
                    d(paint);
                }
                canvas.drawPath(this.e, paint);
            }
        } else if (i == 4) {
            Paint font = n6dVar.font(this.M);
            if (font != null) {
                Paint paint2 = new Paint(font);
                canvas.concat(matrix);
                canvas.translate(this.Q, this.R);
                canvas.scale(this.S, 1.0f);
                paint2.setShader(null);
                a(paint2);
                if (this.U) {
                    paint2.setStyle(Paint.Style.STROKE);
                    d(paint2);
                }
                canvas.drawText(this.P, this.T, 0.0f, paint2);
            }
        } else if (i == 5) {
            int i2 = this.N;
            if (i2 != 0) {
                int i3 = this.n;
                image = i2 == i3 ? this.o : n6dVar.canvasBitmap(i2);
                if (this.N == i3) {
                    z = true;
                    if (image != null) {
                        if (z) {
                            c = 5;
                            c2 = 3;
                            c3 = 1;
                            c4 = 4;
                            long width = image.getWidth() * image.getHeight();
                            long j = this.X;
                            if (width <= 1073741824 - j) {
                                this.X = j + width;
                                bitmap = image.copy(Bitmap.Config.ARGB_8888, false);
                            }
                        } else {
                            c = 5;
                            c2 = 3;
                            c3 = 1;
                            c4 = 4;
                            bitmap = null;
                        }
                        if (bitmap != null) {
                            image = bitmap;
                        }
                        canvas.concat(matrix);
                        paint.setFilterBitmap(this.V);
                        float[] fArr2 = this.k;
                        float f = fArr2[c4];
                        float f2 = fArr2[c];
                        float f3 = fArr2[6] + f;
                        float f4 = fArr2[7] + f2;
                        RectF rectF = this.l;
                        rectF.set(f, f2, f3, f4);
                        float f5 = fArr2[2];
                        if (f5 < 0.0f) {
                            canvas.drawBitmap(image, (Rect) null, rectF, paint);
                        } else {
                            float f6 = fArr2[0];
                            float f7 = fArr2[c3];
                            int i4 = (int) (f6 + f5);
                            int i5 = (int) (f7 + fArr2[c2]);
                            Rect rect = this.m;
                            rect.set((int) f6, (int) f7, i4, i5);
                            canvas.drawBitmap(image, rect, rectF, paint);
                        }
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                    }
                }
            } else {
                image = n6dVar.image(this.O);
            }
            z = false;
            if (image != null) {
            }
        }
        canvas.restore();
    }

    public final void d(Paint paint) {
        paint.setStrokeWidth(this.I);
        int i = this.G;
        paint.setStrokeCap(i == 1 ? Paint.Cap.ROUND : i == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT);
        int i2 = this.H;
        paint.setStrokeJoin(i2 == 1 ? Paint.Join.ROUND : i2 == 2 ? Paint.Join.BEVEL : Paint.Join.MITER);
        paint.setStrokeMiter(this.J);
        paint.setPathEffect(null);
        float[] fArr = this.L;
        if (fArr != null) {
            int length = fArr.length;
            int i3 = length % 2 == 1 ? length << 1 : length;
            float[] fArr2 = new float[i3];
            float f = 0.0f;
            for (int i4 = 0; i4 < i3; i4++) {
                float max = Math.max(0.0f, this.L[i4 % length]);
                fArr2[i4] = max;
                f += max;
            }
            if (f > 0.0f) {
                paint.setPathEffect(new DashPathEffect(fArr2, this.K));
            }
        }
    }

    public final void e(int i) {
        if (i < 0 || i > this.t.length - this.u) {
            pf6.i("Canvas batch: count");
        }
    }

    public final float f() {
        int[] iArr = this.t;
        int i = this.u;
        this.u = i + 1;
        return Float.intBitsToFloat(iArr[i]);
    }

    public final void g(Path path, boolean z) {
        path.rewind();
        int[] iArr = this.t;
        int i = this.u;
        int i2 = i + 1;
        this.u = i2;
        int i3 = iArr[i];
        this.u = i + 2;
        int i4 = iArr[i2];
        e(i3);
        if (i4 >= 0) {
            int[] iArr2 = this.t;
            int length = iArr2.length;
            int i5 = this.u;
            if (i4 <= (length - i5) - i3) {
                int i6 = i5 + i3;
                int i7 = i6 + i4;
                int i8 = i6;
                for (int i9 = i5; i9 < i6; i9++) {
                    int i10 = iArr2[i9];
                    if (((i10 == 0 || i10 == 1) ? 2 : i10 == 2 ? 4 : i10 == 3 ? 6 : 0) + i8 > i7) {
                        pf6.i("Canvas batch: path");
                        return;
                    }
                    if (i10 == 0) {
                        path.moveTo(Float.intBitsToFloat(iArr2[i8]), Float.intBitsToFloat(iArr2[i8 + 1]));
                    } else if (i10 != 1) {
                        if (i10 == 2) {
                            path.quadTo(Float.intBitsToFloat(iArr2[i8]), Float.intBitsToFloat(iArr2[i8 + 1]), Float.intBitsToFloat(iArr2[i8 + 2]), Float.intBitsToFloat(iArr2[i8 + 3]));
                            i8 += 4;
                        } else if (i10 == 3) {
                            path.cubicTo(Float.intBitsToFloat(iArr2[i8]), Float.intBitsToFloat(iArr2[i8 + 1]), Float.intBitsToFloat(iArr2[i8 + 2]), Float.intBitsToFloat(iArr2[i8 + 3]), Float.intBitsToFloat(iArr2[i8 + 4]), Float.intBitsToFloat(iArr2[i8 + 5]));
                            i8 += 6;
                        } else if (i10 == 4) {
                            path.close();
                        }
                    } else {
                        path.lineTo(Float.intBitsToFloat(iArr2[i8]), Float.intBitsToFloat(iArr2[i8 + 1]));
                    }
                    i8 += 2;
                }
                this.u = i3 + i4 + this.u;
                if (z) {
                    path.setFillType(Path.FillType.WINDING);
                    return;
                }
                return;
            }
        }
        pf6.i("Canvas batch: count");
    }

    public final void h(n6d n6dVar) {
        boolean z;
        float f;
        float f2;
        float f3;
        float f4;
        long j;
        int[] iArr = this.t;
        int i = this.u;
        int i2 = i + 1;
        this.u = i2;
        int i3 = iArr[i];
        this.v = i3;
        if (i3 == 0) {
            this.o.eraseColor(0);
            return;
        }
        if (i3 == 6) {
            int f5 = (int) f();
            int f6 = (int) f();
            int[] iArr2 = this.t;
            int i4 = this.u;
            int i5 = i4 + 1;
            this.u = i5;
            int i6 = iArr2[i4];
            int i7 = i4 + 2;
            this.u = i7;
            int i8 = iArr2[i5];
            int i9 = i4 + 3;
            this.u = i9;
            int i10 = iArr2[i7];
            if (i10 >= 0) {
                long j2 = i10;
                if (((3 + j2) >> 2) <= iArr2.length - i9) {
                    this.u = ((i10 + 3) >> 2) + i9;
                    if (i6 <= 0 || i8 <= 0 || j2 != ((i6 * i8) << 2)) {
                        return;
                    }
                    int max = Math.max(0, f5);
                    int max2 = Math.max(0, f6);
                    int min = Math.min(this.o.getWidth(), f5 + i6);
                    int min2 = Math.min(this.o.getHeight(), i8 + f6);
                    if (min <= max || min2 <= max2) {
                        return;
                    }
                    int i11 = min - max;
                    int i12 = min2 - max2;
                    int[] iArr3 = new int[i11 * i12];
                    for (int i13 = max2; i13 < min2; i13++) {
                        int i14 = max;
                        while (i14 < min) {
                            int i15 = this.t[(i14 - f5) + dq1.i(i13, f6, i6, i9)];
                            iArr3[(i14 - max) + ((i13 - max2) * i11)] = ((-16711936) & i15) | ((i15 & es7.d4) << 16) | ((i15 >>> 16) & es7.d4);
                            i14++;
                            f5 = f5;
                        }
                    }
                    this.o.setPixels(iArr3, 0, i11, max, max2, i11, i12);
                    return;
                }
            }
            pf6.i("Canvas batch: pixels");
            return;
        }
        this.u = i + 2;
        int i16 = iArr[i2];
        e(i16);
        if (i16 > 0) {
            this.q.save();
            for (int i17 = 0; i17 < i16; i17++) {
                g(this.f, false);
                Path path = this.f;
                int[] iArr4 = this.t;
                int i18 = this.u;
                this.u = i18 + 1;
                path.setFillType(iArr4[i18] != 0 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
                this.q.clipPath(this.f);
            }
        }
        int i19 = this.v;
        if (i19 == 1 || i19 == 2 || i19 == 3) {
            g(this.e, i19 == 3);
        }
        int i20 = this.v;
        if (i20 == 3) {
            this.q.drawPath(this.e, this.d);
        } else {
            int[] iArr5 = this.t;
            if (i20 == 1 || i20 == 2) {
                this.e.setFillType(iArr5[this.u] != 0 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
            }
            this.u++;
            float f7 = f();
            float[] fArr = this.i;
            fArr[0] = f7;
            fArr[3] = f();
            fArr[1] = f();
            fArr[4] = f();
            fArr[2] = f();
            fArr[5] = f();
            this.A = Math.max(0.0f, Math.min(1.0f, f()));
            int i21 = this.u;
            int i22 = i21 + 1;
            this.u = i22;
            this.w = iArr5[i21];
            int i23 = i21 + 2;
            this.u = i23;
            boolean z2 = iArr5[i22] != 0;
            this.z = 0;
            if (z2) {
                this.u = i21 + 3;
                this.z = iArr5[i23];
                this.B = f();
                this.C = f();
                this.D = f();
            }
            int i24 = this.v;
            if (i24 == 1 || i24 == 2 || i24 == 4) {
                int i25 = this.u;
                int i26 = i25 + 1;
                this.u = i26;
                int i27 = iArr5[i25];
                this.x = i27;
                this.E = null;
                this.F = null;
                this.y = 0;
                if (i27 == 0) {
                    this.u = i25 + 2;
                    this.y = iArr5[i26];
                } else {
                    for (int i28 = 0; i28 < 6; i28++) {
                        this.j[i28] = f();
                    }
                    int[] iArr6 = this.t;
                    int i29 = this.u;
                    int i30 = i29 + 1;
                    this.u = i30;
                    int i31 = iArr6[i29];
                    if (i31 != 0) {
                        if (i31 < 0 || i31 > (iArr6.length - i30) / 2) {
                            pf6.i("Canvas batch: stops");
                            return;
                        }
                        int[] iArr7 = new int[Math.max(2, i31)];
                        float[] fArr2 = new float[i31 == 1 ? 2 : i31];
                        for (int i32 = 0; i32 < i31; i32++) {
                            float f8 = f();
                            int[] iArr8 = this.t;
                            int i33 = this.u;
                            this.u = i33 + 1;
                            iArr7[i32] = iArr8[i33];
                            fArr2[i32] = Math.max(0.0f, Math.min(1.0f, f8));
                        }
                        if (i31 == 1) {
                            iArr7[1] = iArr7[0];
                            fArr2[0] = 0.0f;
                            fArr2[1] = 1.0f;
                        }
                        this.E = iArr7;
                        this.F = fArr2;
                    }
                }
            }
            this.U = false;
            if (this.v == 4) {
                int[] iArr9 = this.t;
                int i34 = this.u;
                int i35 = i34 + 1;
                this.u = i35;
                this.M = iArr9[i34];
                this.u = i34 + 2;
                int i36 = iArr9[i35];
                if (i36 < 0 || ((i36 + 3) >> 2) > iArr9.length - r7) {
                    pf6.i("Canvas batch: bytes");
                    return;
                }
                byte[] bArr = new byte[i36];
                for (int i37 = 0; i37 < i36; i37++) {
                    bArr[i37] = (byte) (this.t[this.u + (i37 >> 2)] >>> ((i37 & 3) << 3));
                }
                this.u += (i36 + 3) >> 2;
                this.P = new String(bArr, StandardCharsets.UTF_8);
                this.Q = f();
                this.R = f();
                this.S = f();
                this.T = f();
                int[] iArr10 = this.t;
                int i38 = this.u;
                this.u = i38 + 1;
                z = iArr10[i38] != 0;
                this.U = z;
            } else {
                z = false;
            }
            if (this.v == 2 || z) {
                this.I = f();
                int[] iArr11 = this.t;
                int i39 = this.u;
                int i40 = i39 + 1;
                this.u = i40;
                this.G = iArr11[i39];
                this.u = i39 + 2;
                this.H = iArr11[i40];
                this.J = f();
                int[] iArr12 = this.t;
                int i41 = this.u;
                this.u = i41 + 1;
                int i42 = iArr12[i41];
                e(i42);
                this.L = null;
                if (i42 > 0) {
                    this.L = new float[i42];
                    for (int i43 = 0; i43 < i42; i43++) {
                        this.L[i43] = f();
                    }
                }
                this.K = f();
            }
            if (this.v == 5) {
                int i44 = this.u;
                int i45 = i44 + 1;
                this.u = i45;
                this.N = iArr5[i44];
                this.u = i44 + 2;
                this.O = iArr5[i45];
                for (int i46 = 0; i46 < 8; i46++) {
                    this.k[i46] = f();
                }
                int i47 = this.u;
                this.u = i47 + 1;
                this.V = iArr5[i47] != 0;
            }
            if (this.v == 1 && this.x == 0 && this.A == 1.0f && this.w == 0 && this.z == 0) {
                int i48 = this.y;
                Paint paint = this.b;
                paint.setColor(i48);
                this.q.drawPath(this.e, paint);
            } else {
                int i49 = this.z;
                Paint paint2 = this.c;
                if (i49 != 0) {
                    long width = this.o.getWidth();
                    long height = this.o.getHeight();
                    float f9 = this.D / 2.0f;
                    f2 = 255.0f;
                    if ((f9 > 0.5f ? Math.min((f9 - 0.5f) / 0.57735f, 1024.0f) : 0.0f) > 0.0f) {
                        f = 1.0f;
                        f3 = 2.0f;
                        f4 = 0.5f;
                        j = (long) Math.ceil(zzb.f(r3, 0.57735f, 0.5f, 3.0f));
                    } else {
                        f = 1.0f;
                        f3 = 2.0f;
                        f4 = 0.5f;
                        j = 0;
                    }
                    long j3 = j << 1;
                    long j4 = ((height + j3) * (width + j3)) + (width * height);
                    long j5 = this.X;
                    if (j4 <= 1073741824 - j5) {
                        this.X = j5 + j4;
                        Bitmap createBitmap = Bitmap.createBitmap(this.o.getWidth(), this.o.getHeight(), Bitmap.Config.ARGB_8888);
                        c(new Canvas(createBitmap), n6dVar);
                        Paint paint3 = new Paint(1);
                        float f10 = this.D / f3;
                        float min3 = f10 > f4 ? Math.min((f10 - f4) / 0.57735f, 1024.0f) : 0.0f;
                        if (min3 > 0.0f) {
                            paint3.setMaskFilter(new BlurMaskFilter(min3, BlurMaskFilter.Blur.NORMAL));
                        }
                        Bitmap extractAlpha = createBitmap.extractAlpha(paint3, new int[2]);
                        paint2.reset();
                        paint2.setAlpha(Math.round(this.A * 255.0f));
                        b(this.w, paint2);
                        this.q.saveLayer(null, paint2);
                        Paint paint4 = new Paint(1);
                        paint4.setColor(this.z);
                        this.q.drawBitmap(extractAlpha, r5[0] + this.B, r5[1] + this.C, paint4);
                        this.q.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                        this.q.restore();
                        extractAlpha.recycle();
                        createBitmap.recycle();
                    }
                } else {
                    f = 1.0f;
                    f2 = 255.0f;
                }
                if (this.A < f || this.w != 0) {
                    paint2.reset();
                    paint2.setAlpha(Math.round(this.A * f2));
                    b(this.w, paint2);
                    this.q.saveLayer(null, paint2);
                    c(this.q, n6dVar);
                    this.q.restore();
                } else {
                    c(this.q, n6dVar);
                }
            }
        }
        if (i16 > 0) {
            this.q.restore();
        }
    }

    public final synchronized void i() {
        Bitmap bitmap = this.o;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.o = null;
        this.q = null;
        this.p = null;
    }

    public final synchronized Bitmap j() {
        Bitmap copy;
        Bitmap bitmap = this.o;
        if (bitmap == null) {
            return null;
        }
        if (this.s != this.r || (copy = this.p) == null) {
            copy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            this.p = copy;
            this.s = this.r;
        }
        return copy;
    }
}
