// default package

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import android.webkit.WebView;
import java.lang.reflect.Array;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fh5 implements tw2, f8g, eq2, olh, y40, l50, my8, unf, lcg, rm0, voa, gb2, tu7, ml1 {
    public static fh5 I;
    public final /* synthetic */ byte a;
    public static final /* synthetic */ fh5 b = new fh5(1);
    public static final String[] c = new String[0];
    public static final fh5 d = new fh5(3);
    public static final /* synthetic */ fh5 e = new fh5(4);
    public static final fh5 f = new fh5(5);
    public static final fh5 h = new fh5(6);
    public static final fh5 n = new fh5(7);
    public static final fh5 r = new fh5(8);
    public static final fh5 s = new fh5(9);
    public static final fh5 w = new fh5(10);
    public static final fh5 x = new fh5(11);
    public static final fh5 y = new fh5(12);
    public static final fh5 H = new fh5(13);

    public /* synthetic */ fh5(byte b2) {
        this.a = b2;
    }

    public static gl0 j(byte[][] bArr, int i) {
        if (i < 0) {
            ld6.l(dja.j(i, "Negative margin is not allowed: "));
            return null;
        }
        long j = i << 1;
        long length = bArr[0].length + j;
        long length2 = bArr.length + j;
        if (length > 2147483647L || length2 > 2147483647L) {
            ld6.l(dja.j(i, "Margin too large: "));
            return null;
        }
        int i2 = (int) length2;
        gl0 gl0Var = new gl0((int) length, i2);
        Arrays.fill(gl0Var.d, 0);
        int i3 = (i2 - i) - 1;
        int i4 = 0;
        while (i4 < bArr.length) {
            byte[] bArr2 = bArr[i4];
            for (int i5 = 0; i5 < bArr[0].length; i5++) {
                if (bArr2[i5] == 1) {
                    gl0Var.d(i5 + i, i3);
                }
            }
            i4++;
            i3--;
        }
        return gl0Var;
    }

    public static byte[][] y(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    @Override // gb2
    public final boolean A0() {
        return false;
    }

    @Override // ml1
    public final e B() {
        return null;
    }

    @Override // gb2
    public final boolean B2(long j) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:172:0x02f0, code lost:
    
        r2 = r2 - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0327, code lost:
    
        if (r2 != 0) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0329, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x032a, code lost:
    
        if (r25 == false) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x032c, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x033e, code lost:
    
        if (r0 != null) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0340, code lost:
    
        if (r2 == 1) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0346, code lost:
    
        r14 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0348, code lost:
    
        if (r14 != 0) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x034a, code lost:
    
        r1 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x034c, code lost:
    
        if (r25 == false) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x034e, code lost:
    
        ay7.b(r3, 1, r1, r7, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0365, code lost:
    
        r3 = r3 + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0352, code lost:
    
        ay7.a(1, r1, r5, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0358, code lost:
    
        if (r25 == false) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x035a, code lost:
    
        ay7.b(r3, r2, r14, r7, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0362, code lost:
    
        r14 = 1;
        r26 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x035e, code lost:
    
        ay7.a(r0.length, r14, r5, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0356, code lost:
    
        r14 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0344, code lost:
    
        if (r0.length != 1) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x032f, code lost:
    
        r0 = r7.subSequence(r3, r3 + r2).toString().getBytes(r13);
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x05a0 A[LOOP:16: B:307:0x059e->B:308:0x05a0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0664  */
    @Override // lcg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gl0 C(String str, tg0 tg0Var, EnumMap enumMap) {
        int i;
        y24 y24Var;
        int i2;
        ot3 za4Var;
        zk1 a;
        boolean z;
        String str2;
        long j;
        char c2;
        char c3;
        boolean z2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int[][] iArr;
        int i8;
        boolean z3;
        boolean z4;
        int i9;
        int i10;
        String str3;
        int i11;
        int i12;
        int i13;
        char charAt;
        if (tg0Var != tg0.c) {
            ld6.i(tg0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        y24 y24Var2 = y24.d;
        boolean parseBoolean = enumMap.containsKey(y24Var2) ? Boolean.parseBoolean(enumMap.get(y24Var2).toString()) : false;
        y24 y24Var3 = y24.e;
        if (enumMap.containsKey(y24Var3)) {
            String obj = enumMap.get(y24Var3).toString();
            if (obj == null) {
                tag.j("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    ld6.l("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                y24Var = y24.f;
                if (enumMap.containsKey(y24Var)) {
                    enumMap.get(y24Var).getClass();
                    o7f.e();
                    return null;
                }
                y24 y24Var4 = y24.c;
                if (enumMap.containsKey(y24Var4)) {
                    i2 = Integer.parseInt(enumMap.get(y24Var4).toString());
                    if (i2 < 0) {
                        ld6.l(dja.j(i2, "Negative margin is not allowed: "));
                        return null;
                    }
                } else {
                    i2 = 30;
                }
                y24 y24Var5 = y24.a;
                int parseInt = enumMap.containsKey(y24Var5) ? Integer.parseInt(enumMap.get(y24Var5).toString()) : 2;
                y24 y24Var6 = y24.b;
                Charset forName = enumMap.containsKey(y24Var6) ? Charset.forName(enumMap.get(y24Var6).toString()) : null;
                y24 y24Var7 = y24.h;
                boolean z5 = enumMap.containsKey(y24Var7) && Boolean.parseBoolean(enumMap.get(y24Var7).toString());
                String str4 = "Error correction level must be between 0 and 8!";
                if (parseInt < 0 || parseInt > 8) {
                    ld6.l("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i14 = 1 << (parseInt + 1);
                byte[] bArr = ay7.a;
                if (str.isEmpty()) {
                    throw new s50("Empty message not allowed");
                }
                int i15 = 0;
                char c4 = '\n';
                if (2 == i) {
                    int i16 = 0;
                    while (i16 < str.length()) {
                        char charAt2 = str.charAt(i16);
                        if (charAt2 != '\t' && charAt2 != c4 && charAt2 != '\r' && (charAt2 < ' ' || charAt2 > '~')) {
                            StringBuilder sb = new StringBuilder("Non-encodable character detected: ");
                            sb.append(charAt2);
                            sb.append(" (Unicode: ");
                            sb.append((int) charAt2);
                            sb.append(") at position #");
                            throw new s50(dja.k(sb, i16, " - Consider specifying Compaction.AUTO instead of Compaction.TEXT"));
                        }
                        i16++;
                        c4 = '\n';
                    }
                } else if (4 == i) {
                    for (int i17 = 0; i17 < str.length(); i17++) {
                        char charAt3 = str.charAt(i17);
                        if (!ay7.h(charAt3)) {
                            StringBuilder sb2 = new StringBuilder("Non-encodable character detected: ");
                            sb2.append(charAt3);
                            sb2.append(" (Unicode: ");
                            sb2.append((int) charAt3);
                            sb2.append(") at position #");
                            throw new s50(dja.k(sb2, i17, " - Consider specifying Compaction.AUTO instead of Compaction.NUMERIC"));
                        }
                    }
                }
                if (forName == null && !z5) {
                    for (int i18 = 0; i18 < str.length(); i18++) {
                        if (str.charAt(i18) > 255) {
                            throw new s50("Non-encodable character detected: " + str.charAt(i18) + " (Unicode: " + ((int) str.charAt(i18)) + ") at position #" + i18 + " - Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                        }
                    }
                }
                StringBuilder sb3 = new StringBuilder(str.length());
                if (z5) {
                    za4Var = i == 4 ? new za4(str, (byte) 1) : new se3(str, forName);
                } else {
                    za4Var = new za4(str, (byte) 1);
                    Charset charset = ay7.e;
                    if (forName == null) {
                        forName = charset;
                    } else if (!charset.equals(forName) && (a = zk1.a(forName)) != null) {
                        ay7.e(a.a[0], sb3);
                    }
                }
                int length = za4Var.length();
                int F = qm8.F(i);
                int i19 = 1;
                if (F != 1) {
                    if (F == 2) {
                        z = parseBoolean;
                        str2 = "Error correction level must be between 0 and 8!";
                        if (z5) {
                            ay7.b(0, za4Var.length(), 0, za4Var, sb3);
                        } else {
                            byte[] bytes = za4Var.toString().getBytes(forName);
                            i19 = 1;
                            ay7.a(bytes.length, 1, sb3, bytes);
                        }
                    } else if (F != 3) {
                        int i20 = 0;
                        int i21 = 0;
                        int i22 = 0;
                        loop2: while (i20 < length) {
                            while (i20 < length) {
                                if (za4Var.o(i20)) {
                                    ay7.e(za4Var.d(i20), sb3);
                                    i20++;
                                } else {
                                    int length2 = za4Var.length();
                                    if (i20 < length2) {
                                        int i23 = i15;
                                        for (int i24 = i20; i24 < length2 && !za4Var.o(i24) && ay7.h(za4Var.charAt(i24)); i24++) {
                                            i23++;
                                        }
                                        i8 = i23;
                                    } else {
                                        i8 = i15;
                                    }
                                    if (i8 >= 13) {
                                        sb3.append((char) 902);
                                        ay7.c(za4Var, i20, i8, sb3);
                                        i20 += i8;
                                        z3 = parseBoolean;
                                        z4 = z5;
                                        str3 = str4;
                                        i9 = i15;
                                        i22 = 2;
                                    } else {
                                        int length3 = za4Var.length();
                                        z3 = parseBoolean;
                                        int i25 = i20;
                                        while (true) {
                                            z4 = z5;
                                            i9 = i21;
                                            if (i25 >= length3) {
                                                break;
                                            }
                                            int i26 = i15;
                                            while (true) {
                                                i13 = 13;
                                                if (i26 >= 13) {
                                                    break;
                                                }
                                                if (i25 >= length3 || za4Var.o(i25) || !ay7.h(za4Var.charAt(i25))) {
                                                    break;
                                                }
                                                i26++;
                                                i25++;
                                            }
                                            i13 = 13;
                                            if (i26 >= i13) {
                                                i10 = (i25 - i20) - i26;
                                                break;
                                            }
                                            if (i26 <= 0) {
                                                if (za4Var.o(i25) || ((charAt = za4Var.charAt(i25)) != '\t' && charAt != '\n' && charAt != '\r' && (charAt < ' ' || charAt > '~'))) {
                                                    break;
                                                }
                                                i25++;
                                            }
                                            z5 = z4;
                                            i21 = i9;
                                        }
                                        i10 = i25 - i20;
                                        if (i10 < 5 && i8 != length) {
                                            Charset charset2 = z4 ? null : forName;
                                            CharsetEncoder newEncoder = charset2 == null ? null : charset2.newEncoder();
                                            int length4 = za4Var.length();
                                            int i27 = i20;
                                            while (true) {
                                                if (i27 >= length4) {
                                                    str3 = str4;
                                                    break;
                                                }
                                                int i28 = i27;
                                                str3 = str4;
                                                int i29 = i15;
                                                while (i29 < 13 && !za4Var.o(i28) && ay7.h(za4Var.charAt(i28)) && (i28 = i27 + (i29 = i29 + 1)) < length4) {
                                                }
                                                if (i29 >= 13) {
                                                    break;
                                                }
                                                if (newEncoder != null && !newEncoder.canEncode(za4Var.charAt(i27))) {
                                                    char charAt4 = za4Var.charAt(i27);
                                                    throw new s50("Non-encodable character detected: " + charAt4 + " (Unicode: " + ((int) charAt4) + ')');
                                                }
                                                i27++;
                                                str4 = str3;
                                            }
                                        } else {
                                            str3 = str4;
                                            i11 = i22;
                                            if (i11 != 0) {
                                                sb3.append((char) 900);
                                                i12 = 0;
                                                i11 = 0;
                                            } else {
                                                i12 = i9;
                                            }
                                            int d2 = ay7.d(i20, i10, i12, za4Var, sb3);
                                            i20 += i10;
                                            i9 = d2;
                                        }
                                        i22 = i11;
                                    }
                                    parseBoolean = z3;
                                    z5 = z4;
                                    i21 = i9;
                                    str4 = str3;
                                    i15 = 0;
                                }
                            }
                            break loop2;
                        }
                        z = parseBoolean;
                        str2 = str4;
                    } else {
                        z = parseBoolean;
                        str2 = "Error correction level must be between 0 and 8!";
                        sb3.append((char) 902);
                        ay7.c(za4Var, 0, length, sb3);
                    }
                    i19 = 1;
                } else {
                    z = parseBoolean;
                    str2 = "Error correction level must be between 0 and 8!";
                    ay7.d(0, length, 0, za4Var, sb3);
                }
                String sb4 = sb3.toString();
                int length5 = sb4.length();
                if (length5 + i14 + i19 > 928) {
                    throw new s50("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
                }
                float f2 = 0.0f;
                int i30 = 2;
                int[] iArr2 = null;
                int i31 = 2;
                while (i31 <= 30 && i31 <= 30) {
                    int i32 = length5 + 1 + i14;
                    int i33 = i32 / i31;
                    int i34 = i33 + 1;
                    if (i31 * i34 < i32 + i31) {
                        i33 = i34;
                    }
                    if (i33 < 3) {
                        j = 928;
                        break;
                    }
                    if (i33 <= 30 && i33 <= 90 && i31 * i33 <= 928) {
                        float f3 = (((i31 * 17) + 69) * 0.357f) / (i33 * 2.0f);
                        if (iArr2 == null || Math.abs(f3 - 3.0f) <= Math.abs(f2 - 3.0f)) {
                            iArr2 = new int[]{i31, i33};
                            f2 = f3;
                        }
                    }
                    int i35 = i31;
                    i31++;
                    i30 = i35;
                }
                j = 928;
                i31 = i30;
                if (iArr2 == null) {
                    int i36 = length5 + 1 + i14;
                    int i37 = i36 / i31;
                    int i38 = i37 + 1;
                    if (i31 * i38 < i36 + i31) {
                        i37 = i38;
                    }
                    if (i37 < 3) {
                        c2 = 0;
                        c3 = 1;
                        iArr2 = new int[]{2, 3};
                        if (iArr2 != null) {
                            throw new s50("Unable to fit message in columns");
                        }
                        int i39 = iArr2[c2];
                        int i40 = iArr2[c3];
                        if (i39 * i40 > j) {
                            throw new s50("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
                        }
                        int i41 = (i39 * i40) - i14 > length5 + 1 ? (r5 - length5) - 1 : 0;
                        int i42 = length5 + i41 + 1;
                        StringBuilder sb5 = new StringBuilder(i42);
                        sb5.append((char) i42);
                        sb5.append(sb4);
                        for (int i43 = 0; i43 < i41; i43++) {
                            sb5.append((char) 900);
                        }
                        String sb6 = sb5.toString();
                        if (parseInt < 0 || parseInt > 8) {
                            ld6.l(str2);
                            return null;
                        }
                        char[] cArr = new char[i14];
                        int length6 = sb6.length();
                        for (int i44 = 0; i44 < length6; i44++) {
                            int i45 = i14 - 1;
                            int charAt5 = (sb6.charAt(i44) + cArr[i45]) % 929;
                            while (true) {
                                iArr = npg.a;
                                if (i45 >= 1) {
                                    cArr[i45] = (char) ((cArr[i45 - 1] + (929 - ((iArr[parseInt][i45] * charAt5) % 929))) % 929);
                                    i45--;
                                }
                            }
                            cArr[0] = (char) ((929 - ((charAt5 * iArr[parseInt][0]) % 929)) % 929);
                        }
                        StringBuilder sb7 = new StringBuilder(i14);
                        for (int i46 = i14 - 1; i46 >= 0; i46--) {
                            char c5 = cArr[i46];
                            if (c5 != 0) {
                                cArr[i46] = (char) (929 - c5);
                            }
                            sb7.append(cArr[i46]);
                        }
                        String sb8 = sb7.toString();
                        ug0 ug0Var = new ug0();
                        ug0Var.d = new vg0[i40];
                        for (int i47 = 0; i47 < i40; i47++) {
                            ((vg0[]) ug0Var.d)[i47] = new vg0(((i39 + 4) * 17) + 1);
                        }
                        ug0Var.c = i39 * 17;
                        ug0Var.b = i40;
                        ug0Var.a = -1;
                        String concat = sb6.concat(sb8);
                        int i48 = 0;
                        int i49 = 0;
                        while (i48 < i40) {
                            int i50 = i48 % 3;
                            ug0Var.a++;
                            mpg.a(130728, 17, ug0Var.b());
                            if (i50 == 0) {
                                i5 = (i48 / 3) * 30;
                                i3 = qm8.h(i40, 1, 3, i5);
                                i6 = i39 - 1;
                            } else if (i50 == 1) {
                                i5 = (i48 / 3) * 30;
                                int i51 = i40 - 1;
                                i3 = (i51 % 3) + (parseInt * 3) + i5;
                                i6 = i51 / 3;
                            } else {
                                int i52 = (i48 / 3) * 30;
                                i3 = (i39 - 1) + i52;
                                i4 = ((i40 - 1) % 3) + (parseInt * 3) + i52;
                                int[][] iArr3 = mpg.a;
                                mpg.a(iArr3[i50][i3], 17, ug0Var.b());
                                int i53 = i49;
                                for (i7 = 0; i7 < i39; i7++) {
                                    mpg.a(iArr3[i50][concat.charAt(i53)], 17, ug0Var.b());
                                    i53++;
                                }
                                if (z) {
                                    mpg.a(iArr3[i50][i4], 17, ug0Var.b());
                                    mpg.a(260649, 18, ug0Var.b());
                                } else {
                                    mpg.a(260649, 1, ug0Var.b());
                                }
                                i48++;
                                i49 = i53;
                            }
                            i4 = i6 + i5;
                            int[][] iArr32 = mpg.a;
                            mpg.a(iArr32[i50][i3], 17, ug0Var.b());
                            int i532 = i49;
                            while (i7 < i39) {
                            }
                            if (z) {
                            }
                            i48++;
                            i49 = i532;
                        }
                        byte[][] d3 = ug0Var.d(1, 4);
                        if (d3[0].length < d3.length) {
                            d3 = y(d3);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int min = Math.min(0 / d3[0].length, 0 / d3.length);
                        if (min <= 1) {
                            return j(d3, i2);
                        }
                        byte[][] d4 = ug0Var.d(min, min << 2);
                        if (z2) {
                            d4 = y(d4);
                        }
                        return j(d4, i2);
                    }
                }
                c2 = 0;
                c3 = 1;
                if (iArr2 != null) {
                }
            }
            i = 0;
            y24Var = y24.f;
            if (enumMap.containsKey(y24Var)) {
            }
        }
        i = 1;
        y24Var = y24.f;
        if (enumMap.containsKey(y24Var)) {
        }
    }

    @Override // gb2
    public final String D(long j) {
        return null;
    }

    @Override // eq2
    public final Object G(ll2 ll2Var) {
        return new t06((ijh) ll2Var.b(ijh.class), (e54) ll2Var.b(e54.class));
    }

    @Override // unf
    public final boolean H() {
        l60 l60Var = eve.X4;
        if (l60Var == null) {
            l60Var = new l60();
            eve.X4 = l60Var;
        }
        return l60Var.i != null;
    }

    @Override // gb2
    public final boolean I0(nb2 nb2Var, boolean z) {
        return false;
    }

    @Override // gb2
    public final boolean I2(n57 n57Var) {
        return true;
    }

    @Override // gb2
    public final boolean K2(nb2 nb2Var) {
        return false;
    }

    @Override // rm0
    public final float M0() {
        return -1.0f;
    }

    @Override // rm0
    public final float N0() {
        return -1.0f;
    }

    @Override // gb2
    public final boolean O1(nb2 nb2Var, t1d t1dVar, boolean z) {
        return false;
    }

    @Override // gb2
    public final boolean P1() {
        return false;
    }

    @Override // gb2
    public final /* synthetic */ boolean Q1(n57 n57Var) {
        return op1.a(n57Var);
    }

    @Override // rm0
    public final float R0() {
        return 0.0f;
    }

    @Override // gb2
    public final boolean R1(nb2 nb2Var, int i) {
        return false;
    }

    @Override // gb2
    public final boolean S0(nb2 nb2Var, oic oicVar) {
        return false;
    }

    @Override // rm0
    public final int T() {
        return 0;
    }

    @Override // gb2
    public final boolean W2(int i) {
        return false;
    }

    @Override // gb2
    public final boolean X2(nb2 nb2Var, n57 n57Var) {
        return false;
    }

    @Override // gb2
    public final boolean Y0(nb2 nb2Var) {
        return false;
    }

    @Override // gb2
    public final int Z0() {
        return 0;
    }

    @Override // gb2
    public final jt1 Z2() {
        return null;
    }

    @Override // ml1
    public final long a() {
        return 0L;
    }

    @Override // rm0
    public final int a1() {
        return 0;
    }

    @Override // ml1
    public final long b() {
        return 0L;
    }

    @Override // gb2
    public final boolean c() {
        return false;
    }

    @Override // gb2
    public final boolean c0() {
        return false;
    }

    @Override // gb2
    public final void c2(nb2 nb2Var, xcd xcdVar, String str, boolean z) {
        i4h.u(nb2Var.getContext(), str);
    }

    @Override // f8g
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // y40
    public final void d(String str) {
        if (i21.a) {
            xc4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override // gb2
    public final boolean d2(nb2 nb2Var, jlb jlbVar) {
        return false;
    }

    @Override // y40
    public final void e(String str, Throwable th) {
        xc4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override // gb2
    public final boolean e0() {
        return false;
    }

    @Override // tu7
    public final long f(ab3 ab3Var) {
        return -1L;
    }

    @Override // gb2
    public final boolean f1(long j) {
        return false;
    }

    @Override // l50
    public final void g(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            l50.o.g(shortBuffer, i, shortBuffer2, i2, i3);
            return;
        }
        if (i > i2) {
            l50.m.g(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            ld6.l("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override // gb2
    public final int g0() {
        return 0;
    }

    @Override // ny8
    public final Object get() {
        return uye.a;
    }

    @Override // f8g
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // tu7
    public final qy9 h() {
        return new je0(-9223372036854775807L);
    }

    @Override // gb2
    public final int i0(nb2 nb2Var) {
        return 0;
    }

    @Override // gb2
    public final boolean i2() {
        return false;
    }

    public final void k(d34 d34Var) {
        d34Var.a(tii.class, rth.a);
        d34Var.a(zpi.class, ibi.a);
        d34Var.a(wii.class, uth.a);
        d34Var.a(dji.class, guh.a);
        d34Var.a(yii.class, auh.a);
        d34Var.a(bji.class, kuh.a);
        d34Var.a(xei.class, nmh.a);
        d34Var.a(uei.class, imh.a);
        d34Var.a(chi.class, prh.a);
        d34Var.a(xoi.class, a9i.a);
        d34Var.a(sei.class, cmh.a);
        d34Var.a(qei.class, xlh.a);
        d34Var.a(lli.class, m1i.a);
        d34Var.a(dri.class, fqh.a);
        d34Var.a(rgi.class, rqh.a);
        d34Var.a(jgi.class, zph.a);
        d34Var.a(mli.class, s1i.a);
        d34Var.a(uoi.class, m8i.a);
        d34Var.a(voi.class, r8i.a);
        d34Var.a(soi.class, i8i.a);
        d34Var.a(lji.class, xvh.a);
        d34Var.a(bri.class, zhh.a);
        d34Var.a(mji.class, bwh.a);
        d34Var.a(zli.class, g3i.a);
        d34Var.a(omi.class, p3i.a);
        d34Var.a(cmi.class, m3i.a);
        d34Var.a(bmi.class, j3i.a);
        d34Var.a(dei.class, p5i.a);
        d34Var.a(cni.class, t5i.a);
        d34Var.a(fni.class, a6i.a);
        d34Var.a(dni.class, v5i.a);
        d34Var.a(kji.class, tvh.a);
        d34Var.a(gni.class, g6i.a);
        d34Var.a(ini.class, i6i.a);
        d34Var.a(jni.class, m6i.a);
        d34Var.a(lni.class, r6i.a);
        d34Var.a(rni.class, e7i.a);
        d34Var.a(pni.class, i7i.a);
        d34Var.a(ani.class, o4i.a);
        d34Var.a(khi.class, osh.a);
        d34Var.a(xmi.class, y4i.a);
        d34Var.a(vmi.class, s4i.a);
        d34Var.a(ymi.class, l5i.a);
        d34Var.a(woi.class, v8i.a);
        d34Var.a(iqi.class, cci.a);
        d34Var.a(xpe.class, pjh.a);
        d34Var.a(kdi.class, sih.a);
        d34Var.a(vci.class, kih.a);
        d34Var.a(odi.class, xih.a);
        d34Var.a(vdi.class, ckh.a);
        d34Var.a(rdi.class, wjh.a);
        d34Var.a(xdi.class, ikh.a);
        d34Var.a(aei.class, okh.a);
        d34Var.a(cei.class, tkh.a);
        d34Var.a(eei.class, alh.a);
        d34Var.a(gei.class, elh.a);
        d34Var.a(c7h.class, dhh.a);
        d34Var.a(p7h.class, phh.a);
        d34Var.a(i7h.class, khh.a);
        d34Var.a(ghi.class, esh.a);
        d34Var.a(zei.class, tmh.a);
        d34Var.a(sxg.class, y7h.a);
        d34Var.a(mxg.class, d8h.a);
        d34Var.a(egi.class, bph.a);
        d34Var.a(byg.class, j8h.a);
        d34Var.a(xxg.class, o8h.a);
        d34Var.a(b1h.class, oah.a);
        d34Var.a(d0h.class, rah.a);
        d34Var.a(myg.class, s8h.a);
        d34Var.a(gyg.class, x8h.a);
        d34Var.a(e2h.class, sbh.a);
        d34Var.a(b2h.class, hch.a);
        d34Var.a(b3h.class, ddh.a);
        d34Var.a(u2h.class, idh.a);
        d34Var.a(w6h.class, rgh.a);
        d34Var.a(f6h.class, xgh.a);
        d34Var.a(n3h.class, odh.a);
        d34Var.a(h3h.class, udh.a);
        d34Var.a(y3h.class, zdh.a);
        d34Var.a(r3h.class, gfh.a);
        d34Var.a(tqi.class, j9i.a);
        d34Var.a(kqi.class, ymh.a);
        d34Var.a(pqi.class, nvh.a);
        d34Var.a(oqi.class, gvh.a);
        d34Var.a(mqi.class, jqh.a);
        d34Var.a(sqi.class, h9i.a);
        d34Var.a(qqi.class, f9i.a);
        d34Var.a(uqi.class, u9i.a);
        d34Var.a(nqi.class, vrh.a);
        d34Var.a(ari.class, jci.a);
        d34Var.a(yqi.class, nci.a);
        d34Var.a(wqi.class, fci.a);
        d34Var.a(zoi.class, z9i.a);
        d34Var.a(ehi.class, ash.a);
        d34Var.a(mhi.class, tsh.a);
        d34Var.a(uci.class, eih.a);
        d34Var.a(sgi.class, wqh.a);
        d34Var.a(ihi.class, ish.a);
        d34Var.a(ggi.class, sph.a);
        d34Var.a(dfi.class, lnh.a);
        d34Var.a(ffi.class, rnh.a);
        d34Var.a(afi.class, gnh.a);
        d34Var.a(ifi.class, wnh.a);
        d34Var.a(zng.class, dvh.a);
        d34Var.a(gji.class, ouh.a);
        d34Var.a(gxg.class, u7h.a);
        d34Var.a(dqi.class, rbi.a);
        d34Var.a(gqi.class, xbi.a);
        d34Var.a(eqi.class, ubi.a);
        d34Var.a(rci.class, uhh.a);
        d34Var.a(oei.class, tlh.a);
        d34Var.a(lei.class, nlh.a);
        d34Var.a(jei.class, ilh.a);
        d34Var.a(hli.class, w0i.a);
        d34Var.a(beh.class, g1i.a);
        d34Var.a(jli.class, c1i.a);
        d34Var.a(jt5.class, dah.a);
        d34Var.a(tzg.class, kah.a);
        d34Var.a(oli.class, v1i.a);
        d34Var.a(sli.class, l2i.a);
        d34Var.a(pli.class, b2i.a);
        d34Var.a(rli.class, h2i.a);
        d34Var.a(l1h.class, wah.a);
        d34Var.a(h1h.class, cbh.a);
        d34Var.a(fpi.class, qai.a);
        d34Var.a(epi.class, nai.a);
        d34Var.a(aqi.class, lbi.a);
        d34Var.a(bqi.class, obi.a);
        d34Var.a(pmi.class, w3i.a);
        d34Var.a(umi.class, k4i.a);
        d34Var.a(rmi.class, a4i.a);
        d34Var.a(smi.class, e4i.a);
        d34Var.a(wgi.class, jrh.a);
        d34Var.a(n2h.class, och.a);
        d34Var.a(i2h.class, uch.a);
        d34Var.a(ugi.class, drh.a);
        d34Var.a(lgi.class, nqh.a);
        d34Var.a(uli.class, q2i.a);
        d34Var.a(yli.class, b3i.a);
        d34Var.a(wli.class, x2i.a);
        d34Var.a(x1h.class, fbh.a);
        d34Var.a(t1h.class, mbh.a);
        d34Var.a(ski.class, qyh.a);
        d34Var.a(uki.class, uyh.a);
        d34Var.a(vki.class, yyh.a);
        d34Var.a(fzg.class, l9h.a);
        d34Var.a(zyg.class, q9h.a);
        d34Var.a(dki.class, byh.a);
        d34Var.a(eki.class, gyh.a);
        d34Var.a(rki.class, myh.a);
        d34Var.a(uyg.class, b9h.a);
        d34Var.a(pyg.class, g9h.a);
        d34Var.a(xki.class, dzh.a);
        d34Var.a(yki.class, fzh.a);
        d34Var.a(ali.class, jzh.a);
        d34Var.a(bli.class, mzh.a);
        d34Var.a(y9.class, u9h.a);
        d34Var.a(kzg.class, z9h.a);
        d34Var.a(bpi.class, fai.a);
        d34Var.a(api.class, hai.a);
        d34Var.a(ohi.class, ysh.a);
        d34Var.a(thi.class, ith.a);
        d34Var.a(qhi.class, dth.a);
        d34Var.a(vhi.class, mth.a);
        d34Var.a(sni.class, m7i.a);
        d34Var.a(uni.class, r7i.a);
        d34Var.a(w4h.class, wfh.a);
        d34Var.a(p4h.class, agh.a);
        d34Var.a(gpi.class, uai.a);
        d34Var.a(mni.class, u6i.a);
        d34Var.a(oni.class, z6i.a);
        d34Var.a(j4h.class, lfh.a);
        d34Var.a(c4h.class, pfh.a);
        d34Var.a(cpi.class, jai.a);
        d34Var.a(bki.class, lwh.a);
        d34Var.a(aki.class, wxh.a);
        d34Var.a(vji.class, kxh.a);
        d34Var.a(uji.class, exh.a);
        d34Var.a(xji.class, nxh.a);
        d34Var.a(yji.class, sxh.a);
        d34Var.a(tji.class, axh.a);
        d34Var.a(oji.class, gwh.a);
        d34Var.a(rji.class, wwh.a);
        d34Var.a(qji.class, rwh.a);
        d34Var.a(eli.class, o0i.a);
        d34Var.a(rfi.class, qoh.a);
        d34Var.a(dli.class, g0i.a);
        d34Var.a(gli.class, r0i.a);
        d34Var.a(ofi.class, moh.a);
        d34Var.a(ufi.class, voh.a);
        d34Var.a(yoi.class, w9i.a);
        d34Var.a(wni.class, v7i.a);
        d34Var.a(mpi.class, fbi.a);
        d34Var.a(koi.class, f8i.a);
        d34Var.a(hoi.class, z7i.a);
        d34Var.a(jpi.class, yai.a);
        d34Var.a(y5h.class, egh.a);
        d34Var.a(o5h.class, lgh.a);
        d34Var.a(kpi.class, bbi.a);
        d34Var.a(mfi.class, coh.a);
    }

    @Override // gb2
    public final tu1 k0() {
        return null;
    }

    @Override // gb2
    public final boolean l() {
        byte b2 = this.a;
        return true;
    }

    @Override // rm0
    public final int l0() {
        return 0;
    }

    @Override // rm0
    public final int m() {
        return 0;
    }

    @Override // ml1
    public final boolean m0(pl1 pl1Var, float f2, float f3) {
        return false;
    }

    @Override // gb2
    public final boolean p0(nb2 nb2Var, boc bocVar) {
        return false;
    }

    @Override // gb2
    public final boolean q2(pn pnVar) {
        return false;
    }

    @Override // rm0
    public final int r0() {
        return 0;
    }

    @Override // unf
    public final void t0(boolean z, float[] fArr) {
        l60 l60Var = eve.X4;
        if (l60Var == null) {
            l60Var = new l60();
            eve.X4 = l60Var;
        }
        l60Var.d(z, fArr);
    }

    @Override // gb2
    public final boolean t1(nb2 nb2Var, t1d t1dVar) {
        return false;
    }

    @Override // gb2
    public final boolean t2(nb2 nb2Var, w8d w8dVar) {
        return false;
    }

    @Override // gb2
    public final String u1(nb2 nb2Var) {
        return null;
    }

    @Override // gb2
    public final boolean v0() {
        return false;
    }

    @Override // f8g
    public final String[] w() {
        return c;
    }

    @Override // gb2
    public final CharacterStyle w0(nb2 nb2Var) {
        return null;
    }

    @Override // rm0
    public final int w1() {
        return 0;
    }

    @Override // voa
    public final StackTraceElement[] x(StackTraceElement[] stackTraceElementArr) {
        int i;
        HashMap hashMap = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i2];
            Integer num = (Integer) hashMap.get(stackTraceElement);
            if (num != null) {
                int intValue = num.intValue();
                int i5 = i2 - intValue;
                if (i2 + i5 <= stackTraceElementArr.length) {
                    for (int i6 = 0; i6 < i5; i6++) {
                        if (stackTraceElementArr[intValue + i6].equals(stackTraceElementArr[i2 + i6])) {
                        }
                    }
                    int intValue2 = i2 - num.intValue();
                    if (i4 < 10) {
                        System.arraycopy(stackTraceElementArr, i2, stackTraceElementArr2, i3, intValue2);
                        i3 += intValue2;
                        i4++;
                    }
                    i = (intValue2 - 1) + i2;
                    hashMap.put(stackTraceElement, Integer.valueOf(i2));
                    i2 = i + 1;
                }
            }
            stackTraceElementArr2[i3] = stackTraceElementArr[i2];
            i3++;
            i4 = 1;
            i = i2;
            hashMap.put(stackTraceElement, Integer.valueOf(i2));
            i2 = i + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i3];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i3);
        return i3 < stackTraceElementArr.length ? stackTraceElementArr3 : stackTraceElementArr;
    }

    @Override // gb2
    public final sg8 z2() {
        return null;
    }

    @Override // olh
    public final xnh zzb(Class cls) {
        if (!hfh.class.isAssignableFrom(cls)) {
            ld6.l("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (xnh) hfh.h(cls.asSubclass(hfh.class)).d(3);
        } catch (Exception e2) {
            o7f.g("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // olh
    public final boolean zzc(Class cls) {
        return hfh.class.isAssignableFrom(cls);
    }

    @Override // gb2
    public final void T2() {
    }

    @Override // gb2
    public final void U0() {
    }

    @Override // gb2
    public final void Y2() {
    }

    @Override // gb2
    public final void p() {
    }

    @Override // gb2
    public final void p2() {
    }

    @Override // gb2
    public final void y1() {
    }

    @Override // gb2
    public final void z() {
    }

    @Override // gb2
    public final void A1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void C0(n57 n57Var) {
    }

    @Override // gb2
    public final void C1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void D2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void E0(String str) {
    }

    @Override // gb2
    public final void H0(nb2 nb2Var) {
    }

    @Override // ml1
    public final void M(long j) {
    }

    @Override // gb2
    public final void M1(nb2 nb2Var) {
    }

    @Override // ml1
    public final void O(cvb cvbVar) {
    }

    @Override // gb2
    public final void P(nb2 nb2Var) {
    }

    @Override // ml1
    public final void R(pl1 pl1Var) {
    }

    @Override // gb2
    public final void U2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void V(nb2 nb2Var) {
    }

    @Override // gb2
    public final void V1(k57 k57Var) {
    }

    @Override // ml1
    public final void W(pl1 pl1Var) {
    }

    @Override // ml1
    public final void X(pl1 pl1Var) {
    }

    @Override // gb2
    public final void a3(nb2 nb2Var) {
    }

    @Override // gb2
    public final void g2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void h0(nb2 nb2Var) {
    }

    @Override // tu7
    public final void i(long j) {
    }

    @Override // gb2
    public final void j0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void j1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void n0(n57 n57Var) {
    }

    @Override // ml1
    public final void o(pl1 pl1Var) {
    }

    @Override // gb2
    public final void r1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void s(nb2 nb2Var) {
    }

    @Override // ml1
    public final void u(pl1 pl1Var) {
    }

    @Override // gb2
    public final void u0(int i) {
    }

    @Override // gb2
    public final void v1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void w2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void x2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void z1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void A(nb2 nb2Var, zdc zdcVar) {
    }

    @Override // gb2
    public final void A2(String str, String str2) {
    }

    @Override // gb2
    public final void E2(nb2 nb2Var, v7c v7cVar) {
    }

    @Override // gb2
    public final void F0(nb2 nb2Var, int i) {
    }

    @Override // ml1
    public final void K(pl1 pl1Var, int i) {
    }

    @Override // gb2
    public final void K0(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // gb2
    public final void U1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void W0(nb2 nb2Var, hu7 hu7Var) {
    }

    @Override // gb2
    public final void X0(nb2 nb2Var, long j) {
    }

    @Override // gb2
    public final void a2(nb2 nb2Var, int i) {
    }

    @Override // gb2
    public final void h1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void j2(nb2 nb2Var, tr0 tr0Var) {
    }

    @Override // gb2
    public final void p1(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ml1
    public final void r(pl1 pl1Var, String str) {
    }

    @Override // gb2
    public final void I(nb2 nb2Var, dsb dsbVar, RectF rectF) {
    }

    @Override // gb2
    public final void K1(nb2 nb2Var, float f2, float f3) {
    }

    @Override // gb2
    public final void L(nb2 nb2Var, float f2, float f3) {
    }

    @Override // gb2
    public final void L0(nb2 nb2Var, int i, int i2) {
    }

    @Override // gb2
    public final void Q2(nb2 nb2Var, float f2, float f3) {
    }

    @Override // gb2
    public final void V2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void b2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void d0(nb2 nb2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // ml1
    public final void f0(pl1 pl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // ml1
    public final void n(n92 n92Var, dsb dsbVar, hbd hbdVar) {
    }

    @Override // gb2
    public final void s1(nb2 nb2Var, float f2, float f3) {
    }

    @Override // ml1
    public final void t(pl1 pl1Var, int i, int i2) {
    }

    @Override // gb2
    public final void v2(nb2 nb2Var, TLObject tLObject, boolean z) {
    }

    @Override // gb2
    public final void F2(nb2 nb2Var, w8d w8dVar, float f2, float f3) {
    }

    @Override // gb2
    public final void O2(nb2 nb2Var, w8d w8dVar, dsb dsbVar, String str) {
    }

    @Override // gb2
    public final void T0(nb2 nb2Var, float f2, float f3, boolean z) {
    }

    @Override // gb2
    public final void q1(nb2 nb2Var, boc bocVar, fec fecVar, int i) {
    }

    @Override // gb2
    public final void F1(nb2 nb2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // gb2
    public final void Z(nb2 nb2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // gb2
    public final void q(nb2 nb2Var, aqc aqcVar, boolean z, float f2, float f3) {
    }

    @Override // ml1
    public final void v(pl1 pl1Var, aqc aqcVar, boolean z, float f2, float f3) {
    }

    @Override // gb2
    public final void B0(nb2 nb2Var, jlb jlbVar, int i, float f2, float f3, boolean z) {
    }

    @Override // gb2
    public final void e2(n57 n57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
