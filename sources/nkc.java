// default package

import j$.util.Objects;
import java.math.RoundingMode;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class nkc {
    public static final int[] a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    public static final int[] b = {-1, 8000, zd1.AUDIO_CONTENT_SAMPLING_RATE, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    public static final int[] c = {64, xw7.w1, 128, xw7.V2, xw7.A3, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, TLObject.FLAG_12, 6144, 7680};
    public static final int[] d = {8000, zd1.AUDIO_CONTENT_SAMPLING_RATE, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};
    public static final int[] e = {5, 8, 10, 12};
    public static final int[] f = {6, 9, 12, 15};
    public static final int[] g = {2, 4, 6, 8};
    public static final int[] h = {9, 11, 13, 16};
    public static final int[] i = {5, 8, 10, 12};

    public static void a(int i2, Object obj) {
        if (obj == null || g(i2, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(ho4.x(obj.getClass().getName(), " cannot be cast to ", nu9.k(i2, "kotlin.jvm.functions.Function")));
        ry5.d(classCastException, nkc.class.getName());
        throw classCastException;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b(byte[] bArr) {
        int i2;
        byte b2;
        int i3;
        int i4;
        byte b3;
        boolean z = false;
        byte b4 = bArr[0];
        if (b4 != -2) {
            if (b4 == -1) {
                i4 = ((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4);
                b3 = bArr[9];
            } else if (b4 != 31) {
                i2 = ((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4);
                b2 = bArr[7];
            } else {
                i4 = ((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4);
                b3 = bArr[8];
            }
            i3 = (i4 | ((b3 & 60) >> 2)) + 1;
            z = true;
            return !z ? (i3 << 4) / 14 : i3;
        }
        i2 = ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4);
        b2 = bArr[6];
        i3 = (i2 | ((b2 & 240) >> 4)) + 1;
        if (!z) {
        }
    }

    public static int c(int i2) {
        if (i2 == 2147385345 || i2 == -25230976 || i2 == 536864768 || i2 == -14745368) {
            return 1;
        }
        if (i2 == 1683496997 || i2 == 622876772) {
            return 2;
        }
        if (i2 == 1078008818 || i2 == -233094848) {
            return 3;
        }
        return (i2 == 1908687592 || i2 == -398277519) ? 4 : 0;
    }

    public static jf1 d(byte[] bArr) {
        byte[] bArr2;
        byte b2 = bArr[0];
        if (b2 == Byte.MAX_VALUE || b2 == 100 || b2 == 64 || b2 == 113) {
            return new jf1(bArr.length, bArr);
        }
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        byte b3 = copyOf[0];
        if (b3 == -2 || b3 == -1 || b3 == 37 || b3 == -14 || b3 == -24) {
            for (int i2 = 0; i2 < copyOf.length - 1; i2 += 2) {
                byte b4 = copyOf[i2];
                int i3 = i2 + 1;
                copyOf[i2] = copyOf[i3];
                copyOf[i3] = b4;
            }
        }
        jf1 jf1Var = new jf1(copyOf.length, copyOf);
        if (copyOf[0] == 31) {
            jf1 jf1Var2 = new jf1(copyOf.length, copyOf);
            while (jf1Var2.b() >= 16) {
                jf1Var2.n(2);
                int f2 = jf1Var2.f(14) & 16383;
                int min = Math.min(8 - jf1Var.d, 14);
                int i4 = jf1Var.d;
                int i5 = (8 - i4) - min;
                int i6 = (65280 >> i4) | ((1 << i5) - 1);
                byte[] bArr3 = jf1Var.b;
                int i7 = jf1Var.c;
                byte b5 = (byte) (bArr3[i7] & i6);
                bArr3[i7] = b5;
                int i8 = 14 - min;
                bArr3[i7] = (byte) (b5 | ((f2 >>> i8) << i5));
                int i9 = i7 + 1;
                while (true) {
                    bArr2 = jf1Var.b;
                    if (i8 > 8) {
                        bArr2[i9] = (byte) (f2 >>> (i8 - 8));
                        i8 -= 8;
                        i9++;
                    }
                }
                int i10 = 8 - i8;
                byte b6 = (byte) (bArr2[i9] & ((1 << i10) - 1));
                bArr2[i9] = b6;
                bArr2[i9] = (byte) (b6 | ((f2 & ((1 << i8) - 1)) << i10));
                jf1Var.n(14);
                jf1Var.a();
            }
        }
        jf1Var.j(copyOf.length, copyOf);
        return jf1Var;
    }

    public static int e(int i2) {
        int i3 = (i2 & 1) != 0 ? 1 : 0;
        if ((i2 & 2) != 0) {
            i3 += 2;
        }
        if ((i2 & 4) != 0) {
            i3 += 2;
        }
        if ((i2 & 8) != 0) {
            i3++;
        }
        if ((i2 & 16) != 0) {
            i3++;
        }
        if ((i2 & 32) != 0) {
            i3 += 2;
        }
        if ((i2 & 64) != 0) {
            i3 += 2;
        }
        if ((i2 & 128) != 0) {
            i3++;
        }
        if ((i2 & 256) != 0) {
            i3++;
        }
        if ((i2 & 512) != 0) {
            i3 += 2;
        }
        if ((i2 & 1024) != 0) {
            i3 += 2;
        }
        if ((i2 & 2048) != 0) {
            i3 += 2;
        }
        if ((i2 & TLObject.FLAG_12) != 0) {
            i3++;
        }
        if ((i2 & TLObject.FLAG_13) != 0) {
            i3 += 2;
        }
        if ((i2 & TLObject.FLAG_14) != 0) {
            i3++;
        }
        return (i2 & 32768) != 0 ? i3 + 2 : i3;
    }

    public static boolean f(String str) {
        return Objects.equals(str, "audio/vnd.dts") || Objects.equals(str, "audio/vnd.dts.hd");
    }

    public static boolean g(int i2, Object obj) {
        if (obj instanceof pw4) {
            if ((obj instanceof yw4 ? ((yw4) obj).getArity() : obj instanceof yv4 ? 0 : obj instanceof aw4 ? 1 : obj instanceof ow4 ? 2 : obj instanceof qw4 ? 3 : -1) == i2) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:133:0x0232, code lost:
    
        if ((r0.f(12) & 256) != 0) goto L111;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static av3 h(byte[] bArr) {
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        String str;
        int i8;
        long j;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        jf1 d2 = d(bArr);
        d2.n(40);
        int f2 = d2.f(2);
        if (d2.e()) {
            i2 = 20;
            i3 = 12;
        } else {
            i2 = 16;
            i3 = 8;
        }
        d2.n(i3);
        int f3 = d2.f(i2) + 1;
        boolean e2 = d2.e();
        if (e2) {
            i6 = d2.f(2);
            i5 = (d2.f(3) + 1) << 9;
            if (d2.e()) {
                d2.n(36);
            }
            int f4 = d2.f(3) + 1;
            int f5 = d2.f(3) + 1;
            if (f4 != 1 || f5 != 1) {
                throw p88.d("Multiple audio presentations or assets not supported");
            }
            int i18 = f2 + 1;
            int f6 = d2.f(i18);
            for (int i19 = 0; i19 < i18; i19++) {
                if (((f6 >> i19) & 1) == 1) {
                    d2.n(8);
                }
            }
            i4 = 0;
            z = d2.e();
            if (z) {
                d2.n(2);
                int f7 = (d2.f(2) + 1) << 2;
                int f8 = d2.f(2) + 1;
                iArr = new int[f8];
                for (int i20 = 0; i20 < f8; i20++) {
                    iArr[i20] = e(d2.f(f7));
                }
                d2.n(i2);
                d2.n(12);
                if (e2) {
                    i7 = -2147483647;
                    str = null;
                    i8 = -1;
                } else {
                    if (d2.e()) {
                        d2.n(4);
                    }
                    if (d2.e()) {
                        d2.n(24);
                    }
                    if (d2.e()) {
                        d2.o(d2.f(10) + 1);
                    }
                    int i21 = 5;
                    d2.n(5);
                    i7 = d[d2.f(4)];
                    int f9 = d2.f(8) + 1;
                    if (d2.e()) {
                        int e3 = f9 > 2 ? d2.e() : i4;
                        int e4 = f9 > 6 ? d2.e() : i4;
                        if (d2.e()) {
                            i12 = 1;
                            i17 = (d2.f(2) + 1) << 2;
                            d2.n(i17);
                        } else {
                            i12 = 1;
                            i17 = i4;
                        }
                        i11 = 6;
                        int f10 = d2.f(3);
                        int[] iArr2 = new int[f10];
                        for (int i22 = i4; i22 < f10; i22++) {
                            iArr2[i22] = d2.f(i17);
                        }
                        int i23 = i4;
                        while (i23 < f10) {
                            int e5 = e(iArr2[i23]);
                            int i24 = i21;
                            int f11 = d2.f(i21) + 1;
                            int i25 = i4;
                            while (i25 < e5) {
                                d2.n(Integer.bitCount(d2.f(f11)) * 5);
                                i25++;
                                iArr2 = iArr2;
                            }
                            i23++;
                            i21 = i24;
                        }
                        i10 = i21;
                        i14 = e3;
                        i13 = e4;
                    } else {
                        i10 = 5;
                        i11 = 6;
                        i12 = 1;
                        d2.n(3);
                        int i26 = i4;
                        i13 = i26 == true ? 1 : 0;
                        i14 = i26;
                    }
                    boolean e6 = d2.e();
                    if (e6) {
                        d2.n(8);
                    }
                    if (d2.e()) {
                        d2.n(i10);
                    }
                    if (e6 && i14 != 0) {
                        d2.n(8);
                    }
                    if (z && d2.e()) {
                        iArr.getClass();
                        d2.n(7);
                        if (d2.f(2) < 3) {
                            d2.n(3);
                        } else {
                            d2.n(8);
                        }
                        boolean e7 = d2.e();
                        int length = iArr.length;
                        int i27 = i4;
                        while (i27 < length) {
                            int i28 = iArr[i27];
                            if (e7) {
                                d2.n(i28 * 6);
                                i16 = i11;
                            } else {
                                i16 = i11;
                                d2.n(i16);
                            }
                            i27++;
                            i11 = i16;
                        }
                        int i29 = i11;
                        int[] iArr3 = new int[3];
                        iArr3[i4] = f9;
                        if (i13 != 0) {
                            iArr3[i12] = i29;
                            i15 = 2;
                        } else {
                            i15 = i12;
                        }
                        if (i14 != 0) {
                            iArr3[i15] = 2;
                            i15++;
                        }
                        int length2 = iArr.length;
                        for (int i30 = i4; i30 < length2; i30++) {
                            int i31 = iArr[i30];
                            for (int i32 = i4; i32 < i15; i32++) {
                                int i33 = iArr3[i32];
                                int i34 = i4;
                                while (i34 < i33) {
                                    d2.n(Integer.bitCount(d2.f(i31)) * 6);
                                    i34++;
                                    iArr3 = iArr3;
                                }
                            }
                        }
                    }
                    int f12 = d2.f(2);
                    String str2 = "audio/vnd.dts.hd";
                    if (f12 != 0) {
                        if (f12 != i12) {
                            if (f12 != 2) {
                                throw p88.a("Unsupported coding mode in DTS HD header: " + f12, null);
                            }
                            str2 = "audio/vnd.dts.hd;profile=lbr";
                        }
                        i8 = f9;
                        str = str2;
                    }
                }
                int i35 = i7;
                if (e2) {
                    j = -9223372036854775807L;
                } else {
                    if (i6 == 0) {
                        i9 = 32000;
                    } else if (i6 == 1) {
                        i9 = 44100;
                    } else {
                        if (i6 != 2) {
                            throw p88.a("Unsupported reference clock code in DTS HD header: " + i6, null);
                        }
                        i9 = 48000;
                    }
                    long j2 = i9;
                    String str3 = spc.a;
                    j = spc.b0(i5, 1000000L, j2, RoundingMode.DOWN);
                }
                return new av3(str, i8, i35, f3, j);
            }
        } else {
            i4 = 0;
            z = false;
            i5 = 0;
            i6 = -1;
        }
        iArr = null;
        d2.n(i2);
        d2.n(12);
        if (e2) {
        }
        int i352 = i7;
        if (e2) {
        }
        return new av3(str, i8, i352, f3, j);
    }

    public static int i(jf1 jf1Var, int[] iArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < 3 && jf1Var.e(); i3++) {
            i2++;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 += 1 << iArr[i5];
        }
        return jf1Var.f(iArr[i2]) + i4;
    }

    public static is4 j(ab4 ab4Var, int i2, is4 is4Var) {
        m88 m88Var = new m88(i2);
        if (ab4Var.d(m88Var.a, 0, i2, true)) {
            ab4Var.i();
            int i3 = m88Var.i();
            if (c(i3) == 1) {
                if (m88Var.a() >= 10) {
                    byte[] bArr = new byte[10];
                    m88Var.k(0, 10, bArr);
                    int b2 = b(bArr);
                    if (b2 > 0 && m88Var.c >= b2 + 4) {
                        m88Var.N(b2);
                        i3 = m88Var.i();
                    }
                }
            }
            if (c(i3) == 2 && m88Var.a() >= 7) {
                int i4 = m88Var.b;
                byte[] bArr2 = new byte[7];
                m88Var.k(0, 7, bArr2);
                m88Var.N(i4);
                jf1 d2 = d(bArr2);
                d2.n(42);
                int f2 = d2.f(d2.e() ? 12 : 8) + 1;
                if (f2 > 0 && m88Var.a() >= f2) {
                    byte[] bArr3 = new byte[f2];
                    m88Var.k(0, f2, bArr3);
                    String str = h(bArr3).a;
                    if (str == null) {
                        str = "audio/vnd.dts.hd";
                    }
                    if (Objects.equals(is4Var.t, str)) {
                        return is4Var;
                    }
                    hs4 a2 = is4Var.a();
                    a2.s = yn7.n(str);
                    return new is4(a2);
                }
            }
        }
        return is4Var;
    }
}
