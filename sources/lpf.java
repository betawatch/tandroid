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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class lpf implements js2, eea, v8c, k61, g38, lkb, qt3, flc, dad, yl0, dwa, fd2, rb8 {
    public static lpf b;
    public static final lpf c = new lpf(1);
    public static final lpf d = new lpf(2);
    public static final /* synthetic */ lpf e = new lpf(4);
    public static final lpf f = new lpf(5);
    public static final lpf h = new lpf(6);
    public static final lpf n = new lpf(7);
    public static final lpf r = new lpf(8);
    public static final /* synthetic */ lpf s = new lpf(9);
    public static final lpf w = new lpf(10);
    public static final lpf x = new lpf(11);
    public static final /* synthetic */ lpf y = new lpf(12);
    public final /* synthetic */ byte a;

    public /* synthetic */ lpf(byte b2) {
        this.a = b2;
    }

    public static pk0 C(byte[][] bArr, int i) {
        int i2 = i << 1;
        pk0 pk0Var = new pk0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = pk0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (pk0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    pk0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return pk0Var;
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
            throw new t50("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
        }
        if (str.startsWith("sk_")) {
            throw new t50("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
    }

    public static void U3(azd azdVar, vb6 vb6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        synchronized (azdVar.G) {
            nxd nxdVar = (nxd) azdVar.G.remove(vb6Var);
            if (nxdVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            ab4 ab4Var = null;
            nxdVar.b.j().b = null;
            if (z) {
                eye eyeVar = azdVar.B;
                ab4[] ab4VarArr = eyeVar == null ? null : eyeVar.b;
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
                        hef hefVar = (hef) azdVar.k();
                        kvd kvdVar = new kvd(Boolean.TRUE, taskCompletionSource);
                        Parcel R = hefVar.R();
                        int i2 = asd.a;
                        R.writeInt(1);
                        int r2 = v4f.r(R, 20293);
                        v4f.q(R, 1, 4);
                        R.writeInt(2);
                        v4f.f(R, 3, nxdVar);
                        v4f.s(R, r2);
                        asd.c(R, kvdVar);
                        hefVar.V(R, 89);
                    }
                }
                hef hefVar2 = (hef) azdVar.k();
                wvd wvdVar = new wvd(taskCompletionSource);
                int i3 = nxd.c;
                IInterface queryLocalInterface = nxdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                IInterface sifVar = queryLocalInterface instanceof imf ? (imf) queryLocalInterface : new sif(nxdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                IInterface queryLocalInterface2 = wvdVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                IInterface dteVar = queryLocalInterface2 instanceof n3f ? (n3f) queryLocalInterface2 : new dte(wvdVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                Parcel R2 = hefVar2.R();
                int i4 = asd.a;
                R2.writeInt(1);
                int r3 = v4f.r(R2, 20293);
                v4f.q(R2, 1, 4);
                R2.writeInt(2);
                v4f.f(R2, 5, sifVar.asBinder());
                v4f.f(R2, 6, dteVar.asBinder());
                v4f.s(R2, r3);
                hefVar2.V(R2, 59);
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
    public final void A0(ld2 ld2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final boolean A1(om omVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // lkb
    public final int B(cr4 cr4Var) {
        String str = cr4Var.t;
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
        nf6.i(z00.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override // yl0
    public final float B0() {
        return -1.0f;
    }

    @Override // fd2
    public final void C0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // rb8
    public final /* bridge */ /* synthetic */ Object D(sj9 sj9Var) {
        return null;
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
    public final void F1(ld2 ld2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void G(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final boolean G0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final void G1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void H(ld2 ld2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void I0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void I1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void J0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final hj8 J1() {
        byte b2 = this.a;
        return null;
    }

    @Override // fd2
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final void K0(ld2 ld2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void K1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void L(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final boolean L1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final boolean M() {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final String M0(ld2 ld2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // fd2
    public final void M1(ld2 ld2Var, q88 q88Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override // fd2
    public final void N0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void N1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void O(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final int P(ld2 ld2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // fd2
    public final boolean P0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final void Q(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void Q0() {
        byte b2 = this.a;
    }

    @Override // yl0
    public final int Q1() {
        return 0;
    }

    @Override // fd2
    public final boolean R1(s87 s87Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // fd2
    public final kw1 S() {
        byte b2 = this.a;
        return null;
    }

    @Override // fd2
    public final void T(s87 s87Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void T0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void T1(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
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
    public final void U1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // yl0
    public final int V() {
        return 0;
    }

    @Override // fd2
    public final boolean V1(ld2 ld2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final void W(ld2 ld2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final boolean W1(ld2 ld2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // js2
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 1:
                Object j = rn2Var.j(new s59(mec.class, Executor.class));
                j.getClass();
                return new q74((Executor) j);
            case 4:
                return new sm7(rn2Var.H(rm7.class));
            default:
                return new rm7(rn2Var.e(tyd.class));
        }
    }

    @Override // fd2
    public final void X0(ld2 ld2Var) {
        byte b2 = this.a;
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

    @Override // fd2
    public final void a2(ld2 ld2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // v8c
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

    @Override // qt3
    public final kt3 c(nt3 nt3Var, cr4 cr4Var) {
        if (cr4Var.x == null) {
            return null;
        }
        return new v64(new jt3(6001, new fgc()));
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
    public final void d0(s87 s87Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void d2() {
        byte b2 = this.a;
    }

    @Override // eea
    public final Object e() {
        return new sn7(true);
    }

    @Override // fd2
    public final void e2(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // qt3
    public final pt3 f(nt3 nt3Var, cr4 cr4Var) {
        return pt3.t;
    }

    @Override // fd2
    public final void f1(ld2 ld2Var, float f2, float f3) {
        byte b2 = this.a;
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
    public final void h() {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void h0(ld2 ld2Var, int i) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void h1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void h2(ld2 ld2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // flc
    public final boolean i() {
        l50 l50Var = wtb.d5;
        if (l50Var == null) {
            l50Var = new l50();
            wtb.d5 = l50Var;
        }
        return l50Var.i != null;
    }

    @Override // fd2
    public final boolean i1() {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final boolean i2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // k61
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
    public final /* synthetic */ boolean j1(s87 s87Var) {
        byte b2 = this.a;
        return cq1.a(s87Var);
    }

    @Override // fd2
    public final boolean j2(ld2 ld2Var, s87 s87Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // lkb
    public final boolean k(cr4 cr4Var) {
        String str = cr4Var.t;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // fd2
    public final boolean k0(ld2 ld2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final boolean k1(ld2 ld2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final void k2() {
        byte b2 = this.a;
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
    public final void l1(ld2 ld2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final zrb l2() {
        byte b2 = this.a;
        return null;
    }

    @Override // eea
    public final void m(Object obj, oec oecVar) {
        rx4 a;
        Map a2 = ((sn7) obj).a();
        hp8 n2 = jp8.n();
        for (Map.Entry entry : a2.entrySet()) {
            ep8 ep8Var = (ep8) entry.getKey();
            Object value = entry.getValue();
            String str = ep8Var.a;
            if (value instanceof Boolean) {
                mp8 v = op8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((op8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                mp8 v2 = op8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((op8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                mp8 v3 = op8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((op8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                mp8 v4 = op8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((op8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                mp8 v5 = op8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((op8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                mp8 v6 = op8.v();
                v6.c();
                ((op8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                mp8 v7 = op8.v();
                kp8 o = lp8.o();
                o.c();
                ((lp8) o.b).l((Set) value);
                v7.c();
                ((op8) v7.b).D((lp8) o.a());
                a = v7.a();
            } else {
                if (!(value instanceof byte[])) {
                    jnb.g("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                mp8 v8 = op8.v();
                byte[] bArr = (byte[]) value;
                l61 j = l61.j(0, bArr.length, bArr);
                v8.c();
                ((op8) v8.b).x(j);
                a = v8.a();
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((jp8) n2.b).m().put(str, (op8) a);
        }
        jp8 jp8Var = (jp8) n2.a();
        int a3 = jp8Var.a(null);
        Logger logger = om2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        om2 om2Var = new om2(oecVar, a3);
        jp8Var.b(om2Var);
        if (om2Var.d > 0) {
            om2Var.j();
        }
    }

    @Override // yl0
    public final int m0() {
        return 0;
    }

    @Override // yl0
    public final float m1() {
        return 0.0f;
    }

    @Override // fd2
    public final void m2(ld2 ld2Var) {
        byte b2 = this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0547  */
    @Override // dad
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pk0 n(String str, yf0 yf0Var, EnumMap enumMap) {
        int i;
        l54 l54Var;
        av3 av3Var;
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
        if (yf0Var != yf0.c) {
            nf6.h(yf0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        l54 l54Var2 = l54.d;
        boolean parseBoolean = enumMap.containsKey(l54Var2) ? Boolean.parseBoolean(enumMap.get(l54Var2).toString()) : false;
        l54 l54Var3 = l54.e;
        if (enumMap.containsKey(l54Var3)) {
            String obj = enumMap.get(l54Var3).toString();
            if (obj == null) {
                g7d.j("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    nf6.i("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                l54Var = l54.f;
                if (enumMap.containsKey(l54Var)) {
                    enumMap.get(l54Var).getClass();
                    qkc.c();
                    return null;
                }
                l54 l54Var4 = l54.c;
                int parseInt = enumMap.containsKey(l54Var4) ? Integer.parseInt(enumMap.get(l54Var4).toString()) : 30;
                l54 l54Var5 = l54.a;
                int parseInt2 = enumMap.containsKey(l54Var5) ? Integer.parseInt(enumMap.get(l54Var5).toString()) : 2;
                l54 l54Var6 = l54.b;
                Charset forName = enumMap.containsKey(l54Var6) ? Charset.forName(enumMap.get(l54Var6).toString()) : null;
                l54 l54Var7 = l54.h;
                boolean z5 = enumMap.containsKey(l54Var7) && Boolean.parseBoolean(enumMap.get(l54Var7).toString());
                if (parseInt2 < 0 || parseInt2 > 8) {
                    nf6.i("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i8 = 1 << (parseInt2 + 1);
                byte[] bArr = lz7.a;
                if (str.isEmpty()) {
                    throw new s40("Empty message not allowed");
                }
                if (2 == i) {
                    lz7.a(ds7.K1, str, "Consider specifying Compaction.AUTO instead of Compaction.TEXT");
                }
                if (forName == null && !z5) {
                    lz7.a(ds7.d4, str, "Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                }
                StringBuilder sb = new StringBuilder(str.length());
                if (z5) {
                    av3Var = new td1(str, forName);
                } else {
                    kz7 kz7Var = new kz7();
                    kz7Var.b = str;
                    Charset charset = lz7.e;
                    if (forName == null) {
                        forName = charset;
                        av3Var = kz7Var;
                    } else {
                        av3Var = kz7Var;
                        if (!charset.equals(forName)) {
                            kl1 a = kl1.a(forName);
                            av3Var = kz7Var;
                            if (a != null) {
                                lz7.f(a.a[0], sb);
                                av3Var = kz7Var;
                            }
                        }
                    }
                }
                int length = av3Var.length();
                int F = np8.F(i);
                if (F == 1) {
                    z = parseBoolean;
                    lz7.e(0, length, 0, av3Var, sb);
                } else if (F == 2) {
                    z = parseBoolean;
                    if (z5) {
                        lz7.c(0, av3Var.length(), 0, av3Var, sb);
                    } else {
                        byte[] bytes = av3Var.toString().getBytes(forName);
                        lz7.b(bytes.length, 1, sb, bytes);
                    }
                } else if (F != 3) {
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    loop0: while (i9 < length) {
                        while (i9 < length) {
                            if (av3Var.b(i9)) {
                                lz7.f(av3Var.a(i9), sb);
                                i9++;
                            } else {
                                int length2 = av3Var.length();
                                char c4 = '0';
                                if (i9 < length2) {
                                    int i12 = i9;
                                    int i13 = 0;
                                    while (i12 < length2 && !av3Var.b(i12)) {
                                        char charAt3 = av3Var.charAt(i12);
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
                                    lz7.d(av3Var, i9, i4, sb);
                                    i9 += i4;
                                    z3 = parseBoolean;
                                    z4 = z5;
                                    i10 = 2;
                                    i11 = 0;
                                } else {
                                    int length3 = av3Var.length();
                                    int i15 = i9;
                                    while (true) {
                                        z3 = parseBoolean;
                                        if (i15 >= length3) {
                                            z4 = z5;
                                            break;
                                        }
                                        int i16 = 0;
                                        while (i16 < i14 && i15 < length3 && !av3Var.b(i15)) {
                                            char charAt4 = av3Var.charAt(i15);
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
                                            if (av3Var.b(i15) || ((charAt2 = av3Var.charAt(i15)) != '\t' && charAt2 != '\n' && charAt2 != '\r' && (charAt2 < ' ' || charAt2 > '~'))) {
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
                                        int e2 = lz7.e(i9, i5, i6, av3Var, sb);
                                        i9 += i5;
                                        i11 = e2;
                                    } else {
                                        Charset charset2 = z4 ? null : forName;
                                        CharsetEncoder newEncoder = charset2 == null ? null : charset2.newEncoder();
                                        int length4 = av3Var.length();
                                        int i17 = i9;
                                        while (i17 < length4) {
                                            int i18 = i17;
                                            int i19 = 0;
                                            while (i19 < 13 && !av3Var.b(i18) && (charAt = av3Var.charAt(i18)) >= '0' && charAt <= '9' && (i18 = i17 + (i19 = i19 + 1)) < length4) {
                                            }
                                            if (i19 >= 13) {
                                                break;
                                            }
                                            if (newEncoder != null && !newEncoder.canEncode(av3Var.charAt(i17))) {
                                                char charAt5 = av3Var.charAt(i17);
                                                throw new s40("Non-encodable character detected: " + charAt5 + " (Unicode: " + ((int) charAt5) + ')');
                                            }
                                            i17++;
                                        }
                                        int i20 = i17 - i9;
                                        if (i20 == 0) {
                                            i20 = 1;
                                        }
                                        byte[] bytes2 = z4 ? null : av3Var.subSequence(i9, i9 + i20).toString().getBytes(forName);
                                        if (bytes2 != null ? bytes2.length == 1 : i20 == 1) {
                                            if (i10 == 0) {
                                                if (z4) {
                                                    lz7.c(i9, 1, 0, av3Var, sb);
                                                } else {
                                                    lz7.b(1, 0, sb, bytes2);
                                                }
                                                i9 += i20;
                                            }
                                        }
                                        if (z4) {
                                            lz7.c(i9, i9 + i20, i10, av3Var, sb);
                                        } else {
                                            lz7.b(bytes2.length, i10, sb, bytes2);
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
                    lz7.d(av3Var, 0, length, sb);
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
                            throw new s40("Unable to fit message in columns");
                        }
                        int i29 = iArr2[c2];
                        int i30 = iArr2[c3];
                        int i31 = (i29 * i30) - i8 > length5 + 1 ? (r5 - length5) - 1 : 0;
                        if (length5 + i8 + 1 > 929) {
                            throw new s40("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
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
                            nf6.i("Error correction level must be between 0 and 8!");
                            return null;
                        }
                        char[] cArr = new char[i8];
                        int length6 = sb4.length();
                        for (int i34 = 0; i34 < length6; i34++) {
                            int i35 = i8 - 1;
                            int charAt6 = (sb4.charAt(i34) + cArr[i35]) % 929;
                            while (true) {
                                iArr = ind.a;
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
                        zf0 zf0Var = new zf0();
                        zf0Var.d = new ag0[i30];
                        for (int i37 = 0; i37 < i30; i37++) {
                            ((ag0[]) zf0Var.d)[i37] = new ag0(((i29 + 4) * 17) + 1);
                        }
                        zf0Var.c = i29 * 17;
                        zf0Var.b = i30;
                        zf0Var.a = -1;
                        String concat = sb4.concat(sb6);
                        int i38 = 0;
                        for (int i39 = 0; i39 < i30; i39++) {
                            int i40 = i39 % 3;
                            zf0Var.a++;
                            hnd.a(130728, 17, zf0Var.b());
                            if (i40 == 0) {
                                int i41 = (i39 / 3) * 30;
                                i2 = np8.g(i30, 1, 3, i41);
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
                            int[][] iArr3 = hnd.a;
                            hnd.a(iArr3[i40][i2], 17, zf0Var.b());
                            for (int i47 = 0; i47 < i29; i47++) {
                                hnd.a(iArr3[i40][concat.charAt(i38)], 17, zf0Var.b());
                                i38++;
                            }
                            if (z) {
                                hnd.a(260649, 1, zf0Var.b());
                            } else {
                                hnd.a(iArr3[i40][i3], 17, zf0Var.b());
                                hnd.a(260649, 18, zf0Var.b());
                            }
                        }
                        byte[][] d2 = zf0Var.d(1, 4);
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
                        byte[][] d3 = zf0Var.d(min, min << 2);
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
            l54Var = l54.f;
            if (enumMap.containsKey(l54Var)) {
            }
        }
        i = 1;
        l54Var = l54.f;
        if (enumMap.containsKey(l54Var)) {
        }
    }

    @Override // fd2
    public final void n0(ld2 ld2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void n1(p87 p87Var) {
        byte b2 = this.a;
    }

    @Override // dwa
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

    @Override // fd2
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // yl0
    public final int p1() {
        return 0;
    }

    @Override // eea
    public final Object q(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            jp8 o = jp8.o(fileInputStream);
            sn7 sn7Var = new sn7(false);
            fp8[] fp8VarArr = (fp8[]) Arrays.copyOf(new fp8[0], 0);
            sn7Var.b();
            if (fp8VarArr.length > 0) {
                fp8 fp8Var = fp8VarArr[0];
                throw null;
            }
            Map l = o.l();
            l.getClass();
            for (Map.Entry entry : l.entrySet()) {
                String str = (String) entry.getKey();
                op8 op8Var = (op8) entry.getValue();
                str.getClass();
                op8Var.getClass();
                int u = op8Var.u();
                switch (u == 0 ? -1 : gp8.a[np8.F(u)]) {
                    case -1:
                        throw new wz2("Value case is null.", null);
                    case 0:
                    default:
                        throw new pr2();
                    case 1:
                        sn7Var.d(new ep8(str), Boolean.valueOf(op8Var.l()));
                        break;
                    case 2:
                        sn7Var.d(new ep8(str), Float.valueOf(op8Var.p()));
                        break;
                    case 3:
                        sn7Var.d(new ep8(str), Double.valueOf(op8Var.o()));
                        break;
                    case 4:
                        sn7Var.d(new ep8(str), Integer.valueOf(op8Var.q()));
                        break;
                    case 5:
                        sn7Var.d(new ep8(str), Long.valueOf(op8Var.r()));
                        break;
                    case 6:
                        ep8 ep8Var = new ep8(str);
                        String s2 = op8Var.s();
                        s2.getClass();
                        sn7Var.d(ep8Var, s2);
                        break;
                    case 7:
                        ep8 ep8Var2 = new ep8(str);
                        iv5 n2 = op8Var.t().n();
                        n2.getClass();
                        sn7Var.d(ep8Var2, jn2.m(n2));
                        break;
                    case 8:
                        ep8 ep8Var3 = new ep8(str);
                        l61 m = op8Var.m();
                        int size = m.size();
                        if (size == 0) {
                            bArr = jv5.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m.k(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        sn7Var.d(ep8Var3, bArr);
                        break;
                    case 9:
                        throw new wz2("Value not set.", null);
                }
            }
            return new sn7(new LinkedHashMap(sn7Var.a()), true);
        } catch (vv5 e2) {
            throw new wz2("Unable to parse preferences proto.", e2);
        }
    }

    @Override // fd2
    public final void q0(ld2 ld2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void q1(ld2 ld2Var, int i) {
        byte b2 = this.a;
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
    public final void r1(ld2 ld2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // flc
    public final void t(boolean z, float[] fArr) {
        l50 l50Var = wtb.d5;
        if (l50Var == null) {
            l50Var = new l50();
            wtb.d5 = l50Var;
        }
        l50Var.d(z, fArr);
    }

    @Override // fd2
    public final void t1(s87 s87Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final String u(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // fd2
    public final void u0(ld2 ld2Var, long j) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void u1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        k11.u(ld2Var.getContext(), str);
    }

    @Override // fd2
    public final void v(ld2 ld2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // yl0
    public final int v0() {
        return 0;
    }

    @Override // fd2
    public final void v1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // lkb
    public final nkb w(cr4 cr4Var) {
        char c2;
        String str = cr4Var.t;
        List list = cr4Var.w;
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
                    ns2 ns2Var = new ns2();
                    c38 c38Var = new c38((byte[]) list.get(0));
                    int H = c38Var.H();
                    int H2 = c38Var.H();
                    Paint paint = new Paint();
                    ns2Var.a = paint;
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    paint.setPathEffect(null);
                    Paint paint2 = new Paint();
                    ns2Var.b = paint2;
                    paint2.setStyle(Paint.Style.FILL);
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                    paint2.setPathEffect(null);
                    ns2Var.c = new Canvas();
                    ns2Var.d = new ju3(719, 575, 0, 719, 0, 575);
                    ns2Var.e = new iu3(0, new int[]{0, -1, -16777216, -8421505}, ns2.f(), ns2.g());
                    ns2Var.f = new ou3(H, H2);
                    return ns2Var;
                case 1:
                    return new gea((byte) 12);
                case 2:
                    return new bo4((byte) 19);
                case 3:
                    return new pib((byte) 7);
                case 4:
                    return new pdc(list);
                case 5:
                    return new pva(list);
                case 6:
                    return new itc(list);
                case 7:
                    return new akb();
                case '\b':
                    return new mcc();
            }
        }
        nf6.i(z00.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override // fd2
    public final boolean w0(ld2 ld2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final boolean w1() {
        byte b2 = this.a;
        return false;
    }

    @Override // qt3
    public final int x(cr4 cr4Var) {
        return cr4Var.x != null ? 1 : 0;
    }

    @Override // yl0
    public final float x0() {
        return -1.0f;
    }

    @Override // yl0
    public final int x1() {
        return 0;
    }

    @Override // g38
    public final Object y(Uri uri, k93 k93Var) {
        return Long.valueOf(gic.W(new BufferedReader(new InputStreamReader(k93Var)).readLine()));
    }

    @Override // fd2
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // fd2
    public final void y1(ld2 ld2Var, fr0 fr0Var) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // fd2
    public final void z1() {
        byte b2 = this.a;
    }

    private final void D0() {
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

    @Override // qt3
    public final void a() {
    }

    @Override // qt3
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

    private final void H0(ld2 ld2Var) {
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

    private final void P1(ld2 ld2Var) {
    }

    private final void P2(ld2 ld2Var) {
    }

    private final void P3(s87 s87Var) {
    }

    private final void Q3(s87 s87Var) {
    }

    private final void R0(ld2 ld2Var) {
    }

    private final void S0(ld2 ld2Var) {
    }

    private final void S1(ld2 ld2Var) {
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

    private final void e1(p87 p87Var) {
    }

    private final void g1(p87 p87Var) {
    }

    private final void g2(ld2 ld2Var) {
    }

    private final void i0(ld2 ld2Var) {
    }

    private final void i3(ld2 ld2Var) {
    }

    private final void j3(ld2 ld2Var) {
    }

    private final void m3(ld2 ld2Var) {
    }

    private final void n2(ld2 ld2Var) {
    }

    private final void n3(ld2 ld2Var) {
    }

    private final void o1(ld2 ld2Var) {
    }

    private final void o2(ld2 ld2Var) {
    }

    private final void o3(s87 s87Var) {
    }

    private final void p0(ld2 ld2Var) {
    }

    private final void p2(ld2 ld2Var) {
    }

    private final void p3(s87 s87Var) {
    }

    private final void q3(ld2 ld2Var) {
    }

    private final void r3(ld2 ld2Var) {
    }

    private final void s1(ld2 ld2Var) {
    }

    private final void t0(ld2 ld2Var) {
    }

    private final void u3(ld2 ld2Var) {
    }

    private final void v3(ld2 ld2Var) {
    }

    private final void z0(ld2 ld2Var) {
    }

    private final void A3(ld2 ld2Var, boolean z) {
    }

    private final void B1(ld2 ld2Var, fr0 fr0Var) {
    }

    private final void C1(ld2 ld2Var, fr0 fr0Var) {
    }

    private final void C3(ld2 ld2Var, boolean z) {
    }

    private final void G2(String str, String str2) {
    }

    private final void H1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void H2(String str, String str2) {
    }

    private final void L0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void R(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void Z1(ld2 ld2Var, int i) {
    }

    private final void b0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void b2(ld2 ld2Var, int i) {
    }

    private final void c2(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void e3(ld2 ld2Var, long j) {
    }

    private final void f2(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void f3(ld2 ld2Var, long j) {
    }

    private final void s2(ld2 ld2Var, int i) {
    }

    private final void s3(ld2 ld2Var, q88 q88Var) {
    }

    private final void t2(ld2 ld2Var, int i) {
    }

    private final void t3(ld2 ld2Var, q88 q88Var) {
    }

    private final void w3(ld2 ld2Var, boolean z) {
    }

    private final void y3(ld2 ld2Var, boolean z) {
    }

    @Override // qt3
    public final void s(Looper looper, nl8 nl8Var) {
    }

    private final void B3(ld2 ld2Var, boolean z, boolean z2) {
    }

    private final void D3(ld2 ld2Var, boolean z, boolean z2) {
    }

    private final void I(ld2 ld2Var, float f2, float f3) {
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

    private final void W2(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void X1(ld2 ld2Var, int i, int i2) {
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

    private final void G3(s87 s87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void H3(s87 s87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
