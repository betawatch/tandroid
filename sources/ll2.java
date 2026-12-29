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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ll2 implements sia, qs2, g1f, id2, q22, k50, my2, sff, z4g, an0, j0b {
    public final /* synthetic */ byte a;
    public static final ll2 b = new ll2(1);
    public static final ll2 c = new ll2(2);
    public static final ll2 d = new ll2(3);
    public static final lja e = new lja(null, null, null, null, null);
    public static final /* synthetic */ ll2 f = new ll2(5);
    public static final ll2 h = new ll2(6);
    public static final ll2 n = new ll2(7);
    public static final ll2 r = new ll2(8);
    public static final ll2 s = new ll2(9);
    public static final /* synthetic */ ll2 w = new ll2(10);
    public static final ll2 x = new ll2(11);
    public static final ll2 y = new ll2(12);
    public static final /* synthetic */ ll2 H = new ll2(13);

    public ll2() {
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

    public static void T5(qtg qtgVar, xe6 xe6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        synchronized (qtgVar.G) {
            esg esgVar = (esg) qtgVar.G.remove(xe6Var);
            if (esgVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            tc4 tc4Var = null;
            esgVar.b.j().b = null;
            if (z) {
                ssh sshVar = qtgVar.B;
                tc4[] tc4VarArr = sshVar == null ? null : sshVar.b;
                if (tc4VarArr != null) {
                    int length = tc4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        tc4 tc4Var2 = tc4VarArr[i];
                        if ("location_updates_with_callback".equals(tc4Var2.a)) {
                            tc4Var = tc4Var2;
                            break;
                        }
                        i++;
                    }
                    if (tc4Var != null && tc4Var.b() >= 1) {
                        u8i u8iVar = (u8i) qtgVar.k();
                        bqg bqgVar = new bqg(Boolean.TRUE, taskCompletionSource);
                        Parcel R = u8iVar.R();
                        int i2 = rmg.a;
                        R.writeInt(1);
                        int r2 = n0i.r(R, 20293);
                        n0i.q(R, 1, 4);
                        R.writeInt(2);
                        n0i.f(R, 3, esgVar);
                        n0i.s(R, r2);
                        rmg.c(R, bqgVar);
                        u8iVar.V(R, 89);
                    }
                }
                u8i u8iVar2 = (u8i) qtgVar.k();
                nqg nqgVar = new nqg(taskCompletionSource);
                int i3 = esg.c;
                IInterface queryLocalInterface = esgVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                IInterface ediVar = queryLocalInterface instanceof vgi ? (vgi) queryLocalInterface : new edi(esgVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                IInterface queryLocalInterface2 = nqgVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                IInterface rnhVar = queryLocalInterface2 instanceof byh ? (byh) queryLocalInterface2 : new rnh(nqgVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                Parcel R2 = u8iVar2.R();
                int i4 = rmg.a;
                R2.writeInt(1);
                int r3 = n0i.r(R2, 20293);
                n0i.q(R2, 1, 4);
                R2.writeInt(2);
                n0i.f(R2, 5, ediVar.asBinder());
                n0i.f(R2, 6, rnhVar.asBinder());
                n0i.s(R2, r3);
                u8iVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    public static ol0 d(byte[][] bArr, int i) {
        if (i < 0) {
            ej6.j(mob.j(i, "Negative margin is not allowed: "));
            return null;
        }
        long j = i << 1;
        long length = bArr[0].length + j;
        long length2 = bArr.length + j;
        if (length > 2147483647L || length2 > 2147483647L) {
            ej6.j(mob.j(i, "Margin too large: "));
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

    @Override // id2
    public final void A(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override // my2
    public final boolean A0() {
        return false;
    }

    @Override // id2
    public final boolean A1(pd2 pd2Var, bxb bxbVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // id2
    public final void B1(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // id2
    public final boolean C0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // my2
    public final boolean C1() {
        return false;
    }

    @Override // j0b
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

    @Override // id2
    public final void D1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void E(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // id2
    public final boolean E1() {
        byte b2 = this.a;
        return false;
    }

    @Override // id2
    public final void F(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override // my2
    public final boolean F0() {
        return false;
    }

    @Override // k50
    public final int F1(int i, int i2, int i3) {
        return (i2 == 6 ? k50.l : i2 > i3 ? k50.i : i2 < i3 ? k50.j : k50.k).F1(i, i2, i3);
    }

    @Override // my2
    public final boolean G() {
        return false;
    }

    @Override // id2
    public final void G0(pd2 pd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void G1(pd2 pd2Var, es0 es0Var) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void H(pd2 pd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void H0(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override // k50
    public final void I0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        (i == 6 ? k50.l : i > i2 ? k50.i : i < i2 ? k50.j : k50.k).I0(shortBuffer, i, shortBuffer2, i2);
    }

    @Override // id2
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    @Override // my2
    public final boolean J0(TLRPC.Document document) {
        return false;
    }

    @Override // id2
    public final void J1() {
        byte b2 = this.a;
    }

    @Override // id2
    public final void K(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // id2
    public final boolean K1(nn nnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // id2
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
    
        a58.b(r3, 1, r1, r7, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0365, code lost:
    
        r3 = r3 + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0352, code lost:
    
        a58.a(1, r1, r5, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0358, code lost:
    
        if (r25 == false) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x035a, code lost:
    
        a58.b(r3, r2, r14, r7, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0362, code lost:
    
        r14 = 1;
        r26 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x035e, code lost:
    
        a58.a(r0.length, r14, r5, r0);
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
    @Override // z4g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ol0 L0(String str, ah0 ah0Var, EnumMap enumMap) {
        int i;
        o64 o64Var;
        int i2;
        ow3 mv2Var;
        zl1 a;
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
            ej6.i(ah0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        o64 o64Var2 = o64.d;
        boolean parseBoolean = enumMap.containsKey(o64Var2) ? Boolean.parseBoolean(enumMap.get(o64Var2).toString()) : false;
        o64 o64Var3 = o64.e;
        if (enumMap.containsKey(o64Var3)) {
            String obj = enumMap.get(o64Var3).toString();
            if (obj == null) {
                i3g.j("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    ej6.j("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                o64Var = o64.f;
                if (enumMap.containsKey(o64Var)) {
                    enumMap.get(o64Var).getClass();
                    cze.e();
                    return null;
                }
                o64 o64Var4 = o64.c;
                if (enumMap.containsKey(o64Var4)) {
                    i2 = Integer.parseInt(enumMap.get(o64Var4).toString());
                    if (i2 < 0) {
                        ej6.j(mob.j(i2, "Negative margin is not allowed: "));
                        return null;
                    }
                } else {
                    i2 = 30;
                }
                o64 o64Var5 = o64.a;
                int parseInt = enumMap.containsKey(o64Var5) ? Integer.parseInt(enumMap.get(o64Var5).toString()) : 2;
                o64 o64Var6 = o64.b;
                Charset forName = enumMap.containsKey(o64Var6) ? Charset.forName(enumMap.get(o64Var6).toString()) : null;
                o64 o64Var7 = o64.h;
                boolean z5 = enumMap.containsKey(o64Var7) && Boolean.parseBoolean(enumMap.get(o64Var7).toString());
                String str4 = "Error correction level must be between 0 and 8!";
                if (parseInt < 0 || parseInt > 8) {
                    ej6.j("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i14 = 1 << (parseInt + 1);
                byte[] bArr = a58.a;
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
                            throw new y50(mob.k(sb, i16, " - Consider specifying Compaction.AUTO instead of Compaction.TEXT"));
                        }
                        i16++;
                        c4 = '\n';
                    }
                } else if (4 == i) {
                    for (int i17 = 0; i17 < str.length(); i17++) {
                        char charAt3 = str.charAt(i17);
                        if (!a58.h(charAt3)) {
                            StringBuilder sb2 = new StringBuilder("Non-encodable character detected: ");
                            sb2.append(charAt3);
                            sb2.append(" (Unicode: ");
                            sb2.append((int) charAt3);
                            sb2.append(") at position #");
                            throw new y50(mob.k(sb2, i17, " - Consider specifying Compaction.AUTO instead of Compaction.NUMERIC"));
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
                    mv2Var = i == 4 ? new mv2(str, (byte) 2) : new v87(str, forName);
                } else {
                    mv2Var = new mv2(str, (byte) 2);
                    Charset charset = a58.e;
                    if (forName == null) {
                        forName = charset;
                    } else if (!charset.equals(forName) && (a = zl1.a(forName)) != null) {
                        a58.e(a.a[0], sb3);
                    }
                }
                int length = mv2Var.length();
                int F = nu8.F(i);
                int i19 = 1;
                if (F != 1) {
                    if (F == 2) {
                        z = parseBoolean;
                        str2 = "Error correction level must be between 0 and 8!";
                        if (z5) {
                            a58.b(0, mv2Var.length(), 0, mv2Var, sb3);
                        } else {
                            byte[] bytes = mv2Var.toString().getBytes(forName);
                            i19 = 1;
                            a58.a(bytes.length, 1, sb3, bytes);
                        }
                    } else if (F != 3) {
                        int i20 = 0;
                        int i21 = 0;
                        int i22 = 0;
                        loop2: while (i20 < length) {
                            while (i20 < length) {
                                if (mv2Var.l(i20)) {
                                    a58.e(mv2Var.k(i20), sb3);
                                    i20++;
                                } else {
                                    int length2 = mv2Var.length();
                                    if (i20 < length2) {
                                        int i23 = i15;
                                        for (int i24 = i20; i24 < length2 && !mv2Var.l(i24) && a58.h(mv2Var.charAt(i24)); i24++) {
                                            i23++;
                                        }
                                        i8 = i23;
                                    } else {
                                        i8 = i15;
                                    }
                                    if (i8 >= 13) {
                                        sb3.append((char) 902);
                                        a58.c(mv2Var, i20, i8, sb3);
                                        i20 += i8;
                                        z3 = parseBoolean;
                                        z4 = z5;
                                        str3 = str4;
                                        i9 = i15;
                                        i22 = 2;
                                    } else {
                                        int length3 = mv2Var.length();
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
                                                if (i25 >= length3 || mv2Var.l(i25) || !a58.h(mv2Var.charAt(i25))) {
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
                                                if (mv2Var.l(i25) || ((charAt = mv2Var.charAt(i25)) != '\t' && charAt != '\n' && charAt != '\r' && (charAt < ' ' || charAt > '~'))) {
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
                                            int length4 = mv2Var.length();
                                            int i27 = i20;
                                            while (true) {
                                                if (i27 >= length4) {
                                                    str3 = str4;
                                                    break;
                                                }
                                                int i28 = i27;
                                                str3 = str4;
                                                int i29 = i15;
                                                while (i29 < 13 && !mv2Var.l(i28) && a58.h(mv2Var.charAt(i28)) && (i28 = i27 + (i29 = i29 + 1)) < length4) {
                                                }
                                                if (i29 >= 13) {
                                                    break;
                                                }
                                                if (newEncoder != null && !newEncoder.canEncode(mv2Var.charAt(i27))) {
                                                    char charAt4 = mv2Var.charAt(i27);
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
                                            int d2 = a58.d(i20, i10, i12, mv2Var, sb3);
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
                        a58.c(mv2Var, 0, length, sb3);
                    }
                    i19 = 1;
                } else {
                    z = parseBoolean;
                    str2 = "Error correction level must be between 0 and 8!";
                    a58.d(0, length, 0, mv2Var, sb3);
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
                            ej6.j(str2);
                            return null;
                        }
                        char[] cArr = new char[i14];
                        int length6 = sb6.length();
                        for (int i44 = 0; i44 < length6; i44++) {
                            int i45 = i14 - 1;
                            int charAt5 = (sb6.charAt(i44) + cArr[i45]) % 929;
                            while (true) {
                                iArr = dig.a;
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
                            cig.a(130728, 17, bh0Var.b());
                            if (i50 == 0) {
                                i5 = (i48 / 3) * 30;
                                i3 = nu8.h(i40, 1, 3, i5);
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
                                int[][] iArr3 = cig.a;
                                cig.a(iArr3[i50][i3], 17, bh0Var.b());
                                int i53 = i49;
                                for (i7 = 0; i7 < i39; i7++) {
                                    cig.a(iArr3[i50][concat.charAt(i53)], 17, bh0Var.b());
                                    i53++;
                                }
                                if (z) {
                                    cig.a(iArr3[i50][i4], 17, bh0Var.b());
                                    cig.a(260649, 18, bh0Var.b());
                                } else {
                                    cig.a(260649, 1, bh0Var.b());
                                }
                                i48++;
                                i49 = i53;
                            }
                            i4 = i6 + i5;
                            int[][] iArr32 = cig.a;
                            cig.a(iArr32[i50][i3], 17, bh0Var.b());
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
            o64Var = o64.f;
            if (enumMap.containsKey(o64Var)) {
            }
        }
        i = 1;
        o64Var = o64.f;
        if (enumMap.containsKey(o64Var)) {
        }
    }

    @Override // q22
    public final boolean L1() {
        return false;
    }

    @Override // sff
    public final void M0(boolean z, float[] fArr) {
        r60 r60Var = yle.X4;
        if (r60Var == null) {
            r60Var = new r60();
            yle.X4 = r60Var;
        }
        r60Var.d(z, fArr);
    }

    @Override // id2
    public final boolean M1(pd2 pd2Var, k2d k2dVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // id2
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override // an0
    public final int N1() {
        return 0;
    }

    @Override // id2
    public final void O(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override // an0
    public final int O0() {
        return 0;
    }

    @Override // id2
    public final void O1(pd2 pd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // id2
    public final int P(pd2 pd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // id2
    public final void P0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void P1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void Q(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override // an0
    public final float Q0() {
        return -1.0f;
    }

    @Override // id2
    public final void Q1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override // id2
    public final hw1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override // an0
    public final float R0() {
        return -1.0f;
    }

    @Override // id2
    public final go8 R1() {
        byte b2 = this.a;
        return null;
    }

    @Override // id2
    public final void S(dc7 dc7Var) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void S0(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void S1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // sff
    public final boolean T() {
        r60 r60Var = yle.X4;
        if (r60Var == null) {
            r60Var = new r60();
            yle.X4 = r60Var;
        }
        return r60Var.i != null;
    }

    @Override // id2
    public final void T0(pd2 pd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // id2
    public final boolean T1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // id2
    public final boolean U0(pd2 pd2Var, gvc gvcVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // id2
    public final void V0(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void V1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void W(int i) {
        byte b2 = this.a;
    }

    @Override // id2
    public final String W0(pd2 pd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // id2
    public final void W1(pd2 pd2Var, k2d k2dVar, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // id2
    public final boolean X() {
        byte b2 = this.a;
        return false;
    }

    @Override // id2
    public final boolean X1(dc7 dc7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // id2
    public final CharacterStyle Y(pd2 pd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // id2
    public final void Y0(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void Y1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // q22
    public final boolean Z() {
        return false;
    }

    @Override // my2
    public final String Z0(boolean z) {
        return null;
    }

    @Override // id2
    public final boolean Z1(pd2 pd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // my2
    public final long a() {
        return 0L;
    }

    @Override // id2
    public final boolean a0() {
        byte b2 = this.a;
        return false;
    }

    @Override // id2
    public final boolean a1(pd2 pd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // my2
    public final boolean a2(TLRPC.Document document) {
        return false;
    }

    @Override // g1f
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // my2
    public final boolean b() {
        return false;
    }

    @Override // id2
    public final void b0(pd2 pd2Var, bxb bxbVar, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void b1() {
        byte b2 = this.a;
    }

    @Override // id2
    public final void b2(pd2 pd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // id2
    public final boolean c() {
        byte b2 = this.a;
        return false;
    }

    @Override // id2
    public final void c0(dc7 dc7Var) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void c1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void d0(String str) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void d1(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void d2() {
        byte b2 = this.a;
    }

    @Override // my2
    public final boolean e() {
        return false;
    }

    @Override // id2
    public final void e0(pd2 pd2Var, int i) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void e1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void e2(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override // sia
    public final Object f() {
        return e;
    }

    @Override // id2
    public final void f1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void f2(pd2 pd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // my2
    public final TLRPC.TL_messageMediaPoll g() {
        return null;
    }

    @Override // id2
    public final void g0(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void g1(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // id2
    public final boolean g2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // sia
    public final void h(Object obj, i7f i7fVar) {
        byte[] bytes = n36.d.b(lja.Companion.serializer(), (lja) obj).getBytes(am1.a);
        bytes.getClass();
        i7fVar.a.write(bytes);
    }

    @Override // id2
    public final boolean h0(pd2 pd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // id2
    public final boolean h2(pd2 pd2Var, dc7 dc7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // my2
    public final boolean i(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final boolean i1() {
        return false;
    }

    @Override // id2
    public final void i2() {
        byte b2 = this.a;
    }

    @Override // id2
    public final boolean j() {
        byte b2 = this.a;
        return true;
    }

    @Override // id2
    public final void j0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void j1(pd2 pd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // my2
    public final Boolean j2(TLRPC.Document document) {
        return null;
    }

    @Override // q22
    public final void k(o1 o1Var) {
        o1Var.run();
    }

    @Override // an0
    public final int k0() {
        return 0;
    }

    @Override // id2
    public final void k1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override // id2
    public final zje k2() {
        byte b2 = this.a;
        return null;
    }

    @Override // an0
    public final int l() {
        return 0;
    }

    @Override // id2
    public final void l0(pd2 pd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // my2
    public final h16 l1(ViewGroup viewGroup) {
        return null;
    }

    @Override // id2
    public final void l2(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override // my2
    public final boolean m() {
        return false;
    }

    @Override // my2
    public final boolean m0() {
        return true;
    }

    @Override // id2
    public final boolean m1(pd2 pd2Var, gvc gvcVar, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // my2
    public final boolean m2() {
        return true;
    }

    @Override // id2
    public final void n() {
        byte b2 = this.a;
    }

    @Override // sia
    public final Object n0(FileInputStream fileInputStream) {
        try {
            n36 n36Var = n36.d;
            String str = new String(hxg.b(fileInputStream), am1.a);
            fm5 fm5Var = n36Var.b;
            return (lja) n36Var.a(lja.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new wz2("Cannot parse session configs", e2);
        }
    }

    @Override // id2
    public final boolean n1() {
        byte b2 = this.a;
        return false;
    }

    @Override // my2
    public final TLRPC.PollAnswer o() {
        return null;
    }

    @Override // id2
    public final /* synthetic */ boolean o1(dc7 dc7Var) {
        byte b2 = this.a;
        return oq1.a(dc7Var);
    }

    @Override // id2
    public final void p(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override // id2
    public final boolean p1(pd2 pd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // my2
    public final boolean q() {
        return true;
    }

    @Override // qs2
    public final Object q0(vn2 vn2Var) {
        switch (this.a) {
            case 5:
                return new jq7(vn2Var.K(iq7.class));
            default:
                return new iq7(vn2Var.e(jtg.class));
        }
    }

    @Override // id2
    public final void r(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void r0(pd2 pd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // my2
    public final boolean s() {
        return true;
    }

    @Override // id2
    public final void s0() {
        byte b2 = this.a;
    }

    @Override // id2
    public final void s1(pd2 pd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void t() {
        byte b2 = this.a;
    }

    @Override // id2
    public final void t1(zb7 zb7Var) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void u(pd2 pd2Var, whc whcVar) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void u0(pd2 pd2Var, f18 f18Var) {
        byte b2 = this.a;
    }

    @Override // an0
    public final float u1() {
        return 0.0f;
    }

    @Override // my2
    public final boolean v(int i) {
        return false;
    }

    @Override // id2
    public final boolean v0(pd2 pd2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // an0
    public final int v1() {
        return 0;
    }

    @Override // id2
    public final String w(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // id2
    public final void w0(pd2 pd2Var, long j) {
        byte b2 = this.a;
    }

    @Override // id2
    public final boolean x0(pd2 pd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // id2
    public final void x1(pd2 pd2Var, int i) {
        byte b2 = this.a;
    }

    @Override // id2
    public final int y0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // id2
    public final void y1(pd2 pd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // id2
    public final void z(pd2 pd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // my2
    public final dc7 z0() {
        return null;
    }

    @Override // id2
    public final void z1(pd2 pd2Var, d5d d5dVar, String str, boolean z) {
        byte b2 = this.a;
        f21.u(pd2Var.getContext(), str);
    }

    public /* synthetic */ ll2(byte b2) {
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

    @Override // q22
    public final void B0() {
    }

    @Override // my2
    public final void I1() {
    }

    @Override // my2
    public final void M() {
    }

    @Override // my2
    public final void U() {
    }

    @Override // my2
    public final void U1() {
    }

    @Override // q22
    public final void o0() {
    }

    private final void A2(pd2 pd2Var) {
    }

    private final void A3(pd2 pd2Var) {
    }

    private final void B2(pd2 pd2Var) {
    }

    private final void B3(pd2 pd2Var) {
    }

    private final void C3(pd2 pd2Var) {
    }

    private final void D3(pd2 pd2Var) {
    }

    private final void F2(pd2 pd2Var) {
    }

    private final void F5(int i) {
    }

    private final void G2(pd2 pd2Var) {
    }

    private final void G5(int i) {
    }

    private final void H2(pd2 pd2Var) {
    }

    private final void H5(int i) {
    }

    private final void J4(String str) {
    }

    private final void K4(String str) {
    }

    private final void L2(pd2 pd2Var) {
    }

    private final void L4(String str) {
    }

    private final void M2(pd2 pd2Var) {
    }

    private final void M5(dc7 dc7Var) {
    }

    private final void N2(pd2 pd2Var) {
    }

    private final void N5(dc7 dc7Var) {
    }

    private final void O5(dc7 dc7Var) {
    }

    private final void S4(pd2 pd2Var) {
    }

    private final void T4(pd2 pd2Var) {
    }

    private final void U2(pd2 pd2Var) {
    }

    private final void U4(pd2 pd2Var) {
    }

    private final void V2(pd2 pd2Var) {
    }

    private final void W2(pd2 pd2Var) {
    }

    private final void X2(zb7 zb7Var) {
    }

    private final void Y2(zb7 zb7Var) {
    }

    private final void Y4(pd2 pd2Var) {
    }

    private final void Z2(zb7 zb7Var) {
    }

    private final void Z3(pd2 pd2Var) {
    }

    private final void Z4(pd2 pd2Var) {
    }

    private final void a3(pd2 pd2Var) {
    }

    private final void a4(pd2 pd2Var) {
    }

    private final void a5(pd2 pd2Var) {
    }

    private final void b3(pd2 pd2Var) {
    }

    private final void b4(pd2 pd2Var) {
    }

    private final void b5(dc7 dc7Var) {
    }

    private final void c3(pd2 pd2Var) {
    }

    private final void c5(dc7 dc7Var) {
    }

    private final void d5(dc7 dc7Var) {
    }

    private final void e5(pd2 pd2Var) {
    }

    private final void f5(pd2 pd2Var) {
    }

    private final void g3(pd2 pd2Var) {
    }

    private final void g5(pd2 pd2Var) {
    }

    private final void h3(pd2 pd2Var) {
    }

    private final void i3(pd2 pd2Var) {
    }

    private final void i4(pd2 pd2Var) {
    }

    private final void j4(pd2 pd2Var) {
    }

    private final void k4(pd2 pd2Var) {
    }

    private final void k5(pd2 pd2Var) {
    }

    private final void l4(pd2 pd2Var) {
    }

    private final void l5(pd2 pd2Var) {
    }

    private final void m3(pd2 pd2Var) {
    }

    private final void m4(pd2 pd2Var) {
    }

    private final void m5(pd2 pd2Var) {
    }

    private final void n3(pd2 pd2Var) {
    }

    private final void n4(pd2 pd2Var) {
    }

    private final void o3(pd2 pd2Var) {
    }

    private final void o4(pd2 pd2Var) {
    }

    private final void p4(pd2 pd2Var) {
    }

    private final void q4(pd2 pd2Var) {
    }

    private final void u4(pd2 pd2Var) {
    }

    private final void v4(pd2 pd2Var) {
    }

    private final void w2(pd2 pd2Var) {
    }

    private final void w4(pd2 pd2Var) {
    }

    private final void x2(pd2 pd2Var) {
    }

    private final void y2(pd2 pd2Var) {
    }

    private final void y3(pd2 pd2Var) {
    }

    private final void z2(pd2 pd2Var) {
    }

    private final void z3(pd2 pd2Var) {
    }

    @Override // my2
    public final void B(String str) {
    }

    @Override // my2
    public final void C(TLRPC.Document document) {
    }

    @Override // my2
    public final void E0(TLRPC.Document document) {
    }

    @Override // my2
    public final void I(TLRPC.Document document) {
    }

    @Override // q22
    public final void K0(Object obj) {
    }

    @Override // q22
    public final void V(k2d k2dVar) {
    }

    @Override // my2
    public final void X0(TLRPC.Document document) {
    }

    @Override // my2
    public final void c2(String str) {
    }

    @Override // my2
    public final void f0(TLRPC.Document document) {
    }

    @Override // my2
    public final void h1(TLRPC.Document document) {
    }

    @Override // my2
    public final void q1(hha hhaVar) {
    }

    @Override // my2
    public final void t0(String str) {
    }

    private final void H3(pd2 pd2Var, int i) {
    }

    private final void I2(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void I3(pd2 pd2Var, int i) {
    }

    private final void J2(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void J3(pd2 pd2Var, int i) {
    }

    private final void K2(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void M4(pd2 pd2Var, long j) {
    }

    private final void N4(pd2 pd2Var, long j) {
    }

    private final void O4(pd2 pd2Var, long j) {
    }

    private final void c4(String str, String str2) {
    }

    private final void d3(pd2 pd2Var, es0 es0Var) {
    }

    private final void d4(String str, String str2) {
    }

    private final void e3(pd2 pd2Var, es0 es0Var) {
    }

    private final void e4(String str, String str2) {
    }

    private final void f3(pd2 pd2Var, es0 es0Var) {
    }

    private final void h5(pd2 pd2Var, f18 f18Var) {
    }

    private final void i5(pd2 pd2Var, f18 f18Var) {
    }

    private final void j3(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void j5(pd2 pd2Var, f18 f18Var) {
    }

    private final void k3(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void l3(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void n5(pd2 pd2Var, boolean z) {
    }

    private final void p5(pd2 pd2Var, boolean z) {
    }

    private final void q2(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void r2(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void r5(pd2 pd2Var, boolean z) {
    }

    private final void s2(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void s3(pd2 pd2Var, int i) {
    }

    private final void t3(pd2 pd2Var, int i) {
    }

    private final void t5(pd2 pd2Var, boolean z) {
    }

    private final void u3(pd2 pd2Var, int i) {
    }

    private final void v3(pd2 pd2Var, whc whcVar) {
    }

    private final void v5(pd2 pd2Var, boolean z) {
    }

    private final void w3(pd2 pd2Var, whc whcVar) {
    }

    private final void x3(pd2 pd2Var, whc whcVar) {
    }

    private final void x5(pd2 pd2Var, boolean z) {
    }

    @Override // my2
    public final void i0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // my2
    public final void w1(Object obj, Object obj2) {
    }

    @Override // my2
    public final void y(oac oacVar, boolean z) {
    }

    private final void A4(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void B4(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void C4(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void N3(pd2 pd2Var, float f2, float f3) {
    }

    private final void O3(pd2 pd2Var, float f2, float f3) {
    }

    private final void P3(pd2 pd2Var, float f2, float f3) {
    }

    private final void R2(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    private final void S2(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    private final void T2(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    private final void V4(pd2 pd2Var, float f2, float f3) {
    }

    private final void W4(pd2 pd2Var, float f2, float f3) {
    }

    private final void X4(pd2 pd2Var, float f2, float f3) {
    }

    private final void f4(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void g4(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void h4(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void n2(pd2 pd2Var, float f2, float f3) {
    }

    private final void o2(pd2 pd2Var, float f2, float f3) {
    }

    private final void o5(pd2 pd2Var, boolean z, boolean z2) {
    }

    private final void p2(pd2 pd2Var, float f2, float f3) {
    }

    private final void p3(pd2 pd2Var, int i, int i2) {
    }

    private final void q3(pd2 pd2Var, int i, int i2) {
    }

    private final void q5(pd2 pd2Var, boolean z, boolean z2) {
    }

    private final void r3(pd2 pd2Var, int i, int i2) {
    }

    private final void r4(pd2 pd2Var, float f2, float f3) {
    }

    private final void s4(pd2 pd2Var, float f2, float f3) {
    }

    private final void s5(pd2 pd2Var, boolean z, boolean z2) {
    }

    private final void t4(pd2 pd2Var, float f2, float f3) {
    }

    private final void u5(pd2 pd2Var, boolean z, boolean z2) {
    }

    private final void w5(pd2 pd2Var, boolean z, boolean z2) {
    }

    private final void y5(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override // my2
    public final void H1(CharSequence charSequence, String str, ox1 ox1Var) {
    }

    private final void D4(pd2 pd2Var, k2d k2dVar, float f2, float f3) {
    }

    private final void E3(pd2 pd2Var, float f2, float f3, boolean z) {
    }

    private final void E4(pd2 pd2Var, k2d k2dVar, float f2, float f3) {
    }

    private final void F3(pd2 pd2Var, float f2, float f3, boolean z) {
    }

    private final void F4(pd2 pd2Var, k2d k2dVar, float f2, float f3) {
    }

    private final void G3(pd2 pd2Var, float f2, float f3, boolean z) {
    }

    private final void G4(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    private final void H4(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    private final void I4(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    private final void Q3(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void R3(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void S3(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void P4(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void Q4(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void R4(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void T3(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void U3(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void V3(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void W3(pd2 pd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void X3(pd2 pd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void Y3(pd2 pd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // my2
    public final void p0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    private final void O2(pd2 pd2Var, bxb bxbVar, int i, float f2, float f3, boolean z) {
    }

    private final void P2(pd2 pd2Var, bxb bxbVar, int i, float f2, float f3, boolean z) {
    }

    private final void Q2(pd2 pd2Var, bxb bxbVar, int i, float f2, float f3, boolean z) {
    }

    @Override // my2
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }

    @Override // q22
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void A5(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void B5(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void z5(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override // q22
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
