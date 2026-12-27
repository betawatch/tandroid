// default package

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.AbstractMap;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class fa4 {
    public static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
    public static final Charset b = StandardCharsets.ISO_8859_1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d A[LOOP:0: B:13:0x0022->B:20:0x004d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(String str, tt7 tt7Var, im0 im0Var, Charset charset) {
        int i;
        int ordinal = tt7Var.ordinal();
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
            throw new n60("Invalid mode: " + tt7Var);
        }
        Charset charset2 = wvb.b;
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
                    im0Var.b(((i >> 8) * q28.V2) + (i & q28.d4), 13);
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
    /* JADX WARN: Code restructure failed: missing block: B:440:0x025c, code lost:
    
        if (r5 == false) goto L108;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x06f2  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0353 A[LOOP:2: B:64:0x0351->B:65:0x0353, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0364  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static s4e b(String str, mb4 mb4Var, AbstractMap abstractMap) {
        Charset forName;
        int i;
        int i2;
        int i3;
        mhe mheVar;
        mhe mheVar2;
        im0 im0Var;
        in1 a2;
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
        s63 l;
        ca4 ca4Var = ca4.x;
        int i12 = 0;
        int i13 = 1;
        boolean z = abstractMap.containsKey(ca4Var) && Boolean.parseBoolean(abstractMap.get(ca4Var).toString());
        ca4 ca4Var2 = ca4.w;
        boolean z2 = abstractMap.containsKey(ca4Var2) && Boolean.parseBoolean(abstractMap.get(ca4Var2).toString());
        ca4 ca4Var3 = ca4.b;
        boolean containsKey = abstractMap.containsKey(ca4Var3);
        Charset charset2 = b;
        if (containsKey) {
            try {
                forName = Charset.forName(abstractMap.get(ca4Var3).toString());
            } catch (UnsupportedCharsetException unused) {
            }
            tt7 tt7Var = tt7.d;
            char c = 2;
            ca4 ca4Var4 = ca4.r;
            tt7 tt7Var2 = tt7.h;
            int i14 = 8;
            if (z2) {
                i = 0;
                i2 = 1;
                if (forName == null || !(("Shift_JIS".equalsIgnoreCase(forName.name()) || "SJIS".equalsIgnoreCase(forName.name())) && (charset = wvb.b) != null && charset.equals(forName) && c(str))) {
                    boolean z3 = false;
                    boolean z4 = false;
                    int i15 = 0;
                    while (true) {
                        if (i15 < str.length()) {
                            char charAt = str.charAt(i15);
                            if (charAt < '0' || charAt > '9') {
                                if ((charAt < '`' ? a[charAt] : -1) == -1) {
                                    break;
                                }
                                z3 = true;
                            } else {
                                z4 = true;
                            }
                            i15++;
                        } else if (z3) {
                            tt7Var = tt7.e;
                        }
                    }
                    tt7Var = tt7Var2;
                } else {
                    tt7Var = tt7.r;
                }
                im0 im0Var2 = new im0();
                if (tt7Var == tt7Var2 && containsKey && (a2 = in1.a(forName)) != null) {
                    i3 = 4;
                    im0Var2.b(7, 4);
                    im0Var2.b(a2.a[0], 8);
                } else {
                    i3 = 4;
                }
                if (z) {
                    im0Var2.b(5, i3);
                }
                im0Var2.b(tt7Var.b, i3);
                im0 im0Var3 = new im0();
                a(str, tt7Var, im0Var3, forName);
                if (!abstractMap.containsKey(ca4Var4)) {
                    int a3 = tt7Var.a(mhe.c(1)) + im0Var2.b + im0Var3.b;
                    int i16 = 1;
                    while (i16 <= 40) {
                        mhe c2 = mhe.c(i16);
                        if (d(a3, c2, mb4Var)) {
                            int a4 = tt7Var.a(c2) + im0Var2.b + im0Var3.b;
                            int i17 = 1;
                            while (i17 <= 40) {
                                mhe c3 = mhe.c(i17);
                                if (d(a4, c3, mb4Var)) {
                                    mheVar = c3;
                                } else {
                                    i17++;
                                    i14 = 8;
                                    i = 0;
                                }
                            }
                            throw new n60("Data too big");
                        }
                        i16++;
                        i14 = 8;
                        i = 0;
                    }
                    throw new n60("Data too big");
                }
                mheVar = mhe.c(Integer.parseInt(abstractMap.get(ca4Var4).toString()));
                if (!d(tt7Var.a(mheVar) + im0Var2.b + im0Var3.b, mheVar, mb4Var)) {
                    throw new n60("Data too big for requested version");
                }
                im0 im0Var4 = new im0();
                int i18 = im0Var2.b;
                im0Var4.c(i18);
                for (int i19 = i; i19 < i18; i19++) {
                    im0Var4.a(im0Var2.d(i19));
                }
                int e = tt7Var == tt7Var2 ? im0Var3.e() : str.length();
                int a5 = tt7Var.a(mheVar);
                int i20 = 1 << a5;
                if (e >= i20) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(e);
                    sb.append(" is bigger than ");
                    sb.append(i20 - 1);
                    throw new n60(sb.toString());
                }
                im0Var4.b(e, a5);
                int i21 = im0Var3.b;
                im0Var4.c(im0Var4.b + i21);
                for (int i22 = i; i22 < i21; i22++) {
                    im0Var4.a(im0Var3.d(i22));
                }
                mheVar2 = mheVar;
                im0Var = im0Var4;
                tt7Var2 = tt7Var;
            } else {
                mhe c4 = abstractMap.containsKey(ca4Var4) ? mhe.c(Integer.parseInt(abstractMap.get(ca4Var4).toString())) : null;
                if (forName.equals(charset2)) {
                    forName = null;
                }
                lq4 lq4Var = new lq4();
                lq4Var.b = str;
                lq4Var.a = z;
                lq4Var.c = new mz3(str, forName);
                lq4Var.d = mb4Var;
                mb4 mb4Var2 = (mb4) lq4Var.d;
                mhe r = c4 != null ? c4 : lq4.r(3);
                int length2 = str.length();
                int i23 = length2 % 3;
                long a6 = ((length2 / 3) * 10) + tt7Var.a(r) + 4 + (i23 == 1 ? 4 : i23 == 2 ? 7 : 0);
                if (a6 > 2147483647L || !d((int) a6, r, mb4Var2)) {
                    throw new n60(c4 != null ? "Data too big for version " + c4 : "Data too big for any version");
                }
                if (c4 == null) {
                    mhe[] mheVarArr = {lq4.r(1), lq4.r(2), lq4.r(3)};
                    s63[] s63VarArr = {lq4Var.l(mheVarArr[0], false), lq4Var.l(mheVarArr[1], false), lq4Var.l(mheVarArr[2], false)};
                    int i24 = 0;
                    int i25 = -1;
                    int i26 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    for (int i27 = 3; i24 < i27; i27 = 3) {
                        s63 s63Var = s63VarArr[i24];
                        int t = s63Var.t((mhe) s63Var.c);
                        if (d(t, mheVarArr[i24], mb4Var2) && t < i26) {
                            i25 = i24;
                            i26 = t;
                        }
                        i24++;
                    }
                    if (i25 < 0) {
                        throw new n60("Data too big for any version");
                    }
                    l = s63VarArr[i25];
                } else {
                    l = lq4Var.l(c4, true);
                    if (!d(l.t((mhe) l.c), c4, mb4Var2)) {
                        throw new n60("Data too big for version " + c4);
                    }
                }
                im0 im0Var5 = new im0();
                ArrayList arrayList = (ArrayList) l.b;
                int size = arrayList.size();
                int i28 = 0;
                while (i28 < size) {
                    Object obj = arrayList.get(i28);
                    i28++;
                    kt7 kt7Var = (kt7) obj;
                    int i29 = kt7Var.c;
                    tt7 tt7Var3 = kt7Var.a;
                    char c5 = c;
                    im0Var5.b(tt7Var3.b, 4);
                    s63 s63Var2 = kt7Var.e;
                    mhe mheVar3 = (mhe) s63Var2.c;
                    lq4 lq4Var2 = (lq4) s63Var2.d;
                    int i30 = i13;
                    mz3 mz3Var = (mz3) lq4Var2.c;
                    int a7 = tt7Var3.a(mheVar3);
                    int i31 = i12;
                    if (a7 > 0) {
                        im0Var5.b(kt7Var.a(), a7);
                    }
                    if (tt7Var3 == tt7.n) {
                        im0Var5.b(in1.a(mz3Var.a[i29].charset()).a[i31], 8);
                    } else {
                        int i32 = kt7Var.d;
                        if (i32 > 0) {
                            String str2 = (String) lq4Var2.b;
                            int i33 = kt7Var.b;
                            a(str2.substring(i33, i32 + i33), tt7Var3, im0Var5, mz3Var.a[i29].charset());
                        }
                    }
                    c = c5;
                    i13 = i30;
                    i12 = i31;
                }
                i = i12;
                i2 = i13;
                mheVar2 = (mhe) l.c;
                im0Var = im0Var5;
            }
            wpf wpfVar = mheVar2.c[mb4Var.ordinal()];
            int i34 = mheVar2.d;
            int i35 = wpfVar.a;
            lhe[] lheVarArr = (lhe[]) wpfVar.b;
            length = lheVarArr.length;
            i4 = i;
            int i36 = i4;
            while (i4 < length) {
                i36 += lheVarArr[i4].a;
                i4++;
            }
            int i37 = i34 - (i36 * i35);
            i5 = i37 << 3;
            if (im0Var.b <= i5) {
                throw new n60("data bits cannot fit in the QR Code" + im0Var.b + " > " + i5);
            }
            for (int i38 = i; i38 < 4 && im0Var.b < i5; i38++) {
                im0Var.a(i);
            }
            boolean z5 = i;
            int i39 = im0Var.b & 7;
            if (i39 > 0) {
                while (i39 < i14) {
                    im0Var.a(z5);
                    i39++;
                    z5 = 0;
                }
            }
            int e2 = i37 - im0Var.e();
            for (int i40 = 0; i40 < e2; i40++) {
                im0Var.b((i40 & 1) == 0 ? q28.L3 : 17, i14);
            }
            if (im0Var.b != i5) {
                throw new n60("Bits size does not equal capacity");
            }
            int i41 = 0;
            for (lhe lheVar : lheVarArr) {
                i41 += lheVar.a;
            }
            if (im0Var.e() != i37) {
                throw new n60("Number of bits and data bytes does not match");
            }
            ArrayList arrayList2 = new ArrayList(i41);
            int i42 = 0;
            int i43 = 0;
            int i44 = 0;
            int i45 = 0;
            while (i42 < i41) {
                int i46 = i2;
                int[] iArr = new int[i46];
                int[] iArr2 = new int[i46];
                if (i42 >= i41) {
                    throw new n60("Block ID too large");
                }
                int i47 = i34 % i41;
                int i48 = i41 - i47;
                int i49 = i34 / i41;
                int i50 = i37 / i41;
                int i51 = i50 + 1;
                int i52 = i49 - i50;
                int i53 = (i49 + 1) - i51;
                if (i52 != i53) {
                    throw new n60("EC bytes mismatch");
                }
                if (i41 != i48 + i47) {
                    throw new n60("RS blocks mismatch");
                }
                if (i34 != ((i51 + i53) * i47) + ((i50 + i52) * i48)) {
                    throw new n60("Total bytes mismatch");
                }
                if (i42 < i48) {
                    iArr[0] = i50;
                    iArr2[0] = i52;
                } else {
                    iArr[0] = i51;
                    iArr2[0] = i53;
                }
                int i54 = iArr[0];
                byte[] bArr = new byte[i54];
                int i55 = i43 << 3;
                int i56 = i42;
                int i57 = 0;
                while (i57 < i54) {
                    int i58 = i57;
                    int i59 = i41;
                    int i60 = 0;
                    for (int i61 = 0; i61 < 8; i61++) {
                        if (im0Var.d(i55)) {
                            i60 |= 1 << (7 - i61);
                        }
                        i55++;
                    }
                    bArr[i58] = (byte) i60;
                    i57 = i58 + 1;
                    i41 = i59;
                }
                int i62 = i41;
                int i63 = iArr2[0];
                int[] iArr3 = new int[i54 + i63];
                for (int i64 = 0; i64 < i54; i64++) {
                    iArr3[i64] = bArr[i64] & 255;
                }
                new ts4(d45.l).T(iArr3, i63);
                byte[] bArr2 = new byte[i63];
                int i65 = 0;
                while (i65 < i63) {
                    int[] iArr4 = iArr3;
                    bArr2[i65] = (byte) iArr4[i54 + i65];
                    i65++;
                    iArr3 = iArr4;
                }
                arrayList2.add(new fn0(bArr, bArr2));
                i44 = Math.max(i44, i54);
                i45 = Math.max(i45, i63);
                i43 += iArr[0];
                i42 = i56 + 1;
                i41 = i62;
                i2 = 1;
            }
            if (i37 != i43) {
                throw new n60("Data bytes does not match offset");
            }
            im0 im0Var6 = new im0();
            for (int i66 = 0; i66 < i44; i66++) {
                int size2 = arrayList2.size();
                int i67 = 0;
                while (i67 < size2) {
                    Object obj2 = arrayList2.get(i67);
                    i67++;
                    byte[] bArr3 = ((fn0) obj2).a;
                    if (i66 < bArr3.length) {
                        im0Var6.b(bArr3[i66], 8);
                    }
                }
            }
            for (int i68 = 0; i68 < i45; i68++) {
                int size3 = arrayList2.size();
                int i69 = 0;
                while (i69 < size3) {
                    Object obj3 = arrayList2.get(i69);
                    i69++;
                    byte[] bArr4 = ((fn0) obj3).b;
                    if (i68 < bArr4.length) {
                        im0Var6.b(bArr4[i68], 8);
                    }
                }
            }
            if (i34 != im0Var6.e()) {
                StringBuilder l2 = uwb.l(i34, "Interleaving error: ", " and ");
                l2.append(im0Var6.e());
                l2.append(" differ.");
                throw new n60(l2.toString());
            }
            s4e s4eVar = new s4e();
            s4eVar.b = -1;
            s4eVar.d = mb4Var;
            s4eVar.c = tt7Var2;
            s4eVar.e = mheVar2;
            int i70 = (mheVar2.a << 2) + 17;
            km0 km0Var = new km0(i70, i70);
            ca4 ca4Var5 = ca4.s;
            if (abstractMap.containsKey(ca4Var5)) {
                i7 = Integer.parseInt(abstractMap.get(ca4Var5).toString());
                i6 = 8;
                if (i7 >= 0) {
                }
            } else {
                i6 = 8;
            }
            i7 = -1;
            int i71 = -1;
            if (i7 == -1) {
                int i72 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i73 = 0;
                while (i73 < i6) {
                    ilf.a(im0Var6, mb4Var, mheVar2, i73, km0Var);
                    int i74 = 0;
                    int a8 = gzg.a(km0Var, false) + gzg.a(km0Var, true);
                    byte[][] bArr5 = (byte[][]) km0Var.d;
                    int i75 = km0Var.b;
                    int i76 = km0Var.c;
                    int i77 = 0;
                    int i78 = 0;
                    while (i77 < i76 - 1) {
                        byte[] bArr6 = bArr5[i77];
                        int i79 = i78;
                        int i80 = i74;
                        while (i80 < i75 - 1) {
                            byte b2 = bArr6[i80];
                            int i81 = i80 + 1;
                            int i82 = a8;
                            if (b2 == bArr6[i81]) {
                                byte[] bArr7 = bArr5[i77 + 1];
                                if (b2 == bArr7[i80] && b2 == bArr7[i81]) {
                                    i79++;
                                }
                            }
                            a8 = i82;
                            i80 = i81;
                        }
                        i77++;
                        i78 = i79;
                        i74 = 0;
                    }
                    int i83 = (i78 * 3) + a8;
                    int i84 = 0;
                    int i85 = 0;
                    while (i84 < i76) {
                        int i86 = i85;
                        int i87 = 0;
                        while (i87 < i75) {
                            byte[] bArr8 = bArr5[i84];
                            int i88 = i73;
                            int i89 = i87 + 6;
                            if (i89 < i75) {
                                i9 = i86;
                                if (bArr8[i87] == 1 && bArr8[i87 + 1] == 0 && bArr8[i87 + 2] == 1 && bArr8[i87 + 3] == 1 && bArr8[i87 + 4] == 1 && bArr8[i87 + 5] == 0 && bArr8[i89] == 1) {
                                    int i90 = i87 - 4;
                                    if (i90 >= 0 && bArr8.length >= i87) {
                                        while (i90 < i87) {
                                            int i91 = i90;
                                            if (bArr8[i90] != 1) {
                                                i90 = i91 + 1;
                                            }
                                        }
                                        i8 = i87;
                                        i86 = i9 + 1;
                                        i10 = i84 + 6;
                                        if (i10 < i76) {
                                            byte b3 = 1;
                                            if (bArr5[i84][i8] == 1 && bArr5[i84 + 1][i8] == 0 && bArr5[i84 + 2][i8] == 1 && bArr5[i84 + 3][i8] == 1 && bArr5[i84 + 4][i8] == 1 && bArr5[i84 + 5][i8] == 0 && bArr5[i10][i8] == 1) {
                                                int i92 = i84 - 4;
                                                if (i92 >= 0 && bArr5.length >= i84) {
                                                    while (i92 < i84) {
                                                        if (bArr5[i92][i8] != b3) {
                                                            i92++;
                                                            b3 = 1;
                                                        }
                                                    }
                                                    i11 = i84;
                                                    i86++;
                                                    i87 = i8 + 1;
                                                    i73 = i88;
                                                    i84 = i11;
                                                }
                                                int i93 = i84 + 7;
                                                int i94 = i84 + 11;
                                                if (i93 >= 0 && bArr5.length >= i94) {
                                                    while (i93 < i94) {
                                                        i11 = i84;
                                                        if (bArr5[i93][i8] != 1) {
                                                            i93++;
                                                            i84 = i11;
                                                        }
                                                    }
                                                    i11 = i84;
                                                    i86++;
                                                    i87 = i8 + 1;
                                                    i73 = i88;
                                                    i84 = i11;
                                                }
                                            }
                                        }
                                        i11 = i84;
                                        i87 = i8 + 1;
                                        i73 = i88;
                                        i84 = i11;
                                    }
                                    int i95 = i87 + 7;
                                    int i96 = i87 + 11;
                                    if (i95 >= 0 && bArr8.length >= i96) {
                                        int i97 = i95;
                                        while (i97 < i96) {
                                            int i98 = i97;
                                            i8 = i87;
                                            if (bArr8[i98] != 1) {
                                                i97 = i98 + 1;
                                                i87 = i8;
                                            }
                                        }
                                        i8 = i87;
                                        i86 = i9 + 1;
                                        i10 = i84 + 6;
                                        if (i10 < i76) {
                                        }
                                        i11 = i84;
                                        i87 = i8 + 1;
                                        i73 = i88;
                                        i84 = i11;
                                    }
                                }
                                i8 = i87;
                            } else {
                                i8 = i87;
                                i9 = i86;
                            }
                            i86 = i9;
                            i10 = i84 + 6;
                            if (i10 < i76) {
                            }
                            i11 = i84;
                            i87 = i8 + 1;
                            i73 = i88;
                            i84 = i11;
                        }
                        i84++;
                        i85 = i86;
                    }
                    int i99 = i73;
                    int i100 = (i85 * 40) + i83;
                    int i101 = 0;
                    for (int i102 = 0; i102 < i76; i102++) {
                        byte[] bArr9 = bArr5[i102];
                        for (int i103 = 0; i103 < i75; i103++) {
                            int i104 = i101;
                            i101 = bArr9[i103] == 1 ? i104 + 1 : i104;
                        }
                    }
                    int i105 = i76 * i75;
                    int abs = (((Math.abs((i101 << 1) - i105) * 10) / i105) * 10) + i100;
                    if (abs < i72) {
                        i72 = abs;
                        i71 = i99;
                    }
                    i73 = i99 + 1;
                    i6 = 8;
                }
                i7 = i71;
            }
            s4eVar.b = i7;
            ilf.a(im0Var6, mb4Var, mheVar2, i7, km0Var);
            s4eVar.f = km0Var;
            return s4eVar;
        }
        forName = charset2;
        tt7 tt7Var4 = tt7.d;
        char c6 = 2;
        ca4 ca4Var42 = ca4.r;
        tt7 tt7Var22 = tt7.h;
        int i142 = 8;
        if (z2) {
        }
        wpf wpfVar2 = mheVar2.c[mb4Var.ordinal()];
        int i342 = mheVar2.d;
        int i352 = wpfVar2.a;
        lhe[] lheVarArr2 = (lhe[]) wpfVar2.b;
        length = lheVarArr2.length;
        i4 = i;
        int i362 = i4;
        while (i4 < length) {
        }
        int i372 = i342 - (i362 * i352);
        i5 = i372 << 3;
        if (im0Var.b <= i5) {
        }
    }

    public static boolean c(String str) {
        Charset charset = wvb.b;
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

    public static boolean d(int i, mhe mheVar, mb4 mb4Var) {
        int i2 = mheVar.d;
        wpf wpfVar = mheVar.c[mb4Var.ordinal()];
        byte b2 = wpfVar.a;
        int i3 = 0;
        for (lhe lheVar : (lhe[]) wpfVar.b) {
            i3 += lheVar.a;
        }
        return i2 - (i3 * b2) >= (i + 7) / 8;
    }
}
