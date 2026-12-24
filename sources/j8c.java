// default package

import android.graphics.Color;
import android.util.SparseIntArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class j8c {
    public int a;
    public k8c b;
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
    public g8c y;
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
        return Color.argb(j38.d4, i2 / i, i3 / i, i4 / i);
    }

    public static int c(SparseIntArray sparseIntArray, int i) {
        int i2;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey < 0 && (i2 = l8c.am.get(i, -1)) >= 0) {
            indexOfKey = sparseIntArray.indexOfKey(i2);
        }
        return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : l8c.Zl[i];
    }

    public static void g(SparseIntArray sparseIntArray) {
        for (int i = l8c.kb; i < l8c.rb; i++) {
            sparseIntArray.delete(i);
            sparseIntArray.put(i, l8c.Zl[i]);
        }
        for (int i2 = l8c.sb; i2 < l8c.Ec; i2++) {
            sparseIntArray.delete(i2);
            sparseIntArray.put(i2, l8c.Zl[i2]);
        }
        for (int i3 = l8c.Fc; i3 < l8c.Nc; i3++) {
            sparseIntArray.delete(i3);
            sparseIntArray.put(i3, l8c.Zl[i3]);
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
        fArr[1] = xyb.y(f2, 0.6f, 1.0f, 0.0f);
        fArr[2] = xyb.z(fArr[2], 0.05f, 1.0f, 0.0f);
        return Color.HSVToColor(30, fArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x05ce, code lost:
    
        if (r13 < 85.0f) goto L232;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x05e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2) {
        int valueAt;
        int i;
        float f;
        int i2;
        int i3;
        boolean O1;
        int i4;
        char c;
        int valueAt2;
        int valueAt3;
        int i5;
        TLRPC.TL_theme tL_theme;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float[] P0 = l8c.P0(1);
        float[] P02 = l8c.P0(2);
        Color.colorToHSV(this.b.b0, P0);
        Color.colorToHSV(this.c, P02);
        boolean o = this.b.o();
        if (this.c != this.b.b0 || this.d != 0) {
            int i13 = 0;
            while (true) {
                int[] iArr = l8c.Zl;
                if (i13 >= iArr.length) {
                    break;
                }
                if (!l8c.bm.contains(Integer.valueOf(i13))) {
                    int indexOfKey = sparseIntArray.indexOfKey(i13);
                    if (indexOfKey < 0) {
                        int i14 = l8c.am.get(i13, -1);
                        if (i14 < 0 || sparseIntArray.indexOfKey(i14) < 0) {
                            valueAt = iArr[i13];
                        }
                    } else {
                        valueAt = sparseIntArray.valueAt(indexOfKey);
                    }
                    int A = l8c.A(P0, P02, valueAt, o, valueAt);
                    if (A != valueAt) {
                        sparseIntArray2.put(i13, A);
                    }
                }
                i13++;
            }
        }
        int i15 = this.e;
        if ((i15 == 0 && this.c == 0) || this.f == 0) {
            i = 1;
            c = 2;
            f = 0.705f;
            i2 = 0;
            i3 = 3;
            i4 = 0;
        } else {
            if (i15 == 0) {
                i15 = this.c;
            }
            int i16 = l8c.lb;
            int i17 = sparseIntArray.get(i16);
            if (i17 == 0) {
                i17 = l8c.Zl[i16];
            }
            int i18 = i17;
            i = 1;
            int G0 = cn.G0(i15, l8c.A(P0, P02, i18, o, i18));
            char c2 = 2;
            int G02 = cn.G0(i15, this.f);
            f = 0.705f;
            int i19 = this.g;
            i2 = 0;
            int i20 = this.e;
            i3 = 3;
            int i21 = this.f;
            if (i19 != 0) {
                int y0 = cn.y0(cn.y0(i20, i21), this.g);
                int i22 = this.h;
                if (i22 != 0) {
                    y0 = cn.y0(y0, i22);
                }
                O1 = cn.B(y0) > 0.705f;
            } else {
                O1 = l8c.O1(i20, i21);
            }
            i4 = (!O1 || G0 > 35000 || G02 > 35000) ? 0 : 1;
            float[] P03 = l8c.P0(3);
            float[] P04 = l8c.P0(4);
            Color.colorToHSV(i18, P03);
            Color.colorToHSV(i15, P04);
            float min = Math.min((P03[1] * 1.5f) / P0[1], 1.0f);
            P03[0] = (P04[0] - P03[0]) + P0[0];
            P03[1] = (P04[1] * P0[1]) / P03[1];
            float f2 = ((((P04[2] / P03[2]) + min) - 1.0f) * P0[2]) / min;
            P03[2] = f2;
            c = c2;
            if (f2 >= 0.3f) {
                i15 = Color.HSVToColor(j38.d4, P03);
                c = c2;
            }
        }
        int i23 = (i15 == 0 || (((i11 = this.b.b0) == 0 || i15 == i11) && ((i12 = this.c) == 0 || i12 == i15))) ? i2 : i;
        if (i23 != 0 || this.d != 0) {
            int i24 = this.d;
            if (i24 != 0) {
                Color.colorToHSV(i24, P02);
            } else {
                Color.colorToHSV(i15, P02);
            }
            for (int i25 = l8c.sb; i25 < l8c.Ec; i25++) {
                int indexOfKey2 = sparseIntArray.indexOfKey(i25);
                if (indexOfKey2 < 0) {
                    int i26 = l8c.am.get(i25, -1);
                    if (i26 < 0 || sparseIntArray.get(i26, -1) < 0) {
                        valueAt3 = l8c.Zl[i25];
                    }
                } else {
                    valueAt3 = sparseIntArray.valueAt(indexOfKey2);
                }
                int A2 = l8c.A(P0, P02, valueAt3, o, valueAt3);
                if (A2 != valueAt3) {
                    sparseIntArray2.put(i25, A2);
                }
            }
            int[] iArr2 = l8c.ql;
            int length = iArr2.length;
            for (int i27 = i2; i27 < length; i27++) {
                int i28 = iArr2[i27];
                int indexOfKey3 = sparseIntArray.indexOfKey(i28);
                int valueAt4 = indexOfKey3 < 0 ? l8c.Zl[i28] : sparseIntArray.valueAt(indexOfKey3);
                int A3 = l8c.A(P0, P02, valueAt4, o, valueAt4);
                if (A3 != valueAt4) {
                    sparseIntArray2.put(i28, A3);
                }
            }
            if (i23 != 0) {
                Color.colorToHSV(i15, P02);
                for (int i29 = l8c.kb; i29 < l8c.rb; i29++) {
                    int indexOfKey4 = sparseIntArray.indexOfKey(i29);
                    if (indexOfKey4 < 0) {
                        int i30 = l8c.am.get(i29, -1);
                        if (i30 < 0 || sparseIntArray.get(i30, -1) < 0) {
                            valueAt2 = l8c.Zl[i29];
                        }
                    } else {
                        valueAt2 = sparseIntArray.valueAt(indexOfKey4);
                    }
                    int A4 = l8c.A(P0, P02, valueAt2, o, valueAt2);
                    if (A4 != valueAt2) {
                        sparseIntArray2.put(i29, A4);
                    }
                }
            }
        }
        if (i4 == 0 && (i6 = this.f) != 0) {
            int i31 = this.g;
            int i32 = this.e;
            if (i31 != 0) {
                int y02 = cn.y0(cn.y0(i32, i6), this.g);
                int i33 = this.h;
                if (i33 != 0) {
                    y02 = cn.y0(y02, i33);
                }
                i7 = cn.B(y02) > f ? i : i2;
            } else {
                i7 = l8c.O1(i32, i6);
            }
            if (i7 != 0) {
                i10 = -14606047;
                i8 = -11184811;
                i9 = 1291845632;
            } else {
                i8 = -1118482;
                i9 = 1308622847;
                i10 = -1;
            }
            if (this.d == 0) {
                sparseIntArray2.put(l8c.bc, i9);
                sparseIntArray2.put(l8c.cc, i9);
                sparseIntArray2.put(l8c.hc, i9);
                sparseIntArray2.put(l8c.ic, i9);
                sparseIntArray2.put(l8c.jc, i9);
                sparseIntArray2.put(l8c.kc, i10);
                sparseIntArray2.put(l8c.lc, i9);
                sparseIntArray2.put(l8c.mc, i9);
                sparseIntArray2.put(l8c.nc, i10);
                sparseIntArray2.put(l8c.Sc, i10);
                sparseIntArray2.put(l8c.Jb, i10);
                sparseIntArray2.put(l8c.Kb, i10);
                sparseIntArray2.put(l8c.Lb, i10);
                sparseIntArray2.put(l8c.Mb, i10);
                sparseIntArray2.put(l8c.Nb, i10);
                sparseIntArray2.put(l8c.Rb, i10);
                sparseIntArray2.put(l8c.Sb, i10);
                sparseIntArray2.put(l8c.Gb, i10);
                sparseIntArray2.put(l8c.Hb, i10);
                sparseIntArray2.put(l8c.Ib, i10);
                sparseIntArray2.put(l8c.Cb, i10);
                sparseIntArray2.put(l8c.Db, i10);
                sparseIntArray2.put(l8c.ec, i10);
                sparseIntArray2.put(l8c.qc, i10);
                sparseIntArray2.put(l8c.Tb, i10);
                sparseIntArray2.put(l8c.Wb, i10);
                sparseIntArray2.put(l8c.Xb, i10);
                sparseIntArray2.put(l8c.ub, i10);
                sparseIntArray2.put(l8c.vb, i10);
                sparseIntArray2.put(l8c.wb, i10);
                sparseIntArray2.put(l8c.xb, i10);
                sparseIntArray2.put(l8c.yb, i10);
                sparseIntArray2.put(l8c.zb, i10);
                sparseIntArray2.put(l8c.Eb, i10);
                sparseIntArray2.put(l8c.Fb, i10);
                sparseIntArray2.put(l8c.dc, i10);
                sparseIntArray2.put(l8c.Yb, i10);
                sparseIntArray2.put(l8c.fc, i8);
                sparseIntArray2.put(l8c.gc, i8);
                sparseIntArray2.put(l8c.Ub, i8);
                sparseIntArray2.put(l8c.Vb, i8);
                sparseIntArray2.put(l8c.rc, i8);
                sparseIntArray2.put(l8c.sc, i8);
                sparseIntArray2.put(l8c.vc, i8);
                sparseIntArray2.put(l8c.wc, i8);
                sparseIntArray2.put(l8c.yc, i10);
                sparseIntArray2.put(l8c.zc, i10);
                sparseIntArray2.put(l8c.oc, this.e);
                sparseIntArray2.put(l8c.pc, this.e);
                sparseIntArray2.put(l8c.Ab, this.e);
                sparseIntArray2.put(l8c.Bb, this.e);
            }
            sparseIntArray2.put(l8c.Ob, i10);
            sparseIntArray2.put(l8c.Pb, i10);
            sparseIntArray2.put(l8c.Qb, i10);
            sparseIntArray2.put(l8c.Qc, i10);
        }
        if (i4 != 0) {
            int i34 = l8c.yc;
            if (cn.G0(-1, sparseIntArray2.indexOfKey(i34) >= 0 ? sparseIntArray2.get(i34) : i2) < 5000) {
                i4 = i2;
            }
        }
        int i35 = this.e;
        if (i35 != 0 && this.f != 0) {
            sparseIntArray2.put(l8c.lb, i35);
            sparseIntArray2.put(l8c.ob, this.f);
            int i36 = this.g;
            if (i36 != 0) {
                sparseIntArray2.put(l8c.pb, i36);
                int i37 = this.h;
                if (i37 != 0) {
                    sparseIntArray2.put(l8c.qb, i37);
                }
            }
            sparseIntArray2.put(l8c.Lc, this.i ? 1 : 0);
        }
        long j = this.j;
        int i38 = (int) j;
        if (i38 != 0) {
            sparseIntArray2.put(l8c.ye, i38);
        } else if (j != 0) {
            sparseIntArray2.delete(l8c.ye);
        }
        long j2 = this.k;
        int i39 = (int) j2;
        if (i39 != 0) {
            sparseIntArray2.put(l8c.ze, i39);
        } else if (j2 != 0) {
            sparseIntArray2.delete(l8c.ze);
        }
        long j3 = this.l;
        int i40 = (int) j3;
        if (i40 != 0) {
            sparseIntArray2.put(l8c.Ae, i40);
        } else if (j3 != 0) {
            sparseIntArray2.delete(l8c.Ae);
        }
        long j4 = this.m;
        int i41 = (int) j4;
        if (i41 != 0) {
            sparseIntArray2.put(l8c.Be, i41);
        } else if (j4 != 0) {
            sparseIntArray2.delete(l8c.Be);
        }
        int i42 = this.n;
        if (i42 != 45) {
            sparseIntArray2.put(l8c.Ce, i42);
        }
        int i43 = l8c.lb;
        int i44 = sparseIntArray2.get(i43);
        if (i44 == 0) {
            i44 = l8c.w0(sparseIntArray2, i43, null);
        }
        int i45 = l8c.la;
        int i46 = sparseIntArray2.get(i45);
        if (i46 == 0) {
            i46 = l8c.w0(sparseIntArray2, i45, null);
        }
        if (this.c != this.b.b0 || this.e != 0 || ((tL_theme = this.r) != null && tL_theme.emoticon != null)) {
            int c3 = c(sparseIntArray2, l8c.Lb);
            if (this.b.o()) {
                int i47 = l8c.ob;
                int a = sparseIntArray2.get(i47) == 0 ? i44 : a(sparseIntArray2, i43, i47, l8c.pb, l8c.qb);
                int c4 = c(sparseIntArray2, l8c.Qc) | (-16777216);
                i5 = a | (-16777216);
                if (or2.h(c4) >= 0.5d) {
                    for (int i48 = i2; i48 < 20 && or2.g(c4, i5) < 4.5d; i48++) {
                        i5 = or2.f(0.04f, i5, -16777216) | (-16777216);
                    }
                }
            } else {
                i5 = i44 | (-16777216);
            }
            sparseIntArray2.put(l8c.Fa, i5);
            int i49 = l8c.Ga;
            int i50 = l8c.dc;
            sparseIntArray2.put(i49, c(sparseIntArray2, i50));
            int i51 = l8c.Ha;
            int c5 = c(sparseIntArray2, l8c.wb);
            int c6 = c(sparseIntArray2, i50);
            int i52 = i3;
            float[] fArr = new float[i52];
            float[] fArr2 = new float[i52];
            or2.j(c5, fArr);
            or2.j(i5, fArr2);
            float abs = Math.abs(fArr[i2] - fArr2[i2]);
            float min2 = Math.min(abs, 360.0f - abs);
            if (fArr[i] >= 0.2f && fArr2[i] >= 0.12f && min2 >= 35.0f) {
                c5 = or2.p(c6, Math.min(j38.d4, Math.round(Color.alpha(c6) * 1.35f)));
            }
            sparseIntArray2.put(i51, c5);
            sparseIntArray2.put(l8c.Ja, c3);
            sparseIntArray2.put(l8c.Ka, c(sparseIntArray2, l8c.Nb));
            sparseIntArray2.put(l8c.Ia, l8c.q1(0.1f, c3));
            sparseIntArray2.put(l8c.Va, c(sparseIntArray2, l8c.qc));
            sparseIntArray2.put(l8c.Wa, c(sparseIntArray2, l8c.yc));
            sparseIntArray2.put(l8c.Xa, c(sparseIntArray2, l8c.Ab));
            sparseIntArray2.put(l8c.Ya, c(sparseIntArray2, l8c.rc));
            sparseIntArray2.put(l8c.Za, c(sparseIntArray2, l8c.tc));
            sparseIntArray2.put(l8c.ab, c(sparseIntArray2, l8c.dl));
            sparseIntArray2.put(l8c.Sa, c(sparseIntArray2, l8c.Dc));
        }
        TLRPC.TL_theme tL_theme2 = this.r;
        if (tL_theme2 != null && tL_theme2.emoticon != null && !o) {
            sparseIntArray2.delete(l8c.sd);
            int a2 = a(sparseIntArray2, l8c.ze, l8c.Ae, l8c.Be);
            if (a2 == 0) {
                a2 = a(sparseIntArray2, l8c.ye);
            }
            if (a2 == 0) {
                a2 = this.c;
            }
            int b = b(i44, a2);
            sparseIntArray2.put(l8c.Jc, b);
            sparseIntArray2.put(l8c.Mc, b);
            sparseIntArray2.put(l8c.mb, l8c.s(i44, b));
            int b2 = b(i46, this.c);
            sparseIntArray2.put(l8c.ma, b2);
            sparseIntArray2.put(l8c.Oc, l8c.s(i46, b2));
        }
        float[] fArr3 = this.A;
        if (!o) {
            sparseIntArray2.put(l8c.fg, h(i46, this.c));
            sparseIntArray2.put(l8c.Gc, h(i44, this.c));
            int i53 = l8c.Hc;
            Color.colorToHSV(this.c, fArr3);
            float f3 = fArr3[i2];
            Color.colorToHSV(i44, fArr3);
            float f4 = fArr3[i];
            if (f4 > 0.0f) {
                float f5 = fArr3[i2];
                if (f5 > 45.0f) {
                }
                fArr3[i] = xyb.y(f4, 0.6f, 1.0f, 0.0f);
                float f6 = fArr3[c];
                fArr3[c] = xyb.z(f6, f6 <= 0.7f ? 0.25f : 0.125f, 1.0f, 0.0f);
                sparseIntArray2.put(i53, l8c.s(i44, Color.HSVToColor(j38.d4, fArr3)));
            }
            fArr3[i2] = f3;
            fArr3[i] = xyb.y(f4, 0.6f, 1.0f, 0.0f);
            float f62 = fArr3[c];
            fArr3[c] = xyb.z(f62, f62 <= 0.7f ? 0.25f : 0.125f, 1.0f, 0.0f);
            sparseIntArray2.put(i53, l8c.s(i44, Color.HSVToColor(j38.d4, fArr3)));
        }
        Color.colorToHSV(l8c.w0(sparseIntArray2, l8c.h6, null), fArr3);
        float f7 = fArr3[i2];
        sparseIntArray2.put(l8c.Ic, f(i44, f7, o));
        sparseIntArray2.put(l8c.hg, f(i46, f7, o));
        int i54 = l8c.Rc;
        int i55 = sparseIntArray2.get(i54);
        if (i55 == 0) {
            i55 = l8c.w0(sparseIntArray2, i54, null);
        }
        int i56 = l8c.Sc;
        int i57 = sparseIntArray2.get(i56);
        if (i57 == 0) {
            i57 = l8c.w0(sparseIntArray2, i56, null);
        }
        sparseIntArray2.put(l8c.we, e(i55, i46, o));
        sparseIntArray2.put(l8c.xc, e(i57, i44, o));
        int i58 = l8c.A8;
        int i59 = sparseIntArray2.get(i58);
        if (i59 == 0) {
            i59 = l8c.w0(sparseIntArray2, i58, null);
        }
        int i60 = i2;
        sparseIntArray2.put(l8c.B8, Color.argb(Color.alpha(i59), Math.max(i60, Color.red(i59) - 10), Math.max(i60, Color.green(i59) - 10), Math.max(i60, Color.blue(i59) - 10)));
        int i61 = 64;
        if (o) {
            int i62 = l8c.ob;
            if (sparseIntArray2.get(i62) != 0) {
                Color.colorToHSV(a(sparseIntArray2, i62, l8c.pb, l8c.qb), fArr3);
                fArr3[i] = Utilities.i(fArr3[i] + 0.1f, 1.0f, 0.0f);
                fArr3[c] = Utilities.i(fArr3[c] - 0.8f, 1.0f, 0.0f);
                sparseIntArray2.put(l8c.Zk, Color.HSVToColor(64, fArr3));
                l8c.f(sparseIntArray, sparseIntArray2, o);
                l8c.e(sparseIntArray, sparseIntArray2, o);
                return i4 ^ 1;
            }
        }
        int i63 = l8c.Zk;
        Color.colorToHSV(i44, fArr3);
        if (o) {
            fArr3[i] = Utilities.i(fArr3[i] - 0.08f, 1.0f, 0.0f);
            fArr3[c] = 0.03f;
        } else {
            float f8 = fArr3[i];
            if (f8 > 0.0f) {
                float f9 = fArr3[c];
                if (f9 < 1.0f && f9 > 0.0f) {
                    fArr3[i] = xyb.y(f8, 0.28f, 1.0f, 0.0f);
                    fArr3[c] = xyb.y(fArr3[c], -0.1f, 1.0f, 0.0f);
                    i61 = 32;
                }
            }
            fArr3[c] = xyb.y(fArr3[c], -0.2f, 1.0f, 0.0f);
            i61 = 32;
        }
        sparseIntArray2.put(i63, Color.HSVToColor(i61, fArr3));
        l8c.f(sparseIntArray, sparseIntArray2, o);
        l8c.e(sparseIntArray, sparseIntArray2, o);
        return i4 ^ 1;
    }

    public final int e(int i, int i2, boolean z) {
        int f = or2.f(0.25f, i, i2);
        float[] fArr = this.A;
        Color.colorToHSV(f, fArr);
        fArr[1] = xyb.z(fArr[1], 0.1f, 1.0f, 0.0f);
        fArr[2] = xyb.y(fArr[2], z ? 0.1f : 0.0f, 1.0f, 0.0f);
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
                fArr[0] = qhf.a(fArr[0] + 0.22f, 0.0f, 1.0f);
                fArr[1] = qhf.a(fArr[1] - 0.35f, 0.0f, 1.0f);
                fArr[2] = qhf.a(fArr[2] - 0.65f, 0.0f, 1.0f);
                return Color.HSVToColor(90, fArr);
            }
        }
        fArr[0] = f;
        fArr[1] = 0.2f;
        fArr[2] = qhf.a(fArr[2] - 0.65f, 0.0f, 1.0f);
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
            fArr[1] = xyb.y(f2, fArr[2] <= 0.85f ? 0.25f : 0.45f, 1.0f, 0.0f);
            fArr[2] = xyb.z(fArr[2], 0.15f, 1.0f, 0.0f);
            return Color.HSVToColor(80, fArr);
        }
        fArr[0] = f;
        fArr[1] = xyb.y(f2, fArr[2] <= 0.85f ? 0.25f : 0.45f, 1.0f, 0.0f);
        fArr[2] = xyb.z(fArr[2], 0.15f, 1.0f, 0.0f);
        return Color.HSVToColor(80, fArr);
    }
}
