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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class hl2 implements jz2, w5d, ks2, zae, w8c, b40, a02, g40, d29, gd2, pt5, xz8, zl0, lha, b43 {
    public final /* synthetic */ byte a;
    public static final /* synthetic */ hl2 b = new hl2(1);
    public static final String[] c = new String[0];
    public static final hl2 d = new hl2(3);
    public static final /* synthetic */ hl2 e = new hl2(4);
    public static final /* synthetic */ hl2 f = new hl2(5);
    public static final hl2 h = new hl2(6);
    public static final hl2 n = new hl2(7);
    public static final hl2 r = new hl2(8);
    public static final hl2 s = new hl2(9);
    public static final hl2 w = new hl2(10);
    public static final hl2 x = new hl2(11);
    public static final hl2 y = new hl2(12);
    public static final /* synthetic */ hl2 E = new hl2(13);

    public hl2() {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static ez2 X1(Editable editable, int i) {
        ez2[] ez2VarArr = (ez2[]) editable.getSpans(0, editable.length(), ez2.class);
        if (ez2VarArr.length == 0) {
            return null;
        }
        for (int length = ez2VarArr.length; length > 0; length--) {
            int i2 = length - 1;
            if (editable.getSpanFlags(ez2VarArr[i2]) == 17) {
                ez2 ez2Var = ez2VarArr[i2];
                if (ez2Var.a == i) {
                    return ez2Var;
                }
            }
        }
        return null;
    }

    public static boolean Y1(boolean z, String str, Editable editable, Attributes attributes) {
        byte b2;
        Object obj = null;
        boolean z2 = false;
        if (str.startsWith("animated-emoji")) {
            if (z) {
                String a = dz2.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new pm(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), pm.class);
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
                Object obj2 = (pm) obj;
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
                editable.setSpan(new ez2(0), editable.length(), editable.length(), 17);
                return true;
            }
            Object X1 = X1(editable, 0);
            if (X1 != null) {
                int spanStart2 = editable.getSpanStart(X1);
                editable.removeSpan(X1);
                if (spanStart2 != editable.length()) {
                    editable.setSpan(X1, spanStart2, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        }
        if (str.equals("pre")) {
            if (z) {
                String a2 = dz2.a("language", attributes);
                if (a2 == null) {
                    a2 = dz2.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = dz2.a("lng", attributes);
                }
                editable.setSpan(new ez2(a2), editable.length(), editable.length(), 17);
                return true;
            }
            Object X12 = X1(editable, 1);
            if (X12 != null) {
                int spanStart3 = editable.getSpanStart(X12);
                editable.removeSpan(X12);
                if (spanStart3 != editable.length()) {
                    editable.setSpan(X12, spanStart3, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        }
        if (!str.equals("blockquote")) {
            if (str.equals("details")) {
                if (z) {
                    editable.setSpan(new ez2(3), editable.length(), editable.length(), 17);
                    return true;
                }
                Object X13 = X1(editable, 3);
                if (X13 != null) {
                    int spanStart4 = editable.getSpanStart(X13);
                    editable.removeSpan(X13);
                    if (spanStart4 != editable.length()) {
                        editable.setSpan(X13, spanStart4, editable.length(), 33);
                    }
                    return true;
                }
            }
            return false;
        }
        if (z) {
            String a3 = dz2.a("class", attributes);
            if (dz2.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                z2 = true;
            }
            editable.setSpan(new ez2(z2 ? 3 : 2), editable.length(), editable.length(), 17);
            return true;
        }
        ez2[] ez2VarArr = (ez2[]) editable.getSpans(0, editable.length(), ez2.class);
        for (int length2 = ez2VarArr.length - 1; length2 >= 0; length2--) {
            ez2 ez2Var = ez2VarArr[length2];
            if (editable.getSpanFlags(ez2Var) == 17 && ((b2 = ez2Var.a) == 2 || b2 == 3)) {
                obj = ez2Var;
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

    @Override // gd2
    public final boolean A1(pm pmVar) {
        return false;
    }

    @Override // zl0
    public final float B0() {
        return -1.0f;
    }

    @Override // xz8
    public final void D() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // a02
    public final int D0() {
        return 0;
    }

    @Override // gd2
    public final boolean E(md2 md2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // a02
    public final TL_stories.StoryItem E0() {
        return null;
    }

    @Override // a02
    public final boolean F0(long j) {
        return false;
    }

    @Override // gd2
    public final boolean G0(md2 md2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // a02
    public final boolean H0() {
        return false;
    }

    @Override // a02
    public final rv1 J() {
        return null;
    }

    @Override // gd2
    public final ij8 J1() {
        return null;
    }

    @Override // gd2
    public final boolean K() {
        return false;
    }

    @Override // gd2
    public final boolean L1(long j) {
        return false;
    }

    @Override // gd2
    public final boolean M() {
        return false;
    }

    @Override // gd2
    public final String M0(md2 md2Var) {
        return null;
    }

    @Override // gd2
    public final int N() {
        return 0;
    }

    @Override // w5d
    public final String[] O0() {
        return c;
    }

    @Override // gd2
    public final int P(md2 md2Var) {
        return 0;
    }

    @Override // gd2
    public final boolean P0(md2 md2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // zl0
    public final int Q1() {
        return 1711276032;
    }

    @Override // gd2
    public final boolean R1(u87 u87Var) {
        return true;
    }

    @Override // gd2
    public final lw1 S() {
        return null;
    }

    @Override // a02
    public final boolean S0() {
        return false;
    }

    @Override // zl0
    public final int V() {
        return 872415231;
    }

    @Override // gd2
    public final boolean V1(md2 md2Var, TLRPC.User user) {
        return false;
    }

    @Override // gd2
    public final boolean W1(md2 md2Var) {
        return false;
    }

    @Override // ks2
    public final Object X(sn2 sn2Var) {
        return new psd((t4e) sn2Var.b(t4e.class), (s74) sn2Var.b(s74.class));
    }

    @Override // gd2
    public final boolean Z() {
        return false;
    }

    @Override // gd2
    public final CharacterStyle a0(md2 md2Var) {
        return null;
    }

    @Override // w8c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // gd2
    public final boolean b() {
        return false;
    }

    @Override // a02
    public final boolean b0() {
        return true;
    }

    @Override // gd2
    public final boolean c0() {
        return false;
    }

    @Override // w5d
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // a02
    public final boolean d1() {
        return false;
    }

    @Override // a02
    public final boolean f() {
        return false;
    }

    @Override // gd2
    public final boolean g() {
        return true;
    }

    @Override // pt5
    public final ot5 g1(up4 up4Var) {
        return new qt5(up4Var);
    }

    @Override // e29
    public final Object get() {
        return wic.a;
    }

    @Override // w5d
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // xz8
    public final void i(int i, Serializable serializable) {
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

    @Override // g40
    public final void i0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        switch (this.a) {
            case 17:
                (i == 6 ? g40.l : i > i2 ? g40.i : i < i2 ? g40.j : g40.k).i0(shortBuffer, i, shortBuffer2, i2);
                break;
            default:
                if (i2 != 1 && i2 != 2) {
                    pf6.i("Output must be 2 or 1 channels");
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
                            shortBuffer2.put(qdf.z3(s2, s3));
                        }
                    }
                    break;
                }
        }
    }

    @Override // gd2
    public final boolean i1() {
        return false;
    }

    @Override // gd2
    public final boolean i2(int i) {
        return false;
    }

    @Override // a02
    public final int j() {
        return 0;
    }

    @Override // gd2
    public final /* synthetic */ boolean j1(u87 u87Var) {
        return dq1.a(u87Var);
    }

    @Override // gd2
    public final boolean j2(md2 md2Var, u87 u87Var) {
        return false;
    }

    @Override // a02
    public final TLRPC.Peer k() {
        return null;
    }

    @Override // gd2
    public final boolean k0(md2 md2Var, boolean z) {
        return false;
    }

    @Override // gd2
    public final boolean k1(md2 md2Var, int i) {
        return false;
    }

    @Override // gd2
    public final asb l2() {
        return null;
    }

    @Override // zl0
    public final int m0() {
        return 0;
    }

    @Override // zl0
    public final float m1() {
        return 0.0f;
    }

    @Override // gd2
    public final boolean o0(md2 md2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // zl0
    public final int p1() {
        return 0;
    }

    @Override // gd2
    public final boolean s0(md2 md2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // g40
    public final int s1(int i, int i2, int i3) {
        switch (this.a) {
            case 17:
                return (i2 == 6 ? g40.l : i2 > i3 ? g40.i : i2 < i3 ? g40.j : g40.k).s1(i, i2, i3);
            default:
                return (i / i2) * i3;
        }
    }

    @Override // lha
    public final uga t0(qaf qafVar, JSONObject jSONObject) {
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        e40 e40Var = jSONObject.has("session") ? new e40(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8)) : new e40(new JSONObject().optInt("max_custom_exception_events", 8));
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        return new uga(jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : (optInt * 1000) + System.currentTimeMillis(), e40Var, new i10(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false)), optDouble, optDouble2, optInt2);
    }

    @Override // gd2
    public final String u(long j) {
        return null;
    }

    @Override // gd2
    public final void u1(md2 md2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l11.u(md2Var.getContext(), str);
    }

    @Override // zl0
    public final int v0() {
        return 352321535;
    }

    @Override // gd2
    public final boolean w0(md2 md2Var) {
        return false;
    }

    @Override // gd2
    public final boolean w1() {
        return false;
    }

    @Override // a02
    public final TLRPC.TL_channels_sendAsPeers x() {
        return null;
    }

    @Override // zl0
    public final float x0() {
        return -1.0f;
    }

    @Override // zl0
    public final int x1() {
        return 0;
    }

    @Override // gd2
    public final boolean y0(long j) {
        return false;
    }

    @Override // zae
    public final Object zza() {
        throw new IllegalStateException();
    }

    public /* synthetic */ hl2(byte b2) {
        this.a = b2;
    }

    @Override // a02
    public final void B() {
    }

    @Override // a02
    public final void B1() {
    }

    @Override // a02
    public final void D1() {
    }

    @Override // a02
    public final void I() {
    }

    @Override // a02
    public final void O1() {
    }

    @Override // a02
    public final void P1() {
    }

    @Override // gd2
    public final void Q0() {
    }

    @Override // a02
    public final void R() {
    }

    @Override // a02
    public final void R0() {
    }

    @Override // a02
    public final void S1() {
    }

    @Override // a02
    public final void V0() {
    }

    @Override // a02
    public final void W0() {
    }

    @Override // a02
    public final void Y0() {
    }

    @Override // a02
    public final void a() {
    }

    @Override // gd2
    public final void d() {
    }

    @Override // gd2
    public final void d2() {
    }

    @Override // a02
    public final void e() {
    }

    @Override // a02
    public final void e0() {
    }

    @Override // a02
    public final void e1() {
    }

    @Override // a02
    public final void f0() {
    }

    @Override // gd2
    public final void h() {
    }

    @Override // gd2
    public final void k2() {
    }

    @Override // a02
    public final void m() {
    }

    @Override // a02
    public final void o1() {
    }

    @Override // a02
    public final void p0() {
    }

    @Override // a02
    public final void q() {
    }

    @Override // gd2
    public final void r() {
    }

    @Override // gd2
    public final void r0() {
    }

    @Override // a02
    public final void t() {
    }

    @Override // gd2
    public final void z1() {
    }

    @Override // gd2
    public final void A(md2 md2Var) {
    }

    @Override // a02
    public final void C(boolean z) {
    }

    @Override // gd2
    public final void C0(md2 md2Var) {
    }

    @Override // a02
    public final void C1(int i) {
    }

    @Override // a02
    public final void E1(boolean z) {
    }

    @Override // gd2
    public final void G(md2 md2Var) {
    }

    @Override // gd2
    public final void G1(md2 md2Var) {
    }

    @Override // gd2
    public final void I1(md2 md2Var) {
    }

    @Override // gd2
    public final void J0(md2 md2Var) {
    }

    @Override // gd2
    public final void N0(md2 md2Var) {
    }

    @Override // gd2
    public final void N1(md2 md2Var) {
    }

    @Override // gd2
    public final void O(md2 md2Var) {
    }

    @Override // gd2
    public final void Q(md2 md2Var) {
    }

    @Override // gd2
    public final void T(u87 u87Var) {
    }

    @Override // gd2
    public final void T0(md2 md2Var) {
    }

    @Override // gd2
    public final void X0(md2 md2Var) {
    }

    @Override // gd2
    public final void Y(int i) {
    }

    @Override // gd2
    public final void Z0(md2 md2Var) {
    }

    @Override // b40
    public final void c(String str) {
    }

    @Override // a02
    public final void c1(CharSequence charSequence) {
    }

    @Override // gd2
    public final void d0(u87 u87Var) {
    }

    @Override // gd2
    public final void e2(md2 md2Var) {
    }

    @Override // gd2
    public final void g0(String str) {
    }

    @Override // gd2
    public final void h1(md2 md2Var) {
    }

    @Override // gd2
    public final void j0(md2 md2Var) {
    }

    @Override // gd2
    public final void l(md2 md2Var) {
    }

    @Override // gd2
    public final void m2(md2 md2Var) {
    }

    @Override // a02
    public final void n(float f2) {
    }

    @Override // gd2
    public final void n1(r87 r87Var) {
    }

    @Override // a02
    public final void o(boolean z) {
    }

    @Override // gd2
    public final void v1(md2 md2Var) {
    }

    @Override // a02
    public final void z0(int i) {
    }

    @Override // gd2
    public final void A0(md2 md2Var, boolean z) {
    }

    @Override // gd2
    public final void I0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // gd2
    public final void K1(String str, String str2) {
    }

    @Override // gd2
    public final void M1(md2 md2Var, r88 r88Var) {
    }

    @Override // gd2
    public final void U(md2 md2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // gd2
    public final void U1(md2 md2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // gd2
    public final void h0(md2 md2Var, int i) {
    }

    @Override // gd2
    public final void l0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // gd2
    public final void l1(md2 md2Var, boolean z) {
    }

    @Override // gd2
    public final void q1(md2 md2Var, int i) {
    }

    @Override // b40
    public final void s(String str, Throwable th) {
    }

    @Override // gd2
    public final void u0(md2 md2Var, long j) {
    }

    @Override // a02
    public final void y(float f2, int i) {
    }

    @Override // gd2
    public final void y1(md2 md2Var, gr0 gr0Var) {
    }

    @Override // gd2
    public final void F(md2 md2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // gd2
    public final void F1(md2 md2Var, TLObject tLObject, boolean z) {
    }

    @Override // gd2
    public final void K0(md2 md2Var, float f2, float f3) {
    }

    @Override // gd2
    public final void L(md2 md2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // a02
    public final void L0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // a02
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // gd2
    public final void a2(md2 md2Var, float f2, float f3) {
    }

    @Override // gd2
    public final void f1(md2 md2Var, float f2, float f3) {
    }

    @Override // gd2
    public final void h2(md2 md2Var, boolean z, boolean z2) {
    }

    @Override // gd2
    public final void n0(md2 md2Var, int i, int i2) {
    }

    @Override // gd2
    public final void r1(md2 md2Var, boolean z, boolean z2) {
    }

    @Override // gd2
    public final void v(md2 md2Var, float f2, float f3) {
    }

    @Override // gd2
    public final void W(md2 md2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // gd2
    public final void p(md2 md2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // gd2
    public final void q0(md2 md2Var, float f2, float f3, boolean z) {
    }

    @Override // gd2
    public final void z(md2 md2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // gd2
    public final void H(md2 md2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // gd2
    public final void U0(md2 md2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // gd2
    public final void b1(md2 md2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // a02
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // a02
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    @Override // gd2
    public final void T1(md2 md2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // gd2
    public final void t1(u87 u87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
