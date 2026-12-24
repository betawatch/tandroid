// default package

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.AbstractMap;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class j64 {
    public static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
    public static final Charset b = StandardCharsets.ISO_8859_1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d A[LOOP:0: B:13:0x0022->B:20:0x004d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(String str, ko7 ko7Var, zk0 zk0Var, Charset charset) {
        int i;
        int ordinal = ko7Var.ordinal();
        int i2 = 0;
        if (ordinal == 1) {
            int length = str.length();
            while (i2 < length) {
                int charAt = str.charAt(i2) - '0';
                int i3 = i2 + 2;
                if (i3 < length) {
                    zk0Var.b(((str.charAt(i2 + 1) - '0') * 10) + (charAt * 100) + (str.charAt(i3) - '0'), 10);
                    i2 += 3;
                } else {
                    i2++;
                    if (i2 < length) {
                        zk0Var.b((charAt * 10) + (str.charAt(i2) - '0'), 7);
                        i2 = i3;
                    } else {
                        zk0Var.b(charAt, 4);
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
                    throw new e50();
                }
                int i5 = i2 + 1;
                if (i5 < length2) {
                    char charAt3 = str.charAt(i5);
                    int i6 = charAt3 < '`' ? iArr[charAt3] : -1;
                    if (i6 == -1) {
                        throw new e50();
                    }
                    zk0Var.b((i4 * 45) + i6, 11);
                    i2 += 2;
                } else {
                    zk0Var.b(i4, 6);
                    i2 = i5;
                }
            }
            return;
        }
        if (ordinal == 4) {
            byte[] bytes = str.getBytes(charset);
            int length3 = bytes.length;
            while (i2 < length3) {
                zk0Var.b(bytes[i2], 8);
                i2++;
            }
            return;
        }
        if (ordinal != 6) {
            throw new e50("Invalid mode: " + ko7Var);
        }
        Charset charset2 = hpb.b;
        if (charset2 == null) {
            throw new e50("SJIS Charset not supported on this platform");
        }
        byte[] bytes2 = str.getBytes(charset2);
        if (bytes2.length % 2 != 0) {
            throw new e50("Kanji byte size not even");
        }
        int length4 = bytes2.length - 1;
        while (i2 < length4) {
            int i7 = ((bytes2[i2] & 255) << 8) | (bytes2[i2 + 1] & 255);
            int i8 = 33088;
            if (i7 < 33088 || i7 > 40956) {
                if (i7 < 57408 || i7 > 60351) {
                    i = -1;
                    if (i != -1) {
                        throw new e50("Invalid byte sequence");
                    }
                    zk0Var.b(((i >> 8) * xw7.V2) + (i & xw7.d4), 13);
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
    public static bs6 b(String str, o74 o74Var, AbstractMap abstractMap) {
        Charset forName;
        int i;
        int i2;
        ko7 ko7Var;
        int i3;
        nrc nrcVar;
        nrc nrcVar2;
        zk0 zk0Var;
        sl1 a2;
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
        h64 h64Var = h64.x;
        int i14 = 0;
        int i15 = 1;
        boolean z = abstractMap.containsKey(h64Var) && Boolean.parseBoolean(abstractMap.get(h64Var).toString());
        h64 h64Var2 = h64.w;
        boolean z2 = abstractMap.containsKey(h64Var2) && Boolean.parseBoolean(abstractMap.get(h64Var2).toString());
        h64 h64Var3 = h64.b;
        boolean containsKey = abstractMap.containsKey(h64Var3);
        Charset charset = b;
        if (containsKey) {
            try {
                forName = Charset.forName(abstractMap.get(h64Var3).toString());
            } catch (UnsupportedCharsetException unused) {
            }
            ko7 ko7Var2 = ko7.h;
            int i16 = 8;
            int i17 = 4;
            if (z2) {
                i = 0;
                i2 = 1;
                Charset charset2 = hpb.b;
                if (charset2 != null && charset2.equals(forName) && c(str)) {
                    ko7Var = ko7.r;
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
                            ko7Var = ko7.e;
                        } else if (z4) {
                            ko7Var = ko7.d;
                        }
                    }
                    ko7Var = ko7Var2;
                }
                zk0 zk0Var2 = new zk0();
                if (ko7Var == ko7Var2 && containsKey && (a2 = sl1.a(forName)) != null) {
                    i3 = 4;
                    zk0Var2.b(7, 4);
                    zk0Var2.b(a2.a[0], 8);
                } else {
                    i3 = 4;
                }
                if (z) {
                    zk0Var2.b(5, i3);
                }
                zk0Var2.b(ko7Var.b, i3);
                zk0 zk0Var3 = new zk0();
                a(str, ko7Var, zk0Var3, forName);
                h64 h64Var4 = h64.r;
                if (!abstractMap.containsKey(h64Var4)) {
                    int a3 = ko7Var.a(nrc.c(1)) + zk0Var2.b + zk0Var3.b;
                    int i19 = 1;
                    while (i19 <= 40) {
                        nrc c = nrc.c(i19);
                        if (d(a3, c, o74Var)) {
                            int a4 = ko7Var.a(c) + zk0Var2.b + zk0Var3.b;
                            int i20 = 1;
                            while (i20 <= 40) {
                                nrc c2 = nrc.c(i20);
                                if (d(a4, c2, o74Var)) {
                                    nrcVar = c2;
                                } else {
                                    i20++;
                                    i16 = 8;
                                    i = 0;
                                }
                            }
                            throw new e50("Data too big");
                        }
                        i19++;
                        i16 = 8;
                        i = 0;
                    }
                    throw new e50("Data too big");
                }
                nrcVar = nrc.c(Integer.parseInt(abstractMap.get(h64Var4).toString()));
                if (!d(ko7Var.a(nrcVar) + zk0Var2.b + zk0Var3.b, nrcVar, o74Var)) {
                    throw new e50("Data too big for requested version");
                }
                zk0 zk0Var4 = new zk0();
                int i21 = zk0Var2.b;
                zk0Var4.c(i21);
                for (int i22 = i; i22 < i21; i22++) {
                    zk0Var4.a(zk0Var2.d(i22));
                }
                int e = ko7Var == ko7Var2 ? zk0Var3.e() : str.length();
                int a5 = ko7Var.a(nrcVar);
                int i23 = 1 << a5;
                if (e >= i23) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(e);
                    sb.append(" is bigger than ");
                    sb.append(i23 - 1);
                    throw new e50(sb.toString());
                }
                zk0Var4.b(e, a5);
                int i24 = zk0Var3.b;
                zk0Var4.c(zk0Var4.b + i24);
                for (int i25 = i; i25 < i24; i25++) {
                    zk0Var4.a(zk0Var3.d(i25));
                }
                ko7Var2 = ko7Var;
                nrcVar2 = nrcVar;
                zk0Var = zk0Var4;
            } else {
                if (forName.equals(charset)) {
                    forName = null;
                }
                sl4 sl4Var = new sl4();
                sl4Var.b = str;
                sl4Var.a = z;
                sl4Var.c = new zv3(str, forName);
                sl4Var.d = o74Var;
                o74 o74Var2 = (o74) sl4Var.d;
                nrc[] nrcVarArr = {sl4.v(1), sl4.v(2), sl4.v(3)};
                ue3[] ue3VarArr = {sl4Var.o(nrcVarArr[0]), sl4Var.o(nrcVarArr[1]), sl4Var.o(nrcVarArr[2])};
                int i26 = 0;
                int i27 = -1;
                int i28 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                for (int i29 = 3; i26 < i29; i29 = 3) {
                    ue3 ue3Var = ue3VarArr[i26];
                    int i30 = i15;
                    int w = ue3Var.w((nrc) ue3Var.c);
                    if (d(w, nrcVarArr[i26], o74Var2) && w < i28) {
                        i27 = i26;
                        i28 = w;
                    }
                    i26++;
                    i15 = i30;
                }
                i2 = i15;
                if (i27 < 0) {
                    throw new e50("Data too big for any version");
                }
                ue3 ue3Var2 = ue3VarArr[i27];
                zk0 zk0Var5 = new zk0();
                ArrayList arrayList = (ArrayList) ue3Var2.b;
                int size = arrayList.size();
                int i31 = 0;
                while (i31 < size) {
                    Object obj = arrayList.get(i31);
                    i31++;
                    bo7 bo7Var = (bo7) obj;
                    int i32 = bo7Var.c;
                    ue3 ue3Var3 = bo7Var.e;
                    int i33 = i14;
                    sl4 sl4Var2 = (sl4) ue3Var3.d;
                    ko7 ko7Var3 = bo7Var.a;
                    zk0Var5.b(ko7Var3.b, i17);
                    int i34 = bo7Var.d;
                    if (i34 > 0) {
                        zk0Var5.b(bo7Var.a(), ko7Var3.a((nrc) ue3Var3.c));
                    }
                    if (ko7Var3 == ko7.n) {
                        zk0Var5.b(sl1.a(((zv3) sl4Var2.c).a[i32].charset()).a[i33], 8);
                    } else if (i34 > 0) {
                        String str2 = (String) sl4Var2.b;
                        int i35 = bo7Var.b;
                        a(str2.substring(i35, i34 + i35), ko7Var3, zk0Var5, ((zv3) sl4Var2.c).a[i32].charset());
                    }
                    i14 = i33;
                    i17 = 4;
                }
                i = i14;
                nrcVar2 = (nrc) ue3Var2.c;
                zk0Var = zk0Var5;
            }
            syd sydVar = nrcVar2.c[o74Var.ordinal()];
            int i36 = nrcVar2.d;
            int i37 = sydVar.a;
            mrc[] mrcVarArr = (mrc[]) sydVar.b;
            length = mrcVarArr.length;
            i4 = i;
            int i38 = i4;
            while (i4 < length) {
                i38 += mrcVarArr[i4].a;
                i4++;
            }
            int i39 = i36 - (i38 * i37);
            i5 = i39 << 3;
            if (zk0Var.b <= i5) {
                throw new e50("data bits cannot fit in the QR Code" + zk0Var.b + " > " + i5);
            }
            for (int i40 = i; i40 < 4 && zk0Var.b < i5; i40++) {
                zk0Var.a(i);
            }
            boolean z5 = i;
            int i41 = zk0Var.b & 7;
            if (i41 > 0) {
                while (i41 < i16) {
                    zk0Var.a(z5);
                    i41++;
                    z5 = 0;
                }
            }
            int e2 = i39 - zk0Var.e();
            for (int i42 = 0; i42 < e2; i42++) {
                zk0Var.b((i42 & 1) == 0 ? xw7.L3 : 17, i16);
            }
            if (zk0Var.b != i5) {
                throw new e50("Bits size does not equal capacity");
            }
            int i43 = 0;
            for (mrc mrcVar : mrcVarArr) {
                i43 += mrcVar.a;
            }
            if (zk0Var.e() != i39) {
                throw new e50("Number of bits and data bytes does not match");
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
                    throw new e50("Block ID too large");
                }
                int i49 = i36 % i43;
                int i50 = i43 - i49;
                int i51 = i36 / i43;
                int i52 = i39 / i43;
                int i53 = i52 + 1;
                int i54 = i51 - i52;
                int i55 = (i51 + 1) - i53;
                if (i54 != i55) {
                    throw new e50("EC bytes mismatch");
                }
                if (i43 != i50 + i49) {
                    throw new e50("RS blocks mismatch");
                }
                if (i36 != ((i53 + i55) * i49) + ((i52 + i54) * i50)) {
                    throw new e50("Total bytes mismatch");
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
                        if (zk0Var.d(i57)) {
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
                new xq4(iz4.l).Z(iArr3, i65);
                byte[] bArr3 = new byte[i65];
                int i67 = 0;
                while (i67 < i65) {
                    int[] iArr4 = iArr3;
                    bArr3[i67] = (byte) iArr4[i56 + i67];
                    i67++;
                    iArr3 = iArr4;
                }
                arrayList2.add(new rl0(bArr2, bArr3));
                i46 = Math.max(i46, i56);
                i47 = Math.max(i47, i65);
                i45 += iArr[0];
                i44 = i58 + 1;
                i43 = i64;
                i2 = 1;
            }
            if (i39 != i45) {
                throw new e50("Data bytes does not match offset");
            }
            zk0 zk0Var6 = new zk0();
            for (int i68 = 0; i68 < i46; i68++) {
                int size2 = arrayList2.size();
                int i69 = 0;
                while (i69 < size2) {
                    Object obj2 = arrayList2.get(i69);
                    i69++;
                    byte[] bArr4 = ((rl0) obj2).a;
                    if (i68 < bArr4.length) {
                        zk0Var6.b(bArr4[i68], 8);
                    }
                }
            }
            for (int i70 = 0; i70 < i47; i70++) {
                int size3 = arrayList2.size();
                int i71 = 0;
                while (i71 < size3) {
                    Object obj3 = arrayList2.get(i71);
                    i71++;
                    byte[] bArr5 = ((rl0) obj3).b;
                    if (i70 < bArr5.length) {
                        zk0Var6.b(bArr5[i70], 8);
                    }
                }
            }
            if (i36 != zk0Var6.e()) {
                StringBuilder m = nu9.m(i36, "Interleaving error: ", " and ");
                m.append(zk0Var6.e());
                m.append(" differ.");
                throw new e50(m.toString());
            }
            bs6 bs6Var = new bs6();
            bs6Var.b = -1;
            bs6Var.d = o74Var;
            bs6Var.c = ko7Var2;
            bs6Var.e = nrcVar2;
            int i72 = (nrcVar2.a << 2) + 17;
            b01 b01Var = new b01(i72, i72);
            h64 h64Var5 = h64.s;
            if (abstractMap.containsKey(h64Var5)) {
                i7 = Integer.parseInt(abstractMap.get(h64Var5).toString());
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
                    wtd.a(zk0Var6, o74Var, nrcVar2, i75, b01Var);
                    int i76 = 0;
                    int a6 = p7f.a(b01Var, false) + p7f.a(b01Var, true);
                    byte[][] bArr6 = (byte[][]) b01Var.d;
                    int i77 = 0;
                    int i78 = 0;
                    while (true) {
                        i8 = b01Var.c;
                        int i79 = i8 - 1;
                        i9 = b01Var.b;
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
            bs6Var.b = i7;
            wtd.a(zk0Var6, o74Var, nrcVar2, i7, b01Var);
            bs6Var.f = b01Var;
            return bs6Var;
        }
        forName = charset;
        ko7 ko7Var22 = ko7.h;
        int i162 = 8;
        int i172 = 4;
        if (z2) {
        }
        syd sydVar2 = nrcVar2.c[o74Var.ordinal()];
        int i362 = nrcVar2.d;
        int i372 = sydVar2.a;
        mrc[] mrcVarArr2 = (mrc[]) sydVar2.b;
        length = mrcVarArr2.length;
        i4 = i;
        int i382 = i4;
        while (i4 < length) {
        }
        int i392 = i362 - (i382 * i372);
        i5 = i392 << 3;
        if (zk0Var.b <= i5) {
        }
    }

    public static boolean c(String str) {
        byte[] bytes = str.getBytes(hpb.b);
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

    public static boolean d(int i, nrc nrcVar, o74 o74Var) {
        int i2 = nrcVar.d;
        syd sydVar = nrcVar.c[o74Var.ordinal()];
        byte b2 = sydVar.a;
        int i3 = 0;
        for (mrc mrcVar : (mrc[]) sydVar.b) {
            i3 += mrcVar.a;
        }
        return i2 - (i3 * b2) >= (i + 7) / 8;
    }
}
