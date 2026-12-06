// default package

import android.graphics.Color;
import android.util.SparseIntArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qvb {
    public int a;
    public rvb b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public long j;
    public long k;
    public long l;
    public long m;
    public float p;
    public boolean q;
    public TLRPC.TL_theme r;
    public TLRPC.TL_wallPaper s;
    public int t;
    public String u;
    public String v;
    public TLRPC.InputFile w;
    public TLRPC.InputFile x;
    public mvb y;
    public boolean z;
    public int n = 45;
    public String o = "";
    public final float[] A = new float[3];

    public static int a(SparseIntArray sparseIntArray, int... iArr) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < iArr.length; i5++) {
            if (sparseIntArray.indexOfKey(iArr[i5]) >= 0) {
                try {
                    int i6 = sparseIntArray.get(iArr[i5]);
                    i2 += Color.red(i6);
                    i3 += Color.green(i6);
                    i4 += Color.blue(i6);
                    i++;
                } catch (Exception unused) {
                }
            }
        }
        if (i == 0) {
            return 0;
        }
        return Color.argb(yt7.d4, i2 / i, i3 / i, i4 / i);
    }

    public static int c(SparseIntArray sparseIntArray, int i) {
        int i2;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey < 0 && (i2 = svb.gm.get(i, -1)) >= 0) {
            indexOfKey = sparseIntArray.indexOfKey(i2);
        }
        return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : svb.fm[i];
    }

    public static void g(SparseIntArray sparseIntArray) {
        for (int i = svb.qb; i < svb.xb; i++) {
            sparseIntArray.delete(i);
            sparseIntArray.put(i, svb.fm[i]);
        }
        for (int i2 = svb.yb; i2 < svb.Kc; i2++) {
            sparseIntArray.delete(i2);
            sparseIntArray.put(i2, svb.fm[i2]);
        }
        for (int i3 = svb.Lc; i3 < svb.Tc; i3++) {
            sparseIntArray.delete(i3);
            sparseIntArray.put(i3, svb.fm[i3]);
        }
    }

    public final int b(int i, int i2) {
        float[] fArr = this.A;
        Color.colorToHSV(i2, fArr);
        float f = fArr[0];
        Color.colorToHSV(i, fArr);
        float f2 = fArr[1];
        if (f2 <= 0.0f) {
            fArr[0] = f;
        }
        fArr[1] = pvb.f(f2, 0.6f, 1.0f, 0.0f);
        fArr[2] = Math.max(0.0f, Math.min(1.0f, fArr[2] - 0.05f));
        return Color.HSVToColor(30, fArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x052c, code lost:
    
        if (r14 < 85.0f) goto L210;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0547  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2) {
        int valueAt;
        int i;
        float f;
        int i2;
        boolean O1;
        int i3;
        char c;
        int valueAt2;
        int valueAt3;
        TLRPC.TL_theme tL_theme;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        float[] O0 = svb.O0(1);
        float[] O02 = svb.O0(2);
        Color.colorToHSV(this.b.Y, O0);
        Color.colorToHSV(this.c, O02);
        boolean o = this.b.o();
        if (this.c != this.b.Y || this.d != 0) {
            int i11 = 0;
            while (true) {
                int[] iArr = svb.fm;
                if (i11 >= iArr.length) {
                    break;
                }
                if (!svb.hm.contains(Integer.valueOf(i11))) {
                    int indexOfKey = sparseIntArray.indexOfKey(i11);
                    if (indexOfKey < 0) {
                        int i12 = svb.gm.get(i11, -1);
                        if (i12 < 0 || sparseIntArray.indexOfKey(i12) < 0) {
                            valueAt = iArr[i11];
                        }
                    } else {
                        valueAt = sparseIntArray.valueAt(indexOfKey);
                    }
                    int D = svb.D(O0, O02, valueAt, o, valueAt);
                    if (D != valueAt) {
                        sparseIntArray2.put(i11, D);
                    }
                }
                i11++;
            }
        }
        int i13 = this.e;
        if ((i13 == 0 && this.c == 0) || this.f == 0) {
            i = 1;
            c = 2;
            f = 0.705f;
            i2 = 0;
            i3 = 0;
        } else {
            if (i13 == 0) {
                i13 = this.c;
            }
            int i14 = svb.rb;
            int i15 = sparseIntArray.get(i14);
            if (i15 == 0) {
                i15 = svb.fm[i14];
            }
            int F0 = ul.F0(i13, svb.D(O0, O02, i15, o, i15));
            i = 1;
            int F02 = ul.F0(i13, this.f);
            char c2 = 2;
            int i16 = this.g;
            f = 0.705f;
            int i17 = this.e;
            i2 = 0;
            int i18 = this.f;
            if (i16 != 0) {
                int x0 = ul.x0(ul.x0(i17, i18), this.g);
                int i19 = this.h;
                if (i19 != 0) {
                    x0 = ul.x0(x0, i19);
                }
                O1 = ul.B(x0) > 0.705f;
            } else {
                O1 = svb.O1(i17, i18);
            }
            i3 = (!O1 || F0 > 35000 || F02 > 35000) ? 0 : 1;
            float[] O03 = svb.O0(3);
            float[] O04 = svb.O0(4);
            Color.colorToHSV(i15, O03);
            Color.colorToHSV(i13, O04);
            float min = Math.min((O03[1] * 1.5f) / O0[1], 1.0f);
            O03[0] = (O04[0] - O03[0]) + O0[0];
            O03[1] = (O04[1] * O0[1]) / O03[1];
            float f2 = ((((O04[2] / O03[2]) + min) - 1.0f) * O0[2]) / min;
            O03[2] = f2;
            c = c2;
            if (f2 >= 0.3f) {
                i13 = Color.HSVToColor(yt7.d4, O03);
                c = c2;
            }
        }
        int i20 = (i13 == 0 || (((i9 = this.b.Y) == 0 || i13 == i9) && ((i10 = this.c) == 0 || i10 == i13))) ? i2 : i;
        if (i20 != 0 || this.d != 0) {
            int i21 = this.d;
            if (i21 != 0) {
                Color.colorToHSV(i21, O02);
            } else {
                Color.colorToHSV(i13, O02);
            }
            for (int i22 = svb.yb; i22 < svb.Kc; i22++) {
                int indexOfKey2 = sparseIntArray.indexOfKey(i22);
                if (indexOfKey2 < 0) {
                    int i23 = svb.gm.get(i22, -1);
                    if (i23 < 0 || sparseIntArray.get(i23, -1) < 0) {
                        valueAt3 = svb.fm[i22];
                    }
                } else {
                    valueAt3 = sparseIntArray.valueAt(indexOfKey2);
                }
                int D2 = svb.D(O0, O02, valueAt3, o, valueAt3);
                if (D2 != valueAt3) {
                    sparseIntArray2.put(i22, D2);
                }
            }
            int[] iArr2 = svb.wl;
            int length = iArr2.length;
            for (int i24 = i2; i24 < length; i24++) {
                int i25 = iArr2[i24];
                int indexOfKey3 = sparseIntArray.indexOfKey(i25);
                int valueAt4 = indexOfKey3 < 0 ? svb.fm[i25] : sparseIntArray.valueAt(indexOfKey3);
                int D3 = svb.D(O0, O02, valueAt4, o, valueAt4);
                if (D3 != valueAt4) {
                    sparseIntArray2.put(i25, D3);
                }
            }
            if (i20 != 0) {
                Color.colorToHSV(i13, O02);
                for (int i26 = svb.qb; i26 < svb.xb; i26++) {
                    int indexOfKey4 = sparseIntArray.indexOfKey(i26);
                    if (indexOfKey4 < 0) {
                        int i27 = svb.gm.get(i26, -1);
                        if (i27 < 0 || sparseIntArray.get(i27, -1) < 0) {
                            valueAt2 = svb.fm[i26];
                        }
                    } else {
                        valueAt2 = sparseIntArray.valueAt(indexOfKey4);
                    }
                    int D4 = svb.D(O0, O02, valueAt2, o, valueAt2);
                    if (D4 != valueAt2) {
                        sparseIntArray2.put(i26, D4);
                    }
                }
            }
        }
        if (i3 == 0 && (i4 = this.f) != 0) {
            int i28 = this.g;
            int i29 = this.e;
            if (i28 != 0) {
                int x02 = ul.x0(ul.x0(i29, i4), this.g);
                int i30 = this.h;
                if (i30 != 0) {
                    x02 = ul.x0(x02, i30);
                }
                i5 = ul.B(x02) > f ? i : i2;
            } else {
                i5 = svb.O1(i29, i4);
            }
            if (i5 != 0) {
                i8 = -14606047;
                i6 = -11184811;
                i7 = 1291845632;
            } else {
                i6 = -1118482;
                i7 = 1308622847;
                i8 = -1;
            }
            if (this.d == 0) {
                sparseIntArray2.put(svb.hc, i7);
                sparseIntArray2.put(svb.ic, i7);
                sparseIntArray2.put(svb.nc, i7);
                sparseIntArray2.put(svb.oc, i7);
                sparseIntArray2.put(svb.pc, i7);
                sparseIntArray2.put(svb.qc, i8);
                sparseIntArray2.put(svb.rc, i7);
                sparseIntArray2.put(svb.sc, i7);
                sparseIntArray2.put(svb.tc, i8);
                sparseIntArray2.put(svb.Yc, i8);
                sparseIntArray2.put(svb.Pb, i8);
                sparseIntArray2.put(svb.Qb, i8);
                sparseIntArray2.put(svb.Rb, i8);
                sparseIntArray2.put(svb.Sb, i8);
                sparseIntArray2.put(svb.Tb, i8);
                sparseIntArray2.put(svb.Xb, i8);
                sparseIntArray2.put(svb.Yb, i8);
                sparseIntArray2.put(svb.Mb, i8);
                sparseIntArray2.put(svb.Nb, i8);
                sparseIntArray2.put(svb.Ob, i8);
                sparseIntArray2.put(svb.Ib, i8);
                sparseIntArray2.put(svb.Jb, i8);
                sparseIntArray2.put(svb.kc, i8);
                sparseIntArray2.put(svb.wc, i8);
                sparseIntArray2.put(svb.Zb, i8);
                sparseIntArray2.put(svb.cc, i8);
                sparseIntArray2.put(svb.dc, i8);
                sparseIntArray2.put(svb.Ab, i8);
                sparseIntArray2.put(svb.Bb, i8);
                sparseIntArray2.put(svb.Cb, i8);
                sparseIntArray2.put(svb.Db, i8);
                sparseIntArray2.put(svb.Eb, i8);
                sparseIntArray2.put(svb.Fb, i8);
                sparseIntArray2.put(svb.Kb, i8);
                sparseIntArray2.put(svb.Lb, i8);
                sparseIntArray2.put(svb.jc, i8);
                sparseIntArray2.put(svb.ec, i8);
                sparseIntArray2.put(svb.lc, i6);
                sparseIntArray2.put(svb.mc, i6);
                sparseIntArray2.put(svb.ac, i6);
                sparseIntArray2.put(svb.bc, i6);
                sparseIntArray2.put(svb.xc, i6);
                sparseIntArray2.put(svb.yc, i6);
                sparseIntArray2.put(svb.Bc, i6);
                sparseIntArray2.put(svb.Cc, i6);
                sparseIntArray2.put(svb.Ec, i8);
                sparseIntArray2.put(svb.Fc, i8);
                sparseIntArray2.put(svb.uc, this.e);
                sparseIntArray2.put(svb.vc, this.e);
                sparseIntArray2.put(svb.Gb, this.e);
                sparseIntArray2.put(svb.Hb, this.e);
            }
            sparseIntArray2.put(svb.Ub, i8);
            sparseIntArray2.put(svb.Vb, i8);
            sparseIntArray2.put(svb.Wb, i8);
            sparseIntArray2.put(svb.Wc, i8);
        }
        if (i3 != 0) {
            int i31 = svb.Ec;
            if (ul.F0(-1, sparseIntArray2.indexOfKey(i31) >= 0 ? sparseIntArray2.get(i31) : i2) < 5000) {
                i3 = i2;
            }
        }
        int i32 = this.e;
        if (i32 != 0 && this.f != 0) {
            sparseIntArray2.put(svb.rb, i32);
            sparseIntArray2.put(svb.ub, this.f);
            int i33 = this.g;
            if (i33 != 0) {
                sparseIntArray2.put(svb.vb, i33);
                int i34 = this.h;
                if (i34 != 0) {
                    sparseIntArray2.put(svb.wb, i34);
                }
            }
            sparseIntArray2.put(svb.Rc, this.i ? 1 : 0);
        }
        long j = this.j;
        int i35 = (int) j;
        if (i35 != 0) {
            sparseIntArray2.put(svb.Ee, i35);
        } else if (j != 0) {
            sparseIntArray2.delete(svb.Ee);
        }
        long j2 = this.k;
        int i36 = (int) j2;
        if (i36 != 0) {
            sparseIntArray2.put(svb.Fe, i36);
        } else if (j2 != 0) {
            sparseIntArray2.delete(svb.Fe);
        }
        long j3 = this.l;
        int i37 = (int) j3;
        if (i37 != 0) {
            sparseIntArray2.put(svb.Ge, i37);
        } else if (j3 != 0) {
            sparseIntArray2.delete(svb.Ge);
        }
        long j4 = this.m;
        int i38 = (int) j4;
        if (i38 != 0) {
            sparseIntArray2.put(svb.He, i38);
        } else if (j4 != 0) {
            sparseIntArray2.delete(svb.He);
        }
        int i39 = this.n;
        if (i39 != 45) {
            sparseIntArray2.put(svb.Ie, i39);
        }
        int i40 = svb.rb;
        int i41 = sparseIntArray2.get(i40);
        if (i41 == 0) {
            i41 = svb.y0(sparseIntArray2, i40, null);
        }
        int i42 = svb.ra;
        int i43 = sparseIntArray2.get(i42);
        if (i43 == 0) {
            i43 = svb.y0(sparseIntArray2, i42, null);
        }
        if (this.c != this.b.Y || this.e != 0 || ((tL_theme = this.r) != null && tL_theme.emoticon != null)) {
            int c3 = c(sparseIntArray2, svb.Rb);
            sparseIntArray2.put(svb.La, (-16777216) | i41);
            sparseIntArray2.put(svb.Ma, c(sparseIntArray2, svb.jc));
            sparseIntArray2.put(svb.Na, c(sparseIntArray2, svb.Cb));
            sparseIntArray2.put(svb.Pa, c3);
            sparseIntArray2.put(svb.Qa, c(sparseIntArray2, svb.Tb));
            sparseIntArray2.put(svb.Oa, svb.r1(0.1f, c3));
            sparseIntArray2.put(svb.bb, c(sparseIntArray2, svb.wc));
            sparseIntArray2.put(svb.cb, c(sparseIntArray2, svb.Ec));
            sparseIntArray2.put(svb.db, c(sparseIntArray2, svb.Gb));
            sparseIntArray2.put(svb.eb, c(sparseIntArray2, svb.xc));
            sparseIntArray2.put(svb.fb, c(sparseIntArray2, svb.zc));
            sparseIntArray2.put(svb.gb, c(sparseIntArray2, svb.jl));
            sparseIntArray2.put(svb.Ya, c(sparseIntArray2, svb.Jc));
        }
        TLRPC.TL_theme tL_theme2 = this.r;
        if (tL_theme2 != null && tL_theme2.emoticon != null && !o) {
            sparseIntArray2.delete(svb.yd);
            int a = a(sparseIntArray2, svb.Fe, svb.Ge, svb.He);
            if (a == 0) {
                a = a(sparseIntArray2, svb.Ee);
            }
            if (a == 0) {
                a = this.c;
            }
            int b = b(i41, a);
            sparseIntArray2.put(svb.Pc, b);
            sparseIntArray2.put(svb.Sc, b);
            sparseIntArray2.put(svb.sb, svb.v(i41, b));
            int b2 = b(i43, this.c);
            sparseIntArray2.put(svb.sa, b2);
            sparseIntArray2.put(svb.Uc, svb.v(i43, b2));
        }
        float[] fArr = this.A;
        if (!o) {
            sparseIntArray2.put(svb.lg, h(i43, this.c));
            sparseIntArray2.put(svb.Mc, h(i41, this.c));
            int i44 = svb.Nc;
            Color.colorToHSV(this.c, fArr);
            float f3 = fArr[i2];
            Color.colorToHSV(i41, fArr);
            float f4 = fArr[i];
            if (f4 > 0.0f) {
                float f5 = fArr[i2];
                if (f5 > 45.0f) {
                }
                fArr[i] = pvb.f(f4, 0.6f, 1.0f, 0.0f);
                float f6 = fArr[c];
                fArr[c] = Math.max(0.0f, Math.min(1.0f, f6 - (f6 <= 0.7f ? 0.25f : 0.125f)));
                sparseIntArray2.put(i44, svb.v(i41, Color.HSVToColor(yt7.d4, fArr)));
            }
            fArr[i2] = f3;
            fArr[i] = pvb.f(f4, 0.6f, 1.0f, 0.0f);
            float f62 = fArr[c];
            fArr[c] = Math.max(0.0f, Math.min(1.0f, f62 - (f62 <= 0.7f ? 0.25f : 0.125f)));
            sparseIntArray2.put(i44, svb.v(i41, Color.HSVToColor(yt7.d4, fArr)));
        }
        Color.colorToHSV(svb.y0(sparseIntArray2, svb.n6, null), fArr);
        float f7 = fArr[i2];
        sparseIntArray2.put(svb.Oc, f(i41, f7, o));
        sparseIntArray2.put(svb.ng, f(i43, f7, o));
        int i45 = svb.Xc;
        int i46 = sparseIntArray2.get(i45);
        if (i46 == 0) {
            i46 = svb.y0(sparseIntArray2, i45, null);
        }
        int i47 = svb.Yc;
        int i48 = sparseIntArray2.get(i47);
        if (i48 == 0) {
            i48 = svb.y0(sparseIntArray2, i47, null);
        }
        sparseIntArray2.put(svb.Ce, e(i46, i43, o));
        sparseIntArray2.put(svb.Dc, e(i48, i41, o));
        int i49 = svb.G8;
        int i50 = sparseIntArray2.get(i49);
        if (i50 == 0) {
            i50 = svb.y0(sparseIntArray2, i49, null);
        }
        int i51 = i2;
        sparseIntArray2.put(svb.H8, Color.argb(Color.alpha(i50), Math.max(i51, Color.red(i50) - 10), Math.max(i51, Color.green(i50) - 10), Math.max(i51, Color.blue(i50) - 10)));
        int i52 = 64;
        if (o) {
            int i53 = svb.ub;
            if (sparseIntArray2.get(i53) != 0) {
                Color.colorToHSV(a(sparseIntArray2, i53, svb.vb, svb.wb), fArr);
                fArr[i] = Utilities.i(fArr[i] + 0.1f, 1.0f, 0.0f);
                fArr[c] = Utilities.i(fArr[c] - 0.8f, 1.0f, 0.0f);
                sparseIntArray2.put(svb.fl, Color.HSVToColor(64, fArr));
                svb.f(sparseIntArray, sparseIntArray2, o);
                svb.e(sparseIntArray, sparseIntArray2, o);
                return i3 ^ 1;
            }
        }
        int i54 = svb.fl;
        Color.colorToHSV(i41, fArr);
        if (o) {
            fArr[i] = Utilities.i(fArr[i] - 0.08f, 1.0f, 0.0f);
            fArr[c] = 0.03f;
        } else {
            float f8 = fArr[i];
            if (f8 > 0.0f) {
                float f9 = fArr[c];
                if (f9 < 1.0f && f9 > 0.0f) {
                    fArr[i] = pvb.f(f8, 0.28f, 1.0f, 0.0f);
                    fArr[c] = pvb.f(fArr[c], -0.1f, 1.0f, 0.0f);
                    i52 = 32;
                }
            }
            fArr[c] = pvb.f(fArr[c], -0.2f, 1.0f, 0.0f);
            i52 = 32;
        }
        sparseIntArray2.put(i54, Color.HSVToColor(i52, fArr));
        svb.f(sparseIntArray, sparseIntArray2, o);
        svb.e(sparseIntArray, sparseIntArray2, o);
        return i3 ^ 1;
    }

    public final int e(int i, int i2, boolean z) {
        int f = qo2.f(0.25f, i, i2);
        float[] fArr = this.A;
        Color.colorToHSV(f, fArr);
        fArr[1] = Math.max(0.0f, Math.min(1.0f, fArr[1] - 0.1f));
        fArr[2] = pvb.f(fArr[2], z ? 0.1f : 0.0f, 1.0f, 0.0f);
        return Color.HSVToColor(51, fArr);
    }

    public final int f(int i, float f, boolean z) {
        if (z) {
            return 520093695;
        }
        float[] fArr = this.A;
        Color.colorToHSV(i, fArr);
        if (fArr[1] > 0.0f) {
            float f2 = fArr[2];
            if (f2 < 1.0f && f2 > 0.0f) {
                fArr[0] = t1f.a(fArr[0] + 0.22f, 0.0f, 1.0f);
                fArr[1] = t1f.a(fArr[1] - 0.35f, 0.0f, 1.0f);
                fArr[2] = t1f.a(fArr[2] - 0.65f, 0.0f, 1.0f);
                return Color.HSVToColor(90, fArr);
            }
        }
        fArr[0] = f;
        fArr[1] = 0.2f;
        fArr[2] = t1f.a(fArr[2] - 0.65f, 0.0f, 1.0f);
        return Color.HSVToColor(90, fArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001f, code lost:
    
        if (r3 < 85.0f) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(int i, int i2) {
        float[] fArr = this.A;
        Color.colorToHSV(i2, fArr);
        float f = fArr[0];
        Color.colorToHSV(i, fArr);
        float f2 = fArr[1];
        if (f2 > 0.0f) {
            float f3 = fArr[0];
            if (f3 > 45.0f) {
            }
            fArr[1] = pvb.f(f2, fArr[2] <= 0.85f ? 0.25f : 0.45f, 1.0f, 0.0f);
            fArr[2] = Math.max(0.0f, Math.min(1.0f, fArr[2] - 0.15f));
            return Color.HSVToColor(80, fArr);
        }
        fArr[0] = f;
        fArr[1] = pvb.f(f2, fArr[2] <= 0.85f ? 0.25f : 0.45f, 1.0f, 0.0f);
        fArr[2] = Math.max(0.0f, Math.min(1.0f, fArr[2] - 0.15f));
        return Color.HSVToColor(80, fArr);
    }
}
