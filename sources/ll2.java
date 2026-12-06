// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import java.io.Serializable;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.xml.sax.Attributes;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ll2 implements nz2, s7d, os2, uce, qac, g40, e02, l40, t39, kd2, du5, n19, dm0, dja, f43 {
    public final /* synthetic */ byte a;
    public static final /* synthetic */ ll2 b = new ll2(1);
    public static final String[] c = new String[0];
    public static final ll2 d = new ll2(3);
    public static final /* synthetic */ ll2 e = new ll2(4);
    public static final /* synthetic */ ll2 f = new ll2(5);
    public static final ll2 h = new ll2(6);
    public static final ll2 n = new ll2(7);
    public static final ll2 r = new ll2(8);
    public static final ll2 s = new ll2(9);
    public static final ll2 w = new ll2(10);
    public static final ll2 x = new ll2(11);
    public static final ll2 y = new ll2(12);
    public static final /* synthetic */ ll2 E = new ll2(13);

    public ll2() {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static iz2 e2(Editable editable, int i) {
        iz2[] iz2VarArr = (iz2[]) editable.getSpans(0, editable.length(), iz2.class);
        if (iz2VarArr.length == 0) {
            return null;
        }
        for (int length = iz2VarArr.length; length > 0; length--) {
            int i2 = length - 1;
            if (editable.getSpanFlags(iz2VarArr[i2]) == 17) {
                iz2 iz2Var = iz2VarArr[i2];
                if (iz2Var.a == i) {
                    return iz2Var;
                }
            }
        }
        return null;
    }

    public static boolean f2(boolean z, String str, Editable editable, Attributes attributes) {
        byte b2;
        Object obj = null;
        boolean z2 = false;
        if (str.startsWith("animated-emoji")) {
            if (z) {
                String a = hz2.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new um(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), um.class);
                if (spans.length != 0) {
                    int length = spans.length;
                    while (true) {
                        if (length <= 0) {
                            break;
                        }
                        int i = length - 1;
                        if (editable.getSpanFlags(spans[i]) == 17) {
                            obj = spans[i];
                            break;
                        }
                        length--;
                    }
                }
                Object obj2 = (um) obj;
                if (obj2 != null) {
                    int spanStart = editable.getSpanStart(obj2);
                    editable.removeSpan(obj2);
                    if (spanStart != editable.length()) {
                        editable.setSpan(obj2, spanStart, editable.length(), 33);
                        return true;
                    }
                    return true;
                }
            }
            return false;
        }
        if (str.equals("spoiler")) {
            if (z) {
                editable.setSpan(new iz2(0), editable.length(), editable.length(), 17);
                return true;
            }
            Object e2 = e2(editable, 0);
            if (e2 != null) {
                int spanStart2 = editable.getSpanStart(e2);
                editable.removeSpan(e2);
                if (spanStart2 != editable.length()) {
                    editable.setSpan(e2, spanStart2, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        }
        if (str.equals("pre")) {
            if (z) {
                String a2 = hz2.a("language", attributes);
                if (a2 == null) {
                    a2 = hz2.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = hz2.a("lng", attributes);
                }
                editable.setSpan(new iz2(a2), editable.length(), editable.length(), 17);
                return true;
            }
            Object e22 = e2(editable, 1);
            if (e22 != null) {
                int spanStart3 = editable.getSpanStart(e22);
                editable.removeSpan(e22);
                if (spanStart3 != editable.length()) {
                    editable.setSpan(e22, spanStart3, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        }
        if (!str.equals("blockquote")) {
            if (str.equals("details")) {
                if (z) {
                    editable.setSpan(new iz2(3), editable.length(), editable.length(), 17);
                    return true;
                }
                Object e23 = e2(editable, 3);
                if (e23 != null) {
                    int spanStart4 = editable.getSpanStart(e23);
                    editable.removeSpan(e23);
                    if (spanStart4 != editable.length()) {
                        editable.setSpan(e23, spanStart4, editable.length(), 33);
                    }
                    return true;
                }
            }
            return false;
        }
        if (z) {
            String a3 = hz2.a("class", attributes);
            if (hz2.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                z2 = true;
            }
            editable.setSpan(new iz2(z2 ? 3 : 2), editable.length(), editable.length(), 17);
            return true;
        }
        iz2[] iz2VarArr = (iz2[]) editable.getSpans(0, editable.length(), iz2.class);
        for (int length2 = iz2VarArr.length - 1; length2 >= 0; length2--) {
            iz2 iz2Var = iz2VarArr[length2];
            if (editable.getSpanFlags(iz2Var) == 17 && ((b2 = iz2Var.a) == 2 || b2 == 3)) {
                obj = iz2Var;
                break;
            }
        }
        if (obj != null) {
            int spanStart5 = editable.getSpanStart(obj);
            editable.removeSpan(obj);
            if (spanStart5 != editable.length()) {
                editable.setSpan(obj, spanStart5, editable.length(), 33);
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // dja
    public final mia A0(lcf lcfVar, JSONObject jSONObject) {
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        j40 j40Var = jSONObject.has("session") ? new j40(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8)) : new j40(new JSONObject().optInt("max_custom_exception_events", 8));
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        return new mia(jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : (optInt * 1000) + System.currentTimeMillis(), j40Var, new n10(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false)), optDouble, optDouble2, optInt2);
    }

    @Override // kd2
    public final boolean C1(um umVar) {
        return false;
    }

    @Override // e02
    public final vv1 D() {
        return null;
    }

    @Override // dm0
    public final int D0() {
        return 352321535;
    }

    @Override // dm0
    public final int D1() {
        return 0;
    }

    @Override // kd2
    public final boolean E(qd2 qd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // dm0
    public final float E0() {
        return -1.0f;
    }

    @Override // kd2
    public final boolean F0(qd2 qd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // dm0
    public final float G0() {
        return -1.0f;
    }

    @Override // n19
    public final void I() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // e02
    public final int I0() {
        return 0;
    }

    @Override // kd2
    public final xk8 I1() {
        return null;
    }

    @Override // kd2
    public final boolean J() {
        return false;
    }

    @Override // e02
    public final TL_stories.StoryItem K0() {
        return null;
    }

    @Override // kd2
    public final boolean K1(long j) {
        return false;
    }

    @Override // kd2
    public final boolean L() {
        return false;
    }

    @Override // e02
    public final boolean L0(long j) {
        return false;
    }

    @Override // kd2
    public final int M() {
        return 0;
    }

    @Override // kd2
    public final String N0(qd2 qd2Var) {
        return null;
    }

    @Override // kd2
    public final int O(qd2 qd2Var) {
        return 0;
    }

    @Override // s7d
    public final String[] P0() {
        return c;
    }

    @Override // e02
    public final boolean Q0() {
        return false;
    }

    @Override // kd2
    public final boolean Q1(k97 k97Var) {
        return true;
    }

    @Override // kd2
    public final pw1 R() {
        return null;
    }

    @Override // kd2
    public final boolean R0(qd2 qd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // dm0
    public final int U() {
        return 872415231;
    }

    @Override // kd2
    public final boolean U1(qd2 qd2Var, TLRPC.User user) {
        return false;
    }

    @Override // e02
    public final boolean V0() {
        return false;
    }

    @Override // kd2
    public final boolean V1(qd2 qd2Var) {
        return false;
    }

    @Override // du5
    public final cu5 X1(et4 et4Var) {
        return new eu5(et4Var);
    }

    @Override // kd2
    public final boolean Y() {
        return false;
    }

    @Override // kd2
    public final CharacterStyle Z(qd2 qd2Var) {
        return null;
    }

    @Override // dm0
    public final int a2() {
        return 1711276032;
    }

    @Override // qac
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // kd2
    public final boolean b() {
        return false;
    }

    @Override // kd2
    public final boolean b0() {
        return false;
    }

    @Override // s7d
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // os2
    public final Object d0(vn2 vn2Var) {
        return new kud((o6e) vn2Var.b(o6e.class), (v74) vn2Var.b(v74.class));
    }

    @Override // e02
    public final boolean e() {
        return false;
    }

    @Override // e02
    public final boolean e0() {
        return true;
    }

    @Override // kd2
    public final boolean f() {
        return true;
    }

    @Override // e02
    public final boolean g1() {
        return false;
    }

    @Override // u39
    public final Object get() {
        return skc.a;
    }

    @Override // s7d
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // n19
    public final void h(int i, Serializable serializable) {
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

    @Override // kd2
    public final boolean h2(int i) {
        return false;
    }

    @Override // e02
    public final int i() {
        return 0;
    }

    @Override // kd2
    public final boolean i2(qd2 qd2Var, k97 k97Var) {
        return false;
    }

    @Override // e02
    public final TLRPC.Peer j() {
        return null;
    }

    @Override // kd2
    public final boolean j0(qd2 qd2Var, boolean z) {
        return false;
    }

    @Override // kd2
    public final utb k2() {
        return null;
    }

    @Override // kd2
    public final boolean l1() {
        return false;
    }

    @Override // kd2
    public final /* synthetic */ boolean m1(k97 k97Var) {
        return iq1.a(k97Var);
    }

    @Override // kd2
    public final boolean n0(qd2 qd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // kd2
    public final boolean n1(qd2 qd2Var, int i) {
        return false;
    }

    @Override // dm0
    public final float q1() {
        return 0.0f;
    }

    @Override // kd2
    public final boolean r0(qd2 qd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // dm0
    public final int r1() {
        return 0;
    }

    @Override // dm0
    public final int s0() {
        return 0;
    }

    @Override // kd2
    public final String t(long j) {
        return null;
    }

    @Override // kd2
    public final boolean v0(qd2 qd2Var) {
        return false;
    }

    @Override // e02
    public final TLRPC.TL_channels_sendAsPeers w() {
        return null;
    }

    @Override // l40
    public final void w0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        switch (this.a) {
            case 17:
                (i == 6 ? l40.l : i > i2 ? l40.i : i < i2 ? l40.j : l40.k).w0(shortBuffer, i, shortBuffer2, i2);
                break;
            default:
                if (i2 != 1 && i2 != 2) {
                    eg6.i("Output must be 2 or 1 channels");
                    break;
                } else {
                    int min = Math.min(shortBuffer.remaining() / i, shortBuffer2.remaining() / i2);
                    for (int i3 = 0; i3 < min; i3++) {
                        short s2 = shortBuffer.get();
                        short s3 = shortBuffer.get();
                        shortBuffer.position(shortBuffer.position() + 4);
                        if (i2 == 2) {
                            shortBuffer2.put(s2);
                            shortBuffer2.put(s3);
                        } else if (i2 == 1) {
                            shortBuffer2.put(lff.w3(s2, s3));
                        }
                    }
                    break;
                }
        }
    }

    @Override // kd2
    public final void w1(qd2 qd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        q11.u(qd2Var.getContext(), str);
    }

    @Override // kd2
    public final boolean x0(long j) {
        return false;
    }

    @Override // kd2
    public final boolean y1() {
        return false;
    }

    @Override // l40
    public final int z1(int i, int i2, int i3) {
        switch (this.a) {
            case 17:
                return (i2 == 6 ? l40.l : i2 > i3 ? l40.i : i2 < i3 ? l40.j : l40.k).z1(i, i2, i3);
            default:
                return (i / i2) * i3;
        }
    }

    @Override // uce
    public final Object zza() {
        throw new IllegalStateException();
    }

    public /* synthetic */ ll2(byte b2) {
        this.a = b2;
    }

    @Override // kd2
    public final void B1() {
    }

    @Override // e02
    public final void C() {
    }

    @Override // e02
    public final void G1() {
    }

    @Override // e02
    public final void O1() {
    }

    @Override // e02
    public final void Q() {
    }

    @Override // kd2
    public final void S0() {
    }

    @Override // e02
    public final void U0() {
    }

    @Override // e02
    public final void W1() {
    }

    @Override // e02
    public final void Y0() {
    }

    @Override // e02
    public final void Y1() {
    }

    @Override // e02
    public final void Z0() {
    }

    @Override // e02
    public final void b1() {
    }

    @Override // e02
    public final void b2() {
    }

    @Override // e02
    public final void c() {
    }

    @Override // kd2
    public final void c2() {
    }

    @Override // e02
    public final void d() {
    }

    @Override // kd2
    public final void g() {
    }

    @Override // e02
    public final void h0() {
    }

    @Override // kd2
    public final void j2() {
    }

    @Override // e02
    public final void k1() {
    }

    @Override // e02
    public final void l() {
    }

    @Override // e02
    public final void o0() {
    }

    @Override // e02
    public final void p() {
    }

    @Override // kd2
    public final void q() {
    }

    @Override // kd2
    public final void q0() {
    }

    @Override // e02
    public final void s() {
    }

    @Override // e02
    public final void s1() {
    }

    @Override // e02
    public final void y() {
    }

    @Override // e02
    public final void y0() {
    }

    @Override // kd2
    public final void A(qd2 qd2Var) {
    }

    @Override // e02
    public final void B(boolean z) {
    }

    @Override // kd2
    public final void B0(qd2 qd2Var) {
    }

    @Override // e02
    public final void C0(int i) {
    }

    @Override // kd2
    public final void F1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void G(qd2 qd2Var) {
    }

    @Override // kd2
    public final void H1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void J0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void M1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void N(qd2 qd2Var) {
    }

    @Override // e02
    public final void N1(int i) {
    }

    @Override // kd2
    public final void O0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void P(qd2 qd2Var) {
    }

    @Override // e02
    public final void P1(boolean z) {
    }

    @Override // kd2
    public final void S(k97 k97Var) {
    }

    @Override // kd2
    public final void W0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void X(int i) {
    }

    @Override // g40
    public final void a(String str) {
    }

    @Override // kd2
    public final void a1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void c0(k97 k97Var) {
    }

    @Override // kd2
    public final void c1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void d2(qd2 qd2Var) {
    }

    @Override // kd2
    public final void f0(String str) {
    }

    @Override // e02
    public final void f1(CharSequence charSequence) {
    }

    @Override // kd2
    public final void i0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void j1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void k(qd2 qd2Var) {
    }

    @Override // kd2
    public final void l2(qd2 qd2Var) {
    }

    @Override // e02
    public final void n(float f2) {
    }

    @Override // e02
    public final void o(boolean z) {
    }

    @Override // kd2
    public final void p1(h97 h97Var) {
    }

    @Override // kd2
    public final void x1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void A1(qd2 qd2Var, lr0 lr0Var) {
    }

    @Override // kd2
    public final void H0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // kd2
    public final void J1(String str, String str2) {
    }

    @Override // kd2
    public final void L1(qd2 qd2Var, ga8 ga8Var) {
    }

    @Override // kd2
    public final void T(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // kd2
    public final void T1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // kd2
    public final void g0(qd2 qd2Var, int i) {
    }

    @Override // kd2
    public final void k0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // kd2
    public final void o1(qd2 qd2Var, boolean z) {
    }

    @Override // g40
    public final void r(String str, Throwable th) {
    }

    @Override // kd2
    public final void t0(qd2 qd2Var, long j) {
    }

    @Override // kd2
    public final void t1(qd2 qd2Var, int i) {
    }

    @Override // e02
    public final void x(float f2, int i) {
    }

    @Override // kd2
    public final void z0(qd2 qd2Var, boolean z) {
    }

    @Override // kd2
    public final void E1(qd2 qd2Var, TLObject tLObject, boolean z) {
    }

    @Override // kd2
    public final void F(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // kd2
    public final void K(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // kd2
    public final void M0(qd2 qd2Var, float f2, float f3) {
    }

    @Override // e02
    public final void T0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // kd2
    public final void Z1(qd2 qd2Var, float f2, float f3) {
    }

    @Override // e02
    public final void d1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // kd2
    public final void g2(qd2 qd2Var, boolean z, boolean z2) {
    }

    @Override // kd2
    public final void i1(qd2 qd2Var, float f2, float f3) {
    }

    @Override // kd2
    public final void m0(qd2 qd2Var, int i, int i2) {
    }

    @Override // kd2
    public final void u(qd2 qd2Var, float f2, float f3) {
    }

    @Override // kd2
    public final void u1(qd2 qd2Var, boolean z, boolean z2) {
    }

    @Override // kd2
    public final void V(qd2 qd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // kd2
    public final void m(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // kd2
    public final void p0(qd2 qd2Var, float f2, float f3, boolean z) {
    }

    @Override // kd2
    public final void z(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // kd2
    public final void H(qd2 qd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // kd2
    public final void X0(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // kd2
    public final void e1(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // e02
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // e02
    public final void R1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    @Override // kd2
    public final void S1(qd2 qd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // kd2
    public final void v1(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
