// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.RuntimeShader;
import android.os.Build;
import android.os.SystemClock;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rzc {
    public static final float[] Z = {0.12f, 0.27f, 0.44f, 0.6f};
    public static final float[] a0 = {90.0f, 54.0f, 18.0f, -18.0f, -54.0f, -90.0f};
    public static final float[] b0 = {270.0f, 90.0f, 54.0f, 18.0f, -18.0f, -54.0f};
    public static final float[] c0 = {90.0f, 65.5f, 29.5f, -6.5f, -42.5f, -78.5f};
    public static final float[] d0 = {270.0f, 78.5f, 42.5f, 6.5f, -29.5f, -65.5f};
    public static final float[] e0 = {1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f};
    public static final i83 f0 = new i83(0.25d, 0.8d, 0.3d, 1.0d);
    public static final i83 g0 = new i83(0.4d, 0.0d, 0.25d, 1.0d);
    public static final i83 h0 = new i83(0.0d, 0.0d, 0.58d, 1.0d);
    public static final i83 i0 = new i83(0.42d, 0.0d, 1.0d, 1.0d);
    public static final i83 j0 = new i83(0.42d, 0.0d, 0.58d, 1.0d);
    public static final int[] k0 = {-26066, -15811, -41381, -20434, -34258, -38274};
    public static final float[] l0 = {1.0f, 0.72f, 0.88f, 0.66f, 1.06f, 0.78f};
    public int A;
    public int B;
    public long C;
    public short D;
    public i83 E;
    public float F;
    public float G;
    public boolean H;
    public final Paint I;
    public final Paint J;
    public final Paint K;
    private final Path L;
    private final Path M;
    public final Matrix N;
    public final RectF O;
    public final RectF P;
    public float Q;
    public float R;
    public boolean S;
    public long T;
    public long U;
    public float V;
    public float W;
    private final Path X;
    public final Paint Y;
    public final l a;
    public dt1 b;
    public final RuntimeShader c;
    public final RuntimeShader d;
    public final Paint e;
    public final Paint f;
    public float g;
    public float h;
    public float i;
    public float j;
    public double k;
    public double l;
    public long m;
    public boolean n;
    public final double[] o;
    public final double[] p;
    public final float[] q;
    public float r;
    public final qzc s;
    public final qzc[] t;
    public final qzc[] u;
    public final qzc[] v;
    public final qzc w;
    public final qzc x;
    public long y;
    public float z;

    public rzc(l lVar) {
        Paint paint = new Paint();
        this.e = paint;
        Paint paint2 = new Paint();
        this.f = paint2;
        this.j = 1.0f;
        this.o = new double[]{-1.0d, -1.0d};
        this.p = new double[]{-1.0d, -1.0d};
        this.q = new float[]{0.0f, 0.0f};
        this.s = new qzc();
        this.t = new qzc[6];
        this.u = new qzc[6];
        this.v = new qzc[6];
        this.w = new qzc();
        this.x = new qzc();
        this.B = 0;
        this.E = i83.j;
        this.F = 1.0f;
        this.I = new Paint(1);
        this.J = new Paint(1);
        this.K = new Paint(1);
        this.L = new Path();
        this.M = new Path();
        this.N = new Matrix();
        this.O = new RectF();
        this.P = new RectF();
        this.X = new Path();
        this.Y = new Paint(1);
        this.a = lVar;
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                gc.c();
                RuntimeShader g = gc.g();
                this.c = g;
                gc.c();
                RuntimeShader h = gc.h();
                this.d = h;
                paint.setShader(g);
                paint2.setShader(h);
            } catch (Throwable th) {
                pj4.g(th, true);
                this.c = null;
                this.d = null;
            }
        }
        this.I.setStyle(Paint.Style.STROKE);
        this.I.setStrokeCap(Paint.Cap.ROUND);
        this.J.setStyle(Paint.Style.FILL);
        for (int i = 0; i < 6; i++) {
            qzc[] qzcVarArr = this.t;
            qzc qzcVar = new qzc();
            qzcVar.b(f(c0[i], i));
            qzcVarArr[i] = qzcVar;
            qzc[] qzcVarArr2 = this.u;
            qzc qzcVar2 = new qzc();
            qzcVar2.b(f(d0[i], i));
            qzcVarArr2[i] = qzcVar2;
            qzc[] qzcVarArr3 = this.v;
            qzc qzcVar3 = new qzc();
            qzcVar3.b(e0[i]);
            qzcVarArr3[i] = qzcVar3;
        }
        this.w.b(10.26f);
        this.x.b(10.26f);
        this.M.set(qhf.d("M36.9307434,21.1292114 C35.7464172,21.1292114 34.5409424,21.5521851 33.0182373,22.5884705 L29.2326233,25.2320557 C28.1540405,25.9511108 27.6041748,26.7336121 27.6041748,27.6218567 C27.6041748,28.7850342 28.4712708,29.6521301 29.6344482,29.6521301 C30.24776,29.6521301 30.7764771,29.461792 31.6858704,28.8696289 L34.5832397,26.8182068 L34.7101318,26.8182068 L34.7101318,47.3747253 C34.7101318,49.2992554 35.7464172,50.4412842 37.5229065,50.4412842 C39.3205444,50.4412842 40.3568298,49.3204041 40.3568298,47.3747253 L40.3568298,24.6821899 C40.3568298,22.5461731 38.9821655,21.1292114 36.9307434,21.1292114 Z"));
        Matrix matrix = this.N;
        matrix.setTranslate(-36.0f, -36.0f);
        matrix.postScale(0.33333334f, 0.33333334f);
        this.M.transform(matrix);
    }

    public static float f(float f, int i) {
        float f2 = a0[i];
        return (f - f2) / (b0[i] - f2);
    }

    public static void k(double[] dArr, float[] fArr, double d, float f) {
        char c = 1;
        char c2 = dArr[0] < 0.0d ? (char) 0 : dArr[1] < 0.0d ? (char) 1 : (char) 65535;
        if (c2 < 0) {
            dArr[0] = dArr[1];
            if (fArr != null) {
                fArr[0] = fArr[1];
            }
        } else {
            c = c2;
        }
        dArr[c] = d;
        if (fArr != null) {
            fArr[c] = f;
        }
    }

    public final boolean a() {
        double[] dArr = this.o;
        if (dArr[0] < 0.0d && dArr[1] < 0.0d) {
            double[] dArr2 = this.p;
            if (dArr2[0] < 0.0d && dArr2[1] < 0.0d && !b()) {
                return false;
            }
        }
        return true;
    }

    public final boolean b() {
        return this.U != 0 && SystemClock.uptimeMillis() - this.U < 380;
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x03c6 A[LOOP:0: B:37:0x03c1->B:39:0x03c6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x040a A[EDGE_INSN: B:40:0x040a->B:41:0x040a BREAK  A[LOOP:0: B:37:0x03c1->B:39:0x03c6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x04b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Canvas canvas, RectF rectF, int i) {
        double d;
        double d2;
        float f;
        long j;
        float f2;
        l lVar;
        int i2;
        float f3;
        int i3;
        l lVar2;
        float f4;
        float f5;
        float alpha;
        Paint paint;
        int i4;
        RectF rectF2;
        long j2;
        int i5;
        qzc[] qzcVarArr;
        int i6;
        Canvas canvas2 = canvas;
        long uptimeMillis = SystemClock.uptimeMillis();
        long j3 = this.m;
        if (j3 == 0) {
            j3 = uptimeMillis - 16;
            this.m = j3;
        }
        double min = Math.min(Math.max((uptimeMillis - j3) / 1000.0d, 0.0d), 0.05d);
        long j4 = this.m;
        l lVar3 = this.a;
        if (uptimeMillis == j4) {
            j = 0;
            lVar = lVar3;
            f2 = 0.5f;
        } else {
            this.m = uptimeMillis;
            if (this.H) {
                f = 1.2f;
                d = 0.16d;
                d2 = 1.0d;
            } else {
                d = 0.3d;
                d2 = 0.8d;
                f = 1.0f;
            }
            j = 0;
            double d3 = 6.283185307179586d / d;
            float f6 = f;
            f2 = 0.5f;
            int max = Math.max(1, (int) Math.ceil(min / 0.004d));
            double d4 = min / max;
            int i7 = 0;
            while (i7 < max) {
                double d5 = d4;
                float f7 = this.F;
                double d6 = d3;
                double d7 = this.G;
                float f8 = (float) ((((((-d3) * d3) * (f7 - f6)) - (((2.0d * d2) * d6) * d7)) * d5) + d7);
                this.G = f8;
                this.F = (float) ((f8 * d5) + f7);
                i7++;
                d4 = d5;
                d3 = d6;
            }
            if (!this.H && Math.abs(this.F - 1.0f) < 5.0E-4f && Math.abs(this.G) < 0.005f) {
                this.F = 1.0f;
                this.G = 0.0f;
            }
            if (this.c != null) {
                this.l += min;
                this.k += min;
                float f9 = this.h;
                float f10 = this.g;
                double d8 = f10 > 0.5f ? 7.5d : 6.0d;
                double d9 = f9 - f10;
                double d10 = this.i;
                double d11 = (d8 * d9) + d10;
                l lVar4 = lVar3;
                double exp = Math.exp((-d8) * min);
                float f11 = this.g;
                this.h = ((float) (((d11 * min) + d9) * exp)) + f11;
                this.i = (float) ((d10 - ((d8 * d11) * min)) * exp);
                float f12 = f11 > 0.5f ? 0.0f : 1.0f;
                float f13 = this.j;
                this.j = ((f12 - f13) * ((float) (1.0d - Math.exp((-min) / 0.07d)))) + f13;
                if (Math.abs(this.h - this.g) < 5.0E-4f && Math.abs(this.i) < 0.005f) {
                    this.h = this.g;
                    this.i = 0.0f;
                }
                float f14 = this.h;
                float f15 = this.g;
                if (f15 > 0.5f && !this.n && f14 >= 0.45f) {
                    m(i, uptimeMillis, true);
                } else if (f15 < 0.5f && this.n && f14 <= 0.8f) {
                    i2 = 0;
                    m(i, uptimeMillis, false);
                    f3 = this.g;
                    double[] dArr = this.o;
                    if (f3 > 0.5f || f14 <= f9) {
                        lVar = lVar4;
                    } else {
                        int i8 = i2;
                        while (i8 < 4) {
                            float f16 = Z[i8];
                            if (f9 >= f16 || f14 < f16) {
                                lVar2 = lVar4;
                            } else {
                                lVar2 = lVar4;
                                try {
                                    lVar2.performHapticFeedback(4, 2);
                                } catch (Exception unused) {
                                }
                            }
                            i8++;
                            lVar4 = lVar2;
                        }
                        lVar = lVar4;
                        if (f9 < 0.7f && f14 >= 0.7f) {
                            k(dArr, null, this.l, 0.0f);
                        }
                        if (f9 < 0.9f && f14 >= 0.9f) {
                            try {
                                lVar.performHapticFeedback(3, 2);
                            } catch (Exception unused2) {
                            }
                        }
                    }
                    for (i3 = i2; i3 < 2; i3++) {
                        double d12 = dArr[i3];
                        if (d12 >= 0.0d && this.l - d12 > 1.0d) {
                            dArr[i3] = -1.0d;
                        }
                        double[] dArr2 = this.p;
                        double d13 = dArr2[i3];
                        if (d13 >= 0.0d && this.l - d13 > 1.8d) {
                            dArr2[i3] = -1.0d;
                        }
                    }
                }
                i2 = 0;
                f3 = this.g;
                double[] dArr3 = this.o;
                if (f3 > 0.5f) {
                }
                lVar = lVar4;
                while (i3 < 2) {
                }
            } else {
                lVar = lVar3;
            }
        }
        long uptimeMillis2 = SystemClock.uptimeMillis();
        if (!this.n && this.g < f2 && this.D == j) {
            this.B = i;
        }
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float width = rectF.width();
        qzc qzcVar = this.s;
        float d14 = qzcVar.d(uptimeMillis2);
        this.r = d14;
        float f17 = this.F;
        float z = nk4.z(f17, 1.0f, f2, 1.0f);
        if (d14 > 0.002f) {
            canvas2.save();
            canvas2.scale(f17, f17, centerX, centerY);
            Paint paint2 = this.K;
            paint2.setColor(-419466464);
            paint2.setAlpha((int) (230.0f * this.r * 1.0f));
            canvas2.drawCircle(centerX, centerY, width / 2.0f, paint2);
            canvas2.restore();
        }
        canvas2.save();
        canvas2.scale(z, z, centerX, centerY);
        if (this.c != null && canvas2.isHardwareAccelerated() && (this.h > 5.0E-4f || this.g > 0.5f)) {
            float f18 = width / 2.0f;
            float f19 = (centerX - f18) - (0.115384616f * width);
            float f20 = (centerY - f18) - (0.30769232f * width);
            this.c.setFloatUniform("uSize", 64.0f, 72.0f);
            this.c.setFloatUniform("uCenter", 32.0f, 42.0f);
            this.c.setFloatUniform("uRadius", 26.0f);
            this.c.setFloatUniform("uEdge", 0.36f);
            this.c.setFloatUniform("uFront", (this.h * 1.75f) - 0.3f);
            this.c.setFloatUniform("uCooling", this.j);
            this.c.setFloatUniform("uTime", (float) this.k);
            this.c.setFloatUniform("uSeed", 7.3f);
            this.c.setFloatUniform("uOrigin", f19, f20);
            this.c.setFloatUniform("uPt", width / 52.0f);
            Paint paint3 = this.e;
            paint3.setAlpha(v18.d4);
            canvas2 = canvas;
            canvas2.drawRect(f19, f20, f19 + (1.2307693f * width), f20 + (1.3846154f * width), paint3);
        }
        float f21 = cm.p;
        if (this.y != j) {
            double d15 = (uptimeMillis2 - r3) / 1000.0d;
            if (d15 < 0.6134956575402496d) {
                f4 = 1.0f;
                f5 = ((float) ((Math.sin(17.86057109949175d * d15) * (Math.exp((-9.0d) * d15) * this.z)) / 0.5119841886951086d)) + 1.0f;
                int h = h(uptimeMillis2);
                alpha = (Color.alpha(h) / 255.0f) * f4;
                canvas2.save();
                canvas2.translate(centerX, centerY);
                float f22 = f5 * f21 * 0.9166667f;
                canvas2.scale(f22, f22);
                paint = this.I;
                paint.setStrokeWidth(1.77f);
                int i9 = (-16777216) | h;
                paint.setColor(i9);
                i4 = i9;
                rectF2 = this.O;
                rectF2.set(-10.26f, -10.26f, 10.26f, 10.26f);
                float n = n(uptimeMillis2);
                j2 = this.T;
                if (j2 != 0 && uptimeMillis2 - j2 < 360) {
                    lVar.invalidate();
                }
                canvas2.save();
                canvas2.rotate(n - this.W);
                i5 = 0;
                while (true) {
                    qzcVarArr = this.t;
                    if (i5 < 6) {
                        break;
                    }
                    float d16 = qzcVarArr[i5].d(uptimeMillis2);
                    float d17 = this.u[i5].d(uptimeMillis2);
                    float f23 = a0[i5];
                    float f24 = b0[i5] - f23;
                    paint.setAlpha((int) (this.v[i5].d(uptimeMillis2) * alpha * 255.0f));
                    canvas2.drawArc(rectF2, (f24 * d16) + f23, Math.max(0.01f, (d17 - d16) * f24), false, paint);
                    i5++;
                    i4 = i4;
                }
                int i10 = i4;
                canvas2.restore();
                qzc qzcVar2 = this.x;
                float d18 = qzcVar2.d(uptimeMillis2);
                qzc qzcVar3 = this.w;
                float max2 = Math.max(qzcVar3.d(uptimeMillis2), 0.01f);
                this.L.rewind();
                this.L.setFillType(Path.FillType.EVEN_ODD);
                Path path = this.L;
                Path.Direction direction = Path.Direction.CW;
                path.addCircle(0.0f, 0.0f, d18, direction);
                this.L.addCircle(0.0f, 0.0f, max2, direction);
                this.L.addPath(this.M);
                Paint paint4 = this.J;
                paint4.setColor(i10);
                paint4.setAlpha((int) (alpha * 255.0f));
                canvas2.drawPath(this.L, paint4);
                canvas2.restore();
                canvas2.restore();
                this.S = true;
                this.R = 1.0f;
                float f25 = width * z;
                this.Q = f25;
                float f26 = f25 / 2.0f;
                this.P.set(centerX - f26, centerY - f26, centerX + f26, f26 + centerY);
                if (this.b != null && a()) {
                    this.b.invalidate();
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                if (this.h == this.g && this.i == 0.0f && !a() && !this.H && this.F == 1.0f) {
                    if (Math.abs(this.j - (this.g <= 0.5f ? 0.0f : 1.0f)) <= 0.002f && uptimeMillis3 - this.y >= 700 && uptimeMillis3 - this.C >= this.D && !qzcVar.a(uptimeMillis3) && !qzcVar3.a(uptimeMillis3) && !qzcVar2.a(uptimeMillis3)) {
                        for (i6 = 0; i6 < 6; i6++) {
                            if (!qzcVarArr[i6].a(uptimeMillis3)) {
                            }
                        }
                        if (this.c != null || this.h <= 5.0E-4f) {
                            return;
                        }
                        lVar.postInvalidateDelayed(33L);
                        return;
                    }
                }
                lVar.invalidate();
            }
            f4 = 1.0f;
            this.y = j;
        } else {
            f4 = 1.0f;
        }
        f5 = f4;
        int h2 = h(uptimeMillis2);
        alpha = (Color.alpha(h2) / 255.0f) * f4;
        canvas2.save();
        canvas2.translate(centerX, centerY);
        float f222 = f5 * f21 * 0.9166667f;
        canvas2.scale(f222, f222);
        paint = this.I;
        paint.setStrokeWidth(1.77f);
        int i92 = (-16777216) | h2;
        paint.setColor(i92);
        i4 = i92;
        rectF2 = this.O;
        rectF2.set(-10.26f, -10.26f, 10.26f, 10.26f);
        float n2 = n(uptimeMillis2);
        j2 = this.T;
        if (j2 != 0) {
            lVar.invalidate();
        }
        canvas2.save();
        canvas2.rotate(n2 - this.W);
        i5 = 0;
        while (true) {
            qzcVarArr = this.t;
            if (i5 < 6) {
            }
            float d162 = qzcVarArr[i5].d(uptimeMillis2);
            float d172 = this.u[i5].d(uptimeMillis2);
            float f232 = a0[i5];
            float f242 = b0[i5] - f232;
            paint.setAlpha((int) (this.v[i5].d(uptimeMillis2) * alpha * 255.0f));
            canvas2.drawArc(rectF2, (f242 * d162) + f232, Math.max(0.01f, (d172 - d162) * f242), false, paint);
            i5++;
            i4 = i4;
        }
        int i102 = i4;
        canvas2.restore();
        qzc qzcVar22 = this.x;
        float d182 = qzcVar22.d(uptimeMillis2);
        qzc qzcVar32 = this.w;
        float max22 = Math.max(qzcVar32.d(uptimeMillis2), 0.01f);
        this.L.rewind();
        this.L.setFillType(Path.FillType.EVEN_ODD);
        Path path2 = this.L;
        Path.Direction direction2 = Path.Direction.CW;
        path2.addCircle(0.0f, 0.0f, d182, direction2);
        this.L.addCircle(0.0f, 0.0f, max22, direction2);
        this.L.addPath(this.M);
        Paint paint42 = this.J;
        paint42.setColor(i102);
        paint42.setAlpha((int) (alpha * 255.0f));
        canvas2.drawPath(this.L, paint42);
        canvas2.restore();
        canvas2.restore();
        this.S = true;
        this.R = 1.0f;
        float f252 = width * z;
        this.Q = f252;
        float f262 = f252 / 2.0f;
        this.P.set(centerX - f262, centerY - f262, centerX + f262, f262 + centerY);
        if (this.b != null) {
            this.b.invalidate();
        }
        long uptimeMillis32 = SystemClock.uptimeMillis();
        if (this.h == this.g) {
            if (Math.abs(this.j - (this.g <= 0.5f ? 0.0f : 1.0f)) <= 0.002f) {
                while (i6 < 6) {
                }
                if (this.c != null) {
                    return;
                } else {
                    return;
                }
            }
        }
        lVar.invalidate();
    }

    public final void d(Canvas canvas, float f, float f2) {
        RectF rectF;
        l lVar;
        float f3;
        char c;
        char c2;
        float f4;
        boolean z = this.S;
        l lVar2 = this.a;
        RectF rectF2 = this.P;
        if (z && b()) {
            float centerX = rectF2.centerX() + f;
            float centerY = rectF2.centerY() + f2;
            float f5 = this.Q;
            float f6 = this.R;
            if (b()) {
                float uptimeMillis = (SystemClock.uptimeMillis() - this.U) / 380.0f;
                float interpolation = i83.h.getInterpolation(uptimeMillis);
                float f7 = 1.0f - (uptimeMillis * uptimeMillis);
                int i = 0;
                while (i < 6) {
                    double radians = Math.toRadians((i * 60) - 75);
                    float A = cyb.A(interpolation, 0.34f, 0.42f, f5);
                    float f8 = centerX;
                    float cos = (((float) Math.cos(radians)) * A) + f8;
                    float sin = (((float) Math.sin(radians)) * A) + centerY;
                    RectF rectF3 = rectF2;
                    float B = cyb.B(uptimeMillis, 0.4f, 1.0f, 0.07f * f5) * l0[i];
                    l lVar3 = lVar2;
                    int f9 = lq2.f(Math.min(1.0f, uptimeMillis * 1.6f), -8070, k0[i]);
                    Paint paint = this.Y;
                    paint.setColor(f9);
                    float f10 = f6 * 255.0f * f7;
                    paint.setAlpha((int) f10);
                    e(canvas, cos, sin, B);
                    paint.setColor(-2084);
                    paint.setAlpha((int) ((1.0f - uptimeMillis) * f10));
                    e(canvas, cos, sin, B * 0.45f);
                    i++;
                    centerX = f8;
                    rectF2 = rectF3;
                    lVar2 = lVar3;
                }
            }
            rectF = rectF2;
            lVar = lVar2;
            f3 = 255.0f;
            c = 0;
            lVar.invalidate();
        } else {
            rectF = rectF2;
            lVar = lVar2;
            f3 = 255.0f;
            c = 0;
        }
        if (this.S && this.c != null && canvas.isHardwareAccelerated() && a()) {
            float f11 = this.Q;
            float f12 = f11 / 52.0f;
            float f13 = f11 / 2.0f;
            float centerX2 = ((rectF.centerX() + f) - f13) - (1.3f * f11);
            float centerY2 = ((rectF.centerY() + f2) - f13) - (2.4f * f11);
            float f14 = 3.6f * f11;
            float f15 = f11 * 3.9f;
            this.d.setFloatUniform("uSize", 187.2f, 202.8f);
            this.d.setFloatUniform("uCenter", 93.6f, 150.8f);
            this.d.setFloatUniform("uRadius", 26.0f);
            this.d.setFloatUniform("uSeed", 3.1f);
            RuntimeShader runtimeShader = this.d;
            double[] dArr = this.o;
            double d = dArr[c];
            float f16 = d >= 0.0d ? (float) (this.l - d) : -1.0f;
            double d2 = dArr[1];
            if (d2 >= 0.0d) {
                c2 = 1;
                f4 = (float) (this.l - d2);
            } else {
                c2 = 1;
                f4 = -1.0f;
            }
            runtimeShader.setFloatUniform("uSparks", f16, f4);
            RuntimeShader runtimeShader2 = this.d;
            double[] dArr2 = this.p;
            double d3 = dArr2[c];
            float f17 = d3 >= 0.0d ? (float) (this.l - d3) : -1.0f;
            double d4 = dArr2[c2];
            runtimeShader2.setFloatUniform("uSmoke", f17, d4 >= 0.0d ? (float) (this.l - d4) : -1.0f);
            RuntimeShader runtimeShader3 = this.d;
            float[] fArr = this.q;
            runtimeShader3.setFloatUniform("uAmount", fArr[c], fArr[c2]);
            this.d.setFloatUniform("uOrigin", centerX2, centerY2);
            this.d.setFloatUniform("uPt", f12);
            int i2 = (int) (this.R * f3);
            Paint paint2 = this.f;
            paint2.setAlpha(i2);
            canvas.drawRect(centerX2, centerY2, centerX2 + f14, f15 + centerY2, paint2);
            lVar.invalidate();
        }
    }

    public final void e(Canvas canvas, float f, float f2, float f3) {
        float f4 = 0.28f * f3;
        this.X.rewind();
        float f5 = f2 - f3;
        this.X.moveTo(f, f5);
        float f6 = f + f4;
        float f7 = f2 - f4;
        this.X.quadTo(f6, f7, f + f3, f2);
        float f8 = f2 + f4;
        this.X.quadTo(f6, f8, f, f2 + f3);
        float f9 = f - f4;
        this.X.quadTo(f9, f8, f - f3, f2);
        this.X.quadTo(f9, f7, f, f5);
        this.X.close();
        canvas.drawPath(this.X, this.Y);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public final void g(int i, long j, long j2, i83 i83Var) {
        this.A = h(j);
        this.B = i;
        this.C = j;
        this.D = (int) j2;
        this.E = i83Var;
    }

    public final int h(long j) {
        long j2 = this.D;
        if (j2 > 0) {
            long j3 = j - this.C;
            if (j3 < j2) {
                return lq2.f(this.E.getInterpolation(j3 / j2), this.A, this.B);
            }
        }
        this.D = (short) 0;
        return this.B;
    }

    public final boolean i() {
        return this.g > 0.5f;
    }

    public final void j(int i, boolean z) {
        float f = z ? 1.0f : 0.0f;
        this.h = f;
        this.g = f;
        this.i = 0.0f;
        this.j = z ? 0.0f : 1.0f;
        this.s.b(z ? 1.0f : 0.0f);
        double[] dArr = this.p;
        dArr[1] = -1.0d;
        dArr[0] = -1.0d;
        double[] dArr2 = this.o;
        dArr2[1] = -1.0d;
        dArr2[0] = -1.0d;
        this.n = z;
        for (int i2 = 0; i2 < 6; i2++) {
            this.t[i2].b(z ? 0.0f : f(c0[i2], i2));
            this.u[i2].b(z ? 1.0f : f(d0[i2], i2));
            this.v[i2].b(z ? 1.0f : e0[i2]);
        }
        this.w.b(z ? 0.0f : 10.26f);
        this.x.b(z ? 11.0f : 10.26f);
        if (z) {
            i = -1;
        }
        this.B = i;
        this.A = i;
        this.D = (short) 0;
        this.y = 0L;
    }

    public final void l(int i, boolean z) {
        long j;
        i83 i83Var;
        float f = z ? 1.0f : 0.0f;
        if (f != this.g) {
            long uptimeMillis = SystemClock.uptimeMillis();
            float f2 = z ? 1.0f : 0.0f;
            if (z) {
                j = 300;
                i83Var = h0;
            } else {
                j = 500;
                i83Var = j0;
            }
            this.s.c(uptimeMillis, f2, 0L, j, i83Var);
            RuntimeShader runtimeShader = this.c;
            l lVar = this.a;
            if (runtimeShader == null) {
                this.g = f;
                this.h = f;
                m(i, uptimeMillis, z);
                lVar.invalidate();
                dt1 dt1Var = this.b;
                if (dt1Var != null) {
                    dt1Var.invalidate();
                    return;
                }
                return;
            }
            boolean z2 = this.h < 0.002f && Math.abs(this.i) < 0.01f && this.g == 0.0f;
            this.g = f;
            this.i = (float) (((z ? 1.0f : -1.0f) * 2.0d) + this.i);
            if (z && z2) {
                this.k = 0.0d;
                this.j = 0.0f;
            }
            if (!z) {
                float f3 = this.h;
                if (f3 > 0.2f) {
                    float min = Math.min(Math.max((f3 - 0.2f) / 0.7f, 0.0f), 1.0f);
                    k(this.p, this.q, this.l, cyb.B(min, 2.0f, 3.0f, min * min));
                }
            }
            if (z) {
                g(-1, uptimeMillis, 200L, h0);
            } else if (!this.n) {
                g(i, uptimeMillis, 250L, j0);
            }
            this.m = 0L;
            lVar.invalidate();
            dt1 dt1Var2 = this.b;
            if (dt1Var2 != null) {
                dt1Var2.invalidate();
            }
        }
    }

    public final void m(int i, long j, boolean z) {
        long j2;
        long j3;
        float f;
        long j4;
        long j5;
        int i2;
        int i3;
        this.n = z;
        int i4 = 0;
        while (true) {
            if (i4 >= 6) {
                break;
            }
            if (z) {
                i3 = 0;
                i2 = i4;
            } else {
                i2 = 5 - i4;
                i3 = v18.p2;
            }
            long j6 = (i2 * 30) + i3;
            qzc qzcVar = this.t[i4];
            float f2 = z ? 0.0f : f(c0[i4], i4);
            i83 i83Var = f0;
            qzcVar.c(j, f2, j6, 220L, i83Var);
            this.u[i4].c(j, z ? 1.0f : f(d0[i4], i4), j6, 220L, i83Var);
            this.v[i4].c(j, z ? 1.0f : e0[i4], j6, 220L, i83Var);
            i4++;
        }
        float f3 = 10.26f;
        if (z) {
            f = 0.0f;
            j2 = 340;
            j3 = 50;
        } else {
            j2 = 300;
            j3 = 0;
            f = 10.26f;
        }
        qzc qzcVar2 = this.w;
        i83 i83Var2 = g0;
        qzcVar2.c(j, f, j3, j2, i83Var2);
        if (z) {
            f3 = 11.0f;
            j4 = 340;
            j5 = 50;
        } else {
            j4 = 300;
            j5 = 0;
        }
        this.x.c(j, f3, j5, j4, i83Var2);
        this.y = j;
        this.z = z ? 0.2f : 0.15f;
        this.T = j;
        this.V = n(j);
        this.W = z ? 30.0f : 0.0f;
        if (!z) {
            g(i, j, 420L, i0);
            return;
        }
        this.U = j;
        if (this.B != -1) {
            g(-1, j, 200L, h0);
        }
    }

    public final float n(long j) {
        if (this.T == 0) {
            return this.W;
        }
        float min = Math.min(1.0f, (j - r0) / 360.0f);
        float f = this.V;
        return (i83.k.getInterpolation(min) * (this.W - f)) + f;
    }
}
