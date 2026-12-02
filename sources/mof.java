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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class mof implements wr2, qda, d8c, y51, r28, tjb, ws3, lkc, f9d, ml0, lva, sc2, cb8 {
    public static mof b;
    public static final mof c = new mof(1);
    public static final mof d = new mof(2);
    public static final /* synthetic */ mof e = new mof(4);
    public static final mof f = new mof(5);
    public static final mof h = new mof(6);
    public static final mof n = new mof(7);
    public static final mof r = new mof(8);
    public static final /* synthetic */ mof s = new mof(9);
    public static final mof w = new mof(10);
    public static final mof x = new mof(11);
    public static final /* synthetic */ mof y = new mof(12);
    public final /* synthetic */ byte a;

    public /* synthetic */ mof(byte b2) {
        this.a = b2;
    }

    public static ck0 C(byte[][] bArr, int i) {
        int i2 = i << 1;
        ck0 ck0Var = new ck0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = ck0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (ck0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    ck0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return ck0Var;
    }

    public static byte[][] O3(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static void R3(String str) {
        if (str == null || str.length() == 0) {
            throw new g50("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
        }
        if (str.startsWith("sk_")) {
            throw new g50("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
    }

    public static void U3(byd bydVar, cb6 cb6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        synchronized (bydVar.G) {
            owd owdVar = (owd) bydVar.G.remove(cb6Var);
            if (owdVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            ga4 ga4Var = null;
            owdVar.b.j().b = null;
            if (z) {
                hxe hxeVar = bydVar.B;
                ga4[] ga4VarArr = hxeVar == null ? null : hxeVar.b;
                if (ga4VarArr != null) {
                    int length = ga4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        ga4 ga4Var2 = ga4VarArr[i];
                        if ("location_updates_with_callback".equals(ga4Var2.a)) {
                            ga4Var = ga4Var2;
                            break;
                        }
                        i++;
                    }
                    if (ga4Var != null && ga4Var.b() >= 1) {
                        idf idfVar = (idf) bydVar.k();
                        mud mudVar = new mud(Boolean.TRUE, taskCompletionSource);
                        Parcel R = idfVar.R();
                        int i2 = brd.a;
                        R.writeInt(1);
                        int r2 = y3f.r(R, 20293);
                        y3f.q(R, 1, 4);
                        R.writeInt(2);
                        y3f.f(R, 3, owdVar);
                        y3f.s(R, r2);
                        brd.c(R, mudVar);
                        idfVar.V(R, 89);
                    }
                }
                idf idfVar2 = (idf) bydVar.k();
                yud yudVar = new yud(taskCompletionSource);
                int i3 = owd.c;
                IInterface queryLocalInterface = owdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                IInterface thfVar = queryLocalInterface instanceof jlf ? (jlf) queryLocalInterface : new thf(owdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                IInterface queryLocalInterface2 = yudVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                IInterface fseVar = queryLocalInterface2 instanceof q2f ? (q2f) queryLocalInterface2 : new fse(yudVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                Parcel R2 = idfVar2.R();
                int i4 = brd.a;
                R2.writeInt(1);
                int r3 = y3f.r(R2, 20293);
                y3f.q(R2, 1, 4);
                R2.writeInt(2);
                y3f.f(R2, 5, thfVar.asBinder());
                y3f.f(R2, 6, fseVar.asBinder());
                y3f.s(R2, r3);
                idfVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override // sc2
    public final void A(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final boolean A0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // tjb
    public final int B(jq4 jq4Var) {
        String str = jq4Var.t;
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
        te6.i(m00.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override // sc2
    public final void B1(yc2 yc2Var, tq0 tq0Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void C1() {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void D0(yc2 yc2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final boolean D1(gm gmVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // sc2
    public final boolean E(yc2 yc2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override // sc2
    public final void F(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void F0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void G(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void H(yc2 yc2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void I1(yc2 yc2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // cb8
    public final /* bridge */ /* synthetic */ Object J(dj9 dj9Var) {
        return null;
    }

    @Override // sc2
    public final boolean J0(yc2 yc2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // sc2
    public final void J1(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override // ml0
    public final int K1() {
        return 0;
    }

    @Override // sc2
    public final void L0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void L1(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void M(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void M0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final si8 M1() {
        byte b2 = this.a;
        return null;
    }

    @Override // sc2
    public final boolean N() {
        byte b2 = this.a;
        return false;
    }

    @Override // sc2
    public final void N0(yc2 yc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void N1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final int O() {
        byte b2 = this.a;
        return 0;
    }

    @Override // sc2
    public final boolean O1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // sc2
    public final void P(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final String P0(yc2 yc2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // sc2
    public final void P1(yc2 yc2Var, b88 b88Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final int Q(yc2 yc2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // sc2
    public final void Q0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void Q1(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void R(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final xv1 S() {
        byte b2 = this.a;
        return null;
    }

    @Override // sc2
    public final boolean S0(yc2 yc2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // sc2
    public final void T(z77 z77Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void T0() {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void U(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void U0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final boolean U1(z77 z77Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // ml0
    public final int V() {
        return 0;
    }

    @Override // sc2
    public final void V0(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void W(yc2 yc2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void W1(yc2 yc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // wr2
    public final Object X(dn2 dn2Var) {
        switch (this.a) {
            case 1:
                Object f2 = dn2Var.f(new c59(sdc.class, Executor.class));
                f2.getClass();
                return new v64((Executor) f2);
            case 4:
                return new dm7(dn2Var.H(cm7.class));
            default:
                return new cm7(dn2Var.c(uxd.class));
        }
    }

    @Override // sc2
    public final void X0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void X1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void Y(int i) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final boolean Y1(yc2 yc2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // sc2
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override // sc2
    public final void Z0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final boolean Z1(yc2 yc2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // sc2
    public final CharacterStyle a0(yc2 yc2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // d8c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // sc2
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override // sc2
    public final void b1(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // ws3
    public final qs3 c(ts3 ts3Var, jq4 jq4Var) {
        if (jq4Var.x == null) {
            return null;
        }
        return new a64(new ps3(6001, new lfc()));
    }

    @Override // sc2
    public final void d() {
        byte b2 = this.a;
    }

    @Override // sc2
    public final boolean d0() {
        byte b2 = this.a;
        return false;
    }

    @Override // sc2
    public final void d2(yc2 yc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // qda
    public final Object e() {
        return new dn7(true);
    }

    @Override // sc2
    public final void e0(z77 z77Var) {
        byte b2 = this.a;
    }

    @Override // ws3
    public final vs3 f(ts3 ts3Var, jq4 jq4Var) {
        return vs3.t;
    }

    @Override // sc2
    public final boolean g() {
        byte b2 = this.a;
        return true;
    }

    @Override // ml0
    public final int g0() {
        return 0;
    }

    @Override // ml0
    public final float g1() {
        return 0.0f;
    }

    @Override // sc2
    public final void g2() {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void h() {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void h0(String str) {
        byte b2 = this.a;
    }

    @Override // ml0
    public final int h1() {
        return 0;
    }

    @Override // tjb
    public final boolean i(jq4 jq4Var) {
        String str = jq4Var.t;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // sc2
    public final void i0(yc2 yc2Var, int i) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void i1(yc2 yc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void i2(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override // y51
    public final byte[] j(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // qda
    public final void k(Object obj, udc udcVar) {
        xw4 a;
        Map a2 = ((dn7) obj).a();
        to8 n2 = vo8.n();
        for (Map.Entry entry : a2.entrySet()) {
            qo8 qo8Var = (qo8) entry.getKey();
            Object value = entry.getValue();
            String str = qo8Var.a;
            if (value instanceof Boolean) {
                yo8 v = ap8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((ap8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                yo8 v2 = ap8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((ap8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                yo8 v3 = ap8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((ap8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                yo8 v4 = ap8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((ap8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                yo8 v5 = ap8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((ap8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                yo8 v6 = ap8.v();
                v6.c();
                ((ap8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                yo8 v7 = ap8.v();
                wo8 o = xo8.o();
                o.c();
                ((xo8) o.b).l((Set) value);
                v7.c();
                ((ap8) v7.b).D((xo8) o.a());
                a = v7.a();
            } else {
                if (!(value instanceof byte[])) {
                    rmb.g("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                yo8 v8 = ap8.v();
                byte[] bArr = (byte[]) value;
                z51 j = z51.j(0, bArr.length, bArr);
                v8.c();
                ((ap8) v8.b).x(j);
                a = v8.a();
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((vo8) n2.b).m().put(str, (ap8) a);
        }
        vo8 vo8Var = (vo8) n2.a();
        int a3 = vo8Var.a(null);
        Logger logger = am2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        am2 am2Var = new am2(udcVar, a3);
        vo8Var.b(am2Var);
        if (am2Var.d > 0) {
            am2Var.j();
        }
    }

    @Override // sc2
    public final void k0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void k1(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void l(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final boolean l0(yc2 yc2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // sc2
    public final boolean l1() {
        byte b2 = this.a;
        return false;
    }

    @Override // sc2
    public final void l2(yc2 yc2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void m(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void m0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final /* synthetic */ boolean m1(z77 z77Var) {
        byte b2 = this.a;
        return pp1.a(z77Var);
    }

    @Override // sc2
    public final boolean m2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // lva
    public final StackTraceElement[] n(StackTraceElement[] stackTraceElementArr) {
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

    @Override // sc2
    public final boolean n1(yc2 yc2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // sc2
    public final boolean n2(yc2 yc2Var, z77 z77Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // qda
    public final Object o(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            vo8 o = vo8.o(fileInputStream);
            dn7 dn7Var = new dn7(false);
            ro8[] ro8VarArr = (ro8[]) Arrays.copyOf(new ro8[0], 0);
            dn7Var.b();
            if (ro8VarArr.length > 0) {
                ro8 ro8Var = ro8VarArr[0];
                throw null;
            }
            Map l = o.l();
            l.getClass();
            for (Map.Entry entry : l.entrySet()) {
                String str = (String) entry.getKey();
                ap8 ap8Var = (ap8) entry.getValue();
                str.getClass();
                ap8Var.getClass();
                int u = ap8Var.u();
                switch (u == 0 ? -1 : so8.a[zo8.F(u)]) {
                    case -1:
                        throw new dz2("Value case is null.", null);
                    case 0:
                    default:
                        throw new cr2();
                    case 1:
                        dn7Var.d(new qo8(str), Boolean.valueOf(ap8Var.l()));
                        break;
                    case 2:
                        dn7Var.d(new qo8(str), Float.valueOf(ap8Var.p()));
                        break;
                    case 3:
                        dn7Var.d(new qo8(str), Double.valueOf(ap8Var.o()));
                        break;
                    case 4:
                        dn7Var.d(new qo8(str), Integer.valueOf(ap8Var.q()));
                        break;
                    case 5:
                        dn7Var.d(new qo8(str), Long.valueOf(ap8Var.r()));
                        break;
                    case 6:
                        qo8 qo8Var = new qo8(str);
                        String s2 = ap8Var.s();
                        s2.getClass();
                        dn7Var.d(qo8Var, s2);
                        break;
                    case 7:
                        qo8 qo8Var2 = new qo8(str);
                        ou5 n2 = ap8Var.t().n();
                        n2.getClass();
                        dn7Var.d(qo8Var2, vm2.m(n2));
                        break;
                    case 8:
                        qo8 qo8Var3 = new qo8(str);
                        z51 m = ap8Var.m();
                        int size = m.size();
                        if (size == 0) {
                            bArr = pu5.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m.k(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        dn7Var.d(qo8Var3, bArr);
                        break;
                    case 9:
                        throw new dz2("Value not set.", null);
                }
            }
            return new dn7(new LinkedHashMap(dn7Var.a()), true);
        } catch (bv5 e2) {
            throw new dz2("Unable to parse preferences proto.", e2);
        }
    }

    @Override // sc2
    public final void o0(yc2 yc2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void o1(yc2 yc2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void o2() {
        byte b2 = this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0547  */
    @Override // f9d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ck0 p(String str, lf0 lf0Var, EnumMap enumMap) {
        int i;
        q44 q44Var;
        gu3 gu3Var;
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
        if (lf0Var != lf0.c) {
            te6.h(lf0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        q44 q44Var2 = q44.d;
        boolean parseBoolean = enumMap.containsKey(q44Var2) ? Boolean.parseBoolean(enumMap.get(q44Var2).toString()) : false;
        q44 q44Var3 = q44.e;
        if (enumMap.containsKey(q44Var3)) {
            String obj = enumMap.get(q44Var3).toString();
            if (obj == null) {
                u5d.j("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    te6.i("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                q44Var = q44.f;
                if (enumMap.containsKey(q44Var)) {
                    enumMap.get(q44Var).getClass();
                    nic.d();
                    return null;
                }
                q44 q44Var4 = q44.c;
                int parseInt = enumMap.containsKey(q44Var4) ? Integer.parseInt(enumMap.get(q44Var4).toString()) : 30;
                q44 q44Var5 = q44.a;
                int parseInt2 = enumMap.containsKey(q44Var5) ? Integer.parseInt(enumMap.get(q44Var5).toString()) : 2;
                q44 q44Var6 = q44.b;
                Charset forName = enumMap.containsKey(q44Var6) ? Charset.forName(enumMap.get(q44Var6).toString()) : null;
                q44 q44Var7 = q44.h;
                boolean z5 = enumMap.containsKey(q44Var7) && Boolean.parseBoolean(enumMap.get(q44Var7).toString());
                if (parseInt2 < 0 || parseInt2 > 8) {
                    te6.i("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i8 = 1 << (parseInt2 + 1);
                byte[] bArr = wy7.a;
                if (str.isEmpty()) {
                    throw new f40("Empty message not allowed");
                }
                if (2 == i) {
                    wy7.a(or7.K1, str, "Consider specifying Compaction.AUTO instead of Compaction.TEXT");
                }
                if (forName == null && !z5) {
                    wy7.a(or7.d4, str, "Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                }
                StringBuilder sb = new StringBuilder(str.length());
                if (z5) {
                    gu3Var = new hd1(str, forName);
                } else {
                    vy7 vy7Var = new vy7();
                    vy7Var.b = str;
                    Charset charset = wy7.e;
                    if (forName == null) {
                        forName = charset;
                        gu3Var = vy7Var;
                    } else {
                        gu3Var = vy7Var;
                        if (!charset.equals(forName)) {
                            xk1 a = xk1.a(forName);
                            gu3Var = vy7Var;
                            if (a != null) {
                                wy7.f(a.a[0], sb);
                                gu3Var = vy7Var;
                            }
                        }
                    }
                }
                int length = gu3Var.length();
                int F = zo8.F(i);
                if (F == 1) {
                    z = parseBoolean;
                    wy7.e(0, length, 0, gu3Var, sb);
                } else if (F == 2) {
                    z = parseBoolean;
                    if (z5) {
                        wy7.c(0, gu3Var.length(), 0, gu3Var, sb);
                    } else {
                        byte[] bytes = gu3Var.toString().getBytes(forName);
                        wy7.b(bytes.length, 1, sb, bytes);
                    }
                } else if (F != 3) {
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    loop0: while (i9 < length) {
                        while (i9 < length) {
                            if (gu3Var.b(i9)) {
                                wy7.f(gu3Var.a(i9), sb);
                                i9++;
                            } else {
                                int length2 = gu3Var.length();
                                char c4 = '0';
                                if (i9 < length2) {
                                    int i12 = i9;
                                    int i13 = 0;
                                    while (i12 < length2 && !gu3Var.b(i12)) {
                                        char charAt3 = gu3Var.charAt(i12);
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
                                    wy7.d(gu3Var, i9, i4, sb);
                                    i9 += i4;
                                    z3 = parseBoolean;
                                    z4 = z5;
                                    i10 = 2;
                                    i11 = 0;
                                } else {
                                    int length3 = gu3Var.length();
                                    int i15 = i9;
                                    while (true) {
                                        z3 = parseBoolean;
                                        if (i15 >= length3) {
                                            z4 = z5;
                                            break;
                                        }
                                        int i16 = 0;
                                        while (i16 < i14 && i15 < length3 && !gu3Var.b(i15)) {
                                            char charAt4 = gu3Var.charAt(i15);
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
                                            if (gu3Var.b(i15) || ((charAt2 = gu3Var.charAt(i15)) != '\t' && charAt2 != '\n' && charAt2 != '\r' && (charAt2 < ' ' || charAt2 > '~'))) {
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
                                        int e2 = wy7.e(i9, i5, i6, gu3Var, sb);
                                        i9 += i5;
                                        i11 = e2;
                                    } else {
                                        Charset charset2 = z4 ? null : forName;
                                        CharsetEncoder newEncoder = charset2 == null ? null : charset2.newEncoder();
                                        int length4 = gu3Var.length();
                                        int i17 = i9;
                                        while (i17 < length4) {
                                            int i18 = i17;
                                            int i19 = 0;
                                            while (i19 < 13 && !gu3Var.b(i18) && (charAt = gu3Var.charAt(i18)) >= '0' && charAt <= '9' && (i18 = i17 + (i19 = i19 + 1)) < length4) {
                                            }
                                            if (i19 >= 13) {
                                                break;
                                            }
                                            if (newEncoder != null && !newEncoder.canEncode(gu3Var.charAt(i17))) {
                                                char charAt5 = gu3Var.charAt(i17);
                                                throw new f40("Non-encodable character detected: " + charAt5 + " (Unicode: " + ((int) charAt5) + ')');
                                            }
                                            i17++;
                                        }
                                        int i20 = i17 - i9;
                                        if (i20 == 0) {
                                            i20 = 1;
                                        }
                                        byte[] bytes2 = z4 ? null : gu3Var.subSequence(i9, i9 + i20).toString().getBytes(forName);
                                        if (bytes2 != null ? bytes2.length == 1 : i20 == 1) {
                                            if (i10 == 0) {
                                                if (z4) {
                                                    wy7.c(i9, 1, 0, gu3Var, sb);
                                                } else {
                                                    wy7.b(1, 0, sb, bytes2);
                                                }
                                                i9 += i20;
                                            }
                                        }
                                        if (z4) {
                                            wy7.c(i9, i9 + i20, i10, gu3Var, sb);
                                        } else {
                                            wy7.b(bytes2.length, i10, sb, bytes2);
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
                    wy7.d(gu3Var, 0, length, sb);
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
                            throw new f40("Unable to fit message in columns");
                        }
                        int i29 = iArr2[c2];
                        int i30 = iArr2[c3];
                        int i31 = (i29 * i30) - i8 > length5 + 1 ? (r5 - length5) - 1 : 0;
                        if (length5 + i8 + 1 > 929) {
                            throw new f40("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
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
                            te6.i("Error correction level must be between 0 and 8!");
                            return null;
                        }
                        char[] cArr = new char[i8];
                        int length6 = sb4.length();
                        for (int i34 = 0; i34 < length6; i34++) {
                            int i35 = i8 - 1;
                            int charAt6 = (sb4.charAt(i34) + cArr[i35]) % 929;
                            while (true) {
                                iArr = jmd.a;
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
                        mf0 mf0Var = new mf0();
                        mf0Var.d = new nf0[i30];
                        for (int i37 = 0; i37 < i30; i37++) {
                            ((nf0[]) mf0Var.d)[i37] = new nf0(((i29 + 4) * 17) + 1);
                        }
                        mf0Var.c = i29 * 17;
                        mf0Var.b = i30;
                        mf0Var.a = -1;
                        String concat = sb4.concat(sb6);
                        int i38 = 0;
                        for (int i39 = 0; i39 < i30; i39++) {
                            int i40 = i39 % 3;
                            mf0Var.a++;
                            imd.a(130728, 17, mf0Var.b());
                            if (i40 == 0) {
                                int i41 = (i39 / 3) * 30;
                                i2 = zo8.g(i30, 1, 3, i41);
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
                            int[][] iArr3 = imd.a;
                            imd.a(iArr3[i40][i2], 17, mf0Var.b());
                            for (int i47 = 0; i47 < i29; i47++) {
                                imd.a(iArr3[i40][concat.charAt(i38)], 17, mf0Var.b());
                                i38++;
                            }
                            if (z) {
                                imd.a(260649, 1, mf0Var.b());
                            } else {
                                imd.a(iArr3[i40][i3], 17, mf0Var.b());
                                imd.a(260649, 18, mf0Var.b());
                            }
                        }
                        byte[][] d2 = mf0Var.d(1, 4);
                        if (d2[0].length < d2.length) {
                            d2 = O3(d2);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int min = Math.min(0 / d2[0].length, 0 / d2.length);
                        if (min <= 1) {
                            return C(d2, parseInt);
                        }
                        byte[][] d3 = mf0Var.d(min, min << 2);
                        if (z2) {
                            d3 = O3(d3);
                        }
                        return C(d3, parseInt);
                    }
                }
                c2 = 0;
                c3 = 1;
                if (iArr2 != null) {
                }
            }
            i = 0;
            q44Var = q44.f;
            if (enumMap.containsKey(q44Var)) {
            }
        }
        i = 1;
        q44Var = q44.f;
        if (enumMap.containsKey(q44Var)) {
        }
    }

    @Override // sc2
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // sc2
    public final hrb p2() {
        byte b2 = this.a;
        return null;
    }

    @Override // sc2
    public final void q() {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void q1(w77 w77Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void q2(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override // lkc
    public final boolean r() {
        y40 y40Var = etb.d5;
        if (y40Var == null) {
            y40Var = new y40();
            etb.d5 = y40Var;
        }
        return y40Var.i != null;
    }

    @Override // sc2
    public final void r0(yc2 yc2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // ml0
    public final int r1() {
        return 0;
    }

    @Override // lkc
    public final void s(boolean z, float[] fArr) {
        y40 y40Var = etb.d5;
        if (y40Var == null) {
            y40Var = new y40();
            etb.d5 = y40Var;
        }
        y40Var.d(z, fArr);
    }

    @Override // sc2
    public final void s0() {
        byte b2 = this.a;
    }

    @Override // sc2
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // sc2
    public final boolean t0(yc2 yc2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // sc2
    public final void t1(yc2 yc2Var, int i) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void u(yc2 yc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // ml0
    public final int u0() {
        return 0;
    }

    @Override // sc2
    public final void u1(yc2 yc2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // tjb
    public final vjb v(jq4 jq4Var) {
        char c2;
        String str = jq4Var.t;
        List list = jq4Var.w;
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
                    as2 as2Var = new as2();
                    n28 n28Var = new n28((byte[]) list.get(0));
                    int H = n28Var.H();
                    int H2 = n28Var.H();
                    Paint paint = new Paint();
                    as2Var.a = paint;
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    paint.setPathEffect(null);
                    Paint paint2 = new Paint();
                    as2Var.b = paint2;
                    paint2.setStyle(Paint.Style.FILL);
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                    paint2.setPathEffect(null);
                    as2Var.c = new Canvas();
                    as2Var.d = new pt3(719, 575, 0, 719, 0, 575);
                    as2Var.e = new ot3(0, new int[]{0, -1, -16777216, -8421505}, as2.i(), as2.j());
                    as2Var.f = new ut3(H, H2);
                    return as2Var;
                case 1:
                    return new sda((byte) 12);
                case 2:
                    return new th4((byte) 21);
                case 3:
                    return new qob((byte) 4);
                case 4:
                    return new vcc(list);
                case 5:
                    return new xua(list);
                case 6:
                    return new osc(list);
                case 7:
                    return new ijb();
                case '\b':
                    return new ubc();
            }
        }
        te6.i(m00.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override // sc2
    public final void v0(yc2 yc2Var, long j) {
        byte b2 = this.a;
    }

    @Override // ml0
    public final float w0() {
        return -1.0f;
    }

    @Override // sc2
    public final void w1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // ws3
    public final int x(jq4 jq4Var) {
        return jq4Var.x != null ? 1 : 0;
    }

    @Override // sc2
    public final boolean x0(yc2 yc2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // sc2
    public final void x1(yc2 yc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        y01.u(yc2Var.getContext(), str);
    }

    @Override // r28
    public final Object y(Uri uri, r83 r83Var) {
        return Long.valueOf(mhc.W(new BufferedReader(new InputStreamReader(r83Var)).readLine()));
    }

    @Override // ml0
    public final float y0() {
        return -1.0f;
    }

    @Override // sc2
    public final void y1(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void z(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final boolean z1() {
        byte b2 = this.a;
        return false;
    }

    private final void B0() {
    }

    private final void C0() {
    }

    private final void E3() {
    }

    private final void F3() {
    }

    private final void I3() {
    }

    private final void J3() {
    }

    private final void M3() {
    }

    private final void N3() {
    }

    private final void S3() {
    }

    private final void T3() {
    }

    private final void U2() {
    }

    private final void V2() {
    }

    private final void c0() {
    }

    private final void f0() {
    }

    private final void u2() {
    }

    private final void v2() {
    }

    @Override // ws3
    public final void a() {
    }

    @Override // ws3
    public final void release() {
    }

    private final void A1(yc2 yc2Var) {
    }

    private final void E0(yc2 yc2Var) {
    }

    private final void E1(yc2 yc2Var) {
    }

    private final void E2(yc2 yc2Var) {
    }

    private final void F2(yc2 yc2Var) {
    }

    private final void G0(yc2 yc2Var) {
    }

    private final void H1(yc2 yc2Var) {
    }

    private final void K0(yc2 yc2Var) {
    }

    private final void K2(yc2 yc2Var) {
    }

    private final void K3(int i) {
    }

    private final void L2(yc2 yc2Var) {
    }

    private final void L3(int i) {
    }

    private final void M2(yc2 yc2Var) {
    }

    private final void N2(yc2 yc2Var) {
    }

    private final void O0(yc2 yc2Var) {
    }

    private final void O2(yc2 yc2Var) {
    }

    private final void P2(yc2 yc2Var) {
    }

    private final void P3(z77 z77Var) {
    }

    private final void Q3(z77 z77Var) {
    }

    private final void R1(yc2 yc2Var) {
    }

    private final void S2(yc2 yc2Var) {
    }

    private final void T2(yc2 yc2Var) {
    }

    private final void c1(yc2 yc2Var) {
    }

    private final void c3(String str) {
    }

    private final void d1(yc2 yc2Var) {
    }

    private final void d3(String str) {
    }

    private final void e1(w77 w77Var) {
    }

    private final void e2(yc2 yc2Var) {
    }

    private final void f1(w77 w77Var) {
    }

    private final void f2(yc2 yc2Var) {
    }

    private final void h2(yc2 yc2Var) {
    }

    private final void i3(yc2 yc2Var) {
    }

    private final void j0(yc2 yc2Var) {
    }

    private final void j1(yc2 yc2Var) {
    }

    private final void j2(yc2 yc2Var) {
    }

    private final void j3(yc2 yc2Var) {
    }

    private final void m3(yc2 yc2Var) {
    }

    private final void n0(yc2 yc2Var) {
    }

    private final void n3(yc2 yc2Var) {
    }

    private final void o3(z77 z77Var) {
    }

    private final void p1(yc2 yc2Var) {
    }

    private final void p3(z77 z77Var) {
    }

    private final void q0(yc2 yc2Var) {
    }

    private final void q3(yc2 yc2Var) {
    }

    private final void r3(yc2 yc2Var) {
    }

    private final void u3(yc2 yc2Var) {
    }

    private final void v3(yc2 yc2Var) {
    }

    private final void z0(yc2 yc2Var) {
    }

    private final void A3(yc2 yc2Var, boolean z) {
    }

    private final void C3(yc2 yc2Var, boolean z) {
    }

    private final void F1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void G1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void G2(String str, String str2) {
    }

    private final void H0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void H2(String str, String str2) {
    }

    private final void I0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void L(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void V1(yc2 yc2Var, int i) {
    }

    private final void a2(yc2 yc2Var, int i) {
    }

    private final void b0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void b2(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void c2(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void e3(yc2 yc2Var, long j) {
    }

    private final void f3(yc2 yc2Var, long j) {
    }

    private final void s1(yc2 yc2Var, tq0 tq0Var) {
    }

    private final void s2(yc2 yc2Var, int i) {
    }

    private final void s3(yc2 yc2Var, b88 b88Var) {
    }

    private final void t2(yc2 yc2Var, int i) {
    }

    private final void t3(yc2 yc2Var, b88 b88Var) {
    }

    private final void v1(yc2 yc2Var, tq0 tq0Var) {
    }

    private final void w3(yc2 yc2Var, boolean z) {
    }

    private final void y3(yc2 yc2Var, boolean z) {
    }

    @Override // ws3
    public final void w(Looper looper, yk8 yk8Var) {
    }

    private final void B3(yc2 yc2Var, boolean z, boolean z2) {
    }

    private final void D(yc2 yc2Var, float f2, float f3) {
    }

    private final void D3(yc2 yc2Var, boolean z, boolean z2) {
    }

    private final void I(yc2 yc2Var, float f2, float f3) {
    }

    private final void I2(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void J2(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void Q2(yc2 yc2Var, float f2, float f3) {
    }

    private final void R2(yc2 yc2Var, float f2, float f3) {
    }

    private final void S1(yc2 yc2Var, int i, int i2) {
    }

    private final void T1(yc2 yc2Var, int i, int i2) {
    }

    private final void W2(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void X2(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Y0(yc2 yc2Var, TLObject tLObject, boolean z) {
    }

    private final void a1(yc2 yc2Var, TLObject tLObject, boolean z) {
    }

    private final void k3(yc2 yc2Var, float f2, float f3) {
    }

    private final void l3(yc2 yc2Var, float f2, float f3) {
    }

    private final void w2(yc2 yc2Var, float f2, float f3) {
    }

    private final void x2(yc2 yc2Var, float f2, float f3) {
    }

    private final void x3(yc2 yc2Var, boolean z, boolean z2) {
    }

    private final void z3(yc2 yc2Var, boolean z, boolean z2) {
    }

    private final void Y2(yc2 yc2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void Z2(yc2 yc2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void a3(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void b3(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void k2(yc2 yc2Var, float f2, float f3, boolean z) {
    }

    private final void r2(yc2 yc2Var, float f2, float f3, boolean z) {
    }

    private final void y2(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void z2(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void A2(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void B2(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void C2(yc2 yc2Var, int i, float f2, float f3, boolean z) {
    }

    private final void D2(yc2 yc2Var, int i, float f2, float f3, boolean z) {
    }

    private final void g3(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void h3(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void R0(yc2 yc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void W0(yc2 yc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void G3(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void H3(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
