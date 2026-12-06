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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class grf implements os2, xfa, qac, q61, v48, hmb, wt3, cnc, ybd, dm0, aya, kd2, hd8 {
    public static grf b;
    public static final grf c = new grf(1);
    public static final grf d = new grf(2);
    public static final /* synthetic */ grf e = new grf(4);
    public static final grf f = new grf(5);
    public static final grf h = new grf(6);
    public static final grf n = new grf(7);
    public static final grf r = new grf(8);
    public static final /* synthetic */ grf s = new grf(9);
    public static final grf w = new grf(10);
    public static final grf x = new grf(11);
    public static final /* synthetic */ grf y = new grf(12);
    public final /* synthetic */ byte a;

    public /* synthetic */ grf(byte b2) {
        this.a = b2;
    }

    public static vk0 B(byte[][] bArr, int i) {
        int i2 = i << 1;
        vk0 vk0Var = new vk0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = vk0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (vk0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    vk0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return vk0Var;
    }

    public static byte[][] Q3(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static void T3(String str) {
        if (str == null || str.length() == 0) {
            throw new z50("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
        }
        if (str.startsWith("sk_")) {
            throw new z50("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
    }

    public static void W3(u0e u0eVar, mc6 mc6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        synchronized (u0eVar.G) {
            hzd hzdVar = (hzd) u0eVar.G.remove(mc6Var);
            if (hzdVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            eb4 eb4Var = null;
            hzdVar.b.j().b = null;
            if (z) {
                zze zzeVar = u0eVar.B;
                eb4[] eb4VarArr = zzeVar == null ? null : zzeVar.b;
                if (eb4VarArr != null) {
                    int length = eb4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        eb4 eb4Var2 = eb4VarArr[i];
                        if ("location_updates_with_callback".equals(eb4Var2.a)) {
                            eb4Var = eb4Var2;
                            break;
                        }
                        i++;
                    }
                    if (eb4Var != null && eb4Var.b() >= 1) {
                        cgf cgfVar = (cgf) u0eVar.k();
                        fxd fxdVar = new fxd(Boolean.TRUE, taskCompletionSource);
                        Parcel R = cgfVar.R();
                        int i2 = vtd.a;
                        R.writeInt(1);
                        int r2 = u6f.r(R, 20293);
                        u6f.q(R, 1, 4);
                        R.writeInt(2);
                        u6f.f(R, 3, hzdVar);
                        u6f.s(R, r2);
                        vtd.c(R, fxdVar);
                        cgfVar.V(R, 89);
                    }
                }
                cgf cgfVar2 = (cgf) u0eVar.k();
                rxd rxdVar = new rxd(taskCompletionSource);
                int i3 = hzd.c;
                IInterface queryLocalInterface = hzdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                IInterface nkfVar = queryLocalInterface instanceof dof ? (dof) queryLocalInterface : new nkf(hzdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                IInterface queryLocalInterface2 = rxdVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                IInterface yueVar = queryLocalInterface2 instanceof i5f ? (i5f) queryLocalInterface2 : new yue(rxdVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                Parcel R2 = cgfVar2.R();
                int i4 = vtd.a;
                R2.writeInt(1);
                int r3 = u6f.r(R2, 20293);
                u6f.q(R2, 1, 4);
                R2.writeInt(2);
                u6f.f(R2, 5, nkfVar.asBinder());
                u6f.f(R2, 6, yueVar.asBinder());
                u6f.s(R2, r3);
                cgfVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override // kd2
    public final void A(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void A1(qd2 qd2Var, lr0 lr0Var) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void B0(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void B1() {
        byte b2 = this.a;
    }

    @Override // kd2
    public final boolean C1(um umVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // dm0
    public final int D0() {
        return 0;
    }

    @Override // dm0
    public final int D1() {
        return 0;
    }

    @Override // kd2
    public final boolean E(qd2 qd2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override // dm0
    public final float E0() {
        return -1.0f;
    }

    @Override // kd2
    public final void E1(qd2 qd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void F(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final boolean F0(qd2 qd2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // kd2
    public final void F1(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void G(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override // dm0
    public final float G0() {
        return -1.0f;
    }

    @Override // kd2
    public final void H(qd2 qd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void H0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void H1(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final xk8 I1() {
        byte b2 = this.a;
        return null;
    }

    @Override // kd2
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    @Override // kd2
    public final void J0(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void J1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void K(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final boolean K1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // kd2
    public final boolean L() {
        byte b2 = this.a;
        return false;
    }

    @Override // kd2
    public final void L1(qd2 qd2Var, ga8 ga8Var) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final int M() {
        byte b2 = this.a;
        return 0;
    }

    @Override // kd2
    public final void M0(qd2 qd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void M1(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void N(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final String N0(qd2 qd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // kd2
    public final int O(qd2 qd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // kd2
    public final void O0(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void P(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final boolean Q1(k97 k97Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // kd2
    public final pw1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override // kd2
    public final boolean R0(qd2 qd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // kd2
    public final void S(k97 k97Var) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void S0() {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void S1(qd2 qd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void T(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void T1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // dm0
    public final int U() {
        return 0;
    }

    @Override // kd2
    public final boolean U1(qd2 qd2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // kd2
    public final void V(qd2 qd2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final boolean V1(qd2 qd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // kd2
    public final void W0(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void X(int i) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void X0(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final boolean Y() {
        byte b2 = this.a;
        return false;
    }

    @Override // kd2
    public final CharacterStyle Z(qd2 qd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // kd2
    public final void Z1(qd2 qd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void a1(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override // dm0
    public final int a2() {
        return 0;
    }

    @Override // qac
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // kd2
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override // kd2
    public final boolean b0() {
        byte b2 = this.a;
        return false;
    }

    @Override // wt3
    public final qt3 c(tt3 tt3Var, or4 or4Var) {
        if (or4Var.x == null) {
            return null;
        }
        return new z64(new pt3(6001, new cic()));
    }

    @Override // kd2
    public final void c0(k97 k97Var) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void c1(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void c2() {
        byte b2 = this.a;
    }

    @Override // xfa
    public final Object d() {
        return new ko7(true);
    }

    @Override // os2
    public final Object d0(vn2 vn2Var) {
        switch (this.a) {
            case 1:
                Object j = vn2Var.j(new l79(jgc.class, Executor.class));
                j.getClass();
                return new u74((Executor) j);
            case 4:
                return new kn7(vn2Var.G(jn7.class));
            default:
                return new jn7(vn2Var.e(n0e.class));
        }
    }

    @Override // kd2
    public final void d2(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override // wt3
    public final vt3 e(tt3 tt3Var, or4 or4Var) {
        return vt3.t;
    }

    @Override // hd8
    public final /* bridge */ /* synthetic */ Object e0(kl9 kl9Var) {
        return null;
    }

    @Override // kd2
    public final void e1(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final boolean f() {
        byte b2 = this.a;
        return true;
    }

    @Override // kd2
    public final void f0(String str) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void g() {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void g0(qd2 qd2Var, int i) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void g2(qd2 qd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // cnc
    public final boolean h() {
        r50 r50Var = svb.d5;
        if (r50Var == null) {
            r50Var = new r50();
            svb.d5 = r50Var;
        }
        return r50Var.i != null;
    }

    @Override // kd2
    public final boolean h2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // q61
    public final byte[] i(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // kd2
    public final void i0(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void i1(qd2 qd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final boolean i2(qd2 qd2Var, k97 k97Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // hmb
    public final boolean j(or4 or4Var) {
        String str = or4Var.t;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // kd2
    public final boolean j0(qd2 qd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // kd2
    public final void j1(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void j2() {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void k(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void k0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final utb k2() {
        byte b2 = this.a;
        return null;
    }

    @Override // xfa
    public final void l(Object obj, lgc lgcVar) {
        hy4 a;
        Map a2 = ((ko7) obj).a();
        yq8 n2 = ar8.n();
        for (Map.Entry entry : a2.entrySet()) {
            vq8 vq8Var = (vq8) entry.getKey();
            Object value = entry.getValue();
            String str = vq8Var.a;
            if (value instanceof Boolean) {
                dr8 v = fr8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((fr8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                dr8 v2 = fr8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((fr8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                dr8 v3 = fr8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((fr8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                dr8 v4 = fr8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((fr8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                dr8 v5 = fr8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((fr8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                dr8 v6 = fr8.v();
                v6.c();
                ((fr8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                dr8 v7 = fr8.v();
                br8 o = cr8.o();
                o.c();
                ((cr8) o.b).l((Set) value);
                v7.c();
                ((fr8) v7.b).D((cr8) o.a());
                a = v7.a();
            } else {
                if (!(value instanceof byte[])) {
                    fpb.c("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                dr8 v8 = fr8.v();
                byte[] bArr = (byte[]) value;
                r61 j = r61.j(0, bArr.length, bArr);
                v8.c();
                ((fr8) v8.b).x(j);
                a = v8.a();
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((ar8) n2.b).m().put(str, (fr8) a);
        }
        ar8 ar8Var = (ar8) n2.a();
        int a3 = ar8Var.a(null);
        Logger logger = sm2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        sm2 sm2Var = new sm2(lgcVar, a3);
        ar8Var.b(sm2Var);
        if (sm2Var.d > 0) {
            sm2Var.j();
        }
    }

    @Override // kd2
    public final boolean l1() {
        byte b2 = this.a;
        return false;
    }

    @Override // kd2
    public final void l2(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void m(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void m0(qd2 qd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final /* synthetic */ boolean m1(k97 k97Var) {
        byte b2 = this.a;
        return iq1.a(k97Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0547  */
    @Override // ybd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vk0 n(String str, eg0 eg0Var, EnumMap enumMap) {
        int i;
        q54 q54Var;
        gv3 gv3Var;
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
        if (eg0Var != eg0.c) {
            eg6.h(eg0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        q54 q54Var2 = q54.d;
        boolean parseBoolean = enumMap.containsKey(q54Var2) ? Boolean.parseBoolean(enumMap.get(q54Var2).toString()) : false;
        q54 q54Var3 = q54.e;
        byte b2 = 2;
        if (enumMap.containsKey(q54Var3)) {
            String obj = enumMap.get(q54Var3).toString();
            if (obj == null) {
                i8d.i("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    eg6.i("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                q54Var = q54.f;
                if (enumMap.containsKey(q54Var)) {
                    enumMap.get(q54Var).getClass();
                    lec.d();
                    return null;
                }
                q54 q54Var4 = q54.c;
                int parseInt = enumMap.containsKey(q54Var4) ? Integer.parseInt(enumMap.get(q54Var4).toString()) : 30;
                q54 q54Var5 = q54.a;
                int parseInt2 = enumMap.containsKey(q54Var5) ? Integer.parseInt(enumMap.get(q54Var5).toString()) : 2;
                q54 q54Var6 = q54.b;
                Charset forName = enumMap.containsKey(q54Var6) ? Charset.forName(enumMap.get(q54Var6).toString()) : null;
                q54 q54Var7 = q54.h;
                boolean z5 = enumMap.containsKey(q54Var7) && Boolean.parseBoolean(enumMap.get(q54Var7).toString());
                if (parseInt2 < 0 || parseInt2 > 8) {
                    eg6.i("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i8 = 1 << (parseInt2 + 1);
                byte[] bArr = a18.a;
                if (str.isEmpty()) {
                    throw new y40("Empty message not allowed");
                }
                if (2 == i) {
                    a18.a(yt7.K1, str, "Consider specifying Compaction.AUTO instead of Compaction.TEXT");
                }
                if (forName == null && !z5) {
                    a18.a(yt7.d4, str, "Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                }
                StringBuilder sb = new StringBuilder(str.length());
                if (z5) {
                    gv3Var = new ad3(str, forName);
                } else {
                    xe3 xe3Var = new xe3(b2);
                    xe3Var.b = str;
                    Charset charset = a18.e;
                    if (forName == null) {
                        forName = charset;
                        gv3Var = xe3Var;
                    } else {
                        gv3Var = xe3Var;
                        if (!charset.equals(forName)) {
                            ql1 a = ql1.a(forName);
                            gv3Var = xe3Var;
                            if (a != null) {
                                a18.f(a.a[0], sb);
                                gv3Var = xe3Var;
                            }
                        }
                    }
                }
                int length = gv3Var.length();
                int F = er8.F(i);
                if (F == 1) {
                    z = parseBoolean;
                    a18.e(0, length, 0, gv3Var, sb);
                } else if (F == 2) {
                    z = parseBoolean;
                    if (z5) {
                        a18.c(0, gv3Var.length(), 0, gv3Var, sb);
                    } else {
                        byte[] bytes = gv3Var.toString().getBytes(forName);
                        a18.b(bytes.length, 1, sb, bytes);
                    }
                } else if (F != 3) {
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    loop0: while (i9 < length) {
                        while (i9 < length) {
                            if (gv3Var.y(i9)) {
                                a18.f(gv3Var.f(i9), sb);
                                i9++;
                            } else {
                                int length2 = gv3Var.length();
                                char c4 = '0';
                                if (i9 < length2) {
                                    int i12 = i9;
                                    int i13 = 0;
                                    while (i12 < length2 && !gv3Var.y(i12)) {
                                        char charAt3 = gv3Var.charAt(i12);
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
                                    a18.d(gv3Var, i9, i4, sb);
                                    i9 += i4;
                                    z3 = parseBoolean;
                                    z4 = z5;
                                    i10 = 2;
                                    i11 = 0;
                                } else {
                                    int length3 = gv3Var.length();
                                    int i15 = i9;
                                    while (true) {
                                        z3 = parseBoolean;
                                        if (i15 >= length3) {
                                            z4 = z5;
                                            break;
                                        }
                                        int i16 = 0;
                                        while (i16 < i14 && i15 < length3 && !gv3Var.y(i15)) {
                                            char charAt4 = gv3Var.charAt(i15);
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
                                            if (gv3Var.y(i15) || ((charAt2 = gv3Var.charAt(i15)) != '\t' && charAt2 != '\n' && charAt2 != '\r' && (charAt2 < ' ' || charAt2 > '~'))) {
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
                                        int e2 = a18.e(i9, i5, i6, gv3Var, sb);
                                        i9 += i5;
                                        i11 = e2;
                                    } else {
                                        Charset charset2 = z4 ? null : forName;
                                        CharsetEncoder newEncoder = charset2 == null ? null : charset2.newEncoder();
                                        int length4 = gv3Var.length();
                                        int i17 = i9;
                                        while (i17 < length4) {
                                            int i18 = i17;
                                            int i19 = 0;
                                            while (i19 < 13 && !gv3Var.y(i18) && (charAt = gv3Var.charAt(i18)) >= '0' && charAt <= '9' && (i18 = i17 + (i19 = i19 + 1)) < length4) {
                                            }
                                            if (i19 >= 13) {
                                                break;
                                            }
                                            if (newEncoder != null && !newEncoder.canEncode(gv3Var.charAt(i17))) {
                                                char charAt5 = gv3Var.charAt(i17);
                                                throw new y40("Non-encodable character detected: " + charAt5 + " (Unicode: " + ((int) charAt5) + ')');
                                            }
                                            i17++;
                                        }
                                        int i20 = i17 - i9;
                                        if (i20 == 0) {
                                            i20 = 1;
                                        }
                                        byte[] bytes2 = z4 ? null : gv3Var.subSequence(i9, i9 + i20).toString().getBytes(forName);
                                        if (bytes2 != null ? bytes2.length == 1 : i20 == 1) {
                                            if (i10 == 0) {
                                                if (z4) {
                                                    a18.c(i9, 1, 0, gv3Var, sb);
                                                } else {
                                                    a18.b(1, 0, sb, bytes2);
                                                }
                                                i9 += i20;
                                            }
                                        }
                                        if (z4) {
                                            a18.c(i9, i9 + i20, i10, gv3Var, sb);
                                        } else {
                                            a18.b(bytes2.length, i10, sb, bytes2);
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
                    a18.d(gv3Var, 0, length, sb);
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
                            throw new y40("Unable to fit message in columns");
                        }
                        int i29 = iArr2[c2];
                        int i30 = iArr2[c3];
                        int i31 = (i29 * i30) - i8 > length5 + 1 ? (r5 - length5) - 1 : 0;
                        if (length5 + i8 + 1 > 929) {
                            throw new y40("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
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
                            eg6.i("Error correction level must be between 0 and 8!");
                            return null;
                        }
                        char[] cArr = new char[i8];
                        int length6 = sb4.length();
                        for (int i34 = 0; i34 < length6; i34++) {
                            int i35 = i8 - 1;
                            int charAt6 = (sb4.charAt(i34) + cArr[i35]) % 929;
                            while (true) {
                                iArr = dpd.a;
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
                        fg0 fg0Var = new fg0();
                        fg0Var.d = new gg0[i30];
                        for (int i37 = 0; i37 < i30; i37++) {
                            ((gg0[]) fg0Var.d)[i37] = new gg0(((i29 + 4) * 17) + 1);
                        }
                        fg0Var.c = i29 * 17;
                        fg0Var.b = i30;
                        fg0Var.a = -1;
                        String concat = sb4.concat(sb6);
                        int i38 = 0;
                        for (int i39 = 0; i39 < i30; i39++) {
                            int i40 = i39 % 3;
                            fg0Var.a++;
                            cpd.a(130728, 17, fg0Var.b());
                            if (i40 == 0) {
                                int i41 = (i39 / 3) * 30;
                                i2 = er8.g(i30, 1, 3, i41);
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
                            int[][] iArr3 = cpd.a;
                            cpd.a(iArr3[i40][i2], 17, fg0Var.b());
                            for (int i47 = 0; i47 < i29; i47++) {
                                cpd.a(iArr3[i40][concat.charAt(i38)], 17, fg0Var.b());
                                i38++;
                            }
                            if (z) {
                                cpd.a(260649, 1, fg0Var.b());
                            } else {
                                cpd.a(iArr3[i40][i3], 17, fg0Var.b());
                                cpd.a(260649, 18, fg0Var.b());
                            }
                        }
                        byte[][] d2 = fg0Var.d(1, 4);
                        if (d2[0].length < d2.length) {
                            d2 = Q3(d2);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int min = Math.min(0 / d2[0].length, 0 / d2.length);
                        if (min <= 1) {
                            return B(d2, parseInt);
                        }
                        byte[][] d3 = fg0Var.d(min, min << 2);
                        if (z2) {
                            d3 = Q3(d3);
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
            q54Var = q54.f;
            if (enumMap.containsKey(q54Var)) {
            }
        }
        i = 1;
        q54Var = q54.f;
        if (enumMap.containsKey(q54Var)) {
        }
    }

    @Override // kd2
    public final boolean n0(qd2 qd2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // kd2
    public final boolean n1(qd2 qd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // aya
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

    @Override // kd2
    public final void o1(qd2 qd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // xfa
    public final Object p(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            ar8 o = ar8.o(fileInputStream);
            ko7 ko7Var = new ko7(false);
            wq8[] wq8VarArr = (wq8[]) Arrays.copyOf(new wq8[0], 0);
            ko7Var.b();
            if (wq8VarArr.length > 0) {
                wq8 wq8Var = wq8VarArr[0];
                throw null;
            }
            Map l = o.l();
            l.getClass();
            for (Map.Entry entry : l.entrySet()) {
                String str = (String) entry.getKey();
                fr8 fr8Var = (fr8) entry.getValue();
                str.getClass();
                fr8Var.getClass();
                int u = fr8Var.u();
                switch (u == 0 ? -1 : xq8.a[er8.F(u)]) {
                    case -1:
                        throw new b03("Value case is null.", null);
                    case 0:
                    default:
                        throw new ur2();
                    case 1:
                        ko7Var.d(new vq8(str), Boolean.valueOf(fr8Var.l()));
                        break;
                    case 2:
                        ko7Var.d(new vq8(str), Float.valueOf(fr8Var.p()));
                        break;
                    case 3:
                        ko7Var.d(new vq8(str), Double.valueOf(fr8Var.o()));
                        break;
                    case 4:
                        ko7Var.d(new vq8(str), Integer.valueOf(fr8Var.q()));
                        break;
                    case 5:
                        ko7Var.d(new vq8(str), Long.valueOf(fr8Var.r()));
                        break;
                    case 6:
                        vq8 vq8Var = new vq8(str);
                        String s2 = fr8Var.s();
                        s2.getClass();
                        ko7Var.d(vq8Var, s2);
                        break;
                    case 7:
                        vq8 vq8Var2 = new vq8(str);
                        xv5 n2 = fr8Var.t().n();
                        n2.getClass();
                        ko7Var.d(vq8Var2, nn2.m(n2));
                        break;
                    case 8:
                        vq8 vq8Var3 = new vq8(str);
                        r61 m = fr8Var.m();
                        int size = m.size();
                        if (size == 0) {
                            bArr = yv5.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m.k(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        ko7Var.d(vq8Var3, bArr);
                        break;
                    case 9:
                        throw new b03("Value not set.", null);
                }
            }
            return new ko7(new LinkedHashMap(ko7Var.a()), true);
        } catch (kw5 e2) {
            throw new b03("Unable to parse preferences proto.", e2);
        }
    }

    @Override // kd2
    public final void p0(qd2 qd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void p1(h97 h97Var) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void q() {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void q0() {
        byte b2 = this.a;
    }

    @Override // dm0
    public final float q1() {
        return 0.0f;
    }

    @Override // kd2
    public final boolean r0(qd2 qd2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // dm0
    public final int r1() {
        return 0;
    }

    @Override // cnc
    public final void s(boolean z, float[] fArr) {
        r50 r50Var = svb.d5;
        if (r50Var == null) {
            r50Var = new r50();
            svb.d5 = r50Var;
        }
        r50Var.d(z, fArr);
    }

    @Override // dm0
    public final int s0() {
        return 0;
    }

    @Override // kd2
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // kd2
    public final void t0(qd2 qd2Var, long j) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void t1(qd2 qd2Var, int i) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void u(qd2 qd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void u1(qd2 qd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // hmb
    public final jmb v(or4 or4Var) {
        char c2;
        String str = or4Var.t;
        List list = or4Var.w;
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
                    ss2 ss2Var = new ss2();
                    r48 r48Var = new r48((byte[]) list.get(0));
                    int H = r48Var.H();
                    int H2 = r48Var.H();
                    Paint paint = new Paint();
                    ss2Var.a = paint;
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    paint.setPathEffect(null);
                    Paint paint2 = new Paint();
                    ss2Var.b = paint2;
                    paint2.setStyle(Paint.Style.FILL);
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                    paint2.setPathEffect(null);
                    ss2Var.c = new Canvas();
                    ss2Var.d = new pu3(719, 575, 0, 719, 0, 575);
                    ss2Var.e = new ou3(0, new int[]{0, -1, -16777216, -8421505}, ss2.f(), ss2.g());
                    ss2Var.f = new uu3(H, H2);
                    return ss2Var;
                case 1:
                    return new zfa((byte) 12);
                case 2:
                    return new kt4((byte) 17);
                case 3:
                    return new bec((byte) 5);
                case 4:
                    return new mfc(list);
                case 5:
                    return new mxa(list);
                case 6:
                    return new fvc(list);
                case 7:
                    return new wlb();
                case '\b':
                    return new iec();
            }
        }
        eg6.i(f10.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override // kd2
    public final boolean v0(qd2 qd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // kd2
    public final void v1(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // wt3
    public final int w(or4 or4Var) {
        return or4Var.x != null ? 1 : 0;
    }

    @Override // kd2
    public final void w1(qd2 qd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        q11.u(qd2Var.getContext(), str);
    }

    @Override // v48
    public final Object x(Uri uri, p93 p93Var) {
        return Long.valueOf(dkc.W(new BufferedReader(new InputStreamReader(p93Var)).readLine()));
    }

    @Override // kd2
    public final boolean x0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // kd2
    public final void x1(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override // hmb
    public final int y(or4 or4Var) {
        String str = or4Var.t;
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
        eg6.i(f10.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override // kd2
    public final boolean y1() {
        byte b2 = this.a;
        return false;
    }

    @Override // kd2
    public final void z(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // kd2
    public final void z0(qd2 qd2Var, boolean z) {
        byte b2 = this.a;
    }

    private final void I0() {
    }

    private final void K0() {
    }

    private final void K3() {
    }

    private final void L3() {
    }

    private final void O3() {
    }

    private final void P3() {
    }

    private final void U3() {
    }

    private final void V3() {
    }

    private final void Y2() {
    }

    private final void Z2() {
    }

    private final void h0() {
    }

    private final void o0() {
    }

    private final void y2() {
    }

    private final void z2() {
    }

    @Override // wt3
    public final void a() {
    }

    @Override // wt3
    public final void release() {
    }

    private final void A0(qd2 qd2Var) {
    }

    private final void C0(qd2 qd2Var) {
    }

    private final void G1(qd2 qd2Var) {
    }

    private final void I2(qd2 qd2Var) {
    }

    private final void J2(qd2 qd2Var) {
    }

    private final void L0(qd2 qd2Var) {
    }

    private final void M3(int i) {
    }

    private final void N3(int i) {
    }

    private final void O2(qd2 qd2Var) {
    }

    private final void P0(qd2 qd2Var) {
    }

    private final void P1(qd2 qd2Var) {
    }

    private final void P2(qd2 qd2Var) {
    }

    private final void Q2(qd2 qd2Var) {
    }

    private final void R1(qd2 qd2Var) {
    }

    private final void R2(qd2 qd2Var) {
    }

    private final void R3(k97 k97Var) {
    }

    private final void S2(qd2 qd2Var) {
    }

    private final void S3(k97 k97Var) {
    }

    private final void T2(qd2 qd2Var) {
    }

    private final void U0(qd2 qd2Var) {
    }

    private final void V0(qd2 qd2Var) {
    }

    private final void W2(qd2 qd2Var) {
    }

    private final void X2(qd2 qd2Var) {
    }

    private final void Y1(qd2 qd2Var) {
    }

    private final void b2(qd2 qd2Var) {
    }

    private final void f1(qd2 qd2Var) {
    }

    private final void g1(qd2 qd2Var) {
    }

    private final void g3(String str) {
    }

    private final void h3(String str) {
    }

    private final void k1(h97 h97Var) {
    }

    private final void m3(qd2 qd2Var) {
    }

    private final void n3(qd2 qd2Var) {
    }

    private final void q2(qd2 qd2Var) {
    }

    private final void q3(qd2 qd2Var) {
    }

    private final void r2(qd2 qd2Var) {
    }

    private final void r3(qd2 qd2Var) {
    }

    private final void s1(h97 h97Var) {
    }

    private final void s2(qd2 qd2Var) {
    }

    private final void s3(k97 k97Var) {
    }

    private final void t2(qd2 qd2Var) {
    }

    private final void t3(k97 k97Var) {
    }

    private final void u3(qd2 qd2Var) {
    }

    private final void v3(qd2 qd2Var) {
    }

    private final void w0(qd2 qd2Var) {
    }

    private final void y0(qd2 qd2Var) {
    }

    private final void y3(qd2 qd2Var) {
    }

    private final void z1(qd2 qd2Var) {
    }

    private final void z3(qd2 qd2Var) {
    }

    private final void A3(qd2 qd2Var, boolean z) {
    }

    private final void C3(qd2 qd2Var, boolean z) {
    }

    private final void E3(qd2 qd2Var, boolean z) {
    }

    private final void G3(qd2 qd2Var, boolean z) {
    }

    private final void I(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void K2(String str, String str2) {
    }

    private final void L2(String str, String str2) {
    }

    private final void N1(qd2 qd2Var, lr0 lr0Var) {
    }

    private final void O1(qd2 qd2Var, lr0 lr0Var) {
    }

    private final void Q(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void Q0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void T0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void W1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void X1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void i3(qd2 qd2Var, long j) {
    }

    private final void j3(qd2 qd2Var, long j) {
    }

    private final void m2(qd2 qd2Var, int i) {
    }

    private final void n2(qd2 qd2Var, int i) {
    }

    private final void o2(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void p2(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void w2(qd2 qd2Var, int i) {
    }

    private final void w3(qd2 qd2Var, ga8 ga8Var) {
    }

    private final void x2(qd2 qd2Var, int i) {
    }

    private final void x3(qd2 qd2Var, ga8 ga8Var) {
    }

    @Override // wt3
    public final void r(Looper looper, cn8 cn8Var) {
    }

    private final void A2(qd2 qd2Var, float f2, float f3) {
    }

    private final void B2(qd2 qd2Var, float f2, float f3) {
    }

    private final void B3(qd2 qd2Var, boolean z, boolean z2) {
    }

    private final void C(qd2 qd2Var, float f2, float f3) {
    }

    private final void D(qd2 qd2Var, float f2, float f3) {
    }

    private final void D3(qd2 qd2Var, boolean z, boolean z2) {
    }

    private final void F3(qd2 qd2Var, boolean z, boolean z2) {
    }

    private final void H3(qd2 qd2Var, boolean z, boolean z2) {
    }

    private final void M2(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void N2(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void U2(qd2 qd2Var, float f2, float f3) {
    }

    private final void V2(qd2 qd2Var, float f2, float f3) {
    }

    private final void a3(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void b1(qd2 qd2Var, TLObject tLObject, boolean z) {
    }

    private final void b3(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void d1(qd2 qd2Var, TLObject tLObject, boolean z) {
    }

    private final void e2(qd2 qd2Var, int i, int i2) {
    }

    private final void f2(qd2 qd2Var, int i, int i2) {
    }

    private final void o3(qd2 qd2Var, float f2, float f3) {
    }

    private final void p3(qd2 qd2Var, float f2, float f3) {
    }

    private final void C2(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void D2(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void c3(qd2 qd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void d3(qd2 qd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void e3(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void f3(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void u2(qd2 qd2Var, float f2, float f3, boolean z) {
    }

    private final void v2(qd2 qd2Var, float f2, float f3, boolean z) {
    }

    private final void E2(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void F2(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void G2(qd2 qd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void H2(qd2 qd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void k3(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void l3(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void Y0(qd2 qd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void Z0(qd2 qd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void I3(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void J3(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
