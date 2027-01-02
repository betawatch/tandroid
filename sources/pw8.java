// default package

import java.util.Arrays;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pw8 {
    public static final pw8 x = new pw8();
    public volatile int b;
    public int c;
    public int d;
    public int e;
    public ow8 f;
    public long g;
    public int h;
    public int k;
    public int l;
    public double m;
    public double t;
    public boolean w;
    public final ReentrantLock a = new ReentrantLock();
    public double i = Double.NaN;
    public final float[] j = new float[1024];
    public final float[] n = new float[1024];
    public final float[] o = new float[1024];
    public final float[] p = new float[1024];
    public final float[] q = new float[512];
    public final float[] r = new float[512];
    public final float[] s = new float[512];
    public final nw8 u = new nw8();
    public final nw8 v = new nw8();

    public pw8() {
        for (int i = 0; i < 1024; i++) {
            this.p[i] = (float) (0.5d - (Math.cos((i * 6.283185307179586d) / 1024.0d) * 0.5d));
        }
        for (int i2 = 0; i2 < 512; i2++) {
            double d = (i2 * (-6.283185307179586d)) / 1024.0d;
            this.q[i2] = (float) Math.cos(d);
            this.r[i2] = (float) Math.sin(d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0288 A[LOOP:5: B:54:0x0286->B:55:0x0288, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x029b A[LOOP:6: B:58:0x0299->B:59:0x029b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02eb A[LOOP:7: B:62:0x02e9->B:63:0x02eb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0326 A[LOOP:9: B:69:0x0322->B:71:0x0326, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x035e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0367  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(float f) {
        float[] fArr;
        int i;
        float f2;
        double[] dArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        double d;
        int i9;
        int i10;
        int i11;
        double d2;
        double d3;
        int i12;
        int i13;
        double d4;
        int i14;
        int i15;
        double exp;
        int i16 = this.k;
        int i17 = 0;
        int i18 = 1024;
        float[] fArr2 = this.j;
        if (i16 < 1024) {
            this.k = i16 + 1;
            fArr2[i16] = f;
        } else {
            System.arraycopy(fArr2, 1, fArr2, 0, 1023);
            fArr2[1023] = f;
        }
        this.g++;
        this.m += f * f;
        int i19 = this.l + 1;
        this.l = i19;
        if (i19 >= 512) {
            this.l = 0;
            if (this.k == 1024) {
                int i20 = 0;
                while (true) {
                    fArr = this.n;
                    if (i20 >= 1024) {
                        break;
                    }
                    fArr[Integer.reverse(i20) >>> 22] = fArr2[i20] * this.p[i20];
                    i20++;
                }
                float[] fArr3 = this.o;
                Arrays.fill(fArr3, 0.0f);
                int i21 = 2;
                while (i21 <= i18) {
                    int i22 = i21 >> 1;
                    int i23 = i18 / i21;
                    int i24 = 0;
                    while (i24 < i18) {
                        for (int i25 = 0; i25 < i22; i25++) {
                            int i26 = i24 + i25;
                            int i27 = i26 + i22;
                            int i28 = i25 * i23;
                            float f3 = this.q[i28];
                            float f4 = this.r[i28];
                            float f5 = fArr[i27];
                            float f6 = fArr3[i27];
                            float f7 = (f5 * f3) - (f6 * f4);
                            float f8 = (f6 * f3) + (f5 * f4);
                            fArr[i27] = fArr[i26] - f7;
                            fArr3[i27] = fArr3[i26] - f8;
                            fArr[i26] = fArr[i26] + f7;
                            fArr3[i26] = fArr3[i26] + f8;
                        }
                        i24 += i21;
                        i18 = 1024;
                    }
                    i21 <<= 1;
                    i18 = 1024;
                }
                int max = Math.max(1, (int) (153600.0d / this.c));
                int i29 = 1;
                float f9 = 0.0f;
                double d5 = 0.0d;
                for (int i30 = 512; i29 < i30; i30 = 512) {
                    float f10 = fArr[i29];
                    float f11 = fArr3[i29];
                    float f12 = (f11 * f11) + (f10 * f10);
                    int i31 = i29;
                    if (i29 <= max) {
                        d5 += f12;
                    }
                    float log1p = (float) Math.log1p(Math.sqrt(f12));
                    float[] fArr4 = this.s;
                    f9 += Math.max(0.0f, log1p - fArr4[i31]);
                    fArr4[i31] = log1p;
                    i29 = i31 + 1;
                }
                float log10 = (float) (Math.log10(d5 + 1.0E-9d) * 10.0d);
                float log102 = (float) (Math.log10((this.m / 512.0d) + 1.0E-12d) * 10.0d);
                ow8 ow8Var = this.f;
                double d6 = this.g / this.c;
                double d7 = ow8Var.a;
                int i32 = ow8Var.b;
                if (i32 > 0) {
                    double d8 = d6 - ow8Var.c[i32 - 1];
                    if (d8 <= 0.5d / d7 || d8 > 0.25d) {
                        ow8Var.b = 0;
                        ow8Var.i = 0;
                        ow8Var.j = false;
                        ow8Var.p = 0.0f;
                        ow8Var.o = 0.0f;
                        ow8Var.q = false;
                        ow8Var.w = 0;
                        ow8Var.x = null;
                        i = 1;
                        f2 = log102;
                        ow8Var.z = Double.NEGATIVE_INFINITY;
                        i32 = 0;
                        dArr = ow8Var.c;
                        if (i32 != dArr.length) {
                            i2 = i;
                            int i33 = (int) (d7 * 24.0d);
                            if (i32 > i33 + 256) {
                                int i34 = i32 - i33;
                                System.arraycopy(dArr, i34, dArr, 0, i32 - i34);
                                float[] fArr5 = ow8Var.d;
                                System.arraycopy(fArr5, i34, fArr5, 0, ow8Var.b - i34);
                                float[] fArr6 = ow8Var.e;
                                System.arraycopy(fArr6, i34, fArr6, 0, ow8Var.b - i34);
                                float[] fArr7 = ow8Var.f;
                                System.arraycopy(fArr7, i34, fArr7, 0, ow8Var.b - i34);
                                int min = Math.min(i34, ow8Var.i);
                                float[] fArr8 = ow8Var.g;
                                System.arraycopy(fArr8, min, fArr8, 0, ow8Var.i - min);
                                float[] fArr9 = ow8Var.h;
                                System.arraycopy(fArr9, min, fArr9, 0, ow8Var.i - min);
                                ow8Var.i -= min;
                                ow8Var.b -= i34;
                            } else {
                                int i35 = i32 << i2;
                                ow8Var.c = Arrays.copyOf(dArr, i35);
                                ow8Var.d = Arrays.copyOf(ow8Var.d, i35);
                                ow8Var.e = Arrays.copyOf(ow8Var.e, i35);
                                ow8Var.f = Arrays.copyOf(ow8Var.f, i35);
                                ow8Var.g = Arrays.copyOf(ow8Var.g, i35);
                                ow8Var.h = Arrays.copyOf(ow8Var.h, i35);
                            }
                        } else {
                            i2 = i;
                        }
                        double[] dArr2 = ow8Var.c;
                        int i36 = ow8Var.b;
                        dArr2[i36] = d6;
                        ow8Var.d[i36] = log10;
                        ow8Var.e[i36] = f2;
                        ow8Var.f[i36] = f9;
                        ow8Var.b = i36 + i2;
                        ow8Var.f();
                        if (d6 - ow8Var.z >= 1.0d && (i3 = ow8Var.b) >= 210) {
                            int max2 = Math.max(0, i3 - ((int) (d7 * 10.0d)));
                            double d9 = ow8Var.c[i3 - 1];
                            ow8Var.z = d9;
                            float[] fArr10 = ow8Var.d;
                            int i37 = ow8Var.b;
                            float[] copyOf = Arrays.copyOf(fArr10, i37);
                            Arrays.sort(copyOf);
                            float f13 = copyOf[i37 / 10];
                            float f14 = copyOf[(i37 * 98) / 100];
                            boolean z = i2;
                            float[] fArr11 = new float[2];
                            fArr11[0] = f13;
                            fArr11[z ? 1 : 0] = f14;
                            float[] fArr12 = ow8Var.e;
                            int i38 = ow8Var.b;
                            float[] copyOf2 = Arrays.copyOf(fArr12, i38);
                            Arrays.sort(copyOf2);
                            float f15 = copyOf2[i38 / 10];
                            float f16 = copyOf2[(i38 * 98) / 100];
                            float[] fArr13 = new float[2];
                            fArr13[0] = f15;
                            fArr13[z ? 1 : 0] = f16;
                            if (ow8Var.j) {
                                ow8Var.k = fArr11[0];
                                ow8Var.l = fArr11[z ? 1 : 0];
                                ow8Var.m = fArr13[0];
                                ow8Var.n = fArr13[z ? 1 : 0];
                                ow8Var.j = z;
                                ow8Var.f();
                            } else {
                                float f17 = ow8Var.k;
                                ow8Var.k = vd4.A(fArr11[0], f17, 0.3f, f17);
                                float f18 = ow8Var.l;
                                ow8Var.l = vd4.A(fArr11[z ? 1 : 0], f18, 0.3f, f18);
                                float f19 = ow8Var.m;
                                ow8Var.m = vd4.A(fArr13[0], f19, 0.3f, f19);
                                float f20 = ow8Var.n;
                                ow8Var.n = vd4.A(fArr13[z ? 1 : 0], f20, 0.3f, f20);
                            }
                            float[] fArr14 = ow8Var.f;
                            i4 = i3 - max2;
                            int i39 = (int) (d7 * 0.5d);
                            double[] dArr3 = new double[i4 + 1];
                            i5 = 0;
                            while (i5 < i4) {
                                int i40 = i5 + 1;
                                dArr3[i40] = dArr3[i5] + fArr14[i5 + max2];
                                i5 = i40;
                            }
                            float[] fArr15 = new float[i4];
                            i6 = 0;
                            while (i6 < i4) {
                                int max3 = Math.max(i17, i6 - i39);
                                int min2 = Math.min(i4, i6 + i39 + 1);
                                double d10 = dArr3[min2] - dArr3[max3];
                                int i41 = min2 - max3;
                                int i42 = max2;
                                fArr15[i6] = Math.max(0.0f, fArr14[i42 + i6] - ((float) (d10 / i41)));
                                i6++;
                                i17 = i17;
                                max2 = i42;
                            }
                            i7 = i17;
                            int i43 = max2;
                            float[] fArr16 = (float[]) fArr15.clone();
                            Arrays.sort(fArr16);
                            float max4 = Math.max(fArr16[(i4 * 99) / 100], 1.0E-6f);
                            for (i8 = i7; i8 < i4; i8++) {
                                fArr15[i8] = Math.min(fArr15[i8] / max4, 1.5f);
                            }
                            ow8Var.x = fArr15;
                            ow8Var.y = ow8Var.c[i43];
                            d = 60.0d * d7;
                            i9 = (int) (d / 180.0d);
                            i10 = (int) (d / 70.0d);
                            i11 = i7;
                            d2 = 0.0d;
                            while (i9 <= i10 && i9 < i4) {
                                i14 = i4;
                                i15 = i7;
                                double d11 = 0.0d;
                                while (i15 < i14 - i9) {
                                    d11 += fArr15[i15] * fArr15[i15 + i9];
                                    i15++;
                                    d = d;
                                }
                                double d12 = d;
                                double log = Math.log((d12 / i9) / 120.0d) / 0.6931471805599453d;
                                exp = Math.exp((-0.5d) * log * log) * d11;
                                if (exp <= d2) {
                                    d2 = exp;
                                    i11 = i9;
                                }
                                i9++;
                                i4 = i14;
                                d = d12;
                            }
                            if (i11 > 0) {
                                float[] fArr17 = ow8Var.x;
                                double d13 = i11;
                                double d14 = i11 - 1;
                                double d15 = -1.0d;
                                double d16 = 0.0d;
                                while (true) {
                                    d3 = d7;
                                    int i44 = 1;
                                    if (d14 > i11 + 1) {
                                        break;
                                    }
                                    double d17 = d15;
                                    double d18 = 0.0d;
                                    while (d18 < d14) {
                                        double d19 = d18;
                                        double d20 = 0.0d;
                                        while (true) {
                                            d4 = d17;
                                            double d21 = d19;
                                            if (d21 >= fArr17.length - i44) {
                                                break;
                                            }
                                            d20 += ow8.a(fArr17, d21);
                                            d19 = d21 + d14;
                                            d17 = d4;
                                            i44 = 1;
                                        }
                                        if (d20 > d4) {
                                            d13 = d14;
                                            d16 = d18;
                                            d17 = d20;
                                        } else {
                                            d17 = d4;
                                        }
                                        d18 += 0.5d;
                                        i44 = 1;
                                    }
                                    d14 += 0.01d;
                                    d7 = d3;
                                    d15 = d17;
                                }
                                double[] dArr4 = new double[2];
                                dArr4[i7] = d13;
                                dArr4[1] = d16;
                                double d22 = dArr4[i7] / d3;
                                double d23 = ow8Var.y;
                                double d24 = (dArr4[1] / d3) + d23;
                                boolean z2 = ow8Var.q;
                                double max5 = Math.max(d23, d9 - 0.5d);
                                if (ow8Var.q) {
                                    int c = ow8Var.c(max5);
                                    double d25 = ow8Var.s;
                                    double d26 = c - ow8Var.t;
                                    double d27 = ow8Var.r;
                                    double d28 = (d26 * d27) + d25;
                                    if (Math.abs((d22 / d27) - 1.0d) < 0.04d) {
                                        double rint = (Math.rint((d28 - d24) / d22) * d22) + d24;
                                        double d29 = ow8Var.r;
                                        ow8Var.r = ((d22 - d29) * 0.3d) + d29;
                                        ow8Var.s = ((rint - d28) * 0.3d) + d28;
                                        ow8Var.t = c;
                                        i13 = 0;
                                        ow8Var.w = 0;
                                    } else {
                                        if (ow8Var.w <= 0 || Math.abs((d22 / ow8Var.v) - 1.0d) >= 0.04d) {
                                            ow8Var.w = 1;
                                            i12 = 1;
                                        } else {
                                            i12 = ow8Var.w + 1;
                                            ow8Var.w = i12;
                                        }
                                        ow8Var.v = d22;
                                        if (i12 >= 2) {
                                            ow8Var.s = (Math.floor((max5 - d24) / d22) * d22) + d24;
                                            ow8Var.r = d22;
                                            ow8Var.t = c;
                                            i13 = 0;
                                            ow8Var.w = 0;
                                        } else {
                                            i13 = 0;
                                        }
                                    }
                                } else {
                                    ow8Var.q = true;
                                    ow8Var.r = d22;
                                    ow8Var.s = d24;
                                    i13 = i7;
                                    ow8Var.t = i13;
                                    ow8Var.u = i13;
                                    ow8Var.w = i13;
                                }
                                if (ow8Var.q) {
                                    float[] fArr18 = new float[4];
                                    int c2 = ow8Var.c(d9);
                                    for (int c3 = ow8Var.c(ow8Var.y) + 1; c3 <= c2; c3++) {
                                        int b = ow8Var.b(((c3 - ow8Var.t) * ow8Var.r) + ow8Var.s);
                                        if (b >= 0 && b < ow8Var.i) {
                                            int i45 = ((c3 % 4) + 4) % 4;
                                            fArr18[i45] = fArr18[i45] + ow8Var.g[b];
                                        }
                                    }
                                    for (int i46 = 1; i46 < 4; i46++) {
                                        if (fArr18[i46] > fArr18[i13]) {
                                            i13 = i46;
                                        }
                                    }
                                    if (!z2 || fArr18[i13] > fArr18[ow8Var.u] * 1.15f) {
                                        ow8Var.u = i13;
                                    }
                                }
                            }
                        }
                    }
                }
                i = 1;
                f2 = log102;
                dArr = ow8Var.c;
                if (i32 != dArr.length) {
                }
                double[] dArr22 = ow8Var.c;
                int i362 = ow8Var.b;
                dArr22[i362] = d6;
                ow8Var.d[i362] = log10;
                ow8Var.e[i362] = f2;
                ow8Var.f[i362] = f9;
                ow8Var.b = i362 + i2;
                ow8Var.f();
                if (d6 - ow8Var.z >= 1.0d) {
                    int max22 = Math.max(0, i3 - ((int) (d7 * 10.0d)));
                    double d92 = ow8Var.c[i3 - 1];
                    ow8Var.z = d92;
                    float[] fArr102 = ow8Var.d;
                    int i372 = ow8Var.b;
                    float[] copyOf3 = Arrays.copyOf(fArr102, i372);
                    Arrays.sort(copyOf3);
                    float f132 = copyOf3[i372 / 10];
                    float f142 = copyOf3[(i372 * 98) / 100];
                    boolean z3 = i2;
                    float[] fArr112 = new float[2];
                    fArr112[0] = f132;
                    fArr112[z3 ? 1 : 0] = f142;
                    float[] fArr122 = ow8Var.e;
                    int i382 = ow8Var.b;
                    float[] copyOf22 = Arrays.copyOf(fArr122, i382);
                    Arrays.sort(copyOf22);
                    float f152 = copyOf22[i382 / 10];
                    float f162 = copyOf22[(i382 * 98) / 100];
                    float[] fArr132 = new float[2];
                    fArr132[0] = f152;
                    fArr132[z3 ? 1 : 0] = f162;
                    if (ow8Var.j) {
                    }
                    float[] fArr142 = ow8Var.f;
                    i4 = i3 - max22;
                    int i392 = (int) (d7 * 0.5d);
                    double[] dArr32 = new double[i4 + 1];
                    i5 = 0;
                    while (i5 < i4) {
                    }
                    float[] fArr152 = new float[i4];
                    i6 = 0;
                    while (i6 < i4) {
                    }
                    i7 = i17;
                    int i432 = max22;
                    float[] fArr162 = (float[]) fArr152.clone();
                    Arrays.sort(fArr162);
                    float max42 = Math.max(fArr162[(i4 * 99) / 100], 1.0E-6f);
                    while (i8 < i4) {
                    }
                    ow8Var.x = fArr152;
                    ow8Var.y = ow8Var.c[i432];
                    d = 60.0d * d7;
                    i9 = (int) (d / 180.0d);
                    i10 = (int) (d / 70.0d);
                    i11 = i7;
                    d2 = 0.0d;
                    while (i9 <= i10) {
                        i14 = i4;
                        i15 = i7;
                        double d112 = 0.0d;
                        while (i15 < i14 - i9) {
                        }
                        double d122 = d;
                        double log2 = Math.log((d122 / i9) / 120.0d) / 0.6931471805599453d;
                        exp = Math.exp((-0.5d) * log2 * log2) * d112;
                        if (exp <= d2) {
                        }
                        i9++;
                        i4 = i14;
                        d = d122;
                    }
                    if (i11 > 0) {
                    }
                }
            }
            this.m = 0.0d;
        }
    }

    public final double b(double d) {
        int i = 0;
        double d2 = 0.0d;
        while (true) {
            nw8 nw8Var = this.u;
            if (i >= nw8Var.f) {
                return d2 * this.t;
            }
            double d3 = nw8Var.d[i] - d;
            if (d3 > 0.0d && d3 < 3.0d) {
                d2 += Math.sin(d3 * 13.0d) * Math.exp((-d3) / 0.32d) * nw8Var.e[i];
            }
            i++;
        }
    }
}
