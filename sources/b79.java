// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import java.util.HashMap;
import java.util.Random;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class b79 {
    public static final float S;
    public static final float T;
    public static Bitmap U;
    public long A;
    public float B;
    public float C;
    public long E;
    public boolean F;
    public boolean G;
    public Bitmap H;
    public Bitmap J;
    public float[] L;
    public float[] M;
    public float[] N;
    public float[] O;
    public int[] P;
    public int[] Q;
    public short[] R;
    public int l;
    public a79 m;
    public a79 n;
    public long p;
    public boolean[] s;
    public PorterDuffColorFilter z;
    public final float[] a = new float[2400];
    public final float[] b = new float[2400];
    public final float[] c = new float[2400];
    public final float[] d = new float[2400];
    public final float[] e = new float[2400];
    public final float[] f = new float[2400];
    public final float[] g = new float[2400];
    public final float[] h = new float[2400];
    public final float[] i = new float[2400];
    public final float[] j = new float[2400];
    public final byte[] k = new byte[2400];
    public float o = 1.0f;
    public int q = 0;
    public final RectF r = new RectF();
    public final Paint t = new Paint(3);
    public final Paint u = new Paint(1);
    public final Rect v = new Rect();
    public final RectF w = new RectF();
    public final Random x = new Random();
    public int y = -16777216;
    public float D = -1.0f;
    public final Paint I = new Paint(3);
    public final Paint K = new Paint(3);

    static {
        float f;
        float f2;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = 0.5f;
            if (i2 > 1000) {
                break;
            }
            float f3 = i2 / 1000.0f;
            if (p(f3 * 0.467f) >= 0.5f) {
                f = f3;
                break;
            }
            i2++;
        }
        while (true) {
            f2 = 0.8f;
            if (i > 1000) {
                break;
            }
            float f4 = i / 1000.0f;
            if (p(f4 * 0.467f) >= 0.8f) {
                f2 = f4;
                break;
            }
            i++;
        }
        S = f;
        T = f2;
    }

    public static synchronized Bitmap b() {
        Bitmap bitmap;
        synchronized (b79.class) {
            if (U == null) {
                U = Bitmap.createBitmap(384, 48, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(U);
                Paint paint = new Paint(1);
                paint.setColor(-1);
                RectF rectF = new RectF();
                for (int i = 0; i < 8; i++) {
                    rectF.set((i * 48) + 1.5f, 1.5f, (r7 + 48) - 1.5f, 46.5f);
                    float f = (1.0f - ((i * 0.7f) / 7.0f)) * 22.5f;
                    canvas.drawRoundRect(rectF, f, f, paint);
                }
            }
            bitmap = U;
        }
        return bitmap;
    }

    public static a79 c(String str, int i, b74 b74Var, float f, ColorDrawable colorDrawable) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(u54.a, b74Var);
            hashMap.put(u54.c, 0);
            ssb ssbVar = new ssb((byte) 0);
            if (colorDrawable != null) {
                ssbVar.g = colorDrawable;
            }
            a79 a79Var = new a79();
            Bitmap a = ssbVar.a(str, i, i, hashMap, null, f, 0, -1);
            a79Var.b = a.getWidth();
            int i2 = ((bl0) w54.b(str, b74Var, hashMap).f).b;
            a79Var.e = i2;
            a79Var.f = (a79Var.b - 32.0f) / i2;
            int i3 = i2 * i2;
            a79Var.g = new boolean[i3];
            a79Var.h = new float[i3];
            Random random = new Random(str.hashCode());
            for (int i4 = 0; i4 < a79Var.e; i4++) {
                for (int i5 = 0; i5 < a79Var.e; i5++) {
                    float f2 = i5 + 0.5f;
                    float f3 = a79Var.f;
                    int i6 = (int) ((f2 * f3) + 16.0f);
                    int v = (int) op9.v(i4, 0.5f, f3, 16.0f);
                    boolean z = false;
                    for (int i7 = -1; i7 <= 1 && !z; i7++) {
                        z = Color.alpha(a.getPixel(Math.max(0, Math.min(a79Var.b - 1, ((int) ((((float) i7) * a79Var.f) * 0.3f)) + i6)), v)) > 40;
                    }
                    boolean[] zArr = a79Var.g;
                    int i8 = (a79Var.e * i4) + i5;
                    zArr[i8] = z;
                    a79Var.h[i8] = random.nextFloat();
                }
            }
            Bitmap b = b();
            int i9 = a79Var.b;
            a79Var.d = i9 + 2;
            a79Var.a = Bitmap.createBitmap(Math.max(i9, b.getWidth()), a79Var.d + b.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(a79Var.a);
            canvas.drawBitmap(a, 0.0f, 0.0f, (Paint) null);
            canvas.drawBitmap(b, 0.0f, a79Var.d, (Paint) null);
            a.recycle();
            a79Var.a.prepareToDraw();
            Rect rect = a79Var.c;
            int i10 = a79Var.b;
            rect.set(0, 0, i10, i10);
            int i11 = ssbVar.e;
            a79Var.k = i11;
            int round = Math.round(i11 / a79Var.f) + 2;
            int i12 = (a79Var.e - round) / 2;
            a79Var.i = i12;
            a79Var.j = i12 + round;
            return a79Var;
        } catch (Exception unused) {
            return null;
        }
    }

    public static int d(float f) {
        return Math.max(0, Math.min(dv7.d4, Math.round(f * 255.0f)));
    }

    public static float h(a79 a79Var, float f) {
        float f2 = 1.0f - f;
        return op9.v(a79Var.e, 6.0f, 1.0f - (((f2 * 0.45f) + 0.55f) * (f2 * f2)), -1.5f);
    }

    public static boolean i(a79 a79Var, int i, int i2) {
        if (i < 7 && i2 < 7) {
            return true;
        }
        int i3 = a79Var.e;
        if (i < i3 - 7 || i2 >= 7) {
            return i < 7 && i2 >= i3 - 7;
        }
        return true;
    }

    public static float j(float f) {
        return f <= 0.0031308f ? f * 12.92f : (((float) Math.pow(f, 0.4166666567325592d)) * 1.055f) - 0.055f;
    }

    public static int k(float f, int i, int i2) {
        if (f <= 0.0f) {
            return i;
        }
        if (f >= 1.0f) {
            return i2;
        }
        float q = q(Color.red(i) / 255.0f);
        float q2 = q(Color.green(i) / 255.0f);
        float q3 = q(Color.blue(i) / 255.0f);
        float q4 = q(Color.red(i2) / 255.0f);
        float q5 = q(Color.green(i2) / 255.0f);
        float q6 = q(Color.blue(i2) / 255.0f);
        float f2 = q3 * 0.051445995f;
        float cbrt = (float) Math.cbrt(f2 + (q2 * 0.53633255f) + (q * 0.41222146f));
        float f3 = q3 * 0.10739696f;
        float cbrt2 = (float) Math.cbrt(f3 + (q2 * 0.6806995f) + (q * 0.2119035f));
        float f4 = q3 * 0.6299787f;
        float cbrt3 = (float) Math.cbrt(f4 + (q2 * 0.28171885f) + (q * 0.08830246f));
        float f5 = 0.051445995f * q6;
        float cbrt4 = (float) Math.cbrt(f5 + (0.53633255f * q5) + (0.41222146f * q4));
        float f6 = 0.10739696f * q6;
        float cbrt5 = (float) Math.cbrt(f6 + (0.6806995f * q5) + (0.2119035f * q4));
        float f7 = q6 * 0.6299787f;
        float cbrt6 = (float) Math.cbrt(f7 + (q5 * 0.28171885f) + (q4 * 0.08830246f));
        float A = bh4.A(cbrt4, cbrt, f, cbrt);
        float A2 = bh4.A(cbrt5, cbrt2, f, cbrt2);
        float A3 = bh4.A(cbrt6, cbrt3, f, cbrt3);
        float f8 = A * A * A;
        float f9 = A2 * A2 * A2;
        float f10 = A3 * A3 * A3;
        return Color.argb((int) (((Color.alpha(i2) - Color.alpha(i)) * f) + Color.alpha(i)), d(j((0.23096994f * f10) + ((4.0767417f * f8) - (3.3077116f * f9)))), d(j(((2.6097574f * f9) + ((-1.268438f) * f8)) - (0.34131938f * f10))), d(j((f10 * 1.7076147f) + ((f8 * (-0.0041960864f)) - (f9 * 0.7034186f)))));
    }

    public static float l(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f < 0.6f) {
            float f2 = 1.0f - (f / 0.6f);
            return (1.0f - ((f2 * f2) * f2)) * 1.08f;
        }
        float f3 = (f - 0.6f) / 0.4f;
        return 1.08f - ((3.0f - (f3 * 2.0f)) * ((0.08f * f3) * f3));
    }

    public static void m(a79 a79Var) {
        int i;
        int i2;
        if (a79Var.m == null) {
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= a79Var.e) {
                    break;
                }
                for (int i5 = 0; i5 < a79Var.e; i5++) {
                    int i6 = a79Var.i;
                    if (i5 < i6 || i5 >= (i2 = a79Var.j) || i3 < i6 || i3 >= i2) {
                        i4++;
                    }
                }
                i3++;
            }
            a79Var.l = i4;
            a79Var.m = new float[i4];
            a79Var.n = new float[i4];
            a79Var.o = new float[i4];
            a79Var.p = new boolean[i4];
            a79Var.q = new int[i4 << 2];
            float f = 1.4142f * ((r4 - 1) / 2.0f);
            int i7 = 0;
            for (int i8 = 0; i8 < a79Var.e; i8++) {
                int i9 = 0;
                while (true) {
                    int i10 = a79Var.e;
                    if (i9 < i10) {
                        int i11 = a79Var.i;
                        if (i9 < i11 || i9 >= (i = a79Var.j) || i8 < i11 || i8 >= i) {
                            int i12 = (i10 * i8) + i9;
                            float hypot = ((float) Math.hypot(r8 - r2, r11 - r2)) / f;
                            float f2 = a79Var.h[i12] * 3.17f;
                            float floor = f2 - ((float) Math.floor(f2));
                            boolean i13 = i(a79Var, i9, i8);
                            float[] fArr = a79Var.m;
                            float f3 = a79Var.f;
                            fArr[i7] = ((i9 + 0.5f) * f3) + 16.0f;
                            a79Var.n[i7] = op9.v(i8, 0.5f, f3, 16.0f);
                            float f4 = hypot * 0.5f;
                            a79Var.o[i7] = i13 ? f4 * 0.85f : f4 + (floor * 0.06f);
                            a79Var.p[i7] = a79Var.g[i12];
                            int[] iArr = a79Var.q;
                            int i14 = i7 << 2;
                            iArr[i14] = i9;
                            iArr[i14 + 1] = i8;
                            i7++;
                        }
                        i9++;
                    }
                }
            }
        }
    }

    public static void n(float[] fArr, float[] fArr2, int[] iArr, int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, int i2) {
        int i3 = i << 3;
        fArr[i3] = f;
        int i4 = i3 + 1;
        fArr[i4] = f2;
        int i5 = i3 + 2;
        fArr[i5] = f3;
        int i6 = i3 + 3;
        fArr[i6] = f2;
        int i7 = i3 + 4;
        fArr[i7] = f3;
        int i8 = i3 + 5;
        fArr[i8] = f4;
        int i9 = i3 + 6;
        fArr[i9] = f;
        int i10 = i3 + 7;
        fArr[i10] = f4;
        fArr2[i3] = f5;
        fArr2[i4] = f6;
        fArr2[i5] = f7;
        fArr2[i6] = f6;
        fArr2[i7] = f7;
        fArr2[i8] = f8;
        fArr2[i9] = f5;
        fArr2[i10] = f8;
        int i11 = i << 2;
        iArr[i11] = i2;
        iArr[i11 + 1] = i2;
        iArr[i11 + 2] = i2;
        iArr[i11 + 3] = i2;
    }

    public static float p(float f) {
        double d = f;
        double d2 = 4.417382225408931d * d;
        return (float) Math.min(1.0d, (1.0d - (((Math.sin(d2) * 2.0647416048350564d) + Math.cos(d2)) * Math.exp((-9.120752865260691d) * d))) * 1.02d);
    }

    public static float q(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public final void a(a79 a79Var) {
        this.m = a79Var;
        this.n = null;
        this.q = 2;
        this.o = 0.0f;
        this.p = 0L;
        this.E = 0L;
        this.F = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:175:0x031d, code lost:
    
        r7 = r7 + 1;
        r5 = r91;
        r9 = 2400;
        r15 = 1.0f;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x09af  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x084c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x097a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0990  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x09ab  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x09bd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x09e5  */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r5v51, types: [int] */
    /* JADX WARN: Type inference failed for: r5v97 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(Canvas canvas, float f, float f2, float f3) {
        float f4;
        float f5;
        byte[] bArr;
        float f6;
        Canvas canvas2;
        float f7;
        b79 b79Var;
        Canvas canvas3;
        float f8;
        boolean z;
        RectF rectF;
        float f9;
        float f10;
        float f11;
        float f12;
        a79 a79Var;
        Paint paint;
        Paint paint2;
        Rect rect;
        a79 a79Var2;
        RectF rectF2;
        float f13;
        float f14;
        int i;
        Rect rect2;
        float f15;
        float f16;
        float f17;
        float f18;
        a79 a79Var3;
        Random random;
        int i2;
        ?? r5;
        a79 a79Var4;
        float f19;
        float f20;
        float f21;
        int i3;
        float f22;
        int i4;
        int i5;
        int i6;
        float f23;
        float f24;
        float x;
        float f25;
        float f26;
        float f27;
        float f28;
        float M;
        float max;
        long currentTimeMillis = System.currentTimeMillis();
        float min = this.A == 0 ? 0.016f : Math.min(0.05f, (currentTimeMillis - r3) / 1000.0f);
        this.A = currentTimeMillis;
        if (this.m != null) {
            float f29 = 1.0f;
            if (this.q == 2 && this.o < 1.0f && canvas.isHardwareAccelerated() && (Build.VERSION.SDK_INT < 29 || bna.o() != 2)) {
                if (this.p == 0) {
                    this.p = currentTimeMillis;
                }
                this.o = 1.0f;
                this.F = false;
            }
            int i7 = this.q;
            long j = 450;
            if (i7 != 1 && i7 == 2) {
                j = 380;
            }
            float f30 = this.o;
            if (f30 < 1.0f && this.p == 0) {
                this.p = currentTimeMillis;
            }
            if (i7 != 2 || (this.D < 0.0f && !this.F)) {
                f4 = 0.01f;
                if (f30 < 1.0f) {
                    this.o = Math.min(1.0f, (currentTimeMillis - this.p) / j);
                }
            } else {
                long j2 = this.E;
                if (j2 == 0) {
                    this.E = currentTimeMillis;
                    j2 = currentTimeMillis;
                }
                this.F = true;
                long j3 = currentTimeMillis - j2;
                float[] fArr = qqd.b;
                float min2 = Math.min(1.0f, j3 / Math.max(100.0f, fArr[51]));
                float f31 = fArr[53] / 100.0f;
                if (f31 > 0.01f) {
                    float f32 = S;
                    min2 = min2 < f31 ? (min2 * f32) / f31 : (((1.0f - f32) * (min2 - f31)) / Math.max(0.01f, 1.0f - f31)) + f32;
                }
                float p = p(min2 * 0.467f);
                float f33 = fArr[52];
                if (f33 > 0.0f) {
                    float f34 = T;
                    if (min2 > f34) {
                        float p2 = p(f34 * 0.467f);
                        float f35 = 1.0f - f34;
                        f4 = 0.01f;
                        float min3 = Math.min(((p((f34 + 0.002f) * 0.467f) - p2) / 0.002f) * f35, (1.0f - p2) * 3.0f);
                        float f36 = (min2 - f34) / f35;
                        float f37 = f36 * f36;
                        float f38 = f37 * f36;
                        float f39 = f37 * 3.0f;
                        p = ((((((f38 * (-2.0f)) + f39) * 1.0f) + ((((f38 - (f37 * 2.0f)) + f36) * min3) + ((((f38 * 2.0f) - f39) + 1.0f) * p2))) - p) * f33) + p;
                        max = Math.max(f30, min2 < 1.0f ? 1.0f : Math.min(1.0f, p));
                        this.o = max;
                        if (max >= 1.0f) {
                            this.F = false;
                        }
                    }
                }
                f4 = 0.01f;
                max = Math.max(f30, min2 < 1.0f ? 1.0f : Math.min(1.0f, p));
                this.o = max;
                if (max >= 1.0f) {
                }
            }
            PorterDuffColorFilter porterDuffColorFilter = this.z;
            Paint paint3 = this.t;
            paint3.setColorFilter(porterDuffColorFilter);
            float f40 = f3 / 2.0f;
            this.B = f + f40;
            this.C = f2 + f40;
            int i8 = this.q;
            RectF rectF3 = this.w;
            float[] fArr2 = this.j;
            float[] fArr3 = this.i;
            float[] fArr4 = this.h;
            float[] fArr5 = this.g;
            float[] fArr6 = this.f;
            float[] fArr7 = this.d;
            float[] fArr8 = this.c;
            float[] fArr9 = this.e;
            float[] fArr10 = this.b;
            float[] fArr11 = this.a;
            byte[] bArr2 = this.k;
            if (i8 == 2) {
                float f41 = this.o;
                if (f41 < 1.0f) {
                    f6 = 0.3f;
                    bArr = bArr2;
                    f(canvas, this.m, f, f2, f3, f41);
                    b79Var = this;
                    canvas3 = canvas;
                    f12 = 0.0f;
                    rectF = rectF3;
                    f9 = min;
                    f10 = 1.6f;
                    f11 = 255.0f;
                    i6 = b79Var.l - 1;
                    while (i6 >= 0) {
                        float f42 = fArr5[i6] + f9;
                        fArr5[i6] = f42;
                        if (f42 >= fArr6[i6]) {
                            int i9 = b79Var.l - 1;
                            b79Var.l = i9;
                            fArr11[i6] = fArr11[i9];
                            fArr10[i6] = fArr10[i9];
                            fArr8[i6] = fArr8[i9];
                            fArr7[i6] = fArr7[i9];
                            fArr9[i6] = fArr9[i9];
                            fArr6[i6] = fArr6[i9];
                            fArr5[i6] = fArr5[i9];
                            fArr4[i6] = fArr4[i9];
                            fArr3[i6] = fArr3[i9];
                            fArr2[i6] = fArr2[i9];
                            bArr[i6] = bArr[i9];
                        } else {
                            boolean isNaN = Float.isNaN(fArr2[i6]);
                            RectF rectF4 = b79Var.r;
                            Paint paint4 = b79Var.u;
                            if (isNaN) {
                                fArr7[i6] = fArr7[i6] - (bm.M(20.0f) * f9);
                                float f43 = fArr8[i6];
                                f23 = f9;
                                fArr8[i6] = kwb.B(f23, 2.4f, 1.0f, f43);
                                fArr7[i6] = kwb.B(f23, 3.0f, 1.0f, fArr7[i6]);
                                if (!rectF4.isEmpty() && fArr10[i6] < rectF4.top - bm.M(56.0f)) {
                                    fArr7[i6] = fArr7[i6] * 0.85f;
                                }
                            } else if (fArr5[i6] < f12) {
                                paint4.setColor(b79Var.y);
                                paint4.setAlpha(dv7.d4);
                                float f44 = fArr9[i6];
                                float f45 = fArr11[i6];
                                float f46 = f44 / 2.0f;
                                float f47 = fArr10[i6];
                                rectF.set(f45 - f46, f47 - f46, f45 + f46, f47 + f46);
                                float f48 = f44 * f6;
                                canvas3.drawRoundRect(rectF, f48, f48, paint4);
                            } else {
                                float max2 = Math.max(f12, 1.0f - (f9 * 6.5f));
                                fArr8[i6] = fArr8[i6] * max2;
                                fArr7[i6] = (fArr7[i6] * max2) - (bm.M(260.0f) * f9);
                                f23 = f9;
                            }
                            fArr11[i6] = (fArr8[i6] * f23) + fArr11[i6];
                            fArr10[i6] = (fArr7[i6] * f23) + fArr10[i6];
                            fArr4[i6] = (fArr3[i6] * f23) + fArr4[i6];
                            float f49 = fArr5[i6] / fArr6[i6];
                            if (isNaN) {
                                f24 = 56.0f;
                                if (f49 < 0.08f) {
                                    f25 = f49 / 0.08f;
                                    x = f25;
                                    if (isNaN) {
                                    }
                                    f26 = 1.0f;
                                    float f50 = f26 - f49;
                                    float f51 = fArr9[i6] * (f26 - ((f26 - (f50 * f50)) * (!isNaN ? 0.35f : 0.85f)));
                                    if (bArr[i6] == 2) {
                                    }
                                } else {
                                    x = bh4.x(f49, 0.08f, 0.92f, 1.0f);
                                    if (isNaN) {
                                    }
                                    f26 = 1.0f;
                                    float f502 = f26 - f49;
                                    float f512 = fArr9[i6] * (f26 - ((f26 - (f502 * f502)) * (!isNaN ? 0.35f : 0.85f)));
                                    if (bArr[i6] == 2) {
                                    }
                                }
                            } else if (f49 < 0.35f) {
                                f24 = 56.0f;
                                x = 1.0f;
                                if (isNaN && !rectF4.isEmpty()) {
                                    M = (rectF4.top - bm.M(f24)) - fArr10[i6];
                                    if (M > 0.0f) {
                                        f26 = 1.0f;
                                        x *= Math.max(0.0f, 1.0f - (M / bm.M(24.0f)));
                                        float f5022 = f26 - f49;
                                        float f5122 = fArr9[i6] * (f26 - ((f26 - (f5022 * f5022)) * (!isNaN ? 0.35f : 0.85f)));
                                        if (bArr[i6] == 2) {
                                            paint4.setColor(-1);
                                            float f52 = x * f11;
                                            paint4.setAlpha((int) (f52 * 0.9f));
                                            canvas3.drawCircle(fArr11[i6], fArr10[i6], f5122, paint4);
                                            paint4.setAlpha((int) (f52 * 0.22f));
                                            canvas3.drawCircle(fArr11[i6], fArr10[i6], f5122 * 2.6f, paint4);
                                        } else {
                                            if (rectF4.isEmpty()) {
                                                f27 = 0.0f;
                                                f28 = 0.0f;
                                            } else {
                                                float f53 = rectF4.left;
                                                float f54 = fArr11[i6];
                                                f27 = 0.0f;
                                                float max3 = Math.max(f53 - f54, Math.max(0.0f, f54 - rectF4.right));
                                                float f55 = rectF4.top;
                                                float f56 = fArr10[i6];
                                                f28 = Math.min(1.0f, Math.max(max3, Math.max(f55 - f56, Math.max(0.0f, f56 - rectF4.bottom))) / bm.M(36.0f));
                                            }
                                            int i10 = b79Var.y;
                                            if (f28 > f27) {
                                                i10 = k(f28, i10, -1);
                                            }
                                            paint4.setColor(i10);
                                            paint4.setAlpha((int) (x * f11));
                                            canvas3.save();
                                            canvas3.rotate(fArr4[i6], fArr11[i6], fArr10[i6]);
                                            float f57 = fArr11[i6];
                                            float f58 = f5122 / 2.0f;
                                            float f59 = fArr10[i6];
                                            rectF.set(f57 - f58, f59 - f58, f57 + f58, f59 + f58);
                                            float f60 = f5122 * f6;
                                            canvas3.drawRoundRect(rectF, f60, f60, paint4);
                                            if (bArr[i6] == 1) {
                                                float sin = (float) Math.sin(Math.min(1.0f, f49 * f10) * 3.141592653589793d);
                                                paint4.setColor(-1);
                                                paint4.setAlpha((int) (x * 200.0f * sin));
                                                canvas3.drawRoundRect(rectF, f60, f60, paint4);
                                            }
                                            canvas3.restore();
                                        }
                                    }
                                }
                                f26 = 1.0f;
                                float f50222 = f26 - f49;
                                float f51222 = fArr9[i6] * (f26 - ((f26 - (f50222 * f50222)) * (!isNaN ? 0.35f : 0.85f)));
                                if (bArr[i6] == 2) {
                                }
                            } else {
                                f25 = bh4.x(f49, 0.35f, 0.65f, 1.0f);
                                f24 = 56.0f;
                                x = f25;
                                if (isNaN) {
                                    M = (rectF4.top - bm.M(f24)) - fArr10[i6];
                                    if (M > 0.0f) {
                                    }
                                }
                                f26 = 1.0f;
                                float f502222 = f26 - f49;
                                float f512222 = fArr9[i6] * (f26 - ((f26 - (f502222 * f502222)) * (!isNaN ? 0.35f : 0.85f)));
                                if (bArr[i6] == 2) {
                                }
                            }
                            i6--;
                            f9 = f23;
                            f12 = 0.0f;
                        }
                        f23 = f9;
                        i6--;
                        f9 = f23;
                        f12 = 0.0f;
                    }
                }
                f5 = 3.0f;
                f6 = 0.3f;
                canvas2 = canvas;
                bArr = bArr2;
            } else {
                f5 = 3.0f;
                bArr = bArr2;
                f6 = 0.3f;
                canvas2 = canvas;
            }
            float f61 = f;
            int i11 = 2400;
            Random random2 = this.x;
            float f62 = f5;
            float f63 = 0.5f;
            float f64 = 16.0f;
            if (i8 != 1 || (a79Var4 = this.n) == null) {
                f7 = f2;
                b79Var = this;
                canvas3 = canvas2;
                f8 = f61;
                z = true;
            } else {
                z = true;
                if (this.o < 1.0f) {
                    if (this.G) {
                        this.G = false;
                        float f65 = f3 / a79Var4.b;
                        int i12 = 0;
                        loop1: while (i12 < a79Var4.e) {
                            int i13 = 0;
                            f19 = 0.45f;
                            while (true) {
                                int i14 = a79Var4.e;
                                if (i13 < i14) {
                                    if (a79Var4.g[(i14 * i12) + i13] && ((i13 < (i4 = a79Var4.i) || i13 >= (i5 = a79Var4.j) || i12 < i4 || i12 >= i5) && random2.nextFloat() >= 0.4f)) {
                                        int i15 = this.l;
                                        if (i15 >= i11) {
                                            i15 = -1;
                                        } else {
                                            this.l = i15 + 1;
                                        }
                                        if (i15 < 0) {
                                            break loop1;
                                        }
                                        float f66 = a79Var4.f;
                                        float i16 = nq1.i(i13 + 0.5f, f66, f64, f65, f61);
                                        f22 = f64;
                                        float f67 = ((((i12 + 0.5f) * f66) + f22) * f65) + f2;
                                        float f68 = i16 - this.B;
                                        float max4 = Math.max(f29, Math.abs(f68));
                                        f21 = f65;
                                        float nextFloat = (random2.nextFloat() * bm.M(900.0f)) + bm.M(1000.0f);
                                        i3 = i13;
                                        float radians = (float) Math.toRadians((random2.nextFloat() - 0.5f) * 36.0f);
                                        bArr[i15] = (byte) (random2.nextFloat() < 0.12f ? 1 : 0);
                                        fArr11[i15] = i16;
                                        fArr10[i15] = f67;
                                        fArr9[i15] = ((random2.nextFloat() * 0.6f) + 0.7f) * a79Var4.f * f21;
                                        double d = radians;
                                        fArr8[i15] = (Math.min(1.0f, max4 / (f3 * 0.5f)) * Math.signum(f68) * nextFloat * 0.18f) + (((float) Math.sin(d)) * nextFloat);
                                        fArr7[i15] = (-((float) Math.cos(d))) * nextFloat;
                                        fArr6[i15] = js8.e(random2, 0.06f, 0.24f);
                                        fArr5[i15] = (-(((a79Var4.e - 1) - i12) / 4)) * 0.018f;
                                        fArr4[i15] = random2.nextFloat() * 90.0f;
                                        fArr3[i15] = (random2.nextFloat() - 0.5f) * 720.0f;
                                        fArr2[i15] = 1.0f;
                                    } else {
                                        f21 = f65;
                                        i3 = i13;
                                        f22 = f64;
                                    }
                                    i13 = i3 + 1;
                                    f61 = f;
                                    f64 = f22;
                                    f65 = f21;
                                    i11 = 2400;
                                    f29 = 1.0f;
                                }
                            }
                        }
                    }
                    f19 = 0.45f;
                    float max5 = Math.max(0.0f, this.o / 0.92f);
                    if (max5 > 0.0f) {
                        if (max5 >= 1.0f) {
                            f20 = 1.0f;
                        } else if (max5 < f19) {
                            float f69 = 1.0f - (max5 / f19);
                            f20 = ((1.0f - (f69 * f69)) * 0.12f) + 0.92f;
                        } else {
                            float f70 = (max5 - f19) / 0.55f;
                            f20 = 1.04f - ((f62 - (f70 * 2.0f)) * ((0.04f * f70) * f70));
                        }
                        canvas2.save();
                        canvas2.scale(f20, f20, this.B, this.C);
                        Canvas canvas4 = canvas2;
                        f(canvas4, this.m, f, f2, f3, max5);
                        b79Var = this;
                        canvas3 = canvas4;
                        canvas3.restore();
                    } else {
                        b79Var = this;
                        canvas3 = canvas2;
                    }
                    rectF = rectF3;
                    f9 = min;
                    f10 = 1.6f;
                    f11 = 255.0f;
                    f12 = 0.0f;
                    i6 = b79Var.l - 1;
                    while (i6 >= 0) {
                    }
                }
                f7 = f2;
                b79Var = this;
                canvas3 = canvas2;
                f8 = f61;
            }
            float f71 = 16.0f;
            float f72 = 0.45f;
            if (b79Var.o >= 1.0f || (a79Var = b79Var.n) == null) {
                float f73 = f7;
                rectF = rectF3;
                f9 = min;
                float f74 = f8;
                f10 = 1.6f;
                f11 = 255.0f;
                f12 = 0.0f;
                a79 a79Var5 = b79Var.m;
                int i17 = a79Var5.b;
                rectF.set(f74, f73, f74 + f3, f73 + f3);
                canvas3.drawBitmap(a79Var5.a, a79Var5.c, rectF, paint3);
            } else {
                a79 a79Var6 = b79Var.m;
                m(a79Var);
                m(a79Var6);
                Rect rect3 = a79Var6.c;
                b79Var.g(Math.max(a79Var.l, a79Var6.l));
                Bitmap bitmap = b79Var.H;
                Bitmap bitmap2 = a79Var.a;
                Paint paint5 = b79Var.I;
                if (bitmap != bitmap2) {
                    Bitmap bitmap3 = a79Var.a;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint5.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                    b79Var.H = a79Var.a;
                }
                Bitmap bitmap4 = b79Var.J;
                Bitmap bitmap5 = a79Var6.a;
                Paint paint6 = b79Var.K;
                if (bitmap4 != bitmap5) {
                    Bitmap bitmap6 = a79Var6.a;
                    Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                    paint6.setShader(new BitmapShader(bitmap6, tileMode2, tileMode2));
                    b79Var.J = a79Var6.a;
                }
                float h = h(a79Var, b79Var.o);
                float h2 = h(a79Var6, b79Var.o);
                float f75 = f3 / a79Var.b;
                float f76 = f3 / a79Var6.b;
                int i18 = 0;
                int i19 = 0;
                while (true) {
                    paint = paint5;
                    if (i18 >= a79Var.l) {
                        break;
                    }
                    if (a79Var.p[i18]) {
                        int[] iArr = a79Var.q;
                        int i20 = i18 << 2;
                        int i21 = iArr[i20];
                        int i22 = iArr[i20 + 1];
                        i = i18;
                        int i23 = (i22 * a79Var.e) + i21;
                        float f77 = (a79Var.h[i23] * 3.2f) + ((r7 - 1) - i22);
                        if (h > f77) {
                            boolean[] zArr = b79Var.s;
                            if (zArr[i23]) {
                                rect2 = rect3;
                                f15 = f76;
                            } else {
                                zArr[i23] = z;
                                float f78 = i21 + 0.5f;
                                float f79 = a79Var.f;
                                f16 = min;
                                float f80 = f71;
                                float i24 = nq1.i(f78, f79, f80, f75, f8);
                                float f81 = ((((i22 + 0.5f) * f79) + f80) * f75) + f7;
                                float f82 = f79 * f75;
                                float f83 = i24 - b79Var.B;
                                float f84 = f81 - b79Var.C;
                                rect2 = rect3;
                                f15 = f76;
                                float max6 = Math.max(1.0f, (float) Math.hypot(f83, f84));
                                float f85 = f83 / max6;
                                float f86 = f84 / max6;
                                float nextFloat2 = random2.nextFloat();
                                int i25 = (nextFloat2 > 0.12f ? 1 : (nextFloat2 == 0.12f ? 0 : -1));
                                int i26 = i25 < 0 ? 2 : nextFloat2 < 0.7f ? 3 : 5;
                                int i27 = 0;
                                while (i27 < i26) {
                                    int i28 = i26;
                                    int i29 = b79Var.l;
                                    int i30 = i25;
                                    if (i29 >= 2400) {
                                        i29 = -1;
                                    } else {
                                        b79Var.l = i29 + 1;
                                    }
                                    if (i29 < 0) {
                                        break;
                                    }
                                    boolean z2 = (i27 <= 0 || random2.nextFloat() >= f6) ? false : z;
                                    if (z2) {
                                        i2 = i29;
                                        r5 = 2;
                                    } else if (random2.nextFloat() < 0.14f) {
                                        i2 = i29;
                                        r5 = z;
                                    } else {
                                        i2 = i29;
                                        r5 = 0;
                                    }
                                    bArr[i2] = (byte) r5;
                                    fArr11[i2] = ((random2.nextFloat() - 0.5f) * f82 * 0.5f) + i24;
                                    fArr10[i2] = ((random2.nextFloat() - 0.5f) * f82 * 0.5f) + f81;
                                    if (z2) {
                                        fArr9[i2] = bm.O((random2.nextFloat() * 0.9f) + 0.9f);
                                    } else if (i27 != 0 || i30 >= 0) {
                                        fArr9[i2] = ((random2.nextFloat() * 0.55f) + f6) * f82;
                                    } else {
                                        fArr9[i2] = ((random2.nextFloat() * f72) + 1.25f) * f82;
                                    }
                                    float nextFloat3 = (random2.nextFloat() * bm.M(150.0f)) + bm.M(110.0f);
                                    float f87 = f72;
                                    float f88 = f86;
                                    float f89 = f81;
                                    float e = js8.e(random2, 0.35f, f87);
                                    fArr8[i2] = ((random2.nextFloat() - 0.5f) * bm.M(90.0f)) + (f85 * nextFloat3 * e);
                                    fArr7[i2] = j07.B(1.0f, e, nextFloat3, (f88 * nextFloat3) * e) - bm.M(30.0f);
                                    fArr6[i2] = js8.e(random2, 0.2f, f6);
                                    fArr5[i2] = 0.0f;
                                    fArr4[i2] = random2.nextFloat() * 90.0f;
                                    fArr3[i2] = (random2.nextFloat() - 0.5f) * 720.0f;
                                    fArr2[i2] = Float.NaN;
                                    i27++;
                                    f86 = f88;
                                    i26 = i28;
                                    i25 = i30;
                                    f81 = f89;
                                    f72 = 0.45f;
                                }
                                a79Var3 = a79Var;
                                random = random2;
                                i18 = i + 1;
                                a79Var = a79Var3;
                                paint5 = paint;
                                min = f16;
                                rect3 = rect2;
                                f76 = f15;
                                random2 = random;
                                f6 = 0.3f;
                                f72 = 0.45f;
                                f71 = 16.0f;
                            }
                        } else {
                            rect2 = rect3;
                            f15 = f76;
                            f16 = min;
                            float min4 = 1.0f - Math.min(1.0f, (f77 - h) / 2.2f);
                            if (min4 > 0.0f) {
                                f17 = min4;
                                f18 = bm.O(1.4f) * ((float) Math.sin((b79Var.o * 60.0f) + (i22 * 7) + (i21 * 13))) * f17;
                            } else {
                                f17 = min4;
                                f18 = 0.0f;
                            }
                            float O = bm.O(1.5f) * (-f17);
                            float f90 = i21;
                            float f91 = a79Var.f;
                            float f92 = (f90 * f91) + 16.0f;
                            float f93 = (i22 * f91) + 16.0f;
                            a79Var3 = a79Var;
                            float f94 = f92 + f91;
                            float f95 = f91 + f93;
                            random = random2;
                            n(b79Var.L, b79Var.M, b79Var.P, i19, lu2.g(f92, f75, f8, f18), lu2.g(f93, f75, f7, O), lu2.g(f94, f75, f8, f18), lu2.g(f95, f75, f7, O), f92, f93, f94, f95, (((int) kwb.B(f17, 0.25f, 1.0f, 255.0f)) << 24) | b79Var.o());
                            i19++;
                            i18 = i + 1;
                            a79Var = a79Var3;
                            paint5 = paint;
                            min = f16;
                            rect3 = rect2;
                            f76 = f15;
                            random2 = random;
                            f6 = 0.3f;
                            f72 = 0.45f;
                            f71 = 16.0f;
                        }
                    } else {
                        rect2 = rect3;
                        f15 = f76;
                        i = i18;
                    }
                    f16 = min;
                    a79Var3 = a79Var;
                    random = random2;
                    i18 = i + 1;
                    a79Var = a79Var3;
                    paint5 = paint;
                    min = f16;
                    rect3 = rect2;
                    f76 = f15;
                    random2 = random;
                    f6 = 0.3f;
                    f72 = 0.45f;
                    f71 = 16.0f;
                }
                Rect rect4 = rect3;
                float f96 = f76;
                f9 = min;
                f12 = 0.0f;
                float f97 = 3.2f;
                boolean z3 = z;
                int i31 = 0;
                int i32 = 0;
                while (i31 < a79Var6.l) {
                    if (a79Var6.p[i31]) {
                        int[] iArr2 = a79Var6.q;
                        int i33 = i31 << 2;
                        int i34 = iArr2[i33];
                        int i35 = iArr2[i33 + 1];
                        float g = lu2.g(a79Var6.h[(i35 * a79Var6.e) + i34], f97, (r7 - 1) - i35, 1.6f);
                        if (h2 <= g) {
                            f14 = f96;
                            z3 = false;
                            f97 = 3.2f;
                        } else {
                            float min5 = Math.min(1.0f, (h2 - g) / 2.4f);
                            float f98 = a79Var6.f;
                            float f99 = (i34 * f98) + 16.0f;
                            float f100 = (i35 * f98) + 16.0f;
                            float f101 = f99 + f98;
                            float f102 = f100 + f98;
                            float f103 = min5 - 1.0f;
                            f97 = 3.2f;
                            float f104 = (((f103 * 2.2f * f103) + (f103 * 3.2f * f103 * f103) + 1.0f) * 0.65f) + 0.35f;
                            if (min5 >= 1.0f || (min5 > 0.4f && Math.abs(f104 - 1.0f) < f4)) {
                                f14 = f96;
                                n(b79Var.N, b79Var.O, b79Var.Q, i32, (f99 * f14) + f8, (f100 * f14) + f7, (f101 * f14) + f8, (f102 * f14) + f7, f99, f100, f101, f102, b79Var.o() | (-16777216));
                                i32++;
                            } else {
                                float f105 = ((f99 + f101) * f63 * f96) + f8;
                                float f106 = ((f100 + f102) * f63 * f96) + f7;
                                f14 = f96;
                                float C = kwb.C(a79Var6.f, f63, f14, f104);
                                n(b79Var.N, b79Var.O, b79Var.Q, i32, f105 - C, f106 - C, f105 + C, f106 + C, f99, f100, f101, f102, (((int) (Math.min(1.0f, min5 * 2.5f) * 255.0f)) << 24) | b79Var.o());
                                i32++;
                                z3 = false;
                            }
                        }
                    } else {
                        f14 = f96;
                    }
                    i31++;
                    f96 = f14;
                    f63 = 0.5f;
                }
                float f107 = f96;
                f11 = 255.0f;
                if (i19 == 0 && z3) {
                    b79Var.o = 1.0f;
                    rectF3.set(f8, f7, f8 + f3, f7 + f3);
                    canvas3.drawBitmap(a79Var6.a, rect4, rectF3, paint3);
                    rectF = rectF3;
                    f10 = 1.6f;
                    f6 = 0.3f;
                } else {
                    if (i19 > 0) {
                        a79Var2 = a79Var6;
                        f13 = f107;
                        paint2 = paint3;
                        rectF2 = rectF3;
                        rect = rect4;
                        f10 = 1.6f;
                        f6 = 0.3f;
                        canvas3.drawVertices(Canvas.VertexMode.TRIANGLES, i19 << 3, b79Var.L, 0, b79Var.M, 0, b79Var.P, 0, b79Var.R, 0, i19 * 6, paint);
                    } else {
                        paint2 = paint3;
                        rect = rect4;
                        a79Var2 = a79Var6;
                        rectF2 = rectF3;
                        f13 = f107;
                        f10 = 1.6f;
                        f6 = 0.3f;
                    }
                    if (i32 > 0) {
                        canvas3 = canvas;
                        canvas3.drawVertices(Canvas.VertexMode.TRIANGLES, i32 << 3, b79Var.N, 0, b79Var.O, 0, b79Var.Q, 0, b79Var.R, 0, i32 * 6, paint6);
                    } else {
                        canvas3 = canvas;
                    }
                    float f108 = a79Var2.i;
                    float f109 = a79Var2.f;
                    float z4 = kwb.z(f108, f109, 16.0f, f13);
                    float z5 = kwb.z(a79Var2.j, f109, 16.0f, f13);
                    canvas3.save();
                    canvas3.clipRect(z4 + f, z4 + f2, z5 + f, z5 + f2);
                    rectF = rectF2;
                    rectF.set(f, f2, f + f3, f2 + f3);
                    canvas3.drawBitmap(a79Var2.a, rect, rectF, paint2);
                    canvas3.restore();
                }
            }
            i6 = b79Var.l - 1;
            while (i6 >= 0) {
            }
        }
    }

    public final void f(Canvas canvas, a79 a79Var, float f, float f2, float f3, float f4) {
        float f5;
        float f6;
        Paint paint;
        float h;
        int i;
        float f7;
        float f8;
        float f9;
        float f10;
        float x;
        b79 b79Var = this;
        float f11 = f4;
        int i2 = b79Var.q;
        Paint paint2 = b79Var.t;
        RectF rectF = b79Var.w;
        float f12 = 16.0f;
        float f13 = 1.0f;
        int i3 = 1;
        if (i2 != 2) {
            int i4 = 0;
            float f14 = 2.0f;
            float f15 = 0.05f;
            float f16 = f3 / a79Var.b;
            float f17 = (a79Var.e - 1) / 2.0f;
            float f18 = 1.4142f * f17;
            int i5 = 0;
            while (i5 < a79Var.e) {
                int i6 = i4;
                while (true) {
                    int i7 = a79Var.e;
                    if (i6 < i7) {
                        int i8 = (i7 * i5) + i6;
                        if (!a79Var.g[i8] || i(a79Var, i6, i5)) {
                            f5 = f17;
                            f6 = f18;
                            paint = paint2;
                        } else {
                            float f19 = i6;
                            Paint paint3 = paint2;
                            float f20 = i5;
                            f5 = f17;
                            float B = (f4 - ((a79Var.h[i8] * 0.06f) + k10.B((float) Math.hypot(f19 - f17, f20 - f17), f18, 0.52f, f15))) / 0.367f;
                            if (B > 0.0f) {
                                if (B >= 1.0f) {
                                    h = 1.0f;
                                } else {
                                    float f21 = 1.0f - B;
                                    h = nq1.h(f21, f21, f21, 1.0f);
                                }
                                float l = b79Var.q == 2 ? (0.6f * h) + 0.4f : l(B);
                                if (b79Var.q != 2) {
                                    h = Math.min(1.0f, B * 6.0f);
                                }
                                int i9 = a79Var.i;
                                if (i6 < i9 || i6 >= (i = a79Var.j) || i5 < i9 || i5 >= i) {
                                    float f22 = a79Var.f;
                                    int i10 = (int) ((f19 * f22) + 16.0f);
                                    int i11 = (int) ((f20 * f22) + 16.0f);
                                    float f23 = l;
                                    int ceil = (int) Math.ceil(((i6 + 1) * f22) + 16.0f);
                                    f6 = f18;
                                    int ceil2 = (int) Math.ceil(((i5 + 1) * a79Var.f) + 16.0f);
                                    Rect rect = b79Var.v;
                                    rect.set(i10, i11, ceil, ceil2);
                                    float f24 = i10 + ceil;
                                    float f25 = f14;
                                    float B2 = k10.B(f24, f25, f16, f);
                                    float B3 = k10.B(i11 + ceil2, f25, f16, f2);
                                    float f26 = ((ceil - i10) / f25) * f16 * f23;
                                    float f27 = ((ceil2 - i11) / f25) * f16 * f23;
                                    rectF.set(B2 - f26, B3 - f27, B2 + f26, B3 + f27);
                                    paint = paint3;
                                    paint.setAlpha((int) (h * 255.0f));
                                    canvas.drawBitmap(a79Var.a, rect, rectF, paint);
                                    paint.setAlpha(dv7.d4);
                                }
                            }
                            f6 = f18;
                            paint = paint3;
                        }
                        i6++;
                        b79Var = this;
                        paint2 = paint;
                        f18 = f6;
                        f17 = f5;
                        f14 = 2.0f;
                        f15 = 0.05f;
                    }
                }
                i5++;
                b79Var = this;
                i4 = 0;
                f14 = 2.0f;
                f15 = 0.05f;
            }
            Paint paint4 = paint2;
            float f28 = f3 / a79Var.b;
            int i12 = 0;
            while (i12 < 3) {
                int i13 = i12 == i3 ? a79Var.e - 7 : 0;
                int i14 = i12 == 2 ? a79Var.e - 7 : 0;
                float f29 = f4 / 0.32f;
                if (f29 > 0.0f) {
                    float f30 = a79Var.f;
                    float f31 = f12;
                    float i15 = nq1.i(i13, f30, f31, f28, f);
                    float i16 = nq1.i(i14, f30, f31, f28, f2);
                    float i17 = nq1.i(i13 + 7, f30, f31, f28, f);
                    float i18 = nq1.i(i14 + 7, f30, f31, f28, f2);
                    float l2 = l(f29);
                    canvas.save();
                    canvas.scale(l2, l2, (i15 + i17) / 2.0f, (i16 + i18) / 2.0f);
                    canvas.clipRect(i15 - 1.0f, i16 - 1.0f, i17 + 1.0f, i18 + 1.0f);
                    rectF.set(f, f2, f + f3, f2 + f3);
                    paint4.setAlpha(dv7.d4);
                    canvas.drawBitmap(a79Var.a, a79Var.c, rectF, paint4);
                    canvas.restore();
                }
                i12++;
                f12 = 16.0f;
                i3 = 1;
            }
            paint4.setAlpha(dv7.d4);
            return;
        }
        m(a79Var);
        int i19 = a79Var.l << 1;
        int i20 = a79Var.e;
        b79Var.g((i20 * i20) + i19);
        Bitmap bitmap = b79Var.J;
        Bitmap bitmap2 = a79Var.a;
        Paint paint5 = b79Var.K;
        if (bitmap != bitmap2) {
            Bitmap bitmap3 = a79Var.a;
            f7 = 0.05f;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint5.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
            b79Var.J = a79Var.a;
        } else {
            f7 = 0.05f;
        }
        float f32 = f3 / a79Var.b;
        float min = Math.min(1.0f, Math.max(0.0f, f11) / 0.1f);
        float f33 = a79Var.f * 0.5f;
        boolean z = true;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        while (i21 < a79Var.l) {
            float f34 = (f11 - a79Var.o[i21]) / 0.434f;
            if (f34 < 0.0f) {
                f34 = 0.0f;
            } else if (f34 > f13) {
                f34 = f13;
            }
            float f35 = f13;
            if (f34 < 0.5f) {
                f8 = kwb.C(f34, 4.0f, f34, f34);
            } else {
                float f36 = (f34 * (-2.0f)) + 2.0f;
                f8 = f35 - (((f36 * f36) * f36) * 0.5f);
            }
            float f37 = (a79Var.m[i21] * f32) + f;
            float f38 = (a79Var.n[i21] * f32) + f2;
            if (a79Var.p[i21]) {
                float f39 = f8 > 0.75f ? 4.0f * (f8 - 0.75f) : 0.0f;
                f9 = f32;
                if (f39 < f35) {
                    float z2 = kwb.z(f8, 0.8f, 0.2f, f33 * f9);
                    int min2 = Math.min(7, (int) ((f8 * 7.0f) + 0.5f));
                    float f40 = (f35 - f39) * min;
                    if (f40 > 0.004f) {
                        n(b79Var.L, b79Var.M, b79Var.P, i22, f37 - z2, f38 - z2, f37 + z2, f38 + z2, min2 * 48, a79Var.d, r6 + 48, r5 + 48, (((int) (f40 * 255.0f)) << 24) | b79Var.o());
                        i22++;
                    }
                    z = false;
                }
                if (f39 > 0.0f) {
                    int[] iArr = a79Var.q;
                    float f41 = iArr[i21 << 2];
                    float f42 = a79Var.f;
                    float f43 = (f41 * f42) + 16.0f;
                    float f44 = (iArr[r5 + 1] * f42) + 16.0f;
                    float f45 = f43 + f42;
                    float f46 = f44 + f42;
                    n(b79Var.N, b79Var.O, b79Var.Q, i23, (f43 * f9) + f, (f44 * f9) + f2, (f45 * f9) + f, (f46 * f9) + f2, f43, f44, f45, f46, (((int) (min * 255.0f)) << 24) | b79Var.o());
                    i23++;
                }
            } else {
                f9 = f32;
                float f47 = (f35 - f8) * 0.2f;
                boolean z3 = f8 < f35 ? false : z;
                if (f8 < 0.7f) {
                    f10 = f47;
                    x = f35;
                } else {
                    f10 = f47;
                    x = bh4.x(f8, 0.7f, 0.3f, f35);
                }
                float f48 = 0.9f * min * x;
                if (f10 <= 0.01f || f48 <= 0.004f) {
                    z = z3;
                } else {
                    float f49 = f33 * f9 * f10;
                    n(b79Var.L, b79Var.M, b79Var.P, i22, f37 - f49, f38 - f49, f37 + f49, f38 + f49, 0.0f, a79Var.d, 48.0f, r9 + 48, (((int) (f48 * 255.0f)) << 24) | b79Var.o());
                    z = z3;
                    i22++;
                }
            }
            i21++;
            f11 = f4;
            f32 = f9;
            f13 = 1.0f;
        }
        float f50 = f32;
        float max = 1.0f - Math.max(0.0f, Math.min(1.0f, (f4 - f7) / 0.45f));
        float h2 = nq1.h(max, max, max, 1.0f);
        if (h2 > 0.0f) {
            int i24 = a79Var.i;
            while (i24 < a79Var.j) {
                int i25 = i23;
                for (int i26 = a79Var.i; i26 < a79Var.j; i26++) {
                    if (a79Var.g[(a79Var.e * i24) + i26]) {
                        float f51 = a79Var.f;
                        float f52 = (i26 * f51) + 16.0f;
                        float f53 = (i24 * f51) + 16.0f;
                        float f54 = f52 + f51;
                        float f55 = f53 + f51;
                        n(b79Var.N, b79Var.O, b79Var.Q, i25, (f52 * f50) + f, (f53 * f50) + f2, (f54 * f50) + f, (f55 * f50) + f2, f52, f53, f54, f55, (((int) ((min * 255.0f) * h2)) << 24) | b79Var.o());
                        i25++;
                    }
                }
                i24++;
                i23 = i25;
            }
        }
        if (z && min >= 1.0f) {
            rectF.set(f, f2, f + f3, f2 + f3);
            canvas.drawBitmap(a79Var.a, a79Var.c, rectF, paint2);
            return;
        }
        if (i22 > 0) {
            int i27 = i23 << 3;
            int i28 = i22 << 3;
            System.arraycopy(b79Var.L, 0, b79Var.N, i27, i28);
            System.arraycopy(b79Var.M, 0, b79Var.O, i27, i28);
            System.arraycopy(b79Var.P, 0, b79Var.Q, i23 << 2, i22 << 2);
        }
        int i29 = i23 + i22;
        if (i29 > 0) {
            canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i29 << 3, b79Var.N, 0, b79Var.O, 0, b79Var.Q, 0, b79Var.R, 0, i29 * 6, paint5);
        }
    }

    public final void g(int i) {
        float[] fArr = this.L;
        if (fArr == null || fArr.length < (i << 3)) {
            int i2 = i << 3;
            this.L = new float[i2];
            this.M = new float[i2];
            int i3 = i << 2;
            this.P = new int[i3];
            this.N = new float[i2];
            this.O = new float[i2];
            this.Q = new int[i3];
            this.R = new short[i * 6];
            for (int i4 = 0; i4 < i; i4++) {
                int i5 = i4 << 2;
                short[] sArr = this.R;
                int i6 = i4 * 6;
                short s = (short) i5;
                sArr[i6] = s;
                sArr[i6 + 1] = (short) (i5 + 1);
                short s2 = (short) (i5 + 2);
                sArr[i6 + 2] = s2;
                sArr[i6 + 3] = s;
                sArr[i6 + 4] = s2;
                sArr[i6 + 5] = (short) (i5 + 3);
            }
        }
    }

    public final int o() {
        return this.y & 16777215;
    }
}
