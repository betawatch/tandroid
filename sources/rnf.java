// default package

import j$.util.Objects;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class rnf {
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
        i4h.q(i3 >= 0);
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

    public static String c(cx4 cx4Var) {
        String str = cx4Var.t;
        String str2 = cx4Var.l;
        if (Objects.equals(str, "video/dolby-vision") && str2 != null) {
            if (str2.startsWith("dva1") || str2.startsWith("dvav")) {
                return "video/avc";
            }
            if (str2.startsWith("dvh1") || str2.startsWith("dvhe")) {
                return "video/hevc";
            }
        }
        return cx4Var.t;
    }

    public static boolean d(byte[] bArr, int i, cx4 cx4Var) {
        int i2;
        if (Objects.equals(cx4Var.t, "video/avc")) {
            byte b2 = bArr[4];
            if (((b2 & 96) >> 5) == 0 && ((i2 = b2 & 31) == 1 || i2 == 9 || i2 == 14)) {
                return false;
            }
        } else if (Objects.equals(cx4Var.t, "video/hevc")) {
            jf0 f = f(new m25(bArr, 4, i + 4));
            int i3 = f.a;
            if (i3 == 35) {
                return false;
            }
            if (i3 <= 14 && i3 % 2 == 0 && f.c == cx4Var.M - 1) {
                return false;
            }
        }
        return true;
    }

    public static int e(cx4 cx4Var) {
        String c2 = c(cx4Var);
        if (Objects.equals(c2, "video/avc")) {
            return 1;
        }
        return (Objects.equals(c2, "video/hevc") || Objects.equals(c2, "video/vvc")) ? 2 : 0;
    }

    public static jf0 f(m25 m25Var) {
        m25Var.m();
        return new jf0(m25Var.h(6), m25Var.h(6), m25Var.h(3) - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ay7 g(m25 m25Var, boolean z, int i, ay7 ay7Var) {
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
            int h = m25Var.h(2);
            z3 = m25Var.g();
            i5 = m25Var.h(5);
            i6 = 0;
            for (int i7 = 0; i7 < 32; i7++) {
                if (m25Var.g()) {
                    i6 |= 1 << i7;
                }
            }
            for (int i8 = 0; i8 < 6; i8++) {
                iArr2[i8] = m25Var.h(8);
            }
            i2 = h;
        } else {
            if (ay7Var == null) {
                iArr = iArr2;
                i2 = 0;
                i3 = 0;
                i4 = 0;
                z2 = false;
                int h2 = m25Var.h(8);
                int i9 = 0;
                for (int i10 = 0; i10 < i; i10++) {
                    if (m25Var.g()) {
                        i9 += 88;
                    }
                    if (m25Var.g()) {
                        i9 += 8;
                    }
                }
                m25Var.n(i9);
                if (i > 0) {
                    m25Var.n((8 - i) << 1);
                }
                return new ay7(i2, i3, i4, h2, z2, iArr);
            }
            int i11 = ay7Var.a;
            z3 = ay7Var.b;
            i5 = ay7Var.c;
            i6 = ay7Var.d;
            iArr2 = ay7Var.e;
            i2 = i11;
        }
        iArr = iArr2;
        z2 = z3;
        i3 = i5;
        i4 = i6;
        int h22 = m25Var.h(8);
        int i92 = 0;
        while (i10 < i) {
        }
        m25Var.n(i92);
        if (i > 0) {
        }
        return new ay7(i2, i3, i4, h22, z2, iArr);
    }

    public static x50 h(int i, int i2, byte[] bArr) {
        int i3 = i + 2;
        do {
            i2--;
            if (bArr[i2] != 0) {
                if (i2 <= i3) {
                    return null;
                }
                m25 m25Var = new m25(bArr, i3, i2 + 1);
                while (m25Var.d(16)) {
                    int h = m25Var.h(8);
                    int i4 = 0;
                    while (h == 255) {
                        i4 += e38.d4;
                        h = m25Var.h(8);
                    }
                    int i5 = i4 + h;
                    int h2 = m25Var.h(8);
                    int i6 = 0;
                    while (h2 == 255) {
                        i6 += e38.d4;
                        h2 = m25Var.h(8);
                    }
                    int i7 = i6 + h2;
                    if (i7 == 0 || !m25Var.d(i7)) {
                        return null;
                    }
                    if (i5 == 176) {
                        int i8 = m25Var.i();
                        boolean g = m25Var.g();
                        int i9 = g ? m25Var.i() : 0;
                        int i10 = m25Var.i();
                        int i11 = -1;
                        for (int i12 = 0; i12 <= i10; i12++) {
                            i11 = m25Var.i();
                            m25Var.i();
                            int h3 = m25Var.h(6);
                            if (h3 == 63) {
                                return null;
                            }
                            m25Var.h(h3 == 0 ? Math.max(0, i8 - 30) : Math.max(0, (h3 + i8) - 31));
                            if (g) {
                                int h4 = m25Var.h(6);
                                if (h4 == 63) {
                                    return null;
                                }
                                m25Var.h(h4 == 0 ? Math.max(0, i9 - 30) : Math.max(0, (h4 + i9) - 31));
                            }
                            if (m25Var.g()) {
                                m25Var.n(10);
                            }
                        }
                        return new x50(i11);
                    }
                    m25Var.n(i7 << 3);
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
    public static dy7 i(byte[] bArr, int i, int i2, ira iraVar) {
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
        by7 by7Var;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        us4 us4Var;
        jf0 f = f(new m25(bArr, i, i2));
        m25 m25Var = new m25(bArr, i + 2, i2);
        int i25 = 4;
        m25Var.n(4);
        int h = m25Var.h(3);
        int i26 = f.b;
        boolean z = i26 != 0 && h == 7;
        if (iraVar != null) {
            t06 t06Var = (t06) iraVar.b;
            if (!t06Var.isEmpty()) {
                i3 = ((zx7) t06Var.get(Math.min(i26, t06Var.size() - 1))).a;
                ay7 ay7Var = null;
                if (z) {
                    m25Var.m();
                    ay7Var = g(m25Var, true, h, null);
                } else if (iraVar != null) {
                    by7 by7Var2 = (by7) iraVar.c;
                    int[] iArr = by7Var2.b;
                    t06 t06Var2 = by7Var2.a;
                    int i27 = iArr[i3];
                    if (t06Var2.size() > i27) {
                        ay7Var = (ay7) t06Var2.get(i27);
                    }
                }
                m25Var.i();
                if (z) {
                    i4 = m25Var.i();
                    if (i4 == 3) {
                        m25Var.m();
                    }
                    int i28 = m25Var.i();
                    int i29 = m25Var.i();
                    if (m25Var.g()) {
                        int i30 = m25Var.i();
                        int i31 = m25Var.i();
                        int i32 = m25Var.i();
                        int i33 = m25Var.i();
                        i6 = i28 - ((i30 + i31) * ((i4 == 1 || i4 == 2) ? 2 : 1));
                        i5 = i29 - ((i32 + i33) * (i4 == 1 ? 2 : 1));
                    } else {
                        i5 = i29;
                        i6 = i28;
                    }
                    i7 = i6;
                    i8 = m25Var.i();
                    i9 = i29;
                    i10 = i5;
                    i11 = m25Var.i();
                    i12 = i28;
                } else {
                    int h2 = m25Var.g() ? m25Var.h(8) : -1;
                    if (iraVar != null && (us4Var = (us4) iraVar.d) != null) {
                        t06 t06Var3 = (t06) us4Var.b;
                        if (h2 == -1) {
                            h2 = ((int[]) us4Var.c)[i3];
                        }
                        if (h2 != -1 && t06Var3.size() > h2) {
                            cy7 cy7Var = (cy7) t06Var3.get(h2);
                            i4 = cy7Var.a;
                            i7 = cy7Var.d;
                            i10 = cy7Var.e;
                            i8 = cy7Var.b;
                            i11 = cy7Var.c;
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
                int i34 = m25Var.i();
                if (z) {
                    i13 = -1;
                    for (int i35 = m25Var.g() ? 0 : h; i35 <= h; i35++) {
                        m25Var.i();
                        i13 = Math.max(m25Var.i(), i13);
                        m25Var.i();
                    }
                } else {
                    i13 = -1;
                }
                m25Var.i();
                m25Var.i();
                m25Var.i();
                m25Var.i();
                m25Var.i();
                m25Var.i();
                if (m25Var.g()) {
                    boolean g = z ? m25Var.g() : false;
                    int i36 = 6;
                    if (g) {
                        m25Var.n(6);
                    } else if (m25Var.g()) {
                        int i37 = 0;
                        while (i37 < i25) {
                            int i38 = 0;
                            while (i38 < i36) {
                                if (m25Var.g()) {
                                    int min = Math.min(64, 1 << ((i37 << 1) + 4));
                                    if (i37 > 1) {
                                        m25Var.j();
                                    }
                                    for (int i39 = 0; i39 < min; i39++) {
                                        m25Var.j();
                                    }
                                } else {
                                    m25Var.i();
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
                m25Var.n(2);
                if (m25Var.g()) {
                    m25Var.n(8);
                    m25Var.i();
                    m25Var.i();
                    m25Var.m();
                }
                i14 = m25Var.i();
                i15 = 0;
                int[] iArr2 = new int[0];
                int[] iArr3 = new int[0];
                int i40 = i3;
                int i41 = -1;
                int i42 = -1;
                while (i15 < i14) {
                    if (i15 == 0 || !m25Var.g()) {
                        i20 = i14;
                        i21 = i15;
                        i22 = i13;
                        i23 = i8;
                        i24 = m25Var.i();
                        int i43 = m25Var.i();
                        int[] iArr4 = new int[i24];
                        int i44 = 0;
                        while (i44 < i24) {
                            iArr4[i44] = (i44 > 0 ? iArr4[i44 - 1] : 0) - (m25Var.i() + 1);
                            m25Var.m();
                            i44++;
                        }
                        int[] iArr5 = new int[i43];
                        int i45 = 0;
                        while (i45 < i43) {
                            iArr5[i45] = m25Var.i() + 1 + (i45 > 0 ? iArr5[i45 - 1] : 0);
                            m25Var.m();
                            i45++;
                        }
                        iArr2 = iArr4;
                        iArr3 = iArr5;
                        i41 = i43;
                    } else {
                        i20 = i14;
                        int i46 = i42 + i41;
                        int i47 = (1 - ((m25Var.g() ? 1 : 0) << 1)) * (m25Var.i() + 1);
                        i21 = i15;
                        int i48 = i46 + 1;
                        i22 = i13;
                        boolean[] zArr = new boolean[i48];
                        for (int i49 = 0; i49 <= i46; i49++) {
                            if (m25Var.g()) {
                                zArr[i49] = true;
                            } else {
                                zArr[i49] = m25Var.g();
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
                if (m25Var.g()) {
                    int i63 = m25Var.i();
                    for (int i64 = 0; i64 < i63; i64++) {
                        m25Var.n(i34 + 5);
                    }
                }
                m25Var.n(2);
                float f2 = 1.0f;
                if (m25Var.g()) {
                    i16 = -1;
                    b2 = -1;
                    i17 = -1;
                } else {
                    if (m25Var.g()) {
                        int h3 = m25Var.h(8);
                        if (h3 == 255) {
                            int h4 = m25Var.h(16);
                            int h5 = m25Var.h(16);
                            if (h4 != 0 && h5 != 0) {
                                f2 = h4 / h5;
                            }
                        } else if (h3 < 17) {
                            f2 = b[h3];
                        } else {
                            g19.q(h3, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                        }
                    }
                    if (m25Var.g()) {
                        m25Var.m();
                    }
                    if (m25Var.g()) {
                        m25Var.n(3);
                        b3 = m25Var.g() ? (byte) 1 : (byte) 2;
                        if (m25Var.g()) {
                            int h6 = m25Var.h(8);
                            int h7 = m25Var.h(8);
                            m25Var.n(8);
                            i18 = lq2.i(h6);
                            i19 = lq2.j(h7);
                        } else {
                            i18 = -1;
                            i19 = -1;
                        }
                    } else {
                        if (iraVar != null && (by7Var = (by7) iraVar.e) != null) {
                            t06 t06Var4 = by7Var.a;
                            int i65 = by7Var.b[i40];
                            if (t06Var4.size() > i65) {
                                ey7 ey7Var = (ey7) t06Var4.get(i65);
                                int i66 = ey7Var.a;
                                byte b4 = ey7Var.b;
                                i19 = ey7Var.c;
                                i18 = i66;
                                b3 = b4;
                            }
                        }
                        i18 = -1;
                        i19 = -1;
                        b3 = -1;
                    }
                    if (m25Var.g()) {
                        m25Var.i();
                        m25Var.i();
                    }
                    m25Var.m();
                    if (m25Var.g()) {
                        i10 <<= 1;
                    }
                    i16 = i18;
                    i17 = i19;
                    b2 = b3;
                }
                return new dy7(h, ay7Var, i4, i62, i11, i7, i10, i12, i9, f2, i61, i16, b2, i17);
            }
        }
        i3 = 0;
        ay7 ay7Var2 = null;
        if (z) {
        }
        m25Var.i();
        if (z) {
        }
        int i342 = m25Var.i();
        if (z) {
        }
        m25Var.i();
        m25Var.i();
        m25Var.i();
        m25Var.i();
        m25Var.i();
        m25Var.i();
        if (m25Var.g()) {
        }
        m25Var.n(2);
        if (m25Var.g()) {
        }
        i14 = m25Var.i();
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
        if (m25Var.g()) {
        }
        m25Var.n(2);
        float f22 = 1.0f;
        if (m25Var.g()) {
        }
        return new dy7(h, ay7Var2, i4, i622, i11, i7, i10, i12, i9, f22, i612, i16, b2, i17);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ira j(int i, int i2, byte[] bArr) {
        int[] iArr;
        int[] iArr2;
        by7 by7Var;
        int i3;
        int i4;
        int i5;
        tq9 tq9Var;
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
        m25 m25Var = new m25(bArr, i, i2);
        f(m25Var);
        m25Var.n(4);
        boolean g3 = m25Var.g();
        boolean g4 = m25Var.g();
        int h = m25Var.h(6);
        int i13 = h + 1;
        int h2 = m25Var.h(3);
        m25Var.n(17);
        ay7 g5 = g(m25Var, true, h2, null);
        for (int i14 = m25Var.g() ? 0 : h2; i14 <= h2; i14++) {
            m25Var.i();
            m25Var.i();
            m25Var.i();
        }
        int h3 = m25Var.h(6);
        int i15 = m25Var.i() + 1;
        int i16 = 6;
        by7 by7Var2 = new by7(t06.u(g5), new int[1], (byte) 0);
        boolean z3 = i13 >= 2 && i15 >= 2;
        boolean z4 = g3 && g4;
        int i17 = h3 + 1;
        boolean z5 = i17 >= i13;
        if (!z3 || !z4 || !z5) {
            return new ira((tq9) null, by7Var2, (us4) null, (by7) null);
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
                if (m25Var.g()) {
                    iArr5[i19][i20] = i21;
                    iArr7[i19] = i21;
                    i20++;
                }
                iArr6[i19] = i20;
            }
        }
        if (m25Var.g()) {
            m25Var.n(64);
            if (m25Var.g()) {
                m25Var.i();
            }
            int i22 = m25Var.i();
            int i23 = 0;
            while (i23 < i22) {
                m25Var.i();
                if (i23 == 0 || m25Var.g()) {
                    boolean g6 = m25Var.g();
                    boolean g7 = m25Var.g();
                    z2 = g6;
                    z = g7;
                    if (g6 || g7) {
                        g = m25Var.g();
                        if (g) {
                            m25Var.n(19);
                        }
                        m25Var.n(8);
                        if (g) {
                            m25Var.n(4);
                        }
                        m25Var.n(15);
                        i9 = g6;
                        i8 = g7;
                        i10 = 0;
                        while (i10 <= h2) {
                            boolean g8 = m25Var.g();
                            if (!g8) {
                                g8 = m25Var.g();
                            }
                            if (g8) {
                                m25Var.i();
                                g2 = false;
                            } else {
                                g2 = m25Var.g();
                            }
                            if (g2) {
                                i11 = i23;
                                i12 = 0;
                            } else {
                                i11 = i23;
                                i12 = m25Var.i();
                            }
                            int[][] iArr8 = iArr5;
                            int i24 = i9 + i8;
                            int[] iArr9 = iArr7;
                            int i25 = 0;
                            while (i25 < i24) {
                                int i26 = i24;
                                for (int i27 = 0; i27 <= i12; i27++) {
                                    m25Var.i();
                                    m25Var.i();
                                    if (g) {
                                        m25Var.i();
                                        m25Var.i();
                                    }
                                    m25Var.m();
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
        if (!m25Var.g()) {
            return new ira((tq9) null, by7Var2, (us4) null, (by7) null);
        }
        int i28 = m25Var.d;
        if (i28 > 0) {
            m25Var.n(8 - i28);
        }
        ay7 g9 = g(m25Var, false, h2, g5);
        boolean g10 = m25Var.g();
        boolean[] zArr3 = new boolean[16];
        int i29 = 0;
        for (int i30 = 0; i30 < 16; i30++) {
            boolean g11 = m25Var.g();
            zArr3[i30] = g11;
            if (g11) {
                i29++;
            }
        }
        if (i29 == 0 || !zArr3[1]) {
            return new ira((tq9) null, by7Var2, (us4) null, (by7) null);
        }
        int[] iArr12 = new int[i29];
        for (int i31 = 0; i31 < i29 - (g10 ? 1 : 0); i31++) {
            iArr12[i31] = m25Var.h(3);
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
        boolean g12 = m25Var.g();
        int i34 = 1;
        while (i34 < i13) {
            int i35 = i34;
            if (g12) {
                iArr15[i35] = m25Var.h(i16);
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
                    iArr14[i35][i37] = m25Var.h(iArr12[i36] + 1);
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
        int h4 = m25Var.h(4);
        if (i38 < 2 || h4 == 0) {
            return new ira((tq9) null, by7Var2, (us4) null, (by7) null);
        }
        int[] iArr19 = new int[i38];
        for (int i42 = 0; i42 < i38; i42++) {
            iArr19[i42] = m25Var.h(h4);
        }
        int[] iArr20 = new int[i17];
        for (int i43 = 0; i43 < i13; i43++) {
            iArr20[Math.min(iArr15[i43], h3)] = i43;
        }
        r06 p = t06.p();
        int i44 = 0;
        while (i44 <= h3) {
            int[] iArr21 = iArr20;
            int i45 = i38;
            int min = Math.min(iArr18[i44], i45 - 1);
            p.c(new zx7(iArr21[i44], min >= 0 ? iArr19[min] : -1));
            i44++;
            iArr20 = iArr21;
            iArr15 = iArr15;
            i38 = i45;
        }
        int[] iArr22 = iArr15;
        tq9 g13 = p.g();
        if (((zx7) g13.get(0)).b == -1) {
            return new ira((tq9) null, by7Var2, (us4) null, (by7) null);
        }
        int i46 = 1;
        while (true) {
            if (i46 > h3) {
                i46 = -1;
                break;
            }
            if (((zx7) g13.get(i46)).b != -1) {
                break;
            }
            i46++;
        }
        if (i46 == -1) {
            return new ira((tq9) null, by7Var2, (us4) null, (by7) null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i13, i13);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls2, i13, i13);
        for (int i47 = 1; i47 < i13; i47++) {
            for (int i48 = 0; i48 < i47; i48++) {
                boolean[] zArr6 = zArr4[i47];
                boolean[] zArr7 = zArr5[i47];
                boolean g14 = m25Var.g();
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
            return new ira((tq9) null, by7Var2, (us4) null, (by7) null);
        }
        int[] iArr24 = new int[i13];
        int[] iArr25 = new int[i15];
        if (m25Var.g()) {
            iArr2 = iArr23;
            int i57 = 0;
            while (i57 < i13) {
                int i58 = i57;
                iArr24[i58] = m25Var.h(3);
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
                i61 = Math.max(i61, iArr26[((zx7) g13.get(iArr10[i60][i62])).a]);
            }
            iArr25[i60] = i61 + 1;
            i59 = i60 + 1;
            zArr5 = zArr11;
            iArr24 = iArr26;
        }
        boolean[][] zArr12 = zArr5;
        if (m25Var.g()) {
            int i63 = 0;
            while (i63 < h) {
                int i64 = i63 + 1;
                int i65 = i64;
                while (i65 < i13) {
                    if (zArr10[i65][i63]) {
                        i6 = h;
                        m25Var.n(3);
                    } else {
                        i6 = h;
                    }
                    i65++;
                    h = i6;
                }
                i63 = i64;
            }
        }
        m25Var.m();
        int i66 = m25Var.i() + 1;
        r06 p2 = t06.p();
        p2.c(g5);
        if (i66 > 1) {
            p2.c(g9);
            for (int i67 = 2; i67 < i66; i67++) {
                g9 = g(m25Var, m25Var.g(), h2, g9);
                p2.c(g9);
            }
        }
        tq9 g15 = p2.g();
        int i68 = m25Var.i() + i15;
        if (i68 > i15) {
            return new ira((tq9) null, by7Var2, (us4) null, (by7) null);
        }
        int h5 = m25Var.h(2);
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
                    zArr14[i75][i77] = m25Var.g();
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
                    tq9Var = g15;
                    zArr = zArr15;
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    int c2 = jrg.c(i66);
                    if (!zArr[i75][i80]) {
                        int i81 = ((zx7) g13.get(iArr10[i75][i80])).a;
                        int i82 = 0;
                        while (true) {
                            if (i82 >= i80) {
                                break;
                            }
                            int i83 = i82;
                            if (zArr12[i81][((zx7) g13.get(iArr10[i75][i83])).a]) {
                                zArr[i75][i80] = true;
                                break;
                            }
                            i82 = i83 + 1;
                        }
                    }
                    if (zArr[i75][i80]) {
                        if (i76 <= 0 || i75 != i76) {
                            m25Var.n(c2);
                        } else {
                            iArr31[i80] = m25Var.h(c2);
                        }
                    }
                } else {
                    tq9Var = g15;
                    zArr = zArr15;
                }
                i80++;
                g15 = tq9Var;
                zArr15 = zArr;
            }
            tq9 tq9Var2 = g15;
            boolean[][] zArr16 = zArr15;
            if (iArr29[i75] == 1 && iArr2[iArr28[i75]] > 0) {
                m25Var.m();
            }
            i75++;
            g15 = tq9Var2;
            zArr15 = zArr16;
            i74 = 2;
        }
        tq9 tq9Var3 = g15;
        boolean[][] zArr17 = zArr15;
        if (i76 == 0) {
            return new ira((tq9) null, by7Var2, (us4) null, (by7) null);
        }
        int i84 = m25Var.i();
        int i85 = i84 + 1;
        u5g.b(i85, "expectedSize");
        u5g.b(i85, "initialCapacity");
        int[] iArr33 = new int[i13];
        Object[] objArr = new Object[i85];
        int i86 = 0;
        int i87 = 0;
        boolean z7 = false;
        while (i86 < i85) {
            int i88 = i86;
            int h6 = m25Var.h(16);
            int h7 = m25Var.h(16);
            boolean z8 = z7;
            if (m25Var.g()) {
                i3 = m25Var.h(2);
                if (i3 == 3) {
                    m25Var.m();
                }
                i4 = m25Var.h(4);
                i5 = m25Var.h(4);
            } else {
                i3 = 0;
                i4 = 0;
                i5 = 0;
            }
            if (m25Var.g()) {
                int i89 = m25Var.i();
                int i90 = m25Var.i();
                int i91 = m25Var.i();
                int i92 = m25Var.i();
                h6 -= (i89 + i90) * ((i3 == 1 || i3 == 2) ? 2 : 1);
                h7 -= (i91 + i92) * (i3 == 1 ? 2 : 1);
            }
            cy7 cy7Var = new cy7(i3, i4, i5, h6, h7);
            int b2 = n06.b(objArr.length, i87 + 1);
            if (b2 > objArr.length || z8) {
                objArr = Arrays.copyOf(objArr, b2);
                z7 = false;
            } else {
                z7 = z8;
            }
            objArr[i87] = cy7Var;
            i87++;
            i86 = i88 + 1;
        }
        if (i85 <= 1 || !m25Var.g()) {
            for (int i93 = 1; i93 < i13; i93++) {
                iArr33[i93] = Math.min(i93, i84);
            }
        } else {
            RoundingMode roundingMode2 = RoundingMode.CEILING;
            int c3 = jrg.c(i85);
            for (int i94 = 1; i94 < i13; i94++) {
                iArr33[i94] = m25Var.h(c3);
            }
        }
        us4 us4Var = new us4(t06.o(i87, objArr), iArr33);
        m25Var.n(2);
        for (int i95 = 1; i95 < i13; i95++) {
            if (iArr2[iArr22[i95]] == 0) {
                m25Var.m();
            }
        }
        for (int i96 = 1; i96 < i68; i96++) {
            boolean g16 = m25Var.g();
            int i97 = 0;
            while (i97 < iArr30[i96]) {
                if ((i97 <= 0 || !g16) ? i97 == 0 : m25Var.g()) {
                    for (int i98 = 0; i98 < iArr6[i96]; i98++) {
                        if (zArr17[i96][i98]) {
                            m25Var.i();
                        }
                    }
                    m25Var.i();
                    m25Var.i();
                }
                i97++;
            }
        }
        int i99 = m25Var.i() + 2;
        if (m25Var.g()) {
            m25Var.n(i99);
        } else {
            for (int i100 = 1; i100 < i13; i100++) {
                for (int i101 = 0; i101 < i100; i101++) {
                    if (zArr10[i100][i101]) {
                        m25Var.n(i99);
                    }
                }
            }
        }
        int i102 = m25Var.i();
        for (int i103 = 1; i103 <= i102; i103++) {
            m25Var.n(8);
        }
        if (m25Var.g()) {
            int i104 = m25Var.d;
            if (i104 > 0) {
                m25Var.n(8 - i104);
            }
            if (!m25Var.g() ? m25Var.g() : true) {
                m25Var.m();
            }
            boolean g17 = m25Var.g();
            boolean g18 = m25Var.g();
            if (g17 || g18) {
                for (int i105 = 0; i105 < i15; i105++) {
                    for (int i106 = 0; i106 < iArr30[i105]; i106++) {
                        boolean g19 = g17 ? m25Var.g() : false;
                        boolean g20 = g18 ? m25Var.g() : false;
                        if (g19) {
                            m25Var.n(32);
                        }
                        if (g20) {
                            m25Var.n(18);
                        }
                    }
                }
            }
            boolean g21 = m25Var.g();
            int h8 = g21 ? m25Var.h(4) + 1 : i13;
            u5g.b(h8, "expectedSize");
            u5g.b(h8, "initialCapacity");
            int[] iArr34 = new int[i13];
            Object[] objArr2 = new Object[h8];
            int i107 = 0;
            int i108 = 0;
            boolean z9 = false;
            while (i107 < h8) {
                m25Var.n(3);
                int i109 = m25Var.g() ? 1 : 2;
                int i110 = lq2.i(m25Var.h(8));
                boolean z10 = g21;
                int j = lq2.j(m25Var.h(8));
                m25Var.n(8);
                ey7 ey7Var = new ey7(i110, i109, j);
                int b3 = n06.b(objArr2.length, i108 + 1);
                if (b3 > objArr2.length || z9) {
                    objArr2 = Arrays.copyOf(objArr2, b3);
                    z9 = false;
                }
                objArr2[i108] = ey7Var;
                i107++;
                i108++;
                g21 = z10;
            }
            if (g21 && h8 > 1) {
                for (int i111 = 0; i111 < i13; i111++) {
                    iArr34[i111] = m25Var.h(4);
                }
            }
            by7Var = new by7(t06.o(i108, objArr2), iArr34, (byte) 1);
        } else {
            by7Var = null;
        }
        return new ira(g13, new by7(tq9Var3, iArr31, (byte) 0), us4Var, by7Var);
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
    public static gy7 k(int i, int i2, byte[] bArr) {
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
        float f;
        int i16;
        int i17;
        int i18;
        boolean g2;
        boolean g3;
        int i19;
        m25 m25Var = new m25(bArr, i + 1, i2);
        int h = m25Var.h(8);
        int h2 = m25Var.h(8);
        int h3 = m25Var.h(8);
        int i20 = m25Var.i();
        if (h == 100 || h == 110 || h == 122 || h == 244 || h == 44 || h == 83 || h == 86 || h == 118 || h == 128 || h == 138) {
            i3 = m25Var.i();
            boolean g4 = i3 == 3 ? m25Var.g() : false;
            int i21 = m25Var.i();
            i4 = m25Var.i();
            m25Var.m();
            if (m25Var.g()) {
                int i22 = i3 != 3 ? 8 : 12;
                int i23 = 0;
                while (i23 < i22) {
                    if (m25Var.g()) {
                        int i24 = i23 < 6 ? 16 : 64;
                        int i25 = 8;
                        int i26 = 8;
                        for (int i27 = 0; i27 < i24; i27++) {
                            if (i25 != 0) {
                                i25 = ((m25Var.j() + i26) + 256) % 256;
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
        int i28 = m25Var.i() + 4;
        int i29 = m25Var.i();
        if (i29 == 0) {
            i9 = m25Var.i() + 4;
            i6 = h;
            i7 = i29;
            i8 = i4;
        } else {
            if (i29 == 1) {
                boolean g5 = m25Var.g();
                m25Var.j();
                m25Var.j();
                i6 = h;
                long i30 = m25Var.i();
                i7 = i29;
                for (int i31 = 0; i31 < i30; i31++) {
                    m25Var.i();
                }
                i8 = i4;
                z2 = g5;
                i9 = 0;
                m25Var.i();
                m25Var.m();
                int i32 = m25Var.i() + 1;
                int i33 = m25Var.i() + 1;
                g = m25Var.g();
                int i34 = 2 - (g ? 1 : 0);
                int i35 = i33 * i34;
                if (!g) {
                    m25Var.m();
                }
                m25Var.m();
                int i36 = i32 << 4;
                int i37 = i35 << 4;
                if (m25Var.g()) {
                    int i38 = m25Var.i();
                    int i39 = m25Var.i();
                    int i40 = m25Var.i();
                    int i41 = m25Var.i();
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
                float f2 = 1.0f;
                if (m25Var.g()) {
                    i10 = i28;
                    i11 = i8;
                    i12 = i45;
                    i13 = -1;
                    i14 = -1;
                    i15 = i9;
                    f = 1.0f;
                    i16 = -1;
                } else {
                    if (m25Var.g()) {
                        int h4 = m25Var.h(8);
                        if (h4 == 255) {
                            int h5 = m25Var.h(16);
                            int h6 = m25Var.h(16);
                            if (h5 != 0 && h6 != 0) {
                                f2 = h5 / h6;
                            }
                        } else if (h4 < 17) {
                            f2 = b[h4];
                        } else {
                            i10 = i28;
                            g19.q(h4, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                            if (m25Var.g()) {
                                m25Var.m();
                            }
                            if (m25Var.g()) {
                                i17 = -1;
                                i18 = -1;
                            } else {
                                m25Var.n(3);
                                i17 = m25Var.g() ? 1 : 2;
                                if (m25Var.g()) {
                                    int h7 = m25Var.h(8);
                                    int h8 = m25Var.h(8);
                                    m25Var.n(8);
                                    i46 = lq2.i(h7);
                                    i18 = lq2.j(h8);
                                } else {
                                    i18 = -1;
                                }
                            }
                            if (m25Var.g()) {
                                m25Var.i();
                                m25Var.i();
                            }
                            if (m25Var.g()) {
                                m25Var.n(65);
                            }
                            g2 = m25Var.g();
                            if (g2) {
                                l(m25Var);
                            }
                            g3 = m25Var.g();
                            if (g3) {
                                l(m25Var);
                            }
                            if (!g2 || g3) {
                                m25Var.m();
                            }
                            m25Var.m();
                            if (m25Var.g()) {
                                m25Var.m();
                                m25Var.i();
                                m25Var.i();
                                m25Var.i();
                                m25Var.i();
                                i45 = m25Var.i();
                                m25Var.i();
                            }
                            int i47 = i46;
                            i15 = i9;
                            f = f2;
                            i16 = i47;
                            i13 = i17;
                            i14 = i18;
                            i11 = i8;
                            i12 = i45;
                        }
                    }
                    i10 = i28;
                    if (m25Var.g()) {
                    }
                    if (m25Var.g()) {
                    }
                    if (m25Var.g()) {
                    }
                    if (m25Var.g()) {
                    }
                    g2 = m25Var.g();
                    if (g2) {
                    }
                    g3 = m25Var.g();
                    if (g3) {
                    }
                    if (!g2) {
                    }
                    m25Var.m();
                    m25Var.m();
                    if (m25Var.g()) {
                    }
                    int i472 = i46;
                    i15 = i9;
                    f = f2;
                    i16 = i472;
                    i13 = i17;
                    i14 = i18;
                    i11 = i8;
                    i12 = i45;
                }
                return new gy7(i44, h2, h3, i20, i43, i42, f, i5, i11, z, g, i10, i7, i15, z2, i16, i13, i14, i12);
            }
            i6 = h;
            i7 = i29;
            i8 = i4;
            i9 = 0;
        }
        z2 = false;
        m25Var.i();
        m25Var.m();
        int i322 = m25Var.i() + 1;
        int i332 = m25Var.i() + 1;
        g = m25Var.g();
        int i342 = 2 - (g ? 1 : 0);
        int i352 = i332 * i342;
        if (!g) {
        }
        m25Var.m();
        int i362 = i322 << 4;
        int i372 = i352 << 4;
        if (m25Var.g()) {
        }
        int i422 = i372;
        int i432 = i362;
        int i442 = i6;
        if (i442 != 44) {
        }
        int i462 = -1;
        float f22 = 1.0f;
        if (m25Var.g()) {
        }
        return new gy7(i442, h2, h3, i20, i432, i422, f, i5, i11, z, g, i10, i7, i15, z2, i16, i13, i14, i12);
    }

    public static void l(m25 m25Var) {
        int i = m25Var.i() + 1;
        m25Var.n(8);
        for (int i2 = 0; i2 < i; i2++) {
            m25Var.i();
            m25Var.i();
            m25Var.m();
        }
        m25Var.n(20);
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
