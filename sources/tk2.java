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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class tk2 implements py2, y4d, wr2, bae, d8c, n30, mz1, s30, m19, sc2, ts5, fz8, ml0, wga, h33 {
    public final /* synthetic */ byte a;
    public static final /* synthetic */ tk2 b = new tk2(1);
    public static final String[] c = new String[0];
    public static final tk2 d = new tk2(3);
    public static final /* synthetic */ tk2 e = new tk2(4);
    public static final /* synthetic */ tk2 f = new tk2(5);
    public static final tk2 h = new tk2(6);
    public static final tk2 n = new tk2(7);
    public static final tk2 r = new tk2(8);
    public static final tk2 s = new tk2(9);
    public static final tk2 w = new tk2(10);
    public static final tk2 x = new tk2(11);
    public static final tk2 y = new tk2(12);
    public static final /* synthetic */ tk2 E = new tk2(13);

    public tk2() {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static ky2 S1(Editable editable, int i) {
        ky2[] ky2VarArr = (ky2[]) editable.getSpans(0, editable.length(), ky2.class);
        if (ky2VarArr.length == 0) {
            return null;
        }
        for (int length = ky2VarArr.length; length > 0; length--) {
            int i2 = length - 1;
            if (editable.getSpanFlags(ky2VarArr[i2]) == 17) {
                ky2 ky2Var = ky2VarArr[i2];
                if (ky2Var.a == i) {
                    return ky2Var;
                }
            }
        }
        return null;
    }

    public static boolean T1(boolean z, String str, Editable editable, Attributes attributes) {
        byte b2;
        Object obj = null;
        boolean z2 = false;
        if (str.startsWith("animated-emoji")) {
            if (z) {
                String a = jy2.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new gm(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), gm.class);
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
                Object obj2 = (gm) obj;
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
                editable.setSpan(new ky2(0), editable.length(), editable.length(), 17);
                return true;
            }
            Object S1 = S1(editable, 0);
            if (S1 != null) {
                int spanStart2 = editable.getSpanStart(S1);
                editable.removeSpan(S1);
                if (spanStart2 != editable.length()) {
                    editable.setSpan(S1, spanStart2, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        }
        if (str.equals("pre")) {
            if (z) {
                String a2 = jy2.a("language", attributes);
                if (a2 == null) {
                    a2 = jy2.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = jy2.a("lng", attributes);
                }
                editable.setSpan(new ky2(a2), editable.length(), editable.length(), 17);
                return true;
            }
            Object S12 = S1(editable, 1);
            if (S12 != null) {
                int spanStart3 = editable.getSpanStart(S12);
                editable.removeSpan(S12);
                if (spanStart3 != editable.length()) {
                    editable.setSpan(S12, spanStart3, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        }
        if (!str.equals("blockquote")) {
            if (str.equals("details")) {
                if (z) {
                    editable.setSpan(new ky2(3), editable.length(), editable.length(), 17);
                    return true;
                }
                Object S13 = S1(editable, 3);
                if (S13 != null) {
                    int spanStart4 = editable.getSpanStart(S13);
                    editable.removeSpan(S13);
                    if (spanStart4 != editable.length()) {
                        editable.setSpan(S13, spanStart4, editable.length(), 33);
                    }
                    return true;
                }
            }
            return false;
        }
        if (z) {
            String a3 = jy2.a("class", attributes);
            if (jy2.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                z2 = true;
            }
            editable.setSpan(new ky2(z2 ? 3 : 2), editable.length(), editable.length(), 17);
            return true;
        }
        ky2[] ky2VarArr = (ky2[]) editable.getSpans(0, editable.length(), ky2.class);
        for (int length2 = ky2VarArr.length - 1; length2 >= 0; length2--) {
            ky2 ky2Var = ky2VarArr[length2];
            if (editable.getSpanFlags(ky2Var) == 17 && ((b2 = ky2Var.a) == 2 || b2 == 3)) {
                obj = ky2Var;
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

    @Override // sc2
    public final boolean A0(long j) {
        return false;
    }

    @Override // mz1
    public final int B0() {
        return 0;
    }

    @Override // mz1
    public final TL_stories.StoryItem C0() {
        return null;
    }

    @Override // fz8
    public final void D() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // sc2
    public final boolean D1(gm gmVar) {
        return false;
    }

    @Override // sc2
    public final boolean E(yc2 yc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // mz1
    public final boolean E0(long j) {
        return false;
    }

    @Override // mz1
    public final boolean G0() {
        return false;
    }

    @Override // mz1
    public final dv1 J() {
        return null;
    }

    @Override // sc2
    public final boolean J0(yc2 yc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // sc2
    public final boolean K() {
        return false;
    }

    @Override // mz1
    public final boolean K0() {
        return false;
    }

    @Override // ml0
    public final int K1() {
        return 1711276032;
    }

    @Override // sc2
    public final si8 M1() {
        return null;
    }

    @Override // sc2
    public final boolean N() {
        return false;
    }

    @Override // sc2
    public final int O() {
        return 0;
    }

    @Override // sc2
    public final boolean O1(long j) {
        return false;
    }

    @Override // sc2
    public final String P0(yc2 yc2Var) {
        return null;
    }

    @Override // sc2
    public final int Q(yc2 yc2Var) {
        return 0;
    }

    @Override // y4d
    public final String[] R0() {
        return c;
    }

    @Override // sc2
    public final xv1 S() {
        return null;
    }

    @Override // sc2
    public final boolean S0(yc2 yc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // sc2
    public final boolean U1(z77 z77Var) {
        return true;
    }

    @Override // ml0
    public final int V() {
        return 872415231;
    }

    @Override // wr2
    public final Object X(dn2 dn2Var) {
        return new qrd((u3e) dn2Var.a(u3e.class), (w64) dn2Var.a(w64.class));
    }

    @Override // sc2
    public final boolean Y1(yc2 yc2Var, TLRPC.User user) {
        return false;
    }

    @Override // sc2
    public final boolean Z() {
        return false;
    }

    @Override // sc2
    public final boolean Z1(yc2 yc2Var) {
        return false;
    }

    @Override // sc2
    public final CharacterStyle a0(yc2 yc2Var) {
        return null;
    }

    @Override // d8c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // sc2
    public final boolean b() {
        return false;
    }

    @Override // mz1
    public final boolean b0() {
        return true;
    }

    @Override // y4d
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // sc2
    public final boolean d0() {
        return false;
    }

    @Override // mz1
    public final boolean d1() {
        return false;
    }

    @Override // fz8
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

    @Override // ts5
    public final ss5 f1(zo4 zo4Var) {
        return new us5(zo4Var);
    }

    @Override // sc2
    public final boolean g() {
        return true;
    }

    @Override // ml0
    public final int g0() {
        return 0;
    }

    @Override // ml0
    public final float g1() {
        return 0.0f;
    }

    @Override // n19
    public final Object get() {
        return bic.a;
    }

    @Override // y4d
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // ml0
    public final int h1() {
        return 0;
    }

    @Override // mz1
    public final boolean i() {
        return false;
    }

    @Override // mz1
    public final int j() {
        return 0;
    }

    @Override // s30
    public final void j0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        switch (this.a) {
            case 17:
                (i == 6 ? s30.l : i > i2 ? s30.i : i < i2 ? s30.j : s30.k).j0(shortBuffer, i, shortBuffer2, i2);
                break;
            default:
                if (i2 != 1 && i2 != 2) {
                    te6.i("Output must be 2 or 1 channels");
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
                            shortBuffer2.put(rcf.z3(s2, s3));
                        }
                    }
                    break;
                }
        }
    }

    @Override // mz1
    public final TLRPC.Peer k() {
        return null;
    }

    @Override // sc2
    public final boolean l0(yc2 yc2Var, boolean z) {
        return false;
    }

    @Override // sc2
    public final boolean l1() {
        return false;
    }

    @Override // sc2
    public final /* synthetic */ boolean m1(z77 z77Var) {
        return pp1.a(z77Var);
    }

    @Override // sc2
    public final boolean m2(int i) {
        return false;
    }

    @Override // sc2
    public final boolean n1(yc2 yc2Var, int i) {
        return false;
    }

    @Override // sc2
    public final boolean n2(yc2 yc2Var, z77 z77Var) {
        return false;
    }

    @Override // sc2
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // s30
    public final int p1(int i, int i2, int i3) {
        switch (this.a) {
            case 17:
                return (i2 == 6 ? s30.l : i2 > i3 ? s30.i : i2 < i3 ? s30.j : s30.k).p1(i, i2, i3);
            default:
                return (i / i2) * i3;
        }
    }

    @Override // sc2
    public final hrb p2() {
        return null;
    }

    @Override // wga
    public final fga q0(r9f r9fVar, JSONObject jSONObject) {
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        q30 q30Var = jSONObject.has("session") ? new q30(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8)) : new q30(new JSONObject().optInt("max_custom_exception_events", 8));
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        return new fga(jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : (optInt * 1000) + System.currentTimeMillis(), q30Var, new u00(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false)), optDouble, optDouble2, optInt2);
    }

    @Override // ml0
    public final int r1() {
        return 0;
    }

    @Override // sc2
    public final String t(long j) {
        return null;
    }

    @Override // sc2
    public final boolean t0(yc2 yc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // ml0
    public final int u0() {
        return 352321535;
    }

    @Override // ml0
    public final float w0() {
        return -1.0f;
    }

    @Override // mz1
    public final TLRPC.TL_channels_sendAsPeers x() {
        return null;
    }

    @Override // sc2
    public final boolean x0(yc2 yc2Var) {
        return false;
    }

    @Override // sc2
    public final void x1(yc2 yc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        y01.u(yc2Var.getContext(), str);
    }

    @Override // ml0
    public final float y0() {
        return -1.0f;
    }

    @Override // sc2
    public final boolean z1() {
        return false;
    }

    @Override // bae
    public final Object zza() {
        throw new IllegalStateException();
    }

    public /* synthetic */ tk2(byte b2) {
        this.a = b2;
    }

    @Override // mz1
    public final void A1() {
    }

    @Override // mz1
    public final void B() {
    }

    @Override // sc2
    public final void C1() {
    }

    @Override // mz1
    public final void G1() {
    }

    @Override // mz1
    public final void H1() {
    }

    @Override // mz1
    public final void I() {
    }

    @Override // mz1
    public final void I0() {
    }

    @Override // mz1
    public final void L() {
    }

    @Override // mz1
    public final void O0() {
    }

    @Override // mz1
    public final void R1() {
    }

    @Override // sc2
    public final void T0() {
    }

    @Override // mz1
    public final void W0() {
    }

    @Override // mz1
    public final void Y0() {
    }

    @Override // mz1
    public final void a() {
    }

    @Override // mz1
    public final void c0() {
    }

    @Override // sc2
    public final void d() {
    }

    @Override // mz1
    public final void e() {
    }

    @Override // mz1
    public final void e1() {
    }

    @Override // mz1
    public final void f0() {
    }

    @Override // sc2
    public final void g2() {
    }

    @Override // sc2
    public final void h() {
    }

    @Override // mz1
    public final void j1() {
    }

    @Override // mz1
    public final void n() {
    }

    @Override // mz1
    public final void n0() {
    }

    @Override // sc2
    public final void o2() {
    }

    @Override // sc2
    public final void q() {
    }

    @Override // mz1
    public final void r() {
    }

    @Override // sc2
    public final void s0() {
    }

    @Override // mz1
    public final void s1() {
    }

    @Override // mz1
    public final void v() {
    }

    @Override // sc2
    public final void A(yc2 yc2Var) {
    }

    @Override // mz1
    public final void C(boolean z) {
    }

    @Override // mz1
    public final void E1(boolean z) {
    }

    @Override // sc2
    public final void F0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void G(yc2 yc2Var) {
    }

    @Override // sc2
    public final void J1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void L1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void M0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void P(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Q0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Q1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void R(yc2 yc2Var) {
    }

    @Override // sc2
    public final void T(z77 z77Var) {
    }

    @Override // sc2
    public final void U0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void X0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Y(int i) {
    }

    @Override // sc2
    public final void Z0(yc2 yc2Var) {
    }

    @Override // n30
    public final void c(String str) {
    }

    @Override // mz1
    public final void c1(CharSequence charSequence) {
    }

    @Override // sc2
    public final void e0(z77 z77Var) {
    }

    @Override // sc2
    public final void h0(String str) {
    }

    @Override // sc2
    public final void i2(yc2 yc2Var) {
    }

    @Override // sc2
    public final void k0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void k1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void l(yc2 yc2Var) {
    }

    @Override // mz1
    public final void o(float f2) {
    }

    @Override // mz1
    public final void p(boolean z) {
    }

    @Override // sc2
    public final void q1(w77 w77Var) {
    }

    @Override // sc2
    public final void q2(yc2 yc2Var) {
    }

    @Override // mz1
    public final void v1(int i) {
    }

    @Override // sc2
    public final void y1(yc2 yc2Var) {
    }

    @Override // mz1
    public final void z0(int i) {
    }

    @Override // sc2
    public final void B1(yc2 yc2Var, tq0 tq0Var) {
    }

    @Override // sc2
    public final void D0(yc2 yc2Var, boolean z) {
    }

    @Override // sc2
    public final void L0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sc2
    public final void N1(String str, String str2) {
    }

    @Override // sc2
    public final void P1(yc2 yc2Var, b88 b88Var) {
    }

    @Override // sc2
    public final void U(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // sc2
    public final void X1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // sc2
    public final void i0(yc2 yc2Var, int i) {
    }

    @Override // sc2
    public final void m0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sc2
    public final void o1(yc2 yc2Var, boolean z) {
    }

    @Override // n30
    public final void s(String str, Throwable th) {
    }

    @Override // sc2
    public final void t1(yc2 yc2Var, int i) {
    }

    @Override // sc2
    public final void v0(yc2 yc2Var, long j) {
    }

    @Override // mz1
    public final void y(float f2, int i) {
    }

    @Override // sc2
    public final void F(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // mz1
    public final void H0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // sc2
    public final void I1(yc2 yc2Var, TLObject tLObject, boolean z) {
    }

    @Override // sc2
    public final void M(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // sc2
    public final void N0(yc2 yc2Var, float f2, float f3) {
    }

    @Override // mz1
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // sc2
    public final void d2(yc2 yc2Var, float f2, float f3) {
    }

    @Override // sc2
    public final void i1(yc2 yc2Var, float f2, float f3) {
    }

    @Override // sc2
    public final void l2(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override // sc2
    public final void o0(yc2 yc2Var, int i, int i2) {
    }

    @Override // sc2
    public final void u(yc2 yc2Var, float f2, float f3) {
    }

    @Override // sc2
    public final void u1(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override // sc2
    public final void W(yc2 yc2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // sc2
    public final void m(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // sc2
    public final void r0(yc2 yc2Var, float f2, float f3, boolean z) {
    }

    @Override // sc2
    public final void z(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // sc2
    public final void H(yc2 yc2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // sc2
    public final void V0(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // sc2
    public final void b1(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // mz1
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // mz1
    public final void F1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    @Override // sc2
    public final void W1(yc2 yc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // sc2
    public final void w1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
