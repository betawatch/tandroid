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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gl2 implements iz2, l7d, ks2, pce, kac, b40, zz1, g40, k39, fd2, wt5, e19, zl0, sia, a43 {
    public final /* synthetic */ byte a;
    public static final /* synthetic */ gl2 b = new gl2(1);
    public static final String[] c = new String[0];
    public static final gl2 d = new gl2(3);
    public static final /* synthetic */ gl2 e = new gl2(4);
    public static final /* synthetic */ gl2 f = new gl2(5);
    public static final gl2 h = new gl2(6);
    public static final gl2 n = new gl2(7);
    public static final gl2 r = new gl2(8);
    public static final gl2 s = new gl2(9);
    public static final gl2 w = new gl2(10);
    public static final gl2 x = new gl2(11);
    public static final gl2 y = new gl2(12);
    public static final /* synthetic */ gl2 E = new gl2(13);

    public gl2() {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static dz2 T1(Editable editable, int i) {
        dz2[] dz2VarArr = (dz2[]) editable.getSpans(0, editable.length(), dz2.class);
        if (dz2VarArr.length == 0) {
            return null;
        }
        for (int length = dz2VarArr.length; length > 0; length--) {
            int i2 = length - 1;
            if (editable.getSpanFlags(dz2VarArr[i2]) == 17) {
                dz2 dz2Var = dz2VarArr[i2];
                if (dz2Var.a == i) {
                    return dz2Var;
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
                String a = cz2.a("data-document-id", attributes);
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
                editable.setSpan(new dz2(0), editable.length(), editable.length(), 17);
                return true;
            }
            Object T1 = T1(editable, 0);
            if (T1 != null) {
                int spanStart2 = editable.getSpanStart(T1);
                editable.removeSpan(T1);
                if (spanStart2 != editable.length()) {
                    editable.setSpan(T1, spanStart2, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        }
        if (str.equals("pre")) {
            if (z) {
                String a2 = cz2.a("language", attributes);
                if (a2 == null) {
                    a2 = cz2.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = cz2.a("lng", attributes);
                }
                editable.setSpan(new dz2(a2), editable.length(), editable.length(), 17);
                return true;
            }
            Object T12 = T1(editable, 1);
            if (T12 != null) {
                int spanStart3 = editable.getSpanStart(T12);
                editable.removeSpan(T12);
                if (spanStart3 != editable.length()) {
                    editable.setSpan(T12, spanStart3, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        }
        if (!str.equals("blockquote")) {
            if (str.equals("details")) {
                if (z) {
                    editable.setSpan(new dz2(3), editable.length(), editable.length(), 17);
                    return true;
                }
                Object T13 = T1(editable, 3);
                if (T13 != null) {
                    int spanStart4 = editable.getSpanStart(T13);
                    editable.removeSpan(T13);
                    if (spanStart4 != editable.length()) {
                        editable.setSpan(T13, spanStart4, editable.length(), 33);
                    }
                    return true;
                }
            }
            return false;
        }
        if (z) {
            String a3 = cz2.a("class", attributes);
            if (cz2.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                z2 = true;
            }
            editable.setSpan(new dz2(z2 ? 3 : 2), editable.length(), editable.length(), 17);
            return true;
        }
        dz2[] dz2VarArr = (dz2[]) editable.getSpans(0, editable.length(), dz2.class);
        for (int length2 = dz2VarArr.length - 1; length2 >= 0; length2--) {
            dz2 dz2Var = dz2VarArr[length2];
            if (editable.getSpanFlags(dz2Var) == 17 && ((b2 = dz2Var.a) == 2 || b2 == 3)) {
                obj = dz2Var;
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

    @Override // zz1
    public final int A0() {
        return 0;
    }

    @Override // fd2
    public final boolean B1(pm pmVar) {
        return false;
    }

    @Override // zl0
    public final float C0() {
        return -1.0f;
    }

    @Override // e19
    public final void D() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // fd2
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // zz1
    public final TL_stories.StoryItem E0() {
        return null;
    }

    @Override // zz1
    public final boolean F0(long j) {
        return false;
    }

    @Override // zz1
    public final boolean G0() {
        return false;
    }

    @Override // fd2
    public final boolean H0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // zz1
    public final qv1 J() {
        return null;
    }

    @Override // fd2
    public final boolean K() {
        return false;
    }

    @Override // fd2
    public final qk8 K1() {
        return null;
    }

    @Override // fd2
    public final boolean M1(long j) {
        return false;
    }

    @Override // fd2
    public final boolean N() {
        return false;
    }

    @Override // fd2
    public final String N0(ld2 ld2Var) {
        return null;
    }

    @Override // fd2
    public final int O() {
        return 0;
    }

    @Override // l7d
    public final String[] P0() {
        return c;
    }

    @Override // fd2
    public final int Q(ld2 ld2Var) {
        return 0;
    }

    @Override // fd2
    public final boolean Q0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // zl0
    public final int Q1() {
        return 1711276032;
    }

    @Override // fd2
    public final kw1 S() {
        return null;
    }

    @Override // zz1
    public final boolean S0() {
        return false;
    }

    @Override // fd2
    public final boolean S1(e97 e97Var) {
        return true;
    }

    @Override // zl0
    public final int V() {
        return 872415231;
    }

    @Override // fd2
    public final boolean W1(ld2 ld2Var, TLRPC.User user) {
        return false;
    }

    @Override // ks2
    public final Object X(rn2 rn2Var) {
        return new fud((j6e) rn2Var.a(j6e.class), (r74) rn2Var.a(r74.class));
    }

    @Override // fd2
    public final boolean X1(ld2 ld2Var) {
        return false;
    }

    @Override // fd2
    public final boolean Z() {
        return false;
    }

    @Override // fd2
    public final CharacterStyle a0(ld2 ld2Var) {
        return null;
    }

    @Override // kac
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // fd2
    public final boolean b() {
        return false;
    }

    @Override // zz1
    public final boolean b0() {
        return true;
    }

    @Override // fd2
    public final boolean c0() {
        return false;
    }

    @Override // l7d
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // zz1
    public final boolean d1() {
        return false;
    }

    @Override // e19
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

    @Override // wt5
    public final vt5 f1(cq4 cq4Var) {
        return new xt5(cq4Var);
    }

    @Override // fd2
    public final boolean g() {
        return true;
    }

    @Override // l39
    public final Object get() {
        return lkc.a;
    }

    @Override // l7d
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // zz1
    public final boolean i() {
        return false;
    }

    @Override // g40
    public final void i0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        switch (this.a) {
            case 17:
                (i == 6 ? g40.l : i > i2 ? g40.i : i < i2 ? g40.j : g40.k).i0(shortBuffer, i, shortBuffer2, i2);
                break;
            default:
                if (i2 != 1 && i2 != 2) {
                    zf6.i("Output must be 2 or 1 channels");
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
                            shortBuffer2.put(fff.z3(s2, s3));
                        }
                    }
                    break;
                }
        }
    }

    @Override // zz1
    public final int j() {
        return 0;
    }

    @Override // fd2
    public final boolean j1() {
        return false;
    }

    @Override // zz1
    public final TLRPC.Peer k() {
        return null;
    }

    @Override // fd2
    public final boolean k0(ld2 ld2Var, boolean z) {
        return false;
    }

    @Override // fd2
    public final /* synthetic */ boolean k1(e97 e97Var) {
        return cq1.a(e97Var);
    }

    @Override // fd2
    public final boolean k2(int i) {
        return false;
    }

    @Override // fd2
    public final boolean l1(ld2 ld2Var, int i) {
        return false;
    }

    @Override // fd2
    public final boolean l2(ld2 ld2Var, e97 e97Var) {
        return false;
    }

    @Override // zl0
    public final int m0() {
        return 0;
    }

    @Override // zl0
    public final float n1() {
        return 0.0f;
    }

    @Override // fd2
    public final ntb n2() {
        return null;
    }

    @Override // fd2
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // g40
    public final int p1(int i, int i2, int i3) {
        switch (this.a) {
            case 17:
                return (i2 == 6 ? g40.l : i2 > i3 ? g40.i : i2 < i3 ? g40.j : g40.k).p1(i, i2, i3);
            default:
                return (i / i2) * i3;
        }
    }

    @Override // zl0
    public final int q1() {
        return 0;
    }

    @Override // fd2
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // fd2
    public final String t(long j) {
        return null;
    }

    @Override // zl0
    public final int t1() {
        return 0;
    }

    @Override // sia
    public final bia u0(fcf fcfVar, JSONObject jSONObject) {
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        e40 e40Var = jSONObject.has("session") ? new e40(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8)) : new e40(new JSONObject().optInt("max_custom_exception_events", 8));
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        return new bia(jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : (optInt * 1000) + System.currentTimeMillis(), e40Var, new i10(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false)), optDouble, optDouble2, optInt2);
    }

    @Override // fd2
    public final boolean v0(ld2 ld2Var) {
        return false;
    }

    @Override // fd2
    public final void v1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l11.u(ld2Var.getContext(), str);
    }

    @Override // zl0
    public final int w0() {
        return 352321535;
    }

    @Override // zz1
    public final TLRPC.TL_channels_sendAsPeers x() {
        return null;
    }

    @Override // zl0
    public final float x0() {
        return -1.0f;
    }

    @Override // fd2
    public final boolean x1() {
        return false;
    }

    @Override // fd2
    public final boolean y0(long j) {
        return false;
    }

    @Override // pce
    public final Object zza() {
        throw new IllegalStateException();
    }

    public /* synthetic */ gl2(byte b2) {
        this.a = b2;
    }

    @Override // fd2
    public final void A1() {
    }

    @Override // zz1
    public final void B() {
    }

    @Override // zz1
    public final void D1() {
    }

    @Override // zz1
    public final void I() {
    }

    @Override // zz1
    public final void I1() {
    }

    @Override // zz1
    public final void L() {
    }

    @Override // zz1
    public final void M0() {
    }

    @Override // zz1
    public final void P1() {
    }

    @Override // fd2
    public final void R0() {
    }

    @Override // zz1
    public final void R1() {
    }

    @Override // zz1
    public final void V0() {
    }

    @Override // zz1
    public final void W0() {
    }

    @Override // zz1
    public final void Y0() {
    }

    @Override // zz1
    public final void c() {
    }

    @Override // fd2
    public final void d() {
    }

    @Override // zz1
    public final void e() {
    }

    @Override // zz1
    public final void e0() {
    }

    @Override // zz1
    public final void e1() {
    }

    @Override // fd2
    public final void e2() {
    }

    @Override // zz1
    public final void f0() {
    }

    @Override // fd2
    public final void h() {
    }

    @Override // zz1
    public final void h1() {
    }

    @Override // zz1
    public final void m() {
    }

    @Override // fd2
    public final void m2() {
    }

    @Override // zz1
    public final void p0() {
    }

    @Override // zz1
    public final void q() {
    }

    @Override // fd2
    public final void r() {
    }

    @Override // fd2
    public final void r0() {
    }

    @Override // zz1
    public final void v() {
    }

    @Override // zz1
    public final void y1() {
    }

    @Override // fd2
    public final void A(ld2 ld2Var) {
    }

    @Override // zz1
    public final void C(boolean z) {
    }

    @Override // zz1
    public final void C1(int i) {
    }

    @Override // fd2
    public final void D0(ld2 ld2Var) {
    }

    @Override // zz1
    public final void E1(boolean z) {
    }

    @Override // fd2
    public final void G(ld2 ld2Var) {
    }

    @Override // fd2
    public final void H1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void J1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void K0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void O0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void O1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void P(ld2 ld2Var) {
    }

    @Override // fd2
    public final void R(ld2 ld2Var) {
    }

    @Override // fd2
    public final void T(e97 e97Var) {
    }

    @Override // fd2
    public final void T0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void X0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void Y(int i) {
    }

    @Override // fd2
    public final void Z0(ld2 ld2Var) {
    }

    @Override // b40
    public final void a(String str) {
    }

    @Override // zz1
    public final void c1(CharSequence charSequence) {
    }

    @Override // fd2
    public final void d0(e97 e97Var) {
    }

    @Override // fd2
    public final void g0(String str) {
    }

    @Override // fd2
    public final void g2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void i1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void j0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void l(ld2 ld2Var) {
    }

    @Override // zz1
    public final void n(float f2) {
    }

    @Override // zz1
    public final void o(boolean z) {
    }

    @Override // fd2
    public final void o1(b97 b97Var) {
    }

    @Override // fd2
    public final void o2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void w1(ld2 ld2Var) {
    }

    @Override // zz1
    public final void z0(int i) {
    }

    @Override // fd2
    public final void B0(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void J0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void L1(String str, String str2) {
    }

    @Override // fd2
    public final void N1(ld2 ld2Var, z98 z98Var) {
    }

    @Override // fd2
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // fd2
    public final void V1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // fd2
    public final void h0(ld2 ld2Var, int i) {
    }

    @Override // fd2
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void m1(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void r1(ld2 ld2Var, int i) {
    }

    @Override // b40
    public final void s(String str, Throwable th) {
    }

    @Override // fd2
    public final void t0(ld2 ld2Var, long j) {
    }

    @Override // zz1
    public final void y(float f2, int i) {
    }

    @Override // fd2
    public final void z1(ld2 ld2Var, gr0 gr0Var) {
    }

    @Override // fd2
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // fd2
    public final void G1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    @Override // zz1
    public final void I0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void L0(ld2 ld2Var, float f2, float f3) {
    }

    @Override // fd2
    public final void M(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // zz1
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // fd2
    public final void b2(ld2 ld2Var, float f2, float f3) {
    }

    @Override // fd2
    public final void g1(ld2 ld2Var, float f2, float f3) {
    }

    @Override // fd2
    public final void j2(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void n0(ld2 ld2Var, int i, int i2) {
    }

    @Override // fd2
    public final void s1(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void u(ld2 ld2Var, float f2, float f3) {
    }

    @Override // fd2
    public final void W(ld2 ld2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // fd2
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // fd2
    public final void q0(ld2 ld2Var, float f2, float f3, boolean z) {
    }

    @Override // fd2
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // fd2
    public final void H(ld2 ld2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // fd2
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // fd2
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // zz1
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // zz1
    public final void F1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    @Override // fd2
    public final void U1(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // fd2
    public final void u1(e97 e97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
