// default package

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.AbstractMap;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class ga4 {
    public static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
    public static final Charset b = StandardCharsets.ISO_8859_1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d A[LOOP:0: B:13:0x0022->B:20:0x004d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(String str, hu7 hu7Var, im0 im0Var, Charset charset) {
        int i;
        int ordinal = hu7Var.ordinal();
        int i2 = 0;
        if (ordinal == 1) {
            int length = str.length();
            while (i2 < length) {
                int charAt = str.charAt(i2) - '0';
                int i3 = i2 + 2;
                if (i3 < length) {
                    im0Var.b(((str.charAt(i2 + 1) - '0') * 10) + (charAt * 100) + (str.charAt(i3) - '0'), 10);
                    i2 += 3;
                } else {
                    i2++;
                    if (i2 < length) {
                        im0Var.b((charAt * 10) + (str.charAt(i2) - '0'), 7);
                        i2 = i3;
                    } else {
                        im0Var.b(charAt, 4);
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
                    throw new n60();
                }
                int i5 = i2 + 1;
                if (i5 < length2) {
                    char charAt3 = str.charAt(i5);
                    int i6 = charAt3 < '`' ? iArr[charAt3] : -1;
                    if (i6 == -1) {
                        throw new n60();
                    }
                    im0Var.b((i4 * 45) + i6, 11);
                    i2 += 2;
                } else {
                    im0Var.b(i4, 6);
                    i2 = i5;
                }
            }
            return;
        }
        if (ordinal == 4) {
            byte[] bytes = str.getBytes(charset);
            int length3 = bytes.length;
            while (i2 < length3) {
                im0Var.b(bytes[i2], 8);
                i2++;
            }
            return;
        }
        if (ordinal != 6) {
            throw new n60("Invalid mode: " + hu7Var);
        }
        Charset charset2 = uwb.b;
        if (charset2 == null) {
            throw new n60("SJIS Charset not supported on this platform");
        }
        byte[] bytes2 = str.getBytes(charset2);
        if (bytes2.length % 2 != 0) {
            throw new n60("Kanji byte size not even");
        }
        int length4 = bytes2.length - 1;
        while (i2 < length4) {
            int i7 = ((bytes2[i2] & 255) << 8) | (bytes2[i2 + 1] & 255);
            int i8 = 33088;
            if (i7 < 33088 || i7 > 40956) {
                if (i7 < 57408 || i7 > 60351) {
                    i = -1;
                    if (i != -1) {
                        throw new n60("Invalid byte sequence");
                    }
                    im0Var.b(((i >> 8) * e38.V2) + (i & e38.d4), 13);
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

    /* JADX WARN: Code restructure failed: missing block: B:185:0x0525, code lost:
    
        if (r9 < 8) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x025c, code lost:
    
        if (r5 == false) goto L108;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0353 A[LOOP:2: B:64:0x0351->B:65:0x0353, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0364  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static wx6 b(String str, nb4 nb4Var, AbstractMap abstractMap) {
        Charset forName;
        int i;
        int i2;
        int i3;
        bje bjeVar;
        bje bjeVar2;
        im0 im0Var;
        jn1 a2;
        Charset charset;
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
        int i13;
        int i14;
        t63 l;
        da4 da4Var = da4.x;
        int i15 = 0;
        int i16 = 1;
        boolean z = abstractMap.containsKey(da4Var) && Boolean.parseBoolean(abstractMap.get(da4Var).toString());
        da4 da4Var2 = da4.w;
        boolean z2 = abstractMap.containsKey(da4Var2) && Boolean.parseBoolean(abstractMap.get(da4Var2).toString());
        da4 da4Var3 = da4.b;
        boolean containsKey = abstractMap.containsKey(da4Var3);
        Charset charset2 = b;
        if (containsKey) {
            try {
                forName = Charset.forName(abstractMap.get(da4Var3).toString());
            } catch (UnsupportedCharsetException unused) {
            }
            hu7 hu7Var = hu7.d;
            char c = 2;
            da4 da4Var4 = da4.r;
            hu7 hu7Var2 = hu7.h;
            int i17 = 8;
            if (z2) {
                i = 0;
                i2 = 1;
                if (forName == null || !(("Shift_JIS".equalsIgnoreCase(forName.name()) || "SJIS".equalsIgnoreCase(forName.name())) && (charset = uwb.b) != null && charset.equals(forName) && c(str))) {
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
                            hu7Var = hu7.e;
                        }
                    }
                    hu7Var = hu7Var2;
                } else {
                    hu7Var = hu7.r;
                }
                im0 im0Var2 = new im0();
                if (hu7Var == hu7Var2 && containsKey && (a2 = jn1.a(forName)) != null) {
                    i3 = 4;
                    im0Var2.b(7, 4);
                    im0Var2.b(a2.a[0], 8);
                } else {
                    i3 = 4;
                }
                if (z) {
                    im0Var2.b(5, i3);
                }
                im0Var2.b(hu7Var.b, i3);
                im0 im0Var3 = new im0();
                a(str, hu7Var, im0Var3, forName);
                if (!abstractMap.containsKey(da4Var4)) {
                    int a3 = hu7Var.a(bje.c(1)) + im0Var2.b + im0Var3.b;
                    int i19 = 1;
                    while (i19 <= 40) {
                        bje c2 = bje.c(i19);
                        if (d(a3, c2, nb4Var)) {
                            int a4 = hu7Var.a(c2) + im0Var2.b + im0Var3.b;
                            int i20 = 1;
                            while (i20 <= 40) {
                                bje c3 = bje.c(i20);
                                if (d(a4, c3, nb4Var)) {
                                    bjeVar = c3;
                                } else {
                                    i20++;
                                    i17 = 8;
                                    i = 0;
                                }
                            }
                            throw new n60("Data too big");
                        }
                        i19++;
                        i17 = 8;
                        i = 0;
                    }
                    throw new n60("Data too big");
                }
                bjeVar = bje.c(Integer.parseInt(abstractMap.get(da4Var4).toString()));
                if (!d(hu7Var.a(bjeVar) + im0Var2.b + im0Var3.b, bjeVar, nb4Var)) {
                    throw new n60("Data too big for requested version");
                }
                im0 im0Var4 = new im0();
                int i21 = im0Var2.b;
                im0Var4.c(i21);
                for (int i22 = i; i22 < i21; i22++) {
                    im0Var4.a(im0Var2.d(i22));
                }
                int e = hu7Var == hu7Var2 ? im0Var3.e() : str.length();
                int a5 = hu7Var.a(bjeVar);
                int i23 = 1 << a5;
                if (e >= i23) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(e);
                    sb.append(" is bigger than ");
                    sb.append(i23 - 1);
                    throw new n60(sb.toString());
                }
                im0Var4.b(e, a5);
                int i24 = im0Var3.b;
                im0Var4.c(im0Var4.b + i24);
                for (int i25 = i; i25 < i24; i25++) {
                    im0Var4.a(im0Var3.d(i25));
                }
                bjeVar2 = bjeVar;
                im0Var = im0Var4;
                hu7Var2 = hu7Var;
            } else {
                bje c4 = abstractMap.containsKey(da4Var4) ? bje.c(Integer.parseInt(abstractMap.get(da4Var4).toString())) : null;
                if (forName.equals(charset2)) {
                    forName = null;
                }
                mq4 mq4Var = new mq4();
                mq4Var.b = str;
                mq4Var.a = z;
                mq4Var.c = new nz3(str, forName);
                mq4Var.d = nb4Var;
                nb4 nb4Var2 = (nb4) mq4Var.d;
                bje r = c4 != null ? c4 : mq4.r(3);
                int length2 = str.length();
                int i26 = length2 % 3;
                long a6 = ((length2 / 3) * 10) + hu7Var.a(r) + 4 + (i26 == 1 ? 4 : i26 == 2 ? 7 : 0);
                if (a6 > 2147483647L || !d((int) a6, r, nb4Var2)) {
                    throw new n60(c4 != null ? "Data too big for version " + c4 : "Data too big for any version");
                }
                if (c4 == null) {
                    bje[] bjeVarArr = {mq4.r(1), mq4.r(2), mq4.r(3)};
                    t63[] t63VarArr = {mq4Var.l(bjeVarArr[0], false), mq4Var.l(bjeVarArr[1], false), mq4Var.l(bjeVarArr[2], false)};
                    int i27 = 0;
                    int i28 = -1;
                    int i29 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    for (int i30 = 3; i27 < i30; i30 = 3) {
                        t63 t63Var = t63VarArr[i27];
                        int t = t63Var.t((bje) t63Var.c);
                        if (d(t, bjeVarArr[i27], nb4Var2) && t < i29) {
                            i28 = i27;
                            i29 = t;
                        }
                        i27++;
                    }
                    if (i28 < 0) {
                        throw new n60("Data too big for any version");
                    }
                    l = t63VarArr[i28];
                } else {
                    l = mq4Var.l(c4, true);
                    if (!d(l.t((bje) l.c), c4, nb4Var2)) {
                        throw new n60("Data too big for version " + c4);
                    }
                }
                im0 im0Var5 = new im0();
                ArrayList arrayList = (ArrayList) l.b;
                int size = arrayList.size();
                int i31 = 0;
                while (i31 < size) {
                    Object obj = arrayList.get(i31);
                    i31++;
                    yt7 yt7Var = (yt7) obj;
                    int i32 = yt7Var.c;
                    hu7 hu7Var3 = yt7Var.a;
                    char c5 = c;
                    im0Var5.b(hu7Var3.b, 4);
                    t63 t63Var2 = yt7Var.e;
                    bje bjeVar3 = (bje) t63Var2.c;
                    mq4 mq4Var2 = (mq4) t63Var2.d;
                    int i33 = i16;
                    nz3 nz3Var = (nz3) mq4Var2.c;
                    int a7 = hu7Var3.a(bjeVar3);
                    int i34 = i15;
                    if (a7 > 0) {
                        im0Var5.b(yt7Var.a(), a7);
                    }
                    if (hu7Var3 == hu7.n) {
                        im0Var5.b(jn1.a(nz3Var.a[i32].charset()).a[i34], 8);
                    } else {
                        int i35 = yt7Var.d;
                        if (i35 > 0) {
                            String str2 = (String) mq4Var2.b;
                            int i36 = yt7Var.b;
                            a(str2.substring(i36, i35 + i36), hu7Var3, im0Var5, nz3Var.a[i32].charset());
                        }
                    }
                    c = c5;
                    i16 = i33;
                    i15 = i34;
                }
                i = i15;
                i2 = i16;
                bjeVar2 = (bje) l.c;
                im0Var = im0Var5;
            }
            lrf lrfVar = bjeVar2.c[nb4Var.ordinal()];
            int i37 = bjeVar2.d;
            int i38 = lrfVar.a;
            aje[] ajeVarArr = (aje[]) lrfVar.b;
            length = ajeVarArr.length;
            i4 = i;
            int i39 = i4;
            while (i4 < length) {
                i39 += ajeVarArr[i4].a;
                i4++;
            }
            int i40 = i37 - (i39 * i38);
            i5 = i40 << 3;
            if (im0Var.b <= i5) {
                throw new n60("data bits cannot fit in the QR Code" + im0Var.b + " > " + i5);
            }
            for (int i41 = i; i41 < 4 && im0Var.b < i5; i41++) {
                im0Var.a(i);
            }
            boolean z5 = i;
            int i42 = im0Var.b & 7;
            if (i42 > 0) {
                while (i42 < i17) {
                    im0Var.a(z5);
                    i42++;
                    z5 = 0;
                }
            }
            int e2 = i40 - im0Var.e();
            for (int i43 = 0; i43 < e2; i43++) {
                im0Var.b((i43 & 1) == 0 ? e38.L3 : 17, i17);
            }
            if (im0Var.b != i5) {
                throw new n60("Bits size does not equal capacity");
            }
            int i44 = 0;
            for (aje ajeVar : ajeVarArr) {
                i44 += ajeVar.a;
            }
            if (im0Var.e() != i40) {
                throw new n60("Number of bits and data bytes does not match");
            }
            ArrayList arrayList2 = new ArrayList(i44);
            int i45 = 0;
            int i46 = 0;
            int i47 = 0;
            int i48 = 0;
            while (i45 < i44) {
                int i49 = i2;
                int[] iArr = new int[i49];
                int[] iArr2 = new int[i49];
                if (i45 >= i44) {
                    throw new n60("Block ID too large");
                }
                int i50 = i37 % i44;
                int i51 = i44 - i50;
                int i52 = i37 / i44;
                int i53 = i40 / i44;
                int i54 = i53 + 1;
                int i55 = i52 - i53;
                int i56 = (i52 + 1) - i54;
                if (i55 != i56) {
                    throw new n60("EC bytes mismatch");
                }
                if (i44 != i51 + i50) {
                    throw new n60("RS blocks mismatch");
                }
                if (i37 != ((i54 + i56) * i50) + ((i53 + i55) * i51)) {
                    throw new n60("Total bytes mismatch");
                }
                if (i45 < i51) {
                    iArr[0] = i53;
                    iArr2[0] = i55;
                } else {
                    iArr[0] = i54;
                    iArr2[0] = i56;
                }
                int i57 = iArr[0];
                byte[] bArr = new byte[i57];
                int i58 = i46 << 3;
                int i59 = i45;
                int i60 = 0;
                while (i60 < i57) {
                    int i61 = i60;
                    int i62 = i44;
                    int i63 = 0;
                    for (int i64 = 0; i64 < 8; i64++) {
                        if (im0Var.d(i58)) {
                            i63 |= 1 << (7 - i64);
                        }
                        i58++;
                    }
                    bArr[i61] = (byte) i63;
                    i60 = i61 + 1;
                    i44 = i62;
                }
                int i65 = i44;
                int i66 = iArr2[0];
                int[] iArr3 = new int[i57 + i66];
                for (int i67 = 0; i67 < i57; i67++) {
                    iArr3[i67] = bArr[i67] & 255;
                }
                new us4(e45.l).T(iArr3, i66);
                byte[] bArr2 = new byte[i66];
                int i68 = 0;
                while (i68 < i66) {
                    int[] iArr4 = iArr3;
                    bArr2[i68] = (byte) iArr4[i57 + i68];
                    i68++;
                    iArr3 = iArr4;
                }
                arrayList2.add(new fn0(bArr, bArr2));
                i47 = Math.max(i47, i57);
                i48 = Math.max(i48, i66);
                i46 += iArr[0];
                i45 = i59 + 1;
                i44 = i65;
                i2 = 1;
            }
            if (i40 != i46) {
                throw new n60("Data bytes does not match offset");
            }
            im0 im0Var6 = new im0();
            for (int i69 = 0; i69 < i47; i69++) {
                int size2 = arrayList2.size();
                int i70 = 0;
                while (i70 < size2) {
                    Object obj2 = arrayList2.get(i70);
                    i70++;
                    byte[] bArr3 = ((fn0) obj2).a;
                    if (i69 < bArr3.length) {
                        im0Var6.b(bArr3[i69], 8);
                    }
                }
            }
            for (int i71 = 0; i71 < i48; i71++) {
                int size3 = arrayList2.size();
                int i72 = 0;
                while (i72 < size3) {
                    Object obj3 = arrayList2.get(i72);
                    i72++;
                    byte[] bArr4 = ((fn0) obj3).b;
                    if (i71 < bArr4.length) {
                        im0Var6.b(bArr4[i71], 8);
                    }
                }
            }
            if (i37 != im0Var6.e()) {
                StringBuilder l2 = ayb.l(i37, "Interleaving error: ", " and ");
                l2.append(im0Var6.e());
                l2.append(" differ.");
                throw new n60(l2.toString());
            }
            wx6 wx6Var = new wx6();
            wx6Var.b = -1;
            wx6Var.d = nb4Var;
            wx6Var.c = hu7Var2;
            wx6Var.e = bjeVar2;
            int i73 = (bjeVar2.a << 2) + 17;
            n11 n11Var = new n11(i73, i73);
            da4 da4Var5 = da4.s;
            if (abstractMap.containsKey(da4Var5)) {
                i7 = Integer.parseInt(abstractMap.get(da4Var5).toString());
                i6 = 8;
                if (i7 >= 0) {
                }
            } else {
                i6 = 8;
            }
            i7 = -1;
            int i74 = -1;
            if (i7 == -1) {
                int i75 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i76 = 0;
                while (i76 < i6) {
                    vmf.a(im0Var6, nb4Var, bjeVar2, i76, n11Var);
                    int i77 = 0;
                    int a8 = u0h.a(n11Var, false) + u0h.a(n11Var, true);
                    byte[][] bArr5 = (byte[][]) n11Var.d;
                    int i78 = 0;
                    int i79 = 0;
                    while (true) {
                        i8 = n11Var.c;
                        int i80 = i8 - 1;
                        i9 = n11Var.b;
                        if (i78 >= i80) {
                            break;
                        }
                        byte[] bArr6 = bArr5[i78];
                        int i81 = i79;
                        int i82 = i77;
                        while (i82 < i9 - 1) {
                            byte b2 = bArr6[i82];
                            int i83 = i82 + 1;
                            int i84 = a8;
                            if (b2 == bArr6[i83]) {
                                byte[] bArr7 = bArr5[i78 + 1];
                                if (b2 == bArr7[i82] && b2 == bArr7[i83]) {
                                    i81++;
                                }
                            }
                            a8 = i84;
                            i82 = i83;
                        }
                        i78++;
                        i79 = i81;
                        i77 = 0;
                    }
                    int i85 = (i79 * 3) + a8;
                    int i86 = 0;
                    int i87 = 0;
                    while (i86 < i8) {
                        int i88 = 0;
                        while (i88 < i9) {
                            byte[] bArr8 = bArr5[i86];
                            int i89 = i87;
                            int i90 = i88 + 6;
                            if (i90 < i9) {
                                i10 = i76;
                                if (bArr8[i88] == 1 && bArr8[i88 + 1] == 0 && bArr8[i88 + 2] == 1 && bArr8[i88 + 3] == 1 && bArr8[i88 + 4] == 1 && bArr8[i88 + 5] == 0 && bArr8[i90] == 1) {
                                    int i91 = i88 - 4;
                                    if (i91 >= 0 && bArr8.length >= i88) {
                                        while (i91 < i88) {
                                            int i92 = i91;
                                            if (bArr8[i91] != 1) {
                                                i91 = i92 + 1;
                                            }
                                        }
                                        i11 = i89 + 1;
                                        i12 = i86 + 6;
                                        if (i12 < i8) {
                                            i14 = i11;
                                            byte b3 = 1;
                                            if (bArr5[i86][i88] == 1 && bArr5[i86 + 1][i88] == 0 && bArr5[i86 + 2][i88] == 1 && bArr5[i86 + 3][i88] == 1 && bArr5[i86 + 4][i88] == 1 && bArr5[i86 + 5][i88] == 0 && bArr5[i12][i88] == 1) {
                                                int i93 = i86 - 4;
                                                if (i93 >= 0 && bArr5.length >= i86) {
                                                    while (i93 < i86) {
                                                        if (bArr5[i93][i88] != b3) {
                                                            i93++;
                                                            b3 = 1;
                                                        }
                                                    }
                                                    i13 = i86;
                                                    i87 = i14 + 1;
                                                    i88++;
                                                    i76 = i10;
                                                    i86 = i13;
                                                }
                                                int i94 = i86 + 7;
                                                int i95 = i86 + 11;
                                                if (i94 >= 0 && bArr5.length >= i95) {
                                                    while (i94 < i95) {
                                                        i13 = i86;
                                                        if (bArr5[i94][i88] != 1) {
                                                            i94++;
                                                            i86 = i13;
                                                        }
                                                    }
                                                    i13 = i86;
                                                    i87 = i14 + 1;
                                                    i88++;
                                                    i76 = i10;
                                                    i86 = i13;
                                                }
                                            }
                                            i13 = i86;
                                        } else {
                                            i13 = i86;
                                            i14 = i11;
                                        }
                                        i87 = i14;
                                        i88++;
                                        i76 = i10;
                                        i86 = i13;
                                    }
                                    int i96 = i88 + 7;
                                    int i97 = i88 + 11;
                                    if (i96 >= 0 && bArr8.length >= i97) {
                                        int i98 = i96;
                                        while (i98 < i97) {
                                            int i99 = i98;
                                            int i100 = i97;
                                            if (bArr8[i99] != 1) {
                                                i98 = i99 + 1;
                                                i97 = i100;
                                            }
                                        }
                                        i11 = i89 + 1;
                                        i12 = i86 + 6;
                                        if (i12 < i8) {
                                        }
                                        i87 = i14;
                                        i88++;
                                        i76 = i10;
                                        i86 = i13;
                                    }
                                }
                            } else {
                                i10 = i76;
                            }
                            i11 = i89;
                            i12 = i86 + 6;
                            if (i12 < i8) {
                            }
                            i87 = i14;
                            i88++;
                            i76 = i10;
                            i86 = i13;
                        }
                        i86++;
                    }
                    int i101 = i76;
                    int i102 = (i87 * 40) + i85;
                    int i103 = 0;
                    for (int i104 = 0; i104 < i8; i104++) {
                        byte[] bArr9 = bArr5[i104];
                        for (int i105 = 0; i105 < i9; i105++) {
                            int i106 = i103;
                            i103 = bArr9[i105] == 1 ? i106 + 1 : i106;
                        }
                    }
                    int i107 = i8 * i9;
                    int abs = (((Math.abs((i103 << 1) - i107) * 10) / i107) * 10) + i102;
                    if (abs < i75) {
                        i75 = abs;
                        i74 = i101;
                    }
                    i76 = i101 + 1;
                    i6 = 8;
                }
                i7 = i74;
            }
            wx6Var.b = i7;
            vmf.a(im0Var6, nb4Var, bjeVar2, i7, n11Var);
            wx6Var.f = n11Var;
            return wx6Var;
        }
        forName = charset2;
        hu7 hu7Var4 = hu7.d;
        char c6 = 2;
        da4 da4Var42 = da4.r;
        hu7 hu7Var22 = hu7.h;
        int i172 = 8;
        if (z2) {
        }
        lrf lrfVar2 = bjeVar2.c[nb4Var.ordinal()];
        int i372 = bjeVar2.d;
        int i382 = lrfVar2.a;
        aje[] ajeVarArr2 = (aje[]) lrfVar2.b;
        length = ajeVarArr2.length;
        i4 = i;
        int i392 = i4;
        while (i4 < length) {
        }
        int i402 = i372 - (i392 * i382);
        i5 = i402 << 3;
        if (im0Var.b <= i5) {
        }
    }

    public static boolean c(String str) {
        Charset charset = uwb.b;
        if (charset == null) {
            return false;
        }
        byte[] bytes = str.getBytes(charset);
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

    public static boolean d(int i, bje bjeVar, nb4 nb4Var) {
        int i2 = bjeVar.d;
        lrf lrfVar = bjeVar.c[nb4Var.ordinal()];
        byte b2 = lrfVar.a;
        int i3 = 0;
        for (aje ajeVar : (aje[]) lrfVar.b) {
            i3 += ajeVar.a;
        }
        return i2 - (i3 * b2) >= (i + 7) / 8;
    }
}
