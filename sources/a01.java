// default package

import android.util.Pair;
import j$.util.Objects;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class a01 {
    public static final byte[] a;

    static {
        String str = ojf.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(r18 r18Var) {
        int i = r18Var.b;
        r18Var.O(4);
        if (r18Var.m() != 1751411826) {
            i += 4;
        }
        r18Var.N(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:310:0x0596, code lost:
    
        if (r12 != 2) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:557:0x0176, code lost:
    
        if (r13 == (-1)) goto L94;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:237:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x07b7  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0806 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0772  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0663  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0667  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(r18 r18Var, int i, int i2, int i3, int i4, String str, boolean z, xr3 xr3Var, vz0 vz0Var, int i5) {
        int i6;
        int i7;
        int i8;
        int m;
        int i9;
        int i10;
        int i11;
        xr3 xr3Var2;
        String str2;
        String str3;
        int i12;
        int i13;
        int i14;
        int i15;
        String str4;
        int i16;
        tz0 tz0Var;
        String str5;
        String str6;
        List list;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int f;
        int i28;
        boolean z2;
        boolean z3;
        int i29;
        int i30;
        int i31;
        boolean e;
        int i32;
        String str7;
        int i33;
        String format;
        int i34 = i;
        int i35 = i3;
        int[] iArr = le3.e;
        int[] iArr2 = le3.c;
        r18Var.N(i2 + 16);
        if (z) {
            i6 = r18Var.H();
            r18Var.O(6);
        } else {
            r18Var.O(8);
            i6 = 0;
        }
        int i36 = 0;
        if (i6 == 0 || i6 == 1) {
            i7 = 4;
            i8 = 2;
            int H = r18Var.H();
            r18Var.O(6);
            int B = r18Var.B();
            r18Var.N(r18Var.b - 4);
            m = r18Var.m();
            if (i6 == 1) {
                r18Var.O(16);
            }
            i9 = B;
            i10 = H;
            i11 = -1;
        } else {
            if (i6 != 2) {
                return;
            }
            r18Var.O(16);
            i8 = 2;
            i9 = (int) Math.round(Double.longBitsToDouble(r18Var.u()));
            i10 = r18Var.E();
            r18Var.O(4);
            int E = r18Var.E();
            int E2 = r18Var.E();
            boolean z4 = (E2 & 1) != 0;
            boolean z5 = (E2 & 2) != 0;
            if (z4) {
                i7 = 4;
                i11 = ojf.E(E, z5 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
            } else {
                i7 = 4;
                i11 = ojf.H(E, z5 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
            }
            if (i11 == 0) {
                i11 = -1;
            }
            r18Var.O(8);
            m = 0;
        }
        if (i34 == 1767992678) {
            i9 = -1;
            i10 = -1;
        } else {
            if (i34 != 1935764850) {
                i9 = i34 == 1935767394 ? kd1.AUDIO_CONTENT_SAMPLING_RATE : 8000;
            }
            i10 = 1;
        }
        int i37 = r18Var.b;
        if (i34 == 1701733217) {
            Pair h = h(r18Var, i2, i35);
            if (h != null) {
                i34 = ((Integer) h.first).intValue();
                xr3Var2 = xr3Var == null ? null : xr3Var.a(((j8f) h.second).b);
                ((j8f[]) vz0Var.d)[i5] = (j8f) h.second;
            } else {
                xr3Var2 = xr3Var;
            }
            r18Var.N(i37);
        } else {
            xr3Var2 = xr3Var;
        }
        String str8 = "audio/mhm1";
        if (i34 == 1633889587) {
            str2 = "audio/ac3";
        } else if (i34 == 1700998451) {
            str2 = "audio/eac3";
        } else if (i34 == 1633889588) {
            str2 = "audio/ac4";
        } else if (i34 == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (i34 == 1685353320 || i34 == 1685353324) {
            str2 = "audio/vnd.dts.hd";
        } else if (i34 == 1685353317) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (i34 == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (i34 == 1935764850) {
            str2 = "audio/3gpp";
        } else if (i34 == 1935767394) {
            str2 = "audio/amr-wb";
        } else {
            if (i34 != 1936684916) {
                if (i34 == 1953984371) {
                    i11 = 268435456;
                } else if (i34 != 1819304813) {
                    str2 = (i34 == 778924082 || i34 == 778924083) ? "audio/mpeg" : i34 == 1835557169 ? "audio/mha1" : i34 == 1835560241 ? "audio/mhm1" : i34 == 1634492771 ? "audio/alac" : i34 == 1634492791 ? "audio/g711-alaw" : i34 == 1970037111 ? "audio/g711-mlaw" : i34 == 1332770163 ? "audio/opus" : i34 == 1716281667 ? "audio/flac" : i34 == 1835823201 ? "audio/true-hd" : i34 == 1767992678 ? "audio/iamf" : null;
                }
                str2 = "audio/raw";
            }
            i11 = i8;
            str2 = "audio/raw";
        }
        tz0 tz0Var2 = null;
        String str9 = null;
        List list2 = null;
        rz0 rz0Var = null;
        while (i37 - i2 < i35) {
            r18Var.N(i37);
            int m2 = r18Var.m();
            int i38 = i11;
            swh.a("childAtomSize must be positive", m2 > 0 ? 1 : i36);
            int m3 = r18Var.m();
            String str10 = str9;
            if (m3 == 1835557187) {
                r18Var.N(i37 + 8);
                r18Var.O(1);
                int A = r18Var.A();
                r18Var.O(1);
                if (Objects.equals(str2, str8)) {
                    Object[] objArr = new Object[1];
                    objArr[i36] = Integer.valueOf(A);
                    format = String.format("mhm1.%02X", objArr);
                } else {
                    Object[] objArr2 = new Object[1];
                    objArr2[i36] = Integer.valueOf(A);
                    format = String.format("mha1.%02X", objArr2);
                }
                int H2 = r18Var.H();
                byte[] bArr = new byte[H2];
                str10 = format;
                int i39 = i36;
                r18Var.k(i39, H2, bArr);
                list2 = list2 == null ? xp5.u(bArr) : xp5.v(bArr, (byte[]) list2.get(i39));
            } else if (m3 == 1835557200) {
                r18Var.N(i37 + 8);
                int A2 = r18Var.A();
                if (A2 > 0) {
                    byte[] bArr2 = new byte[A2];
                    r18Var.k(0, A2, bArr2);
                    list2 = list2 == null ? xp5.u(bArr2) : xp5.v((byte[]) list2.get(0), bArr2);
                }
            } else {
                if (m3 == 1702061171) {
                    str3 = str2;
                    i12 = i37;
                    i13 = i34;
                    i14 = i12;
                } else if (z && m3 == 2002876005) {
                    int i40 = r18Var.b;
                    swh.a(null, i40 >= i37);
                    int i41 = i40;
                    while (true) {
                        if (i41 - i37 < m2) {
                            r18Var.N(i41);
                            int m4 = r18Var.m();
                            i33 = i41;
                            swh.a("childAtomSize must be positive", m4 > 0);
                            if (r18Var.m() != 1702061171) {
                                i41 = i33 + m4;
                            }
                        } else {
                            i33 = -1;
                        }
                    }
                    String str11 = str2;
                    i13 = i34;
                    i14 = i33;
                    str3 = str11;
                    i12 = i37;
                } else if (m3 == 1651798644) {
                    r18Var.N(i37 + 8);
                    r18Var.O(i7);
                    i15 = m2;
                    str6 = str2;
                    tz0Var = tz0Var2;
                    str9 = str10;
                    rz0Var = new rz0(r18Var.C(), r18Var.C());
                    i12 = i37;
                    str4 = str8;
                    i16 = 0;
                    i13 = i34;
                    i37 = i12 + i15;
                    i35 = i3;
                    i34 = i13;
                    tz0Var2 = tz0Var;
                    i36 = i16;
                    i11 = i38;
                    str2 = str6;
                    str8 = str4;
                    i7 = 4;
                    i8 = 2;
                } else {
                    str6 = str2;
                    i15 = m2;
                    String str12 = str8;
                    if (m3 == 1684103987) {
                        r18Var.N(i37 + 8);
                        String num = Integer.toString(i4);
                        ue1 ue1Var = new ue1();
                        ue1Var.k(r18Var);
                        int i42 = iArr2[ue1Var.f(i8)];
                        ue1Var.n(8);
                        int i43 = iArr[ue1Var.f(3)];
                        if (ue1Var.f(1) != 0) {
                            i43++;
                        }
                        int i44 = le3.f[ue1Var.f(5)] * 1000;
                        ue1Var.c();
                        r18Var.N(ue1Var.d());
                        vo4 vo4Var = new vo4();
                        vo4Var.a = num;
                        vo4Var.s = ch7.n("audio/ac3");
                        vo4Var.M = i43;
                        vo4Var.O = i42;
                        vo4Var.w = xr3Var2;
                        vo4Var.d = str;
                        vo4Var.i = i44;
                        vo4Var.j = i44;
                        vz0Var.e = new wo4(vo4Var);
                        i13 = i34;
                        list = list2;
                        i12 = i37;
                        i18 = i9;
                        str4 = str12;
                    } else if (m3 == 1684366131) {
                        r18Var.N(i37 + 8);
                        String num2 = Integer.toString(i4);
                        ue1 ue1Var2 = new ue1();
                        ue1Var2.k(r18Var);
                        int f2 = ue1Var2.f(13) * 1000;
                        ue1Var2.n(3);
                        int i45 = iArr2[ue1Var2.f(2)];
                        i12 = i37;
                        ue1Var2.n(10);
                        int i46 = iArr[ue1Var2.f(3)];
                        if (ue1Var2.f(1) != 0) {
                            i46++;
                        }
                        ue1Var2.n(3);
                        int f3 = ue1Var2.f(4);
                        ue1Var2.n(1);
                        if (f3 > 0) {
                            int i47 = i46;
                            ue1Var2.n(6);
                            i46 = ue1Var2.f(1) != 0 ? i47 + 2 : i47;
                            ue1Var2.n(1);
                        }
                        str4 = str12;
                        if (ue1Var2.b() > 7) {
                            ue1Var2.n(7);
                            if (ue1Var2.f(1) != 0) {
                                str7 = "audio/eac3-joc";
                                ue1Var2.c();
                                r18Var.N(ue1Var2.d());
                                vo4 vo4Var2 = new vo4();
                                vo4Var2.a = num2;
                                vo4Var2.s = ch7.n(str7);
                                vo4Var2.M = i46;
                                vo4Var2.O = i45;
                                vo4Var2.w = xr3Var2;
                                vo4Var2.d = str;
                                vo4Var2.j = f2;
                                vz0Var.e = new wo4(vo4Var2);
                                i13 = i34;
                                list = list2;
                                i18 = i9;
                            }
                        }
                        str7 = "audio/eac3";
                        ue1Var2.c();
                        r18Var.N(ue1Var2.d());
                        vo4 vo4Var22 = new vo4();
                        vo4Var22.a = num2;
                        vo4Var22.s = ch7.n(str7);
                        vo4Var22.M = i46;
                        vo4Var22.O = i45;
                        vo4Var22.w = xr3Var2;
                        vo4Var22.d = str;
                        vo4Var22.j = f2;
                        vz0Var.e = new wo4(vo4Var22);
                        i13 = i34;
                        list = list2;
                        i18 = i9;
                    } else {
                        i12 = i37;
                        str4 = str12;
                        if (m3 == 1684103988) {
                            r18Var.N(i12 + 8);
                            String num3 = Integer.toString(i4);
                            ue1 ue1Var3 = new ue1();
                            ue1Var3.k(r18Var);
                            int b = ue1Var3.b();
                            int f4 = ue1Var3.f(3);
                            if (f4 > 1) {
                                throw u18.d("Unsupported AC-4 DSI version: " + f4);
                            }
                            int f5 = ue1Var3.f(7);
                            int i48 = ue1Var3.e() ? 48000 : 44100;
                            ue1Var3.n(4);
                            int f6 = ue1Var3.f(9);
                            if (f5 > 1) {
                                if (f4 == 0) {
                                    throw u18.d("Invalid AC-4 DSI version: " + f4);
                                }
                                if (ue1Var3.e()) {
                                    ue1Var3.n(16);
                                    if (ue1Var3.e()) {
                                        ue1Var3.n(128);
                                    }
                                }
                            }
                            if (f4 == 1) {
                                i20 = f5;
                                if (ue1Var3.b() < 66) {
                                    throw u18.d("Invalid AC-4 DSI bitrate.");
                                }
                                ue1Var3.n(66);
                                ue1Var3.c();
                            } else {
                                i20 = f5;
                            }
                            k4 k4Var = new k4();
                            k4Var.a = true;
                            k4Var.b = -1;
                            k4Var.c = -1;
                            k4Var.d = true;
                            list = list2;
                            k4Var.e = 2;
                            k4Var.f = 1;
                            k4Var.g = 0;
                            int i49 = 0;
                            while (i49 < f6) {
                                if (f4 == 0) {
                                    boolean e2 = ue1Var3.e();
                                    int f7 = ue1Var3.f(5);
                                    i22 = i9;
                                    f = ue1Var3.f(5);
                                    i28 = 0;
                                    z2 = false;
                                    z3 = e2;
                                    i29 = f7;
                                    i30 = 0;
                                } else {
                                    int i50 = f6;
                                    int f8 = ue1Var3.f(8);
                                    i22 = i9;
                                    int f9 = ue1Var3.f(8);
                                    if (f9 == 255) {
                                        f9 = ue1Var3.f(16) + f9;
                                    }
                                    if (f8 > 2) {
                                        ue1Var3.n(f9 << 3);
                                        i49++;
                                        f6 = i50;
                                        i9 = i22;
                                    } else {
                                        int b2 = (b - ue1Var3.b()) / 8;
                                        int i51 = f9;
                                        int f10 = ue1Var3.f(5);
                                        z2 = f10 == 31;
                                        i29 = f10;
                                        f = f8;
                                        i30 = b2;
                                        i28 = i51;
                                        z3 = false;
                                    }
                                }
                                k4Var.f = f;
                                i23 = i10;
                                if (z3 || z2 || i29 != 6) {
                                    i21 = i34;
                                    k4Var.g = ue1Var3.f(3);
                                    if (ue1Var3.e()) {
                                        ue1Var3.n(5);
                                    }
                                    ue1Var3.n(2);
                                    int i52 = 1;
                                    if (f4 == 1 && (f == 1 || f == 2)) {
                                        ue1Var3.n(2);
                                    }
                                    ue1Var3.n(5);
                                    ue1Var3.n(10);
                                    if (f4 == 1) {
                                        if (f > 0) {
                                            k4Var.a = ue1Var3.e();
                                        }
                                        if (k4Var.a) {
                                            if (f != 1) {
                                                i32 = 2;
                                            }
                                            int f11 = ue1Var3.f(5);
                                            if (f11 >= 0 && f11 <= 15) {
                                                k4Var.b = f11;
                                            }
                                            if (f11 < 11 || f11 > 14) {
                                                i32 = 2;
                                            } else {
                                                k4Var.d = ue1Var3.e();
                                                i32 = 2;
                                                k4Var.e = ue1Var3.f(2);
                                            }
                                            ue1Var3.n(24);
                                            i52 = 1;
                                        } else {
                                            i32 = 2;
                                        }
                                        if (f == i52 || f == i32) {
                                            if (ue1Var3.e() && ue1Var3.e()) {
                                                ue1Var3.n(i32);
                                            }
                                            if (ue1Var3.e()) {
                                                ue1Var3.m();
                                                int i53 = 8;
                                                int f12 = ue1Var3.f(8);
                                                i31 = f;
                                                int i54 = 0;
                                                while (i54 < f12) {
                                                    ue1Var3.n(i53);
                                                    i54++;
                                                    i53 = 8;
                                                }
                                                if (z3 && !z2) {
                                                    ue1Var3.m();
                                                    if (i29 == 0 || i29 == 1 || i29 == 2) {
                                                        int i55 = 0;
                                                        if (i31 == 0) {
                                                            while (i55 < 2) {
                                                                vl7.f(ue1Var3, k4Var);
                                                                i55++;
                                                            }
                                                        } else {
                                                            for (int i56 = 2; i55 < i56; i56 = 2) {
                                                                vl7.g(ue1Var3, k4Var);
                                                                i55++;
                                                            }
                                                        }
                                                    } else if (i29 == 3 || i29 == 4) {
                                                        int i57 = 0;
                                                        if (i31 == 0) {
                                                            while (i57 < 3) {
                                                                vl7.f(ue1Var3, k4Var);
                                                                i57++;
                                                            }
                                                        } else {
                                                            for (int i58 = 3; i57 < i58; i58 = 3) {
                                                                vl7.g(ue1Var3, k4Var);
                                                                i57++;
                                                            }
                                                        }
                                                    } else if (i29 != 5) {
                                                        int f13 = ue1Var3.f(7);
                                                        for (int i59 = 0; i59 < f13; i59++) {
                                                            ue1Var3.n(8);
                                                        }
                                                    } else if (i31 == 0) {
                                                        vl7.f(ue1Var3, k4Var);
                                                    } else {
                                                        int f14 = ue1Var3.f(3);
                                                        for (int i60 = 0; i60 < f14 + 2; i60++) {
                                                            vl7.g(ue1Var3, k4Var);
                                                        }
                                                    }
                                                } else if (i31 != 0) {
                                                    vl7.f(ue1Var3, k4Var);
                                                } else {
                                                    vl7.g(ue1Var3, k4Var);
                                                }
                                                ue1Var3.m();
                                                e = ue1Var3.e();
                                            }
                                        }
                                    }
                                    i31 = f;
                                    if (z3) {
                                    }
                                    if (i31 != 0) {
                                    }
                                    ue1Var3.m();
                                    e = ue1Var3.e();
                                } else {
                                    i21 = i34;
                                    i31 = f;
                                    e = true;
                                }
                                if (e) {
                                    int f15 = ue1Var3.f(7);
                                    for (int i61 = 0; i61 < f15; i61++) {
                                        ue1Var3.n(15);
                                    }
                                }
                                if (i31 > 0) {
                                    if (ue1Var3.e()) {
                                        if (ue1Var3.b() < 66) {
                                            throw u18.d("Can't parse bitrate DSI.");
                                        }
                                        ue1Var3.n(66);
                                    }
                                    if (ue1Var3.e()) {
                                        ue1Var3.c();
                                        ue1Var3.o(ue1Var3.f(16));
                                        int f16 = ue1Var3.f(5);
                                        for (int i62 = 0; i62 < f16; i62++) {
                                            ue1Var3.n(3);
                                            ue1Var3.n(8);
                                        }
                                    }
                                }
                                i24 = 8;
                                ue1Var3.c();
                                if (f4 == 1) {
                                    int b3 = ((b - ue1Var3.b()) / 8) - i30;
                                    if (i28 < b3) {
                                        throw u18.d("pres_bytes is smaller than presentation bytes read.");
                                    }
                                    ue1Var3.o(i28 - b3);
                                }
                                if (k4Var.a && k4Var.b == -1) {
                                    throw u18.d("Can't determine channel mode of presentation " + i49);
                                }
                                i25 = 12;
                                if (k4Var.a) {
                                    int i63 = k4Var.c;
                                    int i64 = k4Var.g;
                                    if (i63 > 0) {
                                        int i65 = i63 + 1;
                                        if (i64 == 4 && i65 == 17) {
                                            i65 = 21;
                                        }
                                        i25 = i65;
                                    } else {
                                        if (i64 != 0) {
                                            if (i64 == 1) {
                                                i25 = 6;
                                            } else if (i64 == 2) {
                                                i25 = i24;
                                            } else if (i64 == 3) {
                                                i25 = 10;
                                            } else if (i64 != 4) {
                                                dog.g("Ac4Util", "AC-4 level " + k4Var.g + " has not been defined.");
                                            }
                                        }
                                        i25 = 2;
                                    }
                                } else {
                                    int i66 = k4Var.b;
                                    boolean z6 = k4Var.d;
                                    int i67 = k4Var.e;
                                    switch (i66) {
                                        case 0:
                                            i26 = 11;
                                            i27 = 1;
                                            break;
                                        case 1:
                                            i26 = 11;
                                            i27 = 2;
                                            break;
                                        case 2:
                                            i26 = 11;
                                            i27 = 3;
                                            break;
                                        case 3:
                                            i26 = 11;
                                            i27 = 5;
                                            break;
                                        case 4:
                                            i26 = 11;
                                            i27 = 6;
                                            break;
                                        case 5:
                                        case 7:
                                        case 9:
                                            i26 = 11;
                                            i27 = 7;
                                            break;
                                        case 6:
                                        case 8:
                                        case 10:
                                            i27 = i24;
                                            i26 = 11;
                                            break;
                                        case 11:
                                            i26 = 11;
                                            i27 = 11;
                                            break;
                                        case 12:
                                            i27 = 12;
                                            i26 = 11;
                                            break;
                                        case 13:
                                            i26 = 11;
                                            i27 = 13;
                                            break;
                                        case 14:
                                            i26 = 11;
                                            i27 = 14;
                                            break;
                                        case 15:
                                            i26 = 11;
                                            i27 = 24;
                                            break;
                                        default:
                                            i26 = 11;
                                            i27 = -1;
                                            break;
                                    }
                                    if (i66 == i26 || i66 == 12 || i66 == 13 || i66 == 14) {
                                        if (!z6) {
                                            i27 -= 2;
                                        }
                                        if (i67 == 0) {
                                            i27 -= 4;
                                        } else if (i67 == 1) {
                                            i27 -= 2;
                                        }
                                    }
                                    i25 = i27;
                                }
                                if (i25 > 0) {
                                    throw u18.d("Cannot determine channel count of presentation.");
                                }
                                Object[] objArr3 = {Integer.valueOf(i20), Integer.valueOf(k4Var.f), Integer.valueOf(k4Var.g)};
                                String str13 = ojf.a;
                                String format2 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr3);
                                vo4 vo4Var3 = new vo4();
                                vo4Var3.a = num3;
                                vo4Var3.s = ch7.n("audio/ac4");
                                vo4Var3.M = i25;
                                vo4Var3.O = i48;
                                vo4Var3.w = xr3Var2;
                                vo4Var3.d = str;
                                vo4Var3.k = format2;
                                vz0Var.e = new wo4(vo4Var3);
                                i18 = i22;
                                i17 = i23;
                                i13 = i21;
                            }
                            i21 = i34;
                            i22 = i9;
                            i23 = i10;
                            i24 = 8;
                            i25 = 12;
                            if (k4Var.a) {
                            }
                            if (i25 > 0) {
                            }
                        } else {
                            int i68 = i34;
                            list = list2;
                            int i69 = i9;
                            int i70 = i10;
                            if (m3 == 1684892784) {
                                if (m <= 0) {
                                    throw u18.a("Invalid sample rate for Dolby TrueHD MLP stream: " + m, null);
                                }
                                tz0Var = tz0Var2;
                                str9 = str10;
                                i9 = m;
                                list2 = list;
                                i13 = i68;
                                i16 = 0;
                                i10 = 2;
                            } else if (m3 == 1684305011 || m3 == 1969517683) {
                                i13 = i68;
                                vo4 vo4Var4 = new vo4();
                                vo4Var4.a = Integer.toString(i4);
                                vo4Var4.s = ch7.n(str6);
                                i17 = i70;
                                vo4Var4.M = i17;
                                i18 = i69;
                                vo4Var4.O = i18;
                                vo4Var4.w = xr3Var2;
                                vo4Var4.d = str;
                                vz0Var.e = new wo4(vo4Var4);
                            } else {
                                if (m3 == 1682927731) {
                                    int i71 = i15 - 8;
                                    byte[] bArr3 = a;
                                    byte[] copyOf = Arrays.copyOf(bArr3, bArr3.length + i71);
                                    r18Var.N(i12 + 8);
                                    r18Var.k(bArr3.length, i71, copyOf);
                                    list2 = h6i.a(copyOf);
                                } else if (m3 == 1684425825) {
                                    byte[] bArr4 = new byte[i15 - 8];
                                    bArr4[0] = 102;
                                    bArr4[1] = 76;
                                    bArr4[2] = 97;
                                    bArr4[3] = 67;
                                    r18Var.N(i12 + 12);
                                    r18Var.k(4, i15 - 12, bArr4);
                                    list2 = xp5.u(bArr4);
                                } else if (m3 == 1634492771) {
                                    int i72 = i15 - 12;
                                    byte[] bArr5 = new byte[i72];
                                    r18Var.N(i12 + 12);
                                    r18Var.k(0, i72, bArr5);
                                    byte[] bArr6 = dk2.a;
                                    r18 r18Var2 = new r18(bArr5);
                                    r18Var2.N(5);
                                    int A3 = r18Var2.A();
                                    r18Var2.N(9);
                                    int A4 = r18Var2.A();
                                    r18Var2.N(20);
                                    int[] iArr3 = {r18Var2.E(), A4, A3};
                                    int i73 = iArr3[0];
                                    int i74 = iArr3[1];
                                    int i75 = iArr3[2];
                                    String str14 = ojf.a;
                                    int H3 = ojf.H(i75, ByteOrder.LITTLE_ENDIAN);
                                    if (H3 == 0) {
                                        H3 = -1;
                                    }
                                    str9 = str10;
                                    i38 = H3;
                                    i9 = i73;
                                    i10 = i74;
                                    i13 = i68;
                                    i16 = 0;
                                    tz0Var = tz0Var2;
                                    list2 = xp5.u(bArr5);
                                } else if (m3 == 1767990114) {
                                    r18Var.N(i12 + 9);
                                    int F = r18Var.F();
                                    byte[] bArr7 = new byte[F];
                                    r18Var.k(0, F, bArr7);
                                    byte[] bArr8 = dk2.a;
                                    r18 r18Var3 = new r18(bArr7);
                                    String str15 = null;
                                    String str16 = null;
                                    while (r18Var3.a() > 0 && (str15 == null || str16 == null)) {
                                        int A5 = r18Var3.A();
                                        int i76 = A5 >> 3;
                                        boolean z7 = (A5 & 2) != 0;
                                        boolean z8 = (A5 & 1) != 0;
                                        int F2 = r18Var3.F();
                                        if (i76 > 4 && i76 < 24 && z7) {
                                            do {
                                            } while ((r18Var3.A() & 128) != 0);
                                            for (i19 = 128; (r18Var3.A() & i19) != 0; i19 = 128) {
                                            }
                                        }
                                        if (z8) {
                                            r18Var3.O(r18Var3.F());
                                        }
                                        int i77 = r18Var3.b + F2;
                                        if (i76 == 31) {
                                            r18Var3.O(4);
                                            Object[] objArr4 = {Integer.valueOf(r18Var3.A()), Integer.valueOf(r18Var3.A())};
                                            String str17 = ojf.a;
                                            str15 = String.format(Locale.US, "iamf.%03X.%03X", objArr4);
                                        } else if (i76 == 0) {
                                            while ((r18Var3.A() & 128) != 0) {
                                            }
                                            str16 = r18Var3.y(4, StandardCharsets.UTF_8);
                                            if (str16.equals("mp4a")) {
                                                while ((r18Var3.A() & 128) != 0) {
                                                }
                                                r18Var3.O(2);
                                                ue1 ue1Var4 = new ue1();
                                                ue1Var4.k(r18Var3);
                                                int f17 = ue1Var4.f(5);
                                                if (f17 == 31) {
                                                    f17 = ue1Var4.f(6) + 32;
                                                }
                                                str16 = str16 + ".40." + f17;
                                            }
                                        }
                                        r18Var3.N(i77);
                                    }
                                    str9 = (str15 == null || str16 == null) ? null : tm6.p(str15, ".", str16);
                                    list2 = xp5.u(bArr7);
                                    tz0Var = tz0Var2;
                                    i9 = i69;
                                    i10 = i70;
                                    i13 = i68;
                                    i16 = 0;
                                } else if (m3 == 1885564227) {
                                    r18Var.N(i12 + 12);
                                    ByteOrder byteOrder = (r18Var.A() & 1) != 0 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
                                    int A6 = r18Var.A();
                                    i13 = i68;
                                    int H4 = i13 == 1768973165 ? ojf.H(A6, byteOrder) : i13 == 1718641517 ? ojf.E(A6, byteOrder) : i38;
                                    if (H4 == 0) {
                                        H4 = -1;
                                    }
                                    tz0Var = tz0Var2;
                                    str9 = str10;
                                    i38 = H4;
                                    if (H4 != -1) {
                                        str6 = "audio/raw";
                                    }
                                    list2 = list;
                                    i9 = i69;
                                    i10 = i70;
                                    i16 = 0;
                                } else {
                                    i13 = i68;
                                    i18 = i69;
                                    i17 = i70;
                                }
                                tz0Var = tz0Var2;
                                str9 = str10;
                                i9 = i69;
                                i10 = i70;
                                i13 = i68;
                                i16 = 0;
                            }
                            i37 = i12 + i15;
                            i35 = i3;
                            i34 = i13;
                            tz0Var2 = tz0Var;
                            i36 = i16;
                            i11 = i38;
                            str2 = str6;
                            str8 = str4;
                            i7 = 4;
                            i8 = 2;
                        }
                        tz0Var = tz0Var2;
                        i10 = i17;
                        i9 = i18;
                        list2 = list;
                        i16 = 0;
                        str9 = str10;
                        i37 = i12 + i15;
                        i35 = i3;
                        i34 = i13;
                        tz0Var2 = tz0Var;
                        i36 = i16;
                        i11 = i38;
                        str2 = str6;
                        str8 = str4;
                        i7 = 4;
                        i8 = 2;
                    }
                    i17 = i10;
                    tz0Var = tz0Var2;
                    i10 = i17;
                    i9 = i18;
                    list2 = list;
                    i16 = 0;
                    str9 = str10;
                    i37 = i12 + i15;
                    i35 = i3;
                    i34 = i13;
                    tz0Var2 = tz0Var;
                    i36 = i16;
                    i11 = i38;
                    str2 = str6;
                    str8 = str4;
                    i7 = 4;
                    i8 = 2;
                }
                List list3 = list2;
                i15 = m2;
                str4 = str8;
                int i78 = i9;
                int i79 = i10;
                if (i14 != -1) {
                    tz0Var = c(i14, r18Var);
                    str5 = (String) tz0Var.c;
                    byte[] bArr9 = (byte[]) tz0Var.d;
                    if (bArr9 == null) {
                        i16 = 0;
                        i10 = i79;
                        i9 = i78;
                    } else if ("audio/vorbis".equals(str5)) {
                        up5 up5Var = nxf.a;
                        r18 r18Var4 = new r18(bArr9);
                        r18Var4.O(1);
                        int i80 = 0;
                        while (r18Var4.a() > 0 && r18Var4.j() == 255) {
                            i80 += jq7.d4;
                            r18Var4.O(1);
                        }
                        int A7 = r18Var4.A() + i80;
                        int i81 = 0;
                        while (r18Var4.a() > 0 && r18Var4.j() == 255) {
                            i81 += jq7.d4;
                            r18Var4.O(1);
                        }
                        int A8 = r18Var4.A() + i81;
                        byte[] bArr10 = new byte[A7];
                        int i82 = r18Var4.b;
                        i16 = 0;
                        System.arraycopy(bArr9, i82, bArr10, 0, A7);
                        int i83 = i82 + A7 + A8;
                        int length = bArr9.length - i83;
                        byte[] bArr11 = new byte[length];
                        System.arraycopy(bArr9, i83, bArr11, 0, length);
                        list2 = xp5.v(bArr10, bArr11);
                        i10 = i79;
                        i9 = i78;
                        str9 = str10;
                        str6 = str5;
                        i37 = i12 + i15;
                        i35 = i3;
                        i34 = i13;
                        tz0Var2 = tz0Var;
                        i36 = i16;
                        i11 = i38;
                        str2 = str6;
                        str8 = str4;
                        i7 = 4;
                        i8 = 2;
                    } else {
                        i16 = 0;
                        if ("audio/mp4a-latm".equals(str5)) {
                            g1 j = vm2.j(new ue1(bArr9.length, bArr9), false);
                            i9 = j.a;
                            i10 = j.b;
                            str9 = j.c;
                        } else {
                            i10 = i79;
                            i9 = i78;
                            str9 = str10;
                        }
                        list2 = xp5.u(bArr9);
                        str6 = str5;
                        i37 = i12 + i15;
                        i35 = i3;
                        i34 = i13;
                        tz0Var2 = tz0Var;
                        i36 = i16;
                        i11 = i38;
                        str2 = str6;
                        str8 = str4;
                        i7 = 4;
                        i8 = 2;
                    }
                } else {
                    i16 = 0;
                    tz0Var = tz0Var2;
                    i10 = i79;
                    i9 = i78;
                    str5 = str3;
                }
                list2 = list3;
                str9 = str10;
                str6 = str5;
                i37 = i12 + i15;
                i35 = i3;
                i34 = i13;
                tz0Var2 = tz0Var;
                i36 = i16;
                i11 = i38;
                str2 = str6;
                str8 = str4;
                i7 = 4;
                i8 = 2;
            }
            str9 = str10;
            str6 = str2;
            i15 = m2;
            str4 = str8;
            i12 = i37;
            i16 = 0;
            tz0Var = tz0Var2;
            i13 = i34;
            i37 = i12 + i15;
            i35 = i3;
            i34 = i13;
            tz0Var2 = tz0Var;
            i36 = i16;
            i11 = i38;
            str2 = str6;
            str8 = str4;
            i7 = 4;
            i8 = 2;
        }
        String str18 = str9;
        String str19 = str2;
        List list4 = list2;
        int i84 = i9;
        int i85 = i11;
        int i86 = i10;
        if (((wo4) vz0Var.e) != null || str19 == null) {
            return;
        }
        vo4 vo4Var5 = new vo4();
        vo4Var5.a = Integer.toString(i4);
        vo4Var5.s = ch7.n(str19);
        vo4Var5.k = str18;
        vo4Var5.M = i86;
        vo4Var5.O = i84;
        vo4Var5.P = i85;
        vo4Var5.v = list4;
        vo4Var5.w = xr3Var2;
        vo4Var5.d = str;
        if (tz0Var2 != null) {
            tz0 tz0Var3 = tz0Var2;
            vo4Var5.i = k1i.e(tz0Var3.a);
            vo4Var5.j = k1i.e(tz0Var3.b);
        } else {
            rz0 rz0Var2 = rz0Var;
            if (rz0Var2 != null) {
                vo4Var5.i = k1i.e(rz0Var2.a);
                vo4Var5.j = k1i.e(rz0Var2.b);
            }
        }
        vz0Var.e = new wo4(vo4Var5);
    }

    public static tz0 c(int i, r18 r18Var) {
        r18Var.N(i + 12);
        r18Var.O(1);
        d(r18Var);
        r18Var.O(2);
        int A = r18Var.A();
        if ((A & 128) != 0) {
            r18Var.O(2);
        }
        if ((A & 64) != 0) {
            r18Var.O(r18Var.A());
        }
        if ((A & 32) != 0) {
            r18Var.O(2);
        }
        r18Var.O(1);
        d(r18Var);
        String e = ch7.e(r18Var.A());
        if ("audio/mpeg".equals(e) || "audio/vnd.dts".equals(e) || "audio/vnd.dts.hd".equals(e)) {
            return new tz0(e, null, -1L, -1L);
        }
        r18Var.O(4);
        long C = r18Var.C();
        long C2 = r18Var.C();
        r18Var.O(1);
        int d = d(r18Var);
        long j = C2;
        byte[] bArr = new byte[d];
        r18Var.k(0, d, bArr);
        if (j <= 0) {
            j = -1;
        }
        return new tz0(e, bArr, j, C > 0 ? C : -1L);
    }

    public static int d(r18 r18Var) {
        int A = r18Var.A();
        int i = A & jq7.K1;
        while ((A & 128) == 128) {
            A = r18Var.A();
            i = (i << 7) | (A & jq7.K1);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & jq7.d4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0088, code lost:
    
        r9 = r14.m();
        r10 = r14.m();
        r11 = r11 - 16;
        r12 = new byte[r11];
        r14.k(0, r11, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0097, code lost:
    
        r11 = new yn6(r8, r12, r10, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009d, code lost:
    
        op1.s("Failed to parse metadata entry with key: ", r8, "MetadataUtil");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static tg7 f(qi7 qi7Var) {
        ri7 v = qi7Var.v(1751411826);
        ri7 v2 = qi7Var.v(1801812339);
        ri7 v3 = qi7Var.v(1768715124);
        if (v == null || v2 == null || v3 == null) {
            return null;
        }
        r18 r18Var = v.e;
        r18Var.N(16);
        if (r18Var.m() != 1835299937) {
            return null;
        }
        r18 r18Var2 = v2.e;
        r18Var2.N(12);
        int m = r18Var2.m();
        String[] strArr = new String[m];
        for (int i = 0; i < m; i++) {
            int m2 = r18Var2.m();
            r18Var2.O(4);
            strArr[i] = r18Var2.y(m2 - 8, StandardCharsets.UTF_8);
        }
        r18 r18Var3 = v3.e;
        r18Var3.N(8);
        ArrayList arrayList = new ArrayList();
        while (r18Var3.a() > 8) {
            int i2 = r18Var3.b;
            int m3 = r18Var3.m();
            int m4 = r18Var3.m() - 1;
            if (m4 < 0 || m4 >= m) {
                qm8.q(m4, "Skipped metadata with unknown key index: ", "BoxParsers");
            } else {
                String str = strArr[m4];
                int i3 = i2 + m3;
                while (true) {
                    int i4 = r18Var3.b;
                    if (i4 >= i3) {
                        break;
                    }
                    int m5 = r18Var3.m();
                    if (r18Var3.m() == 1684108385) {
                        break;
                    }
                    r18Var3.N(i4 + m5);
                }
                yn6 yn6Var = null;
                if (yn6Var != null) {
                    arrayList.add(yn6Var);
                }
            }
            r18Var3.N(i2 + m3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new tg7(arrayList);
    }

    public static yi7 g(r18 r18Var) {
        long u;
        long u2;
        r18Var.N(8);
        if (e(r18Var.m()) == 0) {
            u = r18Var.C();
            u2 = r18Var.C();
        } else {
            u = r18Var.u();
            u2 = r18Var.u();
        }
        return new yi7(u, u2, r18Var.C());
    }

    public static Pair h(r18 r18Var, int i, int i2) {
        Integer num;
        j8f j8fVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z;
        int i5 = r18Var.b;
        while (i5 - i < i2) {
            r18Var.N(i5);
            int m = r18Var.m();
            swh.a("childAtomSize must be positive", m > 0);
            if (r18Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    r18Var.N(i6);
                    int m2 = r18Var.m();
                    int m3 = r18Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(r18Var.m());
                    } else if (m3 == 1935894637) {
                        r18Var.O(4);
                        str = r18Var.y(4, StandardCharsets.UTF_8);
                    } else if (m3 == 1935894633) {
                        i8 = i6;
                        i7 = m2;
                    }
                    i6 += m2;
                }
                byte[] bArr = null;
                if ("cenc".equals(str) || "cbc1".equals(str) || "cens".equals(str) || "cbcs".equals(str)) {
                    swh.a("frma atom is mandatory", num3 != null);
                    swh.a("schi atom is mandatory", i8 != -1);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 >= i7) {
                            num = num3;
                            j8fVar = null;
                            break;
                        }
                        r18Var.N(i9);
                        int m4 = r18Var.m();
                        if (r18Var.m() == 1952804451) {
                            int e = e(r18Var.m());
                            r18Var.O(1);
                            if (e == 0) {
                                r18Var.O(1);
                                i4 = 0;
                                i3 = 0;
                            } else {
                                int A = r18Var.A();
                                i3 = A & 15;
                                i4 = (A & 240) >> 4;
                            }
                            if (r18Var.A() == 1) {
                                num2 = num3;
                                z = true;
                            } else {
                                num2 = num3;
                                z = false;
                            }
                            int A2 = r18Var.A();
                            byte[] bArr2 = new byte[16];
                            r18Var.k(0, 16, bArr2);
                            if (z && A2 == 0) {
                                int A3 = r18Var.A();
                                byte[] bArr3 = new byte[A3];
                                r18Var.k(0, A3, bArr3);
                                bArr = bArr3;
                            }
                            num = num2;
                            j8fVar = new j8f(z, str, A2, bArr2, i4, i3, bArr);
                        } else {
                            i9 += m4;
                        }
                    }
                    swh.a("tenc atom is mandatory", j8fVar != null);
                    String str2 = ojf.a;
                    create = Pair.create(num, j8fVar);
                } else {
                    create = null;
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0c55  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0c62  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0c68  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0c5c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static vz0 i(r18 r18Var, yz0 yz0Var, String str, xr3 xr3Var, boolean z) {
        int i;
        xr3 xr3Var2;
        int i2;
        String str2;
        String str3;
        int i3;
        int i4;
        int i5;
        int i6;
        at2 at2Var;
        int i7;
        String str4;
        String str5;
        yz0 yz0Var2;
        int i8;
        String str6;
        int i9;
        String str7;
        int i10;
        int i11;
        int i12;
        f8a f8aVar;
        int i13;
        byte[] bArr;
        int i14;
        int i15;
        String str8;
        pk6 pk6Var;
        String str9;
        int i16;
        int i17;
        int i18;
        int i19;
        xr3 xr3Var3;
        int i20;
        int i21;
        String str10;
        da9 da9Var;
        r18 r18Var2 = r18Var;
        yz0 yz0Var3 = yz0Var;
        String str11 = str;
        int i22 = yz0Var3.a;
        r18Var2.N(12);
        int m = r18Var2.m();
        vz0 vz0Var = new vz0(m);
        int i23 = 0;
        while (i23 < m) {
            int i24 = r18Var2.b;
            int m2 = r18Var2.m();
            String str12 = "childAtomSize must be positive";
            swh.a("childAtomSize must be positive", m2 > 0);
            int m3 = r18Var2.m();
            byte b = 3;
            String str13 = null;
            int i25 = 8;
            if (m3 == 1635148593 || m3 == 1635148595 || m3 == 1701733238 || m3 == 1831958048 || m3 == 1836070006 || m3 == 1752589105 || m3 == 1751479857 || m3 == 1987470129 || m3 == 1987471665 || m3 == 1932670515 || m3 == 1211250227 || m3 == 1748121139 || m3 == 1987063864 || m3 == 1987063865 || m3 == 1635135537 || m3 == 1685479798 || m3 == 1685479729 || m3 == 1685481573 || m3 == 1685481521 || m3 == 1634760241 || m3 == 1684108849 || m3 == 1634743416 || m3 == 1634743400 || m3 == 1634755432 || m3 == 1634755438 || m3 == 1634755443 || m3 == 1634755439) {
                int i26 = m3;
                r18Var2.N(i24 + 16);
                r18Var2.O(16);
                int H = r18Var2.H();
                int H2 = r18Var2.H();
                r18Var2.O(50);
                int i27 = r18Var2.b;
                if (i26 == 1701733238) {
                    Pair h = h(r18Var2, i24, m2);
                    if (h != null) {
                        int intValue = ((Integer) h.first).intValue();
                        xr3Var3 = xr3Var == null ? null : xr3Var.a(((j8f) h.second).b);
                        ((j8f[]) vz0Var.d)[i23] = (j8f) h.second;
                        i26 = intValue;
                    } else {
                        xr3Var3 = xr3Var;
                    }
                    r18Var2.N(i27);
                    i = i26;
                    xr3Var2 = xr3Var3;
                } else {
                    i = i26;
                    xr3Var2 = xr3Var;
                }
                i2 = i24;
                if (i == 1831958048) {
                    str2 = "video/mpeg";
                } else {
                    if (i == 1211250227) {
                        str3 = "video/3gpp";
                    } else if (i == 1634743416 || i == 1634743400 || i == 1634755432 || i == 1634755438 || i == 1634755443 || i == 1634755439) {
                        str2 = "video/prores";
                    } else {
                        str3 = null;
                    }
                    xr3 xr3Var4 = xr3Var2;
                    i3 = i23;
                    i4 = i22;
                    i5 = i27;
                    i6 = m;
                    f8a f8aVar2 = null;
                    List list = null;
                    String str14 = null;
                    byte[] bArr2 = null;
                    ByteBuffer byteBuffer = null;
                    at2Var = null;
                    rz0 rz0Var = null;
                    tz0 tz0Var = null;
                    int i28 = 8;
                    int i29 = 8;
                    String str15 = str3;
                    float f = 1.0f;
                    int i30 = -1;
                    int i31 = -1;
                    int i32 = -1;
                    int i33 = -1;
                    boolean z2 = false;
                    int i34 = -1;
                    int i35 = -1;
                    int i36 = -1;
                    int i37 = -1;
                    while (i5 - i2 < m2) {
                        r18Var2.N(i5);
                        int i38 = r18Var2.b;
                        int i39 = i5;
                        int m4 = r18Var2.m();
                        if (m4 == 0 && r18Var2.b - i2 == m2) {
                            break;
                        }
                        swh.a(str12, m4 > 0);
                        int m5 = r18Var2.m();
                        int i40 = m2;
                        if (m5 == 1635148611) {
                            swh.a(str13, str15 == null);
                            r18Var2.N(i38 + 8);
                            fe0 a2 = fe0.a(r18Var2);
                            list = a2.a;
                            vz0Var.c = a2.b;
                            float f2 = !z2 ? a2.k : f;
                            String str16 = a2.l;
                            int i41 = a2.j;
                            i33 = a2.g;
                            int i42 = a2.h;
                            int i43 = a2.i;
                            int i44 = a2.e;
                            i10 = a2.f;
                            f8aVar = f8aVar2;
                            str6 = str12;
                            f = f2;
                            i8 = i43;
                            i34 = i41;
                            i9 = i44;
                            i11 = i;
                            str15 = "video/avc";
                            str14 = str16;
                            i32 = i42;
                            i12 = i25;
                        } else {
                            int i45 = i;
                            if (m5 == 1752589123) {
                                swh.a(null, str15 == null);
                                r18Var2.N(i38 + 8);
                                ph5 a3 = ph5.a(r18Var2, false, null);
                                list = a3.a;
                                vz0Var.c = a3.b;
                                float f3 = !z2 ? a3.l : f;
                                int i46 = a3.m;
                                int i47 = a3.c;
                                String str17 = a3.n;
                                int i48 = a3.k;
                                if (i48 != -1) {
                                    i30 = i48;
                                }
                                int i49 = a3.d;
                                int i50 = a3.e;
                                int i51 = a3.h;
                                int i52 = a3.i;
                                int i53 = i30;
                                int i54 = a3.j;
                                int i55 = a3.f;
                                i10 = a3.g;
                                str6 = str12;
                                i37 = i49;
                                f = f3;
                                i36 = i50;
                                i33 = i51;
                                i32 = i52;
                                i12 = i25;
                                i30 = i53;
                                i8 = i54;
                                i9 = i55;
                                i11 = i45;
                                i35 = i47;
                                f8aVar = a3.o;
                                str14 = str17;
                                i34 = i46;
                                str15 = "video/hevc";
                            } else {
                                int i56 = i30;
                                if (m5 == 1818785347) {
                                    swh.a("lhvC must follow hvcC atom", "video/hevc".equals(str15));
                                    swh.a("must have at least two layers", f8aVar2 != null && ((xp5) f8aVar2.a).size() >= 2);
                                    r18Var2.N(i38 + 8);
                                    f8aVar2.getClass();
                                    ph5 a4 = ph5.a(r18Var2, true, f8aVar2);
                                    swh.a("nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms", vz0Var.c == a4.b);
                                    int i57 = a4.h;
                                    if (i57 != -1) {
                                        swh.a("colorSpace must be the same for both views", i33 == i57);
                                    }
                                    int i58 = a4.i;
                                    if (i58 != -1) {
                                        swh.a("colorRange must be the same for both views", i32 == i58);
                                    }
                                    int i59 = a4.j;
                                    if (i59 != -1) {
                                        swh.a("colorTransfer must be the same for both views", i31 == i59);
                                    }
                                    swh.a("bitdepthLuma must be the same for both views", i28 == a4.f);
                                    swh.a("bitdepthChroma must be the same for both views", i29 == a4.g);
                                    if (list != null) {
                                        vp5 p = xp5.p();
                                        p.d(list);
                                        p.d(a4.a);
                                        list = p.g();
                                    } else {
                                        swh.a("initializationData must be already set from hvcC atom", false);
                                    }
                                    str14 = a4.n;
                                    str15 = "video/mv-hevc";
                                    i8 = i31;
                                    str6 = str12;
                                    i9 = i28;
                                    i10 = i29;
                                    i12 = i25;
                                    i30 = i56;
                                } else {
                                    if (m5 == 1987470147) {
                                        swh.a(null, str15 == null);
                                        r18Var2.N(i38 + 8);
                                        try {
                                            if (r18Var2.m() != 0) {
                                                throw u18.a("Unsupported VVC version", null);
                                            }
                                            int A = r18Var2.A();
                                            int i60 = (A >> 1) & 3;
                                            boolean z3 = (A & 1) != 0;
                                            int i61 = i60 + 1;
                                            str9 = "L";
                                            if (z3) {
                                                r18Var2.O(1);
                                                int A2 = (r18Var2.A() >> 4) & 7;
                                                i17 = (r18Var2.A() >> 5) & 7;
                                                int A3 = r18Var2.A() & 63;
                                                int A4 = r18Var2.A();
                                                int i62 = (A4 >> 1) & jq7.K1;
                                                str9 = (A4 & 1) != 0 ? "H" : "L";
                                                i18 = r18Var2.A();
                                                r18Var2.O(A3);
                                                int i63 = 1;
                                                if (A2 > 1) {
                                                    int A5 = r18Var2.A();
                                                    int i64 = 0;
                                                    while (i64 < A2 - 1) {
                                                        if (((A5 >> (7 - i64)) & i63) != 0) {
                                                            r18Var2.O(i63);
                                                        }
                                                        i64++;
                                                        i63 = 1;
                                                    }
                                                }
                                                r18Var2.O(r18Var2.A() << 2);
                                                r18Var2.O(6);
                                                i16 = i62;
                                            } else {
                                                i16 = 0;
                                                i17 = 0;
                                                i18 = 0;
                                            }
                                            int A6 = r18Var2.A();
                                            int i65 = r18Var2.b;
                                            int i66 = i32;
                                            int i67 = i17;
                                            int i68 = 0;
                                            int i69 = 0;
                                            while (true) {
                                                i19 = 13;
                                                if (i69 >= A6) {
                                                    break;
                                                }
                                                int i70 = i69;
                                                int A7 = r18Var2.A() & 31;
                                                int H3 = (A7 == 13 || A7 == 12) ? 1 : r18Var2.H();
                                                int i71 = 0;
                                                while (i71 < H3) {
                                                    int i72 = i68;
                                                    int H4 = r18Var2.H();
                                                    r18Var2.O(H4);
                                                    i71++;
                                                    i68 = H4 + 4 + i72;
                                                }
                                                i69 = i70 + 1;
                                            }
                                            r18Var2.N(i65);
                                            byte[] bArr3 = new byte[i68];
                                            int i73 = 0;
                                            int i74 = 0;
                                            while (i73 < A6) {
                                                int i75 = A6;
                                                int A8 = r18Var2.A() & 31;
                                                int H5 = (A8 == i19 || A8 == 12) ? 1 : r18Var2.H();
                                                int i76 = 0;
                                                while (i76 < H5) {
                                                    int i77 = H5;
                                                    int H6 = r18Var2.H();
                                                    System.arraycopy(dpg.a, 0, bArr3, i74, 4);
                                                    int i78 = i74 + 4;
                                                    r18Var2.k(i78, H6, bArr3);
                                                    i74 = i78 + H6;
                                                    i76++;
                                                    H5 = i77;
                                                    i73 = i73;
                                                    i31 = i31;
                                                }
                                                i73++;
                                                A6 = i75;
                                                i19 = 13;
                                            }
                                            i8 = i31;
                                            Locale locale = Locale.US;
                                            String str18 = "vvc1." + i16 + "." + str9 + i18;
                                            list = xp5.u(bArr3);
                                            int i79 = i67 + 8;
                                            vz0Var.c = i61;
                                            str14 = str18;
                                            i9 = i79;
                                            i10 = i9;
                                            str15 = "video/vvc";
                                            str6 = str12;
                                            i12 = i25;
                                            i30 = i56;
                                            i32 = i66;
                                            i34 = 16;
                                        } catch (ArrayIndexOutOfBoundsException e) {
                                            throw u18.a("Error parsing VVC configuration", e);
                                        }
                                    } else {
                                        int i80 = 2;
                                        i8 = i31;
                                        int i81 = i32;
                                        if (m5 == 1986361461) {
                                            r18Var2.N(i38 + 8);
                                            int i82 = r18Var2.b;
                                            pk6 pk6Var2 = null;
                                            while (i82 - i38 < m4) {
                                                r18Var2.N(i82);
                                                int m6 = r18Var2.m();
                                                swh.a(str12, m6 > 0);
                                                if (r18Var2.m() == 1702454643) {
                                                    r18Var2.N(i82 + 8);
                                                    int i83 = r18Var2.b;
                                                    while (true) {
                                                        if (i83 - i82 >= m6) {
                                                            i15 = i82;
                                                            str8 = str12;
                                                            pk6Var = null;
                                                            break;
                                                        }
                                                        r18Var2.N(i83);
                                                        int m7 = r18Var2.m();
                                                        swh.a(str12, m7 > 0);
                                                        if (r18Var2.m() == 1937011305) {
                                                            r18Var2.O(4);
                                                            int A9 = r18Var2.A();
                                                            i15 = i82;
                                                            str8 = str12;
                                                            pk6Var = new pk6(new f20((A9 & 1) == 1, (A9 & 2) == i80, (A9 & 8) == i25), (byte) 10);
                                                        } else {
                                                            i83 += m7;
                                                            i25 = 8;
                                                            i80 = 2;
                                                        }
                                                    }
                                                    pk6Var2 = pk6Var;
                                                } else {
                                                    i15 = i82;
                                                    str8 = str12;
                                                }
                                                i82 = i15 + m6;
                                                str12 = str8;
                                                i25 = 8;
                                                i80 = 2;
                                            }
                                            str6 = str12;
                                            yhg yhgVar = pk6Var2 == null ? null : new yhg(pk6Var2, (byte) 11);
                                            if (yhgVar != null) {
                                                f20 f20Var = (f20) ((pk6) yhgVar.b).b;
                                                boolean z4 = f20Var.c;
                                                if (f8aVar2 == null || ((xp5) f8aVar2.a).size() < 2) {
                                                    i30 = i56;
                                                    if (i30 == -1) {
                                                        i30 = z4 ? 5 : 4;
                                                    }
                                                    i9 = i28;
                                                    i10 = i29;
                                                    i11 = i45;
                                                    i32 = i81;
                                                    i12 = 8;
                                                    f8aVar = f8aVar2;
                                                } else {
                                                    swh.a("both eye views must be marked as available", f20Var.a && f20Var.b);
                                                    swh.a("for MV-HEVC, eye_views_reversed must be set to false", !z4);
                                                }
                                            }
                                            i30 = i56;
                                            i9 = i28;
                                            i10 = i29;
                                            i11 = i45;
                                            i32 = i81;
                                            i12 = 8;
                                            f8aVar = f8aVar2;
                                        } else {
                                            str6 = str12;
                                            i30 = i56;
                                            if (m5 == 1685480259 || m5 == 1685485123 || m5 == 1685485379) {
                                                i9 = i28;
                                                str7 = str15;
                                                i10 = i29;
                                                i11 = i45;
                                                i12 = 8;
                                                f8aVar = f8aVar2;
                                                i8 = i8;
                                                at2Var = at2.a(r18Var2);
                                            } else {
                                                if (m5 == 1987076931) {
                                                    swh.a(null, str15 == null);
                                                    String str19 = i45 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                                    r18Var2.N(i38 + 12);
                                                    byte A10 = (byte) r18Var2.A();
                                                    byte A11 = (byte) r18Var2.A();
                                                    int A12 = r18Var2.A();
                                                    int i84 = A12 >> 4;
                                                    byte b2 = (byte) ((A12 >> 1) & 7);
                                                    if (str19.equals("video/x-vnd.on2.vp9")) {
                                                        byte[] bArr4 = dk2.a;
                                                        byte[] bArr5 = new byte[12];
                                                        bArr5[0] = 1;
                                                        bArr5[1] = 1;
                                                        bArr5[2] = A10;
                                                        bArr5[b] = 2;
                                                        bArr5[4] = 1;
                                                        bArr5[5] = A11;
                                                        bArr5[6] = b;
                                                        bArr5[7] = 1;
                                                        bArr5[8] = (byte) i84;
                                                        bArr5[9] = 4;
                                                        bArr5[10] = 1;
                                                        bArr5[11] = b2;
                                                        list = xp5.u(bArr5);
                                                    }
                                                    boolean z5 = (A12 & 1) != 0;
                                                    int A13 = r18Var2.A();
                                                    int A14 = r18Var2.A();
                                                    int i85 = nl2.i(A13);
                                                    int i86 = z5 ? 1 : 2;
                                                    i8 = nl2.j(A14);
                                                    f8aVar = f8aVar2;
                                                    i11 = i45;
                                                    i33 = i85;
                                                    i9 = i84;
                                                    i10 = i9;
                                                    i32 = i86;
                                                    str15 = str19;
                                                } else if (m5 == 1635135811) {
                                                    int i87 = m4 - 8;
                                                    byte[] bArr6 = new byte[i87];
                                                    r18Var2.k(0, i87, bArr6);
                                                    list = xp5.u(bArr6);
                                                    sc0 b3 = sc0.b(bArr6);
                                                    if (b3 != null) {
                                                        i28 = b3.a;
                                                        i33 = b3.b;
                                                        i32 = b3.c;
                                                        i14 = b3.d;
                                                        str14 = b3.e;
                                                        i29 = i28;
                                                    } else {
                                                        i32 = i81;
                                                        i14 = i8;
                                                    }
                                                    str15 = "video/av01";
                                                    f8aVar = f8aVar2;
                                                    i11 = i45;
                                                    i9 = i28;
                                                    i8 = i14;
                                                    i10 = i29;
                                                } else {
                                                    if (m5 == 1668050025) {
                                                        ByteBuffer order = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                                        order.position(21);
                                                        order.putShort(r18Var2.x());
                                                        order.putShort(r18Var2.x());
                                                        byteBuffer = order;
                                                        f8aVar = f8aVar2;
                                                        i11 = i45;
                                                        i9 = i28;
                                                        i10 = i29;
                                                    } else {
                                                        if (m5 == 1835295606) {
                                                            ByteBuffer order2 = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                                            short x = r18Var2.x();
                                                            short x2 = r18Var2.x();
                                                            short x3 = r18Var2.x();
                                                            short x4 = r18Var2.x();
                                                            f8aVar = f8aVar2;
                                                            short x5 = r18Var2.x();
                                                            i11 = i45;
                                                            short x6 = r18Var2.x();
                                                            i9 = i28;
                                                            short x7 = r18Var2.x();
                                                            str7 = str15;
                                                            short x8 = r18Var2.x();
                                                            long C = r18Var2.C();
                                                            long C2 = r18Var2.C();
                                                            i10 = i29;
                                                            order2.position(1);
                                                            order2.putShort(x5);
                                                            order2.putShort(x6);
                                                            order2.putShort(x);
                                                            order2.putShort(x2);
                                                            order2.putShort(x3);
                                                            order2.putShort(x4);
                                                            order2.putShort(x7);
                                                            order2.putShort(x8);
                                                            order2.putShort((short) (C / 10000));
                                                            order2.putShort((short) (C2 / 10000));
                                                            byteBuffer = order2;
                                                        } else {
                                                            f8aVar = f8aVar2;
                                                            i11 = i45;
                                                            i9 = i28;
                                                            str7 = str15;
                                                            i10 = i29;
                                                            if (m5 == 1681012275) {
                                                                swh.a(null, str7 == null);
                                                                str15 = "video/3gpp";
                                                            } else if (m5 == 1702061171) {
                                                                swh.a(null, str7 == null);
                                                                tz0 c = c(i38, r18Var2);
                                                                String str20 = (String) c.c;
                                                                byte[] bArr7 = (byte[]) c.d;
                                                                if (bArr7 != null) {
                                                                    list = xp5.u(bArr7);
                                                                }
                                                                tz0Var = c;
                                                                str15 = str20;
                                                            } else if (m5 == 1651798644) {
                                                                r18Var2.N(i38 + 8);
                                                                r18Var2.O(4);
                                                                rz0Var = new rz0(r18Var2.C(), r18Var2.C());
                                                            } else if (m5 == 1885434736) {
                                                                r18Var2.N(i38 + 8);
                                                                f = r18Var2.E() / r18Var2.E();
                                                                i32 = i81;
                                                                str15 = str7;
                                                                i12 = 8;
                                                                z2 = true;
                                                            } else if (m5 == 1937126244) {
                                                                int i88 = i38 + 8;
                                                                while (true) {
                                                                    if (i88 - i38 >= m4) {
                                                                        bArr = null;
                                                                        break;
                                                                    }
                                                                    r18Var2.N(i88);
                                                                    int m8 = r18Var2.m();
                                                                    if (r18Var2.m() == 1886547818) {
                                                                        bArr = Arrays.copyOfRange(r18Var2.a, i88, m8 + i88);
                                                                        break;
                                                                    }
                                                                    i88 += m8;
                                                                }
                                                                bArr2 = bArr;
                                                            } else if (m5 == 1936995172) {
                                                                int A15 = r18Var2.A();
                                                                byte b4 = b;
                                                                r18Var2.O(b4);
                                                                if (A15 == 0) {
                                                                    int A16 = r18Var2.A();
                                                                    if (A16 == 0) {
                                                                        i30 = 0;
                                                                    } else if (A16 == 1) {
                                                                        i30 = 1;
                                                                    } else if (A16 == 2) {
                                                                        i30 = 2;
                                                                    } else if (A16 == b4) {
                                                                        i30 = 3;
                                                                    }
                                                                }
                                                                i32 = i81;
                                                                str15 = str7;
                                                                i12 = 8;
                                                                b = 3;
                                                            } else if (m5 == 1634760259) {
                                                                int i89 = m4 - 12;
                                                                byte[] bArr8 = new byte[i89];
                                                                r18Var2.N(i38 + 12);
                                                                r18Var2.k(0, i89, bArr8);
                                                                byte[] bArr9 = dk2.a;
                                                                d7i.c(i89, "Invalid APV CSD length: %s", i89 >= 17);
                                                                byte b5 = bArr8[0];
                                                                d7i.c(b5, "Invalid APV CSD version: %s", b5 == 1);
                                                                int i90 = bArr8[5] & 255;
                                                                int i91 = bArr8[6] & 255;
                                                                int i92 = bArr8[7] & 255;
                                                                String str21 = ojf.a;
                                                                Locale locale2 = Locale.US;
                                                                StringBuilder p2 = sr2.p("apv1.apvf", i90, ".apvl", i91, ".apvb");
                                                                p2.append(i92);
                                                                str14 = p2.toString();
                                                                list = xp5.u(bArr8);
                                                                r18 r18Var3 = new r18(bArr8);
                                                                ue1 ue1Var = new ue1(i89, bArr8);
                                                                b = 3;
                                                                ue1Var.l(r18Var3.b << 3);
                                                                ue1Var.o(1);
                                                                i12 = 8;
                                                                int f4 = ue1Var.f(8);
                                                                int i93 = 0;
                                                                int i94 = -1;
                                                                int i95 = -1;
                                                                int i96 = -1;
                                                                int i97 = -1;
                                                                int i98 = -1;
                                                                while (i93 < f4) {
                                                                    ue1Var.o(1);
                                                                    int f5 = ue1Var.f(8);
                                                                    int i99 = i98;
                                                                    int i100 = i97;
                                                                    int i101 = i96;
                                                                    int i102 = i95;
                                                                    int i103 = i94;
                                                                    int i104 = 0;
                                                                    while (i104 < f5) {
                                                                        ue1Var.n(6);
                                                                        boolean e2 = ue1Var.e();
                                                                        ue1Var.m();
                                                                        ue1Var.o(11);
                                                                        ue1Var.n(4);
                                                                        i99 = ue1Var.f(4) + 8;
                                                                        ue1Var.o(1);
                                                                        if (e2) {
                                                                            int f6 = ue1Var.f(8);
                                                                            int f7 = ue1Var.f(8);
                                                                            ue1Var.o(1);
                                                                            boolean e3 = ue1Var.e();
                                                                            int i105 = nl2.i(f6);
                                                                            i101 = e3 ? 1 : 2;
                                                                            i100 = i105;
                                                                            i103 = nl2.j(f7);
                                                                        }
                                                                        i104++;
                                                                        i102 = i99;
                                                                    }
                                                                    i93++;
                                                                    i94 = i103;
                                                                    i95 = i102;
                                                                    i96 = i101;
                                                                    i97 = i100;
                                                                    i98 = i99;
                                                                }
                                                                str15 = "video/apv";
                                                                i8 = i94;
                                                                i9 = i95;
                                                                i32 = i96;
                                                                i33 = i97;
                                                                i10 = i98;
                                                            } else {
                                                                i12 = 8;
                                                                b = 3;
                                                                if (m5 == 1668246642 && i33 == -1) {
                                                                    i13 = i8;
                                                                    if (i13 == -1) {
                                                                        int m9 = r18Var2.m();
                                                                        if (m9 == 1852009592 || m9 == 1852009571) {
                                                                            int H7 = r18Var2.H();
                                                                            int H8 = r18Var2.H();
                                                                            r18Var2.O(2);
                                                                            boolean z6 = m4 == 19 && (r18Var2.A() & 128) != 0;
                                                                            int i106 = nl2.i(H7);
                                                                            int i107 = z6 ? 1 : 2;
                                                                            i8 = nl2.j(H8);
                                                                            i32 = i107;
                                                                            str15 = str7;
                                                                            i33 = i106;
                                                                        } else {
                                                                            dog.g("BoxParsers", "Unsupported color type: ".concat(xv5.e(m9)));
                                                                        }
                                                                    }
                                                                } else {
                                                                    i13 = i8;
                                                                }
                                                                i8 = i13;
                                                            }
                                                        }
                                                        i32 = i81;
                                                        str15 = str7;
                                                    }
                                                    i32 = i81;
                                                }
                                                i12 = 8;
                                            }
                                            i32 = i81;
                                            str15 = str7;
                                        }
                                    }
                                }
                                i11 = i45;
                                f8aVar = f8aVar2;
                            }
                        }
                        i5 = i39 + m4;
                        i25 = i12;
                        m2 = i40;
                        f8aVar2 = f8aVar;
                        i = i11;
                        i31 = i8;
                        i28 = i9;
                        str12 = str6;
                        i29 = i10;
                        str13 = null;
                    }
                    i7 = m2;
                    int i108 = i31;
                    int i109 = i28;
                    int i110 = i32;
                    String str22 = str15;
                    int i111 = i29;
                    if (at2Var == null) {
                        str4 = at2Var.a;
                        str5 = "video/dolby-vision";
                    } else {
                        str4 = str14;
                        str5 = str22;
                    }
                    if (str5 != null) {
                        yz0Var2 = yz0Var;
                        str11 = str;
                    } else {
                        vo4 vo4Var = new vo4();
                        vo4Var.a = Integer.toString(i4);
                        vo4Var.s = ch7.n(str5);
                        vo4Var.k = str4;
                        vo4Var.z = H;
                        vo4Var.A = H2;
                        vo4Var.C = i37;
                        vo4Var.D = i36;
                        vo4Var.H = f;
                        yz0Var2 = yz0Var;
                        vo4Var.F = yz0Var2.c;
                        vo4Var.G = yz0Var2.d;
                        vo4Var.I = bArr2;
                        vo4Var.J = i30;
                        vo4Var.v = list;
                        vo4Var.u = i34;
                        vo4Var.L = i35;
                        vo4Var.w = xr3Var4;
                        str11 = str;
                        vo4Var.d = str11;
                        vo4Var.K = new nl2(i33, i110, i108, byteBuffer != null ? byteBuffer.array() : null, i109, i111);
                        rz0 rz0Var2 = rz0Var;
                        if (rz0Var2 != null) {
                            vo4Var.i = k1i.e(rz0Var2.a);
                            vo4Var.j = k1i.e(rz0Var2.b);
                        } else {
                            tz0 tz0Var2 = tz0Var;
                            if (tz0Var2 != null) {
                                vo4Var.i = k1i.e(tz0Var2.a);
                                vo4Var.j = k1i.e(tz0Var2.b);
                            }
                        }
                        vz0Var.e = new wo4(vo4Var);
                    }
                }
                str3 = str2;
                xr3 xr3Var42 = xr3Var2;
                i3 = i23;
                i4 = i22;
                i5 = i27;
                i6 = m;
                f8a f8aVar22 = null;
                List list2 = null;
                String str142 = null;
                byte[] bArr22 = null;
                ByteBuffer byteBuffer2 = null;
                at2Var = null;
                rz0 rz0Var3 = null;
                tz0 tz0Var3 = null;
                int i282 = 8;
                int i292 = 8;
                String str152 = str3;
                float f8 = 1.0f;
                int i302 = -1;
                int i312 = -1;
                int i322 = -1;
                int i332 = -1;
                boolean z22 = false;
                int i342 = -1;
                int i352 = -1;
                int i362 = -1;
                int i372 = -1;
                while (i5 - i2 < m2) {
                }
                i7 = m2;
                int i1082 = i312;
                int i1092 = i282;
                int i1102 = i322;
                String str222 = str152;
                int i1112 = i292;
                if (at2Var == null) {
                }
                if (str5 != null) {
                }
            } else {
                if (m3 == 1836069985 || m3 == 1701733217 || m3 == 1633889587 || m3 == 1700998451 || m3 == 1633889588 || m3 == 1835823201 || m3 == 1685353315 || m3 == 1685353317 || m3 == 1685353320 || m3 == 1685353324 || m3 == 1685353336 || m3 == 1935764850 || m3 == 1935767394 || m3 == 1819304813 || m3 == 1936684916 || m3 == 1953984371 || m3 == 778924082 || m3 == 778924083 || m3 == 1835557169 || m3 == 1835560241 || m3 == 1634492771 || m3 == 1634492791 || m3 == 1970037111 || m3 == 1332770163 || m3 == 1716281667 || m3 == 1767992678 || m3 == 1768973165 || m3 == 1718641517) {
                    r18Var2 = r18Var;
                    i24 = i24;
                    m2 = m2;
                    b(r18Var2, m3, i24, m2, yz0Var3.a, str11, z, xr3Var, vz0Var, i23);
                    str11 = str;
                } else if (m3 == 1414810956 || m3 == 1954034535 || m3 == 2004251764 || m3 == 1937010800 || m3 == 1664495672 || m3 == 1836070003 || m3 == 1952807028) {
                    r18Var2.N(i24 + 16);
                    String str23 = "application/ttml+xml";
                    long j = Long.MAX_VALUE;
                    if (m3 != 1414810956) {
                        if (m3 == 1954034535) {
                            int i112 = m2 - 16;
                            byte[] bArr10 = new byte[i112];
                            r18Var2.k(0, i112, bArr10);
                            da9Var = xp5.u(bArr10);
                            str23 = "application/x-quicktime-tx3g";
                            i20 = i24;
                            i21 = m2;
                        } else if (m3 == 2004251764) {
                            str23 = "application/x-mp4-vtt";
                        } else if (m3 == 1937010800) {
                            j = 0;
                        } else if (m3 == 1664495672) {
                            vz0Var.b = true;
                            str23 = "application/x-mp4-cea-608";
                        } else if (m3 == 1836070003) {
                            int i113 = r18Var2.b;
                            r18Var2.O(4);
                            if (r18Var2.m() == 1702061171) {
                                byte[] bArr11 = (byte[]) c(i113, r18Var2).d;
                                if (bArr11 == null || bArr11.length != 64) {
                                    i20 = i24;
                                    i21 = m2;
                                    r18Var2 = r18Var;
                                    i3 = i23;
                                    yz0Var2 = yz0Var3;
                                    i4 = i22;
                                    i6 = m;
                                    i2 = i20;
                                    i7 = i21;
                                } else {
                                    int i114 = yz0Var3.e;
                                    int i115 = yz0Var3.f;
                                    d7i.q(bArr11.length == 64);
                                    ArrayList arrayList = new ArrayList(16);
                                    int i116 = 0;
                                    while (i116 < bArr11.length - 3) {
                                        byte[] bArr12 = bArr11;
                                        int d = k1i.d(bArr11[i116], bArr11[i116 + 1], bArr11[i116 + 2], bArr12[i116 + 3]);
                                        int i117 = (d >> 16) & jq7.d4;
                                        int i118 = ((d >> 8) & jq7.d4) - 128;
                                        int i119 = (d & jq7.d4) - 128;
                                        arrayList.add(String.format("%06x", Integer.valueOf((ojf.j(s98.f(i118, 14075, 10000, i117), 0, jq7.d4) << 16) | (ojf.j((i117 - ((i119 * 3455) / 10000)) - ((i118 * 7169) / 10000), 0, jq7.d4) << 8) | ojf.j(s98.f(i119, 17790, 10000, i117), 0, jq7.d4))));
                                        i116 += 4;
                                        bArr11 = bArr12;
                                        i24 = i24;
                                        m2 = m2;
                                    }
                                    i20 = i24;
                                    i21 = m2;
                                    StringBuilder p3 = sr2.p("size: ", i114, "x", i115, "\npalette: ");
                                    se3 se3Var = new se3(", ");
                                    Iterator it = arrayList.iterator();
                                    StringBuilder sb = new StringBuilder();
                                    se3Var.U(sb, it);
                                    p3.append(sb.toString());
                                    p3.append("\n");
                                    String sb2 = p3.toString();
                                    String str24 = ojf.a;
                                    da9Var = xp5.u(sb2.getBytes(StandardCharsets.UTF_8));
                                    str10 = "application/vobsub";
                                }
                            } else {
                                i20 = i24;
                                i21 = m2;
                                str10 = null;
                                da9Var = null;
                            }
                            str23 = str10;
                        } else {
                            i20 = i24;
                            i21 = m2;
                            if (m3 != 1952807028) {
                                fce.a();
                                return null;
                            }
                            str23 = "text/x-unknown";
                            da9Var = null;
                        }
                        long j2 = j;
                        if (str23 != null) {
                            vo4 vo4Var2 = new vo4();
                            vo4Var2.a = Integer.toString(i22);
                            vo4Var2.s = ch7.n(str23);
                            vo4Var2.d = str11;
                            vo4Var2.x = j2;
                            vo4Var2.v = da9Var;
                            vz0Var.e = new wo4(vo4Var2);
                        }
                        r18Var2 = r18Var;
                        i3 = i23;
                        yz0Var2 = yz0Var3;
                        i4 = i22;
                        i6 = m;
                        i2 = i20;
                        i7 = i21;
                    }
                    i20 = i24;
                    i21 = m2;
                    da9Var = null;
                    long j22 = j;
                    if (str23 != null) {
                    }
                    r18Var2 = r18Var;
                    i3 = i23;
                    yz0Var2 = yz0Var3;
                    i4 = i22;
                    i6 = m;
                    i2 = i20;
                    i7 = i21;
                } else if (m3 == 1835365492 || m3 == 1769222965) {
                    r18Var2.N(i24 + 16);
                    if (m3 == 1835365492) {
                        r18Var2.v();
                        String v = r18Var2.v();
                        if (v != null) {
                            vo4 vo4Var3 = new vo4();
                            vo4Var3.a = Integer.toString(i22);
                            vo4Var3.s = ch7.n(v);
                            vz0Var.e = new wo4(vo4Var3);
                        }
                    } else if (m3 == 1769222965) {
                        int A17 = r18Var2.A();
                        byte[] bArr13 = new byte[A17];
                        r18Var2.k(0, A17, bArr13);
                        vo4 vo4Var4 = new vo4();
                        vo4Var4.a = Integer.toString(i22);
                        vo4Var4.s = ch7.n("application/x-itut-t35");
                        vo4Var4.v = xp5.u(bArr13);
                        vz0Var.e = new wo4(vo4Var4);
                    }
                } else if (m3 == 1667329389) {
                    vo4 vo4Var5 = new vo4();
                    vo4Var5.a = Integer.toString(i22);
                    vo4Var5.s = ch7.n("application/x-camera-motion");
                    vz0Var.e = new wo4(vo4Var5);
                }
                i2 = i24;
                i7 = m2;
                i3 = i23;
                yz0Var2 = yz0Var3;
                i4 = i22;
                i6 = m;
            }
            r18Var2.N(i2 + i7);
            i23 = i3 + 1;
            yz0Var3 = yz0Var2;
            i22 = i4;
            m = i6;
        }
        return vz0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:357:0x00ea, code lost:
    
        if (r29 == 0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x00ec, code lost:
    
        r29 = -9223372036854775807L;
     */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x05c5  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0219 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:506:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x081b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0868  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0880  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList j(qi7 qi7Var, mv4 mv4Var, long j, xr3 xr3Var, boolean z, boolean z2, xs4 xs4Var, boolean z3) {
        int i;
        long j2;
        long j3;
        long j4;
        int i2;
        int i3;
        long j5;
        long g0;
        long j6;
        int e;
        int i4;
        ArrayList arrayList;
        int i5;
        ArrayList arrayList2;
        long j7;
        ArrayList arrayList3;
        int i6;
        int i7;
        String str;
        ri7 v;
        int i8;
        long j8;
        qi7 qi7Var2;
        long j9;
        int i9;
        String str2;
        zp5 zp5Var;
        zp5 zp5Var2;
        wo4 wo4Var;
        h8f h8fVar;
        xs4 xs4Var2;
        qi7 u;
        Pair create;
        long[] jArr;
        int i10;
        long m;
        ri7 v2;
        int i11;
        int i12;
        uz0 xz0Var;
        boolean z4;
        int i13;
        r18 r18Var;
        int i14;
        int i15;
        boolean z5;
        r18 r18Var2;
        uz0 uz0Var;
        long[] jArr2;
        int[] iArr;
        int[] iArr2;
        long[] jArr3;
        int i16;
        int i17;
        String str3;
        long[] jArr4;
        int i18;
        int[] iArr3;
        long[] jArr5;
        boolean z6;
        ArrayList arrayList4;
        int[] iArr4;
        long j10;
        int i19;
        int[] iArr5;
        long j11;
        int i20;
        long[] jArr6;
        long j12;
        zp5 zp5Var3;
        int i21;
        long j13;
        int i22;
        long[] jArr7;
        int[] iArr6;
        ArrayList arrayList5;
        int i23;
        int[] iArr7;
        q8f q8fVar;
        long[] jArr8;
        long[] jArr9;
        int[] iArr8;
        boolean z7;
        zp5 zp5Var4;
        int i24;
        int i25;
        long g02;
        ArrayList arrayList6;
        q8f q8fVar2;
        qi7 qi7Var3 = qi7Var;
        ArrayList arrayList7 = qi7Var3.g;
        ArrayList arrayList8 = new ArrayList();
        int i26 = 0;
        while (i26 < arrayList7.size()) {
            qi7 qi7Var4 = (qi7) arrayList7.get(i26);
            if (qi7Var4.b != 1953653099) {
                arrayList = arrayList7;
                arrayList6 = arrayList8;
                i = i26;
            } else {
                ri7 v3 = qi7Var3.v(1836476516);
                v3.getClass();
                qi7 u2 = qi7Var4.u(1835297121);
                u2.getClass();
                ri7 v4 = u2.v(1751411826);
                v4.getClass();
                r18 r18Var3 = v4.e;
                r18Var3.N(16);
                int m2 = r18Var3.m();
                int i27 = m2 == 1936684398 ? 1 : m2 == 1986618469 ? 2 : (m2 == 1952807028 || m2 == 1935832172 || m2 == 1937072756 || m2 == 1668047728 || m2 == 1937072752) ? 3 : m2 == 1835365473 ? 5 : -1;
                int i28 = 1;
                i = i26;
                if (i27 == -1) {
                    xs4Var2 = xs4Var;
                    arrayList = arrayList7;
                    arrayList3 = arrayList8;
                    qi7Var2 = qi7Var4;
                    str2 = "BoxParsers";
                    h8fVar = null;
                    j2 = 0;
                } else {
                    j2 = 0;
                    ri7 v5 = qi7Var4.v(1953196132);
                    v5.getClass();
                    r18 r18Var4 = v5.e;
                    r18Var4.N(8);
                    int e2 = e(r18Var4.m());
                    r18Var4.O(e2 != 0 ? 16 : 8);
                    int m3 = r18Var4.m();
                    r18Var4.O(4);
                    int i29 = r18Var4.b;
                    int i30 = e2 == 0 ? 4 : 8;
                    int i31 = 0;
                    while (true) {
                        j3 = -9223372036854775807L;
                        if (i31 >= i30) {
                            r18Var4.O(i30);
                            break;
                        }
                        if (r18Var4.a[i29 + i31] != -1) {
                            j4 = e2 == 0 ? r18Var4.C() : r18Var4.G();
                        } else {
                            i31++;
                        }
                    }
                    r18Var4.O(10);
                    int H = r18Var4.H();
                    r18Var4.O(4);
                    int m4 = r18Var4.m();
                    int m5 = r18Var4.m();
                    r18Var4.O(4);
                    int m6 = r18Var4.m();
                    int m7 = r18Var4.m();
                    if (m4 == 0 && m5 == 65536 && ((m6 == -65536 || m6 == 65536) && m7 == 0)) {
                        i2 = 90;
                    } else if (m4 == 0 && m5 == -65536 && ((m6 == 65536 || m6 == -65536) && m7 == 0)) {
                        i2 = jq7.s4;
                    } else if ((m4 == -65536 || m4 == 65536) && m5 == 0 && m6 == 0 && m7 == -65536) {
                        i2 = jq7.J2;
                    } else {
                        i3 = 0;
                        r18Var4.O(16);
                        short x = r18Var4.x();
                        r18Var4.O(2);
                        yz0 yz0Var = new yz0(m3, j4, H, i3, (((long) m4) * ((long) m7)) - (((long) m5) * ((long) m6)) >= 0, x, r18Var4.x());
                        j5 = j != -9223372036854775807L ? j4 : j;
                        long j14 = g(v3.e).c;
                        if (j5 != -9223372036854775807L) {
                            j6 = j14;
                            g0 = -9223372036854775807L;
                        } else {
                            String str4 = ojf.a;
                            g0 = ojf.g0(j5, 1000000L, j14, RoundingMode.DOWN);
                            j6 = j14;
                        }
                        qi7 u3 = u2.u(1835626086);
                        u3.getClass();
                        qi7 u4 = u3.u(1937007212);
                        u4.getClass();
                        ri7 v6 = u2.v(1835296868);
                        v6.getClass();
                        r18 r18Var5 = v6.e;
                        r18Var5.N(8);
                        e = e(r18Var5.m());
                        r18Var5.O(e != 0 ? 8 : 16);
                        long C = r18Var5.C();
                        int i32 = r18Var5.b;
                        i4 = e != 0 ? 4 : 8;
                        arrayList = arrayList7;
                        i5 = 0;
                        while (true) {
                            if (i5 < i4) {
                                arrayList2 = arrayList8;
                                j7 = C;
                                r18Var5.O(i4);
                                break;
                            }
                            i11 = i5;
                            i12 = e;
                            if (r18Var5.a[i32 + i11] != -1) {
                                long C2 = i12 == 0 ? r18Var5.C() : r18Var5.G();
                                if (C2 != 0) {
                                    String str5 = ojf.a;
                                    j3 = ojf.g0(C2, 1000000L, C, RoundingMode.DOWN);
                                }
                                arrayList2 = arrayList8;
                                j7 = C;
                            } else {
                                arrayList8 = arrayList8;
                                i5 = i11 + 1;
                                e = i12;
                            }
                        }
                        long j15 = j3;
                        int H2 = r18Var5.H();
                        char c = (char) (((H2 >> 10) & 31) + 96);
                        char c2 = (char) (((H2 >> 5) & 31) + 96);
                        char c3 = (char) ((H2 & 31) + 96);
                        arrayList3 = arrayList2;
                        char[] cArr = {c, c2, c3};
                        i7 = 0;
                        for (i6 = 3; i7 < i6; i6 = 3) {
                            char c4 = cArr[i7];
                            int i33 = i7;
                            if (c4 < 'a' || c4 > 'z') {
                                str = null;
                                break;
                            }
                            i7 = i33 + 1;
                        }
                        str = new String(cArr);
                        v = u4.v(1937011556);
                        if (v != null) {
                            dog.g("BoxParsers", "Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
                            xs4Var2 = xs4Var;
                            qi7Var2 = qi7Var4;
                            str2 = "BoxParsers";
                        } else {
                            vz0 i34 = i(v.e, yz0Var, str, xr3Var, z2);
                            qi7 u5 = qi7Var4.u(1953654118);
                            if (u5 != null && (v2 = u5.v(1667785072)) != null) {
                                r18 r18Var6 = v2.e;
                                r18Var6.N(8);
                                if (r18Var6.a() >= 4) {
                                    i8 = r18Var6.m();
                                    if (!z || (u = qi7Var4.u(1701082227)) == null) {
                                        j8 = j15;
                                        qi7Var2 = qi7Var4;
                                        j9 = g0;
                                        i9 = i8;
                                        str2 = "BoxParsers";
                                    } else {
                                        ri7 v7 = u.v(1701606260);
                                        if (v7 == null) {
                                            j8 = j15;
                                            qi7Var2 = qi7Var4;
                                            j9 = g0;
                                            i9 = i8;
                                            str2 = "BoxParsers";
                                            create = null;
                                        } else {
                                            r18 r18Var7 = v7.e;
                                            r18Var7.N(8);
                                            int e3 = e(r18Var7.m());
                                            str2 = "BoxParsers";
                                            int E = r18Var7.E();
                                            qi7Var2 = qi7Var4;
                                            i9 = i8;
                                            d7i.c(E, "Invalid initialCapacity: %s", E >= 0);
                                            long[] jArr10 = new long[E];
                                            d7i.c(E, "Invalid initialCapacity: %s", E >= 0);
                                            long[] jArr11 = new long[E];
                                            j9 = g0;
                                            int i35 = 0;
                                            long[] jArr12 = jArr10;
                                            j8 = j15;
                                            int i36 = 0;
                                            int i37 = 0;
                                            while (i36 < E) {
                                                long G = e3 == i28 ? r18Var7.G() : r18Var7.C();
                                                int i38 = i37 + 1;
                                                int i39 = i36;
                                                if (i38 > jArr12.length) {
                                                    int length = jArr12.length;
                                                    if (i38 < 0) {
                                                        ig7.j("cannot store more than MAX_VALUE elements");
                                                        return null;
                                                    }
                                                    int i40 = length + (length >> 1) + 1;
                                                    if (i40 < i38) {
                                                        i40 = Integer.highestOneBit(i37) << 1;
                                                    }
                                                    if (i40 < 0) {
                                                        i40 = Integer.MAX_VALUE;
                                                    }
                                                    jArr12 = Arrays.copyOf(jArr12, i40);
                                                }
                                                long[] jArr13 = jArr12;
                                                jArr12[i37] = G;
                                                int i41 = i37 + 1;
                                                if (e3 == 1) {
                                                    jArr = jArr13;
                                                    i10 = i41;
                                                    m = r18Var7.u();
                                                } else {
                                                    jArr = jArr13;
                                                    i10 = i41;
                                                    m = r18Var7.m();
                                                }
                                                int i42 = i35 + 1;
                                                long j16 = m;
                                                if (i42 > jArr11.length) {
                                                    int length2 = jArr11.length;
                                                    if (i42 < 0) {
                                                        ig7.j("cannot store more than MAX_VALUE elements");
                                                        return null;
                                                    }
                                                    int i43 = length2 + (length2 >> 1) + 1;
                                                    if (i43 < i42) {
                                                        i43 = Integer.highestOneBit(i35) << 1;
                                                    }
                                                    if (i43 < 0) {
                                                        i43 = Integer.MAX_VALUE;
                                                    }
                                                    jArr11 = Arrays.copyOf(jArr11, i43);
                                                }
                                                long[] jArr14 = jArr11;
                                                jArr11[i35] = j16;
                                                i35++;
                                                if (r18Var7.x() != 1) {
                                                    ld6.l("Unsupported media rate.");
                                                    return null;
                                                }
                                                r18Var7.O(2);
                                                jArr11 = jArr14;
                                                i36 = i39 + 1;
                                                jArr12 = jArr;
                                                i37 = i10;
                                                i28 = 1;
                                            }
                                            zp5 zp5Var5 = zp5.c;
                                            zp5 zp5Var6 = i37 == 0 ? zp5Var5 : new zp5(i37, jArr12);
                                            if (i35 != 0) {
                                                zp5Var5 = new zp5(i35, jArr11);
                                            }
                                            create = Pair.create(zp5Var6, zp5Var5);
                                        }
                                        if (create != null) {
                                            zp5Var2 = (zp5) create.first;
                                            zp5Var = (zp5) create.second;
                                            wo4Var = (wo4) i34.e;
                                            if (wo4Var == null) {
                                                xs4Var2 = xs4Var;
                                            } else {
                                                int i44 = yz0Var.b;
                                                if (i44 != 0) {
                                                    pi7 pi7Var = new pi7(i44);
                                                    vo4 a2 = wo4Var.a();
                                                    tg7 tg7Var = ((wo4) i34.e).m;
                                                    a2.l = tg7Var != null ? tg7Var.a(pi7Var) : new tg7(pi7Var);
                                                    wo4Var = new wo4(a2);
                                                }
                                                boolean z8 = !Objects.equals(wo4Var.t, "text/x-unknown");
                                                f8f f8fVar = new f8f();
                                                f8fVar.m = true;
                                                f8fVar.n = -1;
                                                f8fVar.a = yz0Var.a;
                                                f8fVar.b = i27;
                                                f8fVar.c = j7;
                                                f8fVar.d = j6;
                                                f8fVar.e = j9;
                                                f8fVar.f = j8;
                                                f8fVar.g = wo4Var;
                                                f8fVar.h = i34.b;
                                                f8fVar.i = (j8f[]) ((j8f[]) i34.d).clone();
                                                f8fVar.j = i34.c;
                                                f8fVar.k = zp5Var2;
                                                f8fVar.l = zp5Var;
                                                f8fVar.m = z8;
                                                f8fVar.n = i9;
                                                f8fVar.g.getClass();
                                                h8fVar = new h8f(f8fVar);
                                                xs4Var2 = xs4Var;
                                            }
                                        }
                                    }
                                    zp5Var = null;
                                    zp5Var2 = null;
                                    wo4Var = (wo4) i34.e;
                                    if (wo4Var == null) {
                                    }
                                }
                            }
                            i8 = -1;
                            if (z) {
                            }
                            j8 = j15;
                            qi7Var2 = qi7Var4;
                            j9 = g0;
                            i9 = i8;
                            str2 = "BoxParsers";
                            zp5Var = null;
                            zp5Var2 = null;
                            wo4Var = (wo4) i34.e;
                            if (wo4Var == null) {
                            }
                        }
                        h8fVar = null;
                    }
                    i3 = i2;
                    r18Var4.O(16);
                    short x2 = r18Var4.x();
                    r18Var4.O(2);
                    yz0 yz0Var2 = new yz0(m3, j4, H, i3, (((long) m4) * ((long) m7)) - (((long) m5) * ((long) m6)) >= 0, x2, r18Var4.x());
                    if (j != -9223372036854775807L) {
                    }
                    long j142 = g(v3.e).c;
                    if (j5 != -9223372036854775807L) {
                    }
                    qi7 u32 = u2.u(1835626086);
                    u32.getClass();
                    qi7 u42 = u32.u(1937007212);
                    u42.getClass();
                    ri7 v62 = u2.v(1835296868);
                    v62.getClass();
                    r18 r18Var52 = v62.e;
                    r18Var52.N(8);
                    e = e(r18Var52.m());
                    r18Var52.O(e != 0 ? 8 : 16);
                    long C3 = r18Var52.C();
                    int i322 = r18Var52.b;
                    if (e != 0) {
                    }
                    arrayList = arrayList7;
                    i5 = 0;
                    while (true) {
                        if (i5 < i4) {
                        }
                        arrayList8 = arrayList8;
                        i5 = i11 + 1;
                        e = i12;
                    }
                    long j152 = j3;
                    int H22 = r18Var52.H();
                    char c5 = (char) (((H22 >> 10) & 31) + 96);
                    char c22 = (char) (((H22 >> 5) & 31) + 96);
                    char c32 = (char) ((H22 & 31) + 96);
                    arrayList3 = arrayList2;
                    char[] cArr2 = {c5, c22, c32};
                    i7 = 0;
                    while (i7 < i6) {
                    }
                    str = new String(cArr2);
                    v = u42.v(1937011556);
                    if (v != null) {
                    }
                    h8fVar = null;
                }
                h8f h8fVar2 = (h8f) xs4Var2.apply(h8fVar);
                if (h8fVar2 == null) {
                    arrayList6 = arrayList3;
                } else {
                    wo4 wo4Var2 = h8fVar2.g;
                    qi7 u6 = qi7Var2.u(1835297121);
                    u6.getClass();
                    qi7 u7 = u6.u(1835626086);
                    u7.getClass();
                    qi7 u8 = u7.u(1937007212);
                    u8.getClass();
                    ri7 v8 = u8.v(1937011578);
                    if (v8 != null) {
                        xz0Var = new wz0(v8, wo4Var2);
                    } else {
                        ri7 v9 = u8.v(1937013298);
                        if (v9 == null) {
                            throw u18.a("Track has no sample table size information", null);
                        }
                        xz0Var = new xz0(v9);
                    }
                    int b = xz0Var.b();
                    if (b == 0) {
                        q8fVar2 = new q8f(h8fVar2, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0);
                        arrayList6 = arrayList3;
                    } else {
                        if (h8fVar2.b == 2) {
                            long j17 = h8fVar2.f;
                            if (j17 > j2) {
                                vo4 a3 = wo4Var2.a();
                                a3.a(b / (j17 / 1000000.0f));
                                wo4 wo4Var3 = new wo4(a3);
                                f8f a4 = h8fVar2.a();
                                a4.g = wo4Var3;
                                h8fVar2 = new h8f(a4);
                            }
                        }
                        wo4 wo4Var4 = h8fVar2.g;
                        ri7 v10 = u8.v(1937007471);
                        if (v10 == null) {
                            v10 = u8.v(1668232756);
                            v10.getClass();
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        r18 r18Var8 = v10.e;
                        ri7 v11 = u8.v(1937011555);
                        v11.getClass();
                        r18 r18Var9 = v11.e;
                        ri7 v12 = u8.v(1937011827);
                        v12.getClass();
                        r18 r18Var10 = v12.e;
                        ri7 v13 = u8.v(1937011571);
                        r18 r18Var11 = v13 != null ? v13.e : null;
                        ri7 v14 = u8.v(1668576371);
                        r18 r18Var12 = v14 != null ? v14.e : null;
                        sz0 sz0Var = new sz0(r18Var9, r18Var8, z4);
                        r18Var10.N(12);
                        int E2 = r18Var10.E() - 1;
                        int E3 = r18Var10.E();
                        int E4 = r18Var10.E();
                        if (r18Var12 != null) {
                            r18Var12.N(12);
                            i13 = r18Var12.E();
                        } else {
                            i13 = 0;
                        }
                        if (r18Var11 != null) {
                            r18Var11.N(12);
                            i14 = r18Var11.E();
                            if (i14 > 0) {
                                i15 = r18Var11.E() - 1;
                                r18Var = r18Var11;
                                int a5 = xz0Var.a();
                                String str6 = wo4Var4.t;
                                z5 = a5 == -1 && ("audio/raw".equals(str6) || "audio/g711-mlaw".equals(str6) || "audio/g711-alaw".equals(str6)) && E2 == 0 && i13 == 0 && i14 == 0;
                                ArrayList arrayList9 = new ArrayList();
                                boolean z9 = r18Var != null;
                                if (z5) {
                                    if (z3) {
                                        r18Var2 = r18Var12;
                                        iArr2 = new int[0];
                                        jArr3 = new long[0];
                                        uz0Var = xz0Var;
                                        jArr2 = new long[0];
                                        iArr = new int[0];
                                    } else {
                                        r18Var2 = r18Var12;
                                        uz0Var = xz0Var;
                                        jArr2 = new long[b];
                                        iArr = new int[b];
                                        iArr2 = new int[b];
                                        jArr3 = new long[b];
                                    }
                                    int i45 = i13;
                                    r18 r18Var13 = r18Var;
                                    long j18 = j2;
                                    long j19 = j18;
                                    long j20 = j19;
                                    int i46 = 0;
                                    int i47 = 0;
                                    int i48 = 0;
                                    int i49 = 0;
                                    int i50 = 0;
                                    while (true) {
                                        if (i46 >= b) {
                                            i16 = E2;
                                            i17 = E3;
                                            str3 = str2;
                                            jArr4 = jArr3;
                                            i18 = i49;
                                            iArr3 = iArr;
                                            jArr5 = jArr2;
                                            break;
                                        }
                                        int i51 = i49;
                                        boolean z10 = true;
                                        while (i51 == 0) {
                                            z10 = sz0Var.a();
                                            if (!z10) {
                                                break;
                                            }
                                            int i52 = E2;
                                            long j21 = sz0Var.d;
                                            i51 = sz0Var.c;
                                            j20 = j21;
                                            E2 = i52;
                                            E3 = E3;
                                            b = b;
                                        }
                                        int i53 = b;
                                        i16 = E2;
                                        i17 = E3;
                                        if (z10) {
                                            String str7 = str2;
                                            if (r18Var2 != null) {
                                                int i54 = i47;
                                                int i55 = i45;
                                                while (i50 == 0 && i55 > 0) {
                                                    i50 = r18Var2.E();
                                                    i54 = r18Var2.m();
                                                    i55--;
                                                }
                                                i50--;
                                                i45 = i55;
                                                i47 = i54;
                                            }
                                            int c6 = uz0Var.c();
                                            int[] iArr9 = iArr;
                                            sz0 sz0Var2 = sz0Var;
                                            long j22 = c6;
                                            j19 += j22;
                                            if (c6 > i48) {
                                                i48 = c6;
                                            }
                                            if (z3) {
                                                jArr6 = jArr2;
                                            } else {
                                                jArr2[i46] = j20;
                                                iArr9[i46] = c6;
                                                jArr6 = jArr2;
                                                jArr3[i46] = j18 + i47;
                                                iArr2[i46] = r18Var13 == null ? 1 : 0;
                                                if (i46 == i15) {
                                                    iArr2[i46] = 1;
                                                    arrayList9.add(Integer.valueOf(i46));
                                                }
                                            }
                                            if (r18Var13 != null && i46 == i15 && i14 - 1 > 0) {
                                                i15 = r18Var13.E() - 1;
                                            }
                                            j18 += E4;
                                            int i56 = i17 - 1;
                                            if (i56 == 0 && i16 > 0) {
                                                i56 = r18Var10.E();
                                                i16--;
                                                E4 = r18Var10.m();
                                            }
                                            j20 += j22;
                                            i49 = i51 - 1;
                                            i46++;
                                            sz0Var = sz0Var2;
                                            iArr = iArr9;
                                            jArr2 = jArr6;
                                            E3 = i56;
                                            str2 = str7;
                                            E2 = i16;
                                            b = i53;
                                        } else {
                                            str3 = str2;
                                            dog.g(str3, "Unexpected end of chunk data");
                                            if (z3) {
                                                jArr4 = jArr3;
                                                jArr5 = jArr2;
                                                b = i46;
                                                iArr3 = iArr;
                                            } else {
                                                long[] copyOf = Arrays.copyOf(jArr2, i46);
                                                int[] copyOf2 = Arrays.copyOf(iArr, i46);
                                                long[] copyOf3 = Arrays.copyOf(jArr3, i46);
                                                iArr2 = Arrays.copyOf(iArr2, i46);
                                                jArr4 = copyOf3;
                                                jArr5 = copyOf;
                                                iArr3 = copyOf2;
                                                b = i46;
                                            }
                                            i18 = i51;
                                        }
                                    }
                                    long j23 = j18 + i47;
                                    if (r18Var2 != null) {
                                        for (int i57 = i45; i57 > 0; i57--) {
                                            if (r18Var2.E() != 0) {
                                                z6 = false;
                                                break;
                                            }
                                            r18Var2.m();
                                        }
                                    }
                                    z6 = true;
                                    if (i14 == 0 && i17 == 0 && i18 == 0 && i16 == 0 && i50 == 0 && z6) {
                                        arrayList4 = arrayList9;
                                        iArr4 = iArr2;
                                    } else {
                                        StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
                                        arrayList4 = arrayList9;
                                        iArr4 = iArr2;
                                        sr2.v(sb, h8fVar2.a, ": remainingSynchronizationSamples ", i14, ", remainingSamplesAtTimestampDelta ");
                                        sr2.v(sb, i17, ", remainingSamplesInChunk ", i18, ", remainingTimestampDeltaChanges ");
                                        sb.append(i16);
                                        sb.append(", remainingSamplesAtTimestampOffset ");
                                        sb.append(i50);
                                        sb.append(!z6 ? ", ctts invalid" : "");
                                        dog.g(str3, sb.toString());
                                    }
                                    j10 = j23;
                                    i19 = i48;
                                    iArr5 = iArr4;
                                    j11 = j19;
                                    i20 = b;
                                } else {
                                    int i58 = sz0Var.a;
                                    long[] jArr15 = new long[i58];
                                    int[] iArr10 = new int[i58];
                                    while (sz0Var.a()) {
                                        int i59 = sz0Var.b;
                                        jArr15[i59] = sz0Var.d;
                                        iArr10[i59] = sz0Var.c;
                                    }
                                    long j24 = E4;
                                    int max = Math.max(1, TLObject.FLAG_13 / a5);
                                    i20 = 0;
                                    for (int i60 = 0; i60 < i58; i60++) {
                                        i20 += ojf.g(iArr10[i60], max);
                                    }
                                    jArr5 = new long[i20];
                                    iArr3 = new int[i20];
                                    jArr4 = new long[i20];
                                    int[] iArr11 = new int[i20];
                                    int i61 = 0;
                                    int i62 = 0;
                                    int i63 = 0;
                                    int i64 = 0;
                                    int i65 = 0;
                                    while (i62 < i58) {
                                        int i66 = iArr10[i62];
                                        long j25 = jArr15[i62];
                                        int i67 = i65;
                                        int i68 = i58;
                                        int i69 = i64;
                                        int i70 = i67;
                                        int i71 = i61;
                                        int i72 = i66;
                                        while (i72 > 0) {
                                            int min = Math.min(max, i72);
                                            jArr5[i70] = j25;
                                            int i73 = i72;
                                            int i74 = a5 * min;
                                            iArr3[i70] = i74;
                                            i71 += i74;
                                            i69 = Math.max(i69, i74);
                                            long j26 = j24;
                                            jArr4[i70] = j26 * i63;
                                            iArr11[i70] = 1;
                                            j25 += iArr3[i70];
                                            i63 += min;
                                            i72 = i73 - min;
                                            i70++;
                                            iArr10 = iArr10;
                                            j24 = j26;
                                        }
                                        i62++;
                                        int i75 = i70;
                                        i64 = i69;
                                        i58 = i68;
                                        i65 = i75;
                                        i61 = i71;
                                    }
                                    long j27 = j24 * i63;
                                    j11 = i61;
                                    if (z3) {
                                        jArr5 = new long[0];
                                        iArr3 = new int[0];
                                        jArr4 = new long[0];
                                        iArr11 = new int[0];
                                    }
                                    j10 = j27;
                                    iArr5 = iArr11;
                                    i19 = i64;
                                    arrayList4 = arrayList9;
                                }
                                long[] jArr16 = jArr5;
                                int[] iArr12 = iArr3;
                                j12 = h8fVar2.f;
                                if (j12 > j2) {
                                    long g03 = ojf.g0(j11 << 3, 1000000L, j12, RoundingMode.HALF_DOWN);
                                    if (g03 > j2 && g03 < 2147483647L) {
                                        vo4 a6 = wo4Var4.a();
                                        a6.i = (int) g03;
                                        wo4 wo4Var5 = new wo4(a6);
                                        f8f a7 = h8fVar2.a();
                                        a7.g = wo4Var5;
                                        h8fVar2 = new h8f(a7);
                                    }
                                }
                                int i76 = h8fVar2.b;
                                long j28 = h8fVar2.c;
                                wo4 wo4Var6 = h8fVar2.g;
                                zp5 zp5Var7 = h8fVar2.j;
                                zp5Var3 = h8fVar2.i;
                                RoundingMode roundingMode = RoundingMode.DOWN;
                                long g04 = ojf.g0(j10, 1000000L, j28, roundingMode);
                                int[] f = k1i.f(arrayList4);
                                if (zp5Var3 != null) {
                                    if (!z3) {
                                        ojf.f0(j28, jArr4);
                                    }
                                    q8fVar = new q8f(h8fVar2, jArr16, iArr12, i19, jArr4, iArr5, f, z9, g04, i20);
                                } else {
                                    long[] jArr17 = jArr4;
                                    int i77 = zp5Var3.b;
                                    if (z3) {
                                        zp5Var7.getClass();
                                        if (i77 == 1 && zp5Var3.a(0) == j2) {
                                            g02 = ojf.g0(j10 - zp5Var7.a(0), 1000000L, h8fVar2.c, roundingMode);
                                        } else {
                                            long j29 = j2;
                                            for (int i78 = 0; i78 < i77; i78++) {
                                                if (zp5Var7.a(i78) != -1) {
                                                    j29 = zp5Var3.a(i78) + j29;
                                                }
                                            }
                                            g02 = ojf.g0(j29, 1000000L, h8fVar2.d, RoundingMode.DOWN);
                                        }
                                        q8fVar = new q8f(h8fVar2, jArr16, iArr12, i19, jArr17, iArr5, f, z9, g02, i20);
                                    } else {
                                        if (i77 == 1 && i76 == 1 && jArr17.length >= 2) {
                                            zp5Var7.getClass();
                                            long a8 = zp5Var7.a(0);
                                            j13 = -1;
                                            long g05 = a8 + ojf.g0(zp5Var3.a(0), h8fVar2.c, h8fVar2.d, roundingMode);
                                            int length3 = jArr17.length - 1;
                                            int j30 = ojf.j(4, 0, length3);
                                            int j31 = ojf.j(jArr17.length - 4, 0, length3);
                                            if (jArr17[0] <= a8 && a8 < jArr17[j30] && jArr17[j31] < g05 && g05 <= j10 + 2) {
                                                long max2 = Math.max(j2, j10 - g05);
                                                long g06 = ojf.g0(a8 - jArr17[0], wo4Var6.P, h8fVar2.c, roundingMode);
                                                long g07 = ojf.g0(max2, wo4Var6.P, h8fVar2.c, roundingMode);
                                                if ((g06 != j2 || g07 != j2) && g06 <= 2147483647L && g07 <= 2147483647L) {
                                                    mv4Var.a = (int) g06;
                                                    mv4Var.b = (int) g07;
                                                    ojf.f0(j28, jArr17);
                                                    q8fVar = new q8f(h8fVar2, jArr16, iArr12, i19, jArr17, iArr5, f, z9, ojf.g0(zp5Var3.a(0), 1000000L, h8fVar2.d, roundingMode), i20);
                                                }
                                            }
                                            i21 = i20;
                                            i22 = 1;
                                        } else {
                                            i21 = i20;
                                            j13 = -1;
                                            i22 = 1;
                                        }
                                        if (i77 == i22 && zp5Var3.a(0) == 0) {
                                            zp5Var7.getClass();
                                            long a9 = zp5Var7.a(0);
                                            for (int i79 = 0; i79 < jArr17.length; i79++) {
                                                jArr17[i79] = ojf.g0(jArr17[i79] - a9, 1000000L, h8fVar2.c, RoundingMode.DOWN);
                                            }
                                            q8fVar = new q8f(h8fVar2, jArr16, iArr12, i19, jArr17, iArr5, f, z9, ojf.g0(j10 - a9, 1000000L, h8fVar2.c, RoundingMode.DOWN), i21);
                                        } else {
                                            long[] jArr18 = jArr17;
                                            long[] jArr19 = jArr16;
                                            int[] iArr13 = iArr5;
                                            int i80 = i21;
                                            boolean z11 = i76 == 1;
                                            int[] iArr14 = new int[i77];
                                            int[] iArr15 = new int[i77];
                                            zp5Var7.getClass();
                                            int i81 = 0;
                                            int i82 = 0;
                                            int i83 = 0;
                                            boolean z12 = false;
                                            while (i83 < i77) {
                                                int[] iArr16 = iArr13;
                                                long a10 = zp5Var7.a(i83);
                                                if (a10 != j13) {
                                                    i24 = i83;
                                                    boolean z13 = z12;
                                                    long g08 = ojf.g0(zp5Var3.a(i83), h8fVar2.c, h8fVar2.d, RoundingMode.DOWN) + a10;
                                                    zp5Var4 = zp5Var3;
                                                    iArr14[i24] = ojf.f(jArr18, a10, true);
                                                    int b2 = ojf.b(jArr18, g08, z11);
                                                    z7 = z11;
                                                    int i84 = b2 - 1;
                                                    int i85 = 0;
                                                    for (int i86 = b2; i86 < jArr18.length; i86++) {
                                                        if (jArr18[i86] >= g08) {
                                                            i85++;
                                                            if (i85 > wo4Var6.v) {
                                                                break;
                                                            }
                                                        } else {
                                                            i84 = i86;
                                                        }
                                                    }
                                                    iArr15[i24] = i84 + 1;
                                                    int i87 = iArr14[i24];
                                                    while (true) {
                                                        i25 = iArr14[i24];
                                                        if (i25 <= 0 || (iArr16[i25] & 1) != 0) {
                                                            break;
                                                        }
                                                        iArr14[i24] = i25 - 1;
                                                    }
                                                    if (i25 == 0 && (iArr16[0] & 1) == 0) {
                                                        iArr14[i24] = i87;
                                                        while (true) {
                                                            int i88 = iArr14[i24];
                                                            if (i88 >= iArr15[i24] || (iArr16[i88] & 1) != 0) {
                                                                break;
                                                            }
                                                            iArr14[i24] = i88 + 1;
                                                        }
                                                    }
                                                    int i89 = iArr15[i24];
                                                    int i90 = iArr14[i24];
                                                    int i91 = (i89 - i90) + i81;
                                                    z12 = z13 | (i82 != i90);
                                                    i82 = i89;
                                                    i81 = i91;
                                                } else {
                                                    z7 = z11;
                                                    zp5Var4 = zp5Var3;
                                                    i24 = i83;
                                                }
                                                i83 = i24 + 1;
                                                zp5Var3 = zp5Var4;
                                                z11 = z7;
                                                iArr13 = iArr16;
                                            }
                                            zp5 zp5Var8 = zp5Var3;
                                            int[] iArr17 = iArr13;
                                            boolean z14 = z12 | (i81 != i80);
                                            if (z14) {
                                                arrayList5 = new ArrayList();
                                                iArr7 = new int[i81];
                                                iArr6 = new int[i81];
                                                jArr7 = new long[i81];
                                                i23 = 0;
                                            } else {
                                                jArr7 = jArr19;
                                                iArr6 = iArr12;
                                                arrayList5 = arrayList4;
                                                i23 = i19;
                                                iArr7 = iArr17;
                                            }
                                            long[] jArr20 = new long[i81];
                                            int i92 = i23;
                                            int i93 = 0;
                                            boolean z15 = false;
                                            int i94 = 0;
                                            long j32 = 0;
                                            while (i93 < i77) {
                                                long a11 = zp5Var7.a(i93);
                                                int i95 = i77;
                                                int i96 = iArr14[i93];
                                                long[] jArr21 = jArr18;
                                                int i97 = iArr15[i93];
                                                if (z14) {
                                                    jArr9 = jArr20;
                                                    int i98 = i97 - i96;
                                                    System.arraycopy(jArr19, i96, jArr7, i94, i98);
                                                    System.arraycopy(iArr12, i96, iArr6, i94, i98);
                                                    jArr8 = jArr19;
                                                    iArr8 = iArr17;
                                                    System.arraycopy(iArr8, i96, iArr7, i94, i98);
                                                } else {
                                                    jArr8 = jArr19;
                                                    jArr9 = jArr20;
                                                    iArr8 = iArr17;
                                                }
                                                int i99 = i92;
                                                while (i96 < i97) {
                                                    int i100 = i96;
                                                    int[] iArr18 = iArr8;
                                                    long j33 = h8fVar2.d;
                                                    RoundingMode roundingMode2 = RoundingMode.DOWN;
                                                    long g09 = ojf.g0(j32, 1000000L, j33, roundingMode2);
                                                    long g010 = ojf.g0(jArr21[i100] - a11, 1000000L, h8fVar2.c, roundingMode2);
                                                    if (g010 < 0) {
                                                        z15 = true;
                                                    }
                                                    jArr9[i94] = g09 + g010;
                                                    if (z14 && iArr6[i94] > i99) {
                                                        i99 = iArr12[i100];
                                                    }
                                                    if (z14 && !z9 && (iArr7[i94] & 1) != 0) {
                                                        arrayList5.add(Integer.valueOf(i94));
                                                    }
                                                    i94++;
                                                    i96 = i100 + 1;
                                                    iArr8 = iArr18;
                                                }
                                                iArr17 = iArr8;
                                                zp5 zp5Var9 = zp5Var8;
                                                j32 = zp5Var9.a(i93) + j32;
                                                i93++;
                                                zp5Var8 = zp5Var9;
                                                i92 = i99;
                                                i77 = i95;
                                                jArr20 = jArr9;
                                                jArr19 = jArr8;
                                                jArr18 = jArr21;
                                            }
                                            long[] jArr22 = jArr20;
                                            long g011 = ojf.g0(j32, 1000000L, h8fVar2.d, RoundingMode.DOWN);
                                            if (z15) {
                                                vo4 a12 = wo4Var6.a();
                                                a12.y = true;
                                                wo4 wo4Var7 = new wo4(a12);
                                                f8f a13 = h8fVar2.a();
                                                a13.g = wo4Var7;
                                                h8fVar2 = new h8f(a13);
                                            }
                                            q8fVar = new q8f(h8fVar2, jArr7, iArr6, i92, jArr22, iArr7, k1i.f(arrayList5), z9, g011, jArr7.length);
                                        }
                                    }
                                }
                                arrayList6 = arrayList3;
                                q8fVar2 = q8fVar;
                            } else {
                                r18Var = null;
                            }
                        } else {
                            r18Var = r18Var11;
                            i14 = 0;
                        }
                        i15 = -1;
                        int a52 = xz0Var.a();
                        String str62 = wo4Var4.t;
                        if (a52 == -1) {
                        }
                        ArrayList arrayList92 = new ArrayList();
                        if (r18Var != null) {
                        }
                        if (z5) {
                        }
                        long[] jArr162 = jArr5;
                        int[] iArr122 = iArr3;
                        j12 = h8fVar2.f;
                        if (j12 > j2) {
                        }
                        int i762 = h8fVar2.b;
                        long j282 = h8fVar2.c;
                        wo4 wo4Var62 = h8fVar2.g;
                        zp5 zp5Var72 = h8fVar2.j;
                        zp5Var3 = h8fVar2.i;
                        RoundingMode roundingMode3 = RoundingMode.DOWN;
                        long g042 = ojf.g0(j10, 1000000L, j282, roundingMode3);
                        int[] f2 = k1i.f(arrayList4);
                        if (zp5Var3 != null) {
                        }
                        arrayList6 = arrayList3;
                        q8fVar2 = q8fVar;
                    }
                    arrayList6.add(q8fVar2);
                }
            }
            i26 = i + 1;
            qi7Var3 = qi7Var;
            arrayList8 = arrayList6;
            arrayList7 = arrayList;
        }
        return arrayList8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01af, code lost:
    
        if (r12 != 1684108385) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01b1, code lost:
    
        r8 = r10;
        r9 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01b3, code lost:
    
        r1.O(r14 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01a8, code lost:
    
        r3 = r1.w(r14 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x019c, code lost:
    
        r0 = r1.w(r14 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01b9, code lost:
    
        if (r0 == null) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01bb, code lost:
    
        if (r3 == null) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01be, code lost:
    
        if (r8 == (-1)) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01c0, code lost:
    
        r1.N(r8);
        r1.O(16);
        r8 = new it5(r0, r3, r1.w(r9 - 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x020c, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0296, code lost:
    
        dog.b("MetadataUtil", "Skipped unknown metadata entry: ".concat(xv5.e(r10)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x02a1, code lost:
    
        r1.N(r13);
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01d6, code lost:
    
        r3 = 16777215 & r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01dd, code lost:
    
        if (r3 != 6516084) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01df, code lost:
    
        r0 = r1.m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01e7, code lost:
    
        if (r1.m() != 1684108385) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01e9, code lost:
    
        r1.O(8);
        r0 = r1.w(r0 - 16);
        r8 = new qm2("und", r0, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01ff, code lost:
    
        dog.g("MetadataUtil", "Failed to parse comment attribute: ".concat(xv5.e(r10)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0212, code lost:
    
        if (r3 == 7233901) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0217, code lost:
    
        if (r3 == 7631467) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x021c, code lost:
    
        if (r3 == 6516589) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0221, code lost:
    
        if (r3 == 7828084) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0226, code lost:
    
        if (r3 != 6578553) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0228, code lost:
    
        r8 = j4i.e(r10, r1, "TDRC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0233, code lost:
    
        if (r3 != 4280916) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0235, code lost:
    
        r8 = j4i.e(r10, r1, "TPE1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        r1.N(r7);
        r7 = r7 + r13;
        r1.O(r0);
        r6 = new java.util.ArrayList();
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0240, code lost:
    
        if (r3 != 7630703) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0242, code lost:
    
        r8 = j4i.e(r10, r1, "TSSE");
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x024d, code lost:
    
        if (r3 != 6384738) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x024f, code lost:
    
        r8 = j4i.e(r10, r1, "TALB");
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0259, code lost:
    
        if (r3 != 7108978) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x025b, code lost:
    
        r8 = j4i.e(r10, r1, "USLT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
    
        r13 = r1.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0265, code lost:
    
        if (r3 != 6776174) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0267, code lost:
    
        r8 = j4i.e(r10, r1, "TCON");
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x026f, code lost:
    
        if (r3 != 6779504) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0271, code lost:
    
        r8 = j4i.e(r10, r1, "TIT1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x027b, code lost:
    
        if (r3 != 7173742) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x027d, code lost:
    
        r8 = j4i.e(r10, r1, "MVNM");
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0287, code lost:
    
        if (r3 != 7173737) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0052, code lost:
    
        if (r13 >= r7) goto L247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0289, code lost:
    
        r0 = j4i.d(r10, "MVIN", r1, true, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0291, code lost:
    
        r1.N(r13);
        r8 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02a6, code lost:
    
        r8 = j4i.e(r10, r1, "TCOM");
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02ad, code lost:
    
        r8 = j4i.e(r10, r1, "TIT2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02c1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02c2, code lost:
    
        r1.N(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02c5, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
    
        r10 = r1.m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x02ca, code lost:
    
        if (r6.isEmpty() != false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x02cc, code lost:
    
        r12 = new tg7(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005e, code lost:
    
        if (r10 >= r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0060, code lost:
    
        dog.g("MetadataUtil", "Skipped empty metadata entry");
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0065, code lost:
    
        r8 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x02b6, code lost:
    
        if (r8 == null) goto L249;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x02b8, code lost:
    
        r6.add(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x02bb, code lost:
    
        r0 = 8;
        r11 = 1;
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        r13 = r13 + r10;
        r10 = r1.m();
        r8 = (r10 >> 24) & jq7.d4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        if ((r13 - r1.b) >= r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0077, code lost:
    
        dog.g("MetadataUtil", "Skipped empty metadata entry: ".concat(xv5.e(r10)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0082, code lost:
    
        r1.N(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008d, code lost:
    
        if (r8 == 169) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0091, code lost:
    
        if (r8 == 253) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0096, code lost:
    
        if (r10 != 1735291493) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0098, code lost:
    
        r3 = in5.a(j4i.c(r1) - r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a1, code lost:
    
        if (r3 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a3, code lost:
    
        r8 = new nse("TCON", r12, xp5.u(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x02b3, code lost:
    
        r1.N(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ae, code lost:
    
        dog.g("MetadataUtil", "Failed to parse standard genre code");
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f0, code lost:
    
        r8 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b7, code lost:
    
        if (r10 != 1684632427) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b9, code lost:
    
        r8 = j4i.b(r10, r1, "TPOS");
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c4, code lost:
    
        if (r10 != 1953655662) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c6, code lost:
    
        r8 = j4i.b(r10, r1, "TRCK");
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d1, code lost:
    
        if (r10 != 1953329263) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d3, code lost:
    
        r8 = j4i.d(r10, "TBPM", r1, r11, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00df, code lost:
    
        if (r10 != 1668311404) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e1, code lost:
    
        r8 = j4i.d(r10, "TCMP", r1, r11, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ec, code lost:
    
        if (r10 != 1668249202) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ee, code lost:
    
        if (r25 == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f3, code lost:
    
        r8 = j4i.a(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00fd, code lost:
    
        if (r10 != 1631670868) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ff, code lost:
    
        r8 = j4i.e(r10, r1, "TPE2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x010a, code lost:
    
        if (r10 != 1936682605) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x010c, code lost:
    
        r8 = j4i.e(r10, r1, "TSOT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0117, code lost:
    
        if (r10 != 1936679276) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0119, code lost:
    
        r8 = j4i.e(r10, r1, "TSOA");
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0124, code lost:
    
        if (r10 != 1936679282) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0126, code lost:
    
        r8 = j4i.e(r10, r1, "TSOP");
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0131, code lost:
    
        if (r10 != 1936679265) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0133, code lost:
    
        r8 = j4i.e(r10, r1, "TSO2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x013e, code lost:
    
        if (r10 != 1936679791) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0140, code lost:
    
        r8 = j4i.e(r10, r1, "TSOC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x014b, code lost:
    
        if (r10 != 1920233063) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x014d, code lost:
    
        r8 = j4i.d(r10, "ITUNESADVISORY", r1, false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0159, code lost:
    
        if (r10 != 1885823344) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x015b, code lost:
    
        r8 = j4i.d(r10, "ITUNESGAPLESS", r1, false, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0167, code lost:
    
        if (r10 != 1936683886) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0169, code lost:
    
        r8 = j4i.e(r10, r1, "TVSHOWSORT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0174, code lost:
    
        if (r10 != 1953919848) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0176, code lost:
    
        r8 = j4i.e(r10, r1, "TVSHOW");
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0181, code lost:
    
        if (r10 != 757935405) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0183, code lost:
    
        r0 = r12;
        r3 = r0;
        r8 = -1;
        r9 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0187, code lost:
    
        r10 = r1.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0189, code lost:
    
        if (r10 >= r13) goto L250;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x018b, code lost:
    
        r14 = r1.m();
        r12 = r1.m();
        r1.O(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x019a, code lost:
    
        if (r12 != 1835360622) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01a6, code lost:
    
        if (r12 != 1851878757) goto L252;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:212:0x036a  */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static tg7 k(ri7 ri7Var, boolean z) {
        int i;
        tg7 tg7Var;
        tg7 b;
        tg7 tg7Var2;
        tg7 tg7Var3;
        int i2;
        r18 r18Var = ri7Var.e;
        int i3 = 8;
        r18Var.N(8);
        tg7 tg7Var4 = new tg7(new rg7[0]);
        while (r18Var.a() >= i3) {
            int i4 = r18Var.b;
            int m = r18Var.m();
            int m2 = r18Var.m();
            boolean z2 = true;
            String str = null;
            if (m2 == 1835365473) {
                r18Var.N(i4);
                int i5 = i4 + m;
                r18Var.O(i3);
                a(r18Var);
                while (true) {
                    int i6 = r18Var.b;
                    if (i6 >= i5) {
                        break;
                    }
                    int m3 = r18Var.m();
                    if (r18Var.m() == 1768715124) {
                        break;
                    }
                    r18Var.N(i6 + m3);
                    i3 = 8;
                    z2 = true;
                    str = null;
                }
                tg7 tg7Var5 = null;
                tg7Var4 = tg7Var4.b(tg7Var5);
                i = 8;
            } else {
                if (m2 == 1936553057) {
                    r18Var.N(i4);
                    int i7 = i4 + m;
                    r18Var.O(12);
                    while (true) {
                        int i8 = r18Var.b;
                        if (i8 >= i7) {
                            i = 8;
                            break;
                        }
                        int m4 = r18Var.m();
                        if (r18Var.m() != 1935766900) {
                            r18Var.N(i8 + m4);
                        } else if (m4 < 16) {
                            tg7Var3 = null;
                            i = 8;
                        } else {
                            r18Var.O(4);
                            int i9 = -1;
                            int i10 = 0;
                            for (int i11 = 0; i11 < 2; i11++) {
                                int A = r18Var.A();
                                int A2 = r18Var.A();
                                if (A == 0) {
                                    i9 = A2;
                                } else if (A == 1) {
                                    i10 = A2;
                                }
                            }
                            if (i9 == 12) {
                                i2 = 240;
                            } else if (i9 == 13) {
                                i2 = jq7.E1;
                            } else if (i9 != 21) {
                                i2 = -2147483647;
                            } else {
                                i = 8;
                                if (r18Var.a() >= 8 && r18Var.b + 8 <= i7) {
                                    int m5 = r18Var.m();
                                    int m6 = r18Var.m();
                                    if (m5 >= 12 && m6 == 1936877170) {
                                        i2 = r18Var.B();
                                        if (i2 != -2147483647) {
                                            tg7Var3 = new tg7(new bma(i2, i10));
                                        }
                                    }
                                }
                                i2 = -2147483647;
                                if (i2 != -2147483647) {
                                }
                            }
                            i = 8;
                            if (i2 != -2147483647) {
                            }
                        }
                    }
                    tg7Var3 = null;
                    b = tg7Var4.b(tg7Var3);
                } else {
                    i = 8;
                    if (m2 == -1451722374) {
                        short x = r18Var.x();
                        r18Var.O(2);
                        String y = r18Var.y(x, StandardCharsets.UTF_8);
                        int max = Math.max(y.lastIndexOf(43), y.lastIndexOf(45));
                        try {
                            tg7Var2 = new tg7(new vi7(Float.parseFloat(y.substring(0, max)), Float.parseFloat(y.substring(max, y.length() - 1))));
                        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                            tg7Var2 = null;
                        }
                        b = tg7Var4.b(tg7Var2);
                    } else if (m2 == 1667788908) {
                        try {
                            r18Var.O(5);
                            int m7 = r18Var.m();
                            ArrayList arrayList = new ArrayList();
                            for (int i12 = 0; i12 < m7; i12++) {
                                long u = r18Var.u() / 10000;
                                if (u < 0) {
                                    u = -9223372036854775807L;
                                }
                                tg7Var = null;
                                try {
                                    arrayList.add(new jk1(u, -9223372036854775807L, false, new h06(null, r18Var.y(r18Var.A(), StandardCharsets.UTF_8))));
                                } catch (IndexOutOfBoundsException unused2) {
                                }
                            }
                            tg7Var = null;
                            if (!arrayList.isEmpty()) {
                                tg7Var = new tg7(arrayList);
                            }
                        } catch (IndexOutOfBoundsException unused3) {
                            tg7Var = null;
                        }
                        b = tg7Var4.b(tg7Var);
                    }
                }
                tg7Var4 = b;
            }
            r18Var.N(i4 + m);
            i3 = i;
        }
        return tg7Var4;
    }
}
