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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jnf implements dr2, lca, w6c, n51, m18, nib, cs3, djc, b8d, bl0, gua, zb2, x98 {
    public static jnf b;
    public static final jnf c = new jnf(1);
    public static final jnf d = new jnf(2);
    public static final /* synthetic */ jnf e = new jnf(4);
    public static final jnf f = new jnf(5);
    public static final jnf h = new jnf(6);
    public static final jnf n = new jnf(7);
    public static final jnf r = new jnf(8);
    public static final /* synthetic */ jnf s = new jnf(9);
    public static final jnf w = new jnf(10);
    public static final jnf x = new jnf(11);
    public static final /* synthetic */ jnf y = new jnf(12);
    public final /* synthetic */ byte a;

    public /* synthetic */ jnf(byte b2) {
        this.a = b2;
    }

    public static rj0 C(byte[][] bArr, int i) {
        int i2 = i << 1;
        rj0 rj0Var = new rj0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = rj0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (rj0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    rj0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return rj0Var;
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
            throw new w40("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
        }
        if (str.startsWith("sk_")) {
            throw new w40("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
    }

    public static void U3(xwd xwdVar, ea6 ea6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        synchronized (xwdVar.G) {
            kvd kvdVar = (kvd) xwdVar.G.remove(ea6Var);
            if (kvdVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            l94 l94Var = null;
            kvdVar.b.j().b = null;
            if (z) {
                ewe eweVar = xwdVar.B;
                l94[] l94VarArr = eweVar == null ? null : eweVar.b;
                if (l94VarArr != null) {
                    int length = l94VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        l94 l94Var2 = l94VarArr[i];
                        if ("location_updates_with_callback".equals(l94Var2.a)) {
                            l94Var = l94Var2;
                            break;
                        }
                        i++;
                    }
                    if (l94Var != null && l94Var.b() >= 1) {
                        fcf fcfVar = (fcf) xwdVar.k();
                        htd htdVar = new htd(Boolean.TRUE, taskCompletionSource);
                        Parcel R = fcfVar.R();
                        int i2 = xpd.a;
                        R.writeInt(1);
                        int r2 = u2f.r(R, 20293);
                        u2f.q(R, 1, 4);
                        R.writeInt(2);
                        u2f.f(R, 3, kvdVar);
                        u2f.s(R, r2);
                        xpd.c(R, htdVar);
                        fcfVar.V(R, 89);
                    }
                }
                fcf fcfVar2 = (fcf) xwdVar.k();
                ttd ttdVar = new ttd(taskCompletionSource);
                int i3 = kvd.c;
                IInterface queryLocalInterface = kvdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                IInterface qgfVar = queryLocalInterface instanceof gkf ? (gkf) queryLocalInterface : new qgf(kvdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                IInterface queryLocalInterface2 = ttdVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                IInterface creVar = queryLocalInterface2 instanceof n1f ? (n1f) queryLocalInterface2 : new cre(ttdVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                Parcel R2 = fcfVar2.R();
                int i4 = xpd.a;
                R2.writeInt(1);
                int r3 = u2f.r(R2, 20293);
                u2f.q(R2, 1, 4);
                R2.writeInt(2);
                u2f.f(R2, 5, qgfVar.asBinder());
                u2f.f(R2, 6, creVar.asBinder());
                u2f.s(R2, r3);
                fcfVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override // zb2
    public final void A(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void A0(fc2 fc2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final boolean A1(hm hmVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // nib
    public final int B(np4 np4Var) {
        String str = np4Var.t;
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
        wd6.i(b00.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override // bl0
    public final float B0() {
        return -1.0f;
    }

    @Override // zb2
    public final void C0(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override // bl0
    public final float D0() {
        return -1.0f;
    }

    @Override // zb2
    public final boolean E(fc2 fc2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override // zb2
    public final void F(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void F1(fc2 fc2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void G(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final boolean G0(fc2 fc2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // zb2
    public final void G1(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void H(fc2 fc2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void I0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void I1(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void J0(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final nh8 J1() {
        byte b2 = this.a;
        return null;
    }

    @Override // zb2
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override // zb2
    public final void K0(fc2 fc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void K1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void L(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final boolean L1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // zb2
    public final boolean M() {
        byte b2 = this.a;
        return false;
    }

    @Override // zb2
    public final String M0(fc2 fc2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // zb2
    public final void M1(fc2 fc2Var, x68 x68Var) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override // zb2
    public final void N0(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void N1(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void O(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final int P(fc2 fc2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // zb2
    public final boolean P0(fc2 fc2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // zb2
    public final void Q(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void Q0() {
        byte b2 = this.a;
    }

    @Override // bl0
    public final int Q1() {
        return 0;
    }

    @Override // zb2
    public final boolean R1(a77 a77Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // zb2
    public final lv1 S() {
        byte b2 = this.a;
        return null;
    }

    @Override // zb2
    public final void T(a77 a77Var) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void T1(fc2 fc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void U(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void U0(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void U1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // x98
    public final /* bridge */ /* synthetic */ Object V(zh9 zh9Var) {
        return null;
    }

    @Override // zb2
    public final void V0(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final boolean V1(fc2 fc2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // zb2
    public final void W(fc2 fc2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final boolean W1(fc2 fc2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // bl0
    public final int X() {
        return 0;
    }

    @Override // zb2
    public final void Y(int i) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void Y0(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override // zb2
    public final CharacterStyle a0(fc2 fc2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // zb2
    public final void a1(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void a2(fc2 fc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // w6c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // zb2
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override // dr2
    public final Object b0(km2 km2Var) {
        switch (this.a) {
            case 1:
                Object h2 = km2Var.h(new y39(lcc.class, Executor.class));
                h2.getClass();
                return new a64((Executor) h2);
            case 4:
                return new dl7(km2Var.G(cl7.class));
            default:
                return new cl7(km2Var.d(qwd.class));
        }
    }

    @Override // cs3
    public final wr3 c(zr3 zr3Var, np4 np4Var) {
        if (np4Var.x == null) {
            return null;
        }
        return new f54(new vr3(6001, new eec()));
    }

    @Override // zb2
    public final boolean c0() {
        byte b2 = this.a;
        return false;
    }

    @Override // zb2
    public final void c1(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void d() {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void d0(a77 a77Var) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void d2() {
        byte b2 = this.a;
    }

    @Override // lca
    public final Object e() {
        return new dm7(true);
    }

    @Override // zb2
    public final void e2(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override // cs3
    public final bs3 f(zr3 zr3Var, np4 np4Var) {
        return bs3.t;
    }

    @Override // zb2
    public final void f1(fc2 fc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // n51
    public final byte[] g(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // zb2
    public final void g0(String str) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final boolean h() {
        byte b2 = this.a;
        return true;
    }

    @Override // zb2
    public final void h0(fc2 fc2Var, int i) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void h1(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void h2(fc2 fc2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void i() {
        byte b2 = this.a;
    }

    @Override // zb2
    public final boolean i1() {
        byte b2 = this.a;
        return false;
    }

    @Override // zb2
    public final boolean i2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // nib
    public final boolean j(np4 np4Var) {
        String str = np4Var.t;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // zb2
    public final void j0(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final /* synthetic */ boolean j1(a77 a77Var) {
        byte b2 = this.a;
        return dp1.a(a77Var);
    }

    @Override // zb2
    public final boolean j2(fc2 fc2Var, a77 a77Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // zb2
    public final void k(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final boolean k0(fc2 fc2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // zb2
    public final boolean k1(fc2 fc2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // zb2
    public final void k2() {
        byte b2 = this.a;
    }

    @Override // djc
    public final boolean l() {
        o40 o40Var = xrb.d5;
        if (o40Var == null) {
            o40Var = new o40();
            xrb.d5 = o40Var;
        }
        return o40Var.i != null;
    }

    @Override // zb2
    public final void l0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void l1(fc2 fc2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final zpb l2() {
        byte b2 = this.a;
        return null;
    }

    @Override // zb2
    public final void m(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // bl0
    public final float m1() {
        return 0.0f;
    }

    @Override // zb2
    public final void m2(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override // lca
    public final void n(Object obj, ncc nccVar) {
        bw4 a;
        Map a2 = ((dm7) obj).a();
        nn8 n2 = pn8.n();
        for (Map.Entry entry : a2.entrySet()) {
            kn8 kn8Var = (kn8) entry.getKey();
            Object value = entry.getValue();
            String str = kn8Var.a;
            if (value instanceof Boolean) {
                sn8 v = un8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((un8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                sn8 v2 = un8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((un8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                sn8 v3 = un8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((un8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                sn8 v4 = un8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((un8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                sn8 v5 = un8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((un8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                sn8 v6 = un8.v();
                v6.c();
                ((un8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                sn8 v7 = un8.v();
                qn8 o = rn8.o();
                o.c();
                ((rn8) o.b).l((Set) value);
                v7.c();
                ((un8) v7.b).D((rn8) o.a());
                a = v7.a();
            } else {
                if (!(value instanceof byte[])) {
                    llb.g("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                sn8 v8 = un8.v();
                byte[] bArr = (byte[]) value;
                o51 j = o51.j(0, bArr.length, bArr);
                v8.c();
                ((un8) v8.b).x(j);
                a = v8.a();
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((pn8) n2.b).m().put(str, (un8) a);
        }
        pn8 pn8Var = (pn8) n2.a();
        int a3 = pn8Var.a(null);
        Logger logger = hl2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        hl2 hl2Var = new hl2(nccVar, a3);
        pn8Var.b(hl2Var);
        if (hl2Var.d > 0) {
            hl2Var.j();
        }
    }

    @Override // zb2
    public final void n0(fc2 fc2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void n1(x67 x67Var) {
        byte b2 = this.a;
    }

    @Override // gua
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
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

    @Override // zb2
    public final boolean o0(fc2 fc2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // lca
    public final Object p(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            pn8 o = pn8.o(fileInputStream);
            dm7 dm7Var = new dm7(false);
            ln8[] ln8VarArr = (ln8[]) Arrays.copyOf(new ln8[0], 0);
            dm7Var.b();
            if (ln8VarArr.length > 0) {
                ln8 ln8Var = ln8VarArr[0];
                throw null;
            }
            Map l = o.l();
            l.getClass();
            for (Map.Entry entry : l.entrySet()) {
                String str = (String) entry.getKey();
                un8 un8Var = (un8) entry.getValue();
                str.getClass();
                un8Var.getClass();
                int u = un8Var.u();
                switch (u == 0 ? -1 : mn8.a[tn8.F(u)]) {
                    case -1:
                        throw new ky2("Value case is null.", null);
                    case 0:
                    default:
                        throw new jq2();
                    case 1:
                        dm7Var.d(new kn8(str), Boolean.valueOf(un8Var.l()));
                        break;
                    case 2:
                        dm7Var.d(new kn8(str), Float.valueOf(un8Var.p()));
                        break;
                    case 3:
                        dm7Var.d(new kn8(str), Double.valueOf(un8Var.o()));
                        break;
                    case 4:
                        dm7Var.d(new kn8(str), Integer.valueOf(un8Var.q()));
                        break;
                    case 5:
                        dm7Var.d(new kn8(str), Long.valueOf(un8Var.r()));
                        break;
                    case 6:
                        kn8 kn8Var = new kn8(str);
                        String s2 = un8Var.s();
                        s2.getClass();
                        dm7Var.d(kn8Var, s2);
                        break;
                    case 7:
                        kn8 kn8Var2 = new kn8(str);
                        rt5 n2 = un8Var.t().n();
                        n2.getClass();
                        dm7Var.d(kn8Var2, cm2.m(n2));
                        break;
                    case 8:
                        kn8 kn8Var3 = new kn8(str);
                        o51 m = un8Var.m();
                        int size = m.size();
                        if (size == 0) {
                            bArr = st5.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m.k(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        dm7Var.d(kn8Var3, bArr);
                        break;
                    case 9:
                        throw new ky2("Value not set.", null);
                }
            }
            return new dm7(new LinkedHashMap(dm7Var.a()), true);
        } catch (eu5 e2) {
            throw new ky2("Unable to parse preferences proto.", e2);
        }
    }

    @Override // bl0
    public final int p0() {
        return 0;
    }

    @Override // bl0
    public final int p1() {
        return 0;
    }

    @Override // zb2
    public final void q() {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void q0(fc2 fc2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void q1(fc2 fc2Var, int i) {
        byte b2 = this.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // nib
    public final pib r(np4 np4Var) {
        char c2;
        String str = np4Var.t;
        List list = np4Var.w;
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
                    hr2 hr2Var = new hr2();
                    i18 i18Var = new i18((byte[]) list.get(0));
                    int H = i18Var.H();
                    int H2 = i18Var.H();
                    Paint paint = new Paint();
                    hr2Var.a = paint;
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    paint.setPathEffect(null);
                    Paint paint2 = new Paint();
                    hr2Var.b = paint2;
                    paint2.setStyle(Paint.Style.FILL);
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                    paint2.setPathEffect(null);
                    hr2Var.c = new Canvas();
                    hr2Var.d = new vs3(719, 575, 0, 719, 0, 575);
                    hr2Var.e = new us3(0, new int[]{0, -1, -16777216, -8421505}, hr2.j(), hr2.k());
                    hr2Var.f = new at3(H, H2);
                    return hr2Var;
                case 1:
                    return new nca((byte) 12);
                case 2:
                    return new bj4((byte) 19);
                case 3:
                    return new ylc((byte) 2);
                case 4:
                    return new obc(list);
                case 5:
                    return new sta(list);
                case 6:
                    return new jrc(list);
                case 7:
                    return new cib();
                case '\b':
                    return new mac();
            }
        }
        wd6.i(b00.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override // zb2
    public final void r0() {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void r1(fc2 fc2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final boolean s0(fc2 fc2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // zb2
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // zb2
    public final void t1(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void u(fc2 fc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void u0(fc2 fc2Var, long j) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void u1(fc2 fc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        n01.u(fc2Var.getContext(), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0547  */
    @Override // b8d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rj0 v(String str, bf0 bf0Var, EnumMap enumMap) {
        int i;
        u34 u34Var;
        mt3 mt3Var;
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
        if (bf0Var != bf0.c) {
            wd6.h(bf0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        u34 u34Var2 = u34.d;
        boolean parseBoolean = enumMap.containsKey(u34Var2) ? Boolean.parseBoolean(enumMap.get(u34Var2).toString()) : false;
        u34 u34Var3 = u34.e;
        if (enumMap.containsKey(u34Var3)) {
            String obj = enumMap.get(u34Var3).toString();
            if (obj == null) {
                p4d.j("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    wd6.i("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                u34Var = u34.f;
                if (enumMap.containsKey(u34Var)) {
                    enumMap.get(u34Var).getClass();
                    fhc.d();
                    return null;
                }
                u34 u34Var4 = u34.c;
                int parseInt = enumMap.containsKey(u34Var4) ? Integer.parseInt(enumMap.get(u34Var4).toString()) : 30;
                u34 u34Var5 = u34.a;
                int parseInt2 = enumMap.containsKey(u34Var5) ? Integer.parseInt(enumMap.get(u34Var5).toString()) : 2;
                u34 u34Var6 = u34.b;
                Charset forName = enumMap.containsKey(u34Var6) ? Charset.forName(enumMap.get(u34Var6).toString()) : null;
                u34 u34Var7 = u34.h;
                boolean z5 = enumMap.containsKey(u34Var7) && Boolean.parseBoolean(enumMap.get(u34Var7).toString());
                if (parseInt2 < 0 || parseInt2 > 8) {
                    wd6.i("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i8 = 1 << (parseInt2 + 1);
                byte[] bArr = rx7.a;
                if (str.isEmpty()) {
                    throw new v30("Empty message not allowed");
                }
                if (2 == i) {
                    rx7.a(lq7.K1, str, "Consider specifying Compaction.AUTO instead of Compaction.TEXT");
                }
                if (forName == null && !z5) {
                    rx7.a(lq7.d4, str, "Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                }
                StringBuilder sb = new StringBuilder(str.length());
                if (z5) {
                    mt3Var = new zh4(str, forName);
                } else {
                    qx7 qx7Var = new qx7();
                    qx7Var.b = str;
                    Charset charset = rx7.e;
                    if (forName == null) {
                        forName = charset;
                        mt3Var = qx7Var;
                    } else {
                        mt3Var = qx7Var;
                        if (!charset.equals(forName)) {
                            lk1 a = lk1.a(forName);
                            mt3Var = qx7Var;
                            if (a != null) {
                                rx7.f(a.a[0], sb);
                                mt3Var = qx7Var;
                            }
                        }
                    }
                }
                int length = mt3Var.length();
                int F = tn8.F(i);
                if (F == 1) {
                    z = parseBoolean;
                    rx7.e(0, length, 0, mt3Var, sb);
                } else if (F == 2) {
                    z = parseBoolean;
                    if (z5) {
                        rx7.c(0, mt3Var.length(), 0, mt3Var, sb);
                    } else {
                        byte[] bytes = mt3Var.toString().getBytes(forName);
                        rx7.b(bytes.length, 1, sb, bytes);
                    }
                } else if (F != 3) {
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    loop0: while (i9 < length) {
                        while (i9 < length) {
                            if (mt3Var.i(i9)) {
                                rx7.f(mt3Var.h(i9), sb);
                                i9++;
                            } else {
                                int length2 = mt3Var.length();
                                char c4 = '0';
                                if (i9 < length2) {
                                    int i12 = i9;
                                    int i13 = 0;
                                    while (i12 < length2 && !mt3Var.i(i12)) {
                                        char charAt3 = mt3Var.charAt(i12);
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
                                    rx7.d(mt3Var, i9, i4, sb);
                                    i9 += i4;
                                    z3 = parseBoolean;
                                    z4 = z5;
                                    i10 = 2;
                                    i11 = 0;
                                } else {
                                    int length3 = mt3Var.length();
                                    int i15 = i9;
                                    while (true) {
                                        z3 = parseBoolean;
                                        if (i15 >= length3) {
                                            z4 = z5;
                                            break;
                                        }
                                        int i16 = 0;
                                        while (i16 < i14 && i15 < length3 && !mt3Var.i(i15)) {
                                            char charAt4 = mt3Var.charAt(i15);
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
                                            if (mt3Var.i(i15) || ((charAt2 = mt3Var.charAt(i15)) != '\t' && charAt2 != '\n' && charAt2 != '\r' && (charAt2 < ' ' || charAt2 > '~'))) {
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
                                        int e2 = rx7.e(i9, i5, i6, mt3Var, sb);
                                        i9 += i5;
                                        i11 = e2;
                                    } else {
                                        Charset charset2 = z4 ? null : forName;
                                        CharsetEncoder newEncoder = charset2 == null ? null : charset2.newEncoder();
                                        int length4 = mt3Var.length();
                                        int i17 = i9;
                                        while (i17 < length4) {
                                            int i18 = i17;
                                            int i19 = 0;
                                            while (i19 < 13 && !mt3Var.i(i18) && (charAt = mt3Var.charAt(i18)) >= '0' && charAt <= '9' && (i18 = i17 + (i19 = i19 + 1)) < length4) {
                                            }
                                            if (i19 >= 13) {
                                                break;
                                            }
                                            if (newEncoder != null && !newEncoder.canEncode(mt3Var.charAt(i17))) {
                                                char charAt5 = mt3Var.charAt(i17);
                                                throw new v30("Non-encodable character detected: " + charAt5 + " (Unicode: " + ((int) charAt5) + ')');
                                            }
                                            i17++;
                                        }
                                        int i20 = i17 - i9;
                                        if (i20 == 0) {
                                            i20 = 1;
                                        }
                                        byte[] bytes2 = z4 ? null : mt3Var.subSequence(i9, i9 + i20).toString().getBytes(forName);
                                        if (bytes2 != null ? bytes2.length == 1 : i20 == 1) {
                                            if (i10 == 0) {
                                                if (z4) {
                                                    rx7.c(i9, 1, 0, mt3Var, sb);
                                                } else {
                                                    rx7.b(1, 0, sb, bytes2);
                                                }
                                                i9 += i20;
                                            }
                                        }
                                        if (z4) {
                                            rx7.c(i9, i9 + i20, i10, mt3Var, sb);
                                        } else {
                                            rx7.b(bytes2.length, i10, sb, bytes2);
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
                    rx7.d(mt3Var, 0, length, sb);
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
                            throw new v30("Unable to fit message in columns");
                        }
                        int i29 = iArr2[c2];
                        int i30 = iArr2[c3];
                        int i31 = (i29 * i30) - i8 > length5 + 1 ? (r5 - length5) - 1 : 0;
                        if (length5 + i8 + 1 > 929) {
                            throw new v30("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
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
                            wd6.i("Error correction level must be between 0 and 8!");
                            return null;
                        }
                        char[] cArr = new char[i8];
                        int length6 = sb4.length();
                        for (int i34 = 0; i34 < length6; i34++) {
                            int i35 = i8 - 1;
                            int charAt6 = (sb4.charAt(i34) + cArr[i35]) % 929;
                            while (true) {
                                iArr = fld.a;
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
                        cf0 cf0Var = new cf0();
                        cf0Var.d = new df0[i30];
                        for (int i37 = 0; i37 < i30; i37++) {
                            ((df0[]) cf0Var.d)[i37] = new df0(((i29 + 4) * 17) + 1);
                        }
                        cf0Var.c = i29 * 17;
                        cf0Var.b = i30;
                        cf0Var.a = -1;
                        String concat = sb4.concat(sb6);
                        int i38 = 0;
                        for (int i39 = 0; i39 < i30; i39++) {
                            int i40 = i39 % 3;
                            cf0Var.a++;
                            eld.a(130728, 17, cf0Var.b());
                            if (i40 == 0) {
                                int i41 = (i39 / 3) * 30;
                                i2 = tn8.g(i30, 1, 3, i41);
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
                            int[][] iArr3 = eld.a;
                            eld.a(iArr3[i40][i2], 17, cf0Var.b());
                            for (int i47 = 0; i47 < i29; i47++) {
                                eld.a(iArr3[i40][concat.charAt(i38)], 17, cf0Var.b());
                                i38++;
                            }
                            if (z) {
                                eld.a(260649, 1, cf0Var.b());
                            } else {
                                eld.a(iArr3[i40][i3], 17, cf0Var.b());
                                eld.a(260649, 18, cf0Var.b());
                            }
                        }
                        byte[][] d2 = cf0Var.d(1, 4);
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
                        byte[][] d3 = cf0Var.d(min, min << 2);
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
            u34Var = u34.f;
            if (enumMap.containsKey(u34Var)) {
            }
        }
        i = 1;
        u34Var = u34.f;
        if (enumMap.containsKey(u34Var)) {
        }
    }

    @Override // zb2
    public final void v1(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override // m18
    public final Object w(Uri uri, x73 x73Var) {
        return Long.valueOf(egc.W(new BufferedReader(new InputStreamReader(x73Var)).readLine()));
    }

    @Override // zb2
    public final boolean w0(fc2 fc2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // zb2
    public final boolean w1() {
        byte b2 = this.a;
        return false;
    }

    @Override // cs3
    public final int x(np4 np4Var) {
        return np4Var.x != null ? 1 : 0;
    }

    @Override // bl0
    public final int x0() {
        return 0;
    }

    @Override // bl0
    public final int x1() {
        return 0;
    }

    @Override // djc
    public final void y(boolean z, float[] fArr) {
        o40 o40Var = xrb.d5;
        if (o40Var == null) {
            o40Var = new o40();
            xrb.d5 = o40Var;
        }
        o40Var.d(z, fArr);
    }

    @Override // zb2
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // zb2
    public final void y1(fc2 fc2Var, iq0 iq0Var) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void z(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // zb2
    public final void z1() {
        byte b2 = this.a;
    }

    private final void E0() {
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

    private final void e0() {
    }

    private final void f0() {
    }

    private final void u2() {
    }

    private final void v2() {
    }

    private final void z0() {
    }

    @Override // cs3
    public final void a() {
    }

    @Override // cs3
    public final void release() {
    }

    private final void D1(fc2 fc2Var) {
    }

    private final void E1(fc2 fc2Var) {
    }

    private final void E2(fc2 fc2Var) {
    }

    private final void F0(fc2 fc2Var) {
    }

    private final void F2(fc2 fc2Var) {
    }

    private final void H0(fc2 fc2Var) {
    }

    private final void K2(fc2 fc2Var) {
    }

    private final void K3(int i) {
    }

    private final void L2(fc2 fc2Var) {
    }

    private final void L3(int i) {
    }

    private final void M2(fc2 fc2Var) {
    }

    private final void N2(fc2 fc2Var) {
    }

    private final void O2(fc2 fc2Var) {
    }

    private final void P1(fc2 fc2Var) {
    }

    private final void P2(fc2 fc2Var) {
    }

    private final void P3(a77 a77Var) {
    }

    private final void Q3(a77 a77Var) {
    }

    private final void R0(fc2 fc2Var) {
    }

    private final void S0(fc2 fc2Var) {
    }

    private final void S1(fc2 fc2Var) {
    }

    private final void S2(fc2 fc2Var) {
    }

    private final void T2(fc2 fc2Var) {
    }

    private final void b1(fc2 fc2Var) {
    }

    private final void c3(String str) {
    }

    private final void d1(fc2 fc2Var) {
    }

    private final void d3(String str) {
    }

    private final void e1(x67 x67Var) {
    }

    private final void g1(x67 x67Var) {
    }

    private final void g2(fc2 fc2Var) {
    }

    private final void i0(fc2 fc2Var) {
    }

    private final void i3(fc2 fc2Var) {
    }

    private final void j3(fc2 fc2Var) {
    }

    private final void m0(fc2 fc2Var) {
    }

    private final void m3(fc2 fc2Var) {
    }

    private final void n2(fc2 fc2Var) {
    }

    private final void n3(fc2 fc2Var) {
    }

    private final void o1(fc2 fc2Var) {
    }

    private final void o2(fc2 fc2Var) {
    }

    private final void o3(a77 a77Var) {
    }

    private final void p2(fc2 fc2Var) {
    }

    private final void p3(a77 a77Var) {
    }

    private final void q3(fc2 fc2Var) {
    }

    private final void r3(fc2 fc2Var) {
    }

    private final void s1(fc2 fc2Var) {
    }

    private final void t0(fc2 fc2Var) {
    }

    private final void u3(fc2 fc2Var) {
    }

    private final void v0(fc2 fc2Var) {
    }

    private final void v3(fc2 fc2Var) {
    }

    private final void A3(fc2 fc2Var, boolean z) {
    }

    private final void B1(fc2 fc2Var, iq0 iq0Var) {
    }

    private final void C1(fc2 fc2Var, iq0 iq0Var) {
    }

    private final void C3(fc2 fc2Var, boolean z) {
    }

    private final void G2(String str, String str2) {
    }

    private final void H1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void H2(String str, String str2) {
    }

    private final void J(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void L0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void R(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void Z1(fc2 fc2Var, int i) {
    }

    private final void b2(fc2 fc2Var, int i) {
    }

    private final void c2(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void e3(fc2 fc2Var, long j) {
    }

    private final void f2(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void f3(fc2 fc2Var, long j) {
    }

    private final void s2(fc2 fc2Var, int i) {
    }

    private final void s3(fc2 fc2Var, x68 x68Var) {
    }

    private final void t2(fc2 fc2Var, int i) {
    }

    private final void t3(fc2 fc2Var, x68 x68Var) {
    }

    private final void w3(fc2 fc2Var, boolean z) {
    }

    private final void y3(fc2 fc2Var, boolean z) {
    }

    @Override // cs3
    public final void s(Looper looper, sj8 sj8Var) {
    }

    private final void B3(fc2 fc2Var, boolean z, boolean z2) {
    }

    private final void D(fc2 fc2Var, float f2, float f3) {
    }

    private final void D3(fc2 fc2Var, boolean z, boolean z2) {
    }

    private final void I(fc2 fc2Var, float f2, float f3) {
    }

    private final void I2(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void J2(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void Q2(fc2 fc2Var, float f2, float f3) {
    }

    private final void R2(fc2 fc2Var, float f2, float f3) {
    }

    private final void W2(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void X0(fc2 fc2Var, TLObject tLObject, boolean z) {
    }

    private final void X1(fc2 fc2Var, int i, int i2) {
    }

    private final void X2(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Y1(fc2 fc2Var, int i, int i2) {
    }

    private final void Z0(fc2 fc2Var, TLObject tLObject, boolean z) {
    }

    private final void k3(fc2 fc2Var, float f2, float f3) {
    }

    private final void l3(fc2 fc2Var, float f2, float f3) {
    }

    private final void w2(fc2 fc2Var, float f2, float f3) {
    }

    private final void x2(fc2 fc2Var, float f2, float f3) {
    }

    private final void x3(fc2 fc2Var, boolean z, boolean z2) {
    }

    private final void z3(fc2 fc2Var, boolean z, boolean z2) {
    }

    private final void Y2(fc2 fc2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void Z2(fc2 fc2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void a3(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void b3(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void q2(fc2 fc2Var, float f2, float f3, boolean z) {
    }

    private final void r2(fc2 fc2Var, float f2, float f3, boolean z) {
    }

    private final void y2(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void z2(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void A2(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void B2(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void C2(fc2 fc2Var, int i, float f2, float f3, boolean z) {
    }

    private final void D2(fc2 fc2Var, int i, float f2, float f3, boolean z) {
    }

    private final void g3(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void h3(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void T0(fc2 fc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void W0(fc2 fc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void G3(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void H3(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
