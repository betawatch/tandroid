// default package

import android.os.Looper;
import android.util.Log;
import j$.util.Objects;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class h1e {
    public static ClassLoader a;
    public static Thread b;
    public static final byte[] c = {0, 0, 0, 1};
    public static final float[] d = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object e = new Object();
    public static int[] f = new int[10];

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static int b(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        nif.q(i3 >= 0);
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

    public static String c(ew4 ew4Var) {
        String str = ew4Var.t;
        String str2 = ew4Var.l;
        if (Objects.equals(str, "video/dolby-vision") && str2 != null) {
            if (str2.startsWith("dva1") || str2.startsWith("dvav")) {
                return "video/avc";
            }
            if (str2.startsWith("dvh1") || str2.startsWith("dvhe")) {
                return "video/hevc";
            }
        }
        return ew4Var.t;
    }

    public static boolean d(byte[] bArr, int i, ew4 ew4Var) {
        int i2;
        if (Objects.equals(ew4Var.t, "video/avc")) {
            byte b2 = bArr[4];
            if (((b2 & 96) >> 5) == 0 && ((i2 = b2 & 31) == 1 || i2 == 9 || i2 == 14)) {
                return false;
            }
        } else if (Objects.equals(ew4Var.t, "video/hevc")) {
            le0 f2 = f(new o15(bArr, 4, i + 4));
            int i3 = f2.a;
            if (i3 == 35) {
                return false;
            }
            if (i3 <= 14 && i3 % 2 == 0 && f2.c == ew4Var.M - 1) {
                return false;
            }
        }
        return true;
    }

    public static int e(ew4 ew4Var) {
        String c2 = c(ew4Var);
        if (Objects.equals(c2, "video/avc")) {
            return 1;
        }
        return (Objects.equals(c2, "video/hevc") || Objects.equals(c2, "video/vvc")) ? 2 : 0;
    }

    public static le0 f(o15 o15Var) {
        o15Var.m();
        return new le0(o15Var.h(6), o15Var.h(6), o15Var.h(3) - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static tw7 g(o15 o15Var, boolean z, int i, tw7 tw7Var) {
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
            int h = o15Var.h(2);
            z3 = o15Var.g();
            i5 = o15Var.h(5);
            i6 = 0;
            for (int i7 = 0; i7 < 32; i7++) {
                if (o15Var.g()) {
                    i6 |= 1 << i7;
                }
            }
            for (int i8 = 0; i8 < 6; i8++) {
                iArr2[i8] = o15Var.h(8);
            }
            i2 = h;
        } else {
            if (tw7Var == null) {
                iArr = iArr2;
                i2 = 0;
                i3 = 0;
                i4 = 0;
                z2 = false;
                int h2 = o15Var.h(8);
                int i9 = 0;
                for (int i10 = 0; i10 < i; i10++) {
                    if (o15Var.g()) {
                        i9 += 88;
                    }
                    if (o15Var.g()) {
                        i9 += 8;
                    }
                }
                o15Var.n(i9);
                if (i > 0) {
                    o15Var.n((8 - i) << 1);
                }
                return new tw7(i2, i3, i4, h2, z2, iArr);
            }
            int i11 = tw7Var.a;
            z3 = tw7Var.b;
            i5 = tw7Var.c;
            i6 = tw7Var.d;
            iArr2 = tw7Var.e;
            i2 = i11;
        }
        iArr = iArr2;
        z2 = z3;
        i3 = i5;
        i4 = i6;
        int h22 = o15Var.h(8);
        int i92 = 0;
        while (i10 < i) {
        }
        o15Var.n(i92);
        if (i > 0) {
        }
        return new tw7(i2, i3, i4, h22, z2, iArr);
    }

    public static z40 h(int i, int i2, byte[] bArr) {
        int i3 = i + 2;
        do {
            i2--;
            if (bArr[i2] != 0) {
                if (i2 <= i3) {
                    return null;
                }
                o15 o15Var = new o15(bArr, i3, i2 + 1);
                while (o15Var.d(16)) {
                    int h = o15Var.h(8);
                    int i4 = 0;
                    while (h == 255) {
                        i4 += v18.d4;
                        h = o15Var.h(8);
                    }
                    int i5 = i4 + h;
                    int h2 = o15Var.h(8);
                    int i6 = 0;
                    while (h2 == 255) {
                        i6 += v18.d4;
                        h2 = o15Var.h(8);
                    }
                    int i7 = i6 + h2;
                    if (i7 == 0 || !o15Var.d(i7)) {
                        return null;
                    }
                    if (i5 == 176) {
                        int i8 = o15Var.i();
                        boolean g = o15Var.g();
                        int i9 = g ? o15Var.i() : 0;
                        int i10 = o15Var.i();
                        int i11 = -1;
                        for (int i12 = 0; i12 <= i10; i12++) {
                            i11 = o15Var.i();
                            o15Var.i();
                            int h3 = o15Var.h(6);
                            if (h3 == 63) {
                                return null;
                            }
                            o15Var.h(h3 == 0 ? Math.max(0, i8 - 30) : Math.max(0, (h3 + i8) - 31));
                            if (g) {
                                int h4 = o15Var.h(6);
                                if (h4 == 63) {
                                    return null;
                                }
                                o15Var.h(h4 == 0 ? Math.max(0, i9 - 30) : Math.max(0, (h4 + i9) - 31));
                            }
                            if (o15Var.g()) {
                                o15Var.n(10);
                            }
                        }
                        return new z40(i11);
                    }
                    o15Var.n(i7 << 3);
                }
                return null;
            }
        } while (i2 > i3);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ww7 i(byte[] bArr, int i, int i2, zjd zjdVar) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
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
        uw7 uw7Var;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        lu4 lu4Var;
        le0 f2 = f(new o15(bArr, i, i2));
        o15 o15Var = new o15(bArr, i + 2, i2);
        int i25 = 4;
        o15Var.n(4);
        int h = o15Var.h(3);
        int i26 = f2.b;
        boolean z = i26 != 0 && h == 7;
        if (zjdVar != null) {
            uz5 uz5Var = (uz5) zjdVar.b;
            if (!uz5Var.isEmpty()) {
                i3 = ((sw7) uz5Var.get(Math.min(i26, uz5Var.size() - 1))).a;
                tw7 tw7Var = null;
                if (z) {
                    o15Var.m();
                    tw7Var = g(o15Var, true, h, null);
                } else if (zjdVar != null) {
                    uw7 uw7Var2 = (uw7) zjdVar.c;
                    int[] iArr = uw7Var2.b;
                    uz5 uz5Var2 = uw7Var2.a;
                    int i27 = iArr[i3];
                    if (uz5Var2.size() > i27) {
                        tw7Var = (tw7) uz5Var2.get(i27);
                    }
                }
                o15Var.i();
                if (z) {
                    i4 = o15Var.i();
                    if (i4 == 3) {
                        o15Var.m();
                    }
                    int i28 = o15Var.i();
                    int i29 = o15Var.i();
                    if (o15Var.g()) {
                        int i30 = o15Var.i();
                        int i31 = o15Var.i();
                        int i32 = o15Var.i();
                        int i33 = o15Var.i();
                        i6 = i28 - ((i30 + i31) * ((i4 == 1 || i4 == 2) ? 2 : 1));
                        i5 = i29 - ((i32 + i33) * (i4 == 1 ? 2 : 1));
                    } else {
                        i5 = i29;
                        i6 = i28;
                    }
                    i7 = i6;
                    i8 = o15Var.i();
                    i9 = i29;
                    i10 = i5;
                    i11 = o15Var.i();
                    i12 = i28;
                } else {
                    int h2 = o15Var.g() ? o15Var.h(8) : -1;
                    if (zjdVar != null && (lu4Var = (lu4) zjdVar.d) != null) {
                        uz5 uz5Var3 = (uz5) lu4Var.b;
                        if (h2 == -1) {
                            h2 = ((int[]) lu4Var.c)[i3];
                        }
                        if (h2 != -1 && uz5Var3.size() > h2) {
                            vw7 vw7Var = (vw7) uz5Var3.get(h2);
                            i4 = vw7Var.a;
                            i7 = vw7Var.d;
                            i10 = vw7Var.e;
                            i8 = vw7Var.b;
                            i11 = vw7Var.c;
                            i9 = i10;
                            i12 = i7;
                        }
                    }
                    i8 = 0;
                    i10 = 0;
                    i11 = 0;
                    i4 = 0;
                    i7 = 0;
                    i9 = 0;
                    i12 = 0;
                }
                int i34 = o15Var.i();
                if (z) {
                    i13 = -1;
                    for (int i35 = o15Var.g() ? 0 : h; i35 <= h; i35++) {
                        o15Var.i();
                        i13 = Math.max(o15Var.i(), i13);
                        o15Var.i();
                    }
                } else {
                    i13 = -1;
                }
                o15Var.i();
                o15Var.i();
                o15Var.i();
                o15Var.i();
                o15Var.i();
                o15Var.i();
                if (o15Var.g()) {
                    boolean g = z ? o15Var.g() : false;
                    int i36 = 6;
                    if (g) {
                        o15Var.n(6);
                    } else if (o15Var.g()) {
                        int i37 = 0;
                        while (i37 < i25) {
                            int i38 = 0;
                            while (i38 < i36) {
                                if (o15Var.g()) {
                                    int min = Math.min(64, 1 << ((i37 << 1) + 4));
                                    if (i37 > 1) {
                                        o15Var.j();
                                    }
                                    for (int i39 = 0; i39 < min; i39++) {
                                        o15Var.j();
                                    }
                                } else {
                                    o15Var.i();
                                }
                                i38 += i37 == 3 ? 3 : 1;
                                i36 = 6;
                            }
                            i37++;
                            i25 = 4;
                            i36 = 6;
                        }
                    }
                }
                o15Var.n(2);
                if (o15Var.g()) {
                    o15Var.n(8);
                    o15Var.i();
                    o15Var.i();
                    o15Var.m();
                }
                i14 = o15Var.i();
                i15 = 0;
                int[] iArr2 = new int[0];
                int[] iArr3 = new int[0];
                int i40 = i3;
                int i41 = -1;
                int i42 = -1;
                while (i15 < i14) {
                    if (i15 == 0 || !o15Var.g()) {
                        i20 = i14;
                        i21 = i15;
                        i22 = i13;
                        i23 = i8;
                        i24 = o15Var.i();
                        int i43 = o15Var.i();
                        int[] iArr4 = new int[i24];
                        int i44 = 0;
                        while (i44 < i24) {
                            iArr4[i44] = (i44 > 0 ? iArr4[i44 - 1] : 0) - (o15Var.i() + 1);
                            o15Var.m();
                            i44++;
                        }
                        int[] iArr5 = new int[i43];
                        int i45 = 0;
                        while (i45 < i43) {
                            iArr5[i45] = o15Var.i() + 1 + (i45 > 0 ? iArr5[i45 - 1] : 0);
                            o15Var.m();
                            i45++;
                        }
                        iArr2 = iArr4;
                        iArr3 = iArr5;
                        i41 = i43;
                    } else {
                        i20 = i14;
                        int i46 = i42 + i41;
                        int i47 = (1 - ((o15Var.g() ? 1 : 0) << 1)) * (o15Var.i() + 1);
                        i21 = i15;
                        int i48 = i46 + 1;
                        i22 = i13;
                        boolean[] zArr = new boolean[i48];
                        for (int i49 = 0; i49 <= i46; i49++) {
                            if (o15Var.g()) {
                                zArr[i49] = true;
                            } else {
                                zArr[i49] = o15Var.g();
                            }
                        }
                        int[] iArr6 = new int[i48];
                        int[] iArr7 = new int[i48];
                        int i50 = 0;
                        for (int i51 = i41 - 1; i51 >= 0; i51--) {
                            int i52 = iArr3[i51] + i47;
                            if (i52 < 0 && zArr[i42 + i51]) {
                                iArr6[i50] = i52;
                                i50++;
                            }
                        }
                        if (i47 < 0 && zArr[i46]) {
                            iArr6[i50] = i47;
                            i50++;
                        }
                        i24 = i50;
                        i23 = i8;
                        for (int i53 = 0; i53 < i42; i53++) {
                            int i54 = iArr2[i53] + i47;
                            if (i54 < 0 && zArr[i53]) {
                                iArr6[i24] = i54;
                                i24++;
                            }
                        }
                        int[] copyOf = Arrays.copyOf(iArr6, i24);
                        int i55 = 0;
                        for (int i56 = i42 - 1; i56 >= 0; i56--) {
                            int i57 = iArr2[i56] + i47;
                            if (i57 > 0 && zArr[i56]) {
                                iArr7[i55] = i57;
                                i55++;
                            }
                        }
                        if (i47 > 0 && zArr[i46]) {
                            iArr7[i55] = i47;
                            i55++;
                        }
                        int i58 = i55;
                        for (int i59 = 0; i59 < i41; i59++) {
                            int i60 = iArr3[i59] + i47;
                            if (i60 > 0 && zArr[i42 + i59]) {
                                iArr7[i58] = i60;
                                i58++;
                            }
                        }
                        iArr3 = Arrays.copyOf(iArr7, i58);
                        iArr2 = copyOf;
                        i41 = i58;
                    }
                    i42 = i24;
                    i15 = i21 + 1;
                    i14 = i20;
                    i13 = i22;
                    i8 = i23;
                }
                int i61 = i13;
                int i62 = i8;
                if (o15Var.g()) {
                    int i63 = o15Var.i();
                    for (int i64 = 0; i64 < i63; i64++) {
                        o15Var.n(i34 + 5);
                    }
                }
                o15Var.n(2);
                float f3 = 1.0f;
                if (o15Var.g()) {
                    i16 = -1;
                    b2 = -1;
                    i17 = -1;
                } else {
                    if (o15Var.g()) {
                        int h3 = o15Var.h(8);
                        if (h3 == 255) {
                            int h4 = o15Var.h(16);
                            int h5 = o15Var.h(16);
                            if (h4 != 0 && h5 != 0) {
                                f3 = h4 / h5;
                            }
                        } else if (h3 < 17) {
                            f3 = d[h3];
                        } else {
                            wz8.q(h3, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                        }
                    }
                    if (o15Var.g()) {
                        o15Var.m();
                    }
                    if (o15Var.g()) {
                        o15Var.n(3);
                        b3 = o15Var.g() ? (byte) 1 : (byte) 2;
                        if (o15Var.g()) {
                            int h6 = o15Var.h(8);
                            int h7 = o15Var.h(8);
                            o15Var.n(8);
                            i18 = rp2.i(h6);
                            i19 = rp2.j(h7);
                        } else {
                            i18 = -1;
                            i19 = -1;
                        }
                    } else {
                        if (zjdVar != null && (uw7Var = (uw7) zjdVar.e) != null) {
                            uz5 uz5Var4 = uw7Var.a;
                            int i65 = uw7Var.b[i40];
                            if (uz5Var4.size() > i65) {
                                xw7 xw7Var = (xw7) uz5Var4.get(i65);
                                int i66 = xw7Var.a;
                                byte b4 = xw7Var.b;
                                i19 = xw7Var.c;
                                i18 = i66;
                                b3 = b4;
                            }
                        }
                        i18 = -1;
                        i19 = -1;
                        b3 = -1;
                    }
                    if (o15Var.g()) {
                        o15Var.i();
                        o15Var.i();
                    }
                    o15Var.m();
                    if (o15Var.g()) {
                        i10 <<= 1;
                    }
                    i16 = i18;
                    i17 = i19;
                    b2 = b3;
                }
                return new ww7(h, tw7Var, i4, i62, i11, i7, i10, i12, i9, f3, i61, i16, b2, i17);
            }
        }
        i3 = 0;
        tw7 tw7Var2 = null;
        if (z) {
        }
        o15Var.i();
        if (z) {
        }
        int i342 = o15Var.i();
        if (z) {
        }
        o15Var.i();
        o15Var.i();
        o15Var.i();
        o15Var.i();
        o15Var.i();
        o15Var.i();
        if (o15Var.g()) {
        }
        o15Var.n(2);
        if (o15Var.g()) {
        }
        i14 = o15Var.i();
        i15 = 0;
        int[] iArr22 = new int[0];
        int[] iArr32 = new int[0];
        int i402 = i3;
        int i412 = -1;
        int i422 = -1;
        while (i15 < i14) {
        }
        int i612 = i13;
        int i622 = i8;
        if (o15Var.g()) {
        }
        o15Var.n(2);
        float f32 = 1.0f;
        if (o15Var.g()) {
        }
        return new ww7(h, tw7Var2, i4, i622, i11, i7, i10, i12, i9, f32, i612, i16, b2, i17);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zjd j(int i, int i2, byte[] bArr) {
        int[] iArr;
        int[] iArr2;
        uw7 uw7Var;
        int i3;
        int i4;
        int i5;
        hp9 hp9Var;
        boolean[][] zArr;
        boolean[][] zArr2;
        int[] iArr3;
        int[] iArr4;
        int i6;
        int i7;
        boolean g;
        int i8;
        int i9;
        int i10;
        boolean g2;
        int i11;
        int i12;
        boolean z;
        boolean z2;
        o15 o15Var = new o15(bArr, i, i2);
        f(o15Var);
        o15Var.n(4);
        boolean g3 = o15Var.g();
        boolean g4 = o15Var.g();
        int h = o15Var.h(6);
        int i13 = h + 1;
        int h2 = o15Var.h(3);
        o15Var.n(17);
        tw7 g5 = g(o15Var, true, h2, null);
        for (int i14 = o15Var.g() ? 0 : h2; i14 <= h2; i14++) {
            o15Var.i();
            o15Var.i();
            o15Var.i();
        }
        int h3 = o15Var.h(6);
        int i15 = o15Var.i() + 1;
        int i16 = 6;
        uw7 uw7Var2 = new uw7(uz5.u(g5), new int[1], (byte) 0);
        boolean z3 = i13 >= 2 && i15 >= 2;
        boolean z4 = g3 && g4;
        int i17 = h3 + 1;
        boolean z5 = i17 >= i13;
        if (!z3 || !z4 || !z5) {
            return new zjd(null, uw7Var2, null, null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) cls, i15, i17);
        int i18 = 1;
        int[] iArr6 = new int[i15];
        int[] iArr7 = new int[i15];
        iArr5[0][0] = 0;
        iArr6[0] = 1;
        iArr7[0] = 0;
        for (int i19 = 1; i19 < i15; i19++) {
            int i20 = 0;
            for (int i21 = 0; i21 <= h3; i21++) {
                if (o15Var.g()) {
                    iArr5[i19][i20] = i21;
                    iArr7[i19] = i21;
                    i20++;
                }
                iArr6[i19] = i20;
            }
        }
        if (o15Var.g()) {
            o15Var.n(64);
            if (o15Var.g()) {
                o15Var.i();
            }
            int i22 = o15Var.i();
            int i23 = 0;
            while (i23 < i22) {
                o15Var.i();
                if (i23 == 0 || o15Var.g()) {
                    boolean g6 = o15Var.g();
                    boolean g7 = o15Var.g();
                    z2 = g6;
                    z = g7;
                    if (g6 || g7) {
                        g = o15Var.g();
                        if (g) {
                            o15Var.n(19);
                        }
                        o15Var.n(8);
                        if (g) {
                            o15Var.n(4);
                        }
                        o15Var.n(15);
                        i9 = g6;
                        i8 = g7;
                        i10 = 0;
                        while (i10 <= h2) {
                            boolean g8 = o15Var.g();
                            if (!g8) {
                                g8 = o15Var.g();
                            }
                            if (g8) {
                                o15Var.i();
                                g2 = false;
                            } else {
                                g2 = o15Var.g();
                            }
                            if (g2) {
                                i11 = i23;
                                i12 = 0;
                            } else {
                                i11 = i23;
                                i12 = o15Var.i();
                            }
                            int[][] iArr8 = iArr5;
                            int i24 = i9 + i8;
                            int[] iArr9 = iArr7;
                            int i25 = 0;
                            while (i25 < i24) {
                                int i26 = i24;
                                for (int i27 = 0; i27 <= i12; i27++) {
                                    o15Var.i();
                                    o15Var.i();
                                    if (g) {
                                        o15Var.i();
                                        o15Var.i();
                                    }
                                    o15Var.m();
                                }
                                i25++;
                                i24 = i26;
                            }
                            i10++;
                            i23 = i11;
                            iArr5 = iArr8;
                            iArr7 = iArr9;
                        }
                        i23++;
                    }
                } else {
                    z2 = false;
                    z = false;
                }
                g = false;
                i9 = z2;
                i8 = z;
                i10 = 0;
                while (i10 <= h2) {
                }
                i23++;
            }
        }
        int[][] iArr10 = iArr5;
        int[] iArr11 = iArr7;
        if (!o15Var.g()) {
            return new zjd(null, uw7Var2, null, null);
        }
        int i28 = o15Var.d;
        if (i28 > 0) {
            o15Var.n(8 - i28);
        }
        tw7 g9 = g(o15Var, false, h2, g5);
        boolean g10 = o15Var.g();
        boolean[] zArr3 = new boolean[16];
        int i29 = 0;
        for (int i30 = 0; i30 < 16; i30++) {
            boolean g11 = o15Var.g();
            zArr3[i30] = g11;
            if (g11) {
                i29++;
            }
        }
        if (i29 == 0 || !zArr3[1]) {
            return new zjd(null, uw7Var2, null, null);
        }
        int[] iArr12 = new int[i29];
        for (int i31 = 0; i31 < i29 - (g10 ? 1 : 0); i31++) {
            iArr12[i31] = o15Var.h(3);
        }
        int[] iArr13 = new int[i29 + 1];
        if (g10) {
            int i32 = 1;
            while (true) {
                iArr = iArr13;
                if (i32 >= i29) {
                    break;
                }
                for (int i33 = 0; i33 < i32; i33++) {
                    iArr[i32] = iArr12[i33] + 1 + iArr[i32];
                }
                i32++;
                iArr13 = iArr;
            }
            iArr[i29] = 6;
        } else {
            iArr = iArr13;
        }
        int[][] iArr14 = (int[][]) Array.newInstance((Class<?>) cls, i13, i29);
        int[] iArr15 = new int[i13];
        iArr15[0] = 0;
        boolean g12 = o15Var.g();
        int i34 = 1;
        while (i34 < i13) {
            int i35 = i34;
            if (g12) {
                iArr15[i35] = o15Var.h(i16);
            } else {
                iArr15[i35] = i35;
            }
            int i36 = 0;
            if (g10) {
                while (i36 < i29) {
                    iArr14[i35][i36] = (iArr15[i35] & ((1 << iArr[r31]) - 1)) >> iArr[i36];
                    i36++;
                }
            } else {
                while (i36 < i29) {
                    int i37 = i36;
                    iArr14[i35][i37] = o15Var.h(iArr12[i36] + 1);
                    i36 = i37 + 1;
                }
            }
            i34 = i35 + 1;
            i16 = 6;
        }
        int[] iArr16 = new int[i17];
        int i38 = 1;
        int i39 = 0;
        while (i39 < i13) {
            iArr16[iArr15[i39]] = -1;
            int[] iArr17 = iArr16;
            int i40 = 0;
            int i41 = 0;
            while (i40 < 16) {
                if (zArr3[i40]) {
                    if (i40 == i18) {
                        iArr17[iArr15[i39]] = iArr14[i39][i41];
                    }
                    i41++;
                }
                i40++;
                i18 = 1;
            }
            if (i39 > 0) {
                while (true) {
                    if (i7 >= i39) {
                        i38++;
                        break;
                    }
                    i7 = iArr17[iArr15[i39]] != iArr17[iArr15[i7]] ? i7 + 1 : 0;
                }
            }
            i39++;
            iArr16 = iArr17;
            i18 = 1;
        }
        int[] iArr18 = iArr16;
        int h4 = o15Var.h(4);
        if (i38 < 2 || h4 == 0) {
            return new zjd(null, uw7Var2, null, null);
        }
        int[] iArr19 = new int[i38];
        for (int i42 = 0; i42 < i38; i42++) {
            iArr19[i42] = o15Var.h(h4);
        }
        int[] iArr20 = new int[i17];
        for (int i43 = 0; i43 < i13; i43++) {
            iArr20[Math.min(iArr15[i43], h3)] = i43;
        }
        sz5 p = uz5.p();
        int i44 = 0;
        while (i44 <= h3) {
            int[] iArr21 = iArr20;
            int i45 = i38;
            int min = Math.min(iArr18[i44], i45 - 1);
            p.c(new sw7(iArr21[i44], min >= 0 ? iArr19[min] : -1));
            i44++;
            iArr20 = iArr21;
            iArr15 = iArr15;
            i38 = i45;
        }
        int[] iArr22 = iArr15;
        hp9 g13 = p.g();
        if (((sw7) g13.get(0)).b == -1) {
            return new zjd(null, uw7Var2, null, null);
        }
        int i46 = 1;
        while (true) {
            if (i46 > h3) {
                i46 = -1;
                break;
            }
            if (((sw7) g13.get(i46)).b != -1) {
                break;
            }
            i46++;
        }
        if (i46 == -1) {
            return new zjd(null, uw7Var2, null, null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i13, i13);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls2, i13, i13);
        for (int i47 = 1; i47 < i13; i47++) {
            for (int i48 = 0; i48 < i47; i48++) {
                boolean[] zArr6 = zArr4[i47];
                boolean[] zArr7 = zArr5[i47];
                boolean g14 = o15Var.g();
                zArr7[i48] = g14;
                zArr6[i48] = g14;
            }
        }
        for (int i49 = 1; i49 < i13; i49++) {
            int i50 = 0;
            while (i50 < h) {
                boolean[][] zArr8 = zArr4;
                int i51 = 0;
                while (true) {
                    if (i51 < i49) {
                        boolean[] zArr9 = zArr5[i49];
                        if (zArr9[i51] && zArr5[i51][i50]) {
                            zArr9[i50] = true;
                            break;
                        }
                        i51++;
                    }
                }
                i50++;
                zArr4 = zArr8;
            }
        }
        boolean[][] zArr10 = zArr4;
        int[] iArr23 = new int[i17];
        for (int i52 = 0; i52 < i13; i52++) {
            int i53 = 0;
            for (int i54 = 0; i54 < i52; i54++) {
                i53 += zArr10[i52][i54] ? 1 : 0;
            }
            iArr23[iArr22[i52]] = i53;
        }
        int i55 = 0;
        for (int i56 = 0; i56 < i13; i56++) {
            if (iArr23[iArr22[i56]] == 0) {
                i55++;
            }
        }
        if (i55 > 1) {
            return new zjd(null, uw7Var2, null, null);
        }
        int[] iArr24 = new int[i13];
        int[] iArr25 = new int[i15];
        if (o15Var.g()) {
            iArr2 = iArr23;
            int i57 = 0;
            while (i57 < i13) {
                int i58 = i57;
                iArr24[i58] = o15Var.h(3);
                i57 = i58 + 1;
            }
        } else {
            iArr2 = iArr23;
            Arrays.fill(iArr24, 0, i13, h2);
        }
        int i59 = 0;
        while (i59 < i15) {
            int i60 = i59;
            boolean[][] zArr11 = zArr5;
            int[] iArr26 = iArr24;
            int i61 = 0;
            for (int i62 = 0; i62 < iArr6[i60]; i62++) {
                i61 = Math.max(i61, iArr26[((sw7) g13.get(iArr10[i60][i62])).a]);
            }
            iArr25[i60] = i61 + 1;
            i59 = i60 + 1;
            zArr5 = zArr11;
            iArr24 = iArr26;
        }
        boolean[][] zArr12 = zArr5;
        if (o15Var.g()) {
            int i63 = 0;
            while (i63 < h) {
                int i64 = i63 + 1;
                int i65 = i64;
                while (i65 < i13) {
                    if (zArr10[i65][i63]) {
                        i6 = h;
                        o15Var.n(3);
                    } else {
                        i6 = h;
                    }
                    i65++;
                    h = i6;
                }
                i63 = i64;
            }
        }
        o15Var.m();
        int i66 = o15Var.i() + 1;
        sz5 p2 = uz5.p();
        p2.c(g5);
        if (i66 > 1) {
            p2.c(g9);
            for (int i67 = 2; i67 < i66; i67++) {
                g9 = g(o15Var, o15Var.g(), h2, g9);
                p2.c(g9);
            }
        }
        hp9 g15 = p2.g();
        int i68 = o15Var.i() + i15;
        if (i68 > i15) {
            return new zjd(null, uw7Var2, null, null);
        }
        int h5 = o15Var.h(2);
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) cls2, i68, i17);
        int[] iArr27 = new int[i68];
        int i69 = 0;
        int[] iArr28 = new int[i68];
        int i70 = 0;
        while (i70 < i15) {
            iArr27[i70] = i69;
            iArr28[i70] = iArr11[i70];
            int i71 = i70;
            if (h5 == 0) {
                zArr2 = zArr13;
                iArr3 = iArr27;
                iArr4 = iArr25;
                Arrays.fill(zArr13[i71], i69, iArr6[i71], true);
                iArr3[i71] = iArr6[i71];
            } else {
                zArr2 = zArr13;
                iArr3 = iArr27;
                iArr4 = iArr25;
                if (h5 == 1) {
                    int i72 = iArr11[i71];
                    for (int i73 = 0; i73 < iArr6[i71]; i73++) {
                        zArr2[i71][i73] = iArr10[i71][i73] == i72;
                    }
                    iArr3[i71] = 1;
                } else {
                    i69 = 0;
                    zArr2[0][0] = true;
                    iArr3[0] = 1;
                    i70 = i71 + 1;
                    zArr13 = zArr2;
                    iArr27 = iArr3;
                    iArr25 = iArr4;
                }
            }
            i69 = 0;
            i70 = i71 + 1;
            zArr13 = zArr2;
            iArr27 = iArr3;
            iArr25 = iArr4;
        }
        boolean[][] zArr14 = zArr13;
        int[] iArr29 = iArr27;
        int[] iArr30 = iArr25;
        int[] iArr31 = new int[i17];
        int i74 = 2;
        int[] iArr32 = new int[2];
        iArr32[1] = i17;
        iArr32[i69] = i68;
        boolean[][] zArr15 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr32);
        int i75 = 1;
        int i76 = 0;
        while (i75 < i68) {
            if (h5 == i74) {
                for (int i77 = 0; i77 < iArr6[i75]; i77++) {
                    zArr14[i75][i77] = o15Var.g();
                    int i78 = iArr29[i75];
                    boolean z6 = zArr14[i75][i77];
                    iArr29[i75] = i78 + (z6 ? 1 : 0);
                    if (z6) {
                        iArr28[i75] = iArr10[i75][i77];
                    }
                }
            }
            if (i76 == 0 && iArr10[i75][0] == 0 && zArr14[i75][0]) {
                for (int i79 = 1; i79 < iArr6[i75]; i79++) {
                    if (iArr10[i75][i79] == i46 && zArr14[i75][i46]) {
                        i76 = i75;
                    }
                }
            }
            int i80 = 0;
            while (i80 < iArr6[i75]) {
                if (i66 > 1) {
                    zArr15[i75][i80] = zArr14[i75][i80];
                    hp9Var = g15;
                    zArr = zArr15;
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    int c2 = p5f.c(i66);
                    if (!zArr[i75][i80]) {
                        int i81 = ((sw7) g13.get(iArr10[i75][i80])).a;
                        int i82 = 0;
                        while (true) {
                            if (i82 >= i80) {
                                break;
                            }
                            int i83 = i82;
                            if (zArr12[i81][((sw7) g13.get(iArr10[i75][i83])).a]) {
                                zArr[i75][i80] = true;
                                break;
                            }
                            i82 = i83 + 1;
                        }
                    }
                    if (zArr[i75][i80]) {
                        if (i76 <= 0 || i75 != i76) {
                            o15Var.n(c2);
                        } else {
                            iArr31[i80] = o15Var.h(c2);
                        }
                    }
                } else {
                    hp9Var = g15;
                    zArr = zArr15;
                }
                i80++;
                g15 = hp9Var;
                zArr15 = zArr;
            }
            hp9 hp9Var2 = g15;
            boolean[][] zArr16 = zArr15;
            if (iArr29[i75] == 1 && iArr2[iArr28[i75]] > 0) {
                o15Var.m();
            }
            i75++;
            g15 = hp9Var2;
            zArr15 = zArr16;
            i74 = 2;
        }
        hp9 hp9Var3 = g15;
        boolean[][] zArr17 = zArr15;
        if (i76 == 0) {
            return new zjd(null, uw7Var2, null, null);
        }
        int i84 = o15Var.i();
        int i85 = i84 + 1;
        sje.b(i85, "expectedSize");
        sje.b(i85, "initialCapacity");
        int[] iArr33 = new int[i13];
        Object[] objArr = new Object[i85];
        int i86 = 0;
        int i87 = 0;
        boolean z7 = false;
        while (i86 < i85) {
            int i88 = i86;
            int h6 = o15Var.h(16);
            int h7 = o15Var.h(16);
            boolean z8 = z7;
            if (o15Var.g()) {
                i3 = o15Var.h(2);
                if (i3 == 3) {
                    o15Var.m();
                }
                i4 = o15Var.h(4);
                i5 = o15Var.h(4);
            } else {
                i3 = 0;
                i4 = 0;
                i5 = 0;
            }
            if (o15Var.g()) {
                int i89 = o15Var.i();
                int i90 = o15Var.i();
                int i91 = o15Var.i();
                int i92 = o15Var.i();
                h6 -= (i89 + i90) * ((i3 == 1 || i3 == 2) ? 2 : 1);
                h7 -= (i91 + i92) * (i3 == 1 ? 2 : 1);
            }
            vw7 vw7Var = new vw7(i3, i4, i5, h6, h7);
            int b2 = oz5.b(objArr.length, i87 + 1);
            if (b2 > objArr.length || z8) {
                objArr = Arrays.copyOf(objArr, b2);
                z7 = false;
            } else {
                z7 = z8;
            }
            objArr[i87] = vw7Var;
            i87++;
            i86 = i88 + 1;
        }
        if (i85 <= 1 || !o15Var.g()) {
            for (int i93 = 1; i93 < i13; i93++) {
                iArr33[i93] = Math.min(i93, i84);
            }
        } else {
            RoundingMode roundingMode2 = RoundingMode.CEILING;
            int c3 = p5f.c(i85);
            for (int i94 = 1; i94 < i13; i94++) {
                iArr33[i94] = o15Var.h(c3);
            }
        }
        lu4 lu4Var = new lu4(uz5.o(i87, objArr), iArr33);
        o15Var.n(2);
        for (int i95 = 1; i95 < i13; i95++) {
            if (iArr2[iArr22[i95]] == 0) {
                o15Var.m();
            }
        }
        for (int i96 = 1; i96 < i68; i96++) {
            boolean g16 = o15Var.g();
            int i97 = 0;
            while (i97 < iArr30[i96]) {
                if ((i97 <= 0 || !g16) ? i97 == 0 : o15Var.g()) {
                    for (int i98 = 0; i98 < iArr6[i96]; i98++) {
                        if (zArr17[i96][i98]) {
                            o15Var.i();
                        }
                    }
                    o15Var.i();
                    o15Var.i();
                }
                i97++;
            }
        }
        int i99 = o15Var.i() + 2;
        if (o15Var.g()) {
            o15Var.n(i99);
        } else {
            for (int i100 = 1; i100 < i13; i100++) {
                for (int i101 = 0; i101 < i100; i101++) {
                    if (zArr10[i100][i101]) {
                        o15Var.n(i99);
                    }
                }
            }
        }
        int i102 = o15Var.i();
        for (int i103 = 1; i103 <= i102; i103++) {
            o15Var.n(8);
        }
        if (o15Var.g()) {
            int i104 = o15Var.d;
            if (i104 > 0) {
                o15Var.n(8 - i104);
            }
            if (!o15Var.g() ? o15Var.g() : true) {
                o15Var.m();
            }
            boolean g17 = o15Var.g();
            boolean g18 = o15Var.g();
            if (g17 || g18) {
                for (int i105 = 0; i105 < i15; i105++) {
                    for (int i106 = 0; i106 < iArr30[i105]; i106++) {
                        boolean g19 = g17 ? o15Var.g() : false;
                        boolean g20 = g18 ? o15Var.g() : false;
                        if (g19) {
                            o15Var.n(32);
                        }
                        if (g20) {
                            o15Var.n(18);
                        }
                    }
                }
            }
            boolean g21 = o15Var.g();
            int h8 = g21 ? o15Var.h(4) + 1 : i13;
            sje.b(h8, "expectedSize");
            sje.b(h8, "initialCapacity");
            int[] iArr34 = new int[i13];
            Object[] objArr2 = new Object[h8];
            int i107 = 0;
            int i108 = 0;
            boolean z9 = false;
            while (i107 < h8) {
                o15Var.n(3);
                int i109 = o15Var.g() ? 1 : 2;
                int i110 = rp2.i(o15Var.h(8));
                boolean z10 = g21;
                int j = rp2.j(o15Var.h(8));
                o15Var.n(8);
                xw7 xw7Var = new xw7(i110, i109, j);
                int b3 = oz5.b(objArr2.length, i108 + 1);
                if (b3 > objArr2.length || z9) {
                    objArr2 = Arrays.copyOf(objArr2, b3);
                    z9 = false;
                }
                objArr2[i108] = xw7Var;
                i107++;
                i108++;
                g21 = z10;
            }
            if (g21 && h8 > 1) {
                for (int i111 = 0; i111 < i13; i111++) {
                    iArr34[i111] = o15Var.h(4);
                }
            }
            uw7Var = new uw7(uz5.o(i108, objArr2), iArr34, (byte) 1);
        } else {
            uw7Var = null;
        }
        return new zjd(g13, new uw7(hp9Var3, iArr31, (byte) 0), lu4Var, uw7Var);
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
    public static zw7 k(int i, int i2, byte[] bArr) {
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z2;
        boolean g;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f2;
        int i16;
        int i17;
        int i18;
        boolean g2;
        boolean g3;
        int i19;
        o15 o15Var = new o15(bArr, i + 1, i2);
        int h = o15Var.h(8);
        int h2 = o15Var.h(8);
        int h3 = o15Var.h(8);
        int i20 = o15Var.i();
        if (h == 100 || h == 110 || h == 122 || h == 244 || h == 44 || h == 83 || h == 86 || h == 118 || h == 128 || h == 138) {
            i3 = o15Var.i();
            boolean g4 = i3 == 3 ? o15Var.g() : false;
            int i21 = o15Var.i();
            i4 = o15Var.i();
            o15Var.m();
            if (o15Var.g()) {
                int i22 = i3 != 3 ? 8 : 12;
                int i23 = 0;
                while (i23 < i22) {
                    if (o15Var.g()) {
                        int i24 = i23 < 6 ? 16 : 64;
                        int i25 = 8;
                        int i26 = 8;
                        for (int i27 = 0; i27 < i24; i27++) {
                            if (i25 != 0) {
                                i25 = ((o15Var.j() + i26) + 256) % 256;
                            }
                            if (i25 != 0) {
                                i26 = i25;
                            }
                        }
                    }
                    i23++;
                }
            }
            z = g4;
            i5 = i21;
        } else {
            i3 = 1;
            i5 = 0;
            z = false;
            i4 = 0;
        }
        int i28 = o15Var.i() + 4;
        int i29 = o15Var.i();
        if (i29 == 0) {
            i9 = o15Var.i() + 4;
            i6 = h;
            i7 = i29;
            i8 = i4;
        } else {
            if (i29 == 1) {
                boolean g5 = o15Var.g();
                o15Var.j();
                o15Var.j();
                i6 = h;
                long i30 = o15Var.i();
                i7 = i29;
                for (int i31 = 0; i31 < i30; i31++) {
                    o15Var.i();
                }
                i8 = i4;
                z2 = g5;
                i9 = 0;
                o15Var.i();
                o15Var.m();
                int i32 = o15Var.i() + 1;
                int i33 = o15Var.i() + 1;
                g = o15Var.g();
                int i34 = 2 - (g ? 1 : 0);
                int i35 = i33 * i34;
                if (!g) {
                    o15Var.m();
                }
                o15Var.m();
                int i36 = i32 << 4;
                int i37 = i35 << 4;
                if (o15Var.g()) {
                    int i38 = o15Var.i();
                    int i39 = o15Var.i();
                    int i40 = o15Var.i();
                    int i41 = o15Var.i();
                    if (i3 == 0) {
                        i19 = 1;
                    } else {
                        i19 = i3 == 3 ? 1 : 2;
                        i34 *= i3 == 1 ? 2 : 1;
                    }
                    i36 -= (i38 + i39) * i19;
                    i37 -= (i40 + i41) * i34;
                }
                int i42 = i37;
                int i43 = i36;
                int i44 = i6;
                int i45 = ((i44 != 44 || i44 == 86 || i44 == 100 || i44 == 110 || i44 == 122 || i44 == 244) && (h2 & 16) != 0) ? 0 : 16;
                int i46 = -1;
                float f3 = 1.0f;
                if (o15Var.g()) {
                    i10 = i28;
                    i11 = i8;
                    i12 = i45;
                    i13 = -1;
                    i14 = -1;
                    i15 = i9;
                    f2 = 1.0f;
                    i16 = -1;
                } else {
                    if (o15Var.g()) {
                        int h4 = o15Var.h(8);
                        if (h4 == 255) {
                            int h5 = o15Var.h(16);
                            int h6 = o15Var.h(16);
                            if (h5 != 0 && h6 != 0) {
                                f3 = h5 / h6;
                            }
                        } else if (h4 < 17) {
                            f3 = d[h4];
                        } else {
                            i10 = i28;
                            wz8.q(h4, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                            if (o15Var.g()) {
                                o15Var.m();
                            }
                            if (o15Var.g()) {
                                i17 = -1;
                                i18 = -1;
                            } else {
                                o15Var.n(3);
                                i17 = o15Var.g() ? 1 : 2;
                                if (o15Var.g()) {
                                    int h7 = o15Var.h(8);
                                    int h8 = o15Var.h(8);
                                    o15Var.n(8);
                                    i46 = rp2.i(h7);
                                    i18 = rp2.j(h8);
                                } else {
                                    i18 = -1;
                                }
                            }
                            if (o15Var.g()) {
                                o15Var.i();
                                o15Var.i();
                            }
                            if (o15Var.g()) {
                                o15Var.n(65);
                            }
                            g2 = o15Var.g();
                            if (g2) {
                                l(o15Var);
                            }
                            g3 = o15Var.g();
                            if (g3) {
                                l(o15Var);
                            }
                            if (!g2 || g3) {
                                o15Var.m();
                            }
                            o15Var.m();
                            if (o15Var.g()) {
                                o15Var.m();
                                o15Var.i();
                                o15Var.i();
                                o15Var.i();
                                o15Var.i();
                                i45 = o15Var.i();
                                o15Var.i();
                            }
                            int i47 = i46;
                            i15 = i9;
                            f2 = f3;
                            i16 = i47;
                            i13 = i17;
                            i14 = i18;
                            i11 = i8;
                            i12 = i45;
                        }
                    }
                    i10 = i28;
                    if (o15Var.g()) {
                    }
                    if (o15Var.g()) {
                    }
                    if (o15Var.g()) {
                    }
                    if (o15Var.g()) {
                    }
                    g2 = o15Var.g();
                    if (g2) {
                    }
                    g3 = o15Var.g();
                    if (g3) {
                    }
                    if (!g2) {
                    }
                    o15Var.m();
                    o15Var.m();
                    if (o15Var.g()) {
                    }
                    int i472 = i46;
                    i15 = i9;
                    f2 = f3;
                    i16 = i472;
                    i13 = i17;
                    i14 = i18;
                    i11 = i8;
                    i12 = i45;
                }
                return new zw7(i44, h2, h3, i20, i43, i42, f2, i5, i11, z, g, i10, i7, i15, z2, i16, i13, i14, i12);
            }
            i6 = h;
            i7 = i29;
            i8 = i4;
            i9 = 0;
        }
        z2 = false;
        o15Var.i();
        o15Var.m();
        int i322 = o15Var.i() + 1;
        int i332 = o15Var.i() + 1;
        g = o15Var.g();
        int i342 = 2 - (g ? 1 : 0);
        int i352 = i332 * i342;
        if (!g) {
        }
        o15Var.m();
        int i362 = i322 << 4;
        int i372 = i352 << 4;
        if (o15Var.g()) {
        }
        int i422 = i372;
        int i432 = i362;
        int i442 = i6;
        if (i442 != 44) {
        }
        int i462 = -1;
        float f32 = 1.0f;
        if (o15Var.g()) {
        }
        return new zw7(i442, h2, h3, i20, i432, i422, f2, i5, i11, z, g, i10, i7, i15, z2, i16, i13, i14, i12);
    }

    public static void l(o15 o15Var) {
        int i = o15Var.i() + 1;
        o15Var.n(8);
        for (int i2 = 0; i2 < i; i2++) {
            o15Var.i();
            o15Var.i();
            o15Var.m();
        }
        o15Var.n(20);
    }

    public static int m(int i, byte[] bArr) {
        int i2;
        synchronized (e) {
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
                    int[] iArr = f;
                    if (iArr.length <= i4) {
                        iArr = Arrays.copyOf(iArr, iArr.length << 1);
                        f = iArr;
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
                int i8 = f[i7] - i6;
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

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00aa, code lost:
    
        if (r2 == null) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized ClassLoader n() {
        ClassLoader classLoader;
        SecurityException e2;
        Thread thread;
        ThreadGroup threadGroup;
        synchronized (h1e.class) {
            classLoader = a;
            if (classLoader == null) {
                Thread thread2 = b;
                ClassLoader classLoader2 = null;
                if (thread2 == null) {
                    ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                    if (threadGroup2 == null) {
                        thread2 = null;
                    } else {
                        synchronized (Void.class) {
                            try {
                                try {
                                    int activeGroupCount = threadGroup2.activeGroupCount();
                                    ThreadGroup[] threadGroupArr = new ThreadGroup[activeGroupCount];
                                    threadGroup2.enumerate(threadGroupArr);
                                    int i = 0;
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 >= activeGroupCount) {
                                            threadGroup = null;
                                            break;
                                        }
                                        threadGroup = threadGroupArr[i2];
                                        if ("dynamiteLoader".equals(threadGroup.getName())) {
                                            break;
                                        }
                                        i2++;
                                    }
                                    if (threadGroup == null) {
                                        threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                    }
                                    int activeCount = threadGroup.activeCount();
                                    Thread[] threadArr = new Thread[activeCount];
                                    threadGroup.enumerate(threadArr);
                                    while (true) {
                                        if (i >= activeCount) {
                                            thread = null;
                                            break;
                                        }
                                        thread = threadArr[i];
                                        if ("GmsDynamite".equals(thread.getName())) {
                                            break;
                                        }
                                        i++;
                                    }
                                    if (thread == null) {
                                        try {
                                            yud yudVar = new yud(threadGroup, "GmsDynamite");
                                            try {
                                                yudVar.setContextClassLoader(null);
                                                yudVar.start();
                                                thread = yudVar;
                                            } catch (SecurityException e3) {
                                                e2 = e3;
                                                thread = yudVar;
                                                String message = e2.getMessage();
                                                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 39);
                                                sb.append("Failed to enumerate thread/threadgroup ");
                                                sb.append(message);
                                                Log.w("DynamiteLoaderV2CL", sb.toString());
                                                thread2 = thread;
                                                b = thread2;
                                            }
                                        } catch (SecurityException e4) {
                                            e2 = e4;
                                        }
                                    }
                                } catch (SecurityException e5) {
                                    e2 = e5;
                                    thread = null;
                                }
                            } finally {
                            }
                        }
                        thread2 = thread;
                    }
                    b = thread2;
                }
                synchronized (thread2) {
                    try {
                        classLoader2 = b.getContextClassLoader();
                    } catch (SecurityException e6) {
                        String message2 = e6.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message2).length() + 41);
                        sb2.append("Failed to get thread context classloader ");
                        sb2.append(message2);
                        Log.w("DynamiteLoaderV2CL", sb2.toString());
                    }
                }
                classLoader = classLoader2;
                a = classLoader;
            }
        }
        return classLoader;
    }
}
