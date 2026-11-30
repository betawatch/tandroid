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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rlf implements cr2, fba, p5c, n51, f08, ghb, zr3, vhc, i6d, bl0, ysa, yb2, q88 {
    public static rlf b;
    public static final rlf c = new rlf(1);
    public static final rlf d = new rlf(2);
    public static final /* synthetic */ rlf e = new rlf(4);
    public static final rlf f = new rlf(5);
    public static final rlf h = new rlf(6);
    public static final rlf n = new rlf(7);
    public static final rlf r = new rlf(8);
    public static final /* synthetic */ rlf s = new rlf(9);
    public static final rlf w = new rlf(10);
    public static final rlf x = new rlf(11);
    public static final /* synthetic */ rlf y = new rlf(12);
    public final /* synthetic */ byte a;

    public /* synthetic */ rlf(byte b2) {
        this.a = b2;
    }

    public static rj0 B(byte[][] bArr, int i) {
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

    public static void U3(evd evdVar, b96 b96Var, boolean z, TaskCompletionSource taskCompletionSource) {
        synchronized (evdVar.G) {
            rtd rtdVar = (rtd) evdVar.G.remove(b96Var);
            if (rtdVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            j94 j94Var = null;
            rtdVar.b.j().b = null;
            if (z) {
                lue lueVar = evdVar.B;
                j94[] j94VarArr = lueVar == null ? null : lueVar.b;
                if (j94VarArr != null) {
                    int length = j94VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        j94 j94Var2 = j94VarArr[i];
                        if ("location_updates_with_callback".equals(j94Var2.a)) {
                            j94Var = j94Var2;
                            break;
                        }
                        i++;
                    }
                    if (j94Var != null && j94Var.b() >= 1) {
                        naf nafVar = (naf) evdVar.k();
                        prd prdVar = new prd(Boolean.TRUE, taskCompletionSource);
                        Parcel R = nafVar.R();
                        int i2 = fod.a;
                        R.writeInt(1);
                        int r2 = a1f.r(R, 20293);
                        a1f.q(R, 1, 4);
                        R.writeInt(2);
                        a1f.f(R, 3, rtdVar);
                        a1f.s(R, r2);
                        fod.c(R, prdVar);
                        nafVar.V(R, 89);
                    }
                }
                naf nafVar2 = (naf) evdVar.k();
                bsd bsdVar = new bsd(taskCompletionSource);
                int i3 = rtd.c;
                IInterface queryLocalInterface = rtdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                IInterface yefVar = queryLocalInterface instanceof oif ? (oif) queryLocalInterface : new yef(rtdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                IInterface queryLocalInterface2 = bsdVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                IInterface kpeVar = queryLocalInterface2 instanceof uze ? (uze) queryLocalInterface2 : new kpe(bsdVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                Parcel R2 = nafVar2.R();
                int i4 = fod.a;
                R2.writeInt(1);
                int r3 = a1f.r(R2, 20293);
                a1f.q(R2, 1, 4);
                R2.writeInt(2);
                a1f.f(R2, 5, yefVar.asBinder());
                a1f.f(R2, 6, kpeVar.asBinder());
                a1f.s(R2, r3);
                nafVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override // yb2
    public final void A(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void A0(ec2 ec2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final boolean A1(gm gmVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // bl0
    public final float B0() {
        return -1.0f;
    }

    @Override // yb2
    public final void C0(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override // bl0
    public final float D0() {
        return -1.0f;
    }

    @Override // yb2
    public final boolean E(ec2 ec2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override // yb2
    public final void F(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void F1(ec2 ec2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void G(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final boolean G0(ec2 ec2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // yb2
    public final void G1(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void H(ec2 ec2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // f08
    public final Object I(Uri uri, u73 u73Var) {
        return Long.valueOf(xec.W(new BufferedReader(new InputStreamReader(u73Var)).readLine()));
    }

    @Override // yb2
    public final void I0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void I1(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override // q88
    public final /* bridge */ /* synthetic */ Object J(sg9 sg9Var) {
        return null;
    }

    @Override // yb2
    public final void J0(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final fg8 J1() {
        byte b2 = this.a;
        return null;
    }

    @Override // yb2
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override // yb2
    public final void K0(ec2 ec2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void K1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void L(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final boolean L1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // yb2
    public final boolean M() {
        byte b2 = this.a;
        return false;
    }

    @Override // yb2
    public final String M0(ec2 ec2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // yb2
    public final void M1(ec2 ec2Var, q58 q58Var) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override // yb2
    public final void N0(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void N1(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void O(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final int P(ec2 ec2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // yb2
    public final boolean P0(ec2 ec2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // yb2
    public final void Q(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void Q0() {
        byte b2 = this.a;
    }

    @Override // bl0
    public final int Q1() {
        return 0;
    }

    @Override // yb2
    public final boolean R1(y57 y57Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // yb2
    public final lv1 S() {
        byte b2 = this.a;
        return null;
    }

    @Override // yb2
    public final void T(y57 y57Var) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void T1(ec2 ec2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void U(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void U0(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void U1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void V0(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final boolean V1(ec2 ec2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // yb2
    public final void W(ec2 ec2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final boolean W1(ec2 ec2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // bl0
    public final int X() {
        return 0;
    }

    @Override // yb2
    public final void Y(int i) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void Y0(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override // yb2
    public final CharacterStyle a0(ec2 ec2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // yb2
    public final void a1(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void a2(ec2 ec2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // p5c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // yb2
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override // cr2
    public final Object b0(jm2 jm2Var) {
        switch (this.a) {
            case 1:
                Object g = jm2Var.g(new q29(ebc.class, Executor.class));
                g.getClass();
                return new y54((Executor) g);
            case 4:
                return new bk7(jm2Var.G(ak7.class));
            default:
                return new ak7(jm2Var.d(xud.class));
        }
    }

    @Override // zr3
    public final tr3 c(wr3 wr3Var, ip4 ip4Var) {
        if (ip4Var.x == null) {
            return null;
        }
        return new c54(new sr3(6001, new xcc()));
    }

    @Override // yb2
    public final boolean c0() {
        byte b2 = this.a;
        return false;
    }

    @Override // yb2
    public final void c1(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void d() {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void d0(y57 y57Var) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void d2() {
        byte b2 = this.a;
    }

    @Override // fba
    public final Object e() {
        return new bl7(true);
    }

    @Override // yb2
    public final void e2(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override // zr3
    public final yr3 f(wr3 wr3Var, ip4 ip4Var) {
        return yr3.t;
    }

    @Override // yb2
    public final void f1(ec2 ec2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // n51
    public final byte[] g(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // yb2
    public final void g0(String str) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final boolean h() {
        byte b2 = this.a;
        return true;
    }

    @Override // yb2
    public final void h0(ec2 ec2Var, int i) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void h1(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void h2(ec2 ec2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void i() {
        byte b2 = this.a;
    }

    @Override // yb2
    public final boolean i1() {
        byte b2 = this.a;
        return false;
    }

    @Override // yb2
    public final boolean i2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // ghb
    public final boolean j(ip4 ip4Var) {
        String str = ip4Var.t;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // yb2
    public final void j0(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final /* synthetic */ boolean j1(y57 y57Var) {
        byte b2 = this.a;
        return dp1.a(y57Var);
    }

    @Override // yb2
    public final boolean j2(ec2 ec2Var, y57 y57Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // vhc
    public final boolean k() {
        o40 o40Var = pqb.d5;
        if (o40Var == null) {
            o40Var = new o40();
            pqb.d5 = o40Var;
        }
        return o40Var.i != null;
    }

    @Override // yb2
    public final boolean k0(ec2 ec2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // yb2
    public final boolean k1(ec2 ec2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // yb2
    public final void k2() {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void l(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void l0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void l1(ec2 ec2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final rob l2() {
        byte b2 = this.a;
        return null;
    }

    @Override // yb2
    public final void m(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // bl0
    public final int m0() {
        return 0;
    }

    @Override // bl0
    public final float m1() {
        return 0.0f;
    }

    @Override // yb2
    public final void m2(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override // fba
    public final void n(Object obj, gbc gbcVar) {
        gv4 a;
        Map a2 = ((bl7) obj).a();
        em8 n2 = gm8.n();
        for (Map.Entry entry : a2.entrySet()) {
            bm8 bm8Var = (bm8) entry.getKey();
            Object value = entry.getValue();
            String str = bm8Var.a;
            if (value instanceof Boolean) {
                jm8 v = lm8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((lm8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                jm8 v2 = lm8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((lm8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                jm8 v3 = lm8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((lm8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                jm8 v4 = lm8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((lm8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                jm8 v5 = lm8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((lm8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                jm8 v6 = lm8.v();
                v6.c();
                ((lm8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                jm8 v7 = lm8.v();
                hm8 o = im8.o();
                o.c();
                ((im8) o.b).l((Set) value);
                v7.c();
                ((lm8) v7.b).D((im8) o.a());
                a = v7.a();
            } else {
                if (!(value instanceof byte[])) {
                    wtb.i("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                jm8 v8 = lm8.v();
                byte[] bArr = (byte[]) value;
                o51 j = o51.j(0, bArr.length, bArr);
                v8.c();
                ((lm8) v8.b).x(j);
                a = v8.a();
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((gm8) n2.b).m().put(str, (lm8) a);
        }
        gm8 gm8Var = (gm8) n2.a();
        int a3 = gm8Var.a(null);
        Logger logger = gl2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        gl2 gl2Var = new gl2(gbcVar, a3);
        gm8Var.b(gl2Var);
        if (gl2Var.d > 0) {
            gl2Var.j();
        }
    }

    @Override // yb2
    public final void n0(ec2 ec2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void n1(v57 v57Var) {
        byte b2 = this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0547  */
    @Override // i6d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rj0 o(String str, bf0 bf0Var, EnumMap enumMap) {
        int i;
        r34 r34Var;
        it3 it3Var;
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
            kr5.q(bf0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        r34 r34Var2 = r34.d;
        boolean parseBoolean = enumMap.containsKey(r34Var2) ? Boolean.parseBoolean(enumMap.get(r34Var2).toString()) : false;
        r34 r34Var3 = r34.e;
        byte b2 = 2;
        if (enumMap.containsKey(r34Var3)) {
            String obj = enumMap.get(r34Var3).toString();
            if (obj == null) {
                m6d.h("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    kr5.i("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                r34Var = r34.f;
                if (enumMap.containsKey(r34Var)) {
                    enumMap.get(r34Var).getClass();
                    wtb.o();
                    return null;
                }
                r34 r34Var4 = r34.c;
                int parseInt = enumMap.containsKey(r34Var4) ? Integer.parseInt(enumMap.get(r34Var4).toString()) : 30;
                r34 r34Var5 = r34.a;
                int parseInt2 = enumMap.containsKey(r34Var5) ? Integer.parseInt(enumMap.get(r34Var5).toString()) : 2;
                r34 r34Var6 = r34.b;
                Charset forName = enumMap.containsKey(r34Var6) ? Charset.forName(enumMap.get(r34Var6).toString()) : null;
                r34 r34Var7 = r34.h;
                boolean z5 = enumMap.containsKey(r34Var7) && Boolean.parseBoolean(enumMap.get(r34Var7).toString());
                if (parseInt2 < 0 || parseInt2 > 8) {
                    kr5.i("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i8 = 1 << (parseInt2 + 1);
                byte[] bArr = kw7.a;
                if (str.isEmpty()) {
                    throw new v30("Empty message not allowed");
                }
                if (2 == i) {
                    kw7.a(ep7.K1, str, "Consider specifying Compaction.AUTO instead of Compaction.TEXT");
                }
                if (forName == null && !z5) {
                    kw7.a(ep7.d4, str, "Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                }
                StringBuilder sb = new StringBuilder(str.length());
                if (z5) {
                    it3Var = new vc1(str, forName);
                } else {
                    vt2 vt2Var = new vt2(b2);
                    vt2Var.b = str;
                    Charset charset = kw7.e;
                    if (forName == null) {
                        forName = charset;
                        it3Var = vt2Var;
                    } else {
                        it3Var = vt2Var;
                        if (!charset.equals(forName)) {
                            lk1 a = lk1.a(forName);
                            it3Var = vt2Var;
                            if (a != null) {
                                kw7.f(a.a[0], sb);
                                it3Var = vt2Var;
                            }
                        }
                    }
                }
                int length = it3Var.length();
                int F = km8.F(i);
                if (F == 1) {
                    z = parseBoolean;
                    kw7.e(0, length, 0, it3Var, sb);
                } else if (F == 2) {
                    z = parseBoolean;
                    if (z5) {
                        kw7.c(0, it3Var.length(), 0, it3Var, sb);
                    } else {
                        byte[] bytes = it3Var.toString().getBytes(forName);
                        kw7.b(bytes.length, 1, sb, bytes);
                    }
                } else if (F != 3) {
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    loop0: while (i9 < length) {
                        while (i9 < length) {
                            if (it3Var.b(i9)) {
                                kw7.f(it3Var.a(i9), sb);
                                i9++;
                            } else {
                                int length2 = it3Var.length();
                                char c4 = '0';
                                if (i9 < length2) {
                                    int i12 = i9;
                                    int i13 = 0;
                                    while (i12 < length2 && !it3Var.b(i12)) {
                                        char charAt3 = it3Var.charAt(i12);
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
                                    kw7.d(it3Var, i9, i4, sb);
                                    i9 += i4;
                                    z3 = parseBoolean;
                                    z4 = z5;
                                    i10 = 2;
                                    i11 = 0;
                                } else {
                                    int length3 = it3Var.length();
                                    int i15 = i9;
                                    while (true) {
                                        z3 = parseBoolean;
                                        if (i15 >= length3) {
                                            z4 = z5;
                                            break;
                                        }
                                        int i16 = 0;
                                        while (i16 < i14 && i15 < length3 && !it3Var.b(i15)) {
                                            char charAt4 = it3Var.charAt(i15);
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
                                            if (it3Var.b(i15) || ((charAt2 = it3Var.charAt(i15)) != '\t' && charAt2 != '\n' && charAt2 != '\r' && (charAt2 < ' ' || charAt2 > '~'))) {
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
                                        int e2 = kw7.e(i9, i5, i6, it3Var, sb);
                                        i9 += i5;
                                        i11 = e2;
                                    } else {
                                        Charset charset2 = z4 ? null : forName;
                                        CharsetEncoder newEncoder = charset2 == null ? null : charset2.newEncoder();
                                        int length4 = it3Var.length();
                                        int i17 = i9;
                                        while (i17 < length4) {
                                            int i18 = i17;
                                            int i19 = 0;
                                            while (i19 < 13 && !it3Var.b(i18) && (charAt = it3Var.charAt(i18)) >= '0' && charAt <= '9' && (i18 = i17 + (i19 = i19 + 1)) < length4) {
                                            }
                                            if (i19 >= 13) {
                                                break;
                                            }
                                            if (newEncoder != null && !newEncoder.canEncode(it3Var.charAt(i17))) {
                                                char charAt5 = it3Var.charAt(i17);
                                                throw new v30("Non-encodable character detected: " + charAt5 + " (Unicode: " + ((int) charAt5) + ')');
                                            }
                                            i17++;
                                        }
                                        int i20 = i17 - i9;
                                        if (i20 == 0) {
                                            i20 = 1;
                                        }
                                        byte[] bytes2 = z4 ? null : it3Var.subSequence(i9, i9 + i20).toString().getBytes(forName);
                                        if (bytes2 != null ? bytes2.length == 1 : i20 == 1) {
                                            if (i10 == 0) {
                                                if (z4) {
                                                    kw7.c(i9, 1, 0, it3Var, sb);
                                                } else {
                                                    kw7.b(1, 0, sb, bytes2);
                                                }
                                                i9 += i20;
                                            }
                                        }
                                        if (z4) {
                                            kw7.c(i9, i9 + i20, i10, it3Var, sb);
                                        } else {
                                            kw7.b(bytes2.length, i10, sb, bytes2);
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
                    kw7.d(it3Var, 0, length, sb);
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
                            kr5.i("Error correction level must be between 0 and 8!");
                            return null;
                        }
                        char[] cArr = new char[i8];
                        int length6 = sb4.length();
                        for (int i34 = 0; i34 < length6; i34++) {
                            int i35 = i8 - 1;
                            int charAt6 = (sb4.charAt(i34) + cArr[i35]) % 929;
                            while (true) {
                                iArr = ijd.a;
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
                            hjd.a(130728, 17, cf0Var.b());
                            if (i40 == 0) {
                                int i41 = (i39 / 3) * 30;
                                i2 = km8.g(i30, 1, 3, i41);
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
                            int[][] iArr3 = hjd.a;
                            hjd.a(iArr3[i40][i2], 17, cf0Var.b());
                            for (int i47 = 0; i47 < i29; i47++) {
                                hjd.a(iArr3[i40][concat.charAt(i38)], 17, cf0Var.b());
                                i38++;
                            }
                            if (z) {
                                hjd.a(260649, 1, cf0Var.b());
                            } else {
                                hjd.a(iArr3[i40][i3], 17, cf0Var.b());
                                hjd.a(260649, 18, cf0Var.b());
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
                            return B(d2, parseInt);
                        }
                        byte[][] d3 = cf0Var.d(min, min << 2);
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
            r34Var = r34.f;
            if (enumMap.containsKey(r34Var)) {
            }
        }
        i = 1;
        r34Var = r34.f;
        if (enumMap.containsKey(r34Var)) {
        }
    }

    @Override // yb2
    public final boolean o0(ec2 ec2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // bl0
    public final int o1() {
        return 0;
    }

    @Override // ysa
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

    @Override // fba
    public final Object q(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            gm8 o = gm8.o(fileInputStream);
            bl7 bl7Var = new bl7(false);
            cm8[] cm8VarArr = (cm8[]) Arrays.copyOf(new cm8[0], 0);
            bl7Var.b();
            if (cm8VarArr.length > 0) {
                cm8 cm8Var = cm8VarArr[0];
                throw null;
            }
            Map l = o.l();
            l.getClass();
            for (Map.Entry entry : l.entrySet()) {
                String str = (String) entry.getKey();
                lm8 lm8Var = (lm8) entry.getValue();
                str.getClass();
                lm8Var.getClass();
                int u = lm8Var.u();
                switch (u == 0 ? -1 : dm8.a[km8.F(u)]) {
                    case -1:
                        throw new iy2("Value case is null.", null);
                    case 0:
                    default:
                        throw new iq2();
                    case 1:
                        bl7Var.d(new bm8(str), Boolean.valueOf(lm8Var.l()));
                        break;
                    case 2:
                        bl7Var.d(new bm8(str), Float.valueOf(lm8Var.p()));
                        break;
                    case 3:
                        bl7Var.d(new bm8(str), Double.valueOf(lm8Var.o()));
                        break;
                    case 4:
                        bl7Var.d(new bm8(str), Integer.valueOf(lm8Var.q()));
                        break;
                    case 5:
                        bl7Var.d(new bm8(str), Long.valueOf(lm8Var.r()));
                        break;
                    case 6:
                        bm8 bm8Var = new bm8(str);
                        String s2 = lm8Var.s();
                        s2.getClass();
                        bl7Var.d(bm8Var, s2);
                        break;
                    case 7:
                        bm8 bm8Var2 = new bm8(str);
                        os5 n2 = lm8Var.t().n();
                        n2.getClass();
                        bl7Var.d(bm8Var2, bm2.m(n2));
                        break;
                    case 8:
                        bm8 bm8Var3 = new bm8(str);
                        o51 m = lm8Var.m();
                        int size = m.size();
                        if (size == 0) {
                            bArr = ps5.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m.k(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        bl7Var.d(bm8Var3, bArr);
                        break;
                    case 9:
                        throw new iy2("Value not set.", null);
                }
            }
            return new bl7(new LinkedHashMap(bl7Var.a()), true);
        } catch (bt5 e2) {
            throw new iy2("Unable to parse preferences proto.", e2);
        }
    }

    @Override // yb2
    public final void q0(ec2 ec2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void q1(ec2 ec2Var, int i) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void r() {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void r0() {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void r1(ec2 ec2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // ghb
    public final ihb s(ip4 ip4Var) {
        char c2;
        String str = ip4Var.t;
        List list = ip4Var.w;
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
                    gr2 gr2Var = new gr2();
                    b08 b08Var = new b08((byte[]) list.get(0));
                    int H = b08Var.H();
                    int H2 = b08Var.H();
                    Paint paint = new Paint();
                    gr2Var.a = paint;
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    paint.setPathEffect(null);
                    Paint paint2 = new Paint();
                    gr2Var.b = paint2;
                    paint2.setStyle(Paint.Style.FILL);
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                    paint2.setPathEffect(null);
                    gr2Var.c = new Canvas();
                    gr2Var.d = new rs3(719, 575, 0, 719, 0, 575);
                    gr2Var.e = new qs3(0, new int[]{0, -1, -16777216, -8421505}, gr2.i(), gr2.k());
                    gr2Var.f = new ws3(H, H2);
                    return gr2Var;
                case 1:
                    return new hba((byte) 12);
                case 2:
                    return new hk4((byte) 19);
                case 3:
                    return new qkc((byte) 2);
                case 4:
                    return new hac(list);
                case 5:
                    return new ksa(list);
                case 6:
                    return new zpc(list);
                case 7:
                    return new vgb();
                case '\b':
                    return new f9c();
            }
        }
        kr5.i(b00.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override // yb2
    public final boolean s0(ec2 ec2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // vhc
    public final void t(boolean z, float[] fArr) {
        o40 o40Var = pqb.d5;
        if (o40Var == null) {
            o40Var = new o40();
            pqb.d5 = o40Var;
        }
        o40Var.d(z, fArr);
    }

    @Override // yb2
    public final void t1(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final String u(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // yb2
    public final void u0(ec2 ec2Var, long j) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void u1(ec2 ec2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        n01.u(ec2Var.getContext(), str);
    }

    @Override // yb2
    public final void v(ec2 ec2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void v1(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final boolean w0(ec2 ec2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // yb2
    public final boolean w1() {
        byte b2 = this.a;
        return false;
    }

    @Override // zr3
    public final int x(ip4 ip4Var) {
        return ip4Var.x != null ? 1 : 0;
    }

    @Override // bl0
    public final int x0() {
        return 0;
    }

    @Override // bl0
    public final int x1() {
        return 0;
    }

    @Override // ghb
    public final int y(ip4 ip4Var) {
        String str = ip4Var.t;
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
        kr5.i(b00.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override // yb2
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // yb2
    public final void y1(ec2 ec2Var, iq0 iq0Var) {
        byte b2 = this.a;
    }

    @Override // yb2
    public final void z(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // yb2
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

    @Override // zr3
    public final void a() {
    }

    @Override // zr3
    public final void release() {
    }

    private final void D1(ec2 ec2Var) {
    }

    private final void E1(ec2 ec2Var) {
    }

    private final void E2(ec2 ec2Var) {
    }

    private final void F0(ec2 ec2Var) {
    }

    private final void F2(ec2 ec2Var) {
    }

    private final void H0(ec2 ec2Var) {
    }

    private final void K2(ec2 ec2Var) {
    }

    private final void K3(int i) {
    }

    private final void L2(ec2 ec2Var) {
    }

    private final void L3(int i) {
    }

    private final void M2(ec2 ec2Var) {
    }

    private final void N2(ec2 ec2Var) {
    }

    private final void O2(ec2 ec2Var) {
    }

    private final void P1(ec2 ec2Var) {
    }

    private final void P2(ec2 ec2Var) {
    }

    private final void P3(y57 y57Var) {
    }

    private final void Q3(y57 y57Var) {
    }

    private final void R0(ec2 ec2Var) {
    }

    private final void S0(ec2 ec2Var) {
    }

    private final void S1(ec2 ec2Var) {
    }

    private final void S2(ec2 ec2Var) {
    }

    private final void T2(ec2 ec2Var) {
    }

    private final void b1(ec2 ec2Var) {
    }

    private final void c3(String str) {
    }

    private final void d1(ec2 ec2Var) {
    }

    private final void d3(String str) {
    }

    private final void e1(v57 v57Var) {
    }

    private final void g1(v57 v57Var) {
    }

    private final void g2(ec2 ec2Var) {
    }

    private final void i0(ec2 ec2Var) {
    }

    private final void i3(ec2 ec2Var) {
    }

    private final void j3(ec2 ec2Var) {
    }

    private final void m3(ec2 ec2Var) {
    }

    private final void n2(ec2 ec2Var) {
    }

    private final void n3(ec2 ec2Var) {
    }

    private final void o2(ec2 ec2Var) {
    }

    private final void o3(y57 y57Var) {
    }

    private final void p0(ec2 ec2Var) {
    }

    private final void p1(ec2 ec2Var) {
    }

    private final void p2(ec2 ec2Var) {
    }

    private final void p3(y57 y57Var) {
    }

    private final void q3(ec2 ec2Var) {
    }

    private final void r3(ec2 ec2Var) {
    }

    private final void s1(ec2 ec2Var) {
    }

    private final void t0(ec2 ec2Var) {
    }

    private final void u3(ec2 ec2Var) {
    }

    private final void v0(ec2 ec2Var) {
    }

    private final void v3(ec2 ec2Var) {
    }

    private final void A3(ec2 ec2Var, boolean z) {
    }

    private final void B1(ec2 ec2Var, iq0 iq0Var) {
    }

    private final void C1(ec2 ec2Var, iq0 iq0Var) {
    }

    private final void C3(ec2 ec2Var, boolean z) {
    }

    private final void G2(String str, String str2) {
    }

    private final void H1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void H2(String str, String str2) {
    }

    private final void L0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void R(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void V(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void Z1(ec2 ec2Var, int i) {
    }

    private final void b2(ec2 ec2Var, int i) {
    }

    private final void c2(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void e3(ec2 ec2Var, long j) {
    }

    private final void f2(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void f3(ec2 ec2Var, long j) {
    }

    private final void s2(ec2 ec2Var, int i) {
    }

    private final void s3(ec2 ec2Var, q58 q58Var) {
    }

    private final void t2(ec2 ec2Var, int i) {
    }

    private final void t3(ec2 ec2Var, q58 q58Var) {
    }

    private final void w3(ec2 ec2Var, boolean z) {
    }

    private final void y3(ec2 ec2Var, boolean z) {
    }

    @Override // zr3
    public final void w(Looper looper, ki8 ki8Var) {
    }

    private final void B3(ec2 ec2Var, boolean z, boolean z2) {
    }

    private final void C(ec2 ec2Var, float f2, float f3) {
    }

    private final void D(ec2 ec2Var, float f2, float f3) {
    }

    private final void D3(ec2 ec2Var, boolean z, boolean z2) {
    }

    private final void I2(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void J2(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void Q2(ec2 ec2Var, float f2, float f3) {
    }

    private final void R2(ec2 ec2Var, float f2, float f3) {
    }

    private final void W2(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void X0(ec2 ec2Var, TLObject tLObject, boolean z) {
    }

    private final void X1(ec2 ec2Var, int i, int i2) {
    }

    private final void X2(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Y1(ec2 ec2Var, int i, int i2) {
    }

    private final void Z0(ec2 ec2Var, TLObject tLObject, boolean z) {
    }

    private final void k3(ec2 ec2Var, float f2, float f3) {
    }

    private final void l3(ec2 ec2Var, float f2, float f3) {
    }

    private final void w2(ec2 ec2Var, float f2, float f3) {
    }

    private final void x2(ec2 ec2Var, float f2, float f3) {
    }

    private final void x3(ec2 ec2Var, boolean z, boolean z2) {
    }

    private final void z3(ec2 ec2Var, boolean z, boolean z2) {
    }

    private final void Y2(ec2 ec2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void Z2(ec2 ec2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void a3(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void b3(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void q2(ec2 ec2Var, float f2, float f3, boolean z) {
    }

    private final void r2(ec2 ec2Var, float f2, float f3, boolean z) {
    }

    private final void y2(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void z2(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void A2(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void B2(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void C2(ec2 ec2Var, int i, float f2, float f3, boolean z) {
    }

    private final void D2(ec2 ec2Var, int i, float f2, float f3, boolean z) {
    }

    private final void g3(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void h3(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void T0(ec2 ec2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void W0(ec2 ec2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void G3(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void H3(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
