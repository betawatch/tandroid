// default package

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import android.util.Log;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gph implements dv2, cqa, p5e, g60, id9, of2, y16, ya9, wn0, ota, z50, v63 {
    public static gph I;
    public static gph b;
    public final /* synthetic */ byte a;
    public static final gph c = new gph(1);
    public static final gph d = new gph(2);
    public static final /* synthetic */ gph e = new gph(3);
    public static final /* synthetic */ gph f = new gph(4);
    public static final gph h = new gph(5);
    public static final gph n = new gph(6);
    public static final gph r = new gph(7);
    public static final /* synthetic */ gph s = new gph(8);
    public static final gph w = new gph(9);
    public static final gph x = new gph(10);
    public static final gph y = new gph(11);
    public static final gph H = new gph(12);

    public /* synthetic */ gph(byte b2) {
        this.a = b2;
    }

    public static synchronized void e() {
        synchronized (gph.class) {
            if (b == null) {
                b = new gph((byte) 0);
            }
        }
    }

    @Override // of2
    public final boolean A1(ao aoVar) {
        return false;
    }

    @Override // wn0
    public final int D1() {
        return 0;
    }

    @Override // wn0
    public final int F0() {
        return 352321535;
    }

    @Override // g60
    public final void G(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            g60.o.G(shortBuffer, i, shortBuffer2, i2, i3);
            return;
        }
        if (i > i2) {
            g60.m.G(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            no6.j("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override // wn0
    public final float I0() {
        return -1.0f;
    }

    @Override // of2
    public final boolean J() {
        return false;
    }

    @Override // wn0
    public final float J0() {
        return -1.0f;
    }

    @Override // of2
    public final yt8 J1() {
        return null;
    }

    @Override // of2
    public final boolean L() {
        return false;
    }

    @Override // of2
    public final boolean L1(long j) {
        return false;
    }

    @Override // of2
    public final boolean N0(vf2 vf2Var, i8c i8cVar) {
        return false;
    }

    @Override // of2
    public final int O() {
        return 0;
    }

    @Override // of2
    public final String O0(vf2 vf2Var) {
        return null;
    }

    @Override // of2
    public final int Q(vf2 vf2Var) {
        return 0;
    }

    @Override // of2
    public final boolean Q0(vf2 vf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // of2
    public final boolean S1(hh7 hh7Var) {
        return true;
    }

    @Override // of2
    public final ay1 T() {
        return null;
    }

    @Override // of2
    public final boolean W1(vf2 vf2Var, TLRPC.User user) {
        return false;
    }

    @Override // of2
    public final boolean Y1(vf2 vf2Var) {
        return false;
    }

    @Override // of2
    public final boolean Z() {
        return false;
    }

    @Override // ya9
    public final void a(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // of2
    public final CharacterStyle a0(vf2 vf2Var) {
        return null;
    }

    @Override // p5e
    public final Object apply(Object obj) {
        deh dehVar = (deh) obj;
        try {
            int i = dehVar.i();
            byte[] bArr = new byte[i];
            koh kohVar = new koh(i, bArr);
            xqh a = uqh.c.a(deh.class);
            qoh qohVar = kohVar.a;
            if (qohVar == null) {
                qohVar = new qoh(kohVar);
            }
            a.b(dehVar, qohVar);
            if (i - kohVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            mvd.h(cz6.n("Serializing ", dehVar.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    @Override // of2
    public final boolean b() {
        return false;
    }

    @Override // ota
    public final xsa b1(jgg jggVar, JSONObject jSONObject) {
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        x50 x50Var = jSONObject.has("session") ? new x50(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8)) : new x50(new JSONObject().optInt("max_custom_exception_events", 8));
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        return new xsa(jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : (optInt * 1000) + System.currentTimeMillis(), x50Var, new a30(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false)), optDouble, optDouble2, optInt2);
    }

    @Override // cqa
    public final Object c() {
        return new yw7(true);
    }

    @Override // of2
    public final boolean c0() {
        return false;
    }

    @Override // ya9
    public final void d() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // cqa
    public final void f(Object obj, mbe mbeVar) {
        b45 a;
        Map a2 = ((yw7) obj).a();
        a09 n2 = c09.n();
        for (Map.Entry entry : a2.entrySet()) {
            xz8 xz8Var = (xz8) entry.getKey();
            Object value = entry.getValue();
            String str = xz8Var.a;
            if (value instanceof Boolean) {
                f09 v = h09.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((h09) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                f09 v2 = h09.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((h09) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                f09 v3 = h09.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((h09) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                f09 v4 = h09.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((h09) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                f09 v5 = h09.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((h09) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                f09 v6 = h09.v();
                v6.c();
                ((h09) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                f09 v7 = h09.v();
                d09 o = e09.o();
                o.c();
                ((e09) o.b).l((Set) value);
                v7.c();
                ((h09) v7.b).D((e09) o.a());
                a = v7.a();
            } else {
                if (!(value instanceof byte[])) {
                    ujd.b("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                f09 v8 = h09.v();
                byte[] bArr = (byte[]) value;
                j81 h2 = j81.h(0, bArr.length, bArr);
                v8.c();
                ((h09) v8.b).x(h2);
                a = v8.a();
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((c09) n2.b).m().put(str, (h09) a);
        }
        c09 c09Var = (c09) n2.a();
        int a3 = c09Var.a(null);
        Logger logger = fp2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        fp2 fp2Var = new fp2(mbeVar, a3);
        c09Var.b(fp2Var);
        if (fp2Var.d > 0) {
            fp2Var.j();
        }
    }

    @Override // cqa
    public final Object g(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            c09 o = c09.o(fileInputStream);
            yw7 yw7Var = new yw7(false);
            yz8[] yz8VarArr = (yz8[]) Arrays.copyOf(new yz8[0], 0);
            yw7Var.b();
            if (yz8VarArr.length > 0) {
                yz8 yz8Var = yz8VarArr[0];
                throw null;
            }
            Map l = o.l();
            l.getClass();
            for (Map.Entry entry : l.entrySet()) {
                String str = (String) entry.getKey();
                h09 h09Var = (h09) entry.getValue();
                str.getClass();
                h09Var.getClass();
                int u = h09Var.u();
                switch (u == 0 ? -1 : zz8.a[g09.F(u)]) {
                    case -1:
                        throw new o23("Value case is null.", null);
                    case 0:
                    default:
                        throw new ju2();
                    case 1:
                        yw7Var.d(new xz8(str), Boolean.valueOf(h09Var.l()));
                        break;
                    case 2:
                        yw7Var.d(new xz8(str), Float.valueOf(h09Var.p()));
                        break;
                    case 3:
                        yw7Var.d(new xz8(str), Double.valueOf(h09Var.o()));
                        break;
                    case 4:
                        yw7Var.d(new xz8(str), Integer.valueOf(h09Var.q()));
                        break;
                    case 5:
                        yw7Var.d(new xz8(str), Long.valueOf(h09Var.r()));
                        break;
                    case 6:
                        xz8 xz8Var = new xz8(str);
                        String s2 = h09Var.s();
                        s2.getClass();
                        yw7Var.d(xz8Var, s2);
                        break;
                    case 7:
                        xz8 xz8Var2 = new xz8(str);
                        a46 n2 = h09Var.t().n();
                        n2.getClass();
                        yw7Var.d(xz8Var2, aq2.n(n2));
                        break;
                    case 8:
                        xz8 xz8Var3 = new xz8(str);
                        j81 m = h09Var.m();
                        int size = m.size();
                        if (size == 0) {
                            bArr = b46.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m.k(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        yw7Var.d(xz8Var3, bArr);
                        break;
                    case 9:
                        throw new o23("Value not set.", null);
                }
            }
            return new yw7(new LinkedHashMap(yw7Var.a()), true);
        } catch (p46 e2) {
            throw new o23("Unable to parse preferences proto.", e2);
        }
    }

    @Override // of2
    public final boolean g1(vf2 vf2Var, i8c i8cVar, boolean z) {
        return false;
    }

    @Override // jd9
    public final Object get() {
        return kge.a;
    }

    @Override // z50
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        if (i2 != 1 && i2 != 2) {
            no6.j("Output must be 2 or 1 channels");
            return;
        }
        int min = Math.min(shortBuffer.remaining() / i, shortBuffer2.remaining() / i2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            short s3 = shortBuffer.get();
            shortBuffer.position(shortBuffer.position() + 4);
            if (i2 == 2) {
                shortBuffer2.put(s2);
                shortBuffer2.put(s3);
            } else if (i2 == 1) {
                shortBuffer2.put(jgg.l(s2, s3));
            }
        }
    }

    @Override // of2
    public final boolean h1() {
        return false;
    }

    @Override // of2
    public final boolean i() {
        return true;
    }

    @Override // of2
    public final /* synthetic */ boolean i1(hh7 hh7Var) {
        return wr1.a(hh7Var);
    }

    @Override // of2
    public final boolean i2(int i) {
        return false;
    }

    @Override // of2
    public final boolean j0(vf2 vf2Var, boolean z) {
        return false;
    }

    @Override // of2
    public final boolean j1(vf2 vf2Var, int i) {
        return false;
    }

    @Override // of2
    public final boolean j2(vf2 vf2Var, hh7 hh7Var) {
        return false;
    }

    @Override // z50
    public final int k(int i, int i2, int i3) {
        return (i / i2) * i3;
    }

    @Override // wn0
    public final int l() {
        return 1711276032;
    }

    @Override // wn0
    public final int l0() {
        return 872415231;
    }

    @Override // of2
    public final iod l2() {
        return null;
    }

    @Override // of2
    public final boolean n0(vf2 vf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // wn0
    public final float n1() {
        return 0.0f;
    }

    @Override // wn0
    public final int o1() {
        return 0;
    }

    @Override // of2
    public final boolean q0(vf2 vf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // of2
    public final boolean t0(vf2 vf2Var) {
        return false;
    }

    @Override // of2
    public final String u(long j) {
        return null;
    }

    @Override // of2
    public final int u0() {
        return 0;
    }

    @Override // of2
    public final void u1(vf2 vf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        f31.u(vf2Var.getContext(), str);
    }

    @Override // of2
    public final boolean w1() {
        return false;
    }

    @Override // dv2
    public final Object x(iq2 iq2Var) {
        switch (this.a) {
            case 1:
                Object g = iq2Var.g(new zg9(kbe.class, Executor.class));
                g.getClass();
                return new jc4((Executor) g);
            case 2:
            default:
                return new sxf((s3g) iq2Var.a(s3g.class), (kc4) iq2Var.a(kc4.class));
            case 3:
                return new t3g((nt7) iq2Var.a(nt7.class));
        }
    }

    @Override // of2
    public final boolean x0(long j) {
        return false;
    }

    @Override // y16
    public final x16 y(si4 si4Var) {
        return new z16(si4Var);
    }

    @Override // wn0
    public final int y0() {
        return 0;
    }

    @Override // of2
    public final void R0() {
    }

    @Override // of2
    public final void d2() {
    }

    @Override // of2
    public final void j() {
    }

    @Override // of2
    public final void k2() {
    }

    @Override // of2
    public final void p0() {
    }

    @Override // of2
    public final void r() {
    }

    @Override // of2
    public final void z1() {
    }

    @Override // of2
    public final void B(vf2 vf2Var) {
    }

    @Override // of2
    public final void C0(vf2 vf2Var) {
    }

    @Override // of2
    public final void F(vf2 vf2Var) {
    }

    @Override // of2
    public final void G1(vf2 vf2Var) {
    }

    @Override // of2
    public final void I1(vf2 vf2Var) {
    }

    @Override // of2
    public final void K0(vf2 vf2Var) {
    }

    @Override // of2
    public final void P(vf2 vf2Var) {
    }

    @Override // of2
    public final void P0(vf2 vf2Var) {
    }

    @Override // of2
    public final void P1(vf2 vf2Var) {
    }

    @Override // of2
    public final void R(vf2 vf2Var) {
    }

    @Override // of2
    public final void S0(vf2 vf2Var) {
    }

    @Override // of2
    public final void U(hh7 hh7Var) {
    }

    @Override // of2
    public final void V0(vf2 vf2Var) {
    }

    @Override // of2
    public final void Y(int i) {
    }

    @Override // of2
    public final void Y0(vf2 vf2Var) {
    }

    @Override // of2
    public final void d0(hh7 hh7Var) {
    }

    @Override // of2
    public final void e0(String str) {
    }

    @Override // of2
    public final void e2(vf2 vf2Var) {
    }

    @Override // of2
    public final void f1(vf2 vf2Var) {
    }

    @Override // of2
    public final void h0(vf2 vf2Var) {
    }

    @Override // of2
    public final void l1(eh7 eh7Var) {
    }

    @Override // of2
    public final void m2(vf2 vf2Var) {
    }

    @Override // of2
    public final void n(vf2 vf2Var) {
    }

    @Override // of2
    public final void v1(vf2 vf2Var) {
    }

    @Override // of2
    public final void A0(vf2 vf2Var, boolean z) {
    }

    @Override // of2
    public final void H0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // of2
    public final void K1(String str, String str2) {
    }

    @Override // of2
    public final void N1(vf2 vf2Var, hj8 hj8Var) {
    }

    @Override // of2
    public final void V(vf2 vf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // of2
    public final void V1(vf2 vf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // of2
    public final void f0(vf2 vf2Var, int i) {
    }

    @Override // of2
    public final void k0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // of2
    public final void k1(vf2 vf2Var, boolean z) {
    }

    @Override // of2
    public final void q1(vf2 vf2Var, int i) {
    }

    @Override // of2
    public final void s0(vf2 vf2Var, long j) {
    }

    @Override // of2
    public final void x1(vf2 vf2Var, ct0 ct0Var) {
    }

    @Override // of2
    public final void E(vf2 vf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // of2
    public final void E1(vf2 vf2Var, TLObject tLObject, boolean z) {
    }

    @Override // of2
    public final void K(vf2 vf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // of2
    public final void L0(vf2 vf2Var, float f2, float f3) {
    }

    @Override // of2
    public final void c2(vf2 vf2Var, float f2, float f3) {
    }

    @Override // of2
    public final void e1(vf2 vf2Var, float f2, float f3) {
    }

    @Override // of2
    public final void h2(vf2 vf2Var, boolean z, boolean z2) {
    }

    @Override // of2
    public final void m0(vf2 vf2Var, int i, int i2) {
    }

    @Override // of2
    public final void r1(vf2 vf2Var, boolean z, boolean z2) {
    }

    @Override // of2
    public final void w(vf2 vf2Var, float f2, float f3) {
    }

    @Override // of2
    public final void A(vf2 vf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // of2
    public final void W(vf2 vf2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // of2
    public final void o0(vf2 vf2Var, float f2, float f3, boolean z) {
    }

    @Override // of2
    public final void q(vf2 vf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // of2
    public final void H(vf2 vf2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // of2
    public final void T0(vf2 vf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // of2
    public final void a1(vf2 vf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // of2
    public final void U1(vf2 vf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // of2
    public final void t1(hh7 hh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
