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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class rrf implements ss2, kga, ebc, v61, s58, zmb, yt3, nnc, jcd, jm0, qya, nd2, de8 {
    public static rrf b;
    public static final rrf c = new rrf(1);
    public static final rrf d = new rrf(2);
    public static final /* synthetic */ rrf e = new rrf(4);
    public static final rrf f = new rrf(5);
    public static final rrf h = new rrf(6);
    public static final rrf n = new rrf(7);
    public static final rrf r = new rrf(8);
    public static final /* synthetic */ rrf s = new rrf(9);
    public static final rrf w = new rrf(10);
    public static final rrf x = new rrf(11);
    public static final /* synthetic */ rrf y = new rrf(12);
    public final /* synthetic */ byte a;

    public /* synthetic */ rrf(byte b2) {
        this.a = b2;
    }

    public static bl0 C(byte[][] bArr, int i) {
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
            throw new e60("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
        }
        if (str.startsWith("sk_")) {
            throw new e60("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
    }

    public static void X3(g1e g1eVar, qd6 qd6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        synchronized (g1eVar.G) {
            tzd tzdVar = (tzd) g1eVar.G.remove(qd6Var);
            if (tzdVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            hb4 hb4Var = null;
            tzdVar.b.j().b = null;
            if (z) {
                k0f k0fVar = g1eVar.B;
                hb4[] hb4VarArr = k0fVar == null ? null : k0fVar.b;
                if (hb4VarArr != null) {
                    int length = hb4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        hb4 hb4Var2 = hb4VarArr[i];
                        if ("location_updates_with_callback".equals(hb4Var2.a)) {
                            hb4Var = hb4Var2;
                            break;
                        }
                        i++;
                    }
                    if (hb4Var != null && hb4Var.b() >= 1) {
                        ngf ngfVar = (ngf) g1eVar.k();
                        rxd rxdVar = new rxd(Boolean.TRUE, taskCompletionSource);
                        Parcel R = ngfVar.R();
                        int i2 = hud.a;
                        R.writeInt(1);
                        int r2 = i7f.r(R, 20293);
                        i7f.q(R, 1, 4);
                        R.writeInt(2);
                        i7f.f(R, 3, tzdVar);
                        i7f.s(R, r2);
                        hud.c(R, rxdVar);
                        ngfVar.V(R, 89);
                    }
                }
                ngf ngfVar2 = (ngf) g1eVar.k();
                dyd dydVar = new dyd(taskCompletionSource);
                int i3 = tzd.c;
                IInterface queryLocalInterface = tzdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                IInterface ykfVar = queryLocalInterface instanceof oof ? (oof) queryLocalInterface : new ykf(tzdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                IInterface queryLocalInterface2 = dydVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                IInterface jveVar = queryLocalInterface2 instanceof t5f ? (t5f) queryLocalInterface2 : new jve(dydVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                Parcel R2 = ngfVar2.R();
                int i4 = hud.a;
                R2.writeInt(1);
                int r3 = i7f.r(R2, 20293);
                i7f.q(R2, 1, 4);
                R2.writeInt(2);
                i7f.f(R2, 5, ykfVar.asBinder());
                i7f.f(R2, 6, jveVar.asBinder());
                i7f.s(R2, r3);
                ngfVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override // zmb
    public final int A(sr4 sr4Var) {
        String str = sr4Var.t;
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
        ih6.i(j10.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override // nd2
    public final void A0(td2 td2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // de8
    public final /* bridge */ /* synthetic */ Object B(wl9 wl9Var) {
        return null;
    }

    @Override // nd2
    public final void B1(td2 td2Var, rr0 rr0Var) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void C0(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void C1() {
        byte b2 = this.a;
    }

    @Override // nd2
    public final boolean D(td2 td2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override // nd2
    public final boolean D1(an anVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // nd2
    public final void E(td2 td2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void F(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override // jm0
    public final int F0() {
        return 0;
    }

    @Override // jm0
    public final int F1() {
        return 0;
    }

    @Override // nd2
    public final void G(td2 td2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final boolean G0(td2 td2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // nd2
    public final void G1(td2 td2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // jm0
    public final float H0() {
        return -1.0f;
    }

    @Override // nd2
    public final void H1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void I0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void I1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    @Override // jm0
    public final float J0() {
        return -1.0f;
    }

    @Override // nd2
    public final ul8 J1() {
        byte b2 = this.a;
        return null;
    }

    @Override // nd2
    public final void K0(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void K1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void L(td2 td2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final boolean L1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // nd2
    public final boolean M() {
        byte b2 = this.a;
        return false;
    }

    @Override // nd2
    public final void M1(td2 td2Var, cb8 cb8Var) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override // nd2
    public final void N0(td2 td2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void N1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void O(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final String O0(td2 td2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // nd2
    public final int P(td2 td2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // nd2
    public final void P0(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void Q(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final qw1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override // nd2
    public final boolean R1(ca7 ca7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // nd2
    public final void S(ca7 ca7Var) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final boolean S0(td2 td2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // nd2
    public final void T(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void T0() {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void T1(td2 td2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // jm0
    public final int U() {
        return 0;
    }

    @Override // nd2
    public final void U1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void V(td2 td2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final boolean V1(td2 td2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // nd2
    public final boolean W1(td2 td2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // nd2
    public final void X(int i) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void X0(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final boolean Y() {
        byte b2 = this.a;
        return false;
    }

    @Override // nd2
    public final void Y0(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final CharacterStyle Z(td2 td2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // nd2
    public final void a2(td2 td2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // ebc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // nd2
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override // nd2
    public final boolean b0() {
        byte b2 = this.a;
        return false;
    }

    @Override // nd2
    public final void b1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override // jm0
    public final int b2() {
        return 0;
    }

    @Override // yt3
    public final st3 c(vt3 vt3Var, sr4 sr4Var) {
        if (sr4Var.x == null) {
            return null;
        }
        return new c74(new rt3(6001, new mic()));
    }

    @Override // nd2
    public final void c0(ca7 ca7Var) {
        byte b2 = this.a;
    }

    @Override // kga
    public final Object d() {
        return new ep7(true);
    }

    @Override // ss2
    public final Object d0(ao2 ao2Var) {
        switch (this.a) {
            case 1:
                Object f2 = ao2Var.f(new i89(rgc.class, Executor.class));
                f2.getClass();
                return new x74((Executor) f2);
            case 4:
                return new eo7(ao2Var.G(do7.class));
            default:
                return new do7(ao2Var.c(z0e.class));
        }
    }

    @Override // nd2
    public final void d1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void d2() {
        byte b2 = this.a;
    }

    @Override // yt3
    public final xt3 e(vt3 vt3Var, sr4 sr4Var) {
        return xt3.t;
    }

    @Override // nd2
    public final void e2(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override // nd2, jm1
    public final boolean f() {
        byte b2 = this.a;
        return true;
    }

    @Override // nd2
    public final void f0(String str) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void f1(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void g() {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void g0(td2 td2Var, int i) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void h2(td2 td2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // v61
    public final byte[] i(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // nd2
    public final void i0(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final boolean i2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // zmb
    public final boolean j(sr4 sr4Var) {
        String str = sr4Var.t;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // nd2
    public final boolean j0(td2 td2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // nd2
    public final void j1(td2 td2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final boolean j2(td2 td2Var, ca7 ca7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // nd2
    public final void k(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void k0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void k1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void k2() {
        byte b2 = this.a;
    }

    @Override // nnc
    public final boolean l() {
        w50 w50Var = jwb.d5;
        if (w50Var == null) {
            w50Var = new w50();
            jwb.d5 = w50Var;
        }
        return w50Var.i != null;
    }

    @Override // nd2
    public final mub l2() {
        byte b2 = this.a;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0547  */
    @Override // jcd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bl0 m(String str, jg0 jg0Var, EnumMap enumMap) {
        int i;
        s54 s54Var;
        iv3 iv3Var;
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
        if (jg0Var != jg0.c) {
            ih6.h(jg0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        s54 s54Var2 = s54.d;
        boolean parseBoolean = enumMap.containsKey(s54Var2) ? Boolean.parseBoolean(enumMap.get(s54Var2).toString()) : false;
        s54 s54Var3 = s54.e;
        byte b2 = 1;
        if (enumMap.containsKey(s54Var3)) {
            String obj = enumMap.get(s54Var3).toString();
            if (obj == null) {
                t8d.i("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    ih6.i("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                s54Var = s54.f;
                if (enumMap.containsKey(s54Var)) {
                    enumMap.get(s54Var).getClass();
                    odc.d();
                    return null;
                }
                s54 s54Var4 = s54.c;
                int parseInt = enumMap.containsKey(s54Var4) ? Integer.parseInt(enumMap.get(s54Var4).toString()) : 30;
                s54 s54Var5 = s54.a;
                int parseInt2 = enumMap.containsKey(s54Var5) ? Integer.parseInt(enumMap.get(s54Var5).toString()) : 2;
                s54 s54Var6 = s54.b;
                Charset forName = enumMap.containsKey(s54Var6) ? Charset.forName(enumMap.get(s54Var6).toString()) : null;
                s54 s54Var7 = s54.h;
                boolean z5 = enumMap.containsKey(s54Var7) && Boolean.parseBoolean(enumMap.get(s54Var7).toString());
                if (parseInt2 < 0 || parseInt2 > 8) {
                    ih6.i("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i8 = 1 << (parseInt2 + 1);
                byte[] bArr = u18.a;
                if (str.isEmpty()) {
                    throw new d50("Empty message not allowed");
                }
                if (2 == i) {
                    u18.a(ru7.K1, str, "Consider specifying Compaction.AUTO instead of Compaction.TEXT");
                }
                if (forName == null && !z5) {
                    u18.a(ru7.d4, str, "Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                }
                StringBuilder sb = new StringBuilder(str.length());
                if (z5) {
                    iv3Var = new w64(str, forName);
                } else {
                    c26 c26Var = new c26(b2);
                    c26Var.b = str;
                    Charset charset = u18.e;
                    if (forName == null) {
                        forName = charset;
                        iv3Var = c26Var;
                    } else {
                        iv3Var = c26Var;
                        if (!charset.equals(forName)) {
                            sl1 a = sl1.a(forName);
                            iv3Var = c26Var;
                            if (a != null) {
                                u18.f(a.a[0], sb);
                                iv3Var = c26Var;
                            }
                        }
                    }
                }
                int length = iv3Var.length();
                int F = zr8.F(i);
                if (F == 1) {
                    z = parseBoolean;
                    u18.e(0, length, 0, iv3Var, sb);
                } else if (F == 2) {
                    z = parseBoolean;
                    if (z5) {
                        u18.c(0, iv3Var.length(), 0, iv3Var, sb);
                    } else {
                        byte[] bytes = iv3Var.toString().getBytes(forName);
                        u18.b(bytes.length, 1, sb, bytes);
                    }
                } else if (F != 3) {
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    loop0: while (i9 < length) {
                        while (i9 < length) {
                            if (iv3Var.s(i9)) {
                                u18.f(iv3Var.f(i9), sb);
                                i9++;
                            } else {
                                int length2 = iv3Var.length();
                                char c4 = '0';
                                if (i9 < length2) {
                                    int i12 = i9;
                                    int i13 = 0;
                                    while (i12 < length2 && !iv3Var.s(i12)) {
                                        char charAt3 = iv3Var.charAt(i12);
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
                                    u18.d(iv3Var, i9, i4, sb);
                                    i9 += i4;
                                    z3 = parseBoolean;
                                    z4 = z5;
                                    i10 = 2;
                                    i11 = 0;
                                } else {
                                    int length3 = iv3Var.length();
                                    int i15 = i9;
                                    while (true) {
                                        z3 = parseBoolean;
                                        if (i15 >= length3) {
                                            z4 = z5;
                                            break;
                                        }
                                        int i16 = 0;
                                        while (i16 < i14 && i15 < length3 && !iv3Var.s(i15)) {
                                            char charAt4 = iv3Var.charAt(i15);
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
                                            if (iv3Var.s(i15) || ((charAt2 = iv3Var.charAt(i15)) != '\t' && charAt2 != '\n' && charAt2 != '\r' && (charAt2 < ' ' || charAt2 > '~'))) {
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
                                        int e2 = u18.e(i9, i5, i6, iv3Var, sb);
                                        i9 += i5;
                                        i11 = e2;
                                    } else {
                                        Charset charset2 = z4 ? null : forName;
                                        CharsetEncoder newEncoder = charset2 == null ? null : charset2.newEncoder();
                                        int length4 = iv3Var.length();
                                        int i17 = i9;
                                        while (i17 < length4) {
                                            int i18 = i17;
                                            int i19 = 0;
                                            while (i19 < 13 && !iv3Var.s(i18) && (charAt = iv3Var.charAt(i18)) >= '0' && charAt <= '9' && (i18 = i17 + (i19 = i19 + 1)) < length4) {
                                            }
                                            if (i19 >= 13) {
                                                break;
                                            }
                                            if (newEncoder != null && !newEncoder.canEncode(iv3Var.charAt(i17))) {
                                                char charAt5 = iv3Var.charAt(i17);
                                                throw new d50("Non-encodable character detected: " + charAt5 + " (Unicode: " + ((int) charAt5) + ')');
                                            }
                                            i17++;
                                        }
                                        int i20 = i17 - i9;
                                        if (i20 == 0) {
                                            i20 = 1;
                                        }
                                        byte[] bytes2 = z4 ? null : iv3Var.subSequence(i9, i9 + i20).toString().getBytes(forName);
                                        if (bytes2 != null ? bytes2.length == 1 : i20 == 1) {
                                            if (i10 == 0) {
                                                if (z4) {
                                                    u18.c(i9, 1, 0, iv3Var, sb);
                                                } else {
                                                    u18.b(1, 0, sb, bytes2);
                                                }
                                                i9 += i20;
                                            }
                                        }
                                        if (z4) {
                                            u18.c(i9, i9 + i20, i10, iv3Var, sb);
                                        } else {
                                            u18.b(bytes2.length, i10, sb, bytes2);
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
                    u18.d(iv3Var, 0, length, sb);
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
                            throw new d50("Unable to fit message in columns");
                        }
                        int i29 = iArr2[c2];
                        int i30 = iArr2[c3];
                        int i31 = (i29 * i30) - i8 > length5 + 1 ? (r5 - length5) - 1 : 0;
                        if (length5 + i8 + 1 > 929) {
                            throw new d50("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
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
                            ih6.i("Error correction level must be between 0 and 8!");
                            return null;
                        }
                        char[] cArr = new char[i8];
                        int length6 = sb4.length();
                        for (int i34 = 0; i34 < length6; i34++) {
                            int i35 = i8 - 1;
                            int charAt6 = (sb4.charAt(i34) + cArr[i35]) % 929;
                            while (true) {
                                iArr = ppd.a;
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
                        kg0 kg0Var = new kg0();
                        kg0Var.d = new lg0[i30];
                        for (int i37 = 0; i37 < i30; i37++) {
                            ((lg0[]) kg0Var.d)[i37] = new lg0(((i29 + 4) * 17) + 1);
                        }
                        kg0Var.c = i29 * 17;
                        kg0Var.b = i30;
                        kg0Var.a = -1;
                        String concat = sb4.concat(sb6);
                        int i38 = 0;
                        for (int i39 = 0; i39 < i30; i39++) {
                            int i40 = i39 % 3;
                            kg0Var.a++;
                            opd.a(130728, 17, kg0Var.b());
                            if (i40 == 0) {
                                int i41 = (i39 / 3) * 30;
                                i2 = zr8.g(i30, 1, 3, i41);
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
                            int[][] iArr3 = opd.a;
                            opd.a(iArr3[i40][i2], 17, kg0Var.b());
                            for (int i47 = 0; i47 < i29; i47++) {
                                opd.a(iArr3[i40][concat.charAt(i38)], 17, kg0Var.b());
                                i38++;
                            }
                            if (z) {
                                opd.a(260649, 1, kg0Var.b());
                            } else {
                                opd.a(iArr3[i40][i3], 17, kg0Var.b());
                                opd.a(260649, 18, kg0Var.b());
                            }
                        }
                        byte[][] d2 = kg0Var.d(1, 4);
                        if (d2[0].length < d2.length) {
                            d2 = R3(d2);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int min = Math.min(0 / d2[0].length, 0 / d2.length);
                        if (min <= 1) {
                            return C(d2, parseInt);
                        }
                        byte[][] d3 = kg0Var.d(min, min << 2);
                        if (z2) {
                            d3 = R3(d3);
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
            s54Var = s54.f;
            if (enumMap.containsKey(s54Var)) {
            }
        }
        i = 1;
        s54Var = s54.f;
        if (enumMap.containsKey(s54Var)) {
        }
    }

    @Override // nd2
    public final void m0(td2 td2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final boolean m1() {
        byte b2 = this.a;
        return false;
    }

    @Override // nd2
    public final void m2(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void n(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final boolean n0(td2 td2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // nd2
    public final /* synthetic */ boolean n1(ca7 ca7Var) {
        byte b2 = this.a;
        return kq1.a(ca7Var);
    }

    @Override // kga
    public final void o(Object obj, tgc tgcVar) {
        jy4 a;
        Map a2 = ((ep7) obj).a();
        tr8 n2 = vr8.n();
        for (Map.Entry entry : a2.entrySet()) {
            qr8 qr8Var = (qr8) entry.getKey();
            Object value = entry.getValue();
            String str = qr8Var.a;
            if (value instanceof Boolean) {
                yr8 v = as8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((as8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                yr8 v2 = as8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((as8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                yr8 v3 = as8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((as8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                yr8 v4 = as8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((as8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                yr8 v5 = as8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((as8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                yr8 v6 = as8.v();
                v6.c();
                ((as8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                yr8 v7 = as8.v();
                wr8 o = xr8.o();
                o.c();
                ((xr8) o.b).l((Set) value);
                v7.c();
                ((as8) v7.b).D((xr8) o.a());
                a = v7.a();
            } else {
                if (!(value instanceof byte[])) {
                    xpb.d("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                yr8 v8 = as8.v();
                byte[] bArr = (byte[]) value;
                w61 j = w61.j(0, bArr.length, bArr);
                v8.c();
                ((as8) v8.b).x(j);
                a = v8.a();
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((vr8) n2.b).m().put(str, (as8) a);
        }
        vr8 vr8Var = (vr8) n2.a();
        int a3 = vr8Var.a(null);
        Logger logger = xm2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        xm2 xm2Var = new xm2(tgcVar, a3);
        vr8Var.b(xm2Var);
        if (xm2Var.d > 0) {
            xm2Var.j();
        }
    }

    @Override // nd2
    public final boolean o1(td2 td2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // qya
    public final StackTraceElement[] p(StackTraceElement[] stackTraceElementArr) {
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

    @Override // nd2
    public final void p0(td2 td2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void p1(td2 td2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void q() {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void q0() {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void q1(z97 z97Var) {
        byte b2 = this.a;
    }

    @Override // nnc
    public final void r(boolean z, float[] fArr) {
        w50 w50Var = jwb.d5;
        if (w50Var == null) {
            w50Var = new w50();
            jwb.d5 = w50Var;
        }
        w50Var.d(z, fArr);
    }

    @Override // nd2
    public final boolean r0(td2 td2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // jm0
    public final float r1() {
        return 0.0f;
    }

    @Override // kga
    public final Object s(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            vr8 o = vr8.o(fileInputStream);
            ep7 ep7Var = new ep7(false);
            rr8[] rr8VarArr = (rr8[]) Arrays.copyOf(new rr8[0], 0);
            ep7Var.b();
            if (rr8VarArr.length > 0) {
                rr8 rr8Var = rr8VarArr[0];
                throw null;
            }
            Map l = o.l();
            l.getClass();
            for (Map.Entry entry : l.entrySet()) {
                String str = (String) entry.getKey();
                as8 as8Var = (as8) entry.getValue();
                str.getClass();
                as8Var.getClass();
                int u = as8Var.u();
                switch (u == 0 ? -1 : sr8.a[zr8.F(u)]) {
                    case -1:
                        throw new d03("Value case is null.", null);
                    case 0:
                    default:
                        throw new yr2();
                    case 1:
                        ep7Var.d(new qr8(str), Boolean.valueOf(as8Var.l()));
                        break;
                    case 2:
                        ep7Var.d(new qr8(str), Float.valueOf(as8Var.p()));
                        break;
                    case 3:
                        ep7Var.d(new qr8(str), Double.valueOf(as8Var.o()));
                        break;
                    case 4:
                        ep7Var.d(new qr8(str), Integer.valueOf(as8Var.q()));
                        break;
                    case 5:
                        ep7Var.d(new qr8(str), Long.valueOf(as8Var.r()));
                        break;
                    case 6:
                        qr8 qr8Var = new qr8(str);
                        String s2 = as8Var.s();
                        s2.getClass();
                        ep7Var.d(qr8Var, s2);
                        break;
                    case 7:
                        qr8 qr8Var2 = new qr8(str);
                        zw5 n2 = as8Var.t().n();
                        n2.getClass();
                        ep7Var.d(qr8Var2, sn2.m(n2));
                        break;
                    case 8:
                        qr8 qr8Var3 = new qr8(str);
                        w61 m = as8Var.m();
                        int size = m.size();
                        if (size == 0) {
                            bArr = ax5.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m.k(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        ep7Var.d(qr8Var3, bArr);
                        break;
                    case 9:
                        throw new d03("Value not set.", null);
                }
            }
            return new ep7(new LinkedHashMap(ep7Var.a()), true);
        } catch (nx5 e2) {
            throw new d03("Unable to parse preferences proto.", e2);
        }
    }

    @Override // nd2
    public final void s0(td2 td2Var, long j) {
        byte b2 = this.a;
    }

    @Override // jm0
    public final int s1() {
        return 0;
    }

    @Override // nd2
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // jm0
    public final int t0() {
        return 0;
    }

    @Override // nd2
    public final void u(td2 td2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final boolean u0(td2 td2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // nd2
    public final void u1(td2 td2Var, int i) {
        byte b2 = this.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // zmb
    public final bnb v(sr4 sr4Var) {
        char c2;
        String str = sr4Var.t;
        List list = sr4Var.w;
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
                    ws2 ws2Var = new ws2();
                    o58 o58Var = new o58((byte[]) list.get(0));
                    int H = o58Var.H();
                    int H2 = o58Var.H();
                    Paint paint = new Paint();
                    ws2Var.a = paint;
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    paint.setPathEffect(null);
                    Paint paint2 = new Paint();
                    ws2Var.b = paint2;
                    paint2.setStyle(Paint.Style.FILL);
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                    paint2.setPathEffect(null);
                    ws2Var.c = new Canvas();
                    ws2Var.d = new ru3(719, 575, 0, 719, 0, 575);
                    ws2Var.e = new qu3(0, new int[]{0, -1, -16777216, -8421505}, ws2.j(), ws2.k());
                    ws2Var.f = new wu3(H, H2);
                    return ws2Var;
                case 1:
                    return new k7d((byte) 12);
                case 2:
                    return new dd3();
                case 3:
                    return new qec((byte) 5);
                case 4:
                    return new ufc(list);
                case 5:
                    return new cya(list);
                case 6:
                    return new pvc(list);
                case 7:
                    return new nmb();
                case '\b':
                    return new xec();
            }
        }
        ih6.i(j10.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override // nd2
    public final int v0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // nd2
    public final void v1(td2 td2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // s58
    public final Object w(Uri uri, s93 s93Var) {
        return Long.valueOf(nkc.W(new BufferedReader(new InputStreamReader(s93Var)).readLine()));
    }

    @Override // nd2
    public final void w1(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // yt3
    public final int x(sr4 sr4Var) {
        return sr4Var.x != null ? 1 : 0;
    }

    @Override // nd2
    public final boolean x0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // nd2
    public final void x1(td2 td2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        v11.u(td2Var.getContext(), str);
    }

    @Override // nd2
    public final void y(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void y1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final void z(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override // nd2
    public final boolean z1() {
        byte b2 = this.a;
        return false;
    }

    private final void A2() {
    }

    private final void E0() {
    }

    private final void L0() {
    }

    private final void L3() {
    }

    private final void M3() {
    }

    private final void P3() {
    }

    private final void Q3() {
    }

    private final void V3() {
    }

    private final void W3() {
    }

    private final void Z2() {
    }

    private final void a3() {
    }

    private final void h0() {
    }

    private final void o0() {
    }

    private final void z2() {
    }

    @Override // yt3
    public final void a() {
    }

    @Override // yt3
    public final void release() {
    }

    private final void A1(td2 td2Var) {
    }

    private final void A3(td2 td2Var) {
    }

    private final void D0(td2 td2Var) {
    }

    private final void E1(td2 td2Var) {
    }

    private final void J2(td2 td2Var) {
    }

    private final void K2(td2 td2Var) {
    }

    private final void M0(td2 td2Var) {
    }

    private final void N3(int i) {
    }

    private final void O3(int i) {
    }

    private final void P2(td2 td2Var) {
    }

    private final void Q0(td2 td2Var) {
    }

    private final void Q1(td2 td2Var) {
    }

    private final void Q2(td2 td2Var) {
    }

    private final void R2(td2 td2Var) {
    }

    private final void S1(td2 td2Var) {
    }

    private final void S2(td2 td2Var) {
    }

    private final void S3(ca7 ca7Var) {
    }

    private final void T2(td2 td2Var) {
    }

    private final void T3(ca7 ca7Var) {
    }

    private final void U2(td2 td2Var) {
    }

    private final void V0(td2 td2Var) {
    }

    private final void W0(td2 td2Var) {
    }

    private final void X2(td2 td2Var) {
    }

    private final void Y2(td2 td2Var) {
    }

    private final void Z1(td2 td2Var) {
    }

    private final void c2(td2 td2Var) {
    }

    private final void g1(td2 td2Var) {
    }

    private final void h1(td2 td2Var) {
    }

    private final void h3(String str) {
    }

    private final void i3(String str) {
    }

    private final void l1(z97 z97Var) {
    }

    private final void n3(td2 td2Var) {
    }

    private final void o3(td2 td2Var) {
    }

    private final void r2(td2 td2Var) {
    }

    private final void r3(td2 td2Var) {
    }

    private final void s2(td2 td2Var) {
    }

    private final void s3(td2 td2Var) {
    }

    private final void t1(z97 z97Var) {
    }

    private final void t2(td2 td2Var) {
    }

    private final void t3(ca7 ca7Var) {
    }

    private final void u2(td2 td2Var) {
    }

    private final void u3(ca7 ca7Var) {
    }

    private final void v3(td2 td2Var) {
    }

    private final void w0(td2 td2Var) {
    }

    private final void w3(td2 td2Var) {
    }

    private final void y0(td2 td2Var) {
    }

    private final void z0(td2 td2Var) {
    }

    private final void z3(td2 td2Var) {
    }

    private final void B3(td2 td2Var, boolean z) {
    }

    private final void D3(td2 td2Var, boolean z) {
    }

    private final void F3(td2 td2Var, boolean z) {
    }

    private final void H3(td2 td2Var, boolean z) {
    }

    private final void K(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void L2(String str, String str2) {
    }

    private final void M2(String str, String str2) {
    }

    private final void O1(td2 td2Var, rr0 rr0Var) {
    }

    private final void P1(td2 td2Var, rr0 rr0Var) {
    }

    private final void R0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void U0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void X1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void Y1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void a0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void j3(td2 td2Var, long j) {
    }

    private final void k3(td2 td2Var, long j) {
    }

    private final void n2(td2 td2Var, int i) {
    }

    private final void o2(td2 td2Var, int i) {
    }

    private final void p2(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void q2(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void x2(td2 td2Var, int i) {
    }

    private final void x3(td2 td2Var, cb8 cb8Var) {
    }

    private final void y2(td2 td2Var, int i) {
    }

    private final void y3(td2 td2Var, cb8 cb8Var) {
    }

    @Override // yt3
    public final void h(Looper looper, zn8 zn8Var) {
    }

    private final void B2(td2 td2Var, float f2, float f3) {
    }

    private final void C2(td2 td2Var, float f2, float f3) {
    }

    private final void C3(td2 td2Var, boolean z, boolean z2) {
    }

    private final void E3(td2 td2Var, boolean z, boolean z2) {
    }

    private final void G3(td2 td2Var, boolean z, boolean z2) {
    }

    private final void H(td2 td2Var, float f2, float f3) {
    }

    private final void I(td2 td2Var, float f2, float f3) {
    }

    private final void I3(td2 td2Var, boolean z, boolean z2) {
    }

    private final void N2(td2 td2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void O2(td2 td2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void V2(td2 td2Var, float f2, float f3) {
    }

    private final void W2(td2 td2Var, float f2, float f3) {
    }

    private final void b3(td2 td2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void c1(td2 td2Var, TLObject tLObject, boolean z) {
    }

    private final void c3(td2 td2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void e1(td2 td2Var, TLObject tLObject, boolean z) {
    }

    private final void f2(td2 td2Var, int i, int i2) {
    }

    private final void g2(td2 td2Var, int i, int i2) {
    }

    private final void p3(td2 td2Var, float f2, float f3) {
    }

    private final void q3(td2 td2Var, float f2, float f3) {
    }

    private final void D2(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void E2(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void d3(td2 td2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void e3(td2 td2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void f3(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void g3(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void v2(td2 td2Var, float f2, float f3, boolean z) {
    }

    private final void w2(td2 td2Var, float f2, float f3, boolean z) {
    }

    private final void F2(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void G2(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void H2(td2 td2Var, int i, float f2, float f3, boolean z) {
    }

    private final void I2(td2 td2Var, int i, float f2, float f3, boolean z) {
    }

    private final void l3(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void m3(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void Z0(td2 td2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void a1(td2 td2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void J3(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void K3(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
