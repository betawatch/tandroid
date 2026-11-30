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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ak2 implements wx2, t3d, dr2, y8e, w6c, d30, az1, i30, i09, zb2, xr5, by8, bl0, rfa, n23 {
    public final /* synthetic */ byte a;
    public static final /* synthetic */ ak2 b = new ak2(1);
    public static final String[] c = new String[0];
    public static final ak2 d = new ak2(3);
    public static final /* synthetic */ ak2 e = new ak2(4);
    public static final /* synthetic */ ak2 f = new ak2(5);
    public static final ak2 h = new ak2(6);
    public static final ak2 n = new ak2(7);
    public static final ak2 r = new ak2(8);
    public static final ak2 s = new ak2(9);
    public static final ak2 w = new ak2(10);
    public static final ak2 x = new ak2(11);
    public static final ak2 y = new ak2(12);
    public static final /* synthetic */ ak2 E = new ak2(13);

    public ak2() {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static rx2 X1(Editable editable, int i) {
        rx2[] rx2VarArr = (rx2[]) editable.getSpans(0, editable.length(), rx2.class);
        if (rx2VarArr.length == 0) {
            return null;
        }
        for (int length = rx2VarArr.length; length > 0; length--) {
            int i2 = length - 1;
            if (editable.getSpanFlags(rx2VarArr[i2]) == 17) {
                rx2 rx2Var = rx2VarArr[i2];
                if (rx2Var.a == i) {
                    return rx2Var;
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
                String a = qx2.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new hm(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), hm.class);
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
                Object obj2 = (hm) obj;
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
                editable.setSpan(new rx2(0), editable.length(), editable.length(), 17);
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
                String a2 = qx2.a("language", attributes);
                if (a2 == null) {
                    a2 = qx2.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = qx2.a("lng", attributes);
                }
                editable.setSpan(new rx2(a2), editable.length(), editable.length(), 17);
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
                    editable.setSpan(new rx2(3), editable.length(), editable.length(), 17);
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
            String a3 = qx2.a("class", attributes);
            if (qx2.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                z2 = true;
            }
            editable.setSpan(new rx2(z2 ? 3 : 2), editable.length(), editable.length(), 17);
            return true;
        }
        rx2[] rx2VarArr = (rx2[]) editable.getSpans(0, editable.length(), rx2.class);
        for (int length2 = rx2VarArr.length - 1; length2 >= 0; length2--) {
            rx2 rx2Var = rx2VarArr[length2];
            if (editable.getSpanFlags(rx2Var) == 17 && ((b2 = rx2Var.a) == 2 || b2 == 3)) {
                obj = rx2Var;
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

    @Override // zb2
    public final boolean A1(hm hmVar) {
        return false;
    }

    @Override // bl0
    public final float B0() {
        return -1.0f;
    }

    @Override // bl0
    public final float D0() {
        return -1.0f;
    }

    @Override // zb2
    public final boolean E(fc2 fc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // az1
    public final int E0() {
        return 0;
    }

    @Override // az1
    public final TL_stories.StoryItem F0() {
        return null;
    }

    @Override // zb2
    public final boolean G0(fc2 fc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // az1
    public final boolean H0(long j) {
        return false;
    }

    @Override // by8
    public final void I() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // zb2
    public final nh8 J1() {
        return null;
    }

    @Override // zb2
    public final boolean K() {
        return false;
    }

    @Override // az1
    public final boolean L0() {
        return false;
    }

    @Override // zb2
    public final boolean L1(long j) {
        return false;
    }

    @Override // zb2
    public final boolean M() {
        return false;
    }

    @Override // zb2
    public final String M0(fc2 fc2Var) {
        return null;
    }

    @Override // zb2
    public final int N() {
        return 0;
    }

    @Override // t3d
    public final String[] O0() {
        return c;
    }

    @Override // zb2
    public final int P(fc2 fc2Var) {
        return 0;
    }

    @Override // zb2
    public final boolean P0(fc2 fc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // bl0
    public final int Q1() {
        return 1711276032;
    }

    @Override // az1
    public final ru1 R() {
        return null;
    }

    @Override // zb2
    public final boolean R1(a77 a77Var) {
        return true;
    }

    @Override // zb2
    public final lv1 S() {
        return null;
    }

    @Override // az1
    public final boolean T0() {
        return false;
    }

    @Override // zb2
    public final boolean V1(fc2 fc2Var, TLRPC.User user) {
        return false;
    }

    @Override // zb2
    public final boolean W1(fc2 fc2Var) {
        return false;
    }

    @Override // bl0
    public final int X() {
        return 872415231;
    }

    @Override // zb2
    public final boolean Z() {
        return false;
    }

    @Override // zb2
    public final CharacterStyle a0(fc2 fc2Var) {
        return null;
    }

    @Override // w6c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // zb2
    public final boolean b() {
        return false;
    }

    @Override // dr2
    public final Object b0(km2 km2Var) {
        return new mqd((r2e) km2Var.a(r2e.class), (b64) km2Var.a(b64.class));
    }

    @Override // zb2
    public final boolean c0() {
        return false;
    }

    @Override // t3d
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // az1
    public final boolean e0() {
        return true;
    }

    @Override // az1
    public final boolean e1() {
        return false;
    }

    @Override // by8
    public final void f(int i, Serializable serializable) {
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

    @Override // az1
    public final boolean g() {
        return false;
    }

    @Override // j09
    public final Object get() {
        return tgc.a;
    }

    @Override // t3d
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // zb2
    public final boolean h() {
        return true;
    }

    @Override // zb2
    public final boolean i1() {
        return false;
    }

    @Override // zb2
    public final boolean i2(int i) {
        return false;
    }

    @Override // az1
    public final int j() {
        return 0;
    }

    @Override // zb2
    public final /* synthetic */ boolean j1(a77 a77Var) {
        return dp1.a(a77Var);
    }

    @Override // zb2
    public final boolean j2(fc2 fc2Var, a77 a77Var) {
        return false;
    }

    @Override // zb2
    public final boolean k0(fc2 fc2Var, boolean z) {
        return false;
    }

    @Override // zb2
    public final boolean k1(fc2 fc2Var, int i) {
        return false;
    }

    @Override // az1
    public final TLRPC.Peer l() {
        return null;
    }

    @Override // zb2
    public final zpb l2() {
        return null;
    }

    @Override // bl0
    public final float m1() {
        return 0.0f;
    }

    @Override // zb2
    public final boolean o0(fc2 fc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // bl0
    public final int p0() {
        return 0;
    }

    @Override // bl0
    public final int p1() {
        return 0;
    }

    @Override // xr5
    public final wr5 r(wn4 wn4Var) {
        return new yr5(wn4Var);
    }

    @Override // zb2
    public final boolean s0(fc2 fc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // i30
    public final int s1(int i, int i2, int i3) {
        switch (this.a) {
            case 17:
                return (i2 == 6 ? i30.l : i2 > i3 ? i30.i : i2 < i3 ? i30.j : i30.k).s1(i, i2, i3);
            default:
                return (i / i2) * i3;
        }
    }

    @Override // zb2
    public final String t(long j) {
        return null;
    }

    @Override // i30
    public final void t0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        switch (this.a) {
            case 17:
                (i == 6 ? i30.l : i > i2 ? i30.i : i < i2 ? i30.j : i30.k).t0(shortBuffer, i, shortBuffer2, i2);
                break;
            default:
                if (i2 != 1 && i2 != 2) {
                    wd6.i("Output must be 2 or 1 channels");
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
                            shortBuffer2.put(obf.z3(s2, s3));
                        }
                    }
                    break;
                }
        }
    }

    @Override // zb2
    public final void u1(fc2 fc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(fc2Var.getContext(), str);
    }

    @Override // rfa
    public final afa v0(o8f o8fVar, JSONObject jSONObject) {
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        g30 g30Var = jSONObject.has("session") ? new g30(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8)) : new g30(new JSONObject().optInt("max_custom_exception_events", 8));
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        return new afa(jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : (optInt * 1000) + System.currentTimeMillis(), g30Var, new j00(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false)), optDouble, optDouble2, optInt2);
    }

    @Override // zb2
    public final boolean w0(fc2 fc2Var) {
        return false;
    }

    @Override // zb2
    public final boolean w1() {
        return false;
    }

    @Override // bl0
    public final int x0() {
        return 352321535;
    }

    @Override // bl0
    public final int x1() {
        return 0;
    }

    @Override // az1
    public final TLRPC.TL_channels_sendAsPeers y() {
        return null;
    }

    @Override // zb2
    public final boolean y0(long j) {
        return false;
    }

    @Override // y8e
    public final Object zza() {
        throw new IllegalStateException();
    }

    public /* synthetic */ ak2(byte b2) {
        this.a = b2;
    }

    @Override // az1
    public final void B1() {
    }

    @Override // az1
    public final void C() {
    }

    @Override // az1
    public final void D1() {
    }

    @Override // az1
    public final void J() {
    }

    @Override // az1
    public final void O1() {
    }

    @Override // az1
    public final void P1() {
    }

    @Override // zb2
    public final void Q0() {
    }

    @Override // az1
    public final void S0() {
    }

    @Override // az1
    public final void S1() {
    }

    @Override // az1
    public final void V() {
    }

    @Override // az1
    public final void W0() {
    }

    @Override // az1
    public final void X0() {
    }

    @Override // az1
    public final void Z0() {
    }

    @Override // az1
    public final void a() {
    }

    @Override // zb2
    public final void d() {
    }

    @Override // zb2
    public final void d2() {
    }

    @Override // az1
    public final void e() {
    }

    @Override // az1
    public final void f0() {
    }

    @Override // az1
    public final void g1() {
    }

    @Override // zb2
    public final void i() {
    }

    @Override // az1
    public final void i0() {
    }

    @Override // zb2
    public final void k2() {
    }

    @Override // az1
    public final void m0() {
    }

    @Override // az1
    public final void n() {
    }

    @Override // az1
    public final void o1() {
    }

    @Override // zb2
    public final void q() {
    }

    @Override // zb2
    public final void r0() {
    }

    @Override // az1
    public final void s() {
    }

    @Override // az1
    public final void w() {
    }

    @Override // zb2
    public final void z1() {
    }

    @Override // zb2
    public final void A(fc2 fc2Var) {
    }

    @Override // zb2
    public final void C0(fc2 fc2Var) {
    }

    @Override // az1
    public final void C1(int i) {
    }

    @Override // az1
    public final void D(boolean z) {
    }

    @Override // az1
    public final void E1(boolean z) {
    }

    @Override // zb2
    public final void G(fc2 fc2Var) {
    }

    @Override // zb2
    public final void G1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void I1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void J0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void N0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void N1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void O(fc2 fc2Var) {
    }

    @Override // zb2
    public final void Q(fc2 fc2Var) {
    }

    @Override // zb2
    public final void T(a77 a77Var) {
    }

    @Override // zb2
    public final void U0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void Y(int i) {
    }

    @Override // zb2
    public final void Y0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void a1(fc2 fc2Var) {
    }

    @Override // d30
    public final void c(String str) {
    }

    @Override // zb2
    public final void d0(a77 a77Var) {
    }

    @Override // az1
    public final void d1(CharSequence charSequence) {
    }

    @Override // zb2
    public final void e2(fc2 fc2Var) {
    }

    @Override // zb2
    public final void g0(String str) {
    }

    @Override // zb2
    public final void h1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void j0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void k(fc2 fc2Var) {
    }

    @Override // zb2
    public final void m2(fc2 fc2Var) {
    }

    @Override // zb2
    public final void n1(x67 x67Var) {
    }

    @Override // az1
    public final void o(float f2) {
    }

    @Override // az1
    public final void p(boolean z) {
    }

    @Override // zb2
    public final void v1(fc2 fc2Var) {
    }

    @Override // az1
    public final void z0(int i) {
    }

    @Override // zb2
    public final void A0(fc2 fc2Var, boolean z) {
    }

    @Override // az1
    public final void B(float f2, int i) {
    }

    @Override // zb2
    public final void I0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // zb2
    public final void K1(String str, String str2) {
    }

    @Override // zb2
    public final void M1(fc2 fc2Var, x68 x68Var) {
    }

    @Override // zb2
    public final void U(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // zb2
    public final void U1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // zb2
    public final void h0(fc2 fc2Var, int i) {
    }

    @Override // zb2
    public final void l0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // zb2
    public final void l1(fc2 fc2Var, boolean z) {
    }

    @Override // zb2
    public final void q1(fc2 fc2Var, int i) {
    }

    @Override // zb2
    public final void u0(fc2 fc2Var, long j) {
    }

    @Override // d30
    public final void v(String str, Throwable th) {
    }

    @Override // zb2
    public final void y1(fc2 fc2Var, iq0 iq0Var) {
    }

    @Override // zb2
    public final void F(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // zb2
    public final void F1(fc2 fc2Var, TLObject tLObject, boolean z) {
    }

    @Override // zb2
    public final void K0(fc2 fc2Var, float f2, float f3) {
    }

    @Override // zb2
    public final void L(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // az1
    public final void R0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // zb2
    public final void a2(fc2 fc2Var, float f2, float f3) {
    }

    @Override // az1
    public final void b1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // zb2
    public final void f1(fc2 fc2Var, float f2, float f3) {
    }

    @Override // zb2
    public final void h2(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override // zb2
    public final void n0(fc2 fc2Var, int i, int i2) {
    }

    @Override // zb2
    public final void r1(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override // zb2
    public final void u(fc2 fc2Var, float f2, float f3) {
    }

    @Override // zb2
    public final void W(fc2 fc2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // zb2
    public final void m(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // zb2
    public final void q0(fc2 fc2Var, float f2, float f3, boolean z) {
    }

    @Override // zb2
    public final void z(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // zb2
    public final void H(fc2 fc2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // zb2
    public final void V0(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // zb2
    public final void c1(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // az1
    public final void x(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // az1
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    @Override // zb2
    public final void T1(fc2 fc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // zb2
    public final void t1(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
