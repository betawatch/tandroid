// default package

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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class gxf implements ct2, rja, xfc, v61, q88, drb, qu3, wsc, zhd, im0, c2b, rd2, zg8 {
    public static gxf b;
    public static final gxf c = new gxf(1);
    public static final gxf d = new gxf(2);
    public static final /* synthetic */ gxf e = new gxf(4);
    public static final gxf f = new gxf(5);
    public static final gxf h = new gxf(6);
    public static final gxf n = new gxf(7);
    public static final gxf r = new gxf(8);
    public static final /* synthetic */ gxf s = new gxf(9);
    public static final gxf w = new gxf(10);
    public static final gxf x = new gxf(11);
    public static final /* synthetic */ gxf y = new gxf(12);
    public final /* synthetic */ byte a;

    public /* synthetic */ gxf(byte b2) {
        this.a = b2;
    }

    public static al0 A(byte[][] bArr, int i) {
        int i2 = i << 1;
        al0 al0Var = new al0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = al0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (al0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    al0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return al0Var;
    }

    public static byte[][] M3(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static void P3(String str) {
        if (str == null || str.length() == 0) {
            throw new f60("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
        }
        if (str.startsWith("sk_")) {
            throw new f60("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
    }

    public static void S3(v6e v6eVar, df6 df6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        synchronized (v6eVar.G) {
            i5e i5eVar = (i5e) v6eVar.G.remove(df6Var);
            if (i5eVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            vb4 vb4Var = null;
            i5eVar.b.j().b = null;
            if (z) {
                a6f a6fVar = v6eVar.B;
                vb4[] vb4VarArr = a6fVar == null ? null : a6fVar.b;
                if (vb4VarArr != null) {
                    int length = vb4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        vb4 vb4Var2 = vb4VarArr[i];
                        if ("location_updates_with_callback".equals(vb4Var2.a)) {
                            vb4Var = vb4Var2;
                            break;
                        }
                        i++;
                    }
                    if (vb4Var != null && vb4Var.b() >= 1) {
                        cmf cmfVar = (cmf) v6eVar.k();
                        h3e h3eVar = new h3e(Boolean.TRUE, taskCompletionSource);
                        Parcel R = cmfVar.R();
                        int i2 = wzd.a;
                        R.writeInt(1);
                        int r2 = vcf.r(R, 20293);
                        vcf.q(R, 1, 4);
                        R.writeInt(2);
                        vcf.f(R, 3, i5eVar);
                        vcf.s(R, r2);
                        wzd.c(R, h3eVar);
                        cmfVar.V(R, 89);
                    }
                }
                cmf cmfVar2 = (cmf) v6eVar.k();
                t3e t3eVar = new t3e(taskCompletionSource);
                int i3 = i5e.c;
                IInterface queryLocalInterface = i5eVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                IInterface nqfVar = queryLocalInterface instanceof duf ? (duf) queryLocalInterface : new nqf(i5eVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                IInterface queryLocalInterface2 = t3eVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                IInterface y0fVar = queryLocalInterface2 instanceof jbf ? (jbf) queryLocalInterface2 : new y0f(t3eVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                Parcel R2 = cmfVar2.R();
                int i4 = wzd.a;
                R2.writeInt(1);
                int r3 = vcf.r(R2, 20293);
                vcf.q(R2, 1, 4);
                R2.writeInt(2);
                vcf.f(R2, 5, nqfVar.asBinder());
                vcf.f(R2, 6, y0fVar.asBinder());
                vcf.s(R2, r3);
                cmfVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override // rd2
    public final boolean A0(yd2 yd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void A1(yd2 yd2Var, int i) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void B(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final int B0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // rd2
    public final void B1(yd2 yd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void C(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void C1(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // wsc
    public final void D(boolean z, float[] fArr) {
        x50 x50Var = p0c.X4;
        if (x50Var == null) {
            x50Var = new x50();
            p0c.X4 = x50Var;
        }
        x50Var.d(z, fArr);
    }

    @Override // rd2
    public final void D1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        s11.u(yd2Var.getContext(), str);
    }

    @Override // rd2
    public final boolean E(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void E1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean F1() {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void G(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean G0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void G1(yd2 yd2Var, pr0 pr0Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void H(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // im0
    public final int H0() {
        return 0;
    }

    @Override // rd2
    public final void J0(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void J1() {
        byte b2 = this.a;
    }

    @Override // ct2
    public final Object K(ko2 ko2Var) {
        switch (this.a) {
            case 1:
                Object j = ko2Var.j(new kb9(jlc.class, Executor.class));
                j.getClass();
                return new l84((Executor) j);
            case 4:
                return new iq7(ko2Var.F(hq7.class));
            default:
                return new hq7(ko2Var.d(o6e.class));
        }
    }

    @Override // rd2
    public final boolean K1(bn bnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void L(yd2 yd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void L0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean N() {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void O(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean P() {
        byte b2 = this.a;
        return false;
    }

    @Override // im0
    public final int P0() {
        return 0;
    }

    @Override // im0
    public final int P1() {
        return 0;
    }

    @Override // rd2
    public final boolean Q0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void Q1(yd2 yd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void R0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // im0
    public final float S0() {
        return -1.0f;
    }

    @Override // rd2
    public final void S1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // im0
    public final float T0() {
        return -1.0f;
    }

    @Override // rd2
    public final int U() {
        byte b2 = this.a;
        return 0;
    }

    @Override // rd2
    public final void U0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void U1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void V(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void V0(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final qo8 V1() {
        byte b2 = this.a;
        return null;
    }

    @Override // rd2
    public final int W(yd2 yd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // rd2
    public final void W1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void X(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final String X0(yd2 yd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // rd2
    public final boolean X1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final jw1 Y() {
        byte b2 = this.a;
        return null;
    }

    @Override // rd2
    public final void Y0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void Z(fc7 fc7Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean Z0(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void a0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void a1() {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void a2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // xfc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // rd2
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void b0(yd2 yd2Var, n68 n68Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void b1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // qu3
    public final ku3 c(nu3 nu3Var, is4 is4Var) {
        if (is4Var.x == null) {
            return null;
        }
        return new q74(new ju3(6001, new inc()));
    }

    @Override // rd2
    public final void c0(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void c1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // rja
    public final Object d() {
        return new ir7(true);
    }

    @Override // rd2
    public final void d0(int i) {
        byte b2 = this.a;
    }

    @Override // qu3
    public final pu3 e(nu3 nu3Var, is4 is4Var) {
        return pu3.t;
    }

    @Override // rd2
    public final boolean e0() {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void e1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean e2(fc7 fc7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // v61
    public final byte[] f(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // rd2
    public final CharacterStyle f0(yd2 yd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // rd2
    public final void f2(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // drb
    public final boolean g(is4 is4Var) {
        String str = is4Var.t;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // rd2
    public final void g1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void g2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // rja
    public final void h(Object obj, llc llcVar) {
        gz4 a;
        Map a2 = ((ir7) obj).a();
        pu8 n2 = ru8.n();
        for (Map.Entry entry : a2.entrySet()) {
            mu8 mu8Var = (mu8) entry.getKey();
            Object value = entry.getValue();
            String str = mu8Var.a;
            if (value instanceof Boolean) {
                uu8 v = wu8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((wu8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                uu8 v2 = wu8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((wu8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                uu8 v3 = wu8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((wu8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                uu8 v4 = wu8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((wu8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                uu8 v5 = wu8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((wu8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                uu8 v6 = wu8.v();
                v6.c();
                ((wu8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                uu8 v7 = wu8.v();
                su8 o = tu8.o();
                o.c();
                ((tu8) o.b).l((Set) value);
                v7.c();
                ((wu8) v7.b).D((tu8) o.a());
                a = v7.a();
            } else {
                if (!(value instanceof byte[])) {
                    cub.b("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                uu8 v8 = wu8.v();
                byte[] bArr = (byte[]) value;
                w61 j = w61.j(0, bArr.length, bArr);
                v8.c();
                ((wu8) v8.b).x(j);
                a = v8.a();
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((ru8) n2.b).m().put(str, (wu8) a);
        }
        ru8 ru8Var = (ru8) n2.a();
        int a3 = ru8Var.a(null);
        Logger logger = hn2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        hn2 hn2Var = new hn2(llcVar, a3);
        ru8Var.b(hn2Var);
        if (hn2Var.d > 0) {
            hn2Var.j();
        }
    }

    @Override // rd2
    public final boolean h0() {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final boolean h2(yd2 yd2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override // rd2
    public final void i0(fc7 fc7Var) {
        byte b2 = this.a;
    }

    @Override // im0
    public final int j() {
        return 0;
    }

    @Override // rd2
    public final void j1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean j2(yd2 yd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void k() {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void k0(String str) {
        byte b2 = this.a;
    }

    @Override // c2b
    public final StackTraceElement[] l(StackTraceElement[] stackTraceElementArr) {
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

    @Override // rd2
    public final void l0(yd2 yd2Var, int i) {
        byte b2 = this.a;
    }

    @Override // rja
    public final Object m(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            ru8 o = ru8.o(fileInputStream);
            ir7 ir7Var = new ir7(false);
            nu8[] nu8VarArr = (nu8[]) Arrays.copyOf(new nu8[0], 0);
            ir7Var.b();
            if (nu8VarArr.length > 0) {
                nu8 nu8Var = nu8VarArr[0];
                throw null;
            }
            Map l = o.l();
            l.getClass();
            for (Map.Entry entry : l.entrySet()) {
                String str = (String) entry.getKey();
                wu8 wu8Var = (wu8) entry.getValue();
                str.getClass();
                wu8Var.getClass();
                int u = wu8Var.u();
                switch (u == 0 ? -1 : ou8.a[vu8.F(u)]) {
                    case -1:
                        throw new n03("Value case is null.", null);
                    case 0:
                    default:
                        throw new is2();
                    case 1:
                        ir7Var.d(new mu8(str), Boolean.valueOf(wu8Var.l()));
                        break;
                    case 2:
                        ir7Var.d(new mu8(str), Float.valueOf(wu8Var.p()));
                        break;
                    case 3:
                        ir7Var.d(new mu8(str), Double.valueOf(wu8Var.o()));
                        break;
                    case 4:
                        ir7Var.d(new mu8(str), Integer.valueOf(wu8Var.q()));
                        break;
                    case 5:
                        ir7Var.d(new mu8(str), Long.valueOf(wu8Var.r()));
                        break;
                    case 6:
                        mu8 mu8Var = new mu8(str);
                        String s2 = wu8Var.s();
                        s2.getClass();
                        ir7Var.d(mu8Var, s2);
                        break;
                    case 7:
                        mu8 mu8Var2 = new mu8(str);
                        ly5 n2 = wu8Var.t().n();
                        n2.getClass();
                        ir7Var.d(mu8Var2, co2.m(n2));
                        break;
                    case 8:
                        mu8 mu8Var3 = new mu8(str);
                        w61 m = wu8Var.m();
                        int size = m.size();
                        if (size == 0) {
                            bArr = my5.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m.k(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        ir7Var.d(mu8Var3, bArr);
                        break;
                    case 9:
                        throw new n03("Value not set.", null);
                }
            }
            return new ir7(new LinkedHashMap(ir7Var.a()), true);
        } catch (zy5 e2) {
            throw new n03("Unable to parse preferences proto.", e2);
        }
    }

    @Override // drb
    public final frb n(is4 is4Var) {
        String str = is4Var.t;
        List list = is4Var.w;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new gt2(list);
                case "application/pgs":
                    return new xcd((byte) 12);
                case "application/x-mp4-vtt":
                    return new pr4();
                case "text/vtt":
                    return new zob((byte) 7);
                case "application/x-quicktime-tx3g":
                    return new mkc(list);
                case "text/x-ssa":
                    return new o1b(list);
                case "application/vobsub":
                    return new c1d(list);
                case "application/x-subrip":
                    return new sqb();
                case "application/ttml+xml":
                    return new pjc();
            }
        }
        vi6.i(o40.j("Unsupported MIME type: ", str));
        return null;
    }

    @Override // rd2
    public final void n0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void o(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void o1(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0547  */
    @Override // zhd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final al0 p(String str, kg0 kg0Var, EnumMap enumMap) {
        int i;
        h64 h64Var;
        aw3 aw3Var;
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
            vi6.h(kg0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        h64 h64Var2 = h64.d;
        boolean parseBoolean = enumMap.containsKey(h64Var2) ? Boolean.parseBoolean(enumMap.get(h64Var2).toString()) : false;
        h64 h64Var3 = h64.e;
        if (enumMap.containsKey(h64Var3)) {
            String obj = enumMap.get(h64Var3).toString();
            if (obj == null) {
                hed.e("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    vi6.i("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                h64Var = h64.f;
                if (enumMap.containsKey(h64Var)) {
                    enumMap.get(h64Var).getClass();
                    xhc.e();
                    return null;
                }
                h64 h64Var4 = h64.c;
                int parseInt = enumMap.containsKey(h64Var4) ? Integer.parseInt(enumMap.get(h64Var4).toString()) : 30;
                h64 h64Var5 = h64.a;
                int parseInt2 = enumMap.containsKey(h64Var5) ? Integer.parseInt(enumMap.get(h64Var5).toString()) : 2;
                h64 h64Var6 = h64.b;
                Charset forName = enumMap.containsKey(h64Var6) ? Charset.forName(enumMap.get(h64Var6).toString()) : null;
                h64 h64Var7 = h64.h;
                boolean z5 = enumMap.containsKey(h64Var7) && Boolean.parseBoolean(enumMap.get(h64Var7).toString());
                if (parseInt2 < 0 || parseInt2 > 8) {
                    vi6.i("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i8 = 1 << (parseInt2 + 1);
                byte[] bArr = q48.a;
                if (str.isEmpty()) {
                    throw new e50("Empty message not allowed");
                }
                if (2 == i) {
                    q48.a(xw7.K1, str, "Consider specifying Compaction.AUTO instead of Compaction.TEXT");
                }
                if (forName == null && !z5) {
                    q48.a(xw7.d4, str, "Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                }
                StringBuilder sb = new StringBuilder(str.length());
                if (z5) {
                    aw3Var = new en4(str, forName);
                } else {
                    o36 o36Var = new o36((byte) 1);
                    o36Var.b = str;
                    Charset charset = q48.e;
                    if (forName == null) {
                        forName = charset;
                        aw3Var = o36Var;
                    } else {
                        aw3Var = o36Var;
                        if (!charset.equals(forName)) {
                            sl1 a = sl1.a(forName);
                            aw3Var = o36Var;
                            if (a != null) {
                                q48.f(a.a[0], sb);
                                aw3Var = o36Var;
                            }
                        }
                    }
                }
                int length = aw3Var.length();
                int F = vu8.F(i);
                if (F == 1) {
                    z = parseBoolean;
                    q48.e(0, length, 0, aw3Var, sb);
                } else if (F == 2) {
                    z = parseBoolean;
                    if (z5) {
                        q48.c(0, aw3Var.length(), 0, aw3Var, sb);
                    } else {
                        byte[] bytes = aw3Var.toString().getBytes(forName);
                        q48.b(bytes.length, 1, sb, bytes);
                    }
                } else if (F != 3) {
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    loop0: while (i9 < length) {
                        while (i9 < length) {
                            if (aw3Var.s(i9)) {
                                q48.f(aw3Var.f(i9), sb);
                                i9++;
                            } else {
                                int length2 = aw3Var.length();
                                char c4 = '0';
                                if (i9 < length2) {
                                    int i12 = i9;
                                    int i13 = 0;
                                    while (i12 < length2 && !aw3Var.s(i12)) {
                                        char charAt3 = aw3Var.charAt(i12);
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
                                    q48.d(aw3Var, i9, i4, sb);
                                    i9 += i4;
                                    z3 = parseBoolean;
                                    z4 = z5;
                                    i10 = 2;
                                    i11 = 0;
                                } else {
                                    int length3 = aw3Var.length();
                                    int i15 = i9;
                                    while (true) {
                                        z3 = parseBoolean;
                                        if (i15 >= length3) {
                                            z4 = z5;
                                            break;
                                        }
                                        int i16 = 0;
                                        while (i16 < i14 && i15 < length3 && !aw3Var.s(i15)) {
                                            char charAt4 = aw3Var.charAt(i15);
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
                                            if (aw3Var.s(i15) || ((charAt2 = aw3Var.charAt(i15)) != '\t' && charAt2 != '\n' && charAt2 != '\r' && (charAt2 < ' ' || charAt2 > '~'))) {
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
                                        int e2 = q48.e(i9, i5, i6, aw3Var, sb);
                                        i9 += i5;
                                        i11 = e2;
                                    } else {
                                        Charset charset2 = z4 ? null : forName;
                                        CharsetEncoder newEncoder = charset2 == null ? null : charset2.newEncoder();
                                        int length4 = aw3Var.length();
                                        int i17 = i9;
                                        while (i17 < length4) {
                                            int i18 = i17;
                                            int i19 = 0;
                                            while (i19 < 13 && !aw3Var.s(i18) && (charAt = aw3Var.charAt(i18)) >= '0' && charAt <= '9' && (i18 = i17 + (i19 = i19 + 1)) < length4) {
                                            }
                                            if (i19 >= 13) {
                                                break;
                                            }
                                            if (newEncoder != null && !newEncoder.canEncode(aw3Var.charAt(i17))) {
                                                char charAt5 = aw3Var.charAt(i17);
                                                throw new e50("Non-encodable character detected: " + charAt5 + " (Unicode: " + ((int) charAt5) + ')');
                                            }
                                            i17++;
                                        }
                                        int i20 = i17 - i9;
                                        if (i20 == 0) {
                                            i20 = 1;
                                        }
                                        byte[] bytes2 = z4 ? null : aw3Var.subSequence(i9, i9 + i20).toString().getBytes(forName);
                                        if (bytes2 != null ? bytes2.length == 1 : i20 == 1) {
                                            if (i10 == 0) {
                                                if (z4) {
                                                    q48.c(i9, 1, 0, aw3Var, sb);
                                                } else {
                                                    q48.b(1, 0, sb, bytes2);
                                                }
                                                i9 += i20;
                                            }
                                        }
                                        if (z4) {
                                            q48.c(i9, i9 + i20, i10, aw3Var, sb);
                                        } else {
                                            q48.b(bytes2.length, i10, sb, bytes2);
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
                    q48.d(aw3Var, 0, length, sb);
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
                            vi6.i("Error correction level must be between 0 and 8!");
                            return null;
                        }
                        char[] cArr = new char[i8];
                        int length6 = sb4.length();
                        for (int i34 = 0; i34 < length6; i34++) {
                            int i35 = i8 - 1;
                            int charAt6 = (sb4.charAt(i34) + cArr[i35]) % 929;
                            while (true) {
                                iArr = cvd.a;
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
                            yud.a(130728, 17, lg0Var.b());
                            if (i40 == 0) {
                                int i41 = (i39 / 3) * 30;
                                i2 = vu8.h(i30, 1, 3, i41);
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
                            int[][] iArr3 = yud.a;
                            yud.a(iArr3[i40][i2], 17, lg0Var.b());
                            for (int i47 = 0; i47 < i29; i47++) {
                                yud.a(iArr3[i40][concat.charAt(i38)], 17, lg0Var.b());
                                i38++;
                            }
                            if (z) {
                                yud.a(260649, 1, lg0Var.b());
                            } else {
                                yud.a(iArr3[i40][i3], 17, lg0Var.b());
                                yud.a(260649, 18, lg0Var.b());
                            }
                        }
                        byte[][] d2 = lg0Var.d(1, 4);
                        if (d2[0].length < d2.length) {
                            d2 = M3(d2);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int min = Math.min(0 / d2[0].length, 0 / d2.length);
                        if (min <= 1) {
                            return A(d2, parseInt);
                        }
                        byte[][] d3 = lg0Var.d(min, min << 2);
                        if (z2) {
                            d3 = M3(d3);
                        }
                        return A(d3, parseInt);
                    }
                }
                c2 = 0;
                c3 = 1;
                if (iArr2 != null) {
                }
            }
            i = 0;
            h64Var = h64.f;
            if (enumMap.containsKey(h64Var)) {
            }
        }
        i = 1;
        h64Var = h64.f;
        if (enumMap.containsKey(h64Var)) {
        }
    }

    @Override // rd2
    public final boolean p0(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void p1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void p2(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void q0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean q1() {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void q2() {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void r(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // im0
    public final int r0() {
        return 0;
    }

    @Override // rd2
    public final /* synthetic */ boolean r1(fc7 fc7Var) {
        byte b2 = this.a;
        return xr1.a(fc7Var);
    }

    @Override // rd2
    public final void r2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // q88
    public final Object s(Uri uri, ba3 ba3Var) {
        return Long.valueOf(spc.W(new BufferedReader(new InputStreamReader(ba3Var)).readLine()));
    }

    @Override // rd2
    public final void s0(yd2 yd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean s1(yd2 yd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void t() {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean t0(yd2 yd2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void t1(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void t2(yd2 yd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // wsc
    public final boolean u() {
        x50 x50Var = p0c.X4;
        if (x50Var == null) {
            x50Var = new x50();
            p0c.X4 = x50Var;
        }
        return x50Var.i != null;
    }

    @Override // rd2
    public final boolean u2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // qu3
    public final int v(is4 is4Var) {
        return is4Var.x != null ? 1 : 0;
    }

    @Override // rd2
    public final void v0(yd2 yd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void v1(cc7 cc7Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean v2(yd2 yd2Var, fc7 fc7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final String w(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // rd2
    public final void w0() {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void w2() {
        byte b2 = this.a;
    }

    @Override // zg8
    public final /* bridge */ /* synthetic */ Object x(cp9 cp9Var) {
        return null;
    }

    @Override // rd2
    public final boolean x0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // im0
    public final float x1() {
        return 0.0f;
    }

    @Override // rd2
    public final ryb x2() {
        byte b2 = this.a;
        return null;
    }

    @Override // drb
    public final int y(is4 is4Var) {
        String str = is4Var.t;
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
        vi6.i(o40.j("Unsupported MIME type: ", str));
        return 0;
    }

    @Override // im0
    public final int y1() {
        return 0;
    }

    @Override // rd2
    public final void y2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void z(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void z0(yd2 yd2Var, long j) {
        byte b2 = this.a;
    }

    private final void G3() {
    }

    private final void H3() {
    }

    private final void K3() {
    }

    private final void L3() {
    }

    private final void Q() {
    }

    private final void Q3() {
    }

    private final void R() {
    }

    private final void R3() {
    }

    private final void U2() {
    }

    private final void V2() {
    }

    private final void l2() {
    }

    private final void m0() {
    }

    private final void m2() {
    }

    private final void o0() {
    }

    @Override // qu3
    public final void a() {
    }

    @Override // qu3
    public final void release() {
    }

    private final void E0(yd2 yd2Var) {
    }

    private final void E2(yd2 yd2Var) {
    }

    private final void F0(yd2 yd2Var) {
    }

    private final void F2(yd2 yd2Var) {
    }

    private final void H1(yd2 yd2Var) {
    }

    private final void I3(int i) {
    }

    private final void J3(int i) {
    }

    private final void K2(yd2 yd2Var) {
    }

    private final void L2(yd2 yd2Var) {
    }

    private final void M2(yd2 yd2Var) {
    }

    private final void N2(yd2 yd2Var) {
    }

    private final void N3(fc7 fc7Var) {
    }

    private final void O0(yd2 yd2Var) {
    }

    private final void O2(yd2 yd2Var) {
    }

    private final void O3(fc7 fc7Var) {
    }

    private final void P2(yd2 yd2Var) {
    }

    private final void S(yd2 yd2Var) {
    }

    private final void S2(yd2 yd2Var) {
    }

    private final void T(yd2 yd2Var) {
    }

    private final void T1(yd2 yd2Var) {
    }

    private final void T2(yd2 yd2Var) {
    }

    private final void W0(yd2 yd2Var) {
    }

    private final void Y1(yd2 yd2Var) {
    }

    private final void Z1(yd2 yd2Var) {
    }

    private final void b2(yd2 yd2Var) {
    }

    private final void c3(String str) {
    }

    private final void d1(cc7 cc7Var) {
    }

    private final void d3(String str) {
    }

    private final void f1(cc7 cc7Var) {
    }

    private final void g0(yd2 yd2Var) {
    }

    private final void h1(yd2 yd2Var) {
    }

    private final void i1(yd2 yd2Var) {
    }

    private final void i3(yd2 yd2Var) {
    }

    private final void j0(yd2 yd2Var) {
    }

    private final void j3(yd2 yd2Var) {
    }

    private final void m1(yd2 yd2Var) {
    }

    private final void m3(yd2 yd2Var) {
    }

    private final void n1(yd2 yd2Var) {
    }

    private final void n3(yd2 yd2Var) {
    }

    private final void o3(fc7 fc7Var) {
    }

    private final void p3(fc7 fc7Var) {
    }

    private final void q3(yd2 yd2Var) {
    }

    private final void r3(yd2 yd2Var) {
    }

    private final void u0(yd2 yd2Var) {
    }

    private final void u3(yd2 yd2Var) {
    }

    private final void v3(yd2 yd2Var) {
    }

    private final void y0(yd2 yd2Var) {
    }

    private final void z1(yd2 yd2Var) {
    }

    private final void A3(yd2 yd2Var, boolean z) {
    }

    private final void C0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void C3(yd2 yd2Var, boolean z) {
    }

    private final void D0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void G2(String str, String str2) {
    }

    private final void H2(String str, String str2) {
    }

    private final void J(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void M(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void M1(yd2 yd2Var, int i) {
    }

    private final void N1(yd2 yd2Var, int i) {
    }

    private final void O1(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void R1(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void e3(yd2 yd2Var, long j) {
    }

    private final void f3(yd2 yd2Var, long j) {
    }

    private final void i2(yd2 yd2Var, int i) {
    }

    private final void k1(yd2 yd2Var, pr0 pr0Var) {
    }

    private final void k2(yd2 yd2Var, int i) {
    }

    private final void l1(yd2 yd2Var, pr0 pr0Var) {
    }

    private final void s3(yd2 yd2Var, n68 n68Var) {
    }

    private final void t3(yd2 yd2Var, n68 n68Var) {
    }

    private final void u1(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void w1(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void w3(yd2 yd2Var, boolean z) {
    }

    private final void y3(yd2 yd2Var, boolean z) {
    }

    @Override // qu3
    public final void q(Looper looper, vq8 vq8Var) {
    }

    private final void B3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void D3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void F(yd2 yd2Var, float f2, float f3) {
    }

    private final void I(yd2 yd2Var, float f2, float f3) {
    }

    private final void I1(yd2 yd2Var, int i, int i2) {
    }

    private final void I2(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void J2(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void L1(yd2 yd2Var, int i, int i2) {
    }

    private final void M0(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    private final void N0(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    private final void Q2(yd2 yd2Var, float f2, float f3) {
    }

    private final void R2(yd2 yd2Var, float f2, float f3) {
    }

    private final void W2(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void X2(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void k3(yd2 yd2Var, float f2, float f3) {
    }

    private final void l3(yd2 yd2Var, float f2, float f3) {
    }

    private final void n2(yd2 yd2Var, float f2, float f3) {
    }

    private final void o2(yd2 yd2Var, float f2, float f3) {
    }

    private final void x3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void z3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void Y2(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void Z2(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void a3(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void b3(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void c2(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    private final void d2(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    private final void s2(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void z2(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void A2(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void B2(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void C2(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void D2(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void g3(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void h3(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void I0(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void K0(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void E3(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void F3(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
