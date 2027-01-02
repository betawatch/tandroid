// default package

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.AbstractMap;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class b34 {
    public static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
    public static final Charset b = StandardCharsets.ISO_8859_1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d A[LOOP:0: B:13:0x0022->B:20:0x004d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(String str, oh7 oh7Var, fl0 fl0Var, Charset charset) {
        int i;
        int ordinal = oh7Var.ordinal();
        int i2 = 0;
        if (ordinal == 1) {
            int length = str.length();
            while (i2 < length) {
                int charAt = str.charAt(i2) - '0';
                int i3 = i2 + 2;
                if (i3 < length) {
                    fl0Var.b(((str.charAt(i2 + 1) - '0') * 10) + (charAt * 100) + (str.charAt(i3) - '0'), 10);
                    i2 += 3;
                } else {
                    i2++;
                    if (i2 < length) {
                        fl0Var.b((charAt * 10) + (str.charAt(i2) - '0'), 7);
                        i2 = i3;
                    } else {
                        fl0Var.b(charAt, 4);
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
                    throw new s50();
                }
                int i5 = i2 + 1;
                if (i5 < length2) {
                    char charAt3 = str.charAt(i5);
                    int i6 = charAt3 < '`' ? iArr[charAt3] : -1;
                    if (i6 == -1) {
                        throw new s50();
                    }
                    fl0Var.b((i4 * 45) + i6, 11);
                    i2 += 2;
                } else {
                    fl0Var.b(i4, 6);
                    i2 = i5;
                }
            }
            return;
        }
        if (ordinal == 4) {
            byte[] bytes = str.getBytes(charset);
            int length3 = bytes.length;
            while (i2 < length3) {
                fl0Var.b(bytes[i2], 8);
                i2++;
            }
            return;
        }
        if (ordinal != 6) {
            throw new s50("Invalid mode: " + oh7Var);
        }
        Charset charset2 = oab.b;
        if (charset2 == null) {
            throw new s50("SJIS Charset not supported on this platform");
        }
        byte[] bytes2 = str.getBytes(charset2);
        if (bytes2.length % 2 != 0) {
            throw new s50("Kanji byte size not even");
        }
        int length4 = bytes2.length - 1;
        while (i2 < length4) {
            int i7 = ((bytes2[i2] & 255) << 8) | (bytes2[i2 + 1] & 255);
            int i8 = 33088;
            if (i7 < 33088 || i7 > 40956) {
                if (i7 < 57408 || i7 > 60351) {
                    i = -1;
                    if (i != -1) {
                        throw new s50("Invalid byte sequence");
                    }
                    fl0Var.b(((i >> 8) * jq7.V2) + (i & jq7.d4), 13);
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
    public static hm6 b(String str, g44 g44Var, AbstractMap abstractMap) {
        Charset forName;
        int i;
        int i2;
        int i3;
        hlf hlfVar;
        hlf hlfVar2;
        fl0 fl0Var;
        zk1 a2;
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
        lu6 x;
        y24 y24Var = y24.x;
        int i15 = 0;
        int i16 = 1;
        boolean z = abstractMap.containsKey(y24Var) && Boolean.parseBoolean(abstractMap.get(y24Var).toString());
        y24 y24Var2 = y24.w;
        boolean z2 = abstractMap.containsKey(y24Var2) && Boolean.parseBoolean(abstractMap.get(y24Var2).toString());
        y24 y24Var3 = y24.b;
        boolean containsKey = abstractMap.containsKey(y24Var3);
        Charset charset2 = b;
        if (containsKey) {
            try {
                forName = Charset.forName(abstractMap.get(y24Var3).toString());
            } catch (UnsupportedCharsetException unused) {
            }
            oh7 oh7Var = oh7.d;
            char c = 2;
            y24 y24Var4 = y24.r;
            oh7 oh7Var2 = oh7.h;
            int i17 = 8;
            if (z2) {
                i = 0;
                i2 = 1;
                if (forName == null || !(("Shift_JIS".equalsIgnoreCase(forName.name()) || "SJIS".equalsIgnoreCase(forName.name())) && (charset = oab.b) != null && charset.equals(forName) && c(str))) {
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
                            oh7Var = oh7.e;
                        }
                    }
                    oh7Var = oh7Var2;
                } else {
                    oh7Var = oh7.r;
                }
                fl0 fl0Var2 = new fl0();
                if (oh7Var == oh7Var2 && containsKey && (a2 = zk1.a(forName)) != null) {
                    i3 = 4;
                    fl0Var2.b(7, 4);
                    fl0Var2.b(a2.a[0], 8);
                } else {
                    i3 = 4;
                }
                if (z) {
                    fl0Var2.b(5, i3);
                }
                fl0Var2.b(oh7Var.b, i3);
                fl0 fl0Var3 = new fl0();
                a(str, oh7Var, fl0Var3, forName);
                if (!abstractMap.containsKey(y24Var4)) {
                    int a3 = oh7Var.a(hlf.c(1)) + fl0Var2.b + fl0Var3.b;
                    int i19 = 1;
                    while (i19 <= 40) {
                        hlf c2 = hlf.c(i19);
                        if (d(a3, c2, g44Var)) {
                            int a4 = oh7Var.a(c2) + fl0Var2.b + fl0Var3.b;
                            int i20 = 1;
                            while (i20 <= 40) {
                                hlf c3 = hlf.c(i20);
                                if (d(a4, c3, g44Var)) {
                                    hlfVar = c3;
                                } else {
                                    i20++;
                                    i17 = 8;
                                    i = 0;
                                }
                            }
                            throw new s50("Data too big");
                        }
                        i19++;
                        i17 = 8;
                        i = 0;
                    }
                    throw new s50("Data too big");
                }
                hlfVar = hlf.c(Integer.parseInt(abstractMap.get(y24Var4).toString()));
                if (!d(oh7Var.a(hlfVar) + fl0Var2.b + fl0Var3.b, hlfVar, g44Var)) {
                    throw new s50("Data too big for requested version");
                }
                fl0 fl0Var4 = new fl0();
                int i21 = fl0Var2.b;
                fl0Var4.c(i21);
                for (int i22 = i; i22 < i21; i22++) {
                    fl0Var4.a(fl0Var2.d(i22));
                }
                int e = oh7Var == oh7Var2 ? fl0Var3.e() : str.length();
                int a5 = oh7Var.a(hlfVar);
                int i23 = 1 << a5;
                if (e >= i23) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(e);
                    sb.append(" is bigger than ");
                    sb.append(i23 - 1);
                    throw new s50(sb.toString());
                }
                fl0Var4.b(e, a5);
                int i24 = fl0Var3.b;
                fl0Var4.c(fl0Var4.b + i24);
                for (int i25 = i; i25 < i24; i25++) {
                    fl0Var4.a(fl0Var3.d(i25));
                }
                hlfVar2 = hlfVar;
                fl0Var = fl0Var4;
                oh7Var2 = oh7Var;
            } else {
                hlf c4 = abstractMap.containsKey(y24Var4) ? hlf.c(Integer.parseInt(abstractMap.get(y24Var4).toString())) : null;
                if (forName.equals(charset2)) {
                    forName = null;
                }
                mi4 mi4Var = new mi4(str, forName, z, g44Var);
                g44 g44Var2 = (g44) mi4Var.e;
                hlf J = c4 != null ? c4 : mi4.J(3);
                int length2 = str.length();
                int i26 = length2 % 3;
                long a6 = ((length2 / 3) * 10) + oh7Var.a(J) + 4 + (i26 == 1 ? 4 : i26 == 2 ? 7 : 0);
                if (a6 > 2147483647L || !d((int) a6, J, g44Var2)) {
                    throw new s50(c4 != null ? "Data too big for version " + c4 : "Data too big for any version");
                }
                if (c4 == null) {
                    hlf[] hlfVarArr = {mi4.J(1), mi4.J(2), mi4.J(3)};
                    lu6[] lu6VarArr = {mi4Var.x(hlfVarArr[0], false), mi4Var.x(hlfVarArr[1], false), mi4Var.x(hlfVarArr[2], false)};
                    int i27 = 0;
                    int i28 = -1;
                    int i29 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    for (int i30 = 3; i27 < i30; i30 = 3) {
                        lu6 lu6Var = lu6VarArr[i27];
                        int G0 = lu6Var.G0((hlf) lu6Var.c);
                        if (d(G0, hlfVarArr[i27], g44Var2) && G0 < i29) {
                            i28 = i27;
                            i29 = G0;
                        }
                        i27++;
                    }
                    if (i28 < 0) {
                        throw new s50("Data too big for any version");
                    }
                    x = lu6VarArr[i28];
                } else {
                    x = mi4Var.x(c4, true);
                    if (!d(x.G0((hlf) x.c), c4, g44Var2)) {
                        throw new s50("Data too big for version " + c4);
                    }
                }
                fl0 fl0Var5 = new fl0();
                ArrayList arrayList = (ArrayList) x.b;
                int size = arrayList.size();
                int i31 = 0;
                while (i31 < size) {
                    Object obj = arrayList.get(i31);
                    i31++;
                    fh7 fh7Var = (fh7) obj;
                    int i32 = fh7Var.c;
                    oh7 oh7Var3 = fh7Var.a;
                    char c5 = c;
                    fl0Var5.b(oh7Var3.b, 4);
                    lu6 lu6Var2 = fh7Var.e;
                    hlf hlfVar3 = (hlf) lu6Var2.c;
                    mi4 mi4Var2 = (mi4) lu6Var2.d;
                    int i33 = i16;
                    nt3 nt3Var = (nt3) mi4Var2.d;
                    int a7 = oh7Var3.a(hlfVar3);
                    int i34 = i15;
                    if (a7 > 0) {
                        fl0Var5.b(fh7Var.a(), a7);
                    }
                    if (oh7Var3 == oh7.n) {
                        fl0Var5.b(zk1.a(nt3Var.a[i32].charset()).a[i34], 8);
                    } else {
                        int i35 = fh7Var.d;
                        if (i35 > 0) {
                            String str2 = (String) mi4Var2.c;
                            int i36 = fh7Var.b;
                            a(str2.substring(i36, i35 + i36), oh7Var3, fl0Var5, nt3Var.a[i32].charset());
                        }
                    }
                    c = c5;
                    i16 = i33;
                    i15 = i34;
                }
                i = i15;
                i2 = i16;
                hlfVar2 = (hlf) x.c;
                fl0Var = fl0Var5;
            }
            vsg vsgVar = hlfVar2.c[g44Var.ordinal()];
            int i37 = hlfVar2.d;
            int i38 = vsgVar.a;
            glf[] glfVarArr = (glf[]) vsgVar.b;
            length = glfVarArr.length;
            i4 = i;
            int i39 = i4;
            while (i4 < length) {
                i39 += glfVarArr[i4].a;
                i4++;
            }
            int i40 = i37 - (i39 * i38);
            i5 = i40 << 3;
            if (fl0Var.b <= i5) {
                throw new s50("data bits cannot fit in the QR Code" + fl0Var.b + " > " + i5);
            }
            for (int i41 = i; i41 < 4 && fl0Var.b < i5; i41++) {
                fl0Var.a(i);
            }
            boolean z5 = i;
            int i42 = fl0Var.b & 7;
            if (i42 > 0) {
                while (i42 < i17) {
                    fl0Var.a(z5);
                    i42++;
                    z5 = 0;
                }
            }
            int e2 = i40 - fl0Var.e();
            for (int i43 = 0; i43 < e2; i43++) {
                fl0Var.b((i43 & 1) == 0 ? jq7.L3 : 17, i17);
            }
            if (fl0Var.b != i5) {
                throw new s50("Bits size does not equal capacity");
            }
            int i44 = 0;
            for (glf glfVar : glfVarArr) {
                i44 += glfVar.a;
            }
            if (fl0Var.e() != i40) {
                throw new s50("Number of bits and data bytes does not match");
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
                    throw new s50("Block ID too large");
                }
                int i50 = i37 % i44;
                int i51 = i44 - i50;
                int i52 = i37 / i44;
                int i53 = i40 / i44;
                int i54 = i53 + 1;
                int i55 = i52 - i53;
                int i56 = (i52 + 1) - i54;
                if (i55 != i56) {
                    throw new s50("EC bytes mismatch");
                }
                if (i44 != i51 + i50) {
                    throw new s50("RS blocks mismatch");
                }
                if (i37 != ((i54 + i56) * i50) + ((i53 + i55) * i51)) {
                    throw new s50("Total bytes mismatch");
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
                        if (fl0Var.d(i58)) {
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
                new lq8(uv4.l).t(iArr3, i66);
                byte[] bArr2 = new byte[i66];
                int i68 = 0;
                while (i68 < i66) {
                    int[] iArr4 = iArr3;
                    bArr2[i68] = (byte) iArr4[i57 + i68];
                    i68++;
                    iArr3 = iArr4;
                }
                arrayList2.add(new am0(bArr, bArr2));
                i47 = Math.max(i47, i57);
                i48 = Math.max(i48, i66);
                i46 += iArr[0];
                i45 = i59 + 1;
                i44 = i65;
                i2 = 1;
            }
            if (i40 != i46) {
                throw new s50("Data bytes does not match offset");
            }
            fl0 fl0Var6 = new fl0();
            for (int i69 = 0; i69 < i47; i69++) {
                int size2 = arrayList2.size();
                int i70 = 0;
                while (i70 < size2) {
                    Object obj2 = arrayList2.get(i70);
                    i70++;
                    byte[] bArr3 = ((am0) obj2).a;
                    if (i69 < bArr3.length) {
                        fl0Var6.b(bArr3[i69], 8);
                    }
                }
            }
            for (int i71 = 0; i71 < i48; i71++) {
                int size3 = arrayList2.size();
                int i72 = 0;
                while (i72 < size3) {
                    Object obj3 = arrayList2.get(i72);
                    i72++;
                    byte[] bArr4 = ((am0) obj3).b;
                    if (i71 < bArr4.length) {
                        fl0Var6.b(bArr4[i71], 8);
                    }
                }
            }
            if (i37 != fl0Var6.e()) {
                StringBuilder m = dja.m(i37, "Interleaving error: ", " and ");
                m.append(fl0Var6.e());
                m.append(" differ.");
                throw new s50(m.toString());
            }
            hm6 hm6Var = new hm6();
            hm6Var.b = -1;
            hm6Var.d = g44Var;
            hm6Var.c = oh7Var2;
            hm6Var.e = hlfVar2;
            int i73 = (hlfVar2.a << 2) + 17;
            wz0 wz0Var = new wz0(i73, i73);
            y24 y24Var5 = y24.s;
            if (abstractMap.containsKey(y24Var5)) {
                i7 = Integer.parseInt(abstractMap.get(y24Var5).toString());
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
                    hog.a(fl0Var6, g44Var, hlfVar2, i76, wz0Var);
                    int i77 = 0;
                    int a8 = k3i.a(wz0Var, false) + k3i.a(wz0Var, true);
                    byte[][] bArr5 = (byte[][]) wz0Var.d;
                    int i78 = 0;
                    int i79 = 0;
                    while (true) {
                        i8 = wz0Var.c;
                        int i80 = i8 - 1;
                        i9 = wz0Var.b;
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
            hm6Var.b = i7;
            hog.a(fl0Var6, g44Var, hlfVar2, i7, wz0Var);
            hm6Var.f = wz0Var;
            return hm6Var;
        }
        forName = charset2;
        oh7 oh7Var4 = oh7.d;
        char c6 = 2;
        y24 y24Var42 = y24.r;
        oh7 oh7Var22 = oh7.h;
        int i172 = 8;
        if (z2) {
        }
        vsg vsgVar2 = hlfVar2.c[g44Var.ordinal()];
        int i372 = hlfVar2.d;
        int i382 = vsgVar2.a;
        glf[] glfVarArr2 = (glf[]) vsgVar2.b;
        length = glfVarArr2.length;
        i4 = i;
        int i392 = i4;
        while (i4 < length) {
        }
        int i402 = i372 - (i392 * i382);
        i5 = i402 << 3;
        if (fl0Var.b <= i5) {
        }
    }

    public static boolean c(String str) {
        Charset charset = oab.b;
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

    public static boolean d(int i, hlf hlfVar, g44 g44Var) {
        int i2 = hlfVar.d;
        vsg vsgVar = hlfVar.c[g44Var.ordinal()];
        byte b2 = vsgVar.a;
        int i3 = 0;
        for (glf glfVar : (glf[]) vsgVar.b) {
            i3 += glfVar.a;
        }
        return i2 - (i3 * b2) >= (i + 7) / 8;
    }
}
