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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class arf implements ks2, mfa, kac, l61, p48, zlb, st3, vmc, sbd, zl0, rxa, fd2, ad8 {
    public static arf b;
    public static final arf c = new arf(1);
    public static final arf d = new arf(2);
    public static final /* synthetic */ arf e = new arf(4);
    public static final arf f = new arf(5);
    public static final arf h = new arf(6);
    public static final arf n = new arf(7);
    public static final arf r = new arf(8);
    public static final /* synthetic */ arf s = new arf(9);
    public static final arf w = new arf(10);
    public static final arf x = new arf(11);
    public static final /* synthetic */ arf y = new arf(12);
    public final /* synthetic */ byte a;

    public /* synthetic */ arf(byte b2) {
        this.a = b2;
    }

    public static qk0 B(byte[][] bArr, int i) {
        int i2 = i << 1;
        qk0 qk0Var = new qk0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = qk0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (qk0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    qk0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return qk0Var;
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
            throw new u50("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
        }
        if (str.startsWith("sk_")) {
            throw new u50("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
    }

    public static void U3(q0e q0eVar, hc6 hc6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        synchronized (q0eVar.G) {
            dzd dzdVar = (dzd) q0eVar.G.remove(hc6Var);
            if (dzdVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            ab4 ab4Var = null;
            dzdVar.b.j().b = null;
            if (z) {
                vze vzeVar = q0eVar.B;
                ab4[] ab4VarArr = vzeVar == null ? null : vzeVar.b;
                if (ab4VarArr != null) {
                    int length = ab4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        ab4 ab4Var2 = ab4VarArr[i];
                        if ("location_updates_with_callback".equals(ab4Var2.a)) {
                            ab4Var = ab4Var2;
                            break;
                        }
                        i++;
                    }
                    if (ab4Var != null && ab4Var.b() >= 1) {
                        wff wffVar = (wff) q0eVar.k();
                        axd axdVar = new axd(Boolean.TRUE, taskCompletionSource);
                        Parcel R = wffVar.R();
                        int i2 = qtd.a;
                        R.writeInt(1);
                        int r2 = q6f.r(R, 20293);
                        q6f.q(R, 1, 4);
                        R.writeInt(2);
                        q6f.f(R, 3, dzdVar);
                        q6f.s(R, r2);
                        qtd.c(R, axdVar);
                        wffVar.V(R, 89);
                    }
                }
                wff wffVar2 = (wff) q0eVar.k();
                mxd mxdVar = new mxd(taskCompletionSource);
                int i3 = dzd.c;
                IInterface queryLocalInterface = dzdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                IInterface hkfVar = queryLocalInterface instanceof xnf ? (xnf) queryLocalInterface : new hkf(dzdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                IInterface queryLocalInterface2 = mxdVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                IInterface tueVar = queryLocalInterface2 instanceof e5f ? (e5f) queryLocalInterface2 : new tue(mxdVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                Parcel R2 = wffVar2.R();
                int i4 = qtd.a;
                R2.writeInt(1);
                int r3 = q6f.r(R2, 20293);
                q6f.q(R2, 1, 4);
                R2.writeInt(2);
                q6f.f(R2, 5, hkfVar.asBinder());
                q6f.f(R2, 6, tueVar.asBinder());
                q6f.s(R2, r3);
                wffVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override // fd2
    public final void A(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void A1() {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void B0(ld2 ld2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final boolean B1(pm pmVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // zl0
    public final float C0() {
        return -1.0f;
    }

    @Override // ad8
    public final /* bridge */ /* synthetic */ Object D(zk9 zk9Var) {
        return null;
    }

    @Override // fd2
    public final void D0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void G(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void G1(ld2 ld2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void H(ld2 ld2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final boolean H0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final void H1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // zlb
    public final int I(mr4 mr4Var) {
        String str = mr4Var.t;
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
        zf6.i(a10.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override // fd2
    public final void J0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void J1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final void K0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final qk8 K1() {
        byte b2 = this.a;
        return null;
    }

    @Override // fd2
    public final void L0(ld2 ld2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void L1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void M(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final boolean M1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final boolean N() {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final String N0(ld2 ld2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // fd2
    public final void N1(ld2 ld2Var, z98 z98Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final int O() {
        byte b2 = this.a;
        return 0;
    }

    @Override // fd2
    public final void O0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void O1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void P(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final int Q(ld2 ld2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // fd2
    public final boolean Q0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // zl0
    public final int Q1() {
        return 0;
    }

    @Override // fd2
    public final void R(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void R0() {
        byte b2 = this.a;
    }

    @Override // fd2
    public final kw1 S() {
        byte b2 = this.a;
        return null;
    }

    @Override // fd2
    public final boolean S1(e97 e97Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // fd2
    public final void T(e97 e97Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void T0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void U1(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // zl0
    public final int V() {
        return 0;
    }

    @Override // fd2
    public final void V1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void W(ld2 ld2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final boolean W1(ld2 ld2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // ks2
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 1:
                Object f2 = rn2Var.f(new c79(cgc.class, Executor.class));
                f2.getClass();
                return new q74((Executor) f2);
            case 4:
                return new en7(rn2Var.G(dn7.class));
            default:
                return new dn7(rn2Var.c(j0e.class));
        }
    }

    @Override // fd2
    public final void X0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final boolean X1(ld2 ld2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final void Y(int i) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final void Z0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final CharacterStyle a0(ld2 ld2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // kac
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // fd2
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void b2(ld2 ld2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // st3
    public final mt3 c(pt3 pt3Var, mr4 mr4Var) {
        if (mr4Var.x == null) {
            return null;
        }
        return new v64(new lt3(6001, new vhc()));
    }

    @Override // fd2
    public final boolean c0() {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final void d() {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void d0(e97 e97Var) {
        byte b2 = this.a;
    }

    @Override // mfa
    public final Object e() {
        return new eo7(true);
    }

    @Override // fd2
    public final void e2() {
        byte b2 = this.a;
    }

    @Override // st3
    public final rt3 f(pt3 pt3Var, mr4 mr4Var) {
        return rt3.t;
    }

    @Override // fd2
    public final boolean g() {
        byte b2 = this.a;
        return true;
    }

    @Override // fd2
    public final void g0(String str) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void g1(ld2 ld2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void g2(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void h() {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void h0(ld2 ld2Var, int i) {
        byte b2 = this.a;
    }

    @Override // zlb
    public final boolean i(mr4 mr4Var) {
        String str = mr4Var.t;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // fd2
    public final void i1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // l61
    public final byte[] j(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // fd2
    public final void j0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final boolean j1() {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final void j2(ld2 ld2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // vmc
    public final boolean k() {
        m50 m50Var = lvb.d5;
        if (m50Var == null) {
            m50Var = new m50();
            lvb.d5 = m50Var;
        }
        return m50Var.i != null;
    }

    @Override // fd2
    public final boolean k0(ld2 ld2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final /* synthetic */ boolean k1(e97 e97Var) {
        byte b2 = this.a;
        return cq1.a(e97Var);
    }

    @Override // fd2
    public final boolean k2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final void l(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final boolean l1(ld2 ld2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final boolean l2(ld2 ld2Var, e97 e97Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // mfa
    public final void m(Object obj, egc egcVar) {
        by4 a;
        Map a2 = ((eo7) obj).a();
        rq8 n2 = tq8.n();
        for (Map.Entry entry : a2.entrySet()) {
            oq8 oq8Var = (oq8) entry.getKey();
            Object value = entry.getValue();
            String str = oq8Var.a;
            if (value instanceof Boolean) {
                wq8 v = yq8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((yq8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                wq8 v2 = yq8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((yq8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                wq8 v3 = yq8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((yq8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                wq8 v4 = yq8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((yq8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                wq8 v5 = yq8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((yq8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                wq8 v6 = yq8.v();
                v6.c();
                ((yq8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                wq8 v7 = yq8.v();
                uq8 o = vq8.o();
                o.c();
                ((vq8) o.b).l((Set) value);
                v7.c();
                ((yq8) v7.b).D((vq8) o.a());
                a = v7.a();
            } else {
                if (!(value instanceof byte[])) {
                    xob.c("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                wq8 v8 = yq8.v();
                byte[] bArr = (byte[]) value;
                m61 j = m61.j(0, bArr.length, bArr);
                v8.c();
                ((yq8) v8.b).x(j);
                a = v8.a();
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((tq8) n2.b).m().put(str, (yq8) a);
        }
        tq8 tq8Var = (tq8) n2.a();
        int a3 = tq8Var.a(null);
        Logger logger = om2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        om2 om2Var = new om2(egcVar, a3);
        tq8Var.b(om2Var);
        if (om2Var.d > 0) {
            om2Var.j();
        }
    }

    @Override // zl0
    public final int m0() {
        return 0;
    }

    @Override // fd2
    public final void m1(ld2 ld2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void m2() {
        byte b2 = this.a;
    }

    @Override // rxa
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

    @Override // fd2
    public final void n0(ld2 ld2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // zl0
    public final float n1() {
        return 0.0f;
    }

    @Override // fd2
    public final ntb n2() {
        byte b2 = this.a;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0547  */
    @Override // sbd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qk0 o(String str, zf0 zf0Var, EnumMap enumMap) {
        int i;
        m54 m54Var;
        cv3 cv3Var;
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
        if (zf0Var != zf0.c) {
            zf6.h(zf0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        m54 m54Var2 = m54.d;
        boolean parseBoolean = enumMap.containsKey(m54Var2) ? Boolean.parseBoolean(enumMap.get(m54Var2).toString()) : false;
        m54 m54Var3 = m54.e;
        if (enumMap.containsKey(m54Var3)) {
            String obj = enumMap.get(m54Var3).toString();
            if (obj == null) {
                b8d.i("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    zf6.i("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                m54Var = m54.f;
                if (enumMap.containsKey(m54Var)) {
                    enumMap.get(m54Var).getClass();
                    ucc.d();
                    return null;
                }
                m54 m54Var4 = m54.c;
                int parseInt = enumMap.containsKey(m54Var4) ? Integer.parseInt(enumMap.get(m54Var4).toString()) : 30;
                m54 m54Var5 = m54.a;
                int parseInt2 = enumMap.containsKey(m54Var5) ? Integer.parseInt(enumMap.get(m54Var5).toString()) : 2;
                m54 m54Var6 = m54.b;
                Charset forName = enumMap.containsKey(m54Var6) ? Charset.forName(enumMap.get(m54Var6).toString()) : null;
                m54 m54Var7 = m54.h;
                boolean z5 = enumMap.containsKey(m54Var7) && Boolean.parseBoolean(enumMap.get(m54Var7).toString());
                if (parseInt2 < 0 || parseInt2 > 8) {
                    zf6.i("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i8 = 1 << (parseInt2 + 1);
                byte[] bArr = t08.a;
                if (str.isEmpty()) {
                    throw new t40("Empty message not allowed");
                }
                if (2 == i) {
                    t08.a(rt7.K1, str, "Consider specifying Compaction.AUTO instead of Compaction.TEXT");
                }
                if (forName == null && !z5) {
                    t08.a(rt7.d4, str, "Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                }
                StringBuilder sb = new StringBuilder(str.length());
                if (z5) {
                    cv3Var = new ud1(str, forName);
                } else {
                    re3 re3Var = new re3();
                    re3Var.b = str;
                    Charset charset = t08.e;
                    if (forName == null) {
                        forName = charset;
                        cv3Var = re3Var;
                    } else {
                        cv3Var = re3Var;
                        if (!charset.equals(forName)) {
                            kl1 a = kl1.a(forName);
                            cv3Var = re3Var;
                            if (a != null) {
                                t08.f(a.a[0], sb);
                                cv3Var = re3Var;
                            }
                        }
                    }
                }
                int length = cv3Var.length();
                int F = xq8.F(i);
                if (F == 1) {
                    z = parseBoolean;
                    t08.e(0, length, 0, cv3Var, sb);
                } else if (F == 2) {
                    z = parseBoolean;
                    if (z5) {
                        t08.c(0, cv3Var.length(), 0, cv3Var, sb);
                    } else {
                        byte[] bytes = cv3Var.toString().getBytes(forName);
                        t08.b(bytes.length, 1, sb, bytes);
                    }
                } else if (F != 3) {
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    loop0: while (i9 < length) {
                        while (i9 < length) {
                            if (cv3Var.b(i9)) {
                                t08.f(cv3Var.a(i9), sb);
                                i9++;
                            } else {
                                int length2 = cv3Var.length();
                                char c4 = '0';
                                if (i9 < length2) {
                                    int i12 = i9;
                                    int i13 = 0;
                                    while (i12 < length2 && !cv3Var.b(i12)) {
                                        char charAt3 = cv3Var.charAt(i12);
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
                                    t08.d(cv3Var, i9, i4, sb);
                                    i9 += i4;
                                    z3 = parseBoolean;
                                    z4 = z5;
                                    i10 = 2;
                                    i11 = 0;
                                } else {
                                    int length3 = cv3Var.length();
                                    int i15 = i9;
                                    while (true) {
                                        z3 = parseBoolean;
                                        if (i15 >= length3) {
                                            z4 = z5;
                                            break;
                                        }
                                        int i16 = 0;
                                        while (i16 < i14 && i15 < length3 && !cv3Var.b(i15)) {
                                            char charAt4 = cv3Var.charAt(i15);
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
                                            if (cv3Var.b(i15) || ((charAt2 = cv3Var.charAt(i15)) != '\t' && charAt2 != '\n' && charAt2 != '\r' && (charAt2 < ' ' || charAt2 > '~'))) {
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
                                        int e2 = t08.e(i9, i5, i6, cv3Var, sb);
                                        i9 += i5;
                                        i11 = e2;
                                    } else {
                                        Charset charset2 = z4 ? null : forName;
                                        CharsetEncoder newEncoder = charset2 == null ? null : charset2.newEncoder();
                                        int length4 = cv3Var.length();
                                        int i17 = i9;
                                        while (i17 < length4) {
                                            int i18 = i17;
                                            int i19 = 0;
                                            while (i19 < 13 && !cv3Var.b(i18) && (charAt = cv3Var.charAt(i18)) >= '0' && charAt <= '9' && (i18 = i17 + (i19 = i19 + 1)) < length4) {
                                            }
                                            if (i19 >= 13) {
                                                break;
                                            }
                                            if (newEncoder != null && !newEncoder.canEncode(cv3Var.charAt(i17))) {
                                                char charAt5 = cv3Var.charAt(i17);
                                                throw new t40("Non-encodable character detected: " + charAt5 + " (Unicode: " + ((int) charAt5) + ')');
                                            }
                                            i17++;
                                        }
                                        int i20 = i17 - i9;
                                        if (i20 == 0) {
                                            i20 = 1;
                                        }
                                        byte[] bytes2 = z4 ? null : cv3Var.subSequence(i9, i9 + i20).toString().getBytes(forName);
                                        if (bytes2 != null ? bytes2.length == 1 : i20 == 1) {
                                            if (i10 == 0) {
                                                if (z4) {
                                                    t08.c(i9, 1, 0, cv3Var, sb);
                                                } else {
                                                    t08.b(1, 0, sb, bytes2);
                                                }
                                                i9 += i20;
                                            }
                                        }
                                        if (z4) {
                                            t08.c(i9, i9 + i20, i10, cv3Var, sb);
                                        } else {
                                            t08.b(bytes2.length, i10, sb, bytes2);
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
                    t08.d(cv3Var, 0, length, sb);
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
                            throw new t40("Unable to fit message in columns");
                        }
                        int i29 = iArr2[c2];
                        int i30 = iArr2[c3];
                        int i31 = (i29 * i30) - i8 > length5 + 1 ? (r5 - length5) - 1 : 0;
                        if (length5 + i8 + 1 > 929) {
                            throw new t40("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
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
                            zf6.i("Error correction level must be between 0 and 8!");
                            return null;
                        }
                        char[] cArr = new char[i8];
                        int length6 = sb4.length();
                        for (int i34 = 0; i34 < length6; i34++) {
                            int i35 = i8 - 1;
                            int charAt6 = (sb4.charAt(i34) + cArr[i35]) % 929;
                            while (true) {
                                iArr = yod.a;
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
                        ag0 ag0Var = new ag0();
                        ag0Var.d = new bg0[i30];
                        for (int i37 = 0; i37 < i30; i37++) {
                            ((bg0[]) ag0Var.d)[i37] = new bg0(((i29 + 4) * 17) + 1);
                        }
                        ag0Var.c = i29 * 17;
                        ag0Var.b = i30;
                        ag0Var.a = -1;
                        String concat = sb4.concat(sb6);
                        int i38 = 0;
                        for (int i39 = 0; i39 < i30; i39++) {
                            int i40 = i39 % 3;
                            ag0Var.a++;
                            xod.a(130728, 17, ag0Var.b());
                            if (i40 == 0) {
                                int i41 = (i39 / 3) * 30;
                                i2 = xq8.g(i30, 1, 3, i41);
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
                            int[][] iArr3 = xod.a;
                            xod.a(iArr3[i40][i2], 17, ag0Var.b());
                            for (int i47 = 0; i47 < i29; i47++) {
                                xod.a(iArr3[i40][concat.charAt(i38)], 17, ag0Var.b());
                                i38++;
                            }
                            if (z) {
                                xod.a(260649, 1, ag0Var.b());
                            } else {
                                xod.a(iArr3[i40][i3], 17, ag0Var.b());
                                xod.a(260649, 18, ag0Var.b());
                            }
                        }
                        byte[][] d2 = ag0Var.d(1, 4);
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
                        byte[][] d3 = ag0Var.d(min, min << 2);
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
            m54Var = m54.f;
            if (enumMap.containsKey(m54Var)) {
            }
        }
        i = 1;
        m54Var = m54.f;
        if (enumMap.containsKey(m54Var)) {
        }
    }

    @Override // fd2
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final void o1(b97 b97Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void o2(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // mfa
    public final Object q(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            tq8 o = tq8.o(fileInputStream);
            eo7 eo7Var = new eo7(false);
            pq8[] pq8VarArr = (pq8[]) Arrays.copyOf(new pq8[0], 0);
            eo7Var.b();
            if (pq8VarArr.length > 0) {
                pq8 pq8Var = pq8VarArr[0];
                throw null;
            }
            Map l = o.l();
            l.getClass();
            for (Map.Entry entry : l.entrySet()) {
                String str = (String) entry.getKey();
                yq8 yq8Var = (yq8) entry.getValue();
                str.getClass();
                yq8Var.getClass();
                int u = yq8Var.u();
                switch (u == 0 ? -1 : qq8.a[xq8.F(u)]) {
                    case -1:
                        throw new wz2("Value case is null.", null);
                    case 0:
                    default:
                        throw new qr2();
                    case 1:
                        eo7Var.d(new oq8(str), Boolean.valueOf(yq8Var.l()));
                        break;
                    case 2:
                        eo7Var.d(new oq8(str), Float.valueOf(yq8Var.p()));
                        break;
                    case 3:
                        eo7Var.d(new oq8(str), Double.valueOf(yq8Var.o()));
                        break;
                    case 4:
                        eo7Var.d(new oq8(str), Integer.valueOf(yq8Var.q()));
                        break;
                    case 5:
                        eo7Var.d(new oq8(str), Long.valueOf(yq8Var.r()));
                        break;
                    case 6:
                        oq8 oq8Var = new oq8(str);
                        String s2 = yq8Var.s();
                        s2.getClass();
                        eo7Var.d(oq8Var, s2);
                        break;
                    case 7:
                        oq8 oq8Var2 = new oq8(str);
                        sv5 n2 = yq8Var.t().n();
                        n2.getClass();
                        eo7Var.d(oq8Var2, jn2.m(n2));
                        break;
                    case 8:
                        oq8 oq8Var3 = new oq8(str);
                        m61 m = yq8Var.m();
                        int size = m.size();
                        if (size == 0) {
                            bArr = tv5.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m.k(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        eo7Var.d(oq8Var3, bArr);
                        break;
                    case 9:
                        throw new wz2("Value not set.", null);
                }
            }
            return new eo7(new LinkedHashMap(eo7Var.a()), true);
        } catch (fw5 e2) {
            throw new wz2("Unable to parse preferences proto.", e2);
        }
    }

    @Override // fd2
    public final void q0(ld2 ld2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // zl0
    public final int q1() {
        return 0;
    }

    @Override // fd2
    public final void r() {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void r0() {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void r1(ld2 ld2Var, int i) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final void s1(ld2 ld2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // fd2
    public final void t0(ld2 ld2Var, long j) {
        byte b2 = this.a;
    }

    @Override // zl0
    public final int t1() {
        return 0;
    }

    @Override // fd2
    public final void u(ld2 ld2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void u1(e97 e97Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // vmc
    public final void v(boolean z, float[] fArr) {
        m50 m50Var = lvb.d5;
        if (m50Var == null) {
            m50Var = new m50();
            lvb.d5 = m50Var;
        }
        m50Var.d(z, fArr);
    }

    @Override // fd2
    public final boolean v0(ld2 ld2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final void v1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        l11.u(ld2Var.getContext(), str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // zlb
    public final bmb w(mr4 mr4Var) {
        char c2;
        String str = mr4Var.t;
        List list = mr4Var.w;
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
                    os2 os2Var = new os2();
                    l48 l48Var = new l48((byte[]) list.get(0));
                    int H = l48Var.H();
                    int H2 = l48Var.H();
                    Paint paint = new Paint();
                    os2Var.a = paint;
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    paint.setPathEffect(null);
                    Paint paint2 = new Paint();
                    os2Var.b = paint2;
                    paint2.setStyle(Paint.Style.FILL);
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                    paint2.setPathEffect(null);
                    os2Var.c = new Canvas();
                    os2Var.d = new lu3(719, 575, 0, 719, 0, 575);
                    os2Var.e = new ku3(0, new int[]{0, -1, -16777216, -8421505}, os2.i(), os2.j());
                    os2Var.f = new qu3(H, H2);
                    return os2Var;
                case 1:
                    return new ofa((byte) 12);
                case 2:
                    return new yi4((byte) 21);
                case 3:
                    return new dkb((byte) 7);
                case 4:
                    return new ffc(list);
                case 5:
                    return new dxa(list);
                case 6:
                    return new yuc(list);
                case 7:
                    return new olb();
                case '\b':
                    return new cec();
            }
        }
        zf6.i(a10.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override // zl0
    public final int w0() {
        return 0;
    }

    @Override // fd2
    public final void w1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // st3
    public final int x(mr4 mr4Var) {
        return mr4Var.x != null ? 1 : 0;
    }

    @Override // zl0
    public final float x0() {
        return -1.0f;
    }

    @Override // fd2
    public final boolean x1() {
        byte b2 = this.a;
        return false;
    }

    @Override // p48
    public final Object y(Uri uri, k93 k93Var) {
        return Long.valueOf(wjc.W(new BufferedReader(new InputStreamReader(k93Var)).readLine()));
    }

    @Override // fd2
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void z1(ld2 ld2Var, gr0 gr0Var) {
        byte b2 = this.a;
    }

    private final void A0() {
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

    @Override // st3
    public final void a() {
    }

    @Override // st3
    public final void release() {
    }

    private final void D1(ld2 ld2Var) {
    }

    private final void E1(ld2 ld2Var) {
    }

    private final void E2(ld2 ld2Var) {
    }

    private final void F0(ld2 ld2Var) {
    }

    private final void F2(ld2 ld2Var) {
    }

    private final void G0(ld2 ld2Var) {
    }

    private final void K2(ld2 ld2Var) {
    }

    private final void K3(int i) {
    }

    private final void L2(ld2 ld2Var) {
    }

    private final void L3(int i) {
    }

    private final void M2(ld2 ld2Var) {
    }

    private final void N2(ld2 ld2Var) {
    }

    private final void O2(ld2 ld2Var) {
    }

    private final void P0(ld2 ld2Var) {
    }

    private final void P1(ld2 ld2Var) {
    }

    private final void P2(ld2 ld2Var) {
    }

    private final void P3(e97 e97Var) {
    }

    private final void Q3(e97 e97Var) {
    }

    private final void R1(ld2 ld2Var) {
    }

    private final void S0(ld2 ld2Var) {
    }

    private final void S2(ld2 ld2Var) {
    }

    private final void T2(ld2 ld2Var) {
    }

    private final void c1(ld2 ld2Var) {
    }

    private final void c3(String str) {
    }

    private final void d1(ld2 ld2Var) {
    }

    private final void d3(String str) {
    }

    private final void e1(b97 b97Var) {
    }

    private final void f1(b97 b97Var) {
    }

    private final void f2(ld2 ld2Var) {
    }

    private final void h1(ld2 ld2Var) {
    }

    private final void h2(ld2 ld2Var) {
    }

    private final void i0(ld2 ld2Var) {
    }

    private final void i2(ld2 ld2Var) {
    }

    private final void i3(ld2 ld2Var) {
    }

    private final void j3(ld2 ld2Var) {
    }

    private final void m3(ld2 ld2Var) {
    }

    private final void n3(ld2 ld2Var) {
    }

    private final void o3(e97 e97Var) {
    }

    private final void p0(ld2 ld2Var) {
    }

    private final void p1(ld2 ld2Var) {
    }

    private final void p2(ld2 ld2Var) {
    }

    private final void p3(e97 e97Var) {
    }

    private final void q3(ld2 ld2Var) {
    }

    private final void r3(ld2 ld2Var) {
    }

    private final void u0(ld2 ld2Var) {
    }

    private final void u3(ld2 ld2Var) {
    }

    private final void v3(ld2 ld2Var) {
    }

    private final void z0(ld2 ld2Var) {
    }

    private final void A3(ld2 ld2Var, boolean z) {
    }

    private final void C1(ld2 ld2Var, gr0 gr0Var) {
    }

    private final void C3(ld2 ld2Var, boolean z) {
    }

    private final void F1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void G2(String str, String str2) {
    }

    private final void H2(String str, String str2) {
    }

    private final void I0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void I1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void L(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void M0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void Z1(ld2 ld2Var, int i) {
    }

    private final void a2(ld2 ld2Var, int i) {
    }

    private final void b0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void c2(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void d2(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void e3(ld2 ld2Var, long j) {
    }

    private final void f3(ld2 ld2Var, long j) {
    }

    private final void s2(ld2 ld2Var, int i) {
    }

    private final void s3(ld2 ld2Var, z98 z98Var) {
    }

    private final void t2(ld2 ld2Var, int i) {
    }

    private final void t3(ld2 ld2Var, z98 z98Var) {
    }

    private final void w3(ld2 ld2Var, boolean z) {
    }

    private final void y1(ld2 ld2Var, gr0 gr0Var) {
    }

    private final void y3(ld2 ld2Var, boolean z) {
    }

    @Override // st3
    public final void s(Looper looper, vm8 vm8Var) {
    }

    private final void B3(ld2 ld2Var, boolean z, boolean z2) {
    }

    private final void C(ld2 ld2Var, float f2, float f3) {
    }

    private final void D3(ld2 ld2Var, boolean z, boolean z2) {
    }

    private final void I2(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void J(ld2 ld2Var, float f2, float f3) {
    }

    private final void J2(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void Q2(ld2 ld2Var, float f2, float f3) {
    }

    private final void R2(ld2 ld2Var, float f2, float f3) {
    }

    private final void T1(ld2 ld2Var, int i, int i2) {
    }

    private final void W2(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void X2(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Y0(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    private final void Y1(ld2 ld2Var, int i, int i2) {
    }

    private final void a1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    private final void k3(ld2 ld2Var, float f2, float f3) {
    }

    private final void l3(ld2 ld2Var, float f2, float f3) {
    }

    private final void w2(ld2 ld2Var, float f2, float f3) {
    }

    private final void x2(ld2 ld2Var, float f2, float f3) {
    }

    private final void x3(ld2 ld2Var, boolean z, boolean z2) {
    }

    private final void z3(ld2 ld2Var, boolean z, boolean z2) {
    }

    private final void Y2(ld2 ld2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void Z2(ld2 ld2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void a3(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void b3(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void q2(ld2 ld2Var, float f2, float f3, boolean z) {
    }

    private final void r2(ld2 ld2Var, float f2, float f3, boolean z) {
    }

    private final void y2(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void z2(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void A2(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void B2(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void C2(ld2 ld2Var, int i, float f2, float f3, boolean z) {
    }

    private final void D2(ld2 ld2Var, int i, float f2, float f3, boolean z) {
    }

    private final void g3(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void h3(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void V0(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void W0(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void G3(e97 e97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void H3(e97 e97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
