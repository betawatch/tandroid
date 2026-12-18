// default package

import android.graphics.Color;
import android.util.SparseIntArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class h6c {
    public int a;
    public i6c b;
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
    public e6c y;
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
        return Color.argb(v18.d4, i2 / i, i3 / i, i4 / i);
    }

    public static int c(SparseIntArray sparseIntArray, int i) {
        int i2;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey < 0 && (i2 = j6c.am.get(i, -1)) >= 0) {
            indexOfKey = sparseIntArray.indexOfKey(i2);
        }
        return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : j6c.Zl[i];
    }

    public static void g(SparseIntArray sparseIntArray) {
        for (int i = j6c.kb; i < j6c.rb; i++) {
            sparseIntArray.delete(i);
            sparseIntArray.put(i, j6c.Zl[i]);
        }
        for (int i2 = j6c.sb; i2 < j6c.Ec; i2++) {
            sparseIntArray.delete(i2);
            sparseIntArray.put(i2, j6c.Zl[i2]);
        }
        for (int i3 = j6c.Fc; i3 < j6c.Nc; i3++) {
            sparseIntArray.delete(i3);
            sparseIntArray.put(i3, j6c.Zl[i3]);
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
        fArr[1] = cyb.y(f2, 0.6f, 1.0f, 0.0f);
        fArr[2] = cyb.z(fArr[2], 0.05f, 1.0f, 0.0f);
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
        boolean N1;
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
        float[] N0 = j6c.N0(1);
        float[] N02 = j6c.N0(2);
        Color.colorToHSV(this.b.b0, N0);
        Color.colorToHSV(this.c, N02);
        boolean o = this.b.o();
        if (this.c != this.b.b0 || this.d != 0) {
            int i11 = 0;
            while (true) {
                int[] iArr = j6c.Zl;
                if (i11 >= iArr.length) {
                    break;
                }
                if (!j6c.bm.contains(Integer.valueOf(i11))) {
                    int indexOfKey = sparseIntArray.indexOfKey(i11);
                    if (indexOfKey < 0) {
                        int i12 = j6c.am.get(i11, -1);
                        if (i12 < 0 || sparseIntArray.indexOfKey(i12) < 0) {
                            valueAt = iArr[i11];
                        }
                    } else {
                        valueAt = sparseIntArray.valueAt(indexOfKey);
                    }
                    int A = j6c.A(N0, N02, valueAt, o, valueAt);
                    if (A != valueAt) {
                        sparseIntArray2.put(i11, A);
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
            int i14 = j6c.lb;
            int i15 = sparseIntArray.get(i14);
            if (i15 == 0) {
                i15 = j6c.Zl[i14];
            }
            int F0 = cm.F0(i13, j6c.A(N0, N02, i15, o, i15));
            i = 1;
            int F02 = cm.F0(i13, this.f);
            char c2 = 2;
            int i16 = this.g;
            f = 0.705f;
            int i17 = this.e;
            i2 = 0;
            int i18 = this.f;
            if (i16 != 0) {
                int x0 = cm.x0(cm.x0(i17, i18), this.g);
                int i19 = this.h;
                if (i19 != 0) {
                    x0 = cm.x0(x0, i19);
                }
                N1 = cm.B(x0) > 0.705f;
            } else {
                N1 = j6c.N1(i17, i18);
            }
            i3 = (!N1 || F0 > 35000 || F02 > 35000) ? 0 : 1;
            float[] N03 = j6c.N0(3);
            float[] N04 = j6c.N0(4);
            Color.colorToHSV(i15, N03);
            Color.colorToHSV(i13, N04);
            float min = Math.min((N03[1] * 1.5f) / N0[1], 1.0f);
            N03[0] = (N04[0] - N03[0]) + N0[0];
            N03[1] = (N04[1] * N0[1]) / N03[1];
            float f2 = ((((N04[2] / N03[2]) + min) - 1.0f) * N0[2]) / min;
            N03[2] = f2;
            c = c2;
            if (f2 >= 0.3f) {
                i13 = Color.HSVToColor(v18.d4, N03);
                c = c2;
            }
        }
        int i20 = (i13 == 0 || (((i9 = this.b.b0) == 0 || i13 == i9) && ((i10 = this.c) == 0 || i10 == i13))) ? i2 : i;
        if (i20 != 0 || this.d != 0) {
            int i21 = this.d;
            if (i21 != 0) {
                Color.colorToHSV(i21, N02);
            } else {
                Color.colorToHSV(i13, N02);
            }
            for (int i22 = j6c.sb; i22 < j6c.Ec; i22++) {
                int indexOfKey2 = sparseIntArray.indexOfKey(i22);
                if (indexOfKey2 < 0) {
                    int i23 = j6c.am.get(i22, -1);
                    if (i23 < 0 || sparseIntArray.get(i23, -1) < 0) {
                        valueAt3 = j6c.Zl[i22];
                    }
                } else {
                    valueAt3 = sparseIntArray.valueAt(indexOfKey2);
                }
                int A2 = j6c.A(N0, N02, valueAt3, o, valueAt3);
                if (A2 != valueAt3) {
                    sparseIntArray2.put(i22, A2);
                }
            }
            int[] iArr2 = j6c.ql;
            int length = iArr2.length;
            for (int i24 = i2; i24 < length; i24++) {
                int i25 = iArr2[i24];
                int indexOfKey3 = sparseIntArray.indexOfKey(i25);
                int valueAt4 = indexOfKey3 < 0 ? j6c.Zl[i25] : sparseIntArray.valueAt(indexOfKey3);
                int A3 = j6c.A(N0, N02, valueAt4, o, valueAt4);
                if (A3 != valueAt4) {
                    sparseIntArray2.put(i25, A3);
                }
            }
            if (i20 != 0) {
                Color.colorToHSV(i13, N02);
                for (int i26 = j6c.kb; i26 < j6c.rb; i26++) {
                    int indexOfKey4 = sparseIntArray.indexOfKey(i26);
                    if (indexOfKey4 < 0) {
                        int i27 = j6c.am.get(i26, -1);
                        if (i27 < 0 || sparseIntArray.get(i27, -1) < 0) {
                            valueAt2 = j6c.Zl[i26];
                        }
                    } else {
                        valueAt2 = sparseIntArray.valueAt(indexOfKey4);
                    }
                    int A4 = j6c.A(N0, N02, valueAt2, o, valueAt2);
                    if (A4 != valueAt2) {
                        sparseIntArray2.put(i26, A4);
                    }
                }
            }
        }
        if (i3 == 0 && (i4 = this.f) != 0) {
            int i28 = this.g;
            int i29 = this.e;
            if (i28 != 0) {
                int x02 = cm.x0(cm.x0(i29, i4), this.g);
                int i30 = this.h;
                if (i30 != 0) {
                    x02 = cm.x0(x02, i30);
                }
                i5 = cm.B(x02) > f ? i : i2;
            } else {
                i5 = j6c.N1(i29, i4);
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
                sparseIntArray2.put(j6c.bc, i7);
                sparseIntArray2.put(j6c.cc, i7);
                sparseIntArray2.put(j6c.hc, i7);
                sparseIntArray2.put(j6c.ic, i7);
                sparseIntArray2.put(j6c.jc, i7);
                sparseIntArray2.put(j6c.kc, i8);
                sparseIntArray2.put(j6c.lc, i7);
                sparseIntArray2.put(j6c.mc, i7);
                sparseIntArray2.put(j6c.nc, i8);
                sparseIntArray2.put(j6c.Sc, i8);
                sparseIntArray2.put(j6c.Jb, i8);
                sparseIntArray2.put(j6c.Kb, i8);
                sparseIntArray2.put(j6c.Lb, i8);
                sparseIntArray2.put(j6c.Mb, i8);
                sparseIntArray2.put(j6c.Nb, i8);
                sparseIntArray2.put(j6c.Rb, i8);
                sparseIntArray2.put(j6c.Sb, i8);
                sparseIntArray2.put(j6c.Gb, i8);
                sparseIntArray2.put(j6c.Hb, i8);
                sparseIntArray2.put(j6c.Ib, i8);
                sparseIntArray2.put(j6c.Cb, i8);
                sparseIntArray2.put(j6c.Db, i8);
                sparseIntArray2.put(j6c.ec, i8);
                sparseIntArray2.put(j6c.qc, i8);
                sparseIntArray2.put(j6c.Tb, i8);
                sparseIntArray2.put(j6c.Wb, i8);
                sparseIntArray2.put(j6c.Xb, i8);
                sparseIntArray2.put(j6c.ub, i8);
                sparseIntArray2.put(j6c.vb, i8);
                sparseIntArray2.put(j6c.wb, i8);
                sparseIntArray2.put(j6c.xb, i8);
                sparseIntArray2.put(j6c.yb, i8);
                sparseIntArray2.put(j6c.zb, i8);
                sparseIntArray2.put(j6c.Eb, i8);
                sparseIntArray2.put(j6c.Fb, i8);
                sparseIntArray2.put(j6c.dc, i8);
                sparseIntArray2.put(j6c.Yb, i8);
                sparseIntArray2.put(j6c.fc, i6);
                sparseIntArray2.put(j6c.gc, i6);
                sparseIntArray2.put(j6c.Ub, i6);
                sparseIntArray2.put(j6c.Vb, i6);
                sparseIntArray2.put(j6c.rc, i6);
                sparseIntArray2.put(j6c.sc, i6);
                sparseIntArray2.put(j6c.vc, i6);
                sparseIntArray2.put(j6c.wc, i6);
                sparseIntArray2.put(j6c.yc, i8);
                sparseIntArray2.put(j6c.zc, i8);
                sparseIntArray2.put(j6c.oc, this.e);
                sparseIntArray2.put(j6c.pc, this.e);
                sparseIntArray2.put(j6c.Ab, this.e);
                sparseIntArray2.put(j6c.Bb, this.e);
            }
            sparseIntArray2.put(j6c.Ob, i8);
            sparseIntArray2.put(j6c.Pb, i8);
            sparseIntArray2.put(j6c.Qb, i8);
            sparseIntArray2.put(j6c.Qc, i8);
        }
        if (i3 != 0) {
            int i31 = j6c.yc;
            if (cm.F0(-1, sparseIntArray2.indexOfKey(i31) >= 0 ? sparseIntArray2.get(i31) : i2) < 5000) {
                i3 = i2;
            }
        }
        int i32 = this.e;
        if (i32 != 0 && this.f != 0) {
            sparseIntArray2.put(j6c.lb, i32);
            sparseIntArray2.put(j6c.ob, this.f);
            int i33 = this.g;
            if (i33 != 0) {
                sparseIntArray2.put(j6c.pb, i33);
                int i34 = this.h;
                if (i34 != 0) {
                    sparseIntArray2.put(j6c.qb, i34);
                }
            }
            sparseIntArray2.put(j6c.Lc, this.i ? 1 : 0);
        }
        long j = this.j;
        int i35 = (int) j;
        if (i35 != 0) {
            sparseIntArray2.put(j6c.ye, i35);
        } else if (j != 0) {
            sparseIntArray2.delete(j6c.ye);
        }
        long j2 = this.k;
        int i36 = (int) j2;
        if (i36 != 0) {
            sparseIntArray2.put(j6c.ze, i36);
        } else if (j2 != 0) {
            sparseIntArray2.delete(j6c.ze);
        }
        long j3 = this.l;
        int i37 = (int) j3;
        if (i37 != 0) {
            sparseIntArray2.put(j6c.Ae, i37);
        } else if (j3 != 0) {
            sparseIntArray2.delete(j6c.Ae);
        }
        long j4 = this.m;
        int i38 = (int) j4;
        if (i38 != 0) {
            sparseIntArray2.put(j6c.Be, i38);
        } else if (j4 != 0) {
            sparseIntArray2.delete(j6c.Be);
        }
        int i39 = this.n;
        if (i39 != 45) {
            sparseIntArray2.put(j6c.Ce, i39);
        }
        int i40 = j6c.lb;
        int i41 = sparseIntArray2.get(i40);
        if (i41 == 0) {
            i41 = j6c.w0(sparseIntArray2, i40, null);
        }
        int i42 = j6c.la;
        int i43 = sparseIntArray2.get(i42);
        if (i43 == 0) {
            i43 = j6c.w0(sparseIntArray2, i42, null);
        }
        if (this.c != this.b.b0 || this.e != 0 || ((tL_theme = this.r) != null && tL_theme.emoticon != null)) {
            int c3 = c(sparseIntArray2, j6c.Lb);
            sparseIntArray2.put(j6c.Fa, (-16777216) | i41);
            sparseIntArray2.put(j6c.Ga, c(sparseIntArray2, j6c.dc));
            sparseIntArray2.put(j6c.Ha, c(sparseIntArray2, j6c.wb));
            sparseIntArray2.put(j6c.Ja, c3);
            sparseIntArray2.put(j6c.Ka, c(sparseIntArray2, j6c.Nb));
            sparseIntArray2.put(j6c.Ia, j6c.p1(0.1f, c3));
            sparseIntArray2.put(j6c.Va, c(sparseIntArray2, j6c.qc));
            sparseIntArray2.put(j6c.Wa, c(sparseIntArray2, j6c.yc));
            sparseIntArray2.put(j6c.Xa, c(sparseIntArray2, j6c.Ab));
            sparseIntArray2.put(j6c.Ya, c(sparseIntArray2, j6c.rc));
            sparseIntArray2.put(j6c.Za, c(sparseIntArray2, j6c.tc));
            sparseIntArray2.put(j6c.ab, c(sparseIntArray2, j6c.dl));
            sparseIntArray2.put(j6c.Sa, c(sparseIntArray2, j6c.Dc));
        }
        TLRPC.TL_theme tL_theme2 = this.r;
        if (tL_theme2 != null && tL_theme2.emoticon != null && !o) {
            sparseIntArray2.delete(j6c.sd);
            int a = a(sparseIntArray2, j6c.ze, j6c.Ae, j6c.Be);
            if (a == 0) {
                a = a(sparseIntArray2, j6c.ye);
            }
            if (a == 0) {
                a = this.c;
            }
            int b = b(i41, a);
            sparseIntArray2.put(j6c.Jc, b);
            sparseIntArray2.put(j6c.Mc, b);
            sparseIntArray2.put(j6c.mb, j6c.s(i41, b));
            int b2 = b(i43, this.c);
            sparseIntArray2.put(j6c.ma, b2);
            sparseIntArray2.put(j6c.Oc, j6c.s(i43, b2));
        }
        float[] fArr = this.A;
        if (!o) {
            sparseIntArray2.put(j6c.fg, h(i43, this.c));
            sparseIntArray2.put(j6c.Gc, h(i41, this.c));
            int i44 = j6c.Hc;
            Color.colorToHSV(this.c, fArr);
            float f3 = fArr[i2];
            Color.colorToHSV(i41, fArr);
            float f4 = fArr[i];
            if (f4 > 0.0f) {
                float f5 = fArr[i2];
                if (f5 > 45.0f) {
                }
                fArr[i] = cyb.y(f4, 0.6f, 1.0f, 0.0f);
                float f6 = fArr[c];
                fArr[c] = cyb.z(f6, f6 <= 0.7f ? 0.25f : 0.125f, 1.0f, 0.0f);
                sparseIntArray2.put(i44, j6c.s(i41, Color.HSVToColor(v18.d4, fArr)));
            }
            fArr[i2] = f3;
            fArr[i] = cyb.y(f4, 0.6f, 1.0f, 0.0f);
            float f62 = fArr[c];
            fArr[c] = cyb.z(f62, f62 <= 0.7f ? 0.25f : 0.125f, 1.0f, 0.0f);
            sparseIntArray2.put(i44, j6c.s(i41, Color.HSVToColor(v18.d4, fArr)));
        }
        Color.colorToHSV(j6c.w0(sparseIntArray2, j6c.h6, null), fArr);
        float f7 = fArr[i2];
        sparseIntArray2.put(j6c.Ic, f(i41, f7, o));
        sparseIntArray2.put(j6c.hg, f(i43, f7, o));
        int i45 = j6c.Rc;
        int i46 = sparseIntArray2.get(i45);
        if (i46 == 0) {
            i46 = j6c.w0(sparseIntArray2, i45, null);
        }
        int i47 = j6c.Sc;
        int i48 = sparseIntArray2.get(i47);
        if (i48 == 0) {
            i48 = j6c.w0(sparseIntArray2, i47, null);
        }
        sparseIntArray2.put(j6c.we, e(i46, i43, o));
        sparseIntArray2.put(j6c.xc, e(i48, i41, o));
        int i49 = j6c.A8;
        int i50 = sparseIntArray2.get(i49);
        if (i50 == 0) {
            i50 = j6c.w0(sparseIntArray2, i49, null);
        }
        int i51 = i2;
        sparseIntArray2.put(j6c.B8, Color.argb(Color.alpha(i50), Math.max(i51, Color.red(i50) - 10), Math.max(i51, Color.green(i50) - 10), Math.max(i51, Color.blue(i50) - 10)));
        int i52 = 64;
        if (o) {
            int i53 = j6c.ob;
            if (sparseIntArray2.get(i53) != 0) {
                Color.colorToHSV(a(sparseIntArray2, i53, j6c.pb, j6c.qb), fArr);
                fArr[i] = Utilities.i(fArr[i] + 0.1f, 1.0f, 0.0f);
                fArr[c] = Utilities.i(fArr[c] - 0.8f, 1.0f, 0.0f);
                sparseIntArray2.put(j6c.Zk, Color.HSVToColor(64, fArr));
                j6c.f(sparseIntArray, sparseIntArray2, o);
                j6c.e(sparseIntArray, sparseIntArray2, o);
                return i3 ^ 1;
            }
        }
        int i54 = j6c.Zk;
        Color.colorToHSV(i41, fArr);
        if (o) {
            fArr[i] = Utilities.i(fArr[i] - 0.08f, 1.0f, 0.0f);
            fArr[c] = 0.03f;
        } else {
            float f8 = fArr[i];
            if (f8 > 0.0f) {
                float f9 = fArr[c];
                if (f9 < 1.0f && f9 > 0.0f) {
                    fArr[i] = cyb.y(f8, 0.28f, 1.0f, 0.0f);
                    fArr[c] = cyb.y(fArr[c], -0.1f, 1.0f, 0.0f);
                    i52 = 32;
                }
            }
            fArr[c] = cyb.y(fArr[c], -0.2f, 1.0f, 0.0f);
            i52 = 32;
        }
        sparseIntArray2.put(i54, Color.HSVToColor(i52, fArr));
        j6c.f(sparseIntArray, sparseIntArray2, o);
        j6c.e(sparseIntArray, sparseIntArray2, o);
        return i3 ^ 1;
    }

    public final int e(int i, int i2, boolean z) {
        int f = lq2.f(0.25f, i, i2);
        float[] fArr = this.A;
        Color.colorToHSV(f, fArr);
        fArr[1] = cyb.z(fArr[1], 0.1f, 1.0f, 0.0f);
        fArr[2] = cyb.y(fArr[2], z ? 0.1f : 0.0f, 1.0f, 0.0f);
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
                fArr[0] = dff.a(fArr[0] + 0.22f, 0.0f, 1.0f);
                fArr[1] = dff.a(fArr[1] - 0.35f, 0.0f, 1.0f);
                fArr[2] = dff.a(fArr[2] - 0.65f, 0.0f, 1.0f);
                return Color.HSVToColor(90, fArr);
            }
        }
        fArr[0] = f;
        fArr[1] = 0.2f;
        fArr[2] = dff.a(fArr[2] - 0.65f, 0.0f, 1.0f);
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
            fArr[1] = cyb.y(f2, fArr[2] <= 0.85f ? 0.25f : 0.45f, 1.0f, 0.0f);
            fArr[2] = cyb.z(fArr[2], 0.15f, 1.0f, 0.0f);
            return Color.HSVToColor(80, fArr);
        }
        fArr[0] = f;
        fArr[1] = cyb.y(f2, fArr[2] <= 0.85f ? 0.25f : 0.45f, 1.0f, 0.0f);
        fArr[2] = cyb.z(fArr[2], 0.15f, 1.0f, 0.0f);
        return Color.HSVToColor(80, fArr);
    }
}
