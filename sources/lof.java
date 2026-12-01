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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class lof implements wr2, pda, b8c, y51, q28, sjb, xs3, ikc, e9d, ml0, kva, sc2, bb8 {
    public static lof b;
    public static final lof c = new lof(1);
    public static final lof d = new lof(2);
    public static final /* synthetic */ lof e = new lof(4);
    public static final lof f = new lof(5);
    public static final lof h = new lof(6);
    public static final lof n = new lof(7);
    public static final lof r = new lof(8);
    public static final /* synthetic */ lof s = new lof(9);
    public static final lof w = new lof(10);
    public static final lof x = new lof(11);
    public static final /* synthetic */ lof y = new lof(12);
    public final /* synthetic */ byte a;

    public /* synthetic */ lof(byte b2) {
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

    public static void U3(ayd aydVar, cb6 cb6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        synchronized (aydVar.G) {
            nwd nwdVar = (nwd) aydVar.G.remove(cb6Var);
            if (nwdVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            ha4 ha4Var = null;
            nwdVar.b.j().b = null;
            if (z) {
                gxe gxeVar = aydVar.B;
                ha4[] ha4VarArr = gxeVar == null ? null : gxeVar.b;
                if (ha4VarArr != null) {
                    int length = ha4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        ha4 ha4Var2 = ha4VarArr[i];
                        if ("location_updates_with_callback".equals(ha4Var2.a)) {
                            ha4Var = ha4Var2;
                            break;
                        }
                        i++;
                    }
                    if (ha4Var != null && ha4Var.b() >= 1) {
                        hdf hdfVar = (hdf) aydVar.k();
                        lud ludVar = new lud(Boolean.TRUE, taskCompletionSource);
                        Parcel R = hdfVar.R();
                        int i2 = ard.a;
                        R.writeInt(1);
                        int r2 = x3f.r(R, 20293);
                        x3f.q(R, 1, 4);
                        R.writeInt(2);
                        x3f.f(R, 3, nwdVar);
                        x3f.s(R, r2);
                        ard.c(R, ludVar);
                        hdfVar.V(R, 89);
                    }
                }
                hdf hdfVar2 = (hdf) aydVar.k();
                xud xudVar = new xud(taskCompletionSource);
                int i3 = nwd.c;
                IInterface queryLocalInterface = nwdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                IInterface shfVar = queryLocalInterface instanceof ilf ? (ilf) queryLocalInterface : new shf(nwdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                IInterface queryLocalInterface2 = xudVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                IInterface eseVar = queryLocalInterface2 instanceof p2f ? (p2f) queryLocalInterface2 : new ese(xudVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                Parcel R2 = hdfVar2.R();
                int i4 = ard.a;
                R2.writeInt(1);
                int r3 = x3f.r(R2, 20293);
                x3f.q(R2, 1, 4);
                R2.writeInt(2);
                x3f.f(R2, 5, shfVar.asBinder());
                x3f.f(R2, 6, eseVar.asBinder());
                x3f.s(R2, r3);
                hdfVar2.V(R2, 59);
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

    @Override // sjb
    public final int B(kq4 kq4Var) {
        String str = kq4Var.t;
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
        ue6.j(m00.i("Unsupported MIME type: ", str));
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

    @Override // bb8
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
    public final ri8 M1() {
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
    public final void P1(yc2 yc2Var, a88 a88Var) {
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
    public final void T(a87 a87Var) {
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
    public final boolean U1(a87 a87Var) {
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
                Object f2 = dn2Var.f(new a59(qdc.class, Executor.class));
                f2.getClass();
                return new w64((Executor) f2);
            case 4:
                return new dm7(dn2Var.H(cm7.class));
            default:
                return new cm7(dn2Var.c(txd.class));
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

    @Override // b8c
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

    @Override // xs3
    public final rs3 c(us3 us3Var, kq4 kq4Var) {
        if (kq4Var.x == null) {
            return null;
        }
        return new b64(new qs3(6001, new jfc()));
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

    @Override // pda
    public final Object e() {
        return new dn7(true);
    }

    @Override // sc2
    public final void e0(a87 a87Var) {
        byte b2 = this.a;
    }

    @Override // xs3
    public final ws3 f(us3 us3Var, kq4 kq4Var) {
        return ws3.t;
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

    @Override // sjb
    public final boolean i(kq4 kq4Var) {
        String str = kq4Var.t;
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

    @Override // pda
    public final void k(Object obj, sdc sdcVar) {
        yw4 a;
        Map a2 = ((dn7) obj).a();
        so8 n2 = uo8.n();
        for (Map.Entry entry : a2.entrySet()) {
            po8 po8Var = (po8) entry.getKey();
            Object value = entry.getValue();
            String str = po8Var.a;
            if (value instanceof Boolean) {
                xo8 v = zo8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((zo8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                xo8 v2 = zo8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((zo8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                xo8 v3 = zo8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((zo8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                xo8 v4 = zo8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((zo8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                xo8 v5 = zo8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((zo8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                xo8 v6 = zo8.v();
                v6.c();
                ((zo8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                xo8 v7 = zo8.v();
                vo8 o = wo8.o();
                o.c();
                ((wo8) o.b).l((Set) value);
                v7.c();
                ((zo8) v7.b).D((wo8) o.a());
                a = v7.a();
            } else {
                if (!(value instanceof byte[])) {
                    qmb.g("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                xo8 v8 = zo8.v();
                byte[] bArr = (byte[]) value;
                z51 j = z51.j(0, bArr.length, bArr);
                v8.c();
                ((zo8) v8.b).x(j);
                a = v8.a();
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((uo8) n2.b).m().put(str, (zo8) a);
        }
        uo8 uo8Var = (uo8) n2.a();
        int a3 = uo8Var.a(null);
        Logger logger = am2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        am2 am2Var = new am2(sdcVar, a3);
        uo8Var.b(am2Var);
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
    public final /* synthetic */ boolean m1(a87 a87Var) {
        byte b2 = this.a;
        return pp1.a(a87Var);
    }

    @Override // sc2
    public final boolean m2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // kva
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
    public final boolean n2(yc2 yc2Var, a87 a87Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // pda
    public final Object o(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            uo8 o = uo8.o(fileInputStream);
            dn7 dn7Var = new dn7(false);
            qo8[] qo8VarArr = (qo8[]) Arrays.copyOf(new qo8[0], 0);
            dn7Var.b();
            if (qo8VarArr.length > 0) {
                qo8 qo8Var = qo8VarArr[0];
                throw null;
            }
            Map l = o.l();
            l.getClass();
            for (Map.Entry entry : l.entrySet()) {
                String str = (String) entry.getKey();
                zo8 zo8Var = (zo8) entry.getValue();
                str.getClass();
                zo8Var.getClass();
                int u = zo8Var.u();
                switch (u == 0 ? -1 : ro8.a[yo8.F(u)]) {
                    case -1:
                        throw new dz2("Value case is null.", null);
                    case 0:
                    default:
                        throw new cr2();
                    case 1:
                        dn7Var.d(new po8(str), Boolean.valueOf(zo8Var.l()));
                        break;
                    case 2:
                        dn7Var.d(new po8(str), Float.valueOf(zo8Var.p()));
                        break;
                    case 3:
                        dn7Var.d(new po8(str), Double.valueOf(zo8Var.o()));
                        break;
                    case 4:
                        dn7Var.d(new po8(str), Integer.valueOf(zo8Var.q()));
                        break;
                    case 5:
                        dn7Var.d(new po8(str), Long.valueOf(zo8Var.r()));
                        break;
                    case 6:
                        po8 po8Var = new po8(str);
                        String s2 = zo8Var.s();
                        s2.getClass();
                        dn7Var.d(po8Var, s2);
                        break;
                    case 7:
                        po8 po8Var2 = new po8(str);
                        pu5 n2 = zo8Var.t().n();
                        n2.getClass();
                        dn7Var.d(po8Var2, vm2.m(n2));
                        break;
                    case 8:
                        po8 po8Var3 = new po8(str);
                        z51 m = zo8Var.m();
                        int size = m.size();
                        if (size == 0) {
                            bArr = qu5.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m.k(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        dn7Var.d(po8Var3, bArr);
                        break;
                    case 9:
                        throw new dz2("Value not set.", null);
                }
            }
            return new dn7(new LinkedHashMap(dn7Var.a()), true);
        } catch (cv5 e2) {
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
    @Override // e9d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ck0 p(String str, lf0 lf0Var, EnumMap enumMap) {
        int i;
        r44 r44Var;
        hu3 hu3Var;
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
            ue6.h(lf0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        r44 r44Var2 = r44.d;
        boolean parseBoolean = enumMap.containsKey(r44Var2) ? Boolean.parseBoolean(enumMap.get(r44Var2).toString()) : false;
        r44 r44Var3 = r44.e;
        if (enumMap.containsKey(r44Var3)) {
            String obj = enumMap.get(r44Var3).toString();
            if (obj == null) {
                s5d.j("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    ue6.j("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                r44Var = r44.f;
                if (enumMap.containsKey(r44Var)) {
                    enumMap.get(r44Var).getClass();
                    kic.d();
                    return null;
                }
                r44 r44Var4 = r44.c;
                int parseInt = enumMap.containsKey(r44Var4) ? Integer.parseInt(enumMap.get(r44Var4).toString()) : 30;
                r44 r44Var5 = r44.a;
                int parseInt2 = enumMap.containsKey(r44Var5) ? Integer.parseInt(enumMap.get(r44Var5).toString()) : 2;
                r44 r44Var6 = r44.b;
                Charset forName = enumMap.containsKey(r44Var6) ? Charset.forName(enumMap.get(r44Var6).toString()) : null;
                r44 r44Var7 = r44.h;
                boolean z5 = enumMap.containsKey(r44Var7) && Boolean.parseBoolean(enumMap.get(r44Var7).toString());
                if (parseInt2 < 0 || parseInt2 > 8) {
                    ue6.j("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i8 = 1 << (parseInt2 + 1);
                byte[] bArr = vy7.a;
                if (str.isEmpty()) {
                    throw new f40("Empty message not allowed");
                }
                if (2 == i) {
                    vy7.a(nr7.K1, str, "Consider specifying Compaction.AUTO instead of Compaction.TEXT");
                }
                if (forName == null && !z5) {
                    vy7.a(nr7.d4, str, "Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                }
                StringBuilder sb = new StringBuilder(str.length());
                if (z5) {
                    hu3Var = new hd1(str, forName);
                } else {
                    uy7 uy7Var = new uy7();
                    uy7Var.b = str;
                    Charset charset = vy7.e;
                    if (forName == null) {
                        forName = charset;
                        hu3Var = uy7Var;
                    } else {
                        hu3Var = uy7Var;
                        if (!charset.equals(forName)) {
                            xk1 a = xk1.a(forName);
                            hu3Var = uy7Var;
                            if (a != null) {
                                vy7.f(a.a[0], sb);
                                hu3Var = uy7Var;
                            }
                        }
                    }
                }
                int length = hu3Var.length();
                int F = yo8.F(i);
                if (F == 1) {
                    z = parseBoolean;
                    vy7.e(0, length, 0, hu3Var, sb);
                } else if (F == 2) {
                    z = parseBoolean;
                    if (z5) {
                        vy7.c(0, hu3Var.length(), 0, hu3Var, sb);
                    } else {
                        byte[] bytes = hu3Var.toString().getBytes(forName);
                        vy7.b(bytes.length, 1, sb, bytes);
                    }
                } else if (F != 3) {
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    loop0: while (i9 < length) {
                        while (i9 < length) {
                            if (hu3Var.b(i9)) {
                                vy7.f(hu3Var.a(i9), sb);
                                i9++;
                            } else {
                                int length2 = hu3Var.length();
                                char c4 = '0';
                                if (i9 < length2) {
                                    int i12 = i9;
                                    int i13 = 0;
                                    while (i12 < length2 && !hu3Var.b(i12)) {
                                        char charAt3 = hu3Var.charAt(i12);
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
                                    vy7.d(hu3Var, i9, i4, sb);
                                    i9 += i4;
                                    z3 = parseBoolean;
                                    z4 = z5;
                                    i10 = 2;
                                    i11 = 0;
                                } else {
                                    int length3 = hu3Var.length();
                                    int i15 = i9;
                                    while (true) {
                                        z3 = parseBoolean;
                                        if (i15 >= length3) {
                                            z4 = z5;
                                            break;
                                        }
                                        int i16 = 0;
                                        while (i16 < i14 && i15 < length3 && !hu3Var.b(i15)) {
                                            char charAt4 = hu3Var.charAt(i15);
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
                                            if (hu3Var.b(i15) || ((charAt2 = hu3Var.charAt(i15)) != '\t' && charAt2 != '\n' && charAt2 != '\r' && (charAt2 < ' ' || charAt2 > '~'))) {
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
                                        int e2 = vy7.e(i9, i5, i6, hu3Var, sb);
                                        i9 += i5;
                                        i11 = e2;
                                    } else {
                                        Charset charset2 = z4 ? null : forName;
                                        CharsetEncoder newEncoder = charset2 == null ? null : charset2.newEncoder();
                                        int length4 = hu3Var.length();
                                        int i17 = i9;
                                        while (i17 < length4) {
                                            int i18 = i17;
                                            int i19 = 0;
                                            while (i19 < 13 && !hu3Var.b(i18) && (charAt = hu3Var.charAt(i18)) >= '0' && charAt <= '9' && (i18 = i17 + (i19 = i19 + 1)) < length4) {
                                            }
                                            if (i19 >= 13) {
                                                break;
                                            }
                                            if (newEncoder != null && !newEncoder.canEncode(hu3Var.charAt(i17))) {
                                                char charAt5 = hu3Var.charAt(i17);
                                                throw new f40("Non-encodable character detected: " + charAt5 + " (Unicode: " + ((int) charAt5) + ')');
                                            }
                                            i17++;
                                        }
                                        int i20 = i17 - i9;
                                        if (i20 == 0) {
                                            i20 = 1;
                                        }
                                        byte[] bytes2 = z4 ? null : hu3Var.subSequence(i9, i9 + i20).toString().getBytes(forName);
                                        if (bytes2 != null ? bytes2.length == 1 : i20 == 1) {
                                            if (i10 == 0) {
                                                if (z4) {
                                                    vy7.c(i9, 1, 0, hu3Var, sb);
                                                } else {
                                                    vy7.b(1, 0, sb, bytes2);
                                                }
                                                i9 += i20;
                                            }
                                        }
                                        if (z4) {
                                            vy7.c(i9, i9 + i20, i10, hu3Var, sb);
                                        } else {
                                            vy7.b(bytes2.length, i10, sb, bytes2);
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
                    vy7.d(hu3Var, 0, length, sb);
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
                            ue6.j("Error correction level must be between 0 and 8!");
                            return null;
                        }
                        char[] cArr = new char[i8];
                        int length6 = sb4.length();
                        for (int i34 = 0; i34 < length6; i34++) {
                            int i35 = i8 - 1;
                            int charAt6 = (sb4.charAt(i34) + cArr[i35]) % 929;
                            while (true) {
                                iArr = imd.a;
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
                            hmd.a(130728, 17, mf0Var.b());
                            if (i40 == 0) {
                                int i41 = (i39 / 3) * 30;
                                i2 = yo8.g(i30, 1, 3, i41);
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
                            int[][] iArr3 = hmd.a;
                            hmd.a(iArr3[i40][i2], 17, mf0Var.b());
                            for (int i47 = 0; i47 < i29; i47++) {
                                hmd.a(iArr3[i40][concat.charAt(i38)], 17, mf0Var.b());
                                i38++;
                            }
                            if (z) {
                                hmd.a(260649, 1, mf0Var.b());
                            } else {
                                hmd.a(iArr3[i40][i3], 17, mf0Var.b());
                                hmd.a(260649, 18, mf0Var.b());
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
            r44Var = r44.f;
            if (enumMap.containsKey(r44Var)) {
            }
        }
        i = 1;
        r44Var = r44.f;
        if (enumMap.containsKey(r44Var)) {
        }
    }

    @Override // sc2
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // sc2
    public final frb p2() {
        byte b2 = this.a;
        return null;
    }

    @Override // sc2
    public final void q() {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void q1(x77 x77Var) {
        byte b2 = this.a;
    }

    @Override // sc2
    public final void q2(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override // ikc
    public final boolean r() {
        y40 y40Var = ctb.d5;
        if (y40Var == null) {
            y40Var = new y40();
            ctb.d5 = y40Var;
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

    @Override // ikc
    public final void s(boolean z, float[] fArr) {
        y40 y40Var = ctb.d5;
        if (y40Var == null) {
            y40Var = new y40();
            ctb.d5 = y40Var;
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
    @Override // sjb
    public final ujb v(kq4 kq4Var) {
        char c2;
        String str = kq4Var.t;
        List list = kq4Var.w;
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
                    m28 m28Var = new m28((byte[]) list.get(0));
                    int H = m28Var.H();
                    int H2 = m28Var.H();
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
                    as2Var.d = new qt3(719, 575, 0, 719, 0, 575);
                    as2Var.e = new pt3(0, new int[]{0, -1, -16777216, -8421505}, as2.i(), as2.j());
                    as2Var.f = new vt3(H, H2);
                    return as2Var;
                case 1:
                    return new rda((byte) 12);
                case 2:
                    return new uh4((byte) 21);
                case 3:
                    return new pob((byte) 4);
                case 4:
                    return new tcc(list);
                case 5:
                    return new wua(list);
                case 6:
                    return new msc(list);
                case 7:
                    return new hjb();
                case '\b':
                    return new rbc();
            }
        }
        ue6.j(m00.i("Unsupported MIME type: ", str));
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
    public final void w1(a87 a87Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // xs3
    public final int x(kq4 kq4Var) {
        return kq4Var.x != null ? 1 : 0;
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

    @Override // q28
    public final Object y(Uri uri, r83 r83Var) {
        return Long.valueOf(jhc.W(new BufferedReader(new InputStreamReader(r83Var)).readLine()));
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

    @Override // xs3
    public final void a() {
    }

    @Override // xs3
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

    private final void P3(a87 a87Var) {
    }

    private final void Q3(a87 a87Var) {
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

    private final void e1(x77 x77Var) {
    }

    private final void e2(yc2 yc2Var) {
    }

    private final void f1(x77 x77Var) {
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

    private final void o3(a87 a87Var) {
    }

    private final void p1(yc2 yc2Var) {
    }

    private final void p3(a87 a87Var) {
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

    private final void s3(yc2 yc2Var, a88 a88Var) {
    }

    private final void t2(yc2 yc2Var, int i) {
    }

    private final void t3(yc2 yc2Var, a88 a88Var) {
    }

    private final void v1(yc2 yc2Var, tq0 tq0Var) {
    }

    private final void w3(yc2 yc2Var, boolean z) {
    }

    private final void y3(yc2 yc2Var, boolean z) {
    }

    @Override // xs3
    public final void w(Looper looper, wk8 wk8Var) {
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

    private final void G3(a87 a87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void H3(a87 a87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
