// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.net.Uri;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.text.style.CharacterStyle;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class utf implements et2, sha, edc, y61, w68, rob, ou3, npc, led, jm0, d0b, sd2, if8 {
    public static utf b;
    public static final utf c = new utf(1);
    public static final utf d = new utf(2);
    public static final /* synthetic */ utf e = new utf(4);
    public static final utf f = new utf(5);
    public static final utf h = new utf(6);
    public static final utf n = new utf(7);
    public static final utf r = new utf(8);
    public static final /* synthetic */ utf s = new utf(9);
    public static final utf w = new utf(10);
    public static final utf x = new utf(11);
    public static final /* synthetic */ utf y = new utf(12);
    public final /* synthetic */ byte a;

    public /* synthetic */ utf(byte b2) {
        this.a = b2;
    }

    public static byte[][] R3(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static void U3(String str) {
        if (str == null || str.length() == 0) {
            throw new f60("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
        }
        if (str.startsWith("sk_")) {
            throw new f60("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
    }

    public static void X3(i3e i3eVar, oe6 oe6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        synchronized (i3eVar.G) {
            w1e w1eVar = (w1e) i3eVar.G.remove(oe6Var);
            if (w1eVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            xb4 xb4Var = null;
            w1eVar.b.j().b = null;
            if (z) {
                n2f n2fVar = i3eVar.B;
                xb4[] xb4VarArr = n2fVar == null ? null : n2fVar.b;
                if (xb4VarArr != null) {
                    int length = xb4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        xb4 xb4Var2 = xb4VarArr[i];
                        if ("location_updates_with_callback".equals(xb4Var2.a)) {
                            xb4Var = xb4Var2;
                            break;
                        }
                        i++;
                    }
                    if (xb4Var != null && xb4Var.b() >= 1) {
                        pif pifVar = (pif) i3eVar.k();
                        tzd tzdVar = new tzd(Boolean.TRUE, taskCompletionSource);
                        Parcel R = pifVar.R();
                        int i2 = iwd.a;
                        R.writeInt(1);
                        int r2 = m9f.r(R, 20293);
                        m9f.q(R, 1, 4);
                        R.writeInt(2);
                        m9f.f(R, 3, w1eVar);
                        m9f.s(R, r2);
                        iwd.c(R, tzdVar);
                        pifVar.V(R, 89);
                    }
                }
                pif pifVar2 = (pif) i3eVar.k();
                f0e f0eVar = new f0e(taskCompletionSource);
                int i3 = w1e.c;
                IInterface queryLocalInterface = w1eVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                IInterface anfVar = queryLocalInterface instanceof rqf ? (rqf) queryLocalInterface : new anf(w1eVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                IInterface queryLocalInterface2 = f0eVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                IInterface mxeVar = queryLocalInterface2 instanceof w7f ? (w7f) queryLocalInterface2 : new mxe(f0eVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                Parcel R2 = pifVar2.R();
                int i4 = iwd.a;
                R2.writeInt(1);
                int r3 = m9f.r(R2, 20293);
                m9f.q(R2, 1, 4);
                R2.writeInt(2);
                m9f.f(R2, 5, anfVar.asBinder());
                m9f.f(R2, 6, mxeVar.asBinder());
                m9f.s(R2, r3);
                pifVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    public static bl0 z(byte[][] bArr, int i) {
        int i2 = i << 1;
        bl0 bl0Var = new bl0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = bl0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (bl0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    bl0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return bl0Var;
    }

    @Override // jm0
    public final int A0() {
        return 0;
    }

    @Override // sd2
    public final /* synthetic */ boolean A1(ab7 ab7Var) {
        byte b2 = this.a;
        return ds1.a(ab7Var);
    }

    @Override // sd2
    public final void B(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean B1(yd2 yd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final gwb B2() {
        byte b2 = this.a;
        return null;
    }

    @Override // sd2
    public final void C0(yd2 yd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void D0() {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void D1(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void E(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void E1(xa7 xa7Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void E2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void G0(yd2 yd2Var, long j) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void G1(yd2 yd2Var, int i) {
        byte b2 = this.a;
    }

    @Override // et2
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 1:
                Object l = mo2Var.l(new m99(ric.class, Executor.class));
                l.getClass();
                return new n84((Executor) l);
            case 4:
                return new dp7(mo2Var.H(cp7.class));
            default:
                return new cp7(mo2Var.e(b3e.class));
        }
    }

    @Override // sd2
    public final boolean H0(yd2 yd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final int I0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // sd2
    public final void I1(ab7 ab7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // jm0
    public final float J0() {
        return -1.0f;
    }

    @Override // sd2
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        v11.u(yd2Var.getContext(), str);
    }

    @Override // sd2
    public final void K(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // jm0
    public final float K0() {
        return -1.0f;
    }

    @Override // jm0
    public final int K1() {
        return 0;
    }

    @Override // sd2
    public final void L1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // jm0
    public final int M() {
        return 0;
    }

    @Override // sd2
    public final boolean M1() {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void N(yd2 yd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean N0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean P() {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void Q0(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void Q1() {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean R() {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void R0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean S1(bn bnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final int W() {
        byte b2 = this.a;
        return 0;
    }

    @Override // sd2
    public final void W1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void X(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void X1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final int Y(yd2 yd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // sd2
    public final xm8 Y1() {
        byte b2 = this.a;
        return null;
    }

    @Override // sd2
    public final void Z(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final qw1 a0() {
        byte b2 = this.a;
        return null;
    }

    @Override // sd2
    public final void a1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void a2(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // edc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // sd2
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void b0(ab7 ab7Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void b1(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean b2(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // ou3
    public final iu3 c(lu3 lu3Var, hs4 hs4Var) {
        if (hs4Var.x == null) {
            return null;
        }
        return new s74(new hu3(6001, new mkc()));
    }

    @Override // sd2
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override // jm0
    public final float c1() {
        return 0.0f;
    }

    @Override // sd2
    public final void c2(yd2 yd2Var, hc8 hc8Var) {
        byte b2 = this.a;
    }

    @Override // sha
    public final Object d() {
        return new dq7(true);
    }

    @Override // sd2
    public final void d0(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void d2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // ou3
    public final nu3 e(lu3 lu3Var, hs4 hs4Var) {
        return nu3.t;
    }

    @Override // sd2
    public final void e0(int i) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final String e1(yd2 yd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // y61
    public final byte[] f(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // sd2
    public final boolean f0() {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void f1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean f2(ab7 ab7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // rob
    public final boolean g(hs4 hs4Var) {
        String str = hs4Var.t;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // sd2
    public final CharacterStyle g0(yd2 yd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // jm0
    public final int g1() {
        return 0;
    }

    @Override // sha
    public final void h(Object obj, tic ticVar) {
        zy4 a;
        Map a2 = ((dq7) obj).a();
        ws8 n2 = ys8.n();
        for (Map.Entry entry : a2.entrySet()) {
            ts8 ts8Var = (ts8) entry.getKey();
            Object value = entry.getValue();
            String str = ts8Var.a;
            if (value instanceof Boolean) {
                bt8 v = dt8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((dt8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                bt8 v2 = dt8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((dt8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                bt8 v3 = dt8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((dt8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                bt8 v4 = dt8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((dt8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                bt8 v5 = dt8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((dt8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                bt8 v6 = dt8.v();
                v6.c();
                ((dt8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                bt8 v7 = dt8.v();
                zs8 o = at8.o();
                o.c();
                ((at8) o.b).l((Set) value);
                v7.c();
                ((dt8) v7.b).D((at8) o.a());
                a = v7.a();
            } else {
                if (!(value instanceof byte[])) {
                    prb.b("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                bt8 v8 = dt8.v();
                byte[] bArr = (byte[]) value;
                z61 j = z61.j(0, bArr.length, bArr);
                v8.c();
                ((dt8) v8.b).x(j);
                a = v8.a();
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((ys8) n2.b).m().put(str, (dt8) a);
        }
        ys8 ys8Var = (ys8) n2.a();
        int a3 = ys8Var.a(null);
        Logger logger = jn2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        jn2 jn2Var = new jn2(ticVar, a3);
        ys8Var.b(jn2Var);
        if (jn2Var.d > 0) {
            jn2Var.j();
        }
    }

    @Override // jm0
    public final int h1() {
        return 0;
    }

    @Override // sd2
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0547  */
    @Override // led
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bl0 i(String str, kg0 kg0Var, EnumMap enumMap) {
        int i;
        i64 i64Var;
        yv3 yv3Var;
        boolean z;
        char c2;
        char c3;
        boolean z2;
        int i2;
        int i3;
        int[][] iArr;
        int i4;
        boolean z3;
        boolean z4;
        int i5;
        int i6;
        char charAt;
        int i7;
        char charAt2;
        if (kg0Var != kg0.c) {
            gi6.i(kg0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        i64 i64Var2 = i64.d;
        boolean parseBoolean = enumMap.containsKey(i64Var2) ? Boolean.parseBoolean(enumMap.get(i64Var2).toString()) : false;
        i64 i64Var3 = i64.e;
        if (enumMap.containsKey(i64Var3)) {
            String obj = enumMap.get(i64Var3).toString();
            if (obj == null) {
                xad.f("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    gi6.j("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                i64Var = i64.f;
                if (enumMap.containsKey(i64Var)) {
                    enumMap.get(i64Var).getClass();
                    nfc.e();
                    return null;
                }
                i64 i64Var4 = i64.c;
                int parseInt = enumMap.containsKey(i64Var4) ? Integer.parseInt(enumMap.get(i64Var4).toString()) : 30;
                i64 i64Var5 = i64.a;
                int parseInt2 = enumMap.containsKey(i64Var5) ? Integer.parseInt(enumMap.get(i64Var5).toString()) : 2;
                i64 i64Var6 = i64.b;
                Charset forName = enumMap.containsKey(i64Var6) ? Charset.forName(enumMap.get(i64Var6).toString()) : null;
                i64 i64Var7 = i64.h;
                boolean z5 = enumMap.containsKey(i64Var7) && Boolean.parseBoolean(enumMap.get(i64Var7).toString());
                if (parseInt2 < 0 || parseInt2 > 8) {
                    gi6.j("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i8 = 1 << (parseInt2 + 1);
                byte[] bArr = a38.a;
                if (str.isEmpty()) {
                    throw new e50("Empty message not allowed");
                }
                if (2 == i) {
                    a38.a(rv7.K1, str, "Consider specifying Compaction.AUTO instead of Compaction.TEXT");
                }
                if (forName == null && !z5) {
                    a38.a(rv7.d4, str, "Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                }
                StringBuilder sb = new StringBuilder(str.length());
                if (z5) {
                    yv3Var = new he1(str, forName);
                } else {
                    a36 a36Var = new a36();
                    a36Var.b = str;
                    Charset charset = a38.e;
                    if (forName == null) {
                        forName = charset;
                        yv3Var = a36Var;
                    } else {
                        yv3Var = a36Var;
                        if (!charset.equals(forName)) {
                            vl1 a = vl1.a(forName);
                            yv3Var = a36Var;
                            if (a != null) {
                                a38.f(a.a[0], sb);
                                yv3Var = a36Var;
                            }
                        }
                    }
                }
                int length = yv3Var.length();
                int F = ct8.F(i);
                if (F == 1) {
                    z = parseBoolean;
                    a38.e(0, length, 0, yv3Var, sb);
                } else if (F == 2) {
                    z = parseBoolean;
                    if (z5) {
                        a38.c(0, yv3Var.length(), 0, yv3Var, sb);
                    } else {
                        byte[] bytes = yv3Var.toString().getBytes(forName);
                        a38.b(bytes.length, 1, sb, bytes);
                    }
                } else if (F != 3) {
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    loop0: while (i9 < length) {
                        while (i9 < length) {
                            if (yv3Var.b(i9)) {
                                a38.f(yv3Var.a(i9), sb);
                                i9++;
                            } else {
                                int length2 = yv3Var.length();
                                char c4 = '0';
                                if (i9 < length2) {
                                    int i12 = i9;
                                    int i13 = 0;
                                    while (i12 < length2 && !yv3Var.b(i12)) {
                                        char charAt3 = yv3Var.charAt(i12);
                                        if (charAt3 < c4 || charAt3 > '9') {
                                            break;
                                        }
                                        i13++;
                                        i12++;
                                        c4 = '0';
                                    }
                                    i4 = i13;
                                } else {
                                    i4 = 0;
                                }
                                int i14 = 13;
                                if (i4 >= 13) {
                                    sb.append((char) 902);
                                    a38.d(yv3Var, i9, i4, sb);
                                    i9 += i4;
                                    z3 = parseBoolean;
                                    z4 = z5;
                                    i10 = 2;
                                    i11 = 0;
                                } else {
                                    int length3 = yv3Var.length();
                                    int i15 = i9;
                                    while (true) {
                                        z3 = parseBoolean;
                                        if (i15 >= length3) {
                                            z4 = z5;
                                            break;
                                        }
                                        int i16 = 0;
                                        while (i16 < i14 && i15 < length3 && !yv3Var.b(i15)) {
                                            char charAt4 = yv3Var.charAt(i15);
                                            z4 = z5;
                                            if (charAt4 < '0' || charAt4 > '9') {
                                                i7 = 13;
                                                break;
                                            }
                                            i16++;
                                            i15++;
                                            z5 = z4;
                                            i14 = 13;
                                        }
                                        z4 = z5;
                                        i7 = i14;
                                        if (i16 >= i7) {
                                            i5 = (i15 - i9) - i16;
                                            break;
                                        }
                                        if (i16 <= 0) {
                                            if (yv3Var.b(i15) || ((charAt2 = yv3Var.charAt(i15)) != '\t' && charAt2 != '\n' && charAt2 != '\r' && (charAt2 < ' ' || charAt2 > '~'))) {
                                                break;
                                            }
                                            i15++;
                                        }
                                        parseBoolean = z3;
                                        z5 = z4;
                                        i14 = 13;
                                    }
                                    i5 = i15 - i9;
                                    if (i5 >= 5 || i4 == length) {
                                        if (i10 != 0) {
                                            sb.append((char) 900);
                                            i6 = 0;
                                            i10 = 0;
                                        } else {
                                            i6 = i11;
                                        }
                                        int e2 = a38.e(i9, i5, i6, yv3Var, sb);
                                        i9 += i5;
                                        i11 = e2;
                                    } else {
                                        Charset charset2 = z4 ? null : forName;
                                        CharsetEncoder newEncoder = charset2 == null ? null : charset2.newEncoder();
                                        int length4 = yv3Var.length();
                                        int i17 = i9;
                                        while (i17 < length4) {
                                            int i18 = i17;
                                            int i19 = 0;
                                            while (i19 < 13 && !yv3Var.b(i18) && (charAt = yv3Var.charAt(i18)) >= '0' && charAt <= '9' && (i18 = i17 + (i19 = i19 + 1)) < length4) {
                                            }
                                            if (i19 >= 13) {
                                                break;
                                            }
                                            if (newEncoder != null && !newEncoder.canEncode(yv3Var.charAt(i17))) {
                                                char charAt5 = yv3Var.charAt(i17);
                                                throw new e50("Non-encodable character detected: " + charAt5 + " (Unicode: " + ((int) charAt5) + ')');
                                            }
                                            i17++;
                                        }
                                        int i20 = i17 - i9;
                                        if (i20 == 0) {
                                            i20 = 1;
                                        }
                                        byte[] bytes2 = z4 ? null : yv3Var.subSequence(i9, i9 + i20).toString().getBytes(forName);
                                        if (bytes2 != null ? bytes2.length == 1 : i20 == 1) {
                                            if (i10 == 0) {
                                                if (z4) {
                                                    a38.c(i9, 1, 0, yv3Var, sb);
                                                } else {
                                                    a38.b(1, 0, sb, bytes2);
                                                }
                                                i9 += i20;
                                            }
                                        }
                                        if (z4) {
                                            a38.c(i9, i9 + i20, i10, yv3Var, sb);
                                        } else {
                                            a38.b(bytes2.length, i10, sb, bytes2);
                                        }
                                        i10 = 1;
                                        i11 = 0;
                                        i9 += i20;
                                    }
                                }
                                parseBoolean = z3;
                                z5 = z4;
                            }
                        }
                        break loop0;
                    }
                    z = parseBoolean;
                } else {
                    z = parseBoolean;
                    sb.append((char) 902);
                    a38.d(yv3Var, 0, length, sb);
                }
                String sb2 = sb.toString();
                int length5 = sb2.length();
                float f2 = 0.0f;
                int[] iArr2 = null;
                int i21 = 2;
                int i22 = 2;
                while (true) {
                    if (i21 > 30) {
                        i21 = i22;
                        break;
                    }
                    int i23 = length5 + 1 + i8;
                    int i24 = i23 / i21;
                    int i25 = i24 + 1;
                    if (i21 * i25 < i23 + i21) {
                        i24 = i25;
                    }
                    if (i24 < 2) {
                        break;
                    }
                    if (i24 <= 30) {
                        float f3 = (((i21 * 17) + 69) * 0.357f) / (i24 * 2.0f);
                        if (iArr2 == null || Math.abs(f3 - 3.0f) <= Math.abs(f2 - 3.0f)) {
                            iArr2 = new int[]{i21, i24};
                            f2 = f3;
                        }
                    }
                    i22 = i21;
                    i21++;
                }
                if (iArr2 == null) {
                    int i26 = length5 + 1 + i8;
                    int i27 = i26 / i21;
                    int i28 = i27 + 1;
                    if (i21 * i28 < i26 + i21) {
                        i27 = i28;
                    }
                    if (i27 < 2) {
                        c2 = 0;
                        c3 = 1;
                        iArr2 = new int[]{2, 2};
                        if (iArr2 != null) {
                            throw new e50("Unable to fit message in columns");
                        }
                        int i29 = iArr2[c2];
                        int i30 = iArr2[c3];
                        int i31 = (i29 * i30) - i8 > length5 + 1 ? (r5 - length5) - 1 : 0;
                        if (length5 + i8 + 1 > 929) {
                            throw new e50("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
                        }
                        int i32 = length5 + i31 + 1;
                        StringBuilder sb3 = new StringBuilder(i32);
                        sb3.append((char) i32);
                        sb3.append(sb2);
                        for (int i33 = 0; i33 < i31; i33++) {
                            sb3.append((char) 900);
                        }
                        String sb4 = sb3.toString();
                        if (parseInt2 < 0 || parseInt2 > 8) {
                            gi6.j("Error correction level must be between 0 and 8!");
                            return null;
                        }
                        char[] cArr = new char[i8];
                        int length6 = sb4.length();
                        for (int i34 = 0; i34 < length6; i34++) {
                            int i35 = i8 - 1;
                            int charAt6 = (sb4.charAt(i34) + cArr[i35]) % 929;
                            while (true) {
                                iArr = rrd.a;
                                if (i35 >= 1) {
                                    cArr[i35] = (char) ((cArr[i35 - 1] + (929 - ((iArr[parseInt2][i35] * charAt6) % 929))) % 929);
                                    i35--;
                                }
                            }
                            cArr[0] = (char) ((929 - ((charAt6 * iArr[parseInt2][0]) % 929)) % 929);
                        }
                        StringBuilder sb5 = new StringBuilder(i8);
                        for (int i36 = i8 - 1; i36 >= 0; i36--) {
                            char c5 = cArr[i36];
                            if (c5 != 0) {
                                cArr[i36] = (char) (929 - c5);
                            }
                            sb5.append(cArr[i36]);
                        }
                        String sb6 = sb5.toString();
                        lg0 lg0Var = new lg0();
                        lg0Var.d = new mg0[i30];
                        for (int i37 = 0; i37 < i30; i37++) {
                            ((mg0[]) lg0Var.d)[i37] = new mg0(((i29 + 4) * 17) + 1);
                        }
                        lg0Var.c = i29 * 17;
                        lg0Var.b = i30;
                        lg0Var.a = -1;
                        String concat = sb4.concat(sb6);
                        int i38 = 0;
                        for (int i39 = 0; i39 < i30; i39++) {
                            int i40 = i39 % 3;
                            lg0Var.a++;
                            qrd.a(130728, 17, lg0Var.b());
                            if (i40 == 0) {
                                int i41 = (i39 / 3) * 30;
                                i2 = ct8.g(i30, 1, 3, i41);
                                i3 = (i29 - 1) + i41;
                            } else if (i40 == 1) {
                                int i42 = (i39 / 3) * 30;
                                int i43 = i30 - 1;
                                int i44 = (parseInt2 * 3) + i42 + (i43 % 3);
                                int i45 = i42 + (i43 / 3);
                                i2 = i44;
                                i3 = i45;
                            } else {
                                int i46 = (i39 / 3) * 30;
                                i2 = (i29 - 1) + i46;
                                i3 = (parseInt2 * 3) + i46 + ((i30 - 1) % 3);
                            }
                            int[][] iArr3 = qrd.a;
                            qrd.a(iArr3[i40][i2], 17, lg0Var.b());
                            for (int i47 = 0; i47 < i29; i47++) {
                                qrd.a(iArr3[i40][concat.charAt(i38)], 17, lg0Var.b());
                                i38++;
                            }
                            if (z) {
                                qrd.a(260649, 1, lg0Var.b());
                            } else {
                                qrd.a(iArr3[i40][i3], 17, lg0Var.b());
                                qrd.a(260649, 18, lg0Var.b());
                            }
                        }
                        byte[][] d2 = lg0Var.d(1, 4);
                        if (d2[0].length < d2.length) {
                            d2 = R3(d2);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int min = Math.min(0 / d2[0].length, 0 / d2.length);
                        if (min <= 1) {
                            return z(d2, parseInt);
                        }
                        byte[][] d3 = lg0Var.d(min, min << 2);
                        if (z2) {
                            d3 = R3(d3);
                        }
                        return z(d3, parseInt);
                    }
                }
                c2 = 0;
                c3 = 1;
                if (iArr2 != null) {
                }
            }
            i = 0;
            i64Var = i64.f;
            if (enumMap.containsKey(i64Var)) {
            }
        }
        i = 1;
        i64Var = i64.f;
        if (enumMap.containsKey(i64Var)) {
        }
    }

    @Override // sd2
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // npc
    public final boolean j() {
        x50 x50Var = cyb.X4;
        if (x50Var == null) {
            x50Var = new x50();
            cyb.X4 = x50Var;
        }
        return x50Var.i != null;
    }

    @Override // jm0
    public final int j0() {
        return 0;
    }

    @Override // sd2
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // d0b
    public final StackTraceElement[] k(StackTraceElement[] stackTraceElementArr) {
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

    @Override // sd2
    public final boolean k0() {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void k1() {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean k2(yd2 yd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // sha
    public final Object l(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            ys8 o = ys8.o(fileInputStream);
            dq7 dq7Var = new dq7(false);
            us8[] us8VarArr = (us8[]) Arrays.copyOf(new us8[0], 0);
            dq7Var.b();
            if (us8VarArr.length > 0) {
                us8 us8Var = us8VarArr[0];
                throw null;
            }
            Map l = o.l();
            l.getClass();
            for (Map.Entry entry : l.entrySet()) {
                String str = (String) entry.getKey();
                dt8 dt8Var = (dt8) entry.getValue();
                str.getClass();
                dt8Var.getClass();
                int u = dt8Var.u();
                switch (u == 0 ? -1 : vs8.a[ct8.F(u)]) {
                    case -1:
                        throw new q03("Value case is null.", null);
                    case 0:
                    default:
                        throw new ks2();
                    case 1:
                        dq7Var.d(new ts8(str), Boolean.valueOf(dt8Var.l()));
                        break;
                    case 2:
                        dq7Var.d(new ts8(str), Float.valueOf(dt8Var.p()));
                        break;
                    case 3:
                        dq7Var.d(new ts8(str), Double.valueOf(dt8Var.o()));
                        break;
                    case 4:
                        dq7Var.d(new ts8(str), Integer.valueOf(dt8Var.q()));
                        break;
                    case 5:
                        dq7Var.d(new ts8(str), Long.valueOf(dt8Var.r()));
                        break;
                    case 6:
                        ts8 ts8Var = new ts8(str);
                        String s2 = dt8Var.s();
                        s2.getClass();
                        dq7Var.d(ts8Var, s2);
                        break;
                    case 7:
                        ts8 ts8Var2 = new ts8(str);
                        xx5 n2 = dt8Var.t().n();
                        n2.getClass();
                        dq7Var.d(ts8Var2, eo2.m(n2));
                        break;
                    case 8:
                        ts8 ts8Var3 = new ts8(str);
                        z61 m = dt8Var.m();
                        int size = m.size();
                        if (size == 0) {
                            bArr = yx5.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m.k(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        dq7Var.d(ts8Var3, bArr);
                        break;
                    case 9:
                        throw new q03("Value not set.", null);
                }
            }
            return new dq7(new LinkedHashMap(dq7Var.a()), true);
        } catch (ly5 e2) {
            throw new q03("Unable to parse preferences proto.", e2);
        }
    }

    @Override // sd2
    public final void l0(ab7 ab7Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean m() {
        byte b2 = this.a;
        return true;
    }

    @Override // sd2
    public final void n0(String str) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void n1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // ou3
    public final int o(hs4 hs4Var) {
        return hs4Var.x != null ? 1 : 0;
    }

    @Override // sd2
    public final void o0(yd2 yd2Var, int i) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // rob
    public final tob p(hs4 hs4Var) {
        char c2;
        String str = hs4Var.t;
        List list = hs4Var.w;
        if (str != null) {
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        c2 = '\b';
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    it2 it2Var = new it2();
                    s68 s68Var = new s68((byte[]) list.get(0));
                    int H = s68Var.H();
                    int H2 = s68Var.H();
                    Paint paint = new Paint();
                    it2Var.a = paint;
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    paint.setPathEffect(null);
                    Paint paint2 = new Paint();
                    it2Var.b = paint2;
                    paint2.setStyle(Paint.Style.FILL);
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                    paint2.setPathEffect(null);
                    it2Var.c = new Canvas();
                    it2Var.d = new hv3(719, 575, 0, 719, 0, 575);
                    it2Var.e = new gv3(0, new int[]{0, -1, -16777216, -8421505}, it2.g(), it2.h());
                    it2Var.f = new mv3(H, H2);
                    return it2Var;
                case 1:
                    return new o9d((byte) 12);
                case 2:
                    return new wl4((byte) 21);
                case 3:
                    return new qgc((byte) 5);
                case 4:
                    return new uhc(list);
                case 5:
                    return new pza(list);
                case 6:
                    return new qxc(list);
                case 7:
                    return new gob();
                case '\b':
                    return new xgc();
            }
        }
        gi6.j(o40.j("Unsupported MIME type: ", str));
        return null;
    }

    @Override // sd2
    public final void p1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void q() {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void q2(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void r(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // w68
    public final Object s(Uri uri, ga3 ga3Var) {
        return Long.valueOf(nmc.W(new BufferedReader(new InputStreamReader(ga3Var)).readLine()));
    }

    @Override // sd2
    public final void s1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void s2() {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void t0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void t2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void u() {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean u0(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // npc
    public final void v(boolean z, float[] fArr) {
        x50 x50Var = cyb.X4;
        if (x50Var == null) {
            x50Var = new x50();
            cyb.X4 = x50Var;
        }
        x50Var.d(z, fArr);
    }

    @Override // if8
    public final /* bridge */ /* synthetic */ Object w(dn9 dn9Var) {
        return null;
    }

    @Override // sd2
    public final void w1(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean w2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final String x(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // sd2
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // rob
    public final int y(hs4 hs4Var) {
        String str = hs4Var.t;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        gi6.j(o40.j("Unsupported MIME type: ", str));
        return 0;
    }

    @Override // sd2
    public final void y0(yd2 yd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void y1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean y2(yd2 yd2Var, ab7 ab7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final boolean z1() {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void z2() {
        byte b2 = this.a;
    }

    private final void L() {
    }

    private final void L3() {
    }

    private final void M3() {
    }

    private final void P3() {
    }

    private final void Q3() {
    }

    private final void S() {
    }

    private final void V3() {
    }

    private final void W3() {
    }

    private final void Z2() {
    }

    private final void a3() {
    }

    private final void p0() {
    }

    private final void q0() {
    }

    private final void r2() {
    }

    private final void v2() {
    }

    @Override // ou3
    public final void a() {
    }

    @Override // ou3
    public final void release() {
    }

    private final void A3(yd2 yd2Var) {
    }

    private final void C1(yd2 yd2Var) {
    }

    private final void E0(yd2 yd2Var) {
    }

    private final void J2(yd2 yd2Var) {
    }

    private final void K2(yd2 yd2Var) {
    }

    private final void L0(yd2 yd2Var) {
    }

    private final void N3(int i) {
    }

    private final void O3(int i) {
    }

    private final void P2(yd2 yd2Var) {
    }

    private final void Q2(yd2 yd2Var) {
    }

    private final void R2(yd2 yd2Var) {
    }

    private final void S2(yd2 yd2Var) {
    }

    private final void S3(ab7 ab7Var) {
    }

    private final void T0(yd2 yd2Var) {
    }

    private final void T2(yd2 yd2Var) {
    }

    private final void T3(ab7 ab7Var) {
    }

    private final void U(yd2 yd2Var) {
    }

    private final void U0(yd2 yd2Var) {
    }

    private final void U2(yd2 yd2Var) {
    }

    private final void V(yd2 yd2Var) {
    }

    private final void V0(xa7 xa7Var) {
    }

    private final void X2(yd2 yd2Var) {
    }

    private final void Y0(xa7 xa7Var) {
    }

    private final void Y2(yd2 yd2Var) {
    }

    private final void Z1(yd2 yd2Var) {
    }

    private final void d1(yd2 yd2Var) {
    }

    private final void e2(yd2 yd2Var) {
    }

    private final void g2(yd2 yd2Var) {
    }

    private final void h0(yd2 yd2Var) {
    }

    private final void h3(String str) {
    }

    private final void i1(yd2 yd2Var) {
    }

    private final void i3(String str) {
    }

    private final void l2(yd2 yd2Var) {
    }

    private final void m0(yd2 yd2Var) {
    }

    private final void n3(yd2 yd2Var) {
    }

    private final void o3(yd2 yd2Var) {
    }

    private final void q1(yd2 yd2Var) {
    }

    private final void r1(yd2 yd2Var) {
    }

    private final void r3(yd2 yd2Var) {
    }

    private final void s0(yd2 yd2Var) {
    }

    private final void s3(yd2 yd2Var) {
    }

    private final void t3(ab7 ab7Var) {
    }

    private final void u3(ab7 ab7Var) {
    }

    private final void v0(yd2 yd2Var) {
    }

    private final void v3(yd2 yd2Var) {
    }

    private final void w3(yd2 yd2Var) {
    }

    private final void x1(yd2 yd2Var) {
    }

    private final void z3(yd2 yd2Var) {
    }

    private final void B0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void B3(yd2 yd2Var, boolean z) {
    }

    private final void D3(yd2 yd2Var, boolean z) {
    }

    private final void F(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void F3(yd2 yd2Var, boolean z) {
    }

    private final void H3(yd2 yd2Var, boolean z) {
    }

    private final void I(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void L2(String str, String str2) {
    }

    private final void M2(String str, String str2) {
    }

    private final void P1(yd2 yd2Var, int i) {
    }

    private final void R1(yd2 yd2Var, int i) {
    }

    private final void T1(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void U1(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void j3(yd2 yd2Var, long j) {
    }

    private final void k3(yd2 yd2Var, long j) {
    }

    private final void l1(yd2 yd2Var, rr0 rr0Var) {
    }

    private final void m1(yd2 yd2Var, rr0 rr0Var) {
    }

    private final void o2(yd2 yd2Var, int i) {
    }

    private final void p2(yd2 yd2Var, int i) {
    }

    private final void u1(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void v1(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void w0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void x3(yd2 yd2Var, hc8 hc8Var) {
    }

    private final void y3(yd2 yd2Var, hc8 hc8Var) {
    }

    @Override // ou3
    public final void n(Looper looper, cp8 cp8Var) {
    }

    private final void A(yd2 yd2Var, float f2, float f3) {
    }

    private final void A2(yd2 yd2Var, float f2, float f3) {
    }

    private final void C(yd2 yd2Var, float f2, float f3) {
    }

    private final void C3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void E3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void F1(yd2 yd2Var, int i, int i2) {
    }

    private final void G3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void I3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void N2(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void O1(yd2 yd2Var, int i, int i2) {
    }

    private final void O2(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void P0(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    private final void S0(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    private final void V2(yd2 yd2Var, float f2, float f3) {
    }

    private final void W2(yd2 yd2Var, float f2, float f3) {
    }

    private final void b3(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void c3(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void p3(yd2 yd2Var, float f2, float f3) {
    }

    private final void q3(yd2 yd2Var, float f2, float f3) {
    }

    private final void x2(yd2 yd2Var, float f2, float f3) {
    }

    private final void C2(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void D2(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void d3(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void e3(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void f3(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void g3(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void m2(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    private final void n2(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    private final void F2(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void G2(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void H2(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void I2(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void l3(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void m3(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void M0(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void O0(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void J3(ab7 ab7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void K3(ab7 ab7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
