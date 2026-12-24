// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ra9 {
    public static final tc6[] y = {new tc6(96.0d, 30.0d, 14.0d, 30.0d), new tc6(138.0d, 26.0d, -10.0d, 26.0d), new tc6(176.0d, 22.0d, 6.0d, 22.0d)};
    public double a;
    public double b;
    public double e;
    public double k;
    public double l;
    public qa9 o;
    public double p;
    public double q;
    public double r;
    public double s;
    public double c = 60.0d;
    public double d = 1.0d;
    public double f = 400.0d;
    public double g = 400.0d;
    public double h = 0.35d;
    public double i = 1.0d;
    public double j = 1.0d;
    public final ArrayList m = new ArrayList();
    public byte n = 0;
    public final double[] t = new double[3];
    public final HashMap u = new HashMap();
    public final HashMap v = new HashMap();
    public final ArrayList w = new ArrayList();
    public final double[] x = new double[2];

    public static double b(double d) {
        return Math.sqrt(d) * 2.2d;
    }

    public static double g(double d, double d2, double d3) {
        return d < d2 ? d2 - (Math.tanh((d2 - d) / 16.0d) * 16.0d) : d > d3 ? (Math.tanh((d - d3) / 16.0d) * 16.0d) + d3 : d;
    }

    public static double j(double d) {
        double d2 = d % 6.283185307179586d;
        if (d2 > 3.141592653589793d) {
            d2 -= 6.283185307179586d;
        }
        return d2 <= -3.141592653589793d ? d2 + 6.283185307179586d : d2;
    }

    public final void a(qa9 qa9Var, double d, double d2) {
        HashMap hashMap = this.v;
        double[] dArr = (double[]) hashMap.get(qa9Var);
        if (dArr == null) {
            dArr = new double[2];
            hashMap.put(qa9Var, dArr);
        }
        dArr[0] = dArr[0] + d;
        dArr[1] = dArr[1] + d2;
    }

    public final qa9 c(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.m;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((qa9) arrayList.get(i)).a == j) {
                return (qa9) arrayList.get(i);
            }
            i++;
        }
    }

    public final double d(tc6 tc6Var, double d, double d2) {
        double d3 = 1.5707963267948966d;
        double d4 = Double.MAX_VALUE;
        for (int i = 0; i <= 72; i++) {
            double d5 = (((i * 0.84d) / 72.0d) + 0.08d) * 3.141592653589793d;
            double[] dArr = this.t;
            f(tc6Var, d5, dArr);
            double hypot = Math.hypot(dArr[0] - d, dArr[1] - d2);
            if (hypot < d4) {
                d4 = hypot;
                d3 = d5;
            }
        }
        return d3;
    }

    public final void e(qa9 qa9Var, double d, double d2, double d3) {
        tc6 tc6Var = qa9Var.c;
        double d4 = qa9Var.e;
        double[] dArr = this.x;
        i(tc6Var, d4, dArr);
        double max = Math.max(Math.hypot(dArr[0], dArr[1]), 1.0d);
        double d5 = dArr[0] / max;
        double d6 = dArr[1] / max;
        double d7 = (d2 * d6) + (d * d5);
        qa9Var.f = ((d7 / max) * 0.5d * d3) + qa9Var.f;
        qa9Var.j = ((d - ((d5 * d7) * 0.5d)) * d3) + qa9Var.j;
        qa9Var.k = ((d2 - ((d6 * d7) * 0.5d)) * d3) + qa9Var.k;
    }

    public final void f(tc6 tc6Var, double d, double[] dArr) {
        double d2 = tc6Var.b * this.d;
        double cos = Math.cos(d) * d2;
        double sin = Math.sin(d) * d2;
        double d3 = tc6Var.c;
        double sin2 = Math.sin(d3) * sin;
        double cos2 = Math.cos(d3) * Math.sin(d) * d2;
        double d4 = this.a;
        double d5 = tc6Var.d;
        dArr[0] = j19.d(d5, cos, d4) - (Math.sin(d5) * sin2);
        dArr[1] = j19.d(d5, sin2, (Math.sin(d5) * cos) + this.b);
        dArr[2] = cos2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(double d, double d2, boolean z, kc9 kc9Var) {
        int i;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7;
        double d8;
        double d9;
        double d10;
        double d11;
        HashMap hashMap;
        int i2;
        double d12;
        double d13;
        qa9 qa9Var;
        double d14;
        double d15;
        double d16;
        HashMap hashMap2;
        int i3;
        double d17;
        double d18;
        double d19;
        double d20;
        double d21;
        ra9 ra9Var = this;
        kc9 kc9Var2 = kc9Var;
        double d22 = 0.0d;
        double min = Math.min(Math.max(d, 0.0d), 0.03333333333333333d);
        HashMap hashMap3 = ra9Var.u;
        hashMap3.clear();
        ArrayList arrayList = ra9Var.w;
        arrayList.clear();
        ArrayList arrayList2 = ra9Var.m;
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            qa9 qa9Var2 = (qa9) obj;
            if (!qa9Var2.N) {
                arrayList.add(qa9Var2);
            }
        }
        int size2 = arrayList.size();
        if (size2 <= 1) {
            d3 = 0.0d;
            i = 0;
        } else {
            double d23 = 6.283185307179586d / size2;
            Collections.sort(arrayList, new wv7((byte) 14));
            double d24 = 0.0d;
            double d25 = 0.0d;
            i = 0;
            int i5 = 0;
            while (i5 < size2) {
                double d26 = d23;
                double d27 = i5 * d26;
                double cos = Math.cos(((qa9) arrayList.get(i5)).e - d27) + d24;
                d22 += Math.sin(((qa9) arrayList.get(i5)).e - d27);
                i5++;
                d23 = d26;
                d25 = d25;
                d24 = cos;
            }
            d3 = d25;
            double d28 = d23;
            double atan2 = Math.atan2(d22, d24);
            for (int i6 = 0; i6 < size2; i6++) {
                qa9 qa9Var3 = (qa9) arrayList.get(i6);
                hashMap3.put(qa9Var3, Double.valueOf(j((qa9Var3.e - atan2) - (i6 * d28)) * ra9Var.i));
            }
        }
        int size3 = arrayList2.size();
        int i7 = i;
        int i8 = i7;
        while (i8 < size3) {
            Object obj2 = arrayList2.get(i8);
            i8++;
            if (!((qa9) obj2).N) {
                i7++;
            }
        }
        double d29 = -min;
        double d30 = d29 / 0.4d;
        ra9Var.j = ((1.0d - Math.exp(d30)) * ((Math.max(i7, 1) <= 3 ? 1.0d : Math.max(0.5d, 0.92d - ((r4 - 4) * 0.06d))) - ra9Var.j)) + ra9Var.j;
        double d31 = kc9Var2 != null ? kc9Var2.t : d3;
        if (d31 > d3) {
            ic9 ic9Var = kc9Var2.u;
            d6 = ic9Var.a;
            d5 = 1.0d;
            d7 = ic9Var.b;
            d4 = d31;
            d8 = ic9Var.c;
        } else {
            d4 = d31;
            d5 = 1.0d;
            d6 = d3;
            d7 = d6;
            d8 = d7;
        }
        double d32 = ra9Var.k;
        ra9Var.k = ((d5 - Math.exp(d30)) * (((((ra9Var.i * ra9Var.h) * d4) * 0.35d) * d8) - d32)) + d32;
        double d33 = ra9Var.l;
        double d34 = d29 / 0.08d;
        ra9Var.l = d33 + ((d5 - Math.exp(d34)) * ((d6 * d4) - d33));
        int i9 = i;
        while (true) {
            double d35 = 9.0d;
            d9 = 0.01d;
            if (i9 >= arrayList2.size()) {
                break;
            }
            qa9 qa9Var4 = (qa9) arrayList2.get(i9);
            boolean z2 = qa9Var4 == ra9Var.o ? 1 : i;
            qa9Var4.F = z2;
            tc6 tc6Var = qa9Var4.c;
            if (z2 == 0) {
                if (ra9Var.n != 1) {
                    Double d36 = (Double) hashMap3.get(qa9Var4);
                    double doubleValue = d36 == null ? d3 : d36.doubleValue();
                    hashMap2 = hashMap3;
                    i3 = i9;
                    double min2 = Math.min(Math.max(doubleValue * (-0.6d), -0.55d), 0.55d);
                    double d37 = ra9Var.h;
                    double d38 = (((d37 > d3 ? 1 : i) * min2) + d5) * ra9Var.i * d37;
                    double d39 = qa9Var4.f;
                    qa9Var4.f = ((d5 - Math.exp(d29 / 0.9d)) * (d38 - d39)) + d39;
                } else {
                    hashMap2 = hashMap3;
                    i3 = i9;
                }
                double min3 = Math.min(Math.max(qa9Var4.f, -8.0d), 8.0d);
                qa9Var4.f = min3;
                qa9Var4.e = ((min3 + ra9Var.k) * min) + qa9Var4.e;
            } else {
                hashMap2 = hashMap3;
                i3 = i9;
            }
            double b = (((((qa9Var4.F ? 1.0d : 0.0d) - qa9Var4.m) * 200.0d) - ((z ? b(200.0d) : 15.0d) * qa9Var4.n)) * min) + qa9Var4.n;
            qa9Var4.n = b;
            qa9Var4.m = (b * min) + qa9Var4.m;
            double d40 = qa9Var4.M;
            boolean z3 = qa9Var4.N;
            double b2 = (((((!z3 ? 1 : 0) - qa9Var4.L) * 160.0d) - ((z ? b(160.0d) : z3 ? 14.0d : 9.5d) * qa9Var4.M)) * min) + d40;
            qa9Var4.M = b2;
            double d41 = (b2 * min) + qa9Var4.L;
            qa9Var4.L = d41;
            if (qa9Var4.N) {
                d17 = d3;
                qa9Var4.L = Math.max(d41, d17);
            } else {
                d17 = d3;
            }
            double d42 = min;
            HashMap hashMap4 = hashMap2;
            double min4 = Math.min(Math.max(qa9Var4.m, d17), d5);
            double d43 = qa9Var4.e;
            double[] dArr = ra9Var.t;
            ra9Var.f(tc6Var, d43, dArr);
            double d44 = dArr[i];
            double d45 = dArr[1];
            double d46 = dArr[2];
            if (qa9Var4.F) {
                double d47 = qa9Var4.E * 0.45d;
                d18 = d44;
                double hypot = Math.hypot(ra9Var.q, ra9Var.r);
                double tanh = hypot > 0.01d ? (hypot - (Math.tanh(hypot / 110.0d) * 55.0d)) / hypot : 0.0d;
                double g = g(((ra9Var.q * tanh) + d18) - (34.0d * min4), 0.0d + d47, ra9Var.f - d47);
                d20 = g(((ra9Var.r * tanh) + d45) - (46.0d * min4), ra9Var.e + d47, ra9Var.g - d47) - d45;
                d21 = g - d18;
                d19 = Math.max(0.0d, 40.0d - d46);
            } else {
                d18 = d44;
                d19 = 0.0d;
                d20 = 0.0d;
                d21 = 0.0d;
            }
            boolean z4 = qa9Var4.F;
            double d48 = z4 ? 260.0d : 90.0d;
            if (z4) {
                d35 = z ? b(260.0d) : 26.0d;
            } else if (z) {
                d35 = b(90.0d);
            }
            double d49 = qa9Var4.j;
            double d50 = d19;
            double d51 = qa9Var4.g;
            double d52 = ((((d21 - d51) * d48) - (d49 * d35)) * d42) + d49;
            qa9Var4.j = d52;
            double d53 = qa9Var4.k;
            double d54 = qa9Var4.h;
            double d55 = ((((d20 - d54) * d48) - (d53 * d35)) * d42) + d53;
            qa9Var4.k = d55;
            double d56 = qa9Var4.l;
            double d57 = qa9Var4.i;
            double d58 = ((((d50 - d57) * d48) - (d35 * d56)) * d42) + d56;
            qa9Var4.l = d58;
            double d59 = (d52 * d42) + d51;
            qa9Var4.g = d59;
            double d60 = (d55 * d42) + d54;
            qa9Var4.h = d60;
            double d61 = (d58 * d42) + d57;
            qa9Var4.i = d61;
            qa9Var4.A = d18 + d59;
            qa9Var4.B = d45 + d60;
            qa9Var4.C = d46 + d61;
            double b3 = (qa9Var4.F || d4 <= 0.001d) ? 0.0d : kc9Var2.b(Math.hypot(d18 - ra9Var.a, d45 - ra9Var.b) / 650.0d);
            double d62 = 170 - (qa9Var4.d * 35);
            double d63 = b3;
            double b4 = ((((ra9Var.l - qa9Var4.G) * d62) - ((z ? b(d62) : 12.0d) * qa9Var4.H)) * d42) + qa9Var4.H;
            qa9Var4.H = b4;
            qa9Var4.G = (b4 * d42) + qa9Var4.G;
            qa9Var4.I = Math.min((ra9Var.l * 0.55d) + (0.25d * d4 * d7), 1.0d);
            qa9Var4.J = Math.min((Math.abs(qa9Var4.G) * 0.5d) + (d4 * 0.4d * d7) + 1.0d, 1.5d);
            if (qa9Var4.K) {
                double d64 = qa9Var4.g;
                double d65 = qa9Var4.h;
                double d66 = (d65 * d65) + (d64 * d64);
                double d67 = qa9Var4.i;
                if (Math.sqrt((d67 * d67) + d66) < 3.0d) {
                    double d68 = qa9Var4.j;
                    double d69 = qa9Var4.k;
                    double d70 = (d69 * d69) + (d68 * d68);
                    double d71 = qa9Var4.l;
                    if (Math.sqrt((d71 * d71) + d70) < 30.0d) {
                        qa9Var4.K = i;
                    }
                }
            }
            double d72 = tc6Var.b;
            double d73 = ra9Var.d;
            qa9Var4.E = ((d4 * 0.02d * d7) + (0.12d * d63) + 1.0d) * Math.max(qa9Var4.L, 0.0d) * ((min4 * 1.0d) + 1.0d) * tc6Var.e * d73 * ra9Var.j * (((1.0d - min4) * (d46 / (d72 * d73)) * 0.32d) + 1.0d);
            i9 = i3 + 1;
            kc9Var2 = kc9Var;
            hashMap3 = hashMap4;
            min = d42;
            i = 0;
            d3 = 0.0d;
            d5 = 1.0d;
        }
        double d74 = min;
        for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
            qa9 qa9Var5 = (qa9) arrayList2.get(size4);
            if (qa9Var5.N && qa9Var5.L < 0.02d) {
                arrayList2.remove(size4);
            }
        }
        if (d74 <= 0.0d) {
            d10 = d29;
            d11 = d74;
        } else {
            HashMap hashMap5 = ra9Var.v;
            hashMap5.clear();
            int i10 = 0;
            while (i10 < arrayList2.size()) {
                qa9 qa9Var6 = (qa9) arrayList2.get(i10);
                if (!qa9Var6.K || qa9Var6.F) {
                    hashMap = hashMap5;
                    i2 = i10;
                    d12 = d29;
                    d13 = d74;
                } else {
                    int i11 = 0;
                    while (i11 < arrayList2.size()) {
                        qa9 qa9Var7 = (qa9) arrayList2.get(i11);
                        if (qa9Var7 != qa9Var6 && !qa9Var7.F) {
                            double d75 = qa9Var6.E + qa9Var7.E + 4.0d;
                            double min5 = 1.0d - Math.min(Math.abs(qa9Var6.C - qa9Var7.C) / (d75 * 1.5d), 1.0d);
                            if (min5 > 0.0d) {
                                double d76 = qa9Var7.A - qa9Var6.A;
                                double d77 = qa9Var7.B - qa9Var6.B;
                                double hypot2 = Math.hypot(d76, d77);
                                if (hypot2 < d9) {
                                    hypot2 = d9;
                                    d76 = 1.0d;
                                    d77 = 0.0d;
                                }
                                double d78 = d75 - hypot2;
                                if (d78 > 0.0d) {
                                    double d79 = d76 / hypot2;
                                    double d80 = d77 / hypot2;
                                    qa9 qa9Var8 = qa9Var6;
                                    double min6 = ((d78 * 260.0d) - (Math.min(((qa9Var7.k - qa9Var6.k) * d80) + ((qa9Var7.j - qa9Var6.j) * d79), 0.0d) * 40.0d)) * min5;
                                    double d81 = -d79;
                                    d14 = d29;
                                    double d82 = -d80;
                                    d15 = d74;
                                    e(qa9Var8, d81 * min6 * 0.5d, d82 * min6 * 0.5d, d15);
                                    e(qa9Var7, d79 * min6 * 0.5d, d80 * min6 * 0.5d, d15);
                                    double min7 = Math.min(d78 / Math.max(Math.min(qa9Var8.E, qa9Var7.E), 1.0d), 0.3d);
                                    a(qa9Var8, d79 * min7, d80 * min7);
                                    qa9Var = qa9Var8;
                                    ra9Var = this;
                                    ra9Var.a(qa9Var7, d81 * min7, d82 * min7);
                                    i11++;
                                    d74 = d15;
                                    qa9Var6 = qa9Var;
                                    d29 = d14;
                                }
                            }
                        }
                        qa9Var = qa9Var6;
                        d14 = d29;
                        d15 = d74;
                        i11++;
                        d74 = d15;
                        qa9Var6 = qa9Var;
                        d29 = d14;
                    }
                    qa9 qa9Var9 = qa9Var6;
                    d12 = d29;
                    d13 = d74;
                    if (Math.abs(qa9Var9.C) >= ra9Var.c) {
                        hashMap = hashMap5;
                        i2 = i10;
                    } else {
                        double d83 = qa9Var9.A - ra9Var.a;
                        double d84 = qa9Var9.B - ra9Var.b;
                        hashMap = hashMap5;
                        i2 = i10;
                        double max = Math.max(Math.hypot(d83, d84), d9);
                        double d85 = ((qa9Var9.E * 0.7d) + ra9Var.c) - max;
                        if (d85 > 0.0d) {
                            double d86 = d83 / max;
                            double d87 = d84 / max;
                            double min8 = (d85 * 260.0d) - (Math.min((qa9Var9.k * d87) + (qa9Var9.j * d86), 0.0d) * 40.0d);
                            e(qa9Var9, d86 * min8, d87 * min8, d13);
                        }
                    }
                }
                i10 = i2 + 1;
                ra9Var = this;
                d74 = d13;
                hashMap5 = hashMap;
                d29 = d12;
                d9 = 0.01d;
            }
            HashMap hashMap6 = hashMap5;
            d10 = d29;
            d11 = d74;
            double exp = 1.0d - Math.exp(d34);
            int size5 = arrayList2.size();
            int i12 = 0;
            while (i12 < size5) {
                Object obj3 = arrayList2.get(i12);
                i12++;
                qa9 qa9Var10 = (qa9) obj3;
                double[] dArr2 = (double[]) hashMap6.get(qa9Var10);
                double d88 = qa9Var10.y;
                qa9Var10.y = (((dArr2 == null ? 0.0d : dArr2[0]) - d88) * exp) + d88;
                double d89 = qa9Var10.z;
                qa9Var10.z = (((dArr2 == null ? 0.0d : dArr2[1]) - d89) * exp) + d89;
            }
        }
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            qa9 qa9Var11 = (qa9) arrayList2.get(i13);
            if (qa9Var11.x && d11 > 0.0d) {
                double exp2 = 1.0d - Math.exp(d10 / 0.05d);
                double d90 = qa9Var11.t;
                qa9Var11.t = ((((qa9Var11.A - qa9Var11.v) / d11) - d90) * exp2) + d90;
                double d91 = qa9Var11.u;
                qa9Var11.u = ((((qa9Var11.B - qa9Var11.w) / d11) - d91) * exp2) + d91;
            }
            qa9Var11.v = qa9Var11.A;
            qa9Var11.w = qa9Var11.B;
            qa9Var11.x = true;
            double d92 = (-qa9Var11.t) * 0.03d;
            double d93 = (-qa9Var11.u) * 0.03d;
            if (qa9Var11.F) {
                double hypot3 = Math.hypot(qa9Var11.g, qa9Var11.h);
                if (hypot3 > 1.0d) {
                    double min9 = Math.min(hypot3 / 220.0d, 1.0d) * qa9Var11.E * 0.4d;
                    d92 -= (qa9Var11.g / hypot3) * min9;
                    d93 -= (qa9Var11.h / hypot3) * min9;
                }
            }
            double b5 = z ? b(170.0d) : 9.0d;
            double d94 = qa9Var11.r;
            double d95 = d92;
            double d96 = qa9Var11.p;
            double d97 = ((((d95 - d96) * 170.0d) - (b5 * d94)) * d11) + d94;
            qa9Var11.r = d97;
            double d98 = qa9Var11.s;
            double d99 = qa9Var11.q;
            double d100 = ((((d93 - d99) * 170.0d) - (b5 * d98)) * d11) + d98;
            qa9Var11.s = d100;
            qa9Var11.p = (d97 * d11) + d96;
            qa9Var11.q = (d100 * d11) + d99;
            if (Double.isNaN(qa9Var11.o)) {
                d16 = 0.0d;
            } else {
                double d101 = d2 - qa9Var11.o;
                d16 = Math.sin(16.0d * d101) * Math.exp((-6.0d) * d101);
                if (d101 > 1.5d) {
                    qa9Var11.o = Double.NaN;
                }
            }
            qa9Var11.D = qa9Var11.E * ((d16 * 0.1d) + 1.0d);
        }
    }

    public final void i(tc6 tc6Var, double d, double[] dArr) {
        double[] dArr2 = this.t;
        f(tc6Var, d + 0.001d, dArr2);
        double d2 = dArr2[0];
        double d3 = dArr2[1];
        f(tc6Var, d - 0.001d, dArr2);
        dArr[0] = (d2 - dArr2[0]) / 0.002d;
        dArr[1] = (d3 - dArr2[1]) / 0.002d;
    }
}
