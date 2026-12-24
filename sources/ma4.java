// default package

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.AbstractMap;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class ma4 {
    public static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
    public static final Charset b = StandardCharsets.ISO_8859_1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d A[LOOP:0: B:13:0x0022->B:20:0x004d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(String str, lu7 lu7Var, lm0 lm0Var, Charset charset) {
        int i;
        int ordinal = lu7Var.ordinal();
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
            throw new p60("Invalid mode: " + lu7Var);
        }
        Charset charset2 = bxb.b;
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
                    lm0Var.b(((i >> 8) * j38.V2) + (i & j38.d4), 13);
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
    /* JADX WARN: Removed duplicated region for block: B:229:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02a1 A[LOOP:2: B:49:0x029f->B:50:0x02a1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static dy6 b(String str, tb4 tb4Var, AbstractMap abstractMap) {
        Charset forName;
        int i;
        int i2;
        lu7 lu7Var;
        int i3;
        vzc vzcVar;
        vzc vzcVar2;
        lm0 lm0Var;
        pn1 a2;
        int length;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        byte[][] bArr;
        int i13;
        ja4 ja4Var = ja4.x;
        int i14 = 0;
        int i15 = 1;
        boolean z = abstractMap.containsKey(ja4Var) && Boolean.parseBoolean(abstractMap.get(ja4Var).toString());
        ja4 ja4Var2 = ja4.w;
        boolean z2 = abstractMap.containsKey(ja4Var2) && Boolean.parseBoolean(abstractMap.get(ja4Var2).toString());
        ja4 ja4Var3 = ja4.b;
        boolean containsKey = abstractMap.containsKey(ja4Var3);
        Charset charset = b;
        if (containsKey) {
            try {
                forName = Charset.forName(abstractMap.get(ja4Var3).toString());
            } catch (UnsupportedCharsetException unused) {
            }
            lu7 lu7Var2 = lu7.h;
            int i16 = 8;
            int i17 = 4;
            if (z2) {
                i = 0;
                i2 = 1;
                Charset charset2 = bxb.b;
                if (charset2 != null && charset2.equals(forName) && c(str)) {
                    lu7Var = lu7.r;
                } else {
                    boolean z3 = false;
                    boolean z4 = false;
                    int i18 = 0;
                    while (true) {
                        if (i18 < str.length()) {
                            char charAt = str.charAt(i18);
                            if (charAt < '0' || charAt > '9') {
                                if ((charAt < '`' ? a[charAt] : -1) == -1) {
                                    break;
                                }
                                z3 = true;
                            } else {
                                z4 = true;
                            }
                            i18++;
                        } else if (z3) {
                            lu7Var = lu7.e;
                        } else if (z4) {
                            lu7Var = lu7.d;
                        }
                    }
                    lu7Var = lu7Var2;
                }
                lm0 lm0Var2 = new lm0();
                if (lu7Var == lu7Var2 && containsKey && (a2 = pn1.a(forName)) != null) {
                    i3 = 4;
                    lm0Var2.b(7, 4);
                    lm0Var2.b(a2.a[0], 8);
                } else {
                    i3 = 4;
                }
                if (z) {
                    lm0Var2.b(5, i3);
                }
                lm0Var2.b(lu7Var.b, i3);
                lm0 lm0Var3 = new lm0();
                a(str, lu7Var, lm0Var3, forName);
                ja4 ja4Var4 = ja4.r;
                if (!abstractMap.containsKey(ja4Var4)) {
                    int a3 = lu7Var.a(vzc.c(1)) + lm0Var2.b + lm0Var3.b;
                    int i19 = 1;
                    while (i19 <= 40) {
                        vzc c = vzc.c(i19);
                        if (d(a3, c, tb4Var)) {
                            int a4 = lu7Var.a(c) + lm0Var2.b + lm0Var3.b;
                            int i20 = 1;
                            while (i20 <= 40) {
                                vzc c2 = vzc.c(i20);
                                if (d(a4, c2, tb4Var)) {
                                    vzcVar = c2;
                                } else {
                                    i20++;
                                    i16 = 8;
                                    i = 0;
                                }
                            }
                            throw new p60("Data too big");
                        }
                        i19++;
                        i16 = 8;
                        i = 0;
                    }
                    throw new p60("Data too big");
                }
                vzcVar = vzc.c(Integer.parseInt(abstractMap.get(ja4Var4).toString()));
                if (!d(lu7Var.a(vzcVar) + lm0Var2.b + lm0Var3.b, vzcVar, tb4Var)) {
                    throw new p60("Data too big for requested version");
                }
                lm0 lm0Var4 = new lm0();
                int i21 = lm0Var2.b;
                lm0Var4.c(i21);
                for (int i22 = i; i22 < i21; i22++) {
                    lm0Var4.a(lm0Var2.d(i22));
                }
                int e = lu7Var == lu7Var2 ? lm0Var3.e() : str.length();
                int a5 = lu7Var.a(vzcVar);
                int i23 = 1 << a5;
                if (e >= i23) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(e);
                    sb.append(" is bigger than ");
                    sb.append(i23 - 1);
                    throw new p60(sb.toString());
                }
                lm0Var4.b(e, a5);
                int i24 = lm0Var3.b;
                lm0Var4.c(lm0Var4.b + i24);
                for (int i25 = i; i25 < i24; i25++) {
                    lm0Var4.a(lm0Var3.d(i25));
                }
                lu7Var2 = lu7Var;
                vzcVar2 = vzcVar;
                lm0Var = lm0Var4;
            } else {
                if (forName.equals(charset)) {
                    forName = null;
                }
                vq4 vq4Var = new vq4();
                vq4Var.b = str;
                vq4Var.a = z;
                vq4Var.c = new tz3(str, forName);
                vq4Var.d = tb4Var;
                tb4 tb4Var2 = (tb4) vq4Var.d;
                vzc[] vzcVarArr = {vq4.t(1), vq4.t(2), vq4.t(3)};
                b73[] b73VarArr = {vq4Var.l(vzcVarArr[0]), vq4Var.l(vzcVarArr[1]), vq4Var.l(vzcVarArr[2])};
                int i26 = 0;
                int i27 = -1;
                int i28 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                for (int i29 = 3; i26 < i29; i29 = 3) {
                    b73 b73Var = b73VarArr[i26];
                    int i30 = i15;
                    int t = b73Var.t((vzc) b73Var.c);
                    if (d(t, vzcVarArr[i26], tb4Var2) && t < i28) {
                        i27 = i26;
                        i28 = t;
                    }
                    i26++;
                    i15 = i30;
                }
                i2 = i15;
                if (i27 < 0) {
                    throw new p60("Data too big for any version");
                }
                b73 b73Var2 = b73VarArr[i27];
                lm0 lm0Var5 = new lm0();
                ArrayList arrayList = (ArrayList) b73Var2.b;
                int size = arrayList.size();
                int i31 = 0;
                while (i31 < size) {
                    Object obj = arrayList.get(i31);
                    i31++;
                    cu7 cu7Var = (cu7) obj;
                    int i32 = cu7Var.c;
                    b73 b73Var3 = cu7Var.e;
                    int i33 = i14;
                    vq4 vq4Var2 = (vq4) b73Var3.d;
                    lu7 lu7Var3 = cu7Var.a;
                    lm0Var5.b(lu7Var3.b, i17);
                    int i34 = cu7Var.d;
                    if (i34 > 0) {
                        lm0Var5.b(cu7Var.a(), lu7Var3.a((vzc) b73Var3.c));
                    }
                    if (lu7Var3 == lu7.n) {
                        lm0Var5.b(pn1.a(((tz3) vq4Var2.c).a[i32].charset()).a[i33], 8);
                    } else if (i34 > 0) {
                        String str2 = (String) vq4Var2.b;
                        int i35 = cu7Var.b;
                        a(str2.substring(i35, i34 + i35), lu7Var3, lm0Var5, ((tz3) vq4Var2.c).a[i32].charset());
                    }
                    i14 = i33;
                    i17 = 4;
                }
                i = i14;
                vzcVar2 = (vzc) b73Var2.c;
                lm0Var = lm0Var5;
            }
            e8e e8eVar = vzcVar2.c[tb4Var.ordinal()];
            int i36 = vzcVar2.d;
            int i37 = e8eVar.a;
            uzc[] uzcVarArr = (uzc[]) e8eVar.b;
            length = uzcVarArr.length;
            i4 = i;
            int i38 = i4;
            while (i4 < length) {
                i38 += uzcVarArr[i4].a;
                i4++;
            }
            int i39 = i36 - (i38 * i37);
            i5 = i39 << 3;
            if (lm0Var.b <= i5) {
                throw new p60("data bits cannot fit in the QR Code" + lm0Var.b + " > " + i5);
            }
            for (int i40 = i; i40 < 4 && lm0Var.b < i5; i40++) {
                lm0Var.a(i);
            }
            boolean z5 = i;
            int i41 = lm0Var.b & 7;
            if (i41 > 0) {
                while (i41 < i16) {
                    lm0Var.a(z5);
                    i41++;
                    z5 = 0;
                }
            }
            int e2 = i39 - lm0Var.e();
            for (int i42 = 0; i42 < e2; i42++) {
                lm0Var.b((i42 & 1) == 0 ? j38.L3 : 17, i16);
            }
            if (lm0Var.b != i5) {
                throw new p60("Bits size does not equal capacity");
            }
            int i43 = 0;
            for (uzc uzcVar : uzcVarArr) {
                i43 += uzcVar.a;
            }
            if (lm0Var.e() != i39) {
                throw new p60("Number of bits and data bytes does not match");
            }
            ArrayList arrayList2 = new ArrayList(i43);
            int i44 = 0;
            int i45 = 0;
            int i46 = 0;
            int i47 = 0;
            while (i44 < i43) {
                int i48 = i2;
                int[] iArr = new int[i48];
                int[] iArr2 = new int[i48];
                if (i44 >= i43) {
                    throw new p60("Block ID too large");
                }
                int i49 = i36 % i43;
                int i50 = i43 - i49;
                int i51 = i36 / i43;
                int i52 = i39 / i43;
                int i53 = i52 + 1;
                int i54 = i51 - i52;
                int i55 = (i51 + 1) - i53;
                if (i54 != i55) {
                    throw new p60("EC bytes mismatch");
                }
                if (i43 != i50 + i49) {
                    throw new p60("RS blocks mismatch");
                }
                if (i36 != ((i53 + i55) * i49) + ((i52 + i54) * i50)) {
                    throw new p60("Total bytes mismatch");
                }
                if (i44 < i50) {
                    iArr[0] = i52;
                    iArr2[0] = i54;
                } else {
                    iArr[0] = i53;
                    iArr2[0] = i55;
                }
                int i56 = iArr[0];
                byte[] bArr2 = new byte[i56];
                int i57 = i45 << 3;
                int i58 = i44;
                int i59 = 0;
                while (i59 < i56) {
                    int i60 = i59;
                    int i61 = i43;
                    int i62 = 0;
                    for (int i63 = 0; i63 < 8; i63++) {
                        if (lm0Var.d(i57)) {
                            i62 |= 1 << (7 - i63);
                        }
                        i57++;
                    }
                    bArr2[i60] = (byte) i62;
                    i59 = i60 + 1;
                    i43 = i61;
                }
                int i64 = i43;
                int i65 = iArr2[0];
                int[] iArr3 = new int[i56 + i65];
                for (int i66 = 0; i66 < i56; i66++) {
                    iArr3[i66] = bArr2[i66] & 255;
                }
                new ct4(j45.l).Y(iArr3, i65);
                byte[] bArr3 = new byte[i65];
                int i67 = 0;
                while (i67 < i65) {
                    int[] iArr4 = iArr3;
                    bArr3[i67] = (byte) iArr4[i56 + i67];
                    i67++;
                    iArr3 = iArr4;
                }
                arrayList2.add(new jn0(bArr2, bArr3));
                i46 = Math.max(i46, i56);
                i47 = Math.max(i47, i65);
                i45 += iArr[0];
                i44 = i58 + 1;
                i43 = i64;
                i2 = 1;
            }
            if (i39 != i45) {
                throw new p60("Data bytes does not match offset");
            }
            lm0 lm0Var6 = new lm0();
            for (int i68 = 0; i68 < i46; i68++) {
                int size2 = arrayList2.size();
                int i69 = 0;
                while (i69 < size2) {
                    Object obj2 = arrayList2.get(i69);
                    i69++;
                    byte[] bArr4 = ((jn0) obj2).a;
                    if (i68 < bArr4.length) {
                        lm0Var6.b(bArr4[i68], 8);
                    }
                }
            }
            for (int i70 = 0; i70 < i47; i70++) {
                int size3 = arrayList2.size();
                int i71 = 0;
                while (i71 < size3) {
                    Object obj3 = arrayList2.get(i71);
                    i71++;
                    byte[] bArr5 = ((jn0) obj3).b;
                    if (i70 < bArr5.length) {
                        lm0Var6.b(bArr5[i70], 8);
                    }
                }
            }
            if (i36 != lm0Var6.e()) {
                StringBuilder k = xyb.k(i36, "Interleaving error: ", " and ");
                k.append(lm0Var6.e());
                k.append(" differ.");
                throw new p60(k.toString());
            }
            dy6 dy6Var = new dy6();
            dy6Var.b = -1;
            dy6Var.d = tb4Var;
            dy6Var.c = lu7Var2;
            dy6Var.e = vzcVar2;
            int i72 = (vzcVar2.a << 2) + 17;
            t11 t11Var = new t11(i72, i72);
            ja4 ja4Var5 = ja4.s;
            if (abstractMap.containsKey(ja4Var5)) {
                i7 = Integer.parseInt(abstractMap.get(ja4Var5).toString());
                i6 = 8;
                if (i7 >= 0) {
                }
            } else {
                i6 = 8;
            }
            i7 = -1;
            if (i7 == -1) {
                int i73 = -1;
                int i74 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i75 = 0;
                while (i75 < i6) {
                    n3e.a(lm0Var6, tb4Var, vzcVar2, i75, t11Var);
                    int i76 = 0;
                    int a6 = lhf.a(t11Var, false) + lhf.a(t11Var, true);
                    byte[][] bArr6 = (byte[][]) t11Var.d;
                    int i77 = 0;
                    int i78 = 0;
                    while (true) {
                        i8 = t11Var.c;
                        int i79 = i8 - 1;
                        i9 = t11Var.b;
                        if (i77 >= i79) {
                            break;
                        }
                        byte[] bArr7 = bArr6[i77];
                        int i80 = i78;
                        int i81 = i76;
                        while (i81 < i9 - 1) {
                            byte b2 = bArr7[i81];
                            int i82 = i81 + 1;
                            int i83 = a6;
                            if (b2 == bArr7[i82]) {
                                byte[] bArr8 = bArr6[i77 + 1];
                                if (b2 == bArr8[i81] && b2 == bArr8[i82]) {
                                    i80++;
                                }
                            }
                            a6 = i83;
                            i81 = i82;
                        }
                        i77++;
                        i78 = i80;
                        i76 = 0;
                    }
                    int i84 = (i78 * 3) + a6;
                    int i85 = 0;
                    for (int i86 = 0; i86 < i8; i86++) {
                        int i87 = 0;
                        while (i87 < i9) {
                            byte[] bArr9 = bArr6[i86];
                            int i88 = i85;
                            int i89 = i87 + 6;
                            if (i89 < i9) {
                                i10 = i75;
                                if (bArr9[i87] == 1 && bArr9[i87 + 1] == 0 && bArr9[i87 + 2] == 1 && bArr9[i87 + 3] == 1 && bArr9[i87 + 4] == 1 && bArr9[i87 + 5] == 0 && bArr9[i89] == 1) {
                                    int i90 = i87 - 4;
                                    if (i90 >= 0 && bArr9.length >= i87) {
                                        while (i90 < i87) {
                                            int i91 = i90;
                                            if (bArr9[i90] != 1) {
                                                i90 = i91 + 1;
                                            }
                                        }
                                        i11 = i88 + 1;
                                        i12 = i86 + 6;
                                        if (i12 < i8) {
                                            i13 = i11;
                                            byte b3 = 1;
                                            if (bArr6[i86][i87] == 1 && bArr6[i86 + 1][i87] == 0 && bArr6[i86 + 2][i87] == 1 && bArr6[i86 + 3][i87] == 1 && bArr6[i86 + 4][i87] == 1 && bArr6[i86 + 5][i87] == 0 && bArr6[i12][i87] == 1) {
                                                int i92 = i86 - 4;
                                                if (i92 >= 0 && bArr6.length >= i86) {
                                                    while (i92 < i86) {
                                                        if (bArr6[i92][i87] != b3) {
                                                            i92++;
                                                            b3 = 1;
                                                        }
                                                    }
                                                    bArr = bArr6;
                                                    i85 = i13 + 1;
                                                    i87++;
                                                    bArr6 = bArr;
                                                    i75 = i10;
                                                }
                                                int i93 = i86 + 7;
                                                int i94 = i86 + 11;
                                                if (i93 >= 0 && bArr6.length >= i94) {
                                                    while (i93 < i94) {
                                                        bArr = bArr6;
                                                        if (bArr6[i93][i87] != 1) {
                                                            i93++;
                                                            bArr6 = bArr;
                                                        }
                                                    }
                                                    bArr = bArr6;
                                                    i85 = i13 + 1;
                                                    i87++;
                                                    bArr6 = bArr;
                                                    i75 = i10;
                                                }
                                            }
                                            bArr = bArr6;
                                        } else {
                                            bArr = bArr6;
                                            i13 = i11;
                                        }
                                        i85 = i13;
                                        i87++;
                                        bArr6 = bArr;
                                        i75 = i10;
                                    }
                                    int i95 = i87 + 7;
                                    int i96 = i87 + 11;
                                    if (i95 >= 0 && bArr9.length >= i96) {
                                        int i97 = i95;
                                        while (i97 < i96) {
                                            int i98 = i97;
                                            int i99 = i96;
                                            if (bArr9[i98] != 1) {
                                                i97 = i98 + 1;
                                                i96 = i99;
                                            }
                                        }
                                        i11 = i88 + 1;
                                        i12 = i86 + 6;
                                        if (i12 < i8) {
                                        }
                                        i85 = i13;
                                        i87++;
                                        bArr6 = bArr;
                                        i75 = i10;
                                    }
                                }
                            } else {
                                i10 = i75;
                            }
                            i11 = i88;
                            i12 = i86 + 6;
                            if (i12 < i8) {
                            }
                            i85 = i13;
                            i87++;
                            bArr6 = bArr;
                            i75 = i10;
                        }
                    }
                    byte[][] bArr10 = bArr6;
                    int i100 = i75;
                    int i101 = (i85 * 40) + i84;
                    int i102 = 0;
                    for (int i103 = 0; i103 < i8; i103++) {
                        byte[] bArr11 = bArr10[i103];
                        for (int i104 = 0; i104 < i9; i104++) {
                            if (bArr11[i104] == 1) {
                                i102++;
                            }
                        }
                    }
                    int i105 = i8 * i9;
                    int abs = (((Math.abs((i102 << 1) - i105) * 10) / i105) * 10) + i101;
                    if (abs < i74) {
                        i74 = abs;
                        i73 = i100;
                    }
                    i75 = i100 + 1;
                    i6 = 8;
                }
                i7 = i73;
            }
            dy6Var.b = i7;
            n3e.a(lm0Var6, tb4Var, vzcVar2, i7, t11Var);
            dy6Var.f = t11Var;
            return dy6Var;
        }
        forName = charset;
        lu7 lu7Var22 = lu7.h;
        int i162 = 8;
        int i172 = 4;
        if (z2) {
        }
        e8e e8eVar2 = vzcVar2.c[tb4Var.ordinal()];
        int i362 = vzcVar2.d;
        int i372 = e8eVar2.a;
        uzc[] uzcVarArr2 = (uzc[]) e8eVar2.b;
        length = uzcVarArr2.length;
        i4 = i;
        int i382 = i4;
        while (i4 < length) {
        }
        int i392 = i362 - (i382 * i372);
        i5 = i392 << 3;
        if (lm0Var.b <= i5) {
        }
    }

    public static boolean c(String str) {
        byte[] bytes = str.getBytes(bxb.b);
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

    public static boolean d(int i, vzc vzcVar, tb4 tb4Var) {
        int i2 = vzcVar.d;
        e8e e8eVar = vzcVar.c[tb4Var.ordinal()];
        byte b2 = e8eVar.a;
        int i3 = 0;
        for (uzc uzcVar : (uzc[]) e8eVar.b) {
            i3 += uzcVar.a;
        }
        return i2 - (i3 * b2) >= (i + 7) / 8;
    }
}
