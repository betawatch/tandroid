// default package

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.AbstractMap;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class ka4 {
    public static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
    public static final Charset b = StandardCharsets.ISO_8859_1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d A[LOOP:0: B:13:0x0022->B:20:0x004d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(String str, xt7 xt7Var, lm0 lm0Var, Charset charset) {
        int i;
        int ordinal = xt7Var.ordinal();
        int i2 = 0;
        if (ordinal == 1) {
            int length = str.length();
            while (i2 < length) {
                int charAt = str.charAt(i2) - '0';
                int i3 = i2 + 2;
                if (i3 < length) {
                    lm0Var.b(((str.charAt(i2 + 1) - '0') * 10) + (charAt * 100) + (str.charAt(i3) - '0'), 10);
                    i2 += 3;
                } else {
                    i2++;
                    if (i2 < length) {
                        lm0Var.b((charAt * 10) + (str.charAt(i2) - '0'), 7);
                        i2 = i3;
                    } else {
                        lm0Var.b(charAt, 4);
                    }
                }
            }
            return;
        }
        if (ordinal == 2) {
            int length2 = str.length();
            while (i2 < length2) {
                char charAt2 = str.charAt(i2);
                int[] iArr = a;
                int i4 = charAt2 < '`' ? iArr[charAt2] : -1;
                if (i4 == -1) {
                    throw new p60();
                }
                int i5 = i2 + 1;
                if (i5 < length2) {
                    char charAt3 = str.charAt(i5);
                    int i6 = charAt3 < '`' ? iArr[charAt3] : -1;
                    if (i6 == -1) {
                        throw new p60();
                    }
                    lm0Var.b((i4 * 45) + i6, 11);
                    i2 += 2;
                } else {
                    lm0Var.b(i4, 6);
                    i2 = i5;
                }
            }
            return;
        }
        if (ordinal == 4) {
            byte[] bytes = str.getBytes(charset);
            int length3 = bytes.length;
            while (i2 < length3) {
                lm0Var.b(bytes[i2], 8);
                i2++;
            }
            return;
        }
        if (ordinal != 6) {
            throw new p60("Invalid mode: " + xt7Var);
        }
        Charset charset2 = dwb.b;
        if (charset2 == null) {
            throw new p60("SJIS Charset not supported on this platform");
        }
        byte[] bytes2 = str.getBytes(charset2);
        if (bytes2.length % 2 != 0) {
            throw new p60("Kanji byte size not even");
        }
        int length4 = bytes2.length - 1;
        while (i2 < length4) {
            int i7 = ((bytes2[i2] & 255) << 8) | (bytes2[i2 + 1] & 255);
            int i8 = 33088;
            if (i7 < 33088 || i7 > 40956) {
                if (i7 < 57408 || i7 > 60351) {
                    i = -1;
                    if (i != -1) {
                        throw new p60("Invalid byte sequence");
                    }
                    lm0Var.b(((i >> 8) * v28.V2) + (i & v28.d4), 13);
                    i2 += 2;
                } else {
                    i8 = 49472;
                }
            }
            i = i7 - i8;
            if (i != -1) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:170:0x0473, code lost:
    
        if (r9 < 8) goto L204;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02a1 A[LOOP:2: B:49:0x029f->B:50:0x02a1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static rlc b(String str, rb4 rb4Var, AbstractMap abstractMap) {
        Charset forName;
        int i;
        int i2;
        xt7 xt7Var;
        int i3;
        kyc kycVar;
        kyc kycVar2;
        lm0 lm0Var;
        nn1 a2;
        int length;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        byte[][] bArr;
        ha4 ha4Var = ha4.x;
        int i9 = 0;
        int i10 = 1;
        boolean z = abstractMap.containsKey(ha4Var) && Boolean.parseBoolean(abstractMap.get(ha4Var).toString());
        ha4 ha4Var2 = ha4.w;
        boolean z2 = abstractMap.containsKey(ha4Var2) && Boolean.parseBoolean(abstractMap.get(ha4Var2).toString());
        ha4 ha4Var3 = ha4.b;
        boolean containsKey = abstractMap.containsKey(ha4Var3);
        Charset charset = b;
        if (containsKey) {
            try {
                forName = Charset.forName(abstractMap.get(ha4Var3).toString());
            } catch (UnsupportedCharsetException unused) {
            }
            xt7 xt7Var2 = xt7.h;
            int i11 = 8;
            int i12 = 4;
            if (z2) {
                i = 0;
                i2 = 1;
                Charset charset2 = dwb.b;
                if (charset2 != null && charset2.equals(forName) && c(str)) {
                    xt7Var = xt7.r;
                } else {
                    boolean z3 = false;
                    boolean z4 = false;
                    int i13 = 0;
                    while (true) {
                        if (i13 < str.length()) {
                            char charAt = str.charAt(i13);
                            if (charAt < '0' || charAt > '9') {
                                if ((charAt < '`' ? a[charAt] : -1) == -1) {
                                    break;
                                }
                                z3 = true;
                            } else {
                                z4 = true;
                            }
                            i13++;
                        } else if (z3) {
                            xt7Var = xt7.e;
                        } else if (z4) {
                            xt7Var = xt7.d;
                        }
                    }
                    xt7Var = xt7Var2;
                }
                lm0 lm0Var2 = new lm0();
                if (xt7Var == xt7Var2 && containsKey && (a2 = nn1.a(forName)) != null) {
                    i3 = 4;
                    lm0Var2.b(7, 4);
                    lm0Var2.b(a2.a[0], 8);
                } else {
                    i3 = 4;
                }
                if (z) {
                    lm0Var2.b(5, i3);
                }
                lm0Var2.b(xt7Var.b, i3);
                lm0 lm0Var3 = new lm0();
                a(str, xt7Var, lm0Var3, forName);
                ha4 ha4Var4 = ha4.r;
                if (!abstractMap.containsKey(ha4Var4)) {
                    int a3 = xt7Var.a(kyc.c(1)) + lm0Var2.b + lm0Var3.b;
                    int i14 = 1;
                    while (i14 <= 40) {
                        kyc c = kyc.c(i14);
                        if (d(a3, c, rb4Var)) {
                            int a4 = xt7Var.a(c) + lm0Var2.b + lm0Var3.b;
                            int i15 = 1;
                            while (i15 <= 40) {
                                kyc c2 = kyc.c(i15);
                                if (d(a4, c2, rb4Var)) {
                                    kycVar = c2;
                                } else {
                                    i15++;
                                    i11 = 8;
                                    i = 0;
                                }
                            }
                            throw new p60("Data too big");
                        }
                        i14++;
                        i11 = 8;
                        i = 0;
                    }
                    throw new p60("Data too big");
                }
                kycVar = kyc.c(Integer.parseInt(abstractMap.get(ha4Var4).toString()));
                if (!d(xt7Var.a(kycVar) + lm0Var2.b + lm0Var3.b, kycVar, rb4Var)) {
                    throw new p60("Data too big for requested version");
                }
                lm0 lm0Var4 = new lm0();
                int i16 = lm0Var2.b;
                lm0Var4.c(i16);
                for (int i17 = i; i17 < i16; i17++) {
                    lm0Var4.a(lm0Var2.d(i17));
                }
                int e = xt7Var == xt7Var2 ? lm0Var3.e() : str.length();
                int a5 = xt7Var.a(kycVar);
                int i18 = 1 << a5;
                if (e >= i18) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(e);
                    sb.append(" is bigger than ");
                    sb.append(i18 - 1);
                    throw new p60(sb.toString());
                }
                lm0Var4.b(e, a5);
                int i19 = lm0Var3.b;
                lm0Var4.c(lm0Var4.b + i19);
                for (int i20 = i; i20 < i19; i20++) {
                    lm0Var4.a(lm0Var3.d(i20));
                }
                xt7Var2 = xt7Var;
                kycVar2 = kycVar;
                lm0Var = lm0Var4;
            } else {
                if (forName.equals(charset)) {
                    forName = null;
                }
                tq4 tq4Var = new tq4();
                tq4Var.b = str;
                tq4Var.a = z;
                tq4Var.c = new rz3(str, forName);
                tq4Var.d = rb4Var;
                rb4 rb4Var2 = (rb4) tq4Var.d;
                kyc[] kycVarArr = {tq4.t(1), tq4.t(2), tq4.t(3)};
                z63[] z63VarArr = {tq4Var.l(kycVarArr[0]), tq4Var.l(kycVarArr[1]), tq4Var.l(kycVarArr[2])};
                int i21 = 0;
                int i22 = -1;
                int i23 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                for (int i24 = 3; i21 < i24; i24 = 3) {
                    z63 z63Var = z63VarArr[i21];
                    int i25 = i10;
                    int t = z63Var.t((kyc) z63Var.c);
                    if (d(t, kycVarArr[i21], rb4Var2) && t < i23) {
                        i22 = i21;
                        i23 = t;
                    }
                    i21++;
                    i10 = i25;
                }
                i2 = i10;
                if (i22 < 0) {
                    throw new p60("Data too big for any version");
                }
                z63 z63Var2 = z63VarArr[i22];
                lm0 lm0Var5 = new lm0();
                ArrayList arrayList = (ArrayList) z63Var2.b;
                int size = arrayList.size();
                int i26 = 0;
                while (i26 < size) {
                    Object obj = arrayList.get(i26);
                    i26++;
                    ot7 ot7Var = (ot7) obj;
                    int i27 = ot7Var.c;
                    z63 z63Var3 = ot7Var.e;
                    int i28 = i9;
                    tq4 tq4Var2 = (tq4) z63Var3.d;
                    xt7 xt7Var3 = ot7Var.a;
                    lm0Var5.b(xt7Var3.b, i12);
                    int i29 = ot7Var.d;
                    if (i29 > 0) {
                        lm0Var5.b(ot7Var.a(), xt7Var3.a((kyc) z63Var3.c));
                    }
                    if (xt7Var3 == xt7.n) {
                        lm0Var5.b(nn1.a(((rz3) tq4Var2.c).a[i27].charset()).a[i28], 8);
                    } else if (i29 > 0) {
                        String str2 = (String) tq4Var2.b;
                        int i30 = ot7Var.b;
                        a(str2.substring(i30, i29 + i30), xt7Var3, lm0Var5, ((rz3) tq4Var2.c).a[i27].charset());
                    }
                    i9 = i28;
                    i12 = 4;
                }
                i = i9;
                kycVar2 = (kyc) z63Var2.c;
                lm0Var = lm0Var5;
            }
            v6e v6eVar = kycVar2.c[rb4Var.ordinal()];
            int i31 = kycVar2.d;
            int i32 = v6eVar.a;
            jyc[] jycVarArr = (jyc[]) v6eVar.b;
            length = jycVarArr.length;
            i4 = i;
            int i33 = i4;
            while (i4 < length) {
                i33 += jycVarArr[i4].a;
                i4++;
            }
            int i34 = i31 - (i33 * i32);
            i5 = i34 << 3;
            if (lm0Var.b <= i5) {
                throw new p60("data bits cannot fit in the QR Code" + lm0Var.b + " > " + i5);
            }
            for (int i35 = i; i35 < 4 && lm0Var.b < i5; i35++) {
                lm0Var.a(i);
            }
            boolean z5 = i;
            int i36 = lm0Var.b & 7;
            if (i36 > 0) {
                while (i36 < i11) {
                    lm0Var.a(z5);
                    i36++;
                    z5 = 0;
                }
            }
            int e2 = i34 - lm0Var.e();
            for (int i37 = 0; i37 < e2; i37++) {
                lm0Var.b((i37 & 1) == 0 ? v28.L3 : 17, i11);
            }
            if (lm0Var.b != i5) {
                throw new p60("Bits size does not equal capacity");
            }
            int i38 = 0;
            for (jyc jycVar : jycVarArr) {
                i38 += jycVar.a;
            }
            if (lm0Var.e() != i34) {
                throw new p60("Number of bits and data bytes does not match");
            }
            ArrayList arrayList2 = new ArrayList(i38);
            int i39 = 0;
            int i40 = 0;
            int i41 = 0;
            int i42 = 0;
            while (i39 < i38) {
                int i43 = i2;
                int[] iArr = new int[i43];
                int[] iArr2 = new int[i43];
                if (i39 >= i38) {
                    throw new p60("Block ID too large");
                }
                int i44 = i31 % i38;
                int i45 = i38 - i44;
                int i46 = i31 / i38;
                int i47 = i34 / i38;
                int i48 = i47 + 1;
                int i49 = i46 - i47;
                int i50 = (i46 + 1) - i48;
                if (i49 != i50) {
                    throw new p60("EC bytes mismatch");
                }
                if (i38 != i45 + i44) {
                    throw new p60("RS blocks mismatch");
                }
                if (i31 != ((i48 + i50) * i44) + ((i47 + i49) * i45)) {
                    throw new p60("Total bytes mismatch");
                }
                if (i39 < i45) {
                    iArr[0] = i47;
                    iArr2[0] = i49;
                } else {
                    iArr[0] = i48;
                    iArr2[0] = i50;
                }
                int i51 = iArr[0];
                byte[] bArr2 = new byte[i51];
                int i52 = i40 << 3;
                int i53 = i39;
                int i54 = 0;
                while (i54 < i51) {
                    int i55 = i54;
                    int i56 = i38;
                    int i57 = 0;
                    for (int i58 = 0; i58 < 8; i58++) {
                        if (lm0Var.d(i52)) {
                            i57 |= 1 << (7 - i58);
                        }
                        i52++;
                    }
                    bArr2[i55] = (byte) i57;
                    i54 = i55 + 1;
                    i38 = i56;
                }
                int i59 = i38;
                int i60 = iArr2[0];
                int[] iArr3 = new int[i51 + i60];
                for (int i61 = 0; i61 < i51; i61++) {
                    iArr3[i61] = bArr2[i61] & 255;
                }
                new at4(h45.l).Y(iArr3, i60);
                byte[] bArr3 = new byte[i60];
                int i62 = 0;
                while (i62 < i60) {
                    int[] iArr4 = iArr3;
                    bArr3[i62] = (byte) iArr4[i51 + i62];
                    i62++;
                    iArr3 = iArr4;
                }
                arrayList2.add(new in0(bArr2, bArr3));
                i41 = Math.max(i41, i51);
                i42 = Math.max(i42, i60);
                i40 += iArr[0];
                i39 = i53 + 1;
                i38 = i59;
                i2 = 1;
            }
            if (i34 != i40) {
                throw new p60("Data bytes does not match offset");
            }
            lm0 lm0Var6 = new lm0();
            for (int i63 = 0; i63 < i41; i63++) {
                int size2 = arrayList2.size();
                int i64 = 0;
                while (i64 < size2) {
                    Object obj2 = arrayList2.get(i64);
                    i64++;
                    byte[] bArr4 = ((in0) obj2).a;
                    if (i63 < bArr4.length) {
                        lm0Var6.b(bArr4[i63], 8);
                    }
                }
            }
            for (int i65 = 0; i65 < i42; i65++) {
                int size3 = arrayList2.size();
                int i66 = 0;
                while (i66 < size3) {
                    Object obj3 = arrayList2.get(i66);
                    i66++;
                    byte[] bArr5 = ((in0) obj3).b;
                    if (i65 < bArr5.length) {
                        lm0Var6.b(bArr5[i65], 8);
                    }
                }
            }
            if (i31 != lm0Var6.e()) {
                StringBuilder l = bxb.l(i31, "Interleaving error: ", " and ");
                l.append(lm0Var6.e());
                l.append(" differ.");
                throw new p60(l.toString());
            }
            rlc rlcVar = new rlc();
            rlcVar.b = -1;
            rlcVar.d = rb4Var;
            rlcVar.c = xt7Var2;
            rlcVar.e = kycVar2;
            int i67 = (kycVar2.a << 2) + 17;
            nm0 nm0Var = new nm0(i67, i67);
            ha4 ha4Var5 = ha4.s;
            if (abstractMap.containsKey(ha4Var5)) {
                i7 = Integer.parseInt(abstractMap.get(ha4Var5).toString());
                i6 = 8;
                if (i7 >= 0) {
                }
            } else {
                i6 = 8;
            }
            i7 = -1;
            if (i7 == -1) {
                int i68 = -1;
                int i69 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i70 = 0;
                while (i70 < i6) {
                    f2e.a(lm0Var6, rb4Var, kycVar2, i70, nm0Var);
                    int i71 = 0;
                    int a6 = fgf.a(nm0Var, false) + fgf.a(nm0Var, true);
                    byte[][] bArr6 = (byte[][]) nm0Var.d;
                    int i72 = nm0Var.b;
                    int i73 = nm0Var.c;
                    int i74 = 0;
                    int i75 = 0;
                    while (i74 < i73 - 1) {
                        byte[] bArr7 = bArr6[i74];
                        int i76 = i75;
                        int i77 = i71;
                        while (i77 < i72 - 1) {
                            byte b2 = bArr7[i77];
                            int i78 = i77 + 1;
                            int i79 = a6;
                            if (b2 == bArr7[i78]) {
                                byte[] bArr8 = bArr6[i74 + 1];
                                if (b2 == bArr8[i77] && b2 == bArr8[i78]) {
                                    i76++;
                                }
                            }
                            a6 = i79;
                            i77 = i78;
                        }
                        i74++;
                        i75 = i76;
                        i71 = 0;
                    }
                    int i80 = (i75 * 3) + a6;
                    int i81 = 0;
                    int i82 = 0;
                    while (i81 < i73) {
                        int i83 = i82;
                        int i84 = 0;
                        while (i84 < i72) {
                            byte[] bArr9 = bArr6[i81];
                            int i85 = i70;
                            int i86 = i84 + 6;
                            if (i86 < i72) {
                                i8 = i68;
                                if (bArr9[i84] == 1 && bArr9[i84 + 1] == 0 && bArr9[i84 + 2] == 1 && bArr9[i84 + 3] == 1 && bArr9[i84 + 4] == 1 && bArr9[i84 + 5] == 0 && bArr9[i86] == 1) {
                                    int i87 = i84 - 4;
                                    if (i87 >= 0 && bArr9.length >= i84) {
                                        while (i87 < i84) {
                                            int i88 = i87;
                                            if (bArr9[i87] != 1) {
                                                i87 = i88 + 1;
                                            }
                                        }
                                        i83++;
                                    }
                                    int i89 = i84 + 7;
                                    int i90 = i84 + 11;
                                    if (i89 >= 0 && bArr9.length >= i90) {
                                        int i91 = i89;
                                        while (i91 < i90) {
                                            int i92 = i91;
                                            int i93 = i90;
                                            if (bArr9[i92] == 1) {
                                                break;
                                            }
                                            i91 = i92 + 1;
                                            i90 = i93;
                                        }
                                        i83++;
                                    }
                                }
                            } else {
                                i8 = i68;
                            }
                            int i94 = i81 + 6;
                            if (i94 < i73) {
                                byte b3 = 1;
                                if (bArr6[i81][i84] == 1 && bArr6[i81 + 1][i84] == 0 && bArr6[i81 + 2][i84] == 1 && bArr6[i81 + 3][i84] == 1 && bArr6[i81 + 4][i84] == 1 && bArr6[i81 + 5][i84] == 0 && bArr6[i94][i84] == 1) {
                                    int i95 = i81 - 4;
                                    if (i95 >= 0 && bArr6.length >= i81) {
                                        while (i95 < i81) {
                                            if (bArr6[i95][i84] != b3) {
                                                i95++;
                                                b3 = 1;
                                            }
                                        }
                                        bArr = bArr6;
                                        i83++;
                                        i84++;
                                        bArr6 = bArr;
                                        i68 = i8;
                                        i70 = i85;
                                    }
                                    int i96 = i81 + 7;
                                    int i97 = i81 + 11;
                                    if (i96 >= 0 && bArr6.length >= i97) {
                                        while (i96 < i97) {
                                            bArr = bArr6;
                                            if (bArr6[i96][i84] != 1) {
                                                i96++;
                                                bArr6 = bArr;
                                            }
                                        }
                                        bArr = bArr6;
                                        i83++;
                                        i84++;
                                        bArr6 = bArr;
                                        i68 = i8;
                                        i70 = i85;
                                    }
                                }
                            }
                            bArr = bArr6;
                            i84++;
                            bArr6 = bArr;
                            i68 = i8;
                            i70 = i85;
                        }
                        i81++;
                        i82 = i83;
                    }
                    byte[][] bArr10 = bArr6;
                    int i98 = i70;
                    int i99 = i68;
                    int i100 = (i82 * 40) + i80;
                    int i101 = 0;
                    for (int i102 = 0; i102 < i73; i102++) {
                        byte[] bArr11 = bArr10[i102];
                        for (int i103 = 0; i103 < i72; i103++) {
                            if (bArr11[i103] == 1) {
                                i101++;
                            }
                        }
                    }
                    int i104 = i73 * i72;
                    int abs = (((Math.abs((i101 << 1) - i104) * 10) / i104) * 10) + i100;
                    if (abs < i69) {
                        i69 = abs;
                        i68 = i98;
                    } else {
                        i68 = i99;
                    }
                    i70 = i98 + 1;
                    i6 = 8;
                }
                i7 = i68;
            }
            rlcVar.b = i7;
            f2e.a(lm0Var6, rb4Var, kycVar2, i7, nm0Var);
            rlcVar.f = nm0Var;
            return rlcVar;
        }
        forName = charset;
        xt7 xt7Var22 = xt7.h;
        int i112 = 8;
        int i122 = 4;
        if (z2) {
        }
        v6e v6eVar2 = kycVar2.c[rb4Var.ordinal()];
        int i312 = kycVar2.d;
        int i322 = v6eVar2.a;
        jyc[] jycVarArr2 = (jyc[]) v6eVar2.b;
        length = jycVarArr2.length;
        i4 = i;
        int i332 = i4;
        while (i4 < length) {
        }
        int i342 = i312 - (i332 * i322);
        i5 = i342 << 3;
        if (lm0Var.b <= i5) {
        }
    }

    public static boolean c(String str) {
        byte[] bytes = str.getBytes(dwb.b);
        int length = bytes.length;
        if (length % 2 != 0) {
            return false;
        }
        for (int i = 0; i < length; i += 2) {
            int i2 = bytes[i] & 255;
            if ((i2 < 129 || i2 > 159) && (i2 < 224 || i2 > 235)) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(int i, kyc kycVar, rb4 rb4Var) {
        int i2 = kycVar.d;
        v6e v6eVar = kycVar.c[rb4Var.ordinal()];
        byte b2 = v6eVar.a;
        int i3 = 0;
        for (jyc jycVar : (jyc[]) v6eVar.b) {
            i3 += jycVar.a;
        }
        return i2 - (i3 * b2) >= (i + 7) / 8;
    }
}
