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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dmf implements zr2, lba, z5c, m61, r08, qhb, xs3, gic, v6d, bm0, hta, vc2, b98 {
    public static dmf b;
    public static final dmf c = new dmf(1);
    public static final dmf d = new dmf(2);
    public static final /* synthetic */ dmf e = new dmf(4);
    public static final dmf f = new dmf(5);
    public static final dmf h = new dmf(6);
    public static final dmf n = new dmf(7);
    public static final dmf r = new dmf(8);
    public static final /* synthetic */ dmf s = new dmf(9);
    public static final dmf w = new dmf(10);
    public static final dmf x = new dmf(11);
    public static final /* synthetic */ dmf y = new dmf(12);
    public final /* synthetic */ byte a;

    public /* synthetic */ dmf(byte b2) {
        this.a = b2;
    }

    public static rk0 B(byte[][] bArr, int i) {
        int i2 = i << 1;
        rk0 rk0Var = new rk0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = rk0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (rk0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    rk0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return rk0Var;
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
            throw new w50("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
        }
        if (str.startsWith("sk_")) {
            throw new w50("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
    }

    public static void U3(rvd rvdVar, w96 w96Var, boolean z, TaskCompletionSource taskCompletionSource) {
        synchronized (rvdVar.G) {
            dud dudVar = (dud) rvdVar.G.remove(w96Var);
            if (dudVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            da4 da4Var = null;
            dudVar.b.j().b = null;
            if (z) {
                xue xueVar = rvdVar.B;
                da4[] da4VarArr = xueVar == null ? null : xueVar.b;
                if (da4VarArr != null) {
                    int length = da4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        da4 da4Var2 = da4VarArr[i];
                        if ("location_updates_with_callback".equals(da4Var2.a)) {
                            da4Var = da4Var2;
                            break;
                        }
                        i++;
                    }
                    if (da4Var != null && da4Var.b() >= 1) {
                        zaf zafVar = (zaf) rvdVar.k();
                        bsd bsdVar = new bsd(Boolean.TRUE, taskCompletionSource);
                        Parcel R = zafVar.R();
                        int i2 = rod.a;
                        R.writeInt(1);
                        int r2 = m1f.r(R, 20293);
                        m1f.q(R, 1, 4);
                        R.writeInt(2);
                        m1f.f(R, 3, dudVar);
                        m1f.s(R, r2);
                        rod.c(R, bsdVar);
                        zafVar.V(R, 89);
                    }
                }
                zaf zafVar2 = (zaf) rvdVar.k();
                nsd nsdVar = new nsd(taskCompletionSource);
                int i3 = dud.c;
                IInterface queryLocalInterface = dudVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                IInterface kffVar = queryLocalInterface instanceof ajf ? (ajf) queryLocalInterface : new kff(dudVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                IInterface queryLocalInterface2 = nsdVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                IInterface wpeVar = queryLocalInterface2 instanceof g0f ? (g0f) queryLocalInterface2 : new wpe(nsdVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                Parcel R2 = zafVar2.R();
                int i4 = rod.a;
                R2.writeInt(1);
                int r3 = m1f.r(R2, 20293);
                m1f.q(R2, 1, 4);
                R2.writeInt(2);
                m1f.f(R2, 5, kffVar.asBinder());
                m1f.f(R2, 6, wpeVar.asBinder());
                m1f.s(R2, r3);
                zafVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override // vc2
    public final void A(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void A0(bd2 bd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final boolean A1(hn hnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // bm0
    public final float B0() {
        return -1.0f;
    }

    @Override // r08
    public final Object C(Uri uri, t83 t83Var) {
        return Long.valueOf(ifc.W(new BufferedReader(new InputStreamReader(t83Var)).readLine()));
    }

    @Override // vc2
    public final void C0(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override // bm0
    public final float D0() {
        return -1.0f;
    }

    @Override // vc2
    public final boolean E(bd2 bd2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override // vc2
    public final void F(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void F1(bd2 bd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void G(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final boolean G0(bd2 bd2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // vc2
    public final void G1(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void H(bd2 bd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void I0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void I1(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void J0(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final og8 J1() {
        byte b2 = this.a;
        return null;
    }

    @Override // vc2
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override // vc2
    public final void K0(bd2 bd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void K1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void L(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final boolean L1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // vc2
    public final boolean M() {
        byte b2 = this.a;
        return false;
    }

    @Override // vc2
    public final String M0(bd2 bd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // vc2
    public final void M1(bd2 bd2Var, z58 z58Var) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override // vc2
    public final void N0(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void N1(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void O(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final int P(bd2 bd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // vc2
    public final boolean P0(bd2 bd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // vc2
    public final void Q(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void Q0() {
        byte b2 = this.a;
    }

    @Override // bm0
    public final int Q1() {
        return 0;
    }

    @Override // vc2
    public final boolean R1(s67 s67Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // vc2
    public final iw1 S() {
        byte b2 = this.a;
        return null;
    }

    @Override // vc2
    public final void T(s67 s67Var) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void T0(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void T1(bd2 bd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void U(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void U0(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void U1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // b98
    public final /* bridge */ /* synthetic */ Object V(ch9 ch9Var) {
        return null;
    }

    @Override // vc2
    public final boolean V1(bd2 bd2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // vc2
    public final void W(bd2 bd2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final boolean W1(bd2 bd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // bm0
    public final int X() {
        return 0;
    }

    @Override // vc2
    public final void X0(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void Y(int i) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override // vc2
    public final void Z0(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final CharacterStyle a0(bd2 bd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // vc2
    public final void a2(bd2 bd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // z5c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // vc2
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override // zr2
    public final Object b0(hn2 hn2Var) {
        switch (this.a) {
            case 1:
                Object g = hn2Var.g(new z29(pbc.class, Executor.class));
                g.getClass();
                return new t64((Executor) g);
            case 4:
                return new wk7(hn2Var.G(vk7.class));
            default:
                return new vk7(hn2Var.d(kvd.class));
        }
    }

    @Override // vc2
    public final void b1(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // xs3
    public final rs3 c(us3 us3Var, np4 np4Var) {
        if (np4Var.x == null) {
            return null;
        }
        return new y54(new qs3(6001, new idc()));
    }

    @Override // vc2
    public final boolean c0() {
        byte b2 = this.a;
        return false;
    }

    @Override // vc2
    public final void d() {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void d0(s67 s67Var) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void d2() {
        byte b2 = this.a;
    }

    @Override // lba
    public final Object e() {
        return new wl7(true);
    }

    @Override // vc2
    public final void e2(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override // xs3
    public final ws3 f(us3 us3Var, np4 np4Var) {
        return ws3.t;
    }

    @Override // vc2
    public final void f1(bd2 bd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // m61
    public final byte[] g(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // vc2
    public final void g0(String str) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final boolean h() {
        byte b2 = this.a;
        return true;
    }

    @Override // vc2
    public final void h0(bd2 bd2Var, int i) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void h1(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void h2(bd2 bd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void i() {
        byte b2 = this.a;
    }

    @Override // vc2
    public final boolean i1() {
        byte b2 = this.a;
        return false;
    }

    @Override // vc2
    public final boolean i2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // qhb
    public final boolean j(np4 np4Var) {
        String str = np4Var.t;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // vc2
    public final void j0(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final /* synthetic */ boolean j1(s67 s67Var) {
        byte b2 = this.a;
        return bq1.a(s67Var);
    }

    @Override // vc2
    public final boolean j2(bd2 bd2Var, s67 s67Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // vc2
    public final void k(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final boolean k0(bd2 bd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // vc2
    public final boolean k1(bd2 bd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // vc2
    public final void k2() {
        byte b2 = this.a;
    }

    @Override // gic
    public final boolean l() {
        o50 o50Var = brb.d5;
        if (o50Var == null) {
            o50Var = new o50();
            brb.d5 = o50Var;
        }
        return o50Var.i != null;
    }

    @Override // vc2
    public final void l0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void l1(bd2 bd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final dpb l2() {
        byte b2 = this.a;
        return null;
    }

    @Override // vc2
    public final void m(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // bm0
    public final float m1() {
        return 0.0f;
    }

    @Override // vc2
    public final void m2(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override // lba
    public final void n(Object obj, rbc rbcVar) {
        bw4 a;
        Map a2 = ((wl7) obj).a();
        om8 n2 = qm8.n();
        for (Map.Entry entry : a2.entrySet()) {
            lm8 lm8Var = (lm8) entry.getKey();
            Object value = entry.getValue();
            String str = lm8Var.a;
            if (value instanceof Boolean) {
                tm8 v = vm8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((vm8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                tm8 v2 = vm8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((vm8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                tm8 v3 = vm8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((vm8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                tm8 v4 = vm8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((vm8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                tm8 v5 = vm8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((vm8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                tm8 v6 = vm8.v();
                v6.c();
                ((vm8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                tm8 v7 = vm8.v();
                rm8 o = sm8.o();
                o.c();
                ((sm8) o.b).l((Set) value);
                v7.c();
                ((vm8) v7.b).D((sm8) o.a());
                a = v7.a();
            } else {
                if (!(value instanceof byte[])) {
                    okb.g("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                tm8 v8 = vm8.v();
                byte[] bArr = (byte[]) value;
                n61 j = n61.j(0, bArr.length, bArr);
                v8.c();
                ((vm8) v8.b).x(j);
                a = v8.a();
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((qm8) n2.b).m().put(str, (vm8) a);
        }
        qm8 qm8Var = (qm8) n2.a();
        int a3 = qm8Var.a(null);
        Logger logger = em2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        em2 em2Var = new em2(rbcVar, a3);
        qm8Var.b(em2Var);
        if (em2Var.d > 0) {
            em2Var.j();
        }
    }

    @Override // vc2
    public final void n0(bd2 bd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void n1(p67 p67Var) {
        byte b2 = this.a;
    }

    @Override // hta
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

    @Override // vc2
    public final boolean o0(bd2 bd2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // lba
    public final Object p(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            qm8 o = qm8.o(fileInputStream);
            wl7 wl7Var = new wl7(false);
            mm8[] mm8VarArr = (mm8[]) Arrays.copyOf(new mm8[0], 0);
            wl7Var.b();
            if (mm8VarArr.length > 0) {
                mm8 mm8Var = mm8VarArr[0];
                throw null;
            }
            Map l = o.l();
            l.getClass();
            for (Map.Entry entry : l.entrySet()) {
                String str = (String) entry.getKey();
                vm8 vm8Var = (vm8) entry.getValue();
                str.getClass();
                vm8Var.getClass();
                int u = vm8Var.u();
                switch (u == 0 ? -1 : nm8.a[um8.F(u)]) {
                    case -1:
                        throw new fz2("Value case is null.", null);
                    case 0:
                    default:
                        throw new fr2();
                    case 1:
                        wl7Var.d(new lm8(str), Boolean.valueOf(vm8Var.l()));
                        break;
                    case 2:
                        wl7Var.d(new lm8(str), Float.valueOf(vm8Var.p()));
                        break;
                    case 3:
                        wl7Var.d(new lm8(str), Double.valueOf(vm8Var.o()));
                        break;
                    case 4:
                        wl7Var.d(new lm8(str), Integer.valueOf(vm8Var.q()));
                        break;
                    case 5:
                        wl7Var.d(new lm8(str), Long.valueOf(vm8Var.r()));
                        break;
                    case 6:
                        lm8 lm8Var = new lm8(str);
                        String s2 = vm8Var.s();
                        s2.getClass();
                        wl7Var.d(lm8Var, s2);
                        break;
                    case 7:
                        lm8 lm8Var2 = new lm8(str);
                        jt5 n2 = vm8Var.t().n();
                        n2.getClass();
                        wl7Var.d(lm8Var2, zm2.m(n2));
                        break;
                    case 8:
                        lm8 lm8Var3 = new lm8(str);
                        n61 m = vm8Var.m();
                        int size = m.size();
                        if (size == 0) {
                            bArr = kt5.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m.k(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        wl7Var.d(lm8Var3, bArr);
                        break;
                    case 9:
                        throw new fz2("Value not set.", null);
                }
            }
            return new wl7(new LinkedHashMap(wl7Var.a()), true);
        } catch (wt5 e2) {
            throw new fz2("Unable to parse preferences proto.", e2);
        }
    }

    @Override // bm0
    public final int p0() {
        return 0;
    }

    @Override // bm0
    public final int p1() {
        return 0;
    }

    @Override // vc2
    public final void q() {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void q0(bd2 bd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void q1(bd2 bd2Var, int i) {
        byte b2 = this.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // qhb
    public final shb r(np4 np4Var) {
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
                    ds2 ds2Var = new ds2();
                    n08 n08Var = new n08((byte[]) list.get(0));
                    int H = n08Var.H();
                    int H2 = n08Var.H();
                    Paint paint = new Paint();
                    ds2Var.a = paint;
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    paint.setPathEffect(null);
                    Paint paint2 = new Paint();
                    ds2Var.b = paint2;
                    paint2.setStyle(Paint.Style.FILL);
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                    paint2.setPathEffect(null);
                    ds2Var.c = new Canvas();
                    ds2Var.d = new qt3(719, 575, 0, 719, 0, 575);
                    ds2Var.e = new pt3(0, new int[]{0, -1, -16777216, -8421505}, ds2.i(), ds2.j());
                    ds2Var.f = new vt3(H, H2);
                    return ds2Var;
                case 1:
                    return new nba((byte) 12);
                case 2:
                    return new dj4((byte) 19);
                case 3:
                    return new nmb((byte) 4);
                case 4:
                    return new sac(list);
                case 5:
                    return new tsa(list);
                case 6:
                    return new jqc(list);
                case 7:
                    return new fhb();
                case '\b':
                    return new q9c();
            }
        }
        no5.i(b10.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override // vc2
    public final void r0() {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void r1(bd2 bd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // gic
    public final void s(boolean z, float[] fArr) {
        o50 o50Var = brb.d5;
        if (o50Var == null) {
            o50Var = new o50();
            brb.d5 = o50Var;
        }
        o50Var.d(z, fArr);
    }

    @Override // vc2
    public final boolean s0(bd2 bd2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // vc2
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // vc2
    public final void t1(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void u(bd2 bd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void u0(bd2 bd2Var, long j) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void u1(bd2 bd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        m11.u(bd2Var.getContext(), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0547  */
    @Override // v6d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rk0 v(String str, bg0 bg0Var, EnumMap enumMap) {
        int i;
        n44 n44Var;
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
        if (bg0Var != bg0.c) {
            mo6.f(bg0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        n44 n44Var2 = n44.d;
        boolean parseBoolean = enumMap.containsKey(n44Var2) ? Boolean.parseBoolean(enumMap.get(n44Var2).toString()) : false;
        n44 n44Var3 = n44.e;
        if (enumMap.containsKey(n44Var3)) {
            String obj = enumMap.get(n44Var3).toString();
            if (obj == null) {
                w3d.j("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    no5.i("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                n44Var = n44.f;
                if (enumMap.containsKey(n44Var)) {
                    enumMap.get(n44Var).getClass();
                    xjc.d();
                    return null;
                }
                n44 n44Var4 = n44.c;
                int parseInt = enumMap.containsKey(n44Var4) ? Integer.parseInt(enumMap.get(n44Var4).toString()) : 30;
                n44 n44Var5 = n44.a;
                int parseInt2 = enumMap.containsKey(n44Var5) ? Integer.parseInt(enumMap.get(n44Var5).toString()) : 2;
                n44 n44Var6 = n44.b;
                Charset forName = enumMap.containsKey(n44Var6) ? Charset.forName(enumMap.get(n44Var6).toString()) : null;
                n44 n44Var7 = n44.h;
                boolean z5 = enumMap.containsKey(n44Var7) && Boolean.parseBoolean(enumMap.get(n44Var7).toString());
                if (parseInt2 < 0 || parseInt2 > 8) {
                    no5.i("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i8 = 1 << (parseInt2 + 1);
                byte[] bArr = uw7.a;
                if (str.isEmpty()) {
                    throw new v40("Empty message not allowed");
                }
                if (2 == i) {
                    uw7.a(op7.K1, str, "Consider specifying Compaction.AUTO instead of Compaction.TEXT");
                }
                if (forName == null && !z5) {
                    uw7.a(op7.d4, str, "Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                }
                StringBuilder sb = new StringBuilder(str.length());
                if (z5) {
                    hu3Var = new ci4(str, forName);
                } else {
                    tw7 tw7Var = new tw7();
                    tw7Var.b = str;
                    Charset charset = uw7.e;
                    if (forName == null) {
                        forName = charset;
                        hu3Var = tw7Var;
                    } else {
                        hu3Var = tw7Var;
                        if (!charset.equals(forName)) {
                            jl1 a = jl1.a(forName);
                            hu3Var = tw7Var;
                            if (a != null) {
                                uw7.f(a.a[0], sb);
                                hu3Var = tw7Var;
                            }
                        }
                    }
                }
                int length = hu3Var.length();
                int F = um8.F(i);
                if (F == 1) {
                    z = parseBoolean;
                    uw7.e(0, length, 0, hu3Var, sb);
                } else if (F == 2) {
                    z = parseBoolean;
                    if (z5) {
                        uw7.c(0, hu3Var.length(), 0, hu3Var, sb);
                    } else {
                        byte[] bytes = hu3Var.toString().getBytes(forName);
                        uw7.b(bytes.length, 1, sb, bytes);
                    }
                } else if (F != 3) {
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    loop0: while (i9 < length) {
                        while (i9 < length) {
                            if (hu3Var.i(i9)) {
                                uw7.f(hu3Var.h(i9), sb);
                                i9++;
                            } else {
                                int length2 = hu3Var.length();
                                char c4 = '0';
                                if (i9 < length2) {
                                    int i12 = i9;
                                    int i13 = 0;
                                    while (i12 < length2 && !hu3Var.i(i12)) {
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
                                    uw7.d(hu3Var, i9, i4, sb);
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
                                        while (i16 < i14 && i15 < length3 && !hu3Var.i(i15)) {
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
                                            if (hu3Var.i(i15) || ((charAt2 = hu3Var.charAt(i15)) != '\t' && charAt2 != '\n' && charAt2 != '\r' && (charAt2 < ' ' || charAt2 > '~'))) {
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
                                        int e2 = uw7.e(i9, i5, i6, hu3Var, sb);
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
                                            while (i19 < 13 && !hu3Var.i(i18) && (charAt = hu3Var.charAt(i18)) >= '0' && charAt <= '9' && (i18 = i17 + (i19 = i19 + 1)) < length4) {
                                            }
                                            if (i19 >= 13) {
                                                break;
                                            }
                                            if (newEncoder != null && !newEncoder.canEncode(hu3Var.charAt(i17))) {
                                                char charAt5 = hu3Var.charAt(i17);
                                                throw new v40("Non-encodable character detected: " + charAt5 + " (Unicode: " + ((int) charAt5) + ')');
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
                                                    uw7.c(i9, 1, 0, hu3Var, sb);
                                                } else {
                                                    uw7.b(1, 0, sb, bytes2);
                                                }
                                                i9 += i20;
                                            }
                                        }
                                        if (z4) {
                                            uw7.c(i9, i9 + i20, i10, hu3Var, sb);
                                        } else {
                                            uw7.b(bytes2.length, i10, sb, bytes2);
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
                    uw7.d(hu3Var, 0, length, sb);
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
                            throw new v40("Unable to fit message in columns");
                        }
                        int i29 = iArr2[c2];
                        int i30 = iArr2[c3];
                        int i31 = (i29 * i30) - i8 > length5 + 1 ? (r5 - length5) - 1 : 0;
                        if (length5 + i8 + 1 > 929) {
                            throw new v40("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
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
                            no5.i("Error correction level must be between 0 and 8!");
                            return null;
                        }
                        char[] cArr = new char[i8];
                        int length6 = sb4.length();
                        for (int i34 = 0; i34 < length6; i34++) {
                            int i35 = i8 - 1;
                            int charAt6 = (sb4.charAt(i34) + cArr[i35]) % 929;
                            while (true) {
                                iArr = yjd.a;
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
                        cg0 cg0Var = new cg0();
                        cg0Var.d = new dg0[i30];
                        for (int i37 = 0; i37 < i30; i37++) {
                            ((dg0[]) cg0Var.d)[i37] = new dg0(((i29 + 4) * 17) + 1);
                        }
                        cg0Var.c = i29 * 17;
                        cg0Var.b = i30;
                        cg0Var.a = -1;
                        String concat = sb4.concat(sb6);
                        int i38 = 0;
                        for (int i39 = 0; i39 < i30; i39++) {
                            int i40 = i39 % 3;
                            cg0Var.a++;
                            ujd.a(130728, 17, cg0Var.b());
                            if (i40 == 0) {
                                int i41 = (i39 / 3) * 30;
                                i2 = um8.g(i30, 1, 3, i41);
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
                            int[][] iArr3 = ujd.a;
                            ujd.a(iArr3[i40][i2], 17, cg0Var.b());
                            for (int i47 = 0; i47 < i29; i47++) {
                                ujd.a(iArr3[i40][concat.charAt(i38)], 17, cg0Var.b());
                                i38++;
                            }
                            if (z) {
                                ujd.a(260649, 1, cg0Var.b());
                            } else {
                                ujd.a(iArr3[i40][i3], 17, cg0Var.b());
                                ujd.a(260649, 18, cg0Var.b());
                            }
                        }
                        byte[][] d2 = cg0Var.d(1, 4);
                        if (d2[0].length < d2.length) {
                            d2 = O3(d2);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int min = Math.min(0 / d2[0].length, 0 / d2.length);
                        if (min <= 1) {
                            return B(d2, parseInt);
                        }
                        byte[][] d3 = cg0Var.d(min, min << 2);
                        if (z2) {
                            d3 = O3(d3);
                        }
                        return B(d3, parseInt);
                    }
                }
                c2 = 0;
                c3 = 1;
                if (iArr2 != null) {
                }
            }
            i = 0;
            n44Var = n44.f;
            if (enumMap.containsKey(n44Var)) {
            }
        }
        i = 1;
        n44Var = n44.f;
        if (enumMap.containsKey(n44Var)) {
        }
    }

    @Override // vc2
    public final void v1(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final boolean w0(bd2 bd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // vc2
    public final boolean w1() {
        byte b2 = this.a;
        return false;
    }

    @Override // xs3
    public final int x(np4 np4Var) {
        return np4Var.x != null ? 1 : 0;
    }

    @Override // bm0
    public final int x0() {
        return 0;
    }

    @Override // bm0
    public final int x1() {
        return 0;
    }

    @Override // qhb
    public final int y(np4 np4Var) {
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
        no5.i(b10.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override // vc2
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // vc2
    public final void y1(bd2 bd2Var, ir0 ir0Var) {
        byte b2 = this.a;
    }

    @Override // vc2
    public final void z(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // vc2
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

    @Override // xs3
    public final void a() {
    }

    @Override // xs3
    public final void release() {
    }

    private final void D1(bd2 bd2Var) {
    }

    private final void E1(bd2 bd2Var) {
    }

    private final void E2(bd2 bd2Var) {
    }

    private final void F0(bd2 bd2Var) {
    }

    private final void F2(bd2 bd2Var) {
    }

    private final void H0(bd2 bd2Var) {
    }

    private final void K2(bd2 bd2Var) {
    }

    private final void K3(int i) {
    }

    private final void L2(bd2 bd2Var) {
    }

    private final void L3(int i) {
    }

    private final void M2(bd2 bd2Var) {
    }

    private final void N2(bd2 bd2Var) {
    }

    private final void O2(bd2 bd2Var) {
    }

    private final void P1(bd2 bd2Var) {
    }

    private final void P2(bd2 bd2Var) {
    }

    private final void P3(s67 s67Var) {
    }

    private final void Q3(s67 s67Var) {
    }

    private final void R0(bd2 bd2Var) {
    }

    private final void S0(bd2 bd2Var) {
    }

    private final void S1(bd2 bd2Var) {
    }

    private final void S2(bd2 bd2Var) {
    }

    private final void T2(bd2 bd2Var) {
    }

    private final void c1(bd2 bd2Var) {
    }

    private final void c3(String str) {
    }

    private final void d1(bd2 bd2Var) {
    }

    private final void d3(String str) {
    }

    private final void e1(p67 p67Var) {
    }

    private final void g1(p67 p67Var) {
    }

    private final void g2(bd2 bd2Var) {
    }

    private final void i0(bd2 bd2Var) {
    }

    private final void i3(bd2 bd2Var) {
    }

    private final void j3(bd2 bd2Var) {
    }

    private final void m0(bd2 bd2Var) {
    }

    private final void m3(bd2 bd2Var) {
    }

    private final void n2(bd2 bd2Var) {
    }

    private final void n3(bd2 bd2Var) {
    }

    private final void o1(bd2 bd2Var) {
    }

    private final void o2(bd2 bd2Var) {
    }

    private final void o3(s67 s67Var) {
    }

    private final void p2(bd2 bd2Var) {
    }

    private final void p3(s67 s67Var) {
    }

    private final void q3(bd2 bd2Var) {
    }

    private final void r3(bd2 bd2Var) {
    }

    private final void s1(bd2 bd2Var) {
    }

    private final void t0(bd2 bd2Var) {
    }

    private final void u3(bd2 bd2Var) {
    }

    private final void v0(bd2 bd2Var) {
    }

    private final void v3(bd2 bd2Var) {
    }

    private final void A3(bd2 bd2Var, boolean z) {
    }

    private final void B1(bd2 bd2Var, ir0 ir0Var) {
    }

    private final void C1(bd2 bd2Var, ir0 ir0Var) {
    }

    private final void C3(bd2 bd2Var, boolean z) {
    }

    private final void G2(String str, String str2) {
    }

    private final void H1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void H2(String str, String str2) {
    }

    private final void J(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void L0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void R(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void Z1(bd2 bd2Var, int i) {
    }

    private final void b2(bd2 bd2Var, int i) {
    }

    private final void c2(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void e3(bd2 bd2Var, long j) {
    }

    private final void f2(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void f3(bd2 bd2Var, long j) {
    }

    private final void s2(bd2 bd2Var, int i) {
    }

    private final void s3(bd2 bd2Var, z58 z58Var) {
    }

    private final void t2(bd2 bd2Var, int i) {
    }

    private final void t3(bd2 bd2Var, z58 z58Var) {
    }

    private final void w3(bd2 bd2Var, boolean z) {
    }

    private final void y3(bd2 bd2Var, boolean z) {
    }

    @Override // xs3
    public final void w(Looper looper, ti8 ti8Var) {
    }

    private final void B3(bd2 bd2Var, boolean z, boolean z2) {
    }

    private final void D(bd2 bd2Var, float f2, float f3) {
    }

    private final void D3(bd2 bd2Var, boolean z, boolean z2) {
    }

    private final void I(bd2 bd2Var, float f2, float f3) {
    }

    private final void I2(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void J2(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void Q2(bd2 bd2Var, float f2, float f3) {
    }

    private final void R2(bd2 bd2Var, float f2, float f3) {
    }

    private final void W2(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void X1(bd2 bd2Var, int i, int i2) {
    }

    private final void X2(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Y0(bd2 bd2Var, TLObject tLObject, boolean z) {
    }

    private final void Y1(bd2 bd2Var, int i, int i2) {
    }

    private final void a1(bd2 bd2Var, TLObject tLObject, boolean z) {
    }

    private final void k3(bd2 bd2Var, float f2, float f3) {
    }

    private final void l3(bd2 bd2Var, float f2, float f3) {
    }

    private final void w2(bd2 bd2Var, float f2, float f3) {
    }

    private final void x2(bd2 bd2Var, float f2, float f3) {
    }

    private final void x3(bd2 bd2Var, boolean z, boolean z2) {
    }

    private final void z3(bd2 bd2Var, boolean z, boolean z2) {
    }

    private final void Y2(bd2 bd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void Z2(bd2 bd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void a3(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void b3(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void q2(bd2 bd2Var, float f2, float f3, boolean z) {
    }

    private final void r2(bd2 bd2Var, float f2, float f3, boolean z) {
    }

    private final void y2(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void z2(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void A2(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void B2(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void C2(bd2 bd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void D2(bd2 bd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void g3(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void h3(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void V0(bd2 bd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void W0(bd2 bd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void G3(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void H3(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
