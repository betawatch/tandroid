// default package

import j$.util.Objects;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class jqd {
    public static final byte[] a = {0, 0, 0, 1};
    public static final float[] b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object c = new Object();
    public static int[] d = new int[10];

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static int b(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        a7f.p(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            a(zArr);
            return i - 3;
        }
        if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            a(zArr);
            return i - 2;
        }
        if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
            a(zArr);
            return i - 1;
        }
        int i4 = i2 - 1;
        int i5 = i + 2;
        while (i5 < i4) {
            byte b2 = bArr[i5];
            if ((b2 & 254) == 0) {
                int i6 = i5 - 2;
                if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && b2 == 1) {
                    a(zArr);
                    return i6;
                }
                i5 -= 2;
            }
            i5 += 3;
        }
        zArr[0] = i3 <= 2 ? !(i3 != 2 ? !(zArr[1] && bArr[i4] == 1) : !(zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i4] == 1)) : bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i4] == 1;
        zArr[1] = i3 <= 1 ? zArr[2] && bArr[i4] == 0 : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
        zArr[2] = bArr[i4] == 0;
        return i2;
    }

    public static String c(fs4 fs4Var) {
        String str = fs4Var.t;
        String str2 = fs4Var.l;
        if (Objects.equals(str, "video/dolby-vision") && str2 != null) {
            if (str2.startsWith("dva1") || str2.startsWith("dvav")) {
                return "video/avc";
            }
            if (str2.startsWith("dvh1") || str2.startsWith("dvhe")) {
                return "video/hevc";
            }
        }
        return fs4Var.t;
    }

    public static boolean d(byte[] bArr, int i, fs4 fs4Var) {
        int i2;
        if (Objects.equals(fs4Var.t, "video/avc")) {
            byte b2 = bArr[4];
            if (((b2 & 96) >> 5) == 0 && ((i2 = b2 & 31) == 1 || i2 == 9 || i2 == 14)) {
                return false;
            }
        } else if (Objects.equals(fs4Var.t, "video/hevc")) {
            ae0 f = f(new gx4(bArr, 4, i + 4));
            int i3 = f.a;
            if (i3 == 35) {
                return false;
            }
            if (i3 <= 14 && i3 % 2 == 0 && f.c == fs4Var.M - 1) {
                return false;
            }
        }
        return true;
    }

    public static int e(fs4 fs4Var) {
        String c2 = c(fs4Var);
        if (Objects.equals(c2, "video/avc")) {
            return 1;
        }
        return (Objects.equals(c2, "video/hevc") || Objects.equals(c2, "video/vvc")) ? 2 : 0;
    }

    public static ae0 f(gx4 gx4Var) {
        gx4Var.k();
        return new ae0(gx4Var.f(6), gx4Var.f(6), gx4Var.f(3) - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static jq7 g(gx4 gx4Var, boolean z, int i, jq7 jq7Var) {
        int[] iArr;
        int i2;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        int i5;
        int i6;
        int[] iArr2 = new int[6];
        if (z) {
            int f = gx4Var.f(2);
            z3 = gx4Var.e();
            i5 = gx4Var.f(5);
            i6 = 0;
            for (int i7 = 0; i7 < 32; i7++) {
                if (gx4Var.e()) {
                    i6 |= 1 << i7;
                }
            }
            for (int i8 = 0; i8 < 6; i8++) {
                iArr2[i8] = gx4Var.f(8);
            }
            i2 = f;
        } else {
            if (jq7Var == null) {
                iArr = iArr2;
                i2 = 0;
                i3 = 0;
                i4 = 0;
                z2 = false;
                int f2 = gx4Var.f(8);
                int i9 = 0;
                for (int i10 = 0; i10 < i; i10++) {
                    if (gx4Var.e()) {
                        i9 += 88;
                    }
                    if (gx4Var.e()) {
                        i9 += 8;
                    }
                }
                gx4Var.l(i9);
                if (i > 0) {
                    gx4Var.l((8 - i) << 1);
                }
                return new jq7(i2, i3, i4, f2, z2, iArr);
            }
            int i11 = jq7Var.a;
            z3 = jq7Var.b;
            i5 = jq7Var.c;
            i6 = jq7Var.d;
            iArr2 = jq7Var.e;
            i2 = i11;
        }
        iArr = iArr2;
        z2 = z3;
        i3 = i5;
        i4 = i6;
        int f22 = gx4Var.f(8);
        int i92 = 0;
        while (i10 < i) {
        }
        gx4Var.l(i92);
        if (i > 0) {
        }
        return new jq7(i2, i3, i4, f22, z2, iArr);
    }

    public static p40 h(int i, int i2, byte[] bArr) {
        int i3 = i + 2;
        do {
            i2--;
            if (bArr[i2] != 0) {
                if (i2 <= i3) {
                    return null;
                }
                gx4 gx4Var = new gx4(bArr, i3, i2 + 1);
                while (gx4Var.c(16)) {
                    int f = gx4Var.f(8);
                    int i4 = 0;
                    while (f == 255) {
                        i4 += ov7.d4;
                        f = gx4Var.f(8);
                    }
                    int i5 = i4 + f;
                    int f2 = gx4Var.f(8);
                    int i6 = 0;
                    while (f2 == 255) {
                        i6 += ov7.d4;
                        f2 = gx4Var.f(8);
                    }
                    int i7 = i6 + f2;
                    if (i7 == 0 || !gx4Var.c(i7)) {
                        return null;
                    }
                    if (i5 == 176) {
                        int g = gx4Var.g();
                        boolean e = gx4Var.e();
                        int g2 = e ? gx4Var.g() : 0;
                        int g3 = gx4Var.g();
                        int i8 = -1;
                        for (int i9 = 0; i9 <= g3; i9++) {
                            i8 = gx4Var.g();
                            gx4Var.g();
                            int f3 = gx4Var.f(6);
                            if (f3 == 63) {
                                return null;
                            }
                            gx4Var.f(f3 == 0 ? Math.max(0, g - 30) : Math.max(0, (f3 + g) - 31));
                            if (e) {
                                int f4 = gx4Var.f(6);
                                if (f4 == 63) {
                                    return null;
                                }
                                gx4Var.f(f4 == 0 ? Math.max(0, g2 - 30) : Math.max(0, (f4 + g2) - 31));
                            }
                            if (gx4Var.e()) {
                                gx4Var.l(10);
                            }
                        }
                        return new p40(i8);
                    }
                    gx4Var.l(i7 << 3);
                }
                return null;
            }
        } while (i2 > i3);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mq7 i(byte[] bArr, int i, int i2, wha whaVar) {
        int i3;
        int i4;
        int i5;
        int i6;
        int g;
        int i7;
        int g2;
        int i8;
        int i9;
        int i10;
        int g3;
        int i11;
        jq7 jq7Var;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        byte b2;
        int i17;
        int i18;
        int i19;
        byte b3;
        kq7 kq7Var;
        int i20;
        int i21;
        int i22;
        vt4 vt4Var;
        ae0 f = f(new gx4(bArr, i, i2));
        gx4 gx4Var = new gx4(bArr, i + 2, i2);
        int i23 = 4;
        gx4Var.l(4);
        int f2 = gx4Var.f(3);
        int i24 = f.b;
        boolean z = i24 != 0 && f2 == 7;
        if (whaVar != null) {
            wu5 wu5Var = (wu5) whaVar.b;
            if (!wu5Var.isEmpty()) {
                i3 = ((iq7) wu5Var.get(Math.min(i24, wu5Var.size() - 1))).a;
                jq7 jq7Var2 = null;
                if (z) {
                    gx4Var.k();
                    jq7Var2 = g(gx4Var, true, f2, null);
                } else if (whaVar != null) {
                    kq7 kq7Var2 = (kq7) whaVar.c;
                    int[] iArr = kq7Var2.b;
                    wu5 wu5Var2 = kq7Var2.a;
                    int i25 = iArr[i3];
                    if (wu5Var2.size() > i25) {
                        jq7Var2 = (jq7) wu5Var2.get(i25);
                    }
                }
                gx4Var.g();
                if (z) {
                    int g4 = gx4Var.g();
                    if (g4 == 3) {
                        gx4Var.k();
                    }
                    int g5 = gx4Var.g();
                    int g6 = gx4Var.g();
                    if (gx4Var.e()) {
                        int g7 = gx4Var.g();
                        int g8 = gx4Var.g();
                        int g9 = gx4Var.g();
                        int g10 = gx4Var.g();
                        i4 = g5 - ((g7 + g8) * ((g4 == 1 || g4 == 2) ? 2 : 1));
                        i5 = g6 - ((g9 + g10) * (g4 == 1 ? 2 : 1));
                    } else {
                        i4 = g5;
                        i5 = g6;
                    }
                    i6 = i5;
                    g = gx4Var.g();
                    i7 = i4;
                    g2 = gx4Var.g();
                    i8 = g6;
                    i9 = g5;
                } else {
                    int f3 = gx4Var.e() ? gx4Var.f(8) : -1;
                    if (whaVar != null && (vt4Var = (vt4) whaVar.d) != null) {
                        wu5 wu5Var3 = (wu5) vt4Var.b;
                        if (f3 == -1) {
                            f3 = ((int[]) vt4Var.c)[i3];
                        }
                        if (f3 != -1 && wu5Var3.size() > f3) {
                            lq7 lq7Var = (lq7) wu5Var3.get(f3);
                            int i26 = lq7Var.a;
                            i7 = lq7Var.d;
                            int i27 = lq7Var.e;
                            g = lq7Var.b;
                            g2 = lq7Var.c;
                            i6 = i27;
                            i8 = i6;
                            i9 = i7;
                        }
                    }
                    g = 0;
                    g2 = 0;
                    i7 = 0;
                    i9 = 0;
                    i6 = 0;
                    i8 = 0;
                }
                int g11 = gx4Var.g();
                if (z) {
                    i10 = -1;
                    for (int i28 = gx4Var.e() ? 0 : f2; i28 <= f2; i28++) {
                        gx4Var.g();
                        i10 = Math.max(gx4Var.g(), i10);
                        gx4Var.g();
                    }
                } else {
                    i10 = -1;
                }
                gx4Var.g();
                gx4Var.g();
                gx4Var.g();
                gx4Var.g();
                gx4Var.g();
                gx4Var.g();
                if (gx4Var.e()) {
                    int i29 = 6;
                    if (z ? gx4Var.e() : false) {
                        gx4Var.l(6);
                    } else if (gx4Var.e()) {
                        int i30 = 0;
                        while (i30 < i23) {
                            int i31 = 0;
                            while (i31 < i29) {
                                if (gx4Var.e()) {
                                    int min = Math.min(64, 1 << ((i30 << 1) + 4));
                                    if (i30 > 1) {
                                        gx4Var.h();
                                    }
                                    for (int i32 = 0; i32 < min; i32++) {
                                        gx4Var.h();
                                    }
                                } else {
                                    gx4Var.g();
                                }
                                i31 += i30 == 3 ? 3 : 1;
                                i29 = 6;
                            }
                            i30++;
                            i23 = 4;
                            i29 = 6;
                        }
                    }
                }
                gx4Var.l(2);
                if (gx4Var.e()) {
                    gx4Var.l(8);
                    gx4Var.g();
                    gx4Var.g();
                    gx4Var.k();
                }
                g3 = gx4Var.g();
                int[] iArr2 = new int[0];
                int[] iArr3 = new int[0];
                i11 = 0;
                int i33 = -1;
                int i34 = -1;
                while (i11 < g3) {
                    if (i11 == 0 || !gx4Var.e()) {
                        i20 = g3;
                        i21 = i3;
                        i22 = i11;
                        int g12 = gx4Var.g();
                        i33 = gx4Var.g();
                        int[] iArr4 = new int[g12];
                        int i35 = 0;
                        while (i35 < g12) {
                            iArr4[i35] = (i35 > 0 ? iArr4[i35 - 1] : 0) - (gx4Var.g() + 1);
                            gx4Var.k();
                            i35++;
                        }
                        int[] iArr5 = new int[i33];
                        int i36 = 0;
                        while (i36 < i33) {
                            iArr5[i36] = gx4Var.g() + 1 + (i36 > 0 ? iArr5[i36 - 1] : 0);
                            gx4Var.k();
                            i36++;
                        }
                        i34 = g12;
                        iArr2 = iArr4;
                        iArr3 = iArr5;
                    } else {
                        i20 = g3;
                        int i37 = i34 + i33;
                        int g13 = (1 - ((gx4Var.e() ? 1 : 0) << 1)) * (gx4Var.g() + 1);
                        i21 = i3;
                        int i38 = i37 + 1;
                        i22 = i11;
                        boolean[] zArr = new boolean[i38];
                        for (int i39 = 0; i39 <= i37; i39++) {
                            if (gx4Var.e()) {
                                zArr[i39] = true;
                            } else {
                                zArr[i39] = gx4Var.e();
                            }
                        }
                        int[] iArr6 = new int[i38];
                        int[] iArr7 = new int[i38];
                        int i40 = 0;
                        for (int i41 = i33 - 1; i41 >= 0; i41--) {
                            int i42 = iArr3[i41] + g13;
                            if (i42 < 0 && zArr[i34 + i41]) {
                                iArr6[i40] = i42;
                                i40++;
                            }
                        }
                        if (g13 < 0 && zArr[i37]) {
                            iArr6[i40] = g13;
                            i40++;
                        }
                        int i43 = i40;
                        int[] iArr8 = iArr2;
                        for (int i44 = 0; i44 < i34; i44++) {
                            int i45 = iArr8[i44] + g13;
                            if (i45 < 0 && zArr[i44]) {
                                iArr6[i43] = i45;
                                i43++;
                            }
                        }
                        int[] copyOf = Arrays.copyOf(iArr6, i43);
                        int i46 = 0;
                        for (int i47 = i34 - 1; i47 >= 0; i47--) {
                            int i48 = iArr8[i47] + g13;
                            if (i48 > 0 && zArr[i47]) {
                                iArr7[i46] = i48;
                                i46++;
                            }
                        }
                        if (g13 > 0 && zArr[i37]) {
                            iArr7[i46] = g13;
                            i46++;
                        }
                        int i49 = i43;
                        int i50 = i46;
                        for (int i51 = 0; i51 < i33; i51++) {
                            int i52 = iArr3[i51] + g13;
                            if (i52 > 0 && zArr[i34 + i51]) {
                                iArr7[i50] = i52;
                                i50++;
                            }
                        }
                        iArr3 = Arrays.copyOf(iArr7, i50);
                        i33 = i50;
                        i34 = i49;
                        iArr2 = copyOf;
                    }
                    i11 = i22 + 1;
                    g3 = i20;
                    i3 = i21;
                }
                int i53 = i3;
                if (gx4Var.e()) {
                    int g14 = gx4Var.g();
                    for (int i54 = 0; i54 < g14; i54++) {
                        gx4Var.l(g11 + 5);
                    }
                }
                gx4Var.l(2);
                float f4 = 1.0f;
                if (gx4Var.e()) {
                    jq7Var = jq7Var2;
                    i12 = g;
                    i13 = i7;
                    i14 = i9;
                    i15 = i8;
                    i16 = -1;
                    b2 = -1;
                    i17 = -1;
                } else {
                    if (gx4Var.e()) {
                        int f5 = gx4Var.f(8);
                        if (f5 == 255) {
                            int f6 = gx4Var.f(16);
                            int f7 = gx4Var.f(16);
                            if (f6 != 0 && f7 != 0) {
                                f4 = f6 / f7;
                            }
                        } else if (f5 < 17) {
                            f4 = b[f5];
                        } else {
                            zs8.q(f5, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                        }
                    }
                    if (gx4Var.e()) {
                        gx4Var.k();
                    }
                    if (gx4Var.e()) {
                        gx4Var.l(3);
                        b3 = gx4Var.e() ? (byte) 1 : (byte) 2;
                        if (gx4Var.e()) {
                            int f8 = gx4Var.f(8);
                            int f9 = gx4Var.f(8);
                            gx4Var.l(8);
                            i18 = no2.f(f8);
                            i19 = no2.g(f9);
                        } else {
                            i18 = -1;
                            i19 = -1;
                        }
                    } else {
                        if (whaVar != null && (kq7Var = (kq7) whaVar.e) != null) {
                            wu5 wu5Var4 = kq7Var.a;
                            int i55 = kq7Var.b[i53];
                            if (wu5Var4.size() > i55) {
                                nq7 nq7Var = (nq7) wu5Var4.get(i55);
                                int i56 = nq7Var.a;
                                byte b4 = nq7Var.b;
                                i19 = nq7Var.c;
                                i18 = i56;
                                b3 = b4;
                            }
                        }
                        i18 = -1;
                        i19 = -1;
                        b3 = -1;
                    }
                    if (gx4Var.e()) {
                        gx4Var.g();
                        gx4Var.g();
                    }
                    gx4Var.k();
                    if (gx4Var.e()) {
                        i6 <<= 1;
                    }
                    i16 = i18;
                    i17 = i19;
                    b2 = b3;
                    jq7Var = jq7Var2;
                    i12 = g;
                    i13 = i7;
                    i14 = i9;
                    i15 = i8;
                }
                return new mq7(f2, jq7Var, i12, g2, i13, i6, i14, i15, f4, i10, i16, b2, i17);
            }
        }
        i3 = 0;
        jq7 jq7Var22 = null;
        if (z) {
        }
        gx4Var.g();
        if (z) {
        }
        int g112 = gx4Var.g();
        if (z) {
        }
        gx4Var.g();
        gx4Var.g();
        gx4Var.g();
        gx4Var.g();
        gx4Var.g();
        gx4Var.g();
        if (gx4Var.e()) {
        }
        gx4Var.l(2);
        if (gx4Var.e()) {
        }
        g3 = gx4Var.g();
        int[] iArr22 = new int[0];
        int[] iArr32 = new int[0];
        i11 = 0;
        int i332 = -1;
        int i342 = -1;
        while (i11 < g3) {
        }
        int i532 = i3;
        if (gx4Var.e()) {
        }
        gx4Var.l(2);
        float f42 = 1.0f;
        if (gx4Var.e()) {
        }
        return new mq7(f2, jq7Var, i12, g2, i13, i6, i14, i15, f42, i10, i16, b2, i17);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static wha j(int i, int i2, byte[] bArr) {
        int[] iArr;
        int[] iArr2;
        kq7 kq7Var;
        int i3;
        int i4;
        int i5;
        fi9 fi9Var;
        boolean[][] zArr;
        boolean[][] zArr2;
        int[] iArr3;
        int[] iArr4;
        int i6;
        int i7;
        boolean e;
        int i8;
        int i9;
        int i10;
        boolean e2;
        int i11;
        int i12;
        boolean z;
        boolean z2;
        gx4 gx4Var = new gx4(bArr, i, i2);
        f(gx4Var);
        gx4Var.l(4);
        boolean e3 = gx4Var.e();
        boolean e4 = gx4Var.e();
        int f = gx4Var.f(6);
        int i13 = f + 1;
        int f2 = gx4Var.f(3);
        gx4Var.l(17);
        jq7 g = g(gx4Var, true, f2, null);
        for (int i14 = gx4Var.e() ? 0 : f2; i14 <= f2; i14++) {
            gx4Var.g();
            gx4Var.g();
            gx4Var.g();
        }
        int f3 = gx4Var.f(6);
        int g2 = gx4Var.g() + 1;
        int i15 = 6;
        kq7 kq7Var2 = new kq7(wu5.u(g), new int[1], (byte) 0);
        boolean z3 = i13 >= 2 && g2 >= 2;
        boolean z4 = e3 && e4;
        int i16 = f3 + 1;
        boolean z5 = i16 >= i13;
        if (!z3 || !z4 || !z5) {
            return new wha((fi9) null, kq7Var2, (vt4) null, (kq7) null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) cls, g2, i16);
        int i17 = 1;
        int[] iArr6 = new int[g2];
        int[] iArr7 = new int[g2];
        iArr5[0][0] = 0;
        iArr6[0] = 1;
        iArr7[0] = 0;
        for (int i18 = 1; i18 < g2; i18++) {
            int i19 = 0;
            for (int i20 = 0; i20 <= f3; i20++) {
                if (gx4Var.e()) {
                    iArr5[i18][i19] = i20;
                    iArr7[i18] = i20;
                    i19++;
                }
                iArr6[i18] = i19;
            }
        }
        if (gx4Var.e()) {
            gx4Var.l(64);
            if (gx4Var.e()) {
                gx4Var.g();
            }
            int g3 = gx4Var.g();
            int i21 = 0;
            while (i21 < g3) {
                gx4Var.g();
                if (i21 == 0 || gx4Var.e()) {
                    boolean e5 = gx4Var.e();
                    boolean e6 = gx4Var.e();
                    z2 = e5;
                    z = e6;
                    if (e5 || e6) {
                        e = gx4Var.e();
                        if (e) {
                            gx4Var.l(19);
                        }
                        gx4Var.l(8);
                        if (e) {
                            gx4Var.l(4);
                        }
                        gx4Var.l(15);
                        i9 = e5;
                        i8 = e6;
                        i10 = 0;
                        while (i10 <= f2) {
                            boolean e7 = gx4Var.e();
                            if (!e7) {
                                e7 = gx4Var.e();
                            }
                            if (e7) {
                                gx4Var.g();
                                e2 = false;
                            } else {
                                e2 = gx4Var.e();
                            }
                            if (e2) {
                                i11 = i21;
                                i12 = 0;
                            } else {
                                i11 = i21;
                                i12 = gx4Var.g();
                            }
                            int[][] iArr8 = iArr5;
                            int i22 = i9 + i8;
                            int[] iArr9 = iArr7;
                            int i23 = 0;
                            while (i23 < i22) {
                                int i24 = i22;
                                for (int i25 = 0; i25 <= i12; i25++) {
                                    gx4Var.g();
                                    gx4Var.g();
                                    if (e) {
                                        gx4Var.g();
                                        gx4Var.g();
                                    }
                                    gx4Var.k();
                                }
                                i23++;
                                i22 = i24;
                            }
                            i10++;
                            i21 = i11;
                            iArr5 = iArr8;
                            iArr7 = iArr9;
                        }
                        i21++;
                    }
                } else {
                    z2 = false;
                    z = false;
                }
                e = false;
                i9 = z2;
                i8 = z;
                i10 = 0;
                while (i10 <= f2) {
                }
                i21++;
            }
        }
        int[][] iArr10 = iArr5;
        int[] iArr11 = iArr7;
        if (!gx4Var.e()) {
            return new wha((fi9) null, kq7Var2, (vt4) null, (kq7) null);
        }
        int i26 = gx4Var.d;
        if (i26 > 0) {
            gx4Var.l(8 - i26);
        }
        jq7 g4 = g(gx4Var, false, f2, g);
        boolean e8 = gx4Var.e();
        boolean[] zArr3 = new boolean[16];
        int i27 = 0;
        for (int i28 = 0; i28 < 16; i28++) {
            boolean e9 = gx4Var.e();
            zArr3[i28] = e9;
            if (e9) {
                i27++;
            }
        }
        if (i27 == 0 || !zArr3[1]) {
            return new wha((fi9) null, kq7Var2, (vt4) null, (kq7) null);
        }
        int[] iArr12 = new int[i27];
        for (int i29 = 0; i29 < i27 - (e8 ? 1 : 0); i29++) {
            iArr12[i29] = gx4Var.f(3);
        }
        int[] iArr13 = new int[i27 + 1];
        if (e8) {
            int i30 = 1;
            while (true) {
                iArr = iArr13;
                if (i30 >= i27) {
                    break;
                }
                for (int i31 = 0; i31 < i30; i31++) {
                    iArr[i30] = iArr12[i31] + 1 + iArr[i30];
                }
                i30++;
                iArr13 = iArr;
            }
            iArr[i27] = 6;
        } else {
            iArr = iArr13;
        }
        int[][] iArr14 = (int[][]) Array.newInstance((Class<?>) cls, i13, i27);
        int[] iArr15 = new int[i13];
        iArr15[0] = 0;
        boolean e10 = gx4Var.e();
        int i32 = 1;
        while (i32 < i13) {
            int i33 = i32;
            if (e10) {
                iArr15[i33] = gx4Var.f(i15);
            } else {
                iArr15[i33] = i33;
            }
            int i34 = 0;
            if (e8) {
                while (i34 < i27) {
                    iArr14[i33][i34] = (iArr15[i33] & ((1 << iArr[r31]) - 1)) >> iArr[i34];
                    i34++;
                }
            } else {
                while (i34 < i27) {
                    int i35 = i34;
                    iArr14[i33][i35] = gx4Var.f(iArr12[i34] + 1);
                    i34 = i35 + 1;
                }
            }
            i32 = i33 + 1;
            i15 = 6;
        }
        int[] iArr16 = new int[i16];
        int i36 = 1;
        int i37 = 0;
        while (i37 < i13) {
            iArr16[iArr15[i37]] = -1;
            int[] iArr17 = iArr16;
            int i38 = 0;
            int i39 = 0;
            while (i38 < 16) {
                if (zArr3[i38]) {
                    if (i38 == i17) {
                        iArr17[iArr15[i37]] = iArr14[i37][i39];
                    }
                    i39++;
                }
                i38++;
                i17 = 1;
            }
            if (i37 > 0) {
                while (true) {
                    if (i7 >= i37) {
                        i36++;
                        break;
                    }
                    i7 = iArr17[iArr15[i37]] != iArr17[iArr15[i7]] ? i7 + 1 : 0;
                }
            }
            i37++;
            iArr16 = iArr17;
            i17 = 1;
        }
        int[] iArr18 = iArr16;
        int f4 = gx4Var.f(4);
        if (i36 < 2 || f4 == 0) {
            return new wha((fi9) null, kq7Var2, (vt4) null, (kq7) null);
        }
        int[] iArr19 = new int[i36];
        for (int i40 = 0; i40 < i36; i40++) {
            iArr19[i40] = gx4Var.f(f4);
        }
        int[] iArr20 = new int[i16];
        for (int i41 = 0; i41 < i13; i41++) {
            iArr20[Math.min(iArr15[i41], f3)] = i41;
        }
        tu5 p = wu5.p();
        int i42 = 0;
        while (i42 <= f3) {
            int[] iArr21 = iArr20;
            int i43 = i36;
            int min = Math.min(iArr18[i42], i43 - 1);
            p.c(new iq7(iArr21[i42], min >= 0 ? iArr19[min] : -1));
            i42++;
            iArr20 = iArr21;
            iArr15 = iArr15;
            i36 = i43;
        }
        int[] iArr22 = iArr15;
        fi9 f5 = p.f();
        if (((iq7) f5.get(0)).b == -1) {
            return new wha((fi9) null, kq7Var2, (vt4) null, (kq7) null);
        }
        int i44 = 1;
        while (true) {
            if (i44 > f3) {
                i44 = -1;
                break;
            }
            if (((iq7) f5.get(i44)).b != -1) {
                break;
            }
            i44++;
        }
        if (i44 == -1) {
            return new wha((fi9) null, kq7Var2, (vt4) null, (kq7) null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i13, i13);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls2, i13, i13);
        for (int i45 = 1; i45 < i13; i45++) {
            for (int i46 = 0; i46 < i45; i46++) {
                boolean[] zArr6 = zArr4[i45];
                boolean[] zArr7 = zArr5[i45];
                boolean e11 = gx4Var.e();
                zArr7[i46] = e11;
                zArr6[i46] = e11;
            }
        }
        for (int i47 = 1; i47 < i13; i47++) {
            int i48 = 0;
            while (i48 < f) {
                boolean[][] zArr8 = zArr4;
                int i49 = 0;
                while (true) {
                    if (i49 < i47) {
                        boolean[] zArr9 = zArr5[i47];
                        if (zArr9[i49] && zArr5[i49][i48]) {
                            zArr9[i48] = true;
                            break;
                        }
                        i49++;
                    }
                }
                i48++;
                zArr4 = zArr8;
            }
        }
        boolean[][] zArr10 = zArr4;
        int[] iArr23 = new int[i16];
        for (int i50 = 0; i50 < i13; i50++) {
            int i51 = 0;
            for (int i52 = 0; i52 < i50; i52++) {
                i51 += zArr10[i50][i52] ? 1 : 0;
            }
            iArr23[iArr22[i50]] = i51;
        }
        int i53 = 0;
        for (int i54 = 0; i54 < i13; i54++) {
            if (iArr23[iArr22[i54]] == 0) {
                i53++;
            }
        }
        if (i53 > 1) {
            return new wha((fi9) null, kq7Var2, (vt4) null, (kq7) null);
        }
        int[] iArr24 = new int[i13];
        int[] iArr25 = new int[g2];
        if (gx4Var.e()) {
            iArr2 = iArr23;
            int i55 = 0;
            while (i55 < i13) {
                int i56 = i55;
                iArr24[i56] = gx4Var.f(3);
                i55 = i56 + 1;
            }
        } else {
            iArr2 = iArr23;
            Arrays.fill(iArr24, 0, i13, f2);
        }
        int i57 = 0;
        while (i57 < g2) {
            int i58 = i57;
            boolean[][] zArr11 = zArr5;
            int[] iArr26 = iArr24;
            int i59 = 0;
            for (int i60 = 0; i60 < iArr6[i58]; i60++) {
                i59 = Math.max(i59, iArr26[((iq7) f5.get(iArr10[i58][i60])).a]);
            }
            iArr25[i58] = i59 + 1;
            i57 = i58 + 1;
            zArr5 = zArr11;
            iArr24 = iArr26;
        }
        boolean[][] zArr12 = zArr5;
        if (gx4Var.e()) {
            int i61 = 0;
            while (i61 < f) {
                int i62 = i61 + 1;
                int i63 = i62;
                while (i63 < i13) {
                    if (zArr10[i63][i61]) {
                        i6 = f;
                        gx4Var.l(3);
                    } else {
                        i6 = f;
                    }
                    i63++;
                    f = i6;
                }
                i61 = i62;
            }
        }
        gx4Var.k();
        int g5 = gx4Var.g() + 1;
        tu5 p2 = wu5.p();
        p2.c(g);
        if (g5 > 1) {
            p2.c(g4);
            for (int i64 = 2; i64 < g5; i64++) {
                g4 = g(gx4Var, gx4Var.e(), f2, g4);
                p2.c(g4);
            }
        }
        fi9 f6 = p2.f();
        int g6 = gx4Var.g() + g2;
        if (g6 > g2) {
            return new wha((fi9) null, kq7Var2, (vt4) null, (kq7) null);
        }
        int f7 = gx4Var.f(2);
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) cls2, g6, i16);
        int[] iArr27 = new int[g6];
        int i65 = 0;
        int[] iArr28 = new int[g6];
        int i66 = 0;
        while (i66 < g2) {
            iArr27[i66] = i65;
            iArr28[i66] = iArr11[i66];
            int i67 = i66;
            if (f7 == 0) {
                zArr2 = zArr13;
                iArr3 = iArr27;
                iArr4 = iArr25;
                Arrays.fill(zArr13[i67], i65, iArr6[i67], true);
                iArr3[i67] = iArr6[i67];
            } else {
                zArr2 = zArr13;
                iArr3 = iArr27;
                iArr4 = iArr25;
                if (f7 == 1) {
                    int i68 = iArr11[i67];
                    for (int i69 = 0; i69 < iArr6[i67]; i69++) {
                        zArr2[i67][i69] = iArr10[i67][i69] == i68;
                    }
                    iArr3[i67] = 1;
                } else {
                    i65 = 0;
                    zArr2[0][0] = true;
                    iArr3[0] = 1;
                    i66 = i67 + 1;
                    zArr13 = zArr2;
                    iArr27 = iArr3;
                    iArr25 = iArr4;
                }
            }
            i65 = 0;
            i66 = i67 + 1;
            zArr13 = zArr2;
            iArr27 = iArr3;
            iArr25 = iArr4;
        }
        boolean[][] zArr14 = zArr13;
        int[] iArr29 = iArr27;
        int[] iArr30 = iArr25;
        int[] iArr31 = new int[i16];
        int i70 = 2;
        int[] iArr32 = new int[2];
        iArr32[1] = i16;
        iArr32[i65] = g6;
        boolean[][] zArr15 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr32);
        int i71 = 1;
        int i72 = 0;
        while (i71 < g6) {
            if (f7 == i70) {
                for (int i73 = 0; i73 < iArr6[i71]; i73++) {
                    zArr14[i71][i73] = gx4Var.e();
                    int i74 = iArr29[i71];
                    boolean z6 = zArr14[i71][i73];
                    iArr29[i71] = i74 + (z6 ? 1 : 0);
                    if (z6) {
                        iArr28[i71] = iArr10[i71][i73];
                    }
                }
            }
            if (i72 == 0 && iArr10[i71][0] == 0 && zArr14[i71][0]) {
                for (int i75 = 1; i75 < iArr6[i71]; i75++) {
                    if (iArr10[i71][i75] == i44 && zArr14[i71][i44]) {
                        i72 = i71;
                    }
                }
            }
            int i76 = 0;
            while (i76 < iArr6[i71]) {
                if (g5 > 1) {
                    zArr15[i71][i76] = zArr14[i71][i76];
                    fi9Var = f6;
                    zArr = zArr15;
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    int c2 = cue.c(g5);
                    if (!zArr[i71][i76]) {
                        int i77 = ((iq7) f5.get(iArr10[i71][i76])).a;
                        int i78 = 0;
                        while (true) {
                            if (i78 >= i76) {
                                break;
                            }
                            int i79 = i78;
                            if (zArr12[i77][((iq7) f5.get(iArr10[i71][i79])).a]) {
                                zArr[i71][i76] = true;
                                break;
                            }
                            i78 = i79 + 1;
                        }
                    }
                    if (zArr[i71][i76]) {
                        if (i72 <= 0 || i71 != i72) {
                            gx4Var.l(c2);
                        } else {
                            iArr31[i76] = gx4Var.f(c2);
                        }
                    }
                } else {
                    fi9Var = f6;
                    zArr = zArr15;
                }
                i76++;
                f6 = fi9Var;
                zArr15 = zArr;
            }
            fi9 fi9Var2 = f6;
            boolean[][] zArr16 = zArr15;
            if (iArr29[i71] == 1 && iArr2[iArr28[i71]] > 0) {
                gx4Var.k();
            }
            i71++;
            f6 = fi9Var2;
            zArr15 = zArr16;
            i70 = 2;
        }
        fi9 fi9Var3 = f6;
        boolean[][] zArr17 = zArr15;
        if (i72 == 0) {
            return new wha((fi9) null, kq7Var2, (vt4) null, (kq7) null);
        }
        int g7 = gx4Var.g();
        int i80 = g7 + 1;
        i7e.b(i80, "expectedSize");
        i7e.b(i80, "initialCapacity");
        int[] iArr33 = new int[i13];
        Object[] objArr = new Object[i80];
        int i81 = 0;
        int i82 = 0;
        boolean z7 = false;
        while (i81 < i80) {
            int i83 = i81;
            int f8 = gx4Var.f(16);
            int f9 = gx4Var.f(16);
            boolean z8 = z7;
            if (gx4Var.e()) {
                i3 = gx4Var.f(2);
                if (i3 == 3) {
                    gx4Var.k();
                }
                i4 = gx4Var.f(4);
                i5 = gx4Var.f(4);
            } else {
                i3 = 0;
                i4 = 0;
                i5 = 0;
            }
            if (gx4Var.e()) {
                int g8 = gx4Var.g();
                int g9 = gx4Var.g();
                int g10 = gx4Var.g();
                int g11 = gx4Var.g();
                f8 -= (g8 + g9) * ((i3 == 1 || i3 == 2) ? 2 : 1);
                f9 -= (g10 + g11) * (i3 == 1 ? 2 : 1);
            }
            lq7 lq7Var = new lq7(i3, i4, i5, f8, f9);
            int b2 = pu5.b(objArr.length, i82 + 1);
            if (b2 > objArr.length || z8) {
                objArr = Arrays.copyOf(objArr, b2);
                z7 = false;
            } else {
                z7 = z8;
            }
            objArr[i82] = lq7Var;
            i82++;
            i81 = i83 + 1;
        }
        if (i80 <= 1 || !gx4Var.e()) {
            for (int i84 = 1; i84 < i13; i84++) {
                iArr33[i84] = Math.min(i84, g7);
            }
        } else {
            RoundingMode roundingMode2 = RoundingMode.CEILING;
            int c3 = cue.c(i80);
            for (int i85 = 1; i85 < i13; i85++) {
                iArr33[i85] = gx4Var.f(c3);
            }
        }
        vt4 vt4Var = new vt4(wu5.o(i82, objArr), iArr33);
        gx4Var.l(2);
        for (int i86 = 1; i86 < i13; i86++) {
            if (iArr2[iArr22[i86]] == 0) {
                gx4Var.k();
            }
        }
        for (int i87 = 1; i87 < g6; i87++) {
            boolean e12 = gx4Var.e();
            int i88 = 0;
            while (i88 < iArr30[i87]) {
                if ((i88 <= 0 || !e12) ? i88 == 0 : gx4Var.e()) {
                    for (int i89 = 0; i89 < iArr6[i87]; i89++) {
                        if (zArr17[i87][i89]) {
                            gx4Var.g();
                        }
                    }
                    gx4Var.g();
                    gx4Var.g();
                }
                i88++;
            }
        }
        int g12 = gx4Var.g() + 2;
        if (gx4Var.e()) {
            gx4Var.l(g12);
        } else {
            for (int i90 = 1; i90 < i13; i90++) {
                for (int i91 = 0; i91 < i90; i91++) {
                    if (zArr10[i90][i91]) {
                        gx4Var.l(g12);
                    }
                }
            }
        }
        int g13 = gx4Var.g();
        for (int i92 = 1; i92 <= g13; i92++) {
            gx4Var.l(8);
        }
        if (gx4Var.e()) {
            int i93 = gx4Var.d;
            if (i93 > 0) {
                gx4Var.l(8 - i93);
            }
            if (!gx4Var.e() ? gx4Var.e() : true) {
                gx4Var.k();
            }
            boolean e13 = gx4Var.e();
            boolean e14 = gx4Var.e();
            if (e13 || e14) {
                for (int i94 = 0; i94 < g2; i94++) {
                    for (int i95 = 0; i95 < iArr30[i94]; i95++) {
                        boolean e15 = e13 ? gx4Var.e() : false;
                        boolean e16 = e14 ? gx4Var.e() : false;
                        if (e15) {
                            gx4Var.l(32);
                        }
                        if (e16) {
                            gx4Var.l(18);
                        }
                    }
                }
            }
            boolean e17 = gx4Var.e();
            int f10 = e17 ? gx4Var.f(4) + 1 : i13;
            i7e.b(f10, "expectedSize");
            i7e.b(f10, "initialCapacity");
            int[] iArr34 = new int[i13];
            Object[] objArr2 = new Object[f10];
            int i96 = 0;
            int i97 = 0;
            boolean z9 = false;
            while (i96 < f10) {
                gx4Var.l(3);
                int i98 = gx4Var.e() ? 1 : 2;
                int f11 = no2.f(gx4Var.f(8));
                boolean z10 = e17;
                int g14 = no2.g(gx4Var.f(8));
                gx4Var.l(8);
                nq7 nq7Var = new nq7(f11, i98, g14);
                int b3 = pu5.b(objArr2.length, i97 + 1);
                if (b3 > objArr2.length || z9) {
                    objArr2 = Arrays.copyOf(objArr2, b3);
                    z9 = false;
                }
                objArr2[i97] = nq7Var;
                i96++;
                i97++;
                e17 = z10;
            }
            if (e17 && f10 > 1) {
                for (int i99 = 0; i99 < i13; i99++) {
                    iArr34[i99] = gx4Var.f(4);
                }
            }
            kq7Var = new kq7(wu5.o(i97, objArr2), iArr34, (byte) 1);
        } else {
            kq7Var = null;
        }
        return new wha(f5, new kq7(fi9Var3, iArr31, (byte) 0), vt4Var, kq7Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static pq7 k(int i, int i2, byte[] bArr) {
        int g;
        int g2;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z2;
        boolean e;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        float f;
        int i14;
        int i15;
        int i16;
        boolean e2;
        boolean e3;
        int i17;
        gx4 gx4Var = new gx4(bArr, i + 1, i2);
        int f2 = gx4Var.f(8);
        int f3 = gx4Var.f(8);
        int f4 = gx4Var.f(8);
        int g3 = gx4Var.g();
        if (f2 == 100 || f2 == 110 || f2 == 122 || f2 == 244 || f2 == 44 || f2 == 83 || f2 == 86 || f2 == 118 || f2 == 128 || f2 == 138) {
            g = gx4Var.g();
            boolean e4 = g == 3 ? gx4Var.e() : false;
            int g4 = gx4Var.g();
            g2 = gx4Var.g();
            gx4Var.k();
            if (gx4Var.e()) {
                int i18 = g != 3 ? 8 : 12;
                int i19 = 0;
                while (i19 < i18) {
                    if (gx4Var.e()) {
                        int i20 = i19 < 6 ? 16 : 64;
                        int i21 = 8;
                        int i22 = 8;
                        for (int i23 = 0; i23 < i20; i23++) {
                            if (i21 != 0) {
                                i21 = ((gx4Var.h() + i22) + 256) % 256;
                            }
                            if (i21 != 0) {
                                i22 = i21;
                            }
                        }
                    }
                    i19++;
                }
            }
            z = e4;
            i3 = g4;
        } else {
            g = 1;
            i3 = 0;
            z = false;
            g2 = 0;
        }
        int g5 = gx4Var.g() + 4;
        int g6 = gx4Var.g();
        if (g6 == 0) {
            i7 = gx4Var.g() + 4;
            i4 = f2;
            i5 = g6;
            i6 = g2;
        } else {
            if (g6 == 1) {
                boolean e5 = gx4Var.e();
                gx4Var.h();
                gx4Var.h();
                i4 = f2;
                long g7 = gx4Var.g();
                i5 = g6;
                for (int i24 = 0; i24 < g7; i24++) {
                    gx4Var.g();
                }
                i6 = g2;
                z2 = e5;
                i7 = 0;
                gx4Var.g();
                gx4Var.k();
                int g8 = gx4Var.g() + 1;
                int g9 = gx4Var.g() + 1;
                e = gx4Var.e();
                int i25 = 2 - (e ? 1 : 0);
                int i26 = g9 * i25;
                if (!e) {
                    gx4Var.k();
                }
                gx4Var.k();
                int i27 = g8 << 4;
                int i28 = i26 << 4;
                if (gx4Var.e()) {
                    int g10 = gx4Var.g();
                    int g11 = gx4Var.g();
                    int g12 = gx4Var.g();
                    int g13 = gx4Var.g();
                    if (g == 0) {
                        i17 = 1;
                    } else {
                        i17 = g == 3 ? 1 : 2;
                        i25 *= g == 1 ? 2 : 1;
                    }
                    i27 -= (g10 + g11) * i17;
                    i28 -= (g12 + g13) * i25;
                }
                int i29 = i28;
                int i30 = i27;
                int i31 = i4;
                int i32 = ((i31 != 44 || i31 == 86 || i31 == 100 || i31 == 110 || i31 == 122 || i31 == 244) && (f3 & 16) != 0) ? 0 : 16;
                int i33 = -1;
                float f5 = 1.0f;
                if (gx4Var.e()) {
                    i8 = g5;
                    i9 = i6;
                    i10 = i32;
                    i11 = -1;
                    i12 = -1;
                    i13 = i7;
                    f = 1.0f;
                    i14 = -1;
                } else {
                    if (gx4Var.e()) {
                        int f6 = gx4Var.f(8);
                        if (f6 == 255) {
                            int f7 = gx4Var.f(16);
                            int f8 = gx4Var.f(16);
                            if (f7 != 0 && f8 != 0) {
                                f5 = f7 / f8;
                            }
                        } else if (f6 < 17) {
                            f5 = b[f6];
                        } else {
                            i8 = g5;
                            zs8.q(f6, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                            if (gx4Var.e()) {
                                gx4Var.k();
                            }
                            if (gx4Var.e()) {
                                i15 = -1;
                                i16 = -1;
                            } else {
                                gx4Var.l(3);
                                i15 = gx4Var.e() ? 1 : 2;
                                if (gx4Var.e()) {
                                    int f9 = gx4Var.f(8);
                                    int f10 = gx4Var.f(8);
                                    gx4Var.l(8);
                                    i33 = no2.f(f9);
                                    i16 = no2.g(f10);
                                } else {
                                    i16 = -1;
                                }
                            }
                            if (gx4Var.e()) {
                                gx4Var.g();
                                gx4Var.g();
                            }
                            if (gx4Var.e()) {
                                gx4Var.l(65);
                            }
                            e2 = gx4Var.e();
                            if (e2) {
                                l(gx4Var);
                            }
                            e3 = gx4Var.e();
                            if (e3) {
                                l(gx4Var);
                            }
                            if (!e2 || e3) {
                                gx4Var.k();
                            }
                            gx4Var.k();
                            if (gx4Var.e()) {
                                gx4Var.k();
                                gx4Var.g();
                                gx4Var.g();
                                gx4Var.g();
                                gx4Var.g();
                                i32 = gx4Var.g();
                                gx4Var.g();
                            }
                            int i34 = i33;
                            i13 = i7;
                            f = f5;
                            i14 = i34;
                            i11 = i15;
                            i12 = i16;
                            i9 = i6;
                            i10 = i32;
                        }
                    }
                    i8 = g5;
                    if (gx4Var.e()) {
                    }
                    if (gx4Var.e()) {
                    }
                    if (gx4Var.e()) {
                    }
                    if (gx4Var.e()) {
                    }
                    e2 = gx4Var.e();
                    if (e2) {
                    }
                    e3 = gx4Var.e();
                    if (e3) {
                    }
                    if (!e2) {
                    }
                    gx4Var.k();
                    gx4Var.k();
                    if (gx4Var.e()) {
                    }
                    int i342 = i33;
                    i13 = i7;
                    f = f5;
                    i14 = i342;
                    i11 = i15;
                    i12 = i16;
                    i9 = i6;
                    i10 = i32;
                }
                return new pq7(i31, f3, f4, g3, i30, i29, f, i3, i9, z, e, i8, i5, i13, z2, i14, i11, i12, i10);
            }
            i4 = f2;
            i5 = g6;
            i6 = g2;
            i7 = 0;
        }
        z2 = false;
        gx4Var.g();
        gx4Var.k();
        int g82 = gx4Var.g() + 1;
        int g92 = gx4Var.g() + 1;
        e = gx4Var.e();
        int i252 = 2 - (e ? 1 : 0);
        int i262 = g92 * i252;
        if (!e) {
        }
        gx4Var.k();
        int i272 = g82 << 4;
        int i282 = i262 << 4;
        if (gx4Var.e()) {
        }
        int i292 = i282;
        int i302 = i272;
        int i312 = i4;
        if (i312 != 44) {
        }
        int i332 = -1;
        float f52 = 1.0f;
        if (gx4Var.e()) {
        }
        return new pq7(i312, f3, f4, g3, i302, i292, f, i3, i9, z, e, i8, i5, i13, z2, i14, i11, i12, i10);
    }

    public static void l(gx4 gx4Var) {
        int g = gx4Var.g() + 1;
        gx4Var.l(8);
        for (int i = 0; i < g; i++) {
            gx4Var.g();
            gx4Var.g();
            gx4Var.k();
        }
        gx4Var.l(20);
    }

    public static int m(int i, byte[] bArr) {
        int i2;
        synchronized (c) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                while (true) {
                    if (i3 >= i - 2) {
                        i3 = i;
                        break;
                    }
                    if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 3) {
                        break;
                    }
                    i3++;
                }
                if (i3 < i) {
                    int[] iArr = d;
                    if (iArr.length <= i4) {
                        iArr = Arrays.copyOf(iArr, iArr.length << 1);
                        d = iArr;
                    }
                    iArr[i4] = i3;
                    i3 += 3;
                    i4++;
                }
            }
            i2 = i - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = d[i7] - i6;
                System.arraycopy(bArr, i6, bArr, i5, i8);
                int i9 = i5 + i8;
                int i10 = i9 + 1;
                bArr[i9] = 0;
                i5 = i9 + 2;
                bArr[i10] = 0;
                i6 += i8 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i5, i2 - i5);
        }
        return i2;
    }
}
