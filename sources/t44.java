// default package

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.AbstractMap;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class t44 {
    public static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
    public static final Charset b = StandardCharsets.ISO_8859_1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d A[LOOP:0: B:13:0x0022->B:20:0x004d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(String str, dk7 dk7Var, hl0 hl0Var, Charset charset) {
        int i;
        int ordinal = dk7Var.ordinal();
        int i2 = 0;
        if (ordinal == 1) {
            int length = str.length();
            while (i2 < length) {
                int charAt = str.charAt(i2) - '0';
                int i3 = i2 + 2;
                if (i3 < length) {
                    hl0Var.b(((str.charAt(i2 + 1) - '0') * 10) + (charAt * 100) + (str.charAt(i3) - '0'), 10);
                    i2 += 3;
                } else {
                    i2++;
                    if (i2 < length) {
                        hl0Var.b((charAt * 10) + (str.charAt(i2) - '0'), 7);
                        i2 = i3;
                    } else {
                        hl0Var.b(charAt, 4);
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
                    throw new t50();
                }
                int i5 = i2 + 1;
                if (i5 < length2) {
                    char charAt3 = str.charAt(i5);
                    int i6 = charAt3 < '`' ? iArr[charAt3] : -1;
                    if (i6 == -1) {
                        throw new t50();
                    }
                    hl0Var.b((i4 * 45) + i6, 11);
                    i2 += 2;
                } else {
                    hl0Var.b(i4, 6);
                    i2 = i5;
                }
            }
            return;
        }
        if (ordinal == 4) {
            byte[] bytes = str.getBytes(charset);
            int length3 = bytes.length;
            while (i2 < length3) {
                hl0Var.b(bytes[i2], 8);
                i2++;
            }
            return;
        }
        if (ordinal != 6) {
            throw new t50("Invalid mode: " + dk7Var);
        }
        Charset charset2 = xfb.b;
        if (charset2 == null) {
            throw new t50("SJIS Charset not supported on this platform");
        }
        byte[] bytes2 = str.getBytes(charset2);
        if (bytes2.length % 2 != 0) {
            throw new t50("Kanji byte size not even");
        }
        int length4 = bytes2.length - 1;
        while (i2 < length4) {
            int i7 = ((bytes2[i2] & 255) << 8) | (bytes2[i2 + 1] & 255);
            int i8 = 33088;
            if (i7 < 33088 || i7 > 40956) {
                if (i7 < 57408 || i7 > 60351) {
                    i = -1;
                    if (i != -1) {
                        throw new t50("Invalid byte sequence");
                    }
                    hl0Var.b(((i >> 8) * ws7.V2) + (i & ws7.d4), 13);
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
    /* JADX WARN: Code restructure failed: missing block: B:441:0x024f, code lost:
    
        if (r5 == false) goto L108;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0654  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0346 A[LOOP:2: B:64:0x0344->B:65:0x0346, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0357  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mo6 b(String str, x54 x54Var, AbstractMap abstractMap) {
        Charset forName;
        int i;
        int i2;
        int i3;
        ilf ilfVar;
        ilf ilfVar2;
        hl0 hl0Var;
        gl1 a2;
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
        c27 o;
        q44 q44Var = q44.x;
        int i15 = 0;
        int i16 = 1;
        boolean z = abstractMap.containsKey(q44Var) && Boolean.parseBoolean(abstractMap.get(q44Var).toString());
        q44 q44Var2 = q44.w;
        boolean z2 = abstractMap.containsKey(q44Var2) && Boolean.parseBoolean(abstractMap.get(q44Var2).toString());
        q44 q44Var3 = q44.b;
        boolean containsKey = abstractMap.containsKey(q44Var3);
        Charset charset2 = b;
        if (containsKey) {
            try {
                forName = Charset.forName(abstractMap.get(q44Var3).toString());
            } catch (UnsupportedCharsetException unused) {
            }
            dk7 dk7Var = dk7.d;
            char c = 2;
            q44 q44Var4 = q44.r;
            dk7 dk7Var2 = dk7.h;
            int i17 = 8;
            if (z2) {
                i = 0;
                i2 = 1;
                if (forName == null || !(("Shift_JIS".equalsIgnoreCase(forName.name()) || "SJIS".equalsIgnoreCase(forName.name())) && (charset = xfb.b) != null && charset.equals(forName) && c(str))) {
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
                            dk7Var = dk7.e;
                        }
                    }
                    dk7Var = dk7Var2;
                } else {
                    dk7Var = dk7.r;
                }
                hl0 hl0Var2 = new hl0();
                if (dk7Var == dk7Var2 && containsKey && (a2 = gl1.a(forName)) != null) {
                    i3 = 4;
                    hl0Var2.b(7, 4);
                    hl0Var2.b(a2.a[0], 8);
                } else {
                    i3 = 4;
                }
                if (z) {
                    hl0Var2.b(5, i3);
                }
                hl0Var2.b(dk7Var.b, i3);
                hl0 hl0Var3 = new hl0();
                a(str, dk7Var, hl0Var3, forName);
                if (!abstractMap.containsKey(q44Var4)) {
                    int a3 = dk7Var.a(ilf.c(1)) + hl0Var2.b + hl0Var3.b;
                    int i19 = 1;
                    while (i19 <= 40) {
                        ilf c2 = ilf.c(i19);
                        if (d(a3, c2, x54Var)) {
                            int a4 = dk7Var.a(c2) + hl0Var2.b + hl0Var3.b;
                            int i20 = 1;
                            while (i20 <= 40) {
                                ilf c3 = ilf.c(i20);
                                if (d(a4, c3, x54Var)) {
                                    ilfVar = c3;
                                } else {
                                    i20++;
                                    i17 = 8;
                                    i = 0;
                                }
                            }
                            throw new t50("Data too big");
                        }
                        i19++;
                        i17 = 8;
                        i = 0;
                    }
                    throw new t50("Data too big");
                }
                ilfVar = ilf.c(Integer.parseInt(abstractMap.get(q44Var4).toString()));
                if (!d(dk7Var.a(ilfVar) + hl0Var2.b + hl0Var3.b, ilfVar, x54Var)) {
                    throw new t50("Data too big for requested version");
                }
                hl0 hl0Var4 = new hl0();
                int i21 = hl0Var2.b;
                hl0Var4.c(i21);
                for (int i22 = i; i22 < i21; i22++) {
                    hl0Var4.a(hl0Var2.d(i22));
                }
                int e = dk7Var == dk7Var2 ? hl0Var3.e() : str.length();
                int a5 = dk7Var.a(ilfVar);
                int i23 = 1 << a5;
                if (e >= i23) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(e);
                    sb.append(" is bigger than ");
                    sb.append(i23 - 1);
                    throw new t50(sb.toString());
                }
                hl0Var4.b(e, a5);
                int i24 = hl0Var3.b;
                hl0Var4.c(hl0Var4.b + i24);
                for (int i25 = i; i25 < i24; i25++) {
                    hl0Var4.a(hl0Var3.d(i25));
                }
                ilfVar2 = ilfVar;
                hl0Var = hl0Var4;
                dk7Var2 = dk7Var;
            } else {
                ilf c4 = abstractMap.containsKey(q44Var4) ? ilf.c(Integer.parseInt(abstractMap.get(q44Var4).toString())) : null;
                if (forName.equals(charset2)) {
                    forName = null;
                }
                gk4 gk4Var = new gk4(str, forName, z, x54Var);
                x54 x54Var2 = (x54) gk4Var.e;
                ilf x = c4 != null ? c4 : gk4.x(3);
                int length2 = str.length();
                int i26 = length2 % 3;
                long a6 = ((length2 / 3) * 10) + dk7Var.a(x) + 4 + (i26 == 1 ? 4 : i26 == 2 ? 7 : 0);
                if (a6 > 2147483647L || !d((int) a6, x, x54Var2)) {
                    throw new t50(c4 != null ? "Data too big for version " + c4 : "Data too big for any version");
                }
                if (c4 == null) {
                    ilf[] ilfVarArr = {gk4.x(1), gk4.x(2), gk4.x(3)};
                    c27[] c27VarArr = {gk4Var.o(ilfVarArr[0], false), gk4Var.o(ilfVarArr[1], false), gk4Var.o(ilfVarArr[2], false)};
                    int i27 = 0;
                    int i28 = -1;
                    int i29 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    for (int i30 = 3; i27 < i30; i30 = 3) {
                        c27 c27Var = c27VarArr[i27];
                        int F = c27Var.F((ilf) c27Var.c);
                        if (d(F, ilfVarArr[i27], x54Var2) && F < i29) {
                            i28 = i27;
                            i29 = F;
                        }
                        i27++;
                    }
                    if (i28 < 0) {
                        throw new t50("Data too big for any version");
                    }
                    o = c27VarArr[i28];
                } else {
                    o = gk4Var.o(c4, true);
                    if (!d(o.F((ilf) o.c), c4, x54Var2)) {
                        throw new t50("Data too big for version " + c4);
                    }
                }
                hl0 hl0Var5 = new hl0();
                ArrayList arrayList = (ArrayList) o.b;
                int size = arrayList.size();
                int i31 = 0;
                while (i31 < size) {
                    Object obj = arrayList.get(i31);
                    i31++;
                    uj7 uj7Var = (uj7) obj;
                    int i32 = uj7Var.c;
                    dk7 dk7Var3 = uj7Var.a;
                    char c5 = c;
                    hl0Var5.b(dk7Var3.b, 4);
                    c27 c27Var2 = uj7Var.e;
                    ilf ilfVar3 = (ilf) c27Var2.c;
                    gk4 gk4Var2 = (gk4) c27Var2.d;
                    int i33 = i16;
                    xu3 xu3Var = (xu3) gk4Var2.d;
                    int a7 = dk7Var3.a(ilfVar3);
                    int i34 = i15;
                    if (a7 > 0) {
                        hl0Var5.b(uj7Var.a(), a7);
                    }
                    if (dk7Var3 == dk7.n) {
                        hl0Var5.b(gl1.a(xu3Var.a[i32].charset()).a[i34], 8);
                    } else {
                        int i35 = uj7Var.d;
                        if (i35 > 0) {
                            String str2 = (String) gk4Var2.c;
                            int i36 = uj7Var.b;
                            a(str2.substring(i36, i35 + i36), dk7Var3, hl0Var5, xu3Var.a[i32].charset());
                        }
                    }
                    c = c5;
                    i16 = i33;
                    i15 = i34;
                }
                i = i15;
                i2 = i16;
                ilfVar2 = (ilf) o.c;
                hl0Var = hl0Var5;
            }
            ctg ctgVar = ilfVar2.c[x54Var.ordinal()];
            int i37 = ilfVar2.d;
            int i38 = ctgVar.a;
            hlf[] hlfVarArr = (hlf[]) ctgVar.b;
            length = hlfVarArr.length;
            i4 = i;
            int i39 = i4;
            while (i4 < length) {
                i39 += hlfVarArr[i4].a;
                i4++;
            }
            int i40 = i37 - (i39 * i38);
            i5 = i40 << 3;
            if (hl0Var.b <= i5) {
                throw new t50("data bits cannot fit in the QR Code" + hl0Var.b + " > " + i5);
            }
            for (int i41 = i; i41 < 4 && hl0Var.b < i5; i41++) {
                hl0Var.a(i);
            }
            boolean z5 = i;
            int i42 = hl0Var.b & 7;
            if (i42 > 0) {
                while (i42 < i17) {
                    hl0Var.a(z5);
                    i42++;
                    z5 = 0;
                }
            }
            int e2 = i40 - hl0Var.e();
            for (int i43 = 0; i43 < e2; i43++) {
                hl0Var.b((i43 & 1) == 0 ? ws7.L3 : 17, i17);
            }
            if (hl0Var.b != i5) {
                throw new t50("Bits size does not equal capacity");
            }
            int i44 = 0;
            for (hlf hlfVar : hlfVarArr) {
                i44 += hlfVar.a;
            }
            if (hl0Var.e() != i40) {
                throw new t50("Number of bits and data bytes does not match");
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
                    throw new t50("Block ID too large");
                }
                int i50 = i37 % i44;
                int i51 = i44 - i50;
                int i52 = i37 / i44;
                int i53 = i40 / i44;
                int i54 = i53 + 1;
                int i55 = i52 - i53;
                int i56 = (i52 + 1) - i54;
                if (i55 != i56) {
                    throw new t50("EC bytes mismatch");
                }
                if (i44 != i51 + i50) {
                    throw new t50("RS blocks mismatch");
                }
                if (i37 != ((i54 + i56) * i50) + ((i53 + i55) * i51)) {
                    throw new t50("Total bytes mismatch");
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
                        if (hl0Var.d(i58)) {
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
                new xc9(ox4.l).u(iArr3, i66);
                byte[] bArr2 = new byte[i66];
                int i68 = 0;
                while (i68 < i66) {
                    int[] iArr4 = iArr3;
                    bArr2[i68] = (byte) iArr4[i57 + i68];
                    i68++;
                    iArr3 = iArr4;
                }
                arrayList2.add(new dm0(bArr, bArr2));
                i47 = Math.max(i47, i57);
                i48 = Math.max(i48, i66);
                i46 += iArr[0];
                i45 = i59 + 1;
                i44 = i65;
                i2 = 1;
            }
            if (i40 != i46) {
                throw new t50("Data bytes does not match offset");
            }
            hl0 hl0Var6 = new hl0();
            for (int i69 = 0; i69 < i47; i69++) {
                int size2 = arrayList2.size();
                int i70 = 0;
                while (i70 < size2) {
                    Object obj2 = arrayList2.get(i70);
                    i70++;
                    byte[] bArr3 = ((dm0) obj2).a;
                    if (i69 < bArr3.length) {
                        hl0Var6.b(bArr3[i69], 8);
                    }
                }
            }
            for (int i71 = 0; i71 < i48; i71++) {
                int size3 = arrayList2.size();
                int i72 = 0;
                while (i72 < size3) {
                    Object obj3 = arrayList2.get(i72);
                    i72++;
                    byte[] bArr4 = ((dm0) obj3).b;
                    if (i71 < bArr4.length) {
                        hl0Var6.b(bArr4[i71], 8);
                    }
                }
            }
            if (i37 != hl0Var6.e()) {
                StringBuilder n = loa.n(i37, "Interleaving error: ", " and ");
                n.append(hl0Var6.e());
                n.append(" differ.");
                throw new t50(n.toString());
            }
            mo6 mo6Var = new mo6();
            mo6Var.b = -1;
            mo6Var.d = x54Var;
            mo6Var.c = dk7Var2;
            mo6Var.e = ilfVar2;
            int i73 = (ilfVar2.a << 2) + 17;
            b01 b01Var = new b01(i73, i73);
            q44 q44Var5 = q44.s;
            if (abstractMap.containsKey(q44Var5)) {
                i7 = Integer.parseInt(abstractMap.get(q44Var5).toString());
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
                    oog.a(hl0Var6, x54Var, ilfVar2, i76, b01Var);
                    int i77 = 0;
                    int a8 = k3i.a(b01Var, false) + k3i.a(b01Var, true);
                    byte[][] bArr5 = (byte[][]) b01Var.d;
                    int i78 = 0;
                    int i79 = 0;
                    while (true) {
                        i8 = b01Var.c;
                        int i80 = i8 - 1;
                        i9 = b01Var.b;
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
            mo6Var.b = i7;
            oog.a(hl0Var6, x54Var, ilfVar2, i7, b01Var);
            mo6Var.f = b01Var;
            return mo6Var;
        }
        forName = charset2;
        dk7 dk7Var4 = dk7.d;
        char c6 = 2;
        q44 q44Var42 = q44.r;
        dk7 dk7Var22 = dk7.h;
        int i172 = 8;
        if (z2) {
        }
        ctg ctgVar2 = ilfVar2.c[x54Var.ordinal()];
        int i372 = ilfVar2.d;
        int i382 = ctgVar2.a;
        hlf[] hlfVarArr2 = (hlf[]) ctgVar2.b;
        length = hlfVarArr2.length;
        i4 = i;
        int i392 = i4;
        while (i4 < length) {
        }
        int i402 = i372 - (i392 * i382);
        i5 = i402 << 3;
        if (hl0Var.b <= i5) {
        }
    }

    public static boolean c(String str) {
        Charset charset = xfb.b;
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

    public static boolean d(int i, ilf ilfVar, x54 x54Var) {
        int i2 = ilfVar.d;
        ctg ctgVar = ilfVar.c[x54Var.ordinal()];
        byte b2 = ctgVar.a;
        int i3 = 0;
        for (hlf hlfVar : (hlf[]) ctgVar.b) {
            i3 += hlfVar.a;
        }
        return i2 - (i3 * b2) >= (i + 7) / 8;
    }
}
