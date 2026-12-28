// default package

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.AbstractMap;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class q64 {
    public static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
    public static final Charset b = StandardCharsets.ISO_8859_1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d A[LOOP:0: B:13:0x0022->B:20:0x004d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(String str, en7 en7Var, nl0 nl0Var, Charset charset) {
        int i;
        int ordinal = en7Var.ordinal();
        int i2 = 0;
        if (ordinal == 1) {
            int length = str.length();
            while (i2 < length) {
                int charAt = str.charAt(i2) - '0';
                int i3 = i2 + 2;
                if (i3 < length) {
                    nl0Var.b(((str.charAt(i2 + 1) - '0') * 10) + (charAt * 100) + (str.charAt(i3) - '0'), 10);
                    i2 += 3;
                } else {
                    i2++;
                    if (i2 < length) {
                        nl0Var.b((charAt * 10) + (str.charAt(i2) - '0'), 7);
                        i2 = i3;
                    } else {
                        nl0Var.b(charAt, 4);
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
                    throw new y50();
                }
                int i5 = i2 + 1;
                if (i5 < length2) {
                    char charAt3 = str.charAt(i5);
                    int i6 = charAt3 < '`' ? iArr[charAt3] : -1;
                    if (i6 == -1) {
                        throw new y50();
                    }
                    nl0Var.b((i4 * 45) + i6, 11);
                    i2 += 2;
                } else {
                    nl0Var.b(i4, 6);
                    i2 = i5;
                }
            }
            return;
        }
        if (ordinal == 4) {
            byte[] bytes = str.getBytes(charset);
            int length3 = bytes.length;
            while (i2 < length3) {
                nl0Var.b(bytes[i2], 8);
                i2++;
            }
            return;
        }
        if (ordinal != 6) {
            throw new y50("Invalid mode: " + en7Var);
        }
        Charset charset2 = glb.b;
        if (charset2 == null) {
            throw new y50("SJIS Charset not supported on this platform");
        }
        byte[] bytes2 = str.getBytes(charset2);
        if (bytes2.length % 2 != 0) {
            throw new y50("Kanji byte size not even");
        }
        int length4 = bytes2.length - 1;
        while (i2 < length4) {
            int i7 = ((bytes2[i2] & 255) << 8) | (bytes2[i2 + 1] & 255);
            int i8 = 33088;
            if (i7 < 33088 || i7 > 40956) {
                if (i7 < 57408 || i7 > 60351) {
                    i = -1;
                    if (i != -1) {
                        throw new y50("Invalid byte sequence");
                    }
                    nl0Var.b(((i >> 8) * yv7.V2) + (i & yv7.d4), 13);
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

    /* JADX WARN: Code restructure failed: missing block: B:185:0x0518, code lost:
    
        if (r9 < 8) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x024f, code lost:
    
        if (r5 == false) goto L108;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x06e5  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0346 A[LOOP:2: B:64:0x0344->B:65:0x0346, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0357  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static gxe b(String str, x74 x74Var, AbstractMap abstractMap) {
        Charset forName;
        int i;
        int i2;
        int i3;
        l9f l9fVar;
        l9f l9fVar2;
        nl0 nl0Var;
        yl1 a2;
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
        wa7 p;
        n64 n64Var = n64.x;
        int i12 = 0;
        int i13 = 1;
        boolean z = abstractMap.containsKey(n64Var) && Boolean.parseBoolean(abstractMap.get(n64Var).toString());
        n64 n64Var2 = n64.w;
        boolean z2 = abstractMap.containsKey(n64Var2) && Boolean.parseBoolean(abstractMap.get(n64Var2).toString());
        n64 n64Var3 = n64.b;
        boolean containsKey = abstractMap.containsKey(n64Var3);
        Charset charset2 = b;
        if (containsKey) {
            try {
                forName = Charset.forName(abstractMap.get(n64Var3).toString());
            } catch (UnsupportedCharsetException unused) {
            }
            en7 en7Var = en7.d;
            char c = 2;
            n64 n64Var4 = n64.r;
            en7 en7Var2 = en7.h;
            int i14 = 8;
            if (z2) {
                i = 0;
                i2 = 1;
                if (forName == null || !(("Shift_JIS".equalsIgnoreCase(forName.name()) || "SJIS".equalsIgnoreCase(forName.name())) && (charset = glb.b) != null && charset.equals(forName) && c(str))) {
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
                            en7Var = en7.e;
                        }
                    }
                    en7Var = en7Var2;
                } else {
                    en7Var = en7.r;
                }
                nl0 nl0Var2 = new nl0();
                if (en7Var == en7Var2 && containsKey && (a2 = yl1.a(forName)) != null) {
                    i3 = 4;
                    nl0Var2.b(7, 4);
                    nl0Var2.b(a2.a[0], 8);
                } else {
                    i3 = 4;
                }
                if (z) {
                    nl0Var2.b(5, i3);
                }
                nl0Var2.b(en7Var.b, i3);
                nl0 nl0Var3 = new nl0();
                a(str, en7Var, nl0Var3, forName);
                if (!abstractMap.containsKey(n64Var4)) {
                    int a3 = en7Var.a(l9f.c(1)) + nl0Var2.b + nl0Var3.b;
                    int i16 = 1;
                    while (i16 <= 40) {
                        l9f c2 = l9f.c(i16);
                        if (d(a3, c2, x74Var)) {
                            int a4 = en7Var.a(c2) + nl0Var2.b + nl0Var3.b;
                            int i17 = 1;
                            while (i17 <= 40) {
                                l9f c3 = l9f.c(i17);
                                if (d(a4, c3, x74Var)) {
                                    l9fVar = c3;
                                } else {
                                    i17++;
                                    i14 = 8;
                                    i = 0;
                                }
                            }
                            throw new y50("Data too big");
                        }
                        i16++;
                        i14 = 8;
                        i = 0;
                    }
                    throw new y50("Data too big");
                }
                l9fVar = l9f.c(Integer.parseInt(abstractMap.get(n64Var4).toString()));
                if (!d(en7Var.a(l9fVar) + nl0Var2.b + nl0Var3.b, l9fVar, x74Var)) {
                    throw new y50("Data too big for requested version");
                }
                nl0 nl0Var4 = new nl0();
                int i18 = nl0Var2.b;
                nl0Var4.c(i18);
                for (int i19 = i; i19 < i18; i19++) {
                    nl0Var4.a(nl0Var2.d(i19));
                }
                int e = en7Var == en7Var2 ? nl0Var3.e() : str.length();
                int a5 = en7Var.a(l9fVar);
                int i20 = 1 << a5;
                if (e >= i20) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(e);
                    sb.append(" is bigger than ");
                    sb.append(i20 - 1);
                    throw new y50(sb.toString());
                }
                nl0Var4.b(e, a5);
                int i21 = nl0Var3.b;
                nl0Var4.c(nl0Var4.b + i21);
                for (int i22 = i; i22 < i21; i22++) {
                    nl0Var4.a(nl0Var3.d(i22));
                }
                l9fVar2 = l9fVar;
                nl0Var = nl0Var4;
                en7Var2 = en7Var;
            } else {
                l9f c4 = abstractMap.containsKey(n64Var4) ? l9f.c(Integer.parseInt(abstractMap.get(n64Var4).toString())) : null;
                if (forName.equals(charset2)) {
                    forName = null;
                }
                sm4 sm4Var = new sm4(str, forName, z, x74Var);
                x74 x74Var2 = (x74) sm4Var.e;
                l9f v = c4 != null ? c4 : sm4.v(3);
                int length2 = str.length();
                int i23 = length2 % 3;
                long a6 = ((length2 / 3) * 10) + en7Var.a(v) + 4 + (i23 == 1 ? 4 : i23 == 2 ? 7 : 0);
                if (a6 > 2147483647L || !d((int) a6, v, x74Var2)) {
                    throw new y50(c4 != null ? "Data too big for version " + c4 : "Data too big for any version");
                }
                if (c4 == null) {
                    l9f[] l9fVarArr = {sm4.v(1), sm4.v(2), sm4.v(3)};
                    wa7[] wa7VarArr = {sm4Var.p(l9fVarArr[0], false), sm4Var.p(l9fVarArr[1], false), sm4Var.p(l9fVarArr[2], false)};
                    int i24 = 0;
                    int i25 = -1;
                    int i26 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    for (int i27 = 3; i24 < i27; i27 = 3) {
                        wa7 wa7Var = wa7VarArr[i24];
                        int C = wa7Var.C((l9f) wa7Var.b);
                        if (d(C, l9fVarArr[i24], x74Var2) && C < i26) {
                            i25 = i24;
                            i26 = C;
                        }
                        i24++;
                    }
                    if (i25 < 0) {
                        throw new y50("Data too big for any version");
                    }
                    p = wa7VarArr[i25];
                } else {
                    p = sm4Var.p(c4, true);
                    if (!d(p.C((l9f) p.b), c4, x74Var2)) {
                        throw new y50("Data too big for version " + c4);
                    }
                }
                nl0 nl0Var5 = new nl0();
                ArrayList arrayList = (ArrayList) p.c;
                int size = arrayList.size();
                int i28 = 0;
                while (i28 < size) {
                    Object obj = arrayList.get(i28);
                    i28++;
                    vm7 vm7Var = (vm7) obj;
                    int i29 = vm7Var.c;
                    en7 en7Var3 = vm7Var.a;
                    char c5 = c;
                    nl0Var5.b(en7Var3.b, 4);
                    wa7 wa7Var2 = vm7Var.e;
                    l9f l9fVar3 = (l9f) wa7Var2.b;
                    sm4 sm4Var2 = (sm4) wa7Var2.d;
                    int i30 = i13;
                    mw3 mw3Var = (mw3) sm4Var2.d;
                    int a7 = en7Var3.a(l9fVar3);
                    int i31 = i12;
                    if (a7 > 0) {
                        nl0Var5.b(vm7Var.a(), a7);
                    }
                    if (en7Var3 == en7.n) {
                        nl0Var5.b(yl1.a(mw3Var.a[i29].charset()).a[i31], 8);
                    } else {
                        int i32 = vm7Var.d;
                        if (i32 > 0) {
                            String str2 = (String) sm4Var2.c;
                            int i33 = vm7Var.b;
                            a(str2.substring(i33, i32 + i33), en7Var3, nl0Var5, mw3Var.a[i29].charset());
                        }
                    }
                    c = c5;
                    i13 = i30;
                    i12 = i31;
                }
                i = i12;
                i2 = i13;
                l9fVar2 = (l9f) p.b;
                nl0Var = nl0Var5;
            }
            thg thgVar = l9fVar2.c[x74Var.ordinal()];
            int i34 = l9fVar2.d;
            int i35 = thgVar.a;
            k9f[] k9fVarArr = (k9f[]) thgVar.b;
            length = k9fVarArr.length;
            i4 = i;
            int i36 = i4;
            while (i4 < length) {
                i36 += k9fVarArr[i4].a;
                i4++;
            }
            int i37 = i34 - (i36 * i35);
            i5 = i37 << 3;
            if (nl0Var.b <= i5) {
                throw new y50("data bits cannot fit in the QR Code" + nl0Var.b + " > " + i5);
            }
            for (int i38 = i; i38 < 4 && nl0Var.b < i5; i38++) {
                nl0Var.a(i);
            }
            boolean z5 = i;
            int i39 = nl0Var.b & 7;
            if (i39 > 0) {
                while (i39 < i14) {
                    nl0Var.a(z5);
                    i39++;
                    z5 = 0;
                }
            }
            int e2 = i37 - nl0Var.e();
            for (int i40 = 0; i40 < e2; i40++) {
                nl0Var.b((i40 & 1) == 0 ? yv7.L3 : 17, i14);
            }
            if (nl0Var.b != i5) {
                throw new y50("Bits size does not equal capacity");
            }
            int i41 = 0;
            for (k9f k9fVar : k9fVarArr) {
                i41 += k9fVar.a;
            }
            if (nl0Var.e() != i37) {
                throw new y50("Number of bits and data bytes does not match");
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
                    throw new y50("Block ID too large");
                }
                int i47 = i34 % i41;
                int i48 = i41 - i47;
                int i49 = i34 / i41;
                int i50 = i37 / i41;
                int i51 = i50 + 1;
                int i52 = i49 - i50;
                int i53 = (i49 + 1) - i51;
                if (i52 != i53) {
                    throw new y50("EC bytes mismatch");
                }
                if (i41 != i48 + i47) {
                    throw new y50("RS blocks mismatch");
                }
                if (i34 != ((i51 + i53) * i47) + ((i50 + i52) * i48)) {
                    throw new y50("Total bytes mismatch");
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
                        if (nl0Var.d(i55)) {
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
                new dy3(d05.l).k(iArr3, i63);
                byte[] bArr2 = new byte[i63];
                int i65 = 0;
                while (i65 < i63) {
                    int[] iArr4 = iArr3;
                    bArr2[i65] = (byte) iArr4[i54 + i65];
                    i65++;
                    iArr3 = iArr4;
                }
                arrayList2.add(new jm0(bArr, bArr2));
                i44 = Math.max(i44, i54);
                i45 = Math.max(i45, i63);
                i43 += iArr[0];
                i42 = i56 + 1;
                i41 = i62;
                i2 = 1;
            }
            if (i37 != i43) {
                throw new y50("Data bytes does not match offset");
            }
            nl0 nl0Var6 = new nl0();
            for (int i66 = 0; i66 < i44; i66++) {
                int size2 = arrayList2.size();
                int i67 = 0;
                while (i67 < size2) {
                    Object obj2 = arrayList2.get(i67);
                    i67++;
                    byte[] bArr3 = ((jm0) obj2).a;
                    if (i66 < bArr3.length) {
                        nl0Var6.b(bArr3[i66], 8);
                    }
                }
            }
            for (int i68 = 0; i68 < i45; i68++) {
                int size3 = arrayList2.size();
                int i69 = 0;
                while (i69 < size3) {
                    Object obj3 = arrayList2.get(i69);
                    i69++;
                    byte[] bArr4 = ((jm0) obj3).b;
                    if (i68 < bArr4.length) {
                        nl0Var6.b(bArr4[i68], 8);
                    }
                }
            }
            if (i34 != nl0Var6.e()) {
                StringBuilder m = emb.m(i34, "Interleaving error: ", " and ");
                m.append(nl0Var6.e());
                m.append(" differ.");
                throw new y50(m.toString());
            }
            gxe gxeVar = new gxe();
            gxeVar.b = -1;
            gxeVar.d = x74Var;
            gxeVar.c = en7Var2;
            gxeVar.e = l9fVar2;
            int i70 = (l9fVar2.a << 2) + 17;
            pl0 pl0Var = new pl0(i70, i70);
            n64 n64Var5 = n64.s;
            if (abstractMap.containsKey(n64Var5)) {
                i7 = Integer.parseInt(abstractMap.get(n64Var5).toString());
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
                    fdg.a(nl0Var6, x74Var, l9fVar2, i73, pl0Var);
                    int i74 = 0;
                    int a8 = nrh.a(pl0Var, false) + nrh.a(pl0Var, true);
                    byte[][] bArr5 = (byte[][]) pl0Var.d;
                    int i75 = pl0Var.b;
                    int i76 = pl0Var.c;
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
            gxeVar.b = i7;
            fdg.a(nl0Var6, x74Var, l9fVar2, i7, pl0Var);
            gxeVar.f = pl0Var;
            return gxeVar;
        }
        forName = charset2;
        en7 en7Var4 = en7.d;
        char c6 = 2;
        n64 n64Var42 = n64.r;
        en7 en7Var22 = en7.h;
        int i142 = 8;
        if (z2) {
        }
        thg thgVar2 = l9fVar2.c[x74Var.ordinal()];
        int i342 = l9fVar2.d;
        int i352 = thgVar2.a;
        k9f[] k9fVarArr2 = (k9f[]) thgVar2.b;
        length = k9fVarArr2.length;
        i4 = i;
        int i362 = i4;
        while (i4 < length) {
        }
        int i372 = i342 - (i362 * i352);
        i5 = i372 << 3;
        if (nl0Var.b <= i5) {
        }
    }

    public static boolean c(String str) {
        Charset charset = glb.b;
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

    public static boolean d(int i, l9f l9fVar, x74 x74Var) {
        int i2 = l9fVar.d;
        thg thgVar = l9fVar.c[x74Var.ordinal()];
        byte b2 = thgVar.a;
        int i3 = 0;
        for (k9f k9fVar : (k9f[]) thgVar.b) {
            i3 += k9fVar.a;
        }
        return i2 - (i3 * b2) >= (i + 7) / 8;
    }
}
