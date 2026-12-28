// default package

import android.graphics.RectF;
import android.os.Build;
import android.os.IInterface;
import android.os.Parcel;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.ViewGroup;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.FileInputStream;
import java.lang.reflect.Array;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class kl2 implements yga, ps2, dye, hd2, p22, k50, ky2, wbf, e1g, an0, oya {
    public final /* synthetic */ byte a;
    public static final kl2 b = new kl2(1);
    public static final kl2 c = new kl2(2);
    public static final kl2 d = new kl2(3);
    public static final rha e = new rha(null, null, null, null, null);
    public static final /* synthetic */ kl2 f = new kl2(5);
    public static final kl2 h = new kl2(6);
    public static final kl2 n = new kl2(7);
    public static final kl2 r = new kl2(8);
    public static final kl2 s = new kl2(9);
    public static final /* synthetic */ kl2 w = new kl2(10);
    public static final kl2 x = new kl2(11);
    public static final kl2 y = new kl2(12);
    public static final /* synthetic */ kl2 H = new kl2(13);

    public kl2() {
        this.a = (byte) 19;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static byte[][] L5(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static void P5(String str) {
        if (str == null || str.length() == 0) {
            throw new y60("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
        }
        if (str.startsWith("sk_")) {
            throw new y60("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
    }

    public static void T5(vpg vpgVar, te6 te6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        synchronized (vpgVar.G) {
            log logVar = (log) vpgVar.G.remove(te6Var);
            if (logVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            sc4 sc4Var = null;
            logVar.b.j().b = null;
            if (z) {
                yoh yohVar = vpgVar.B;
                sc4[] sc4VarArr = yohVar == null ? null : yohVar.b;
                if (sc4VarArr != null) {
                    int length = sc4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        sc4 sc4Var2 = sc4VarArr[i];
                        if ("location_updates_with_callback".equals(sc4Var2.a)) {
                            sc4Var = sc4Var2;
                            break;
                        }
                        i++;
                    }
                    if (sc4Var != null && sc4Var.b() >= 1) {
                        b5i b5iVar = (b5i) vpgVar.k();
                        hmg hmgVar = new hmg(Boolean.TRUE, taskCompletionSource);
                        Parcel R = b5iVar.R();
                        int i2 = xig.a;
                        R.writeInt(1);
                        int r2 = wwh.r(R, 20293);
                        wwh.q(R, 1, 4);
                        R.writeInt(2);
                        wwh.f(R, 3, logVar);
                        wwh.s(R, r2);
                        xig.c(R, hmgVar);
                        b5iVar.V(R, 89);
                    }
                }
                b5i b5iVar2 = (b5i) vpgVar.k();
                tmg tmgVar = new tmg(taskCompletionSource);
                int i3 = log.c;
                IInterface queryLocalInterface = logVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                IInterface l9iVar = queryLocalInterface instanceof bdi ? (bdi) queryLocalInterface : new l9i(logVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                IInterface queryLocalInterface2 = tmgVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                IInterface xjhVar = queryLocalInterface2 instanceof huh ? (huh) queryLocalInterface2 : new xjh(tmgVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                Parcel R2 = b5iVar2.R();
                int i4 = xig.a;
                R2.writeInt(1);
                int r3 = wwh.r(R2, 20293);
                wwh.q(R2, 1, 4);
                R2.writeInt(2);
                wwh.f(R2, 5, l9iVar.asBinder());
                wwh.f(R2, 6, xjhVar.asBinder());
                wwh.s(R2, r3);
                b5iVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    public static ol0 d(byte[][] bArr, int i) {
        if (i < 0) {
            ji6.l(emb.j(i, "Negative margin is not allowed: "));
            return null;
        }
        long j = i << 1;
        long length = bArr[0].length + j;
        long length2 = bArr.length + j;
        if (length > 2147483647L || length2 > 2147483647L) {
            ji6.l(emb.j(i, "Margin too large: "));
            return null;
        }
        int i2 = (int) length2;
        ol0 ol0Var = new ol0((int) length, i2);
        Arrays.fill(ol0Var.d, 0);
        int i3 = (i2 - i) - 1;
        int i4 = 0;
        while (i4 < bArr.length) {
            byte[] bArr2 = bArr[i4];
            for (int i5 = 0; i5 < bArr[0].length; i5++) {
                if (bArr2[i5] == 1) {
                    ol0Var.d(i5 + i, i3);
                }
            }
            i4++;
            i3--;
        }
        return ol0Var;
    }

    @Override // hd2
    public final void A(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override // ky2
    public final boolean A0() {
        return false;
    }

    @Override // hd2
    public final boolean A1(od2 od2Var, tub tubVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // hd2
    public final void B1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final boolean C0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // ky2
    public final boolean C1() {
        return false;
    }

    @Override // oya
    public final StackTraceElement[] D(StackTraceElement[] stackTraceElementArr) {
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

    @Override // an0
    public final int D0() {
        return 0;
    }

    @Override // hd2
    public final void D1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void E(od2 od2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final boolean E1() {
        byte b2 = this.a;
        return false;
    }

    @Override // hd2
    public final void F(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override // ky2
    public final boolean F0() {
        return false;
    }

    @Override // k50
    public final int F1(int i, int i2, int i3) {
        return (i2 == 6 ? k50.l : i2 > i3 ? k50.i : i2 < i3 ? k50.j : k50.k).F1(i, i2, i3);
    }

    @Override // hd2
    public final void G0(od2 od2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void G1(od2 od2Var, es0 es0Var) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void H(od2 od2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void H0(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override // ky2
    public final boolean I() {
        return false;
    }

    @Override // k50
    public final void I0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        (i == 6 ? k50.l : i > i2 ? k50.i : i < i2 ? k50.j : k50.k).I0(shortBuffer, i, shortBuffer2, i2);
    }

    @Override // hd2
    public final void I1() {
        byte b2 = this.a;
    }

    @Override // hd2
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    @Override // ky2
    public final boolean J0(TLRPC.Document document) {
        return false;
    }

    @Override // hd2
    public final boolean J1(nn nnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // hd2
    public final void K(od2 od2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // p22
    public final boolean K1() {
        return false;
    }

    @Override // hd2
    public final boolean L() {
        byte b2 = this.a;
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
    
        j38.b(r3, 1, r1, r7, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0365, code lost:
    
        r3 = r3 + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0352, code lost:
    
        j38.a(1, r1, r5, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0358, code lost:
    
        if (r25 == false) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x035a, code lost:
    
        j38.b(r3, r2, r14, r7, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0362, code lost:
    
        r14 = 1;
        r26 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x035e, code lost:
    
        j38.a(r0.length, r14, r5, r0);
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
    @Override // e1g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ol0 L0(String str, ah0 ah0Var, EnumMap enumMap) {
        int i;
        n64 n64Var;
        int i2;
        nw3 lv2Var;
        yl1 a;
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
        if (ah0Var != ah0.c) {
            ji6.j(ah0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        n64 n64Var2 = n64.d;
        boolean parseBoolean = enumMap.containsKey(n64Var2) ? Boolean.parseBoolean(enumMap.get(n64Var2).toString()) : false;
        n64 n64Var3 = n64.e;
        if (enumMap.containsKey(n64Var3)) {
            String obj = enumMap.get(n64Var3).toString();
            if (obj == null) {
                i1g.h("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    ji6.l("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                n64Var = n64.f;
                if (enumMap.containsKey(n64Var)) {
                    enumMap.get(n64Var).getClass();
                    wte.g();
                    return null;
                }
                n64 n64Var4 = n64.c;
                if (enumMap.containsKey(n64Var4)) {
                    i2 = Integer.parseInt(enumMap.get(n64Var4).toString());
                    if (i2 < 0) {
                        ji6.l(emb.j(i2, "Negative margin is not allowed: "));
                        return null;
                    }
                } else {
                    i2 = 30;
                }
                n64 n64Var5 = n64.a;
                int parseInt = enumMap.containsKey(n64Var5) ? Integer.parseInt(enumMap.get(n64Var5).toString()) : 2;
                n64 n64Var6 = n64.b;
                Charset forName = enumMap.containsKey(n64Var6) ? Charset.forName(enumMap.get(n64Var6).toString()) : null;
                n64 n64Var7 = n64.h;
                boolean z5 = enumMap.containsKey(n64Var7) && Boolean.parseBoolean(enumMap.get(n64Var7).toString());
                String str4 = "Error correction level must be between 0 and 8!";
                if (parseInt < 0 || parseInt > 8) {
                    ji6.l("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i14 = 1 << (parseInt + 1);
                byte[] bArr = j38.a;
                if (str.isEmpty()) {
                    throw new y50("Empty message not allowed");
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
                            throw new y50(emb.k(sb, i16, " - Consider specifying Compaction.AUTO instead of Compaction.TEXT"));
                        }
                        i16++;
                        c4 = '\n';
                    }
                } else if (4 == i) {
                    for (int i17 = 0; i17 < str.length(); i17++) {
                        char charAt3 = str.charAt(i17);
                        if (!j38.h(charAt3)) {
                            StringBuilder sb2 = new StringBuilder("Non-encodable character detected: ");
                            sb2.append(charAt3);
                            sb2.append(" (Unicode: ");
                            sb2.append((int) charAt3);
                            sb2.append(") at position #");
                            throw new y50(emb.k(sb2, i17, " - Consider specifying Compaction.AUTO instead of Compaction.NUMERIC"));
                        }
                    }
                }
                if (forName == null && !z5) {
                    for (int i18 = 0; i18 < str.length(); i18++) {
                        if (str.charAt(i18) > 255) {
                            throw new y50("Non-encodable character detected: " + str.charAt(i18) + " (Unicode: " + ((int) str.charAt(i18)) + ") at position #" + i18 + " - Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                        }
                    }
                }
                StringBuilder sb3 = new StringBuilder(str.length());
                if (z5) {
                    lv2Var = i == 4 ? new lv2(str, (byte) 2) : new p77(str, forName);
                } else {
                    lv2Var = new lv2(str, (byte) 2);
                    Charset charset = j38.e;
                    if (forName == null) {
                        forName = charset;
                    } else if (!charset.equals(forName) && (a = yl1.a(forName)) != null) {
                        j38.e(a.a[0], sb3);
                    }
                }
                int length = lv2Var.length();
                int F = vs8.F(i);
                int i19 = 1;
                if (F != 1) {
                    if (F == 2) {
                        z = parseBoolean;
                        str2 = "Error correction level must be between 0 and 8!";
                        if (z5) {
                            j38.b(0, lv2Var.length(), 0, lv2Var, sb3);
                        } else {
                            byte[] bytes = lv2Var.toString().getBytes(forName);
                            i19 = 1;
                            j38.a(bytes.length, 1, sb3, bytes);
                        }
                    } else if (F != 3) {
                        int i20 = 0;
                        int i21 = 0;
                        int i22 = 0;
                        loop2: while (i20 < length) {
                            while (i20 < length) {
                                if (lv2Var.l(i20)) {
                                    j38.e(lv2Var.k(i20), sb3);
                                    i20++;
                                } else {
                                    int length2 = lv2Var.length();
                                    if (i20 < length2) {
                                        int i23 = i15;
                                        for (int i24 = i20; i24 < length2 && !lv2Var.l(i24) && j38.h(lv2Var.charAt(i24)); i24++) {
                                            i23++;
                                        }
                                        i8 = i23;
                                    } else {
                                        i8 = i15;
                                    }
                                    if (i8 >= 13) {
                                        sb3.append((char) 902);
                                        j38.c(lv2Var, i20, i8, sb3);
                                        i20 += i8;
                                        z3 = parseBoolean;
                                        z4 = z5;
                                        str3 = str4;
                                        i9 = i15;
                                        i22 = 2;
                                    } else {
                                        int length3 = lv2Var.length();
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
                                                if (i25 >= length3 || lv2Var.l(i25) || !j38.h(lv2Var.charAt(i25))) {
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
                                                if (lv2Var.l(i25) || ((charAt = lv2Var.charAt(i25)) != '\t' && charAt != '\n' && charAt != '\r' && (charAt < ' ' || charAt > '~'))) {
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
                                            int length4 = lv2Var.length();
                                            int i27 = i20;
                                            while (true) {
                                                if (i27 >= length4) {
                                                    str3 = str4;
                                                    break;
                                                }
                                                int i28 = i27;
                                                str3 = str4;
                                                int i29 = i15;
                                                while (i29 < 13 && !lv2Var.l(i28) && j38.h(lv2Var.charAt(i28)) && (i28 = i27 + (i29 = i29 + 1)) < length4) {
                                                }
                                                if (i29 >= 13) {
                                                    break;
                                                }
                                                if (newEncoder != null && !newEncoder.canEncode(lv2Var.charAt(i27))) {
                                                    char charAt4 = lv2Var.charAt(i27);
                                                    throw new y50("Non-encodable character detected: " + charAt4 + " (Unicode: " + ((int) charAt4) + ')');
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
                                            int d2 = j38.d(i20, i10, i12, lv2Var, sb3);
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
                        j38.c(lv2Var, 0, length, sb3);
                    }
                    i19 = 1;
                } else {
                    z = parseBoolean;
                    str2 = "Error correction level must be between 0 and 8!";
                    j38.d(0, length, 0, lv2Var, sb3);
                }
                String sb4 = sb3.toString();
                int length5 = sb4.length();
                if (length5 + i14 + i19 > 928) {
                    throw new y50("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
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
                            throw new y50("Unable to fit message in columns");
                        }
                        int i39 = iArr2[c2];
                        int i40 = iArr2[c3];
                        if (i39 * i40 > j) {
                            throw new y50("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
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
                            ji6.l(str2);
                            return null;
                        }
                        char[] cArr = new char[i14];
                        int length6 = sb6.length();
                        for (int i44 = 0; i44 < length6; i44++) {
                            int i45 = i14 - 1;
                            int charAt5 = (sb6.charAt(i44) + cArr[i45]) % 929;
                            while (true) {
                                iArr = oeg.a;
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
                        bh0 bh0Var = new bh0();
                        bh0Var.d = new ch0[i40];
                        for (int i47 = 0; i47 < i40; i47++) {
                            ((ch0[]) bh0Var.d)[i47] = new ch0(((i39 + 4) * 17) + 1);
                        }
                        bh0Var.c = i39 * 17;
                        bh0Var.b = i40;
                        bh0Var.a = -1;
                        String concat = sb6.concat(sb8);
                        int i48 = 0;
                        int i49 = 0;
                        while (i48 < i40) {
                            int i50 = i48 % 3;
                            bh0Var.a++;
                            jeg.a(130728, 17, bh0Var.b());
                            if (i50 == 0) {
                                i5 = (i48 / 3) * 30;
                                i3 = vs8.h(i40, 1, 3, i5);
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
                                int[][] iArr3 = jeg.a;
                                jeg.a(iArr3[i50][i3], 17, bh0Var.b());
                                int i53 = i49;
                                for (i7 = 0; i7 < i39; i7++) {
                                    jeg.a(iArr3[i50][concat.charAt(i53)], 17, bh0Var.b());
                                    i53++;
                                }
                                if (z) {
                                    jeg.a(iArr3[i50][i4], 17, bh0Var.b());
                                    jeg.a(260649, 18, bh0Var.b());
                                } else {
                                    jeg.a(260649, 1, bh0Var.b());
                                }
                                i48++;
                                i49 = i53;
                            }
                            i4 = i6 + i5;
                            int[][] iArr32 = jeg.a;
                            jeg.a(iArr32[i50][i3], 17, bh0Var.b());
                            int i532 = i49;
                            while (i7 < i39) {
                            }
                            if (z) {
                            }
                            i48++;
                            i49 = i532;
                        }
                        byte[][] d3 = bh0Var.d(1, 4);
                        if (d3[0].length < d3.length) {
                            d3 = L5(d3);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int min = Math.min(0 / d3[0].length, 0 / d3.length);
                        if (min <= 1) {
                            return d(d3, i2);
                        }
                        byte[][] d4 = bh0Var.d(min, min << 2);
                        if (z2) {
                            d4 = L5(d4);
                        }
                        return d(d4, i2);
                    }
                }
                c2 = 0;
                c3 = 1;
                if (iArr2 != null) {
                }
            }
            i = 0;
            n64Var = n64.f;
            if (enumMap.containsKey(n64Var)) {
            }
        }
        i = 1;
        n64Var = n64.f;
        if (enumMap.containsKey(n64Var)) {
        }
    }

    @Override // hd2
    public final boolean L1(od2 od2Var, qzc qzcVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // wbf
    public final void M0(boolean z, float[] fArr) {
        r60 r60Var = aje.X4;
        if (r60Var == null) {
            r60Var = new r60();
            aje.X4 = r60Var;
        }
        r60Var.d(z, fArr);
    }

    @Override // an0
    public final int M1() {
        return 0;
    }

    @Override // hd2
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override // hd2
    public final void N1(od2 od2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void O(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override // an0
    public final int O0() {
        return 0;
    }

    @Override // hd2
    public final void O1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final int P(od2 od2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // hd2
    public final void P0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void P1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void Q(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override // an0
    public final float Q0() {
        return -1.0f;
    }

    @Override // hd2
    public final om8 Q1() {
        byte b2 = this.a;
        return null;
    }

    @Override // hd2
    public final hw1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override // an0
    public final float R0() {
        return -1.0f;
    }

    @Override // hd2
    public final void R1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void S0(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final boolean S1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // hd2
    public final void T(xa7 xa7Var) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void T0(od2 od2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // wbf
    public final boolean U() {
        r60 r60Var = aje.X4;
        if (r60Var == null) {
            r60Var = new r60();
            aje.X4 = r60Var;
        }
        return r60Var.i != null;
    }

    @Override // hd2
    public final boolean U0(od2 od2Var, nsc nscVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // hd2
    public final void U1(od2 od2Var, dc8 dc8Var) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void V0(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void V1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final String W0(od2 od2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // hd2
    public final void W1(od2 od2Var, qzc qzcVar, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void X(int i) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final boolean X1(xa7 xa7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // hd2
    public final boolean Y() {
        byte b2 = this.a;
        return false;
    }

    @Override // hd2
    public final void Y0(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void Y1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final CharacterStyle Z(od2 od2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // ky2
    public final String Z0(boolean z) {
        return null;
    }

    @Override // hd2
    public final boolean Z1(od2 od2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // ky2
    public final long a() {
        return 0L;
    }

    @Override // p22
    public final boolean a0() {
        return false;
    }

    @Override // hd2
    public final boolean a1(od2 od2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // ky2
    public final boolean a2(TLRPC.Document document) {
        return false;
    }

    @Override // dye
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // ky2
    public final boolean b() {
        return false;
    }

    @Override // hd2
    public final boolean b0() {
        byte b2 = this.a;
        return false;
    }

    @Override // hd2
    public final void b1() {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void b2(od2 od2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final boolean c() {
        byte b2 = this.a;
        return false;
    }

    @Override // hd2
    public final void c0(od2 od2Var, tub tubVar, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void c1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void d0(xa7 xa7Var) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void d1(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void d2() {
        byte b2 = this.a;
    }

    @Override // ky2
    public final boolean e() {
        return false;
    }

    @Override // hd2
    public final void e0(String str) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void e1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void e2(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override // yga
    public final Object f() {
        return e;
    }

    @Override // hd2
    public final void f0(od2 od2Var, int i) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void f1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void f2(od2 od2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // ky2
    public final TLRPC.TL_messageMediaPoll g() {
        return null;
    }

    @Override // hd2
    public final void g1(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final boolean g2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // yga
    public final void h(Object obj, q3f q3fVar) {
        byte[] bytes = m36.d.b(rha.Companion.serializer(), (rha) obj).getBytes(zl1.a);
        bytes.getClass();
        q3fVar.a.write(bytes);
    }

    @Override // hd2
    public final void h0(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final boolean h2(od2 od2Var, xa7 xa7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // ky2
    public final boolean i(TLRPC.Document document) {
        return false;
    }

    @Override // hd2
    public final boolean i0(od2 od2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // ky2
    public final boolean i1() {
        return false;
    }

    @Override // hd2
    public final void i2() {
        byte b2 = this.a;
    }

    @Override // hd2
    public final boolean j() {
        byte b2 = this.a;
        return true;
    }

    @Override // hd2
    public final void j1(od2 od2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // ky2
    public final Boolean j2(TLRPC.Document document) {
        return null;
    }

    @Override // p22
    public final void k(o1 o1Var) {
        o1Var.run();
    }

    @Override // hd2
    public final void k0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void k1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final dhe k2() {
        byte b2 = this.a;
        return null;
    }

    @Override // an0
    public final int l() {
        return 0;
    }

    @Override // an0
    public final int l0() {
        return 0;
    }

    @Override // ky2
    public final g16 l1(ViewGroup viewGroup) {
        return null;
    }

    @Override // hd2
    public final void l2(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override // ky2
    public final boolean m() {
        return false;
    }

    @Override // hd2
    public final void m0(od2 od2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final boolean m1(od2 od2Var, nsc nscVar, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // ky2
    public final boolean m2() {
        return true;
    }

    @Override // hd2
    public final void n() {
        byte b2 = this.a;
    }

    @Override // ky2
    public final boolean n0() {
        return true;
    }

    @Override // hd2
    public final boolean n1() {
        byte b2 = this.a;
        return false;
    }

    @Override // ky2
    public final TLRPC.PollAnswer o() {
        return null;
    }

    @Override // yga
    public final Object o0(FileInputStream fileInputStream) {
        try {
            m36 m36Var = m36.d;
            String str = new String(ntg.b(fileInputStream), zl1.a);
            dm5 dm5Var = m36Var.b;
            return (rha) m36Var.a(rha.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new uz2("Cannot parse session configs", e2);
        }
    }

    @Override // hd2
    public final /* synthetic */ boolean o1(xa7 xa7Var) {
        byte b2 = this.a;
        return mq1.a(xa7Var);
    }

    @Override // hd2
    public final void p(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final boolean p1(od2 od2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // ky2
    public final boolean q() {
        return true;
    }

    @Override // hd2
    public final void r(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // ps2
    public final Object r0(un2 un2Var) {
        switch (this.a) {
            case 5:
                return new ep7(un2Var.K(dp7.class));
            default:
                return new dp7(un2Var.e(opg.class));
        }
    }

    @Override // ky2
    public final boolean s() {
        return true;
    }

    @Override // hd2
    public final void s0(od2 od2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void s1(od2 od2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void t() {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void t0() {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void t1(ta7 ta7Var) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void u(od2 od2Var, efc efcVar) {
        byte b2 = this.a;
    }

    @Override // an0
    public final float u1() {
        return 0.0f;
    }

    @Override // ky2
    public final boolean v(int i) {
        return false;
    }

    @Override // hd2
    public final boolean v0(od2 od2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // an0
    public final int v1() {
        return 0;
    }

    @Override // hd2
    public final String w(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // hd2
    public final void w0(od2 od2Var, long j) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final boolean x0(od2 od2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // hd2
    public final void x1(od2 od2Var, int i) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final int y0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // hd2
    public final void y1(od2 od2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // hd2
    public final void z(od2 od2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // ky2
    public final xa7 z0() {
        return null;
    }

    @Override // hd2
    public final void z1(od2 od2Var, j2d j2dVar, String str, boolean z) {
        byte b2 = this.a;
        e21.u(od2Var.getContext(), str);
    }

    public /* synthetic */ kl2(byte b2) {
        this.a = b2;
    }

    private final void C2() {
    }

    private final void C5() {
    }

    private final void D2() {
    }

    private final void D5() {
    }

    private final void E2() {
    }

    private final void E5() {
    }

    private final void I5() {
    }

    private final void J5() {
    }

    private final void K3() {
    }

    private final void K5() {
    }

    private final void L3() {
    }

    private final void M3() {
    }

    private final void Q5() {
    }

    private final void R5() {
    }

    private final void S5() {
    }

    private final void t2() {
    }

    private final void u2() {
    }

    private final void v2() {
    }

    private final void x4() {
    }

    private final void y4() {
    }

    private final void z4() {
    }

    @Override // p22
    public final void B0() {
    }

    @Override // ky2
    public final void H1() {
    }

    @Override // ky2
    public final void S() {
    }

    @Override // ky2
    public final void T1() {
    }

    @Override // ky2
    public final void V() {
    }

    @Override // p22
    public final void p0() {
    }

    private final void A2(od2 od2Var) {
    }

    private final void A3(od2 od2Var) {
    }

    private final void B2(od2 od2Var) {
    }

    private final void B3(od2 od2Var) {
    }

    private final void C3(od2 od2Var) {
    }

    private final void D3(od2 od2Var) {
    }

    private final void F2(od2 od2Var) {
    }

    private final void F5(int i) {
    }

    private final void G2(od2 od2Var) {
    }

    private final void G5(int i) {
    }

    private final void H2(od2 od2Var) {
    }

    private final void H5(int i) {
    }

    private final void J4(String str) {
    }

    private final void K4(String str) {
    }

    private final void L2(od2 od2Var) {
    }

    private final void L4(String str) {
    }

    private final void M2(od2 od2Var) {
    }

    private final void M5(xa7 xa7Var) {
    }

    private final void N2(od2 od2Var) {
    }

    private final void N5(xa7 xa7Var) {
    }

    private final void O5(xa7 xa7Var) {
    }

    private final void S4(od2 od2Var) {
    }

    private final void T4(od2 od2Var) {
    }

    private final void U2(od2 od2Var) {
    }

    private final void U4(od2 od2Var) {
    }

    private final void V2(od2 od2Var) {
    }

    private final void W2(od2 od2Var) {
    }

    private final void X2(ta7 ta7Var) {
    }

    private final void Y2(ta7 ta7Var) {
    }

    private final void Y4(od2 od2Var) {
    }

    private final void Z2(ta7 ta7Var) {
    }

    private final void Z3(od2 od2Var) {
    }

    private final void Z4(od2 od2Var) {
    }

    private final void a3(od2 od2Var) {
    }

    private final void a4(od2 od2Var) {
    }

    private final void a5(od2 od2Var) {
    }

    private final void b3(od2 od2Var) {
    }

    private final void b4(od2 od2Var) {
    }

    private final void b5(xa7 xa7Var) {
    }

    private final void c3(od2 od2Var) {
    }

    private final void c5(xa7 xa7Var) {
    }

    private final void d5(xa7 xa7Var) {
    }

    private final void e5(od2 od2Var) {
    }

    private final void f5(od2 od2Var) {
    }

    private final void g3(od2 od2Var) {
    }

    private final void g5(od2 od2Var) {
    }

    private final void h3(od2 od2Var) {
    }

    private final void i3(od2 od2Var) {
    }

    private final void i4(od2 od2Var) {
    }

    private final void j4(od2 od2Var) {
    }

    private final void k4(od2 od2Var) {
    }

    private final void k5(od2 od2Var) {
    }

    private final void l4(od2 od2Var) {
    }

    private final void l5(od2 od2Var) {
    }

    private final void m3(od2 od2Var) {
    }

    private final void m4(od2 od2Var) {
    }

    private final void m5(od2 od2Var) {
    }

    private final void n3(od2 od2Var) {
    }

    private final void n4(od2 od2Var) {
    }

    private final void o3(od2 od2Var) {
    }

    private final void o4(od2 od2Var) {
    }

    private final void p4(od2 od2Var) {
    }

    private final void q4(od2 od2Var) {
    }

    private final void u4(od2 od2Var) {
    }

    private final void v4(od2 od2Var) {
    }

    private final void w2(od2 od2Var) {
    }

    private final void w4(od2 od2Var) {
    }

    private final void x2(od2 od2Var) {
    }

    private final void y2(od2 od2Var) {
    }

    private final void y3(od2 od2Var) {
    }

    private final void z2(od2 od2Var) {
    }

    private final void z3(od2 od2Var) {
    }

    @Override // ky2
    public final void B(String str) {
    }

    @Override // ky2
    public final void E0(TLRPC.Document document) {
    }

    @Override // ky2
    public final void G(TLRPC.Document document) {
    }

    @Override // p22
    public final void K0(Object obj) {
    }

    @Override // ky2
    public final void M(TLRPC.Document document) {
    }

    @Override // p22
    public final void W(qzc qzcVar) {
    }

    @Override // ky2
    public final void X0(TLRPC.Document document) {
    }

    @Override // ky2
    public final void c2(String str) {
    }

    @Override // ky2
    public final void g0(TLRPC.Document document) {
    }

    @Override // ky2
    public final void h1(TLRPC.Document document) {
    }

    @Override // ky2
    public final void q1(ofa ofaVar) {
    }

    @Override // ky2
    public final void u0(String str) {
    }

    private final void H3(od2 od2Var, int i) {
    }

    private final void I2(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void I3(od2 od2Var, int i) {
    }

    private final void J2(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void J3(od2 od2Var, int i) {
    }

    private final void K2(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void M4(od2 od2Var, long j) {
    }

    private final void N4(od2 od2Var, long j) {
    }

    private final void O4(od2 od2Var, long j) {
    }

    private final void c4(String str, String str2) {
    }

    private final void d3(od2 od2Var, es0 es0Var) {
    }

    private final void d4(String str, String str2) {
    }

    private final void e3(od2 od2Var, es0 es0Var) {
    }

    private final void e4(String str, String str2) {
    }

    private final void f3(od2 od2Var, es0 es0Var) {
    }

    private final void h5(od2 od2Var, dc8 dc8Var) {
    }

    private final void i5(od2 od2Var, dc8 dc8Var) {
    }

    private final void j3(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void j5(od2 od2Var, dc8 dc8Var) {
    }

    private final void k3(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void l3(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void n5(od2 od2Var, boolean z) {
    }

    private final void p5(od2 od2Var, boolean z) {
    }

    private final void q2(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void r2(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void r5(od2 od2Var, boolean z) {
    }

    private final void s2(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void s3(od2 od2Var, int i) {
    }

    private final void t3(od2 od2Var, int i) {
    }

    private final void t5(od2 od2Var, boolean z) {
    }

    private final void u3(od2 od2Var, int i) {
    }

    private final void v3(od2 od2Var, efc efcVar) {
    }

    private final void v5(od2 od2Var, boolean z) {
    }

    private final void w3(od2 od2Var, efc efcVar) {
    }

    private final void x3(od2 od2Var, efc efcVar) {
    }

    private final void x5(od2 od2Var, boolean z) {
    }

    @Override // ky2
    public final void j0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ky2
    public final void w1(Object obj, Object obj2) {
    }

    @Override // ky2
    public final void y(x7c x7cVar, boolean z) {
    }

    private final void A4(od2 od2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void B4(od2 od2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void C4(od2 od2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void N3(od2 od2Var, float f2, float f3) {
    }

    private final void O3(od2 od2Var, float f2, float f3) {
    }

    private final void P3(od2 od2Var, float f2, float f3) {
    }

    private final void R2(od2 od2Var, TLObject tLObject, boolean z) {
    }

    private final void S2(od2 od2Var, TLObject tLObject, boolean z) {
    }

    private final void T2(od2 od2Var, TLObject tLObject, boolean z) {
    }

    private final void V4(od2 od2Var, float f2, float f3) {
    }

    private final void W4(od2 od2Var, float f2, float f3) {
    }

    private final void X4(od2 od2Var, float f2, float f3) {
    }

    private final void f4(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void g4(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void h4(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void n2(od2 od2Var, float f2, float f3) {
    }

    private final void o2(od2 od2Var, float f2, float f3) {
    }

    private final void o5(od2 od2Var, boolean z, boolean z2) {
    }

    private final void p2(od2 od2Var, float f2, float f3) {
    }

    private final void p3(od2 od2Var, int i, int i2) {
    }

    private final void q3(od2 od2Var, int i, int i2) {
    }

    private final void q5(od2 od2Var, boolean z, boolean z2) {
    }

    private final void r3(od2 od2Var, int i, int i2) {
    }

    private final void r4(od2 od2Var, float f2, float f3) {
    }

    private final void s4(od2 od2Var, float f2, float f3) {
    }

    private final void s5(od2 od2Var, boolean z, boolean z2) {
    }

    private final void t4(od2 od2Var, float f2, float f3) {
    }

    private final void u5(od2 od2Var, boolean z, boolean z2) {
    }

    private final void w5(od2 od2Var, boolean z, boolean z2) {
    }

    private final void y5(od2 od2Var, boolean z, boolean z2) {
    }

    @Override // ky2
    public final void C(CharSequence charSequence, String str, av1 av1Var) {
    }

    private final void D4(od2 od2Var, qzc qzcVar, float f2, float f3) {
    }

    private final void E3(od2 od2Var, float f2, float f3, boolean z) {
    }

    private final void E4(od2 od2Var, qzc qzcVar, float f2, float f3) {
    }

    private final void F3(od2 od2Var, float f2, float f3, boolean z) {
    }

    private final void F4(od2 od2Var, qzc qzcVar, float f2, float f3) {
    }

    private final void G3(od2 od2Var, float f2, float f3, boolean z) {
    }

    private final void G4(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    private final void H4(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    private final void I4(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    private final void Q3(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void R3(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void S3(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void P4(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void Q4(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void R4(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void T3(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void U3(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void V3(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void W3(od2 od2Var, int i, float f2, float f3, boolean z) {
    }

    private final void X3(od2 od2Var, int i, float f2, float f3, boolean z) {
    }

    private final void Y3(od2 od2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // ky2
    public final void q0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    private final void O2(od2 od2Var, tub tubVar, int i, float f2, float f3, boolean z) {
    }

    private final void P2(od2 od2Var, tub tubVar, int i, float f2, float f3, boolean z) {
    }

    private final void Q2(od2 od2Var, tub tubVar, int i, float f2, float f3, boolean z) {
    }

    @Override // ky2
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }

    @Override // p22
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void A5(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void B5(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void z5(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override // p22
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
