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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pl2 implements sz2, m8d, ts2, nde, kbc, l40, i02, q40, e59, pd2, hv5, w29, im0, yja, l43 {
    public final /* synthetic */ byte a;
    public static final /* synthetic */ pl2 b = new pl2(1);
    public static final String[] c = new String[0];
    public static final pl2 d = new pl2(3);
    public static final /* synthetic */ pl2 e = new pl2(4);
    public static final /* synthetic */ pl2 f = new pl2(5);
    public static final pl2 h = new pl2(6);
    public static final pl2 n = new pl2(7);
    public static final pl2 r = new pl2(8);
    public static final pl2 s = new pl2(9);
    public static final pl2 w = new pl2(10);
    public static final pl2 x = new pl2(11);
    public static final pl2 y = new pl2(12);
    public static final /* synthetic */ pl2 E = new pl2(13);

    public pl2() {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static nz2 c2(Editable editable, int i) {
        nz2[] nz2VarArr = (nz2[]) editable.getSpans(0, editable.length(), nz2.class);
        if (nz2VarArr.length == 0) {
            return null;
        }
        for (int length = nz2VarArr.length; length > 0; length--) {
            int i2 = length - 1;
            if (editable.getSpanFlags(nz2VarArr[i2]) == 17) {
                nz2 nz2Var = nz2VarArr[i2];
                if (nz2Var.a == i) {
                    return nz2Var;
                }
            }
        }
        return null;
    }

    public static boolean d2(boolean z, String str, Editable editable, Attributes attributes) {
        byte b2;
        Object obj = null;
        boolean z2 = false;
        if (str.startsWith("animated-emoji")) {
            if (z) {
                String a = mz2.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new bn(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), bn.class);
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
                Object obj2 = (bn) obj;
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
                editable.setSpan(new nz2(0), editable.length(), editable.length(), 17);
                return true;
            }
            Object c2 = c2(editable, 0);
            if (c2 != null) {
                int spanStart2 = editable.getSpanStart(c2);
                editable.removeSpan(c2);
                if (spanStart2 != editable.length()) {
                    editable.setSpan(c2, spanStart2, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        }
        if (str.equals("pre")) {
            if (z) {
                String a2 = mz2.a("language", attributes);
                if (a2 == null) {
                    a2 = mz2.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = mz2.a("lng", attributes);
                }
                editable.setSpan(new nz2(a2), editable.length(), editable.length(), 17);
                return true;
            }
            Object c22 = c2(editable, 1);
            if (c22 != null) {
                int spanStart3 = editable.getSpanStart(c22);
                editable.removeSpan(c22);
                if (spanStart3 != editable.length()) {
                    editable.setSpan(c22, spanStart3, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        }
        if (!str.equals("blockquote")) {
            if (str.equals("details")) {
                if (z) {
                    editable.setSpan(new nz2(3), editable.length(), editable.length(), 17);
                    return true;
                }
                Object c23 = c2(editable, 3);
                if (c23 != null) {
                    int spanStart4 = editable.getSpanStart(c23);
                    editable.removeSpan(c23);
                    if (spanStart4 != editable.length()) {
                        editable.setSpan(c23, spanStart4, editable.length(), 33);
                    }
                    return true;
                }
            }
            return false;
        }
        if (z) {
            String a3 = mz2.a("class", attributes);
            if (mz2.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                z2 = true;
            }
            editable.setSpan(new nz2(z2 ? 3 : 2), editable.length(), editable.length(), 17);
            return true;
        }
        nz2[] nz2VarArr = (nz2[]) editable.getSpans(0, editable.length(), nz2.class);
        for (int length2 = nz2VarArr.length - 1; length2 >= 0; length2--) {
            nz2 nz2Var = nz2VarArr[length2];
            if (editable.getSpanFlags(nz2Var) == 17 && ((b2 = nz2Var.a) == 2 || b2 == 3)) {
                obj = nz2Var;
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

    @Override // w29
    public final void C() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // im0
    public final int C0() {
        return 352321535;
    }

    @Override // pd2
    public final boolean C1(bn bnVar) {
        return false;
    }

    @Override // pd2
    public final boolean D(vd2 vd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // i02
    public final int E0() {
        return 0;
    }

    @Override // im0
    public final int E1() {
        return 0;
    }

    @Override // i02
    public final TL_stories.StoryItem F0() {
        return null;
    }

    @Override // im0
    public final float G0() {
        return -1.0f;
    }

    @Override // pd2
    public final boolean H0(vd2 vd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // i02
    public final zv1 I() {
        return null;
    }

    @Override // im0
    public final float I0() {
        return -1.0f;
    }

    @Override // pd2
    public final boolean J() {
        return false;
    }

    @Override // pd2
    public final em8 K1() {
        return null;
    }

    @Override // i02
    public final boolean L0(long j) {
        return false;
    }

    @Override // pd2
    public final boolean M() {
        return false;
    }

    @Override // pd2
    public final boolean M1(long j) {
        return false;
    }

    @Override // pd2
    public final int N() {
        return 0;
    }

    @Override // pd2
    public final String N0(vd2 vd2Var) {
        return null;
    }

    @Override // pd2
    public final int P(vd2 vd2Var) {
        return 0;
    }

    @Override // m8d
    public final String[] P0() {
        return c;
    }

    @Override // i02
    public final boolean Q0() {
        return false;
    }

    @Override // pd2
    public final tw1 R() {
        return null;
    }

    @Override // pd2
    public final boolean R0(vd2 vd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // pd2
    public final boolean S1(pa7 pa7Var) {
        return true;
    }

    @Override // hv5
    public final gv5 T1(kt4 kt4Var) {
        return new iv5(kt4Var);
    }

    @Override // im0
    public final int U() {
        return 872415231;
    }

    @Override // i02
    public final boolean V0() {
        return false;
    }

    @Override // pd2
    public final boolean W1(vd2 vd2Var, TLRPC.User user) {
        return false;
    }

    @Override // pd2
    public final boolean X1(vd2 vd2Var) {
        return false;
    }

    @Override // pd2
    public final boolean Y() {
        return false;
    }

    @Override // pd2
    public final CharacterStyle Z(vd2 vd2Var) {
        return null;
    }

    @Override // im0
    public final int Z1() {
        return 1711276032;
    }

    @Override // i02
    public final boolean a0() {
        return true;
    }

    @Override // kbc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // pd2
    public final boolean b() {
        return false;
    }

    @Override // pd2
    public final boolean c0() {
        return false;
    }

    @Override // m8d
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // i02
    public final boolean e() {
        return false;
    }

    @Override // ts2
    public final Object e0(ao2 ao2Var) {
        return new cvd((h7e) ao2Var.a(h7e.class), (z74) ao2Var.a(z74.class));
    }

    @Override // pd2
    public final boolean f() {
        return true;
    }

    @Override // i02
    public final boolean g1() {
        return false;
    }

    @Override // f59
    public final Object get() {
        return mlc.a;
    }

    @Override // m8d
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // w29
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

    @Override // i02
    public final int i() {
        return 0;
    }

    @Override // i02
    public final TLRPC.Peer j() {
        return null;
    }

    @Override // pd2
    public final boolean j2(int i) {
        return false;
    }

    @Override // pd2
    public final boolean k0(vd2 vd2Var, boolean z) {
        return false;
    }

    @Override // pd2
    public final boolean k2(vd2 vd2Var, pa7 pa7Var) {
        return false;
    }

    @Override // pd2
    public final boolean l1() {
        return false;
    }

    @Override // pd2
    public final /* synthetic */ boolean m1(pa7 pa7Var) {
        return nq1.a(pa7Var);
    }

    @Override // pd2
    public final qub m2() {
        return null;
    }

    @Override // pd2
    public final boolean n1(vd2 vd2Var, int i) {
        return false;
    }

    @Override // pd2
    public final boolean o0(vd2 vd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // im0
    public final int p0() {
        return 0;
    }

    @Override // im0
    public final float q1() {
        return 0.0f;
    }

    @Override // im0
    public final int r1() {
        return 0;
    }

    @Override // pd2
    public final boolean s0(vd2 vd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // pd2
    public final String t(long j) {
        return null;
    }

    @Override // q40
    public final void v0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        switch (this.a) {
            case 17:
                (i == 6 ? q40.l : i > i2 ? q40.i : i < i2 ? q40.j : q40.k).v0(shortBuffer, i, shortBuffer2, i2);
                break;
            default:
                if (i2 != 1 && i2 != 2) {
                    jh6.j("Output must be 2 or 1 channels");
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
                            shortBuffer2.put(egf.w3(s2, s3));
                        }
                    }
                    break;
                }
        }
    }

    @Override // i02
    public final TLRPC.TL_channels_sendAsPeers w() {
        return null;
    }

    @Override // pd2
    public final boolean w0(vd2 vd2Var) {
        return false;
    }

    @Override // pd2
    public final void w1(vd2 vd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(vd2Var.getContext(), str);
    }

    @Override // pd2
    public final boolean y0(long j) {
        return false;
    }

    @Override // pd2
    public final boolean y1() {
        return false;
    }

    @Override // yja
    public final hja z0(edf edfVar, JSONObject jSONObject) {
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        o40 o40Var = jSONObject.has("session") ? new o40(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8)) : new o40(new JSONObject().optInt("max_custom_exception_events", 8));
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        return new hja(jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : (optInt * 1000) + System.currentTimeMillis(), o40Var, new s10(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false)), optDouble, optDouble2, optInt2);
    }

    @Override // q40
    public final int z1(int i, int i2, int i3) {
        switch (this.a) {
            case 17:
                return (i2 == 6 ? q40.l : i2 > i3 ? q40.i : i2 < i3 ? q40.j : q40.k).z1(i, i2, i3);
            default:
                return (i / i2) * i3;
        }
    }

    @Override // nde
    public final Object zza() {
        throw new IllegalStateException();
    }

    public /* synthetic */ pl2(byte b2) {
        this.a = b2;
    }

    @Override // i02
    public final void A() {
    }

    @Override // pd2
    public final void B1() {
    }

    @Override // i02
    public final void D1() {
    }

    @Override // i02
    public final void H() {
    }

    @Override // i02
    public final void I1() {
    }

    @Override // i02
    public final void K() {
    }

    @Override // i02
    public final void R1() {
    }

    @Override // pd2
    public final void S0() {
    }

    @Override // i02
    public final void U0() {
    }

    @Override // i02
    public final void Y0() {
    }

    @Override // i02
    public final void Y1() {
    }

    @Override // i02
    public final void Z0() {
    }

    @Override // i02
    public final void a2() {
    }

    @Override // i02
    public final void b1() {
    }

    @Override // i02
    public final void c() {
    }

    @Override // i02
    public final void d() {
    }

    @Override // pd2
    public final void e2() {
    }

    @Override // pd2
    public final void g() {
    }

    @Override // i02
    public final void i0() {
    }

    @Override // i02
    public final void k1() {
    }

    @Override // i02
    public final void l() {
    }

    @Override // pd2
    public final void l2() {
    }

    @Override // i02
    public final void m0() {
    }

    @Override // i02
    public final void p() {
    }

    @Override // pd2
    public final void q() {
    }

    @Override // pd2
    public final void r0() {
    }

    @Override // i02
    public final void s() {
    }

    @Override // i02
    public final void s1() {
    }

    @Override // i02
    public final void x0() {
    }

    @Override // i02
    public final void A0(int i) {
    }

    @Override // i02
    public final void B(boolean z) {
    }

    @Override // pd2
    public final void D0(vd2 vd2Var) {
    }

    @Override // pd2
    public final void F(vd2 vd2Var) {
    }

    @Override // i02
    public final void F1(int i) {
    }

    @Override // pd2
    public final void H1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void J1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void K0(vd2 vd2Var) {
    }

    @Override // pd2
    public final void O(vd2 vd2Var) {
    }

    @Override // pd2
    public final void O0(vd2 vd2Var) {
    }

    @Override // pd2
    public final void O1(vd2 vd2Var) {
    }

    @Override // i02
    public final void P1(boolean z) {
    }

    @Override // pd2
    public final void Q(vd2 vd2Var) {
    }

    @Override // pd2
    public final void S(pa7 pa7Var) {
    }

    @Override // pd2
    public final void W0(vd2 vd2Var) {
    }

    @Override // pd2
    public final void X(int i) {
    }

    @Override // l40
    public final void a(String str) {
    }

    @Override // pd2
    public final void a1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void c1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void d0(pa7 pa7Var) {
    }

    @Override // i02
    public final void f1(CharSequence charSequence) {
    }

    @Override // pd2
    public final void f2(vd2 vd2Var) {
    }

    @Override // pd2
    public final void g0(String str) {
    }

    @Override // pd2
    public final void j0(vd2 vd2Var) {
    }

    @Override // pd2
    public final void j1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void k(vd2 vd2Var) {
    }

    @Override // i02
    public final void n(float f2) {
    }

    @Override // pd2
    public final void n2(vd2 vd2Var) {
    }

    @Override // i02
    public final void o(boolean z) {
    }

    @Override // pd2
    public final void p1(ma7 ma7Var) {
    }

    @Override // pd2
    public final void x1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void z(vd2 vd2Var) {
    }

    @Override // pd2
    public final void A1(vd2 vd2Var, qr0 qr0Var) {
    }

    @Override // pd2
    public final void B0(vd2 vd2Var, boolean z) {
    }

    @Override // pd2
    public final void J0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // pd2
    public final void L1(String str, String str2) {
    }

    @Override // pd2
    public final void N1(vd2 vd2Var, lb8 lb8Var) {
    }

    @Override // pd2
    public final void T(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // pd2
    public final void V1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // pd2
    public final void h0(vd2 vd2Var, int i) {
    }

    @Override // pd2
    public final void l0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // pd2
    public final void o1(vd2 vd2Var, boolean z) {
    }

    @Override // l40
    public final void r(String str, Throwable th) {
    }

    @Override // pd2
    public final void t1(vd2 vd2Var, int i) {
    }

    @Override // pd2
    public final void u0(vd2 vd2Var, long j) {
    }

    @Override // i02
    public final void x(float f2, int i) {
    }

    @Override // pd2
    public final void E(vd2 vd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // pd2
    public final void G1(vd2 vd2Var, TLObject tLObject, boolean z) {
    }

    @Override // pd2
    public final void L(vd2 vd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // pd2
    public final void M0(vd2 vd2Var, float f2, float f3) {
    }

    @Override // i02
    public final void T0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // pd2
    public final void b2(vd2 vd2Var, float f2, float f3) {
    }

    @Override // i02
    public final void d1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // pd2
    public final void i1(vd2 vd2Var, float f2, float f3) {
    }

    @Override // pd2
    public final void i2(vd2 vd2Var, boolean z, boolean z2) {
    }

    @Override // pd2
    public final void n0(vd2 vd2Var, int i, int i2) {
    }

    @Override // pd2
    public final void u(vd2 vd2Var, float f2, float f3) {
    }

    @Override // pd2
    public final void u1(vd2 vd2Var, boolean z, boolean z2) {
    }

    @Override // pd2
    public final void V(vd2 vd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // pd2
    public final void m(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // pd2
    public final void q0(vd2 vd2Var, float f2, float f3, boolean z) {
    }

    @Override // pd2
    public final void y(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // pd2
    public final void G(vd2 vd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // pd2
    public final void X0(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // pd2
    public final void e1(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // i02
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // i02
    public final void Q1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    @Override // pd2
    public final void U1(vd2 vd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // pd2
    public final void v1(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
