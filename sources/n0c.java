// default package

import android.graphics.Color;
import android.util.SparseIntArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class n0c {
    public int a;
    public o0c b;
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
    public j0c y;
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
        return Color.argb(xw7.d4, i2 / i, i3 / i, i4 / i);
    }

    public static int c(SparseIntArray sparseIntArray, int i) {
        int i2;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey < 0 && (i2 = p0c.am.get(i, -1)) >= 0) {
            indexOfKey = sparseIntArray.indexOfKey(i2);
        }
        return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : p0c.Zl[i];
    }

    public static void g(SparseIntArray sparseIntArray) {
        for (int i = p0c.kb; i < p0c.rb; i++) {
            sparseIntArray.delete(i);
            sparseIntArray.put(i, p0c.Zl[i]);
        }
        for (int i2 = p0c.sb; i2 < p0c.Ec; i2++) {
            sparseIntArray.delete(i2);
            sparseIntArray.put(i2, p0c.Zl[i2]);
        }
        for (int i3 = p0c.Fc; i3 < p0c.Nc; i3++) {
            sparseIntArray.delete(i3);
            sparseIntArray.put(i3, p0c.Zl[i3]);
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
        fArr[1] = m0c.f(f2, 0.6f, 1.0f, 0.0f);
        fArr[2] = Math.max(0.0f, Math.min(1.0f, fArr[2] - 0.05f));
        return Color.HSVToColor(30, fArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0582, code lost:
    
        if (r13 < 85.0f) goto L217;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x059d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2) {
        int valueAt;
        int i;
        float f;
        int i2;
        int i3;
        boolean N1;
        int i4;
        char c;
        int valueAt2;
        int valueAt3;
        TLRPC.TL_theme tL_theme;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        float[] O0 = p0c.O0(1);
        float[] O02 = p0c.O0(2);
        Color.colorToHSV(this.b.Y, O0);
        Color.colorToHSV(this.c, O02);
        boolean o = this.b.o();
        if (this.c != this.b.Y || this.d != 0) {
            int i12 = 0;
            while (true) {
                int[] iArr = p0c.Zl;
                if (i12 >= iArr.length) {
                    break;
                }
                if (!p0c.bm.contains(Integer.valueOf(i12))) {
                    int indexOfKey = sparseIntArray.indexOfKey(i12);
                    if (indexOfKey < 0) {
                        int i13 = p0c.am.get(i12, -1);
                        if (i13 < 0 || sparseIntArray.indexOfKey(i13) < 0) {
                            valueAt = iArr[i12];
                        }
                    } else {
                        valueAt = sparseIntArray.valueAt(indexOfKey);
                    }
                    int A = p0c.A(O0, O02, valueAt, o, valueAt);
                    if (A != valueAt) {
                        sparseIntArray2.put(i12, A);
                    }
                }
                i12++;
            }
        }
        int i14 = this.e;
        if ((i14 == 0 && this.c == 0) || this.f == 0) {
            i = 1;
            c = 2;
            f = 0.705f;
            i2 = 0;
            i3 = 3;
            i4 = 0;
        } else {
            if (i14 == 0) {
                i14 = this.c;
            }
            int i15 = p0c.lb;
            int i16 = sparseIntArray.get(i15);
            if (i16 == 0) {
                i16 = p0c.Zl[i15];
            }
            int i17 = i16;
            i = 1;
            int G0 = bm.G0(i14, p0c.A(O0, O02, i17, o, i17));
            char c2 = 2;
            int G02 = bm.G0(i14, this.f);
            f = 0.705f;
            int i18 = this.g;
            i2 = 0;
            int i19 = this.e;
            i3 = 3;
            int i20 = this.f;
            if (i18 != 0) {
                int y0 = bm.y0(bm.y0(i19, i20), this.g);
                int i21 = this.h;
                if (i21 != 0) {
                    y0 = bm.y0(y0, i21);
                }
                N1 = bm.B(y0) > 0.705f;
            } else {
                N1 = p0c.N1(i19, i20);
            }
            i4 = (!N1 || G0 > 35000 || G02 > 35000) ? 0 : 1;
            float[] O03 = p0c.O0(3);
            float[] O04 = p0c.O0(4);
            Color.colorToHSV(i17, O03);
            Color.colorToHSV(i14, O04);
            float min = Math.min((O03[1] * 1.5f) / O0[1], 1.0f);
            O03[0] = (O04[0] - O03[0]) + O0[0];
            O03[1] = (O04[1] * O0[1]) / O03[1];
            float f2 = ((((O04[2] / O03[2]) + min) - 1.0f) * O0[2]) / min;
            O03[2] = f2;
            c = c2;
            if (f2 >= 0.3f) {
                i14 = Color.HSVToColor(xw7.d4, O03);
                c = c2;
            }
        }
        int i22 = (i14 == 0 || (((i10 = this.b.Y) == 0 || i14 == i10) && ((i11 = this.c) == 0 || i11 == i14))) ? i2 : i;
        if (i22 != 0 || this.d != 0) {
            int i23 = this.d;
            if (i23 != 0) {
                Color.colorToHSV(i23, O02);
            } else {
                Color.colorToHSV(i14, O02);
            }
            for (int i24 = p0c.sb; i24 < p0c.Ec; i24++) {
                int indexOfKey2 = sparseIntArray.indexOfKey(i24);
                if (indexOfKey2 < 0) {
                    int i25 = p0c.am.get(i24, -1);
                    if (i25 < 0 || sparseIntArray.get(i25, -1) < 0) {
                        valueAt3 = p0c.Zl[i24];
                    }
                } else {
                    valueAt3 = sparseIntArray.valueAt(indexOfKey2);
                }
                int A2 = p0c.A(O0, O02, valueAt3, o, valueAt3);
                if (A2 != valueAt3) {
                    sparseIntArray2.put(i24, A2);
                }
            }
            int[] iArr2 = p0c.ql;
            int length = iArr2.length;
            for (int i26 = i2; i26 < length; i26++) {
                int i27 = iArr2[i26];
                int indexOfKey3 = sparseIntArray.indexOfKey(i27);
                int valueAt4 = indexOfKey3 < 0 ? p0c.Zl[i27] : sparseIntArray.valueAt(indexOfKey3);
                int A3 = p0c.A(O0, O02, valueAt4, o, valueAt4);
                if (A3 != valueAt4) {
                    sparseIntArray2.put(i27, A3);
                }
            }
            if (i22 != 0) {
                Color.colorToHSV(i14, O02);
                for (int i28 = p0c.kb; i28 < p0c.rb; i28++) {
                    int indexOfKey4 = sparseIntArray.indexOfKey(i28);
                    if (indexOfKey4 < 0) {
                        int i29 = p0c.am.get(i28, -1);
                        if (i29 < 0 || sparseIntArray.get(i29, -1) < 0) {
                            valueAt2 = p0c.Zl[i28];
                        }
                    } else {
                        valueAt2 = sparseIntArray.valueAt(indexOfKey4);
                    }
                    int A4 = p0c.A(O0, O02, valueAt2, o, valueAt2);
                    if (A4 != valueAt2) {
                        sparseIntArray2.put(i28, A4);
                    }
                }
            }
        }
        if (i4 == 0 && (i5 = this.f) != 0) {
            int i30 = this.g;
            int i31 = this.e;
            if (i30 != 0) {
                int y02 = bm.y0(bm.y0(i31, i5), this.g);
                int i32 = this.h;
                if (i32 != 0) {
                    y02 = bm.y0(y02, i32);
                }
                i6 = bm.B(y02) > f ? i : i2;
            } else {
                i6 = p0c.N1(i31, i5);
            }
            if (i6 != 0) {
                i9 = -14606047;
                i7 = -11184811;
                i8 = 1291845632;
            } else {
                i7 = -1118482;
                i8 = 1308622847;
                i9 = -1;
            }
            if (this.d == 0) {
                sparseIntArray2.put(p0c.bc, i8);
                sparseIntArray2.put(p0c.cc, i8);
                sparseIntArray2.put(p0c.hc, i8);
                sparseIntArray2.put(p0c.ic, i8);
                sparseIntArray2.put(p0c.jc, i8);
                sparseIntArray2.put(p0c.kc, i9);
                sparseIntArray2.put(p0c.lc, i8);
                sparseIntArray2.put(p0c.mc, i8);
                sparseIntArray2.put(p0c.nc, i9);
                sparseIntArray2.put(p0c.Sc, i9);
                sparseIntArray2.put(p0c.Jb, i9);
                sparseIntArray2.put(p0c.Kb, i9);
                sparseIntArray2.put(p0c.Lb, i9);
                sparseIntArray2.put(p0c.Mb, i9);
                sparseIntArray2.put(p0c.Nb, i9);
                sparseIntArray2.put(p0c.Rb, i9);
                sparseIntArray2.put(p0c.Sb, i9);
                sparseIntArray2.put(p0c.Gb, i9);
                sparseIntArray2.put(p0c.Hb, i9);
                sparseIntArray2.put(p0c.Ib, i9);
                sparseIntArray2.put(p0c.Cb, i9);
                sparseIntArray2.put(p0c.Db, i9);
                sparseIntArray2.put(p0c.ec, i9);
                sparseIntArray2.put(p0c.qc, i9);
                sparseIntArray2.put(p0c.Tb, i9);
                sparseIntArray2.put(p0c.Wb, i9);
                sparseIntArray2.put(p0c.Xb, i9);
                sparseIntArray2.put(p0c.ub, i9);
                sparseIntArray2.put(p0c.vb, i9);
                sparseIntArray2.put(p0c.wb, i9);
                sparseIntArray2.put(p0c.xb, i9);
                sparseIntArray2.put(p0c.yb, i9);
                sparseIntArray2.put(p0c.zb, i9);
                sparseIntArray2.put(p0c.Eb, i9);
                sparseIntArray2.put(p0c.Fb, i9);
                sparseIntArray2.put(p0c.dc, i9);
                sparseIntArray2.put(p0c.Yb, i9);
                sparseIntArray2.put(p0c.fc, i7);
                sparseIntArray2.put(p0c.gc, i7);
                sparseIntArray2.put(p0c.Ub, i7);
                sparseIntArray2.put(p0c.Vb, i7);
                sparseIntArray2.put(p0c.rc, i7);
                sparseIntArray2.put(p0c.sc, i7);
                sparseIntArray2.put(p0c.vc, i7);
                sparseIntArray2.put(p0c.wc, i7);
                sparseIntArray2.put(p0c.yc, i9);
                sparseIntArray2.put(p0c.zc, i9);
                sparseIntArray2.put(p0c.oc, this.e);
                sparseIntArray2.put(p0c.pc, this.e);
                sparseIntArray2.put(p0c.Ab, this.e);
                sparseIntArray2.put(p0c.Bb, this.e);
            }
            sparseIntArray2.put(p0c.Ob, i9);
            sparseIntArray2.put(p0c.Pb, i9);
            sparseIntArray2.put(p0c.Qb, i9);
            sparseIntArray2.put(p0c.Qc, i9);
        }
        if (i4 != 0) {
            int i33 = p0c.yc;
            if (bm.G0(-1, sparseIntArray2.indexOfKey(i33) >= 0 ? sparseIntArray2.get(i33) : i2) < 5000) {
                i4 = i2;
            }
        }
        int i34 = this.e;
        if (i34 != 0 && this.f != 0) {
            sparseIntArray2.put(p0c.lb, i34);
            sparseIntArray2.put(p0c.ob, this.f);
            int i35 = this.g;
            if (i35 != 0) {
                sparseIntArray2.put(p0c.pb, i35);
                int i36 = this.h;
                if (i36 != 0) {
                    sparseIntArray2.put(p0c.qb, i36);
                }
            }
            sparseIntArray2.put(p0c.Lc, this.i ? 1 : 0);
        }
        long j = this.j;
        int i37 = (int) j;
        if (i37 != 0) {
            sparseIntArray2.put(p0c.ye, i37);
        } else if (j != 0) {
            sparseIntArray2.delete(p0c.ye);
        }
        long j2 = this.k;
        int i38 = (int) j2;
        if (i38 != 0) {
            sparseIntArray2.put(p0c.ze, i38);
        } else if (j2 != 0) {
            sparseIntArray2.delete(p0c.ze);
        }
        long j3 = this.l;
        int i39 = (int) j3;
        if (i39 != 0) {
            sparseIntArray2.put(p0c.Ae, i39);
        } else if (j3 != 0) {
            sparseIntArray2.delete(p0c.Ae);
        }
        long j4 = this.m;
        int i40 = (int) j4;
        if (i40 != 0) {
            sparseIntArray2.put(p0c.Be, i40);
        } else if (j4 != 0) {
            sparseIntArray2.delete(p0c.Be);
        }
        int i41 = this.n;
        if (i41 != 45) {
            sparseIntArray2.put(p0c.Ce, i41);
        }
        int i42 = p0c.lb;
        int i43 = sparseIntArray2.get(i42);
        if (i43 == 0) {
            i43 = p0c.w0(sparseIntArray2, i42, null);
        }
        int i44 = p0c.la;
        int i45 = sparseIntArray2.get(i44);
        if (i45 == 0) {
            i45 = p0c.w0(sparseIntArray2, i44, null);
        }
        if (this.c != this.b.Y || this.e != 0 || ((tL_theme = this.r) != null && tL_theme.emoticon != null)) {
            int c3 = c(sparseIntArray2, p0c.Lb);
            sparseIntArray2.put(p0c.Fa, (-16777216) | i43);
            int i46 = p0c.Ga;
            int i47 = p0c.dc;
            sparseIntArray2.put(i46, c(sparseIntArray2, i47));
            int i48 = p0c.Ha;
            int c4 = c(sparseIntArray2, p0c.wb);
            int c5 = c(sparseIntArray2, i47);
            int i49 = i3;
            float[] fArr = new float[i49];
            float[] fArr2 = new float[i49];
            fp2.j(c4, fArr);
            fp2.j(i43, fArr2);
            float abs = Math.abs(fArr[i2] - fArr2[i2]);
            float min2 = Math.min(abs, 360.0f - abs);
            if (fArr[i] >= 0.2f && fArr2[i] >= 0.12f && min2 >= 35.0f) {
                c4 = fp2.p(c5, Math.min(xw7.d4, Math.round(Color.alpha(c5) * 1.35f)));
            }
            sparseIntArray2.put(i48, c4);
            sparseIntArray2.put(p0c.Ja, c3);
            sparseIntArray2.put(p0c.Ka, c(sparseIntArray2, p0c.Nb));
            sparseIntArray2.put(p0c.Ia, p0c.p1(0.1f, c3));
            sparseIntArray2.put(p0c.Va, c(sparseIntArray2, p0c.qc));
            sparseIntArray2.put(p0c.Wa, c(sparseIntArray2, p0c.yc));
            sparseIntArray2.put(p0c.Xa, c(sparseIntArray2, p0c.Ab));
            sparseIntArray2.put(p0c.Ya, c(sparseIntArray2, p0c.rc));
            sparseIntArray2.put(p0c.Za, c(sparseIntArray2, p0c.tc));
            sparseIntArray2.put(p0c.ab, c(sparseIntArray2, p0c.dl));
            sparseIntArray2.put(p0c.Sa, c(sparseIntArray2, p0c.Dc));
        }
        TLRPC.TL_theme tL_theme2 = this.r;
        if (tL_theme2 != null && tL_theme2.emoticon != null && !o) {
            sparseIntArray2.delete(p0c.sd);
            int a = a(sparseIntArray2, p0c.ze, p0c.Ae, p0c.Be);
            if (a == 0) {
                a = a(sparseIntArray2, p0c.ye);
            }
            if (a == 0) {
                a = this.c;
            }
            int b = b(i43, a);
            sparseIntArray2.put(p0c.Jc, b);
            sparseIntArray2.put(p0c.Mc, b);
            sparseIntArray2.put(p0c.mb, p0c.s(i43, b));
            int b2 = b(i45, this.c);
            sparseIntArray2.put(p0c.ma, b2);
            sparseIntArray2.put(p0c.Oc, p0c.s(i45, b2));
        }
        float[] fArr3 = this.A;
        if (!o) {
            sparseIntArray2.put(p0c.fg, h(i45, this.c));
            sparseIntArray2.put(p0c.Gc, h(i43, this.c));
            int i50 = p0c.Hc;
            Color.colorToHSV(this.c, fArr3);
            float f3 = fArr3[i2];
            Color.colorToHSV(i43, fArr3);
            float f4 = fArr3[i];
            if (f4 > 0.0f) {
                float f5 = fArr3[i2];
                if (f5 > 45.0f) {
                }
                fArr3[i] = m0c.f(f4, 0.6f, 1.0f, 0.0f);
                float f6 = fArr3[c];
                fArr3[c] = Math.max(0.0f, Math.min(1.0f, f6 - (f6 <= 0.7f ? 0.25f : 0.125f)));
                sparseIntArray2.put(i50, p0c.s(i43, Color.HSVToColor(xw7.d4, fArr3)));
            }
            fArr3[i2] = f3;
            fArr3[i] = m0c.f(f4, 0.6f, 1.0f, 0.0f);
            float f62 = fArr3[c];
            fArr3[c] = Math.max(0.0f, Math.min(1.0f, f62 - (f62 <= 0.7f ? 0.25f : 0.125f)));
            sparseIntArray2.put(i50, p0c.s(i43, Color.HSVToColor(xw7.d4, fArr3)));
        }
        Color.colorToHSV(p0c.w0(sparseIntArray2, p0c.h6, null), fArr3);
        float f7 = fArr3[i2];
        sparseIntArray2.put(p0c.Ic, f(i43, f7, o));
        sparseIntArray2.put(p0c.hg, f(i45, f7, o));
        int i51 = p0c.Rc;
        int i52 = sparseIntArray2.get(i51);
        if (i52 == 0) {
            i52 = p0c.w0(sparseIntArray2, i51, null);
        }
        int i53 = p0c.Sc;
        int i54 = sparseIntArray2.get(i53);
        if (i54 == 0) {
            i54 = p0c.w0(sparseIntArray2, i53, null);
        }
        sparseIntArray2.put(p0c.we, e(i52, i45, o));
        sparseIntArray2.put(p0c.xc, e(i54, i43, o));
        int i55 = p0c.A8;
        int i56 = sparseIntArray2.get(i55);
        if (i56 == 0) {
            i56 = p0c.w0(sparseIntArray2, i55, null);
        }
        int i57 = i2;
        sparseIntArray2.put(p0c.B8, Color.argb(Color.alpha(i56), Math.max(i57, Color.red(i56) - 10), Math.max(i57, Color.green(i56) - 10), Math.max(i57, Color.blue(i56) - 10)));
        int i58 = 64;
        if (o) {
            int i59 = p0c.ob;
            if (sparseIntArray2.get(i59) != 0) {
                Color.colorToHSV(a(sparseIntArray2, i59, p0c.pb, p0c.qb), fArr3);
                fArr3[i] = Utilities.i(fArr3[i] + 0.1f, 1.0f, 0.0f);
                fArr3[c] = Utilities.i(fArr3[c] - 0.8f, 1.0f, 0.0f);
                sparseIntArray2.put(p0c.Zk, Color.HSVToColor(64, fArr3));
                p0c.f(sparseIntArray, sparseIntArray2, o);
                p0c.e(sparseIntArray, sparseIntArray2, o);
                return i4 ^ 1;
            }
        }
        int i60 = p0c.Zk;
        Color.colorToHSV(i43, fArr3);
        if (o) {
            fArr3[i] = Utilities.i(fArr3[i] - 0.08f, 1.0f, 0.0f);
            fArr3[c] = 0.03f;
        } else {
            float f8 = fArr3[i];
            if (f8 > 0.0f) {
                float f9 = fArr3[c];
                if (f9 < 1.0f && f9 > 0.0f) {
                    fArr3[i] = m0c.f(f8, 0.28f, 1.0f, 0.0f);
                    fArr3[c] = m0c.f(fArr3[c], -0.1f, 1.0f, 0.0f);
                    i58 = 32;
                }
            }
            fArr3[c] = m0c.f(fArr3[c], -0.2f, 1.0f, 0.0f);
            i58 = 32;
        }
        sparseIntArray2.put(i60, Color.HSVToColor(i58, fArr3));
        p0c.f(sparseIntArray, sparseIntArray2, o);
        p0c.e(sparseIntArray, sparseIntArray2, o);
        return i4 ^ 1;
    }

    public final int e(int i, int i2, boolean z) {
        int f = fp2.f(0.25f, i, i2);
        float[] fArr = this.A;
        Color.colorToHSV(f, fArr);
        fArr[1] = Math.max(0.0f, Math.min(1.0f, fArr[1] - 0.1f));
        fArr[2] = m0c.f(fArr[2], z ? 0.1f : 0.0f, 1.0f, 0.0f);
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
                fArr[0] = t7f.a(fArr[0] + 0.22f, 0.0f, 1.0f);
                fArr[1] = t7f.a(fArr[1] - 0.35f, 0.0f, 1.0f);
                fArr[2] = t7f.a(fArr[2] - 0.65f, 0.0f, 1.0f);
                return Color.HSVToColor(90, fArr);
            }
        }
        fArr[0] = f;
        fArr[1] = 0.2f;
        fArr[2] = t7f.a(fArr[2] - 0.65f, 0.0f, 1.0f);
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
            fArr[1] = m0c.f(f2, fArr[2] <= 0.85f ? 0.25f : 0.45f, 1.0f, 0.0f);
            fArr[2] = Math.max(0.0f, Math.min(1.0f, fArr[2] - 0.15f));
            return Color.HSVToColor(80, fArr);
        }
        fArr[0] = f;
        fArr[1] = m0c.f(f2, fArr[2] <= 0.85f ? 0.25f : 0.45f, 1.0f, 0.0f);
        fArr[2] = Math.max(0.0f, Math.min(1.0f, fArr[2] - 0.15f));
        return Color.HSVToColor(80, fArr);
    }
}
