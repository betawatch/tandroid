// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.GeolocationPermissions;
import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.IDN;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tlgen.TLMethod_bots_canSendMessage;
import org.telegram.tlgen.TLMethod_bots_checkDownloadFileParams;
import org.telegram.tlgen.TLMethod_bots_getRequestedWebViewButton;
import org.telegram.tlgen.TLMethod_bots_invokeWebViewCustomMethod;
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class my0 extends FrameLayout implements f38, e8c {
    public static boolean U0 = true;
    public static int V0;
    public static HashMap W0;
    public int A0;
    public boolean B0;
    public boolean C0;
    public float D0;
    public int E0;
    public boolean F0;
    public int G0;
    public int H;
    public Runnable H0;
    public int I;
    public boolean I0;
    public String J;
    public ind J0;
    public String K;
    public String K0;
    public int L;
    public final Rect L0;
    public int M;
    public int M0;
    public String N;
    public jy0 N0;
    public String O;
    public final xw0 O0;
    public String P;
    public int P0;
    public int Q;
    public int Q0;
    public boolean R;
    public long R0;
    public boolean S;
    public final int S0;
    public long T;
    public hyc T0;
    public long U;
    public boolean V;
    public boolean W;
    public hy0 a;
    public boolean a0;
    public String b;
    public TLRPC.User b0;
    public px0 c;
    public o57 c0;
    public ly0 d;
    public Activity d0;
    public final h8c e;
    public boolean e0;
    public final TextView f;
    public String f0;
    public ef g0;
    public boolean h;
    public int h0;
    public long i0;
    public long j0;
    public ld1 k0;
    public boolean l0;
    public String m0;
    public final jh1 n;
    public tr0 n0;
    public st0 o0;
    public ls0 p0;
    public kw0 q0;
    public q0c r;
    public kw0 r0;
    public final ge0 s;
    public final boolean s0;
    public int t0;
    public boolean u0;
    public BotWebViewContainer$BotWebViewProxy v0;
    public boolean w;
    public long w0;
    public oy2 x;
    public boolean x0;
    public ValueCallback y;
    public BotWebViewContainer$WebViewProxy y0;
    public hy0 z0;

    public my0(int i, h8c h8cVar, Context context, boolean z) {
        super(context);
        jh1 jh1Var = new jh1();
        this.n = jh1Var;
        int i2 = l8c.xi;
        this.H = h(i2);
        int i3 = l8c.Bi;
        this.I = h(i3);
        this.J = "";
        this.L = h(i2);
        this.M = h(i3);
        this.N = "";
        this.O = "";
        this.Q = hwc.w0;
        this.E0 = -1;
        this.L0 = new Rect(0, 0, 0, 0);
        this.M0 = 0;
        this.O0 = new xw0(this, (byte) 2);
        this.P0 = -1;
        this.Q0 = 0;
        int i4 = V0;
        V0 = i4 + 1;
        this.S0 = i4;
        this.s0 = z;
        this.e = h8cVar;
        e("created new webview container");
        if (context instanceof Activity) {
            this.d0 = (Activity) context;
        }
        jh1Var.k = false;
        jh1Var.b(i, j38.i2);
        ge0 ge0Var = new ge0(this, context);
        this.s = ge0Var;
        int h = h(l8c.tj);
        this.t0 = h;
        ge0Var.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
        ge0Var.getImageReceiver().V0 = true;
        addView(ge0Var, mgf.e(-1, -2, 48));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setText(xo6.M0(2131752856, null));
        n9c.X(textView, l8c.s6, h8cVar);
        textView.setTextSize(1, 15.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        int M = cn.M(16.0f);
        textView.setPadding(M, M, M, M);
        addView(textView, mgf.e(-1, -2, 17));
        setFocusable(false);
    }

    public static WebResourceResponse K(String str, String str2, Map map) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(m31.x(Uri.parse(str2), "https", null, Q(cn.L0(str2, false)), null)).openConnection();
            httpURLConnection.setRequestMethod(str);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            httpURLConnection.connect();
            return new WebResourceResponse(httpURLConnection.getContentType().split(";", 2)[0], httpURLConnection.getContentEncoding(), httpURLConnection.getInputStream());
        } catch (Exception e) {
            tk4.g(e, true);
            return null;
        }
    }

    public static String Q(String str) {
        try {
            str = IDN.toASCII(str, 1);
        } catch (Exception e) {
            tk4.g(e, true);
        }
        String[] split = str.split("\\.");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < split.length; i++) {
            if (i > 0) {
                sb.append("-d");
            }
            sb.append(split[i].replaceAll("\\-", "-h"));
        }
        sb.append(".");
        sb.append(pq7.v1(hwc.w0).r4.I2.f);
        return sb.toString();
    }

    public static String X(String str) {
        if (str == null) {
            return str;
        }
        if (!n(Uri.parse(str))) {
            return str;
        }
        String L0 = cn.L0(str, false);
        try {
            L0 = IDN.toASCII(L0, 1);
        } catch (Exception unused) {
        }
        String Q = Q(L0);
        HashMap hashMap = W0;
        if (hashMap == null) {
            hashMap = new HashMap();
            W0 = hashMap;
        }
        hashMap.put(Q, L0);
        return m31.x(Uri.parse(str), "https", null, Q, null);
    }

    public static String i(String str) {
        if (str != null && !str.isEmpty()) {
            Uri parse = Uri.parse(str);
            String scheme = parse.getScheme();
            String host = parse.getHost();
            int port = parse.getPort();
            if (scheme != null && host != null) {
                StringBuilder p = j19.p(scheme, "://", host);
                if (port != -1 && ((!scheme.equalsIgnoreCase("http") || port != 80) && (!scheme.equalsIgnoreCase("https") || port != 443))) {
                    p.append(":");
                    p.append(port);
                }
                return p.toString();
            }
        }
        return null;
    }

    public static boolean n(Uri uri) {
        if ("tonsite".equals(uri.getScheme())) {
            return true;
        }
        String authority = uri.getAuthority();
        if (authority == null && uri.getScheme() == null) {
            authority = Uri.parse("http://" + uri.toString()).getAuthority();
        }
        if (authority != null) {
            return authority.endsWith(".ton") || authority.endsWith(".adnl");
        }
        return false;
    }

    public static String r(String str) {
        String str2;
        if (W0 == null || str == null) {
            return str;
        }
        String L0 = cn.L0(str, false);
        if (L0 == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder(".");
        sb.append(pq7.v1(hwc.w0).r4.I2.f);
        return (!L0.endsWith(sb.toString()) || (str2 = (String) W0.get(L0)) == null) ? str : m31.x(Uri.parse(str), "tonsite", null, str2, null);
    }

    private void setupFlickerParams(boolean z) {
        this.w = z;
        ge0 ge0Var = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ge0Var.getLayoutParams();
        layoutParams.gravity = z ? 17 : 48;
        if (z) {
            int M = cn.M(100.0f);
            layoutParams.height = M;
            layoutParams.width = M;
        } else {
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        ge0Var.requestLayout();
    }

    private void setupWebView(hy0 hy0Var) {
        V(hy0Var, null);
    }

    public static void t(int i, hy0 hy0Var, jy0 jy0Var, String str, JSONObject jSONObject) {
        if (hy0Var == null) {
            return;
        }
        j38.f(i).d(new om7(hy0Var, jy0Var, str, jSONObject, (byte) 15));
    }

    public static JSONObject x(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str, obj);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject y(String str, Object obj, String str2, Object obj2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str, obj);
            jSONObject.put(str2, obj2);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject z(String str, Object obj, String str2, Object obj2, String str3, Object obj3, String str4, Object obj4) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str, obj);
            jSONObject.put(str2, obj2);
            jSONObject.put(str3, obj3);
            jSONObject.put(str4, obj4);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean A() {
        if (this.a == null || !this.V) {
            return false;
        }
        v("back_button_pressed", null);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0910  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0921  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0c89  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0d60  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy, final jy0 jy0Var, String str, String str2) {
        char c;
        int i;
        final byte b;
        ld1 ld1Var;
        my0 my0Var;
        jy0 jy0Var2;
        TextView textView;
        TextView textView2;
        TextView textView3;
        int i2;
        kw0 kw0Var;
        kw0 kw0Var2;
        kw0 kw0Var3;
        String str3;
        boolean z;
        boolean z2;
        boolean z3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        boolean z4;
        LaunchActivity launchActivity;
        kw0 kw0Var4;
        boolean z5;
        boolean z6;
        String g;
        kw0 kw0Var5;
        long j;
        String str9;
        boolean z7;
        if (this.s0) {
            if (this.a == null || this.c == null) {
                e("onEventReceived " + str + ": no webview or delegate!");
                return;
            }
            if (!m(jy0Var)) {
                e("onEventReceived ignore " + str + " after document change");
            }
            e("onEventReceived " + str);
            str.getClass();
            switch (str.hashCode()) {
                case -2016939055:
                    if (str.equals("web_app_invoke_custom_method")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1898902656:
                    if (str.equals("web_app_close_scan_qr_popup")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -1736707758:
                    if (str.equals("web_app_biometry_get_info")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -1717314938:
                    if (str.equals("web_app_open_link")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1715704462:
                    if (str.equals("web_app_request_file_download")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -1693280352:
                    if (str.equals("web_app_open_popup")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case -1390641887:
                    if (str.equals("web_app_open_invoice")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case -1385387727:
                    if (str.equals("web_app_set_emoji_status")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case -1353432696:
                    if (str.equals("web_app_setup_secondary_button")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case -1341039673:
                    if (str.equals("web_app_setup_closing_behavior")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case -1309122684:
                    if (str.equals("web_app_open_scan_qr_popup")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case -1263619595:
                    if (str.equals("web_app_request_phone")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case -1259935152:
                    if (str.equals("web_app_request_theme")) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case -1229296877:
                    if (str.equals("web_app_secure_storage_get_key")) {
                        c = '\r';
                        break;
                    }
                    c = 65535;
                    break;
                case -1183558219:
                    if (str.equals("web_app_check_location")) {
                        c = 14;
                        break;
                    }
                    c = 65535;
                    break;
                case -1093591555:
                    if (str.equals("web_app_biometry_open_settings")) {
                        c = 15;
                        break;
                    }
                    c = 65535;
                    break;
                case -921083201:
                    if (str.equals("web_app_request_viewport")) {
                        c = 16;
                        break;
                    }
                    c = 65535;
                    break;
                case -907261345:
                    if (str.equals("web_app_request_emoji_status_access")) {
                        c = 17;
                        break;
                    }
                    c = 65535;
                    break;
                case -620103109:
                    if (str.equals("web_app_stop_device_orientation")) {
                        c = 18;
                        break;
                    }
                    c = 65535;
                    break;
                case -585008607:
                    if (str.equals("web_app_device_storage_save_key")) {
                        c = 19;
                        break;
                    }
                    c = 65535;
                    break;
                case -581005326:
                    if (str.equals("web_app_device_storage_get_key")) {
                        c = 20;
                        break;
                    }
                    c = 65535;
                    break;
                case -512688845:
                    if (str.equals("web_app_biometry_request_auth")) {
                        c = 21;
                        break;
                    }
                    c = 65535;
                    break;
                case -498118340:
                    if (str.equals("web_app_toggle_orientation_lock")) {
                        c = 22;
                        break;
                    }
                    c = 65535;
                    break;
                case -474676372:
                    if (str.equals("web_app_allow_scroll")) {
                        c = 23;
                        break;
                    }
                    c = 65535;
                    break;
                case -439770054:
                    if (str.equals("web_app_open_tg_link")) {
                        c = 24;
                        break;
                    }
                    c = 65535;
                    break;
                case -293897269:
                    if (str.equals("web_app_secure_storage_restore_key")) {
                        c = 25;
                        break;
                    }
                    c = 65535;
                    break;
                case -244584646:
                    if (str.equals("web_app_share_to_story")) {
                        c = 26;
                        break;
                    }
                    c = 65535;
                    break;
                case -216725042:
                    if (str.equals("web_app_request_location")) {
                        c = 27;
                        break;
                    }
                    c = 65535;
                    break;
                case -111186465:
                    if (str.equals("web_app_start_gyroscope")) {
                        c = 28;
                        break;
                    }
                    c = 65535;
                    break;
                case -71726289:
                    if (str.equals("web_app_close")) {
                        c = 29;
                        break;
                    }
                    c = 65535;
                    break;
                case -58095910:
                    if (str.equals("web_app_ready")) {
                        c = 30;
                        break;
                    }
                    c = 65535;
                    break;
                case 22015443:
                    if (str.equals("web_app_read_text_from_clipboard")) {
                        c = 31;
                        break;
                    }
                    c = 65535;
                    break;
                case 127735931:
                    if (str.equals("web_app_hide_keyboard")) {
                        c = ' ';
                        break;
                    }
                    c = 65535;
                    break;
                case 189207985:
                    if (str.equals("web_app_stop_gyroscope")) {
                        c = '!';
                        break;
                    }
                    c = 65535;
                    break;
                case 267846314:
                    if (str.equals("web_app_secure_storage_clear")) {
                        c = '\"';
                        break;
                    }
                    c = 65535;
                    break;
                case 348967753:
                    if (str.equals("web_app_device_storage_clear")) {
                        c = '#';
                        break;
                    }
                    c = 65535;
                    break;
                case 420328489:
                    if (str.equals("web_app_start_accelerometer")) {
                        c = '$';
                        break;
                    }
                    c = 65535;
                    break;
                case 475603707:
                    if (str.equals("web_app_stop_accelerometer")) {
                        c = '%';
                        break;
                    }
                    c = 65535;
                    break;
                case 622108947:
                    if (str.equals("web_app_send_prepared_message")) {
                        c = '&';
                        break;
                    }
                    c = 65535;
                    break;
                case 668142772:
                    if (str.equals("web_app_data_send")) {
                        c = '\'';
                        break;
                    }
                    c = 65535;
                    break;
                case 671811520:
                    if (str.equals("web_app_request_content_safe_area")) {
                        c = '(';
                        break;
                    }
                    c = 65535;
                    break;
                case 721956751:
                    if (str.equals("web_app_add_to_home_screen")) {
                        c = ')';
                        break;
                    }
                    c = 65535;
                    break;
                case 748864404:
                    if (str.equals("web_app_request_fullscreen")) {
                        c = '*';
                        break;
                    }
                    c = 65535;
                    break;
                case 751292356:
                    if (str.equals("web_app_switch_inline_query")) {
                        c = '+';
                        break;
                    }
                    c = 65535;
                    break;
                case 792789792:
                    if (str.equals("web_app_secure_storage_save_key")) {
                        c = ',';
                        break;
                    }
                    c = 65535;
                    break;
                case 796110323:
                    if (str.equals("web_app_exit_fullscreen")) {
                        c = '-';
                        break;
                    }
                    c = 65535;
                    break;
                case 880626018:
                    if (str.equals("web_app_verify_age")) {
                        c = '.';
                        break;
                    }
                    c = 65535;
                    break;
                case 909476449:
                    if (str.equals("web_app_open_location_settings")) {
                        c = '/';
                        break;
                    }
                    c = 65535;
                    break;
                case 1011447167:
                    if (str.equals("web_app_setup_back_button")) {
                        c = '0';
                        break;
                    }
                    c = 65535;
                    break;
                case 1210129967:
                    if (str.equals("web_app_biometry_request_access")) {
                        c = '1';
                        break;
                    }
                    c = 65535;
                    break;
                case 1273834781:
                    if (str.equals("web_app_trigger_haptic_feedback")) {
                        c = '2';
                        break;
                    }
                    c = 65535;
                    break;
                case 1398490221:
                    if (str.equals("web_app_setup_main_button")) {
                        c = '3';
                        break;
                    }
                    c = 65535;
                    break;
                case 1453051298:
                    if (str.equals("web_app_setup_swipe_behavior")) {
                        c = '4';
                        break;
                    }
                    c = 65535;
                    break;
                case 1455972419:
                    if (str.equals("web_app_setup_settings_button")) {
                        c = '5';
                        break;
                    }
                    c = 65535;
                    break;
                case 1495787980:
                    if (str.equals("web_app_check_home_screen")) {
                        c = '6';
                        break;
                    }
                    c = 65535;
                    break;
                case 1759965681:
                    if (str.equals("web_app_request_chat")) {
                        c = '7';
                        break;
                    }
                    c = 65535;
                    break;
                case 1812395469:
                    if (str.equals("web_app_start_device_orientation")) {
                        c = '8';
                        break;
                    }
                    c = 65535;
                    break;
                case 1882780382:
                    if (str.equals("web_app_biometry_update_token")) {
                        c = '9';
                        break;
                    }
                    c = 65535;
                    break;
                case 1899078473:
                    if (str.equals("web_app_set_bottom_bar_color")) {
                        c = ':';
                        break;
                    }
                    c = 65535;
                    break;
                case 1917103703:
                    if (str.equals("web_app_set_header_color")) {
                        c = ';';
                        break;
                    }
                    c = 65535;
                    break;
                case 1937068806:
                    if (str.equals("web_app_request_safe_area")) {
                        c = '<';
                        break;
                    }
                    c = 65535;
                    break;
                case 2001330488:
                    if (str.equals("web_app_set_background_color")) {
                        c = '=';
                        break;
                    }
                    c = 65535;
                    break;
                case 2036090717:
                    if (str.equals("web_app_request_write_access")) {
                        c = '>';
                        break;
                    }
                    c = 65535;
                    break;
                case 2139805763:
                    if (str.equals("web_app_expand")) {
                        c = '?';
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            char c2 = c;
            xw0 xw0Var = this.O0;
            long j2 = 1000;
            h8c h8cVar = this.e;
            tz0 tz0Var = null;
            CharSequence charSequence = null;
            String str10 = null;
            String str11 = null;
            u01 u01Var = null;
            tz0Var = null;
            tz0Var = null;
            tz0Var = null;
            tz0Var = null;
            tz0Var = null;
            tz0Var = null;
            tz0Var = null;
            tz0Var = null;
            tz0Var = null;
            tz0Var = null;
            tz0Var = null;
            tz0Var = null;
            tz0Var = null;
            switch (c2) {
                case 0:
                    if (this.b0 != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(str2);
                            String string = jSONObject.getString("req_id");
                            String string2 = jSONObject.getString("method");
                            String obj = jSONObject.get("params").toString();
                            int i3 = this.Q;
                            hy0 hy0Var = this.a;
                            TLMethod_bots_invokeWebViewCustomMethod tLMethod_bots_invokeWebViewCustomMethod = new TLMethod_bots_invokeWebViewCustomMethod();
                            tLMethod_bots_invokeWebViewCustomMethod.bot = pq7.v1(i3).r1(this.b0.id);
                            tLMethod_bots_invokeWebViewCustomMethod.custom_method = string2;
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            tLMethod_bots_invokeWebViewCustomMethod.params = tL_dataJSON;
                            tL_dataJSON.data = obj;
                            ConnectionsManager.getInstance(i3).sendRequest(tLMethod_bots_invokeWebViewCustomMethod, new ax0((KeyEvent.Callback) this, (Object) string, i3, (Object) hy0Var, (Object) jy0Var, (byte) 0));
                            break;
                        } catch (Exception e) {
                            tk4.f(e);
                            if (e instanceof JSONException) {
                                g("JSON Parse error");
                                return;
                            } else {
                                Y(null);
                                return;
                            }
                        }
                    }
                    break;
                case 1:
                    if (this.l0 && (ld1Var = this.k0) != null) {
                        ld1Var.dismiss();
                        break;
                    }
                    break;
                case 2:
                    s(jy0Var);
                    break;
                case 3:
                    try {
                        JSONObject jSONObject2 = new JSONObject(str2);
                        Uri parse = Uri.parse(jSONObject2.optString("url"));
                        String optString = jSONObject2.optString("try_browser");
                        if (pq7.v1(this.Q).P3 != null && pq7.v1(this.Q).P3.contains(parse.getScheme())) {
                            E(parse, optString, jSONObject2.optBoolean("try_instant_view"), true, false);
                            break;
                        }
                    } catch (Exception e2) {
                        tk4.f(e2);
                        return;
                    }
                    break;
                case 4:
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        if (this.p0 == null) {
                            this.p0 = ls0.c(getContext(), this.Q, this.b0.id);
                        }
                        try {
                            JSONObject jSONObject3 = new JSONObject(str2);
                            String string3 = jSONObject3.getString("url");
                            String string4 = jSONObject3.getString("file_name");
                            if (this.p0.d(string3) != null) {
                                this.p0.b(string3, string4);
                                u(jy0Var, "file_download_requested", x("downloading", "status"));
                                break;
                            } else {
                                TLMethod_bots_checkDownloadFileParams tLMethod_bots_checkDownloadFileParams = new TLMethod_bots_checkDownloadFileParams();
                                tLMethod_bots_checkDownloadFileParams.bot = pq7.v1(this.Q).t1(this.b0);
                                tLMethod_bots_checkDownloadFileParams.file_name = string4;
                                tLMethod_bots_checkDownloadFileParams.url = string3;
                                ConnectionsManager.getInstance(this.Q).sendRequest(tLMethod_bots_checkDownloadFileParams, new ww0((Object) this, (Object) jy0Var, (Object) string3, (Object) string4, (byte) 0));
                                break;
                            }
                        } catch (Exception e3) {
                            tk4.f(e3);
                            u(jy0Var, "file_download_requested", x("cancelled", "status"));
                            return;
                        }
                    }
                    break;
                case 5:
                    try {
                        if (this.g0 == null) {
                            if (System.currentTimeMillis() - this.i0 <= 150) {
                                int i4 = this.h0 + 1;
                                this.h0 = i4;
                                if (i4 >= 3) {
                                    this.h0 = 0;
                                    this.j0 = System.currentTimeMillis();
                                    break;
                                }
                            }
                            if (System.currentTimeMillis() - this.j0 > 3000) {
                                JSONObject jSONObject4 = new JSONObject(str2);
                                String optString2 = jSONObject4.optString("title", null);
                                String string5 = jSONObject4.getString("message");
                                JSONArray jSONArray = jSONObject4.getJSONArray("buttons");
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
                                alertDialog$Builder.k(optString2);
                                alertDialog$Builder.f(string5);
                                ArrayList arrayList = new ArrayList();
                                for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                                    arrayList.add(new iy0(jSONArray.getJSONObject(i5)));
                                }
                                if (arrayList.size() <= 3) {
                                    final AtomicBoolean atomicBoolean = new AtomicBoolean();
                                    if (arrayList.size() >= 1) {
                                        final iy0 iy0Var = (iy0) arrayList.get(0);
                                        final byte b2 = 0;
                                        alertDialog$Builder.j(iy0Var.b, new we(this) { // from class: tw0
                                            public final /* synthetic */ my0 b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // we
                                            public final void y(ef efVar, int i6) {
                                                byte b3 = b2;
                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                iy0 iy0Var2 = iy0Var;
                                                jy0 jy0Var3 = jy0Var;
                                                my0 my0Var2 = this.b;
                                                switch (b3) {
                                                    case 0:
                                                        efVar.dismiss();
                                                        try {
                                                            my0Var2.T = System.currentTimeMillis();
                                                            my0Var2.u(jy0Var3, "popup_closed", new JSONObject().put("button_id", iy0Var2.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e4) {
                                                            tk4.g(e4, true);
                                                            return;
                                                        }
                                                    case 1:
                                                        efVar.dismiss();
                                                        try {
                                                            my0Var2.T = System.currentTimeMillis();
                                                            my0Var2.u(jy0Var3, "popup_closed", new JSONObject().put("button_id", iy0Var2.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e5) {
                                                            tk4.g(e5, true);
                                                            return;
                                                        }
                                                    default:
                                                        efVar.dismiss();
                                                        try {
                                                            my0Var2.T = System.currentTimeMillis();
                                                            my0Var2.u(jy0Var3, "popup_closed", new JSONObject().put("button_id", iy0Var2.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e6) {
                                                            tk4.g(e6, true);
                                                        }
                                                }
                                            }
                                        });
                                    }
                                    if (arrayList.size() >= 2) {
                                        final iy0 iy0Var2 = (iy0) arrayList.get(1);
                                        final byte b3 = 1;
                                        alertDialog$Builder.g(iy0Var2.b, new we(this) { // from class: tw0
                                            public final /* synthetic */ my0 b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // we
                                            public final void y(ef efVar, int i6) {
                                                byte b32 = b3;
                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                iy0 iy0Var22 = iy0Var2;
                                                jy0 jy0Var3 = jy0Var;
                                                my0 my0Var2 = this.b;
                                                switch (b32) {
                                                    case 0:
                                                        efVar.dismiss();
                                                        try {
                                                            my0Var2.T = System.currentTimeMillis();
                                                            my0Var2.u(jy0Var3, "popup_closed", new JSONObject().put("button_id", iy0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e4) {
                                                            tk4.g(e4, true);
                                                            return;
                                                        }
                                                    case 1:
                                                        efVar.dismiss();
                                                        try {
                                                            my0Var2.T = System.currentTimeMillis();
                                                            my0Var2.u(jy0Var3, "popup_closed", new JSONObject().put("button_id", iy0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e5) {
                                                            tk4.g(e5, true);
                                                            return;
                                                        }
                                                    default:
                                                        efVar.dismiss();
                                                        try {
                                                            my0Var2.T = System.currentTimeMillis();
                                                            my0Var2.u(jy0Var3, "popup_closed", new JSONObject().put("button_id", iy0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e6) {
                                                            tk4.g(e6, true);
                                                        }
                                                }
                                            }
                                        });
                                    }
                                    if (arrayList.size() == 3) {
                                        final iy0 iy0Var3 = (iy0) arrayList.get(2);
                                        String str12 = iy0Var3.b;
                                        final byte b4 = 2;
                                        we weVar = new we(this) { // from class: tw0
                                            public final /* synthetic */ my0 b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // we
                                            public final void y(ef efVar, int i6) {
                                                byte b32 = b4;
                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                iy0 iy0Var22 = iy0Var3;
                                                jy0 jy0Var3 = jy0Var;
                                                my0 my0Var2 = this.b;
                                                switch (b32) {
                                                    case 0:
                                                        efVar.dismiss();
                                                        try {
                                                            my0Var2.T = System.currentTimeMillis();
                                                            my0Var2.u(jy0Var3, "popup_closed", new JSONObject().put("button_id", iy0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e4) {
                                                            tk4.g(e4, true);
                                                            return;
                                                        }
                                                    case 1:
                                                        efVar.dismiss();
                                                        try {
                                                            my0Var2.T = System.currentTimeMillis();
                                                            my0Var2.u(jy0Var3, "popup_closed", new JSONObject().put("button_id", iy0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e5) {
                                                            tk4.g(e5, true);
                                                            return;
                                                        }
                                                    default:
                                                        efVar.dismiss();
                                                        try {
                                                            my0Var2.T = System.currentTimeMillis();
                                                            my0Var2.u(jy0Var3, "popup_closed", new JSONObject().put("button_id", iy0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e6) {
                                                            tk4.g(e6, true);
                                                        }
                                                }
                                            }
                                        };
                                        jy0Var2 = jy0Var;
                                        my0Var = this;
                                        alertDialog$Builder.h(str12, weVar);
                                    } else {
                                        my0Var = this;
                                        jy0Var2 = jy0Var;
                                    }
                                    alertDialog$Builder.i(new yg(my0Var, atomicBoolean, jy0Var2, (byte) 4));
                                    my0Var.g0 = alertDialog$Builder.o();
                                    if (arrayList.size() >= 1) {
                                        iy0 iy0Var4 = (iy0) arrayList.get(0);
                                        if (iy0Var4.c >= 0 && (textView3 = (TextView) my0Var.g0.d(-1)) != null) {
                                            textView3.setTextColor(my0Var.h(iy0Var4.c));
                                        }
                                    }
                                    if (arrayList.size() >= 2) {
                                        iy0 iy0Var5 = (iy0) arrayList.get(1);
                                        if (iy0Var5.c >= 0 && (textView2 = (TextView) my0Var.g0.d(-2)) != null) {
                                            textView2.setTextColor(my0Var.h(iy0Var5.c));
                                        }
                                    }
                                    if (arrayList.size() == 3) {
                                        iy0 iy0Var6 = (iy0) arrayList.get(2);
                                        if (iy0Var6.c >= 0 && (textView = (TextView) my0Var.g0.d(-3)) != null) {
                                            textView.setTextColor(my0Var.h(iy0Var6.c));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    } catch (JSONException e4) {
                        tk4.f(e4);
                        return;
                    }
                    break;
                case 6:
                    try {
                        String optString3 = new JSONObject(str2).optString("slug");
                        if (this.f0 != null) {
                            D(optString3, "cancelled", true);
                            break;
                        } else {
                            this.f0 = optString3;
                            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
                            TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                            tL_inputInvoiceSlug.slug = optString3;
                            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceSlug;
                            ConnectionsManager.getInstance(this.Q).sendRequest(tLMethod_payments_getPaymentForm, new eq0((Object) this, (Object) optString3, (Object) tL_inputInvoiceSlug, (byte) 7));
                            break;
                        }
                    } catch (JSONException e5) {
                        tk4.f(e5);
                        return;
                    }
                case 7:
                    long j3 = 0;
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        try {
                            JSONObject jSONObject5 = new JSONObject(str2);
                            j3 = Long.parseLong(jSONObject5.getString("custom_emoji_id"));
                            i2 = jSONObject5.getInt("duration");
                        } catch (Exception unused) {
                            i2 = 0;
                        }
                        long j4 = j3;
                        TLRPC.User user = this.b0;
                        if (user == null) {
                            u(jy0Var, "emoji_status_failed", x("UNKNOWN_ERROR", "error"));
                            break;
                        } else {
                            mva.f(this.Q, user, j4, i2, new uw0(this, jy0Var, (byte) 4));
                            break;
                        }
                    }
                    break;
                case '\b':
                    long j5 = 0;
                    try {
                        JSONObject jSONObject6 = new JSONObject(str2);
                        boolean optBoolean = jSONObject6.optBoolean("is_active", false);
                        String trim = jSONObject6.optString("text", this.N).trim();
                        boolean z8 = jSONObject6.optBoolean("is_visible", false) && !TextUtils.isEmpty(trim);
                        int parseColor = jSONObject6.has("color") ? Color.parseColor(jSONObject6.optString("color")) : this.L;
                        int parseColor2 = jSONObject6.has("text_color") ? Color.parseColor(jSONObject6.optString("text_color")) : this.M;
                        boolean z9 = jSONObject6.optBoolean("is_progress_visible", false) && z8;
                        boolean z10 = jSONObject6.optBoolean("has_shine_effect", false) && z8;
                        String optString4 = jSONObject6.has("position") ? jSONObject6.optString("position") : this.O;
                        if (optString4 == null) {
                            optString4 = "left";
                        }
                        try {
                            j5 = Long.parseLong(jSONObject6.getString("icon_custom_emoji_id"));
                        } catch (Throwable unused2) {
                        }
                        long j6 = j5;
                        this.L = parseColor;
                        this.M = parseColor2;
                        this.N = trim;
                        this.O = optString4;
                        this.P = str2;
                        this.c.l(z8, optBoolean, trim, j6, parseColor, parseColor2, z9, z10, optString4);
                        break;
                    } catch (Exception e6) {
                        tk4.f(e6);
                        return;
                    }
                case '\t':
                    try {
                        this.c.k(new JSONObject(str2).optBoolean("need_confirmation"));
                        break;
                    } catch (JSONException e7) {
                        tk4.f(e7);
                        return;
                    }
                case '\n':
                    try {
                        if (!this.l0 && this.d0 != null) {
                            this.m0 = new JSONObject(str2).optString("text");
                            this.l0 = true;
                            if (this.d0.checkSelfPermission("android.permission.CAMERA") != 0) {
                                j38.e().a(new kx0(this, jy0Var, (byte) 0), j38.m5);
                                this.d0.requestPermissions(new String[]{"android.permission.CAMERA"}, 5000);
                                break;
                            } else {
                                Activity activity = this.d0;
                                if (activity != null) {
                                    this.k0 = pd1.q0(activity, 3, new ew6(this));
                                    break;
                                }
                            }
                        }
                    } catch (JSONException e8) {
                        tk4.f(e8);
                        return;
                    }
                    break;
                case 11:
                    if (!k(4)) {
                        final int i6 = this.Q;
                        final hy0 hy0Var2 = this.a;
                        final String[] strArr = {"cancelled"};
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getContext(), h8cVar);
                        alertDialog$Builder2.k(xo6.L0(2131744973));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        String r = uwc.r(this.b0);
                        if (TextUtils.isEmpty(r)) {
                            spannableStringBuilder.append((CharSequence) cn.W2(xo6.L0(2131754022)));
                        } else {
                            spannableStringBuilder.append((CharSequence) cn.W2(xo6.Z(2131754019, r)));
                        }
                        final boolean z11 = pq7.v1(this.Q).C0.indexOfKey(this.b0.id) >= 0;
                        if (z11) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.append((CharSequence) xo6.L0(2131754021));
                        }
                        alertDialog$Builder2.f(spannableStringBuilder);
                        alertDialog$Builder2.j(xo6.L0(2131745014), new we() { // from class: bx0
                            @Override // we
                            public final void y(ef efVar, int i7) {
                                strArr[0] = null;
                                efVar.dismiss();
                                my0 my0Var2 = my0.this;
                                int i8 = my0Var2.Q;
                                boolean z12 = z11;
                                int i9 = i6;
                                hy0 hy0Var3 = hy0Var2;
                                jy0 jy0Var3 = jy0Var;
                                if (z12) {
                                    pq7.v1(i8).y5(new u27((Object) my0Var2, i9, (Object) hy0Var3, (Object) jy0Var3, (byte) 8), my0Var2.b0.id);
                                    return;
                                }
                                eqa.B(i8).q0(cqa.g(hwc.h(my0Var2.Q).f(), my0Var2.b0.id, null, null, null, null, true, 0, 0));
                                try {
                                    JSONObject jSONObject7 = new JSONObject();
                                    jSONObject7.put("status", "sent");
                                    my0.t(i9, hy0Var3, jy0Var3, "phone_requested", jSONObject7);
                                } catch (Exception e9) {
                                    tk4.g(e9, true);
                                }
                            }
                        });
                        alertDialog$Builder2.g(xo6.L0(2131752532), new po0((byte) 8));
                        W(4, alertDialog$Builder2.a, new cx0(strArr, i6, hy0Var2, jy0Var, (byte) 0));
                        break;
                    } else {
                        try {
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put("status", "cancelled");
                            u(jy0Var, "phone_requested", jSONObject7);
                            break;
                        } catch (Exception e9) {
                            tk4.f(e9);
                            return;
                        }
                    }
                case '\f':
                    w();
                    break;
                case '\r':
                    if (this.b0 != null) {
                        kw0 kw0Var6 = this.r0;
                        if (kw0Var6 == null) {
                            getContext();
                            int i7 = this.Q;
                            kw0 kw0Var7 = new kw0(i7, hwc.h(i7).e(), this.b0.id, true);
                            this.r0 = kw0Var7;
                            kw0Var = kw0Var7;
                        } else {
                            kw0Var = kw0Var6;
                        }
                        j(jy0Var, kw0Var, str2, "secure_storage_key_received", "secure_storage_failed");
                        break;
                    }
                    break;
                case 14:
                    if (this.o0 == null) {
                        st0 d = st0.d(getContext(), this.Q, this.b0.id);
                        this.o0 = d;
                        d.f.add(xw0Var);
                    }
                    this.N0 = jy0Var;
                    xw0Var.run();
                    break;
                case 15:
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        this.T = 0L;
                        e T = LaunchActivity.T();
                        if (T != null && T.getParentLayout() != null) {
                            hx5 parentLayout = T.getParentLayout();
                            T.presentFragment(ProfileActivity.m3(this.b0.id));
                            cn.j3(parentLayout, "botPermissionBiometry");
                            px0 px0Var = this.c;
                            if (px0Var != null) {
                                px0Var.b();
                                break;
                            }
                        }
                    }
                    break;
                case 16:
                    l(!((getParent() instanceof t52) && ((t52) getParent()).c), true);
                    break;
                case 17:
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        mva.a(this.Q, this.b0.id, new uw0(this, jy0Var, (byte) 0));
                        break;
                    }
                    break;
                case 18:
                    tu0 A = this.c.A();
                    if (A == null || !A.h()) {
                        u(jy0Var, "device_orientation_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(jy0Var, "device_orientation_stopped", null);
                        break;
                    }
                case 19:
                    if (this.b0 != null) {
                        kw0 kw0Var8 = this.q0;
                        if (kw0Var8 == null) {
                            getContext();
                            int i8 = this.Q;
                            kw0 kw0Var9 = new kw0(i8, hwc.h(i8).e(), this.b0.id, false);
                            this.q0 = kw0Var9;
                            kw0Var2 = kw0Var9;
                        } else {
                            kw0Var2 = kw0Var8;
                        }
                        T(jy0Var, kw0Var2, str2, "device_storage_key_saved", "device_storage_failed");
                        break;
                    }
                    break;
                case 20:
                    if (this.b0 != null) {
                        kw0 kw0Var10 = this.q0;
                        if (kw0Var10 == null) {
                            getContext();
                            int i9 = this.Q;
                            kw0 kw0Var11 = new kw0(i9, hwc.h(i9).e(), this.b0.id, false);
                            this.q0 = kw0Var11;
                            kw0Var3 = kw0Var11;
                        } else {
                            kw0Var3 = kw0Var10;
                        }
                        j(jy0Var, kw0Var3, str2, "device_storage_key_received", "device_storage_failed");
                        break;
                    }
                    break;
                case 21:
                    try {
                        str3 = new JSONObject(str2).getString("reason");
                    } catch (Exception unused3) {
                        str3 = null;
                    }
                    c();
                    tr0 tr0Var = this.n0;
                    if (tr0Var != null) {
                        if (tr0Var.e) {
                            tr0Var.h(str3, true, null, new pr0(tr0Var, new uw0(this, jy0Var, (byte) 3), (byte) 0));
                            break;
                        } else {
                            try {
                                JSONObject jSONObject8 = new JSONObject();
                                jSONObject8.put("status", "failed");
                                u(jy0Var, "biometry_auth_requested", jSONObject8);
                                break;
                            } catch (Exception e10) {
                                tk4.f(e10);
                                return;
                            }
                        }
                    }
                    break;
                case 22:
                    try {
                        z = new JSONObject(str2).getBoolean("locked");
                    } catch (Exception unused4) {
                        z = false;
                    }
                    px0 px0Var2 = this.c;
                    if (px0Var2 != null) {
                        px0Var2.p(z);
                        break;
                    }
                    break;
                case 23:
                    try {
                        JSONArray jSONArray2 = new JSONArray(str2);
                        z2 = jSONArray2.optBoolean(0, true);
                        try {
                            z3 = jSONArray2.optBoolean(1, true);
                        } catch (Exception unused5) {
                            z3 = true;
                            e("allowScroll " + z2 + " " + z3);
                            if (!(getParent() instanceof t52)) {
                                return;
                            }
                        }
                    } catch (Exception unused6) {
                        z2 = true;
                    }
                    e("allowScroll " + z2 + " " + z3);
                    if (!(getParent() instanceof t52)) {
                        ((t52) getParent()).a(z2, z3);
                        break;
                    }
                case 24:
                    try {
                        JSONObject jSONObject9 = new JSONObject(str2);
                        String optString5 = jSONObject9.optString("path_full");
                        boolean optBoolean2 = jSONObject9.optBoolean("force_request", false);
                        if (optString5.startsWith("/")) {
                            optString5 = optString5.substring(1);
                        }
                        E(Uri.parse("https://t.me/".concat(optString5)), null, false, true, optBoolean2);
                        break;
                    } catch (JSONException e11) {
                        tk4.f(e11);
                        return;
                    }
                case 25:
                    if (this.b0 != null) {
                        kw0 kw0Var12 = this.r0;
                        if (kw0Var12 == null) {
                            getContext();
                            int i10 = this.Q;
                            kw0 kw0Var13 = new kw0(i10, hwc.h(i10).e(), this.b0.id, true);
                            this.r0 = kw0Var13;
                            kw0Var12 = kw0Var13;
                        }
                        P(jy0Var, kw0Var12, str2);
                        break;
                    }
                    break;
                case 26:
                    if (System.currentTimeMillis() - this.T <= 10000 && System.currentTimeMillis() - this.U >= 2000) {
                        this.T = 0L;
                        this.U = System.currentTimeMillis();
                        try {
                            JSONObject jSONObject10 = new JSONObject(str2);
                            str5 = jSONObject10.optString("media_url");
                            try {
                                str6 = jSONObject10.optString("text");
                                try {
                                    JSONObject optJSONObject = jSONObject10.optJSONObject("widget_link");
                                    if (optJSONObject != null) {
                                        str4 = optJSONObject.optString("url");
                                        try {
                                            str7 = optJSONObject.optString("name");
                                        } catch (Exception e12) {
                                            e = e12;
                                            tk4.f(e);
                                            str7 = null;
                                            str8 = str5;
                                            String str13 = str6;
                                            String str14 = str4;
                                            if (str8 == null) {
                                                return;
                                            }
                                        }
                                    } else {
                                        str7 = null;
                                        str4 = null;
                                    }
                                } catch (Exception e13) {
                                    e = e13;
                                    str4 = null;
                                }
                            } catch (Exception e14) {
                                e = e14;
                                str4 = null;
                                str6 = null;
                            }
                        } catch (Exception e15) {
                            e = e15;
                            str4 = null;
                            str5 = null;
                            str6 = null;
                        }
                        str8 = str5;
                        String str132 = str6;
                        String str142 = str4;
                        if (str8 == null) {
                            if (pq7.v1(this.Q).p5()) {
                                ef efVar = new ef(this.d0);
                                new HttpGetFileTask(new dx0(this, efVar, str132, str142, str7, (byte) 1), null).execute(str8);
                                efVar.r(250L);
                                break;
                            } else {
                                new z19((e) new mx0(this), 14, true).show();
                                break;
                            }
                        }
                    }
                    break;
                case 27:
                    if (this.b0 != null) {
                        if (this.o0 == null) {
                            st0 d2 = st0.d(getContext(), this.Q, this.b0.id);
                            this.o0 = d2;
                            d2.f.add(xw0Var);
                        }
                        this.N0 = jy0Var;
                        boolean f = this.o0.f();
                        st0 st0Var = this.o0;
                        if (f) {
                            st0Var.i(new vw0(this, jy0Var, (byte) 0));
                            break;
                        } else {
                            st0Var.h(new uw0(this, jy0Var, (byte) 1));
                            break;
                        }
                    }
                    break;
                case 28:
                    tu0 A2 = this.c.A();
                    try {
                        j2 = new JSONObject(str2).getLong("refresh_rate");
                    } catch (Exception unused7) {
                    }
                    long k = Utilities.k(j2, 1000L, 20L);
                    if (A2 == null || !A2.d(k)) {
                        u(jy0Var, "gyroscope_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(jy0Var, "gyroscope_started", null);
                        break;
                    }
                case 29:
                    try {
                        z4 = new JSONObject(str2).optBoolean("return_back");
                    } catch (Exception e16) {
                        tk4.f(e16);
                        z4 = false;
                    }
                    this.c.z();
                    if (z4) {
                        if (this.I0 && LaunchActivity.O1 != null) {
                            Activity X = cn.X(getContext());
                            if (X == null) {
                                X = LaunchActivity.O1;
                            }
                            if (X != null && !X.isFinishing()) {
                                X.moveTaskToBack(true);
                                break;
                            }
                        } else if (this.J0 != null && (launchActivity = LaunchActivity.O1) != null && launchActivity.P() != null) {
                            v01 P = LaunchActivity.O1.P();
                            ArrayList<u01> tabs = P.getTabs();
                            int i11 = 0;
                            while (true) {
                                if (i11 < tabs.size()) {
                                    u01 u01Var2 = tabs.get(i11);
                                    if (!this.J0.equals(u01Var2.a) || u01Var2.b == this.a) {
                                        i11++;
                                    } else {
                                        u01Var = u01Var2;
                                    }
                                }
                            }
                            if (u01Var != null) {
                                P.e(u01Var);
                                break;
                            }
                        }
                    }
                    break;
                case j38.S /* 30 */:
                    S(this.a.getUrl(), true);
                    break;
                case 31:
                    try {
                        String string6 = new JSONObject(str2).getString("req_id");
                        if (!this.c.h() || System.currentTimeMillis() - this.T > 10000) {
                            u(jy0Var, "clipboard_text_received", new JSONObject().put("req_id", string6));
                            break;
                        } else {
                            CharSequence text = ((ClipboardManager) getContext().getSystemService("clipboard")).getText();
                            u(jy0Var, "clipboard_text_received", new JSONObject().put("req_id", string6).put("data", text != null ? text.toString() : ""));
                            break;
                        }
                    } catch (JSONException e17) {
                        tk4.f(e17);
                        return;
                    }
                case ' ':
                    Activity X2 = cn.X(getContext());
                    if (X2 == null) {
                        X2 = LaunchActivity.O1;
                    }
                    if (X2 != null) {
                        cn.x1(X2.getCurrentFocus());
                        break;
                    }
                    break;
                case '!':
                    tu0 A3 = this.c.A();
                    if (A3 == null || !A3.g()) {
                        u(jy0Var, "gyroscope_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(jy0Var, "gyroscope_stopped", null);
                        break;
                    }
                    break;
                case '\"':
                    if (this.b0 != null) {
                        kw0 kw0Var14 = this.r0;
                        if (kw0Var14 == null) {
                            getContext();
                            int i12 = this.Q;
                            kw0 kw0Var15 = new kw0(i12, hwc.h(i12).e(), this.b0.id, true);
                            this.r0 = kw0Var15;
                            kw0Var4 = kw0Var15;
                        } else {
                            kw0Var4 = kw0Var14;
                        }
                        b(jy0Var, kw0Var4, str2, "secure_storage_cleared", "secure_storage_cleared");
                        break;
                    }
                    break;
                case '#':
                    if (this.b0 != null) {
                        kw0 kw0Var16 = this.q0;
                        if (kw0Var16 == null) {
                            getContext();
                            int i13 = this.Q;
                            kw0 kw0Var17 = new kw0(i13, hwc.h(i13).e(), this.b0.id, false);
                            this.q0 = kw0Var17;
                            kw0Var16 = kw0Var17;
                        }
                        b(jy0Var, kw0Var16, str2, "device_storage_cleared", "device_storage_failed");
                        break;
                    }
                    break;
                case '$':
                    tu0 A4 = this.c.A();
                    try {
                        j2 = new JSONObject(str2).getLong("refresh_rate");
                    } catch (Exception unused8) {
                    }
                    long k2 = Utilities.k(j2, 1000L, 20L);
                    if (A4 == null || !A4.c(k2)) {
                        u(jy0Var, "accelerometer_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(jy0Var, "accelerometer_started", null);
                        break;
                    }
                case '%':
                    tu0 A5 = this.c.A();
                    if (A5 == null || !A5.f()) {
                        u(jy0Var, "accelerometer_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(jy0Var, "accelerometer_stopped", null);
                        break;
                    }
                    break;
                case '&':
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        try {
                            String string7 = new JSONObject(str2).getString("id");
                            if (TextUtils.isEmpty(string7)) {
                                u(jy0Var, "prepared_message_failed", x("MESSAGE_EXPIRED", "error"));
                                break;
                            } else {
                                iv0.V0(getContext(), this.Q, this.b0.id, string7, this.e, new xw0(this, (byte) 0), new o((Object) this, (Object) jy0Var, (Object) botWebViewContainer$BotWebViewProxy, (byte) 4));
                                break;
                            }
                        } catch (Exception e18) {
                            tk4.f(e18);
                            u(jy0Var, "prepared_message_failed", x("MESSAGE_EXPIRED", "error"));
                            return;
                        }
                    }
                    break;
                case '\'':
                    try {
                        this.c.e(new JSONObject(str2).optString("data"));
                        break;
                    } catch (JSONException e19) {
                        tk4.f(e19);
                        return;
                    }
                case '(':
                    M(this.M0, true);
                    break;
                case ')':
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        x57.e0(this.Q);
                        long j7 = this.b0.id;
                        boolean z12 = x57.i2;
                        if (x57.C0(z12 ? 1 : 0, j7)) {
                            u(jy0Var, "home_screen_added", null);
                            break;
                        } else {
                            x57.e0(this.Q).A0(this.b0.id, z12 ? 1 : 0, new vw0(this, jy0Var, (byte) 2));
                            break;
                        }
                    }
                    break;
                case '*':
                    try {
                        z5 = true;
                        try {
                            z6 = new JSONObject(str2).optBoolean("blur", true);
                        } catch (Exception unused9) {
                            z6 = z5;
                            g = this.c.g(z5, z6);
                            if (g != null) {
                            }
                        }
                    } catch (Exception unused10) {
                        z5 = true;
                    }
                    g = this.c.g(z5, z6);
                    if (g != null) {
                        u(jy0Var, "fullscreen_changed", y("is_fullscreen", Boolean.TRUE, "blur_enabled", Boolean.valueOf(z6)));
                        break;
                    } else {
                        u(jy0Var, "fullscreen_failed", x(g, "error"));
                        break;
                    }
                case '+':
                    try {
                        JSONObject jSONObject11 = new JSONObject(str2);
                        ArrayList arrayList2 = new ArrayList();
                        JSONArray jSONArray3 = jSONObject11.getJSONArray("chat_types");
                        for (int i14 = 0; i14 < jSONArray3.length(); i14++) {
                            arrayList2.add(jSONArray3.getString(i14));
                        }
                        this.c.v(this.b0, jSONObject11.getString("query"), arrayList2);
                        break;
                    } catch (JSONException e20) {
                        tk4.f(e20);
                        return;
                    }
                case ',':
                    if (this.b0 != null) {
                        kw0 kw0Var18 = this.r0;
                        if (kw0Var18 == null) {
                            getContext();
                            int i15 = this.Q;
                            kw0 kw0Var19 = new kw0(i15, hwc.h(i15).e(), this.b0.id, true);
                            this.r0 = kw0Var19;
                            kw0Var5 = kw0Var19;
                        } else {
                            kw0Var5 = kw0Var18;
                        }
                        T(jy0Var, kw0Var5, str2, "secure_storage_key_saved", "secure_storage_failed");
                        break;
                    }
                    break;
                case '-':
                    String g2 = this.c.g(false, true);
                    if (g2 == null) {
                        u(jy0Var, "fullscreen_changed", x(Boolean.FALSE, "is_fullscreen"));
                        break;
                    } else {
                        u(jy0Var, "fullscreen_failed", x(g2, "error"));
                        break;
                    }
                case '.':
                    if (this.T0 != null) {
                        try {
                            JSONObject jSONObject12 = new JSONObject(str2);
                            final boolean z13 = jSONObject12.getBoolean("passed");
                            final double d3 = jSONObject12.getDouble("age");
                            final String optString6 = jSONObject12.optString("gender");
                            final double optDouble = jSONObject12.optDouble("genderProbability");
                            cn.g3(new Runnable() { // from class: yw0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    my0.this.T0.a(Boolean.valueOf(z13), Double.valueOf(d3), optString6, Double.valueOf(optDouble));
                                }
                            });
                            break;
                        } catch (Exception e21) {
                            tk4.f(e21);
                            return;
                        }
                    }
                    break;
                case '/':
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        this.T = 0L;
                        e T2 = LaunchActivity.T();
                        if (T2 != null && T2.getParentLayout() != null) {
                            hx5 parentLayout2 = T2.getParentLayout();
                            T2.presentFragment(ProfileActivity.m3(this.b0.id));
                            cn.j3(parentLayout2, "botPermissionLocation");
                            px0 px0Var3 = this.c;
                            if (px0Var3 != null) {
                                px0Var3.b();
                                break;
                            }
                        }
                    }
                    break;
                case '0':
                    try {
                        boolean optBoolean3 = new JSONObject(str2).optBoolean("is_visible");
                        if (optBoolean3 != this.V) {
                            this.V = optBoolean3;
                            this.c.i(optBoolean3);
                            break;
                        }
                    } catch (JSONException e22) {
                        tk4.f(e22);
                        return;
                    }
                    break;
                case '1':
                    try {
                        charSequence = new JSONObject(str2).getString("reason");
                    } catch (Exception unused11) {
                    }
                    c();
                    tr0 tr0Var2 = this.n0;
                    if (tr0Var2 != null) {
                        boolean z14 = tr0Var2.f;
                        if (z14) {
                            s(jy0Var);
                            break;
                        } else if (tr0Var2.e) {
                            if (!z14) {
                                tr0Var2.f = true;
                                tr0Var2.i();
                            }
                            s(jy0Var);
                            break;
                        } else {
                            final Runnable[] runnableArr = {new a30(this, jy0Var, (byte) 21)};
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getContext(), h8cVar);
                            if (TextUtils.isEmpty(charSequence)) {
                                alertDialog$Builder3.k(xo6.L0(2131753096));
                                b = 0;
                                alertDialog$Builder3.f(cn.W2(xo6.Z(2131753097, uwc.r(this.b0))));
                            } else {
                                b = 0;
                                alertDialog$Builder3.k(cn.W2(xo6.Z(2131753097, uwc.r(this.b0))));
                                alertDialog$Builder3.f(charSequence);
                            }
                            alertDialog$Builder3.j(xo6.L0(2131754237), new we(this) { // from class: ex0
                                public final /* synthetic */ my0 b;

                                {
                                    this.b = this;
                                }

                                @Override // we
                                public final void y(ef efVar2, int i16) {
                                    byte b5 = b;
                                    jy0 jy0Var3 = jy0Var;
                                    Runnable[] runnableArr2 = runnableArr;
                                    my0 my0Var2 = this.b;
                                    byte b6 = 0;
                                    switch (b5) {
                                        case 0:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            tr0 tr0Var3 = my0Var2.n0;
                                            tr0Var3.f = true;
                                            tr0Var3.i();
                                            tr0 tr0Var4 = my0Var2.n0;
                                            uw0 uw0Var = new uw0(my0Var2, jy0Var3, (byte) 2);
                                            tr0Var4.getClass();
                                            tr0Var4.h(null, true, null, new pr0(tr0Var4, uw0Var, b6));
                                            break;
                                        default:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            tr0 tr0Var5 = my0Var2.n0;
                                            tr0Var5.f = true;
                                            tr0Var5.d = true;
                                            tr0Var5.i();
                                            my0Var2.s(jy0Var3);
                                            break;
                                    }
                                }
                            });
                            final byte b5 = 1;
                            alertDialog$Builder3.g(xo6.L0(2131752532), new we(this) { // from class: ex0
                                public final /* synthetic */ my0 b;

                                {
                                    this.b = this;
                                }

                                @Override // we
                                public final void y(ef efVar2, int i16) {
                                    byte b52 = b5;
                                    jy0 jy0Var3 = jy0Var;
                                    Runnable[] runnableArr2 = runnableArr;
                                    my0 my0Var2 = this.b;
                                    byte b6 = 0;
                                    switch (b52) {
                                        case 0:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            tr0 tr0Var3 = my0Var2.n0;
                                            tr0Var3.f = true;
                                            tr0Var3.i();
                                            tr0 tr0Var4 = my0Var2.n0;
                                            uw0 uw0Var = new uw0(my0Var2, jy0Var3, (byte) 2);
                                            tr0Var4.getClass();
                                            tr0Var4.h(null, true, null, new pr0(tr0Var4, uw0Var, b6));
                                            break;
                                        default:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            tr0 tr0Var5 = my0Var2.n0;
                                            tr0Var5.f = true;
                                            tr0Var5.d = true;
                                            tr0Var5.i();
                                            my0Var2.s(jy0Var3);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder3.i(new n1(runnableArr, (byte) 6));
                            alertDialog$Builder3.o();
                            break;
                        }
                    }
                    break;
                case '2':
                    try {
                        JSONObject jSONObject13 = new JSONObject(str2);
                        String optString7 = jSONObject13.optString(TeXSymbolParser.TYPE_ATTR);
                        int hashCode = optString7.hashCode();
                        if (hashCode == -1184809658) {
                            if (optString7.equals("impact")) {
                                String optString8 = jSONObject13.optString("impact_style");
                                switch (optString8.hashCode()) {
                                    case -1078030475:
                                        if (optString8.equals("medium")) {
                                            tz0Var = tz0.f;
                                            break;
                                        }
                                        break;
                                    case 3535914:
                                        if (optString8.equals("soft")) {
                                            tz0Var = tz0.r;
                                            break;
                                        }
                                        break;
                                    case 99152071:
                                        if (optString8.equals("heavy")) {
                                            tz0Var = tz0.h;
                                            break;
                                        }
                                        break;
                                    case 102970646:
                                        if (optString8.equals("light")) {
                                            tz0Var = tz0.e;
                                            break;
                                        }
                                        break;
                                    case 108511787:
                                        if (optString8.equals("rigid")) {
                                            tz0Var = tz0.n;
                                            break;
                                        }
                                        break;
                                }
                            }
                        } else if (hashCode != 193071555) {
                            if (hashCode == 595233003 && optString7.equals("notification")) {
                                String optString9 = jSONObject13.optString("notification_type");
                                int hashCode2 = optString9.hashCode();
                                if (hashCode2 != -1867169789) {
                                    if (hashCode2 != 96784904) {
                                        if (hashCode2 == 1124446108 && optString9.equals("warning")) {
                                            tz0Var = tz0.x;
                                        }
                                    } else if (optString9.equals("error")) {
                                        tz0Var = tz0.s;
                                    }
                                } else if (optString9.equals("success")) {
                                    tz0Var = tz0.w;
                                }
                            }
                        } else if (optString7.equals("selection_change")) {
                            tz0Var = tz0.y;
                        }
                        if (tz0Var != null) {
                            tz0Var.a();
                            break;
                        }
                    } catch (Exception e23) {
                        tk4.f(e23);
                        return;
                    }
                    break;
                case j38.n0 /* 51 */:
                    try {
                        JSONObject jSONObject14 = new JSONObject(str2);
                        boolean optBoolean4 = jSONObject14.optBoolean("is_active", false);
                        String trim2 = jSONObject14.optString("text", this.J).trim();
                        boolean z15 = jSONObject14.optBoolean("is_visible", false) && !TextUtils.isEmpty(trim2);
                        int parseColor3 = jSONObject14.has("color") ? Color.parseColor(jSONObject14.optString("color")) : this.H;
                        int parseColor4 = jSONObject14.has("text_color") ? Color.parseColor(jSONObject14.optString("text_color")) : this.I;
                        boolean z16 = jSONObject14.optBoolean("is_progress_visible", false) && z15;
                        boolean z17 = jSONObject14.optBoolean("has_shine_effect", false) && z15;
                        try {
                            j = Long.parseLong(jSONObject14.getString("icon_custom_emoji_id"));
                        } catch (Throwable unused12) {
                            j = 0;
                        }
                        this.H = parseColor3;
                        this.I = parseColor4;
                        this.J = trim2;
                        this.K = str2;
                        this.c.q(z15, optBoolean4, trim2, j, parseColor3, parseColor4, z16, z17);
                        break;
                    } catch (Exception e24) {
                        tk4.f(e24);
                        return;
                    }
                case j38.o0 /* 52 */:
                    try {
                        this.c.y(new JSONObject(str2).optBoolean("allow_vertical_swipe"));
                        break;
                    } catch (JSONException e25) {
                        tk4.f(e25);
                        return;
                    }
                case j38.p0 /* 53 */:
                    try {
                        boolean optBoolean5 = new JSONObject(str2).optBoolean("is_visible");
                        if (optBoolean5 != this.W) {
                            this.W = optBoolean5;
                            this.c.t(optBoolean5);
                            break;
                        }
                    } catch (JSONException e26) {
                        tk4.f(e26);
                        return;
                    }
                    break;
                case j38.q0 /* 54 */:
                    if (this.b0 == null || Build.VERSION.SDK_INT < 26) {
                        str9 = "unsupported";
                    } else {
                        x57.e0(this.Q);
                        str9 = x57.C0(x57.i2 ? 1 : 0, this.b0.id) ? "added" : "missed";
                    }
                    u(jy0Var, "home_screen_checked", x(str9, "status"));
                    break;
                case j38.r0 /* 55 */:
                    try {
                        str10 = new JSONObject(str2).optString("req_id");
                    } catch (Exception e27) {
                        tk4.f(e27);
                    }
                    if (str10 != null) {
                        TLMethod_bots_getRequestedWebViewButton tLMethod_bots_getRequestedWebViewButton = new TLMethod_bots_getRequestedWebViewButton();
                        tLMethod_bots_getRequestedWebViewButton.bot = pq7.v1(this.Q).t1(this.b0);
                        tLMethod_bots_getRequestedWebViewButton.webapp_req_id = str10;
                        byte b6 = 0;
                        ConnectionsManager.getInstance(this.Q).sendRequestTyped(tLMethod_bots_getRequestedWebViewButton, new oc(b6), new zw0(this, jy0Var, str10, b6));
                        break;
                    }
                    break;
                case '8':
                    tu0 A6 = this.c.A();
                    try {
                        JSONObject jSONObject15 = new JSONObject(str2);
                        j2 = jSONObject15.getLong("refresh_rate");
                        z7 = jSONObject15.optBoolean("need_absolute", false);
                    } catch (Exception unused13) {
                        z7 = false;
                    }
                    long k3 = Utilities.k(j2, 1000L, 20L);
                    if (A6 == null || !A6.e(k3, z7)) {
                        u(jy0Var, "device_orientation_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(jy0Var, "device_orientation_started", null);
                        break;
                    }
                case j38.t0 /* 57 */:
                    try {
                        JSONObject jSONObject16 = new JSONObject(str2);
                        String string8 = jSONObject16.getString("token");
                        try {
                            str11 = jSONObject16.getString("reason");
                        } catch (Exception unused14) {
                        }
                        c();
                        tr0 tr0Var3 = this.n0;
                        if (tr0Var3 != null) {
                            if (tr0Var3.e) {
                                tr0Var3.j(str11, string8, new se(this, string8, jy0Var, (byte) 6));
                                break;
                            } else {
                                try {
                                    JSONObject jSONObject17 = new JSONObject();
                                    jSONObject17.put("status", "failed");
                                    u(jy0Var, "biometry_token_updated", jSONObject17);
                                    break;
                                } catch (Exception e28) {
                                    tk4.f(e28);
                                    return;
                                }
                            }
                        }
                    } catch (Exception e29) {
                        tk4.f(e29);
                        if (e29 instanceof JSONException) {
                            g("JSON Parse error");
                            return;
                        } else {
                            Y(null);
                            return;
                        }
                    }
                    break;
                case j38.u0 /* 58 */:
                    try {
                        String optString10 = new JSONObject(str2).optString("color", null);
                        boolean isEmpty = TextUtils.isEmpty(optString10);
                        int u0 = isEmpty ? l8c.u0(l8c.U6, h8cVar) : Color.parseColor(optString10);
                        px0 px0Var4 = this.c;
                        if (px0Var4 != null) {
                            if (isEmpty) {
                                px0Var4.x(u0);
                                break;
                            } else {
                                px0Var4.r(u0);
                                break;
                            }
                        }
                    } catch (Exception e30) {
                        tk4.f(e30);
                        return;
                    }
                    break;
                case j38.v0 /* 59 */:
                    try {
                        JSONObject jSONObject18 = new JSONObject(str2);
                        String optString11 = jSONObject18.optString("color", null);
                        if (TextUtils.isEmpty(optString11)) {
                            String optString12 = jSONObject18.optString("color_key");
                            int hashCode3 = optString12.hashCode();
                            if (hashCode3 != -1265068311) {
                                if (hashCode3 == -210781868 && optString12.equals("secondary_bg_color")) {
                                    i = l8c.U6;
                                }
                                i = -1;
                            } else {
                                if (optString12.equals("bg_color")) {
                                    i = l8c.X5;
                                }
                                i = -1;
                            }
                            if (i >= 0) {
                                this.c.u(i, l8c.u0(i, h8cVar), false);
                                break;
                            }
                        } else {
                            int parseColor5 = Color.parseColor(optString11);
                            if (parseColor5 != 0) {
                                this.c.u(-1, parseColor5, true);
                                break;
                            }
                        }
                    } catch (Exception e31) {
                        tk4.f(e31);
                        return;
                    }
                    break;
                case j38.w0 /* 60 */:
                    N(this.L0, true);
                    break;
                case j38.x0 /* 61 */:
                    try {
                        this.c.m(Color.parseColor(new JSONObject(str2).optString("color", "#ffffff")) | (-16777216));
                        break;
                    } catch (Exception e32) {
                        tk4.f(e32);
                        return;
                    }
                case j38.y0 /* 62 */:
                    if (!k(3)) {
                        int i16 = this.Q;
                        hy0 hy0Var3 = this.a;
                        TLMethod_bots_canSendMessage tLMethod_bots_canSendMessage = new TLMethod_bots_canSendMessage();
                        tLMethod_bots_canSendMessage.bot = pq7.v1(this.Q).t1(this.b0);
                        ConnectionsManager.getInstance(this.Q).sendRequest(tLMethod_bots_canSendMessage, new gj((Object) this, i16, (Object) hy0Var3, (Object) jy0Var, (byte) 2));
                        break;
                    } else {
                        try {
                            JSONObject jSONObject19 = new JSONObject();
                            jSONObject19.put("status", "cancelled");
                            u(jy0Var, "write_access_requested", jSONObject19);
                            break;
                        } catch (Exception e33) {
                            tk4.f(e33);
                            return;
                        }
                    }
                case j38.z0 /* 63 */:
                    this.c.s();
                    break;
                default:
                    tk4.b("unknown webapp event ".concat(str));
                    break;
            }
        }
    }

    public final void D(String str, String str2, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("slug", str);
            jSONObject.put("status", str2);
            v("invoice_closed", jSONObject);
            tk4.b("invoice_closed " + jSONObject);
            if (z || !Objects.equals(this.f0, str)) {
                return;
            }
            this.f0 = null;
        } catch (JSONException e) {
            tk4.g(e, true);
        }
    }

    public final void E(Uri uri, String str, boolean z, boolean z2, boolean z3) {
        if (System.currentTimeMillis() - this.T <= 10000 || !z2) {
            this.T = 0L;
            boolean[] zArr = {false};
            if (m31.g(uri, false, zArr) && !zArr[0] && this.c != null) {
                setKeyboardFocusable(false);
            }
            m31.t(getContext(), uri, true, z, false, null, str, false, true, z3, false);
        }
    }

    public abstract void H(hy0 hy0Var);

    public final void J() {
        e("preserveWebView");
        this.F0 = true;
        if (this.s0) {
            v("visibility_changed", x(Boolean.FALSE, "is_visible"));
            this.w0++;
        }
        hy0 hy0Var = this.a;
        if (hy0Var != null) {
            hy0Var.f(null, null);
            this.a.setCloseListener(null);
        }
        BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = this.v0;
        if (botWebViewContainer$BotWebViewProxy != null) {
            botWebViewContainer$BotWebViewProxy.a = null;
        }
        BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = this.y0;
        if (botWebViewContainer$WebViewProxy != null) {
            botWebViewContainer$WebViewProxy.a = null;
        }
    }

    public final void L(int i, hy0 hy0Var, Object obj, String str, boolean z) {
        this.Q = i;
        this.F0 = false;
        boolean z2 = this.s0;
        if (z2) {
            this.w0++;
            this.x0 = z;
            this.K0 = z ? i(str) : null;
        }
        V(hy0Var, obj);
        if (z2) {
            v("visibility_changed", x(Boolean.TRUE, "is_visible"));
        }
    }

    public final void M(int i, boolean z) {
        if (z || i != this.M0) {
            v("content_safe_area_changed", z("left", 0, "top", Float.valueOf(i / cn.p), "right", 0, "bottom", 0));
            this.M0 = i;
        }
    }

    public final void N(Rect rect, boolean z) {
        if (rect != null) {
            Rect rect2 = this.L0;
            if (z || !rect2.equals(rect)) {
                v("safe_area_changed", z("left", Float.valueOf(rect.left / cn.p), "top", Float.valueOf(rect.top / cn.p), "right", Float.valueOf(rect.right / cn.p), "bottom", Float.valueOf(rect.bottom / cn.p)));
                rect2.set(rect);
            }
        }
    }

    public final void O() {
        try {
            if (this.K != null) {
                C(this.v0, d(), "web_app_setup_main_button", this.K);
            }
            if (this.P != null) {
                C(this.v0, d(), "web_app_setup_secondary_button", this.P);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void P(jy0 jy0Var, kw0 kw0Var, String str) {
        if (kw0Var == null || this.b0 == null) {
            return;
        }
        boolean z = true;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("req_id");
            try {
                String optString = jSONObject.optString("key");
                if (optString == null) {
                    u(jy0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                    return;
                }
                try {
                    ArrayList h = kw0Var.h(optString);
                    if (h.isEmpty()) {
                        u(jy0Var, "secure_storage_failed", y("req_id", string, "error", "RESTORE_UNAVAILABLE"));
                        return;
                    }
                    Context context = getContext();
                    dx0 dx0Var = new dx0(this, jy0Var, string, kw0Var, optString);
                    e T = LaunchActivity.T();
                    h8c resourceProvider = T != null ? T.getResourceProvider() : null;
                    String[] strArr = new String[1];
                    boolean[] zArr = new boolean[1];
                    i01 h2 = dg9.h(1, resourceProvider, context, false);
                    LinearLayout j = dg9.j(context, 1);
                    yg0 yg0Var = new yg0(context);
                    TLRPC.User a2 = pq7.v1(kw0Var.a).a2(Long.valueOf(kw0Var.b));
                    le0 le0Var = new le0((h8c) null);
                    le0Var.q(a2);
                    yg0Var.g(a2, le0Var);
                    j.addView(yg0Var, mgf.t(80, 80, 49, 0, 21, 0, 13));
                    int i = l8c.A6;
                    TextView b = lpf.b(context, 20.0f, i, true, null);
                    b.setText(xo6.M0(2131752933, null));
                    b.setGravity(17);
                    j.addView(b, mgf.t(-1, -2, 7, 32, 0, 32, 10));
                    TextView b2 = lpf.b(context, 14.0f, i, false, null);
                    dg9.r(null, null, 2131752934, new Object[]{km3.G(null, null, a2)}, b2);
                    b2.setGravity(17);
                    j.addView(b2, mgf.t(-1, -2, 7, 32, 0, 32, 19));
                    s5c s5cVar = new s5c(context, resourceProvider);
                    int i2 = -1;
                    ColorDrawable colorDrawable = new ColorDrawable(-1);
                    s5cVar.setBackground(new sr2(colorDrawable, l8c.X0(context, R.drawable.greydivider, l8c.u0(l8c.V6, resourceProvider))));
                    n9c.x(s5cVar, colorDrawable, l8c.U6, resourceProvider, PorterDuff.Mode.SRC_IN);
                    s5cVar.setFixedSize(12);
                    j.addView(s5cVar, mgf.t(-1, 12, 7, 0, 0, 0, 0));
                    xr5 xr5Var = new xr5(context, resourceProvider);
                    xr5Var.setText(xo6.M0(2131752935, null));
                    j.addView(xr5Var, mgf.t(-1, -2, 7, 0, 0, 0, 0));
                    f81 f81Var = new f81(resourceProvider, context, true);
                    ArrayList arrayList = new ArrayList();
                    int i3 = 0;
                    while (i3 < h.size()) {
                        jw0 jw0Var = (jw0) h.get(i3);
                        boolean z2 = z;
                        iw0 iw0Var = new iw0(jw0Var, i3 < h.size() + (-1) ? z2 : false, context);
                        int i4 = l8c.c6;
                        dx0 dx0Var2 = dx0Var;
                        l4a d0 = l8c.d0(l8c.u0(i4, resourceProvider), 2, i2);
                        j9c M = n9c.M(i4);
                        iw0Var.setBackground(d0);
                        n9c.j(iw0Var, d0, null, M, resourceProvider);
                        int i5 = i2;
                        iw0Var.setOnClickListener(new xh((Object) strArr, (Object) jw0Var, (Object) arrayList, (Object) f81Var, (byte) 5));
                        j.addView(iw0Var, mgf.o(i5, 56));
                        arrayList.add(iw0Var);
                        i3++;
                        dx0Var = dx0Var2;
                        i2 = i5;
                        z = z2;
                    }
                    dx0 dx0Var3 = dx0Var;
                    f81Var.i(xo6.M0(2131752937, null), false, z);
                    f81Var.setEnabled(strArr[0] != null);
                    j.addView(f81Var, mgf.t(-1, 48, 7, 8, 8, 8, 4));
                    h2.Q = j;
                    h2.H(l8c.b5);
                    f81Var.setOnClickListener(new xh((Object) zArr, (Object) dx0Var3, (Object) strArr, (Object) h2, (byte) 6));
                    h2.setOnDismissListener(new ch(zArr, dx0Var3, (byte) 6));
                    h2.show();
                } catch (Exception e) {
                    u(jy0Var, "secure_storage_failed", y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception unused) {
                u(jy0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    public final void R(String[] strArr, oy2 oy2Var) {
        for (String str : strArr) {
            if (getContext().checkSelfPermission(str) != 0) {
                this.c0 = new o57((Object) this, (Object) oy2Var, (Object) strArr, (byte) 28);
                Activity activity = this.d0;
                if (activity != null) {
                    activity.requestPermissions(strArr, 4000);
                    return;
                }
                return;
            }
        }
        oy2Var.accept(Boolean.TRUE);
    }

    public void S(String str, boolean z) {
        hy0 hy0Var = this.a;
        boolean z2 = hy0Var == null || !hy0Var.canGoBack();
        hy0 hy0Var2 = this.a;
        G(z2, hy0Var2 == null || !hy0Var2.canGoForward());
        hy0 hy0Var3 = this.a;
        if (hy0Var3 != null) {
            hy0Var3.b = true;
        }
        if (this.R) {
            e("setPageLoaded: already loaded");
            return;
        }
        ge0 ge0Var = this.s;
        if (!z || hy0Var3 == null || ge0Var == null) {
            if (hy0Var3 != null) {
                hy0Var3.setAlpha(1.0f);
            }
            if (ge0Var != null) {
                ge0Var.setAlpha(0.0f);
                ge0Var.setVisibility(8);
            }
        } else {
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.a, (Property<hy0, Float>) property, 1.0f), ObjectAnimator.ofFloat(ge0Var, (Property<ge0, Float>) property, 0.0f));
            animatorSet.addListener(new g0(this, (byte) 28));
            animatorSet.start();
        }
        this.b = str;
        e("setPageLoaded: isPageLoaded = true!");
        this.R = true;
        this.c.getClass();
    }

    public final void T(jy0 jy0Var, kw0 kw0Var, String str, String str2, String str3) {
        if (kw0Var == null || this.b0 == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("req_id");
            try {
                String optString = jSONObject.optString("key");
                if (optString == null) {
                    u(jy0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                    return;
                }
                try {
                    try {
                        kw0Var.n(optString, jSONObject.optString("value"));
                        u(jy0Var, str2, x(string, "req_id"));
                    } catch (RuntimeException e) {
                        u(jy0Var, str3, y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused) {
                    u(jy0Var, str3, y("req_id", string, "error", "VALUE_INVALID"));
                }
            } catch (Exception unused2) {
                u(jy0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    public final void U() {
        hy0 hy0Var = this.a;
        if (hy0Var == null || !this.s0) {
            return;
        }
        hy0Var.removeJavascriptInterface("TelegramWebviewProxy");
        if (!end.a("WEB_MESSAGE_LISTENER")) {
            e("Bot WebMessageListener is unsupported; native bridge disabled");
            return;
        }
        Set singleton = Collections.singleton("*");
        hy0 hy0Var2 = this.a;
        if (!hy0Var2.V) {
            bnd.a(hy0Var2, "TelegramWebviewProxyMessage", singleton, new wg0(hy0Var2, (byte) 16));
            this.a.V = true;
        }
        if (end.a("DOCUMENT_START_SCRIPT")) {
            hy0 hy0Var3 = this.a;
            if (hy0Var3.W == null) {
                boolean z = bnd.a;
                if (!end.d.b()) {
                    yid.d("This method is not supported by the current version of the framework and the current WebView APK");
                    return;
                }
                gnd c = bnd.c(hy0Var3);
                hy0Var3.W = new eg9((ScriptHandlerBoundaryInterface) m11.a(ScriptHandlerBoundaryInterface.class, c.a.addDocumentStartJavaScript("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};", (String[]) singleton.toArray(new String[0]))), (byte) 10);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(32:0|1|(1:3)|(1:5)|6|(2:7|8)|(3:10|(1:12)(1:93)|(23:14|15|(3:17|(1:21)|22)(1:91)|23|(1:25)(1:90)|26|(1:28)|29|(2:31|(1:33))|34|(1:36)|37|38|(5:40|(1:42)(1:(1:51)(1:52))|43|(2:45|(1:47)(1:48))|49)|53|54|(1:58)|59|(1:63)|64|(5:66|(1:68)|69|(1:71)|72)(5:76|(1:78)|79|(1:81)(1:(1:84))|82)|73|74))|94|15|(0)(0)|23|(0)(0)|26|(0)|29|(0)|34|(0)|37|38|(0)|53|54|(8:56|58|59|(2:61|63)|64|(0)(0)|73|74)|85|58|59|(0)|64|(0)(0)|73|74) */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ad, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ae, code lost:
    
        tk4.g(r0, true);
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0116 A[Catch: Exception -> 0x01ad, TryCatch #0 {Exception -> 0x01ad, blocks: (B:38:0x00e9, B:40:0x0116, B:43:0x0136, B:45:0x0151, B:47:0x0157, B:48:0x015c, B:49:0x017b, B:53:0x01a9), top: B:37:0x00e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V(hy0 hy0Var, Object obj) {
        hy0 hy0Var2;
        WebSettings settings;
        File file;
        TLRPC.User user;
        boolean z;
        String str = "";
        hy0 hy0Var3 = this.a;
        if (hy0Var3 != null) {
            hy0Var3.destroy();
            removeView(this.a);
        }
        if (hy0Var != null) {
            cn.F2(hy0Var);
        }
        try {
        } catch (Exception e) {
            tk4.g(e, true);
        }
        if (yxa.F0) {
            if (!(this.T0 != null)) {
                z = true;
                WebView.setWebContentsDebuggingEnabled(z);
                if (hy0Var != null) {
                    Context context = getContext();
                    boolean z2 = this.s0;
                    long j = 0;
                    if (z2 && (user = this.b0) != null) {
                        j = user.id;
                    }
                    hy0Var2 = new hy0(context, z2, j);
                } else {
                    hy0Var2 = hy0Var;
                }
                this.a = hy0Var2;
                if (this.s0) {
                    CookieManager cookieManager = CookieManager.getInstance();
                    cookieManager.setAcceptCookie(true);
                    cookieManager.setAcceptThirdPartyCookies(this.a, true);
                    CookieManager.getInstance().flush();
                    this.a.f = this.z0;
                } else {
                    hy0Var2.setBackgroundColor(h(l8c.X5));
                }
                if (!pq7.v1(this.Q).r4.U1.f) {
                    this.a.setLayerType(2, null);
                }
                this.a.f(this, this.d);
                this.a.setCloseListener(this.H0);
                settings = this.a.getSettings();
                settings.setJavaScriptEnabled(true);
                settings.setGeolocationEnabled(true);
                settings.setDomStorageEnabled(true);
                settings.setDatabaseEnabled(true);
                settings.setSupportMultipleWindows(true);
                settings.setAllowFileAccess(false);
                settings.setAllowContentAccess(false);
                settings.setAllowFileAccessFromFileURLs(false);
                settings.setAllowUniversalAccessFromFileURLs(false);
                if (!this.s0) {
                    settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
                    settings.setCacheMode(-1);
                    settings.setSaveFormData(true);
                    settings.setSavePassword(true);
                    settings.setSupportZoom(true);
                    settings.setBuiltInZoomControls(true);
                    settings.setDisplayZoomControls(false);
                    settings.setUseWideViewPort(true);
                    settings.setLoadWithOverviewMode(true);
                    if (Build.VERSION.SDK_INT >= 26) {
                        settings.setSafeBrowsingEnabled(true);
                    }
                }
                if (this.T0 != null) {
                    settings.setMediaPlaybackRequiresUserGesture(false);
                }
                String replace = settings.getUserAgentString().replace("; wv)", ")");
                StringBuilder sb = new StringBuilder("(Linux; Android ");
                String str2 = Build.VERSION.RELEASE;
                sb.append(str2);
                sb.append("; K)");
                String replaceAll = replace.replaceAll("\\(Linux; Android.+;[^)]+\\)", sb.toString()).replaceAll("Version/[\\d\\.]+ ", "");
                if (this.s0) {
                    PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                    int o = yxa.o();
                    String str3 = o == 0 ? "LOW" : o == 1 ? "AVERAGE" : "HIGH";
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(replaceAll);
                    sb2.append(" Telegram-Android/");
                    sb2.append(packageInfo.versionName);
                    sb2.append(" (");
                    String str4 = Build.MANUFACTURER;
                    if (str4 != null) {
                        if (str4.length() <= 1) {
                            str = str4.toUpperCase();
                        } else {
                            str = str4.substring(0, 1).toUpperCase() + str4.substring(1).toLowerCase();
                        }
                    }
                    sb2.append(str);
                    sb2.append(" ");
                    sb2.append(Build.MODEL);
                    sb2.append("; Android ");
                    sb2.append(str2);
                    sb2.append("; SDK ");
                    sb2.append(Build.VERSION.SDK_INT);
                    sb2.append("; ");
                    sb2.append(str3);
                    sb2.append(")");
                    replaceAll = sb2.toString();
                }
                settings.setUserAgentString(replaceAll);
                settings.setTextSize(WebSettings.TextSize.NORMAL);
                file = new File(a.h(), "webview_database");
                if ((file.exists() && file.isDirectory()) || file.mkdirs()) {
                    settings.setDatabasePath(file.getAbsolutePath());
                }
                GeolocationPermissions.getInstance().clearAll();
                this.a.setVerticalScrollBarEnabled(false);
                if (hy0Var == null && this.s0) {
                    this.a.setAlpha(0.0f);
                }
                addView(this.a);
                if (this.s0) {
                    if (obj instanceof BotWebViewContainer$BotWebViewProxy) {
                        this.v0 = (BotWebViewContainer$BotWebViewProxy) obj;
                    }
                    BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = this.v0;
                    if (botWebViewContainer$BotWebViewProxy == null) {
                        botWebViewContainer$BotWebViewProxy = new BotWebViewContainer$BotWebViewProxy();
                        botWebViewContainer$BotWebViewProxy.a = this;
                        this.v0 = botWebViewContainer$BotWebViewProxy;
                    }
                    botWebViewContainer$BotWebViewProxy.a = this;
                    U();
                } else {
                    if (obj instanceof BotWebViewContainer$WebViewProxy) {
                        this.y0 = (BotWebViewContainer$WebViewProxy) obj;
                    }
                    BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = this.y0;
                    if (botWebViewContainer$WebViewProxy == null) {
                        hy0 hy0Var4 = this.a;
                        BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy2 = new BotWebViewContainer$WebViewProxy(hy0Var4, this);
                        this.y0 = botWebViewContainer$WebViewProxy2;
                        hy0Var4.addJavascriptInterface(botWebViewContainer$WebViewProxy2, "TelegramWebviewProxy");
                    } else if (hy0Var == null) {
                        this.a.addJavascriptInterface(botWebViewContainer$WebViewProxy, "TelegramWebviewProxy");
                    }
                    this.y0.a = this;
                }
                H(this.a);
                U0 = false;
            }
        }
        z = false;
        WebView.setWebContentsDebuggingEnabled(z);
        if (hy0Var != null) {
        }
        this.a = hy0Var2;
        if (this.s0) {
        }
        if (!pq7.v1(this.Q).r4.U1.f) {
        }
        this.a.f(this, this.d);
        this.a.setCloseListener(this.H0);
        settings = this.a.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setGeolocationEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setSupportMultipleWindows(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        if (!this.s0) {
        }
        if (this.T0 != null) {
        }
        String replace2 = settings.getUserAgentString().replace("; wv)", ")");
        StringBuilder sb3 = new StringBuilder("(Linux; Android ");
        String str22 = Build.VERSION.RELEASE;
        sb3.append(str22);
        sb3.append("; K)");
        String replaceAll2 = replace2.replaceAll("\\(Linux; Android.+;[^)]+\\)", sb3.toString()).replaceAll("Version/[\\d\\.]+ ", "");
        if (this.s0) {
        }
        settings.setUserAgentString(replaceAll2);
        settings.setTextSize(WebSettings.TextSize.NORMAL);
        file = new File(a.h(), "webview_database");
        if (file.exists()) {
            settings.setDatabasePath(file.getAbsolutePath());
            GeolocationPermissions.getInstance().clearAll();
            this.a.setVerticalScrollBarEnabled(false);
            if (hy0Var == null) {
                this.a.setAlpha(0.0f);
            }
            addView(this.a);
            if (this.s0) {
            }
            H(this.a);
            U0 = false;
        }
        settings.setDatabasePath(file.getAbsolutePath());
        GeolocationPermissions.getInstance().clearAll();
        this.a.setVerticalScrollBarEnabled(false);
        if (hy0Var == null) {
        }
        addView(this.a);
        if (this.s0) {
        }
        H(this.a);
        U0 = false;
    }

    public final void W(int i, ef efVar, Runnable runnable) {
        if (efVar == null || k(i)) {
            return;
        }
        efVar.setOnDismissListener(new ch(this, runnable, (byte) 7));
        this.g0 = efVar;
        efVar.n0 = false;
        efVar.show();
        if (this.P0 != i) {
            this.P0 = i;
            this.Q0 = 0;
            this.R0 = 0L;
        }
        this.Q0++;
    }

    public final void Y(String str) {
        g(xo6.M0(2131743325, "UnknownError").concat(str != null ? ": ".concat(str) : ""));
    }

    public final void a() {
        if (this.a != null || this.h) {
            return;
        }
        try {
            setupWebView(null);
        } catch (Throwable th) {
            tk4.g(th, true);
            this.s.setVisibility(8);
            this.h = true;
            this.f.setVisibility(0);
            hy0 hy0Var = this.a;
            if (hy0Var != null) {
                removeView(hy0Var);
            }
        }
    }

    public final void b(jy0 jy0Var, kw0 kw0Var, String str, String str2, String str3) {
        if (kw0Var == null || this.b0 == null) {
            return;
        }
        try {
            String string = new JSONObject(str).getString("req_id");
            try {
                kw0Var.m(new JSONObject());
                u(jy0Var, str2, x(string, "req_id"));
            } catch (RuntimeException e) {
                u(jy0Var, str3, y("req_id", string, "error", e.getMessage()));
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    public final void c() {
        if (this.b0 == null) {
            return;
        }
        tr0 tr0Var = this.n0;
        if (tr0Var == null) {
            this.n0 = tr0.b(getContext(), this.Q, this.b0.id);
        } else {
            tr0Var.f();
        }
    }

    public final jy0 d() {
        hy0 hy0Var = this.a;
        long j = this.w0;
        boolean z = this.x0;
        String str = this.K0;
        jy0 jy0Var = new jy0();
        jy0Var.c = this;
        jy0Var.d = hy0Var;
        jy0Var.a = j;
        jy0Var.b = z;
        jy0Var.e = str;
        return jy0Var;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        o57 o57Var;
        Uri[] uriArr;
        if (i == j38.w4) {
            hy0 hy0Var = this.a;
            if (hy0Var != null) {
                hy0Var.setBackgroundColor(h(l8c.X5));
            }
            if (!this.u0) {
                int i3 = l8c.tj;
                int h = h(i3);
                this.t0 = h;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN);
                ge0 ge0Var = this.s;
                ge0Var.setColorFilter(porterDuffColorFilter);
                q0c q0cVar = this.r;
                if (q0cVar != null) {
                    q0cVar.m = Integer.valueOf(this.t0);
                    this.r.d(1.0f, i3, this.e);
                }
                ge0Var.invalidate();
            }
            w();
            return;
        }
        if (i != j38.l5) {
            if (i == j38.m5) {
                int intValue = ((Integer) objArr[0]).intValue();
                if (intValue != 4000 || (o57Var = this.c0) == null) {
                    return;
                }
                o57Var.run();
                this.c0 = null;
                return;
            }
            return;
        }
        int intValue2 = ((Integer) objArr[0]).intValue();
        int intValue3 = ((Integer) objArr[1]).intValue();
        Intent intent = (Intent) objArr[2];
        if (intValue2 != 3000 || this.y == null) {
            return;
        }
        if (intValue3 == -1 && intent != null) {
            if (intent.getClipData() != null) {
                ClipData clipData = intent.getClipData();
                uriArr = new Uri[clipData.getItemCount()];
                for (int i4 = 0; i4 < clipData.getItemCount(); i4++) {
                    uriArr[i4] = clipData.getItemAt(i4).getUri();
                }
            } else if (intent.getData() != null) {
                uriArr = new Uri[]{intent.getData()};
            }
            this.y.onReceiveValue(uriArr);
            this.y = null;
        }
        uriArr = null;
        this.y.onReceiveValue(uriArr);
        this.y = null;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.s) {
            if (this.w) {
                canvas.save();
                canvas.translate(0.0f, (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - ((View) getParent()).getTranslationY()) / 2.0f);
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            if (this.w) {
                canvas.restore();
            }
            if (!this.w) {
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                this.n.a(0.0f, canvas, rectF, this);
                invalidate();
            }
            return drawChild;
        }
        if (view == this.f) {
            canvas.save();
            canvas.translate(0.0f, (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - ((View) getParent()).getTranslationY()) / 2.0f);
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        }
        if (view == this.a) {
            if (cn.n0) {
                return true;
            }
            if (getLayerType() == 2 && !canvas.isHardwareAccelerated()) {
                return true;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(String str) {
        tk4.b("[webviewcontainer] #" + this.S0 + " " + str);
    }

    public final void f() {
        e("destroyWebView preserving=" + this.F0);
        hy0 hy0Var = this.a;
        if (hy0Var != null) {
            if (hy0Var.getParent() != null) {
                removeView(this.a);
            }
            if (!this.F0) {
                this.a.destroy();
                I(this.a);
            }
            this.R = false;
            if (this.n0 != null) {
                this.n0 = null;
            }
            if (this.q0 != null) {
                this.q0 = null;
            }
            if (this.r0 != null) {
                this.r0 = null;
            }
            st0 st0Var = this.o0;
            if (st0Var != null) {
                st0Var.f.remove(this.O0);
                this.o0 = null;
                this.N0 = null;
            }
        }
    }

    public final void g(String str) {
        new d61(this, this.e).Q(R.raw.error, 36, str).j();
    }

    public BotWebViewContainer$BotWebViewProxy getBotProxy() {
        return this.v0;
    }

    public int getMinHeight() {
        if (!(getParent() instanceof t52)) {
            return 0;
        }
        t52 t52Var = (t52) getParent();
        if (t52Var.N) {
            return (int) ((t52Var.getMeasuredHeight() - t52Var.getOffsetY()) + this.D0);
        }
        return 0;
    }

    public String getOriginHost() {
        hy0 hy0Var = this.a;
        if (hy0Var == null) {
            return null;
        }
        return i(hy0Var.getUrl());
    }

    public BotWebViewContainer$WebViewProxy getProxy() {
        return this.y0;
    }

    public String getTrustedOrigin() {
        return this.K0;
    }

    public String getUrlLoaded() {
        return this.b;
    }

    public hy0 getWebView() {
        return this.a;
    }

    public final int h(int i) {
        h8c h8cVar = this.e;
        return h8cVar != null ? h8cVar.h(i) : l8c.v0(null, i, false);
    }

    public final void j(jy0 jy0Var, kw0 kw0Var, String str, String str2, String str3) {
        Object obj;
        JSONObject jSONObject;
        if (kw0Var == null || this.b0 == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            String string = jSONObject2.getString("req_id");
            try {
                String optString = jSONObject2.optString("key");
                if (optString == null) {
                    u(jy0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                    return;
                }
                try {
                    Pair f = kw0Var.f(optString);
                    if (!kw0Var.d || (obj = f.first) != null) {
                        u(jy0Var, str2, y("req_id", string, "value", f.first));
                        return;
                    }
                    Object obj2 = f.second;
                    try {
                        jSONObject = new JSONObject();
                        jSONObject.put("req_id", string);
                        jSONObject.put("value", obj);
                        jSONObject.put("can_restore", obj2);
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    u(jy0Var, str2, jSONObject);
                } catch (RuntimeException e) {
                    u(jy0Var, str3, y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception unused2) {
                u(jy0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    public final boolean k(int i) {
        if (this.g0 != null || (this.R0 > 0 && System.currentTimeMillis() < this.R0)) {
            return true;
        }
        if (this.P0 != i || this.Q0 <= 3) {
            return false;
        }
        this.R0 = System.currentTimeMillis() + 3000;
        this.Q0 = 0;
        return true;
    }

    public final void l(boolean z, boolean z2) {
        boolean z3;
        invalidate();
        if ((this.R || z2) && (z3 = this.s0) && (getParent() instanceof t52)) {
            t52 t52Var = (t52) getParent();
            byte b = 0;
            if (z) {
                this.S = t52Var.getSwipeOffsetY() == t52Var.getTopActionBarOffsetY() + (-t52Var.getOffsetY());
            }
            int max = Math.max(getMinHeight(), (int) (t52Var.getTopActionBarOffsetY() + ((t52Var.getMeasuredHeight() - t52Var.getOffsetY()) - t52Var.getSwipeOffsetY()) + this.D0));
            if (!z2 && max == this.A0 && this.B0 == z && this.C0 == this.S) {
                return;
            }
            this.A0 = max;
            this.B0 = z;
            this.C0 = this.S;
            String str = "{height:" + (max / cn.p) + ",is_state_stable:" + z + ",is_expanded:" + this.S + "}";
            if (!z3 || o()) {
                j38.f(this.Q).d(new fx0(this, yz6.m("window.Telegram.WebView.receiveEvent('viewport_changed', ", str, ");"), b));
            } else {
                e("notifyEvent viewport_changed dropped for untrusted document");
            }
        }
    }

    public final boolean m(jy0 jy0Var) {
        boolean z;
        if (jy0Var == null) {
            return false;
        }
        String str = (String) jy0Var.e;
        if (((my0) jy0Var.c) != this || ((hy0) jy0Var.d) != this.a || jy0Var.a != this.w0 || (z = jy0Var.b) != this.x0) {
            return false;
        }
        if (z) {
            return !TextUtils.isEmpty(str) && TextUtils.equals(str, this.K0) && TextUtils.equals(str, getOriginHost());
        }
        return true;
    }

    public final boolean o() {
        if (this.a == null) {
            return false;
        }
        if (this.x0) {
            return !TextUtils.isEmpty(this.K0) && TextUtils.equals(this.K0, getOriginHost());
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e("attached");
        j38.e().b(this, j38.w4);
        j38.e().b(this, j38.l5);
        j38.e().b(this, j38.m5);
        setTag(R.id.bulletin_delegate_tag, new k00(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e("detached");
        j38.e().n(this, j38.w4);
        j38.e().n(this, j38.l5);
        j38.e().n(this, j38.m5);
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.E0;
        if (i3 >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
        this.n.f = getMeasuredWidth();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.e0) {
            return;
        }
        l(true, false);
    }

    public final void p(int i, long j) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        TL_bots.BotInfo botInfo;
        TL_bots.botAppSettings botappsettings;
        TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon;
        TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(j));
        TLRPC.UserFull b2 = pq7.v1(i).b2(j);
        String p = uwc.p(a2);
        ge0 ge0Var = this.s;
        if (p != null && p.equals("DurgerKingBot")) {
            ge0Var.setVisibility(0);
            ge0Var.setAlpha(1.0f);
            ge0Var.p(null, null, r0c.g(R.raw.durgerking_placeholder, Integer.valueOf(h(l8c.U6))));
            setupFlickerParams(false);
            return;
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = x57.e0(i).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                tL_attachMenuBot = null;
                break;
            }
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
            i2++;
            tL_attachMenuBot = tL_attachMenuBot2;
            if (tL_attachMenuBot.bot_id == j) {
                break;
            }
        }
        boolean z = true;
        if (tL_attachMenuBot != null) {
            ArrayList<TLRPC.TL_attachMenuBotIcon> arrayList2 = tL_attachMenuBot.icons;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    tL_attachMenuBotIcon = null;
                    break;
                }
                TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon2 = arrayList2.get(i3);
                i3++;
                tL_attachMenuBotIcon = tL_attachMenuBotIcon2;
                if (tL_attachMenuBotIcon.name.equals("placeholder_static")) {
                    break;
                }
            }
            if (tL_attachMenuBotIcon == null) {
                tL_attachMenuBotIcon = x57.m0(tL_attachMenuBot);
            } else {
                z = false;
            }
            if (tL_attachMenuBotIcon != null) {
                ge0Var.setVisibility(0);
                ge0Var.setAlpha(1.0f);
                ge0Var.m(xz5.b(tL_attachMenuBotIcon.icon), null, null, tL_attachMenuBot);
                setupFlickerParams(z);
                return;
            }
            return;
        }
        h8c h8cVar = this.e;
        if (b2 != null && (botInfo = b2.bot_info) != null && (botappsettings = botInfo.app_settings) != null && botappsettings.placeholder_svg_path != null) {
            ge0Var.setVisibility(0);
            ge0Var.setAlpha(1.0f);
            q0c i4 = r0c.i(512, 512, b2.bot_info.app_settings.placeholder_svg_path);
            this.r = i4;
            if (i4 != null) {
                i4.m = Integer.valueOf(this.t0);
                this.r.d(1.0f, l8c.tj, h8cVar);
            }
            ge0Var.p(null, null, this.r);
            setupFlickerParams(true);
            return;
        }
        Path path = new Path();
        RectF rectF = cn.P;
        rectF.set(106.66499f, 106.66499f, 240.355f, 240.355f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 106.66499f, 405.335f, 240.355f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(106.66499f, 271.645f, 240.355f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 271.645f, 405.335f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        ge0Var.setVisibility(0);
        ge0Var.setAlpha(1.0f);
        q0c i5 = r0c.i(512, 512, path);
        this.r = i5;
        if (i5 != null) {
            i5.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, l8c.tj, h8cVar);
        }
        ge0Var.p(null, null, this.r);
        setupFlickerParams(true);
    }

    public final void q(int i, String str, boolean z) {
        this.Q = i;
        if (this.s0) {
            this.w0++;
            this.x0 = z;
            this.K0 = z ? i(str) : null;
            if (this.a != null) {
                U();
            }
        }
        j38.f(i).d(new fx0(this, str, (byte) 1));
    }

    public final void s(jy0 jy0Var) {
        if (this.b0 != null) {
            c();
            tr0 tr0Var = this.n0;
            if (tr0Var == null) {
                return;
            }
            try {
                u(jy0Var, "biometry_info_received", tr0Var.e());
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    public void setBotUser(TLRPC.User user) {
        this.b0 = user;
    }

    public void setDelegate(px0 px0Var) {
        this.c = px0Var;
    }

    public void setFlickerViewColor(int i) {
        int a = cn.B(i) > 0.7f ? l8c.a(0.0f, -0.15f, i) : l8c.a(0.025f, 0.15f, i);
        if (this.t0 == a) {
            return;
        }
        this.t0 = a;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(a, PorterDuff.Mode.SRC_IN);
        ge0 ge0Var = this.s;
        ge0Var.setColorFilter(porterDuffColorFilter);
        q0c q0cVar = this.r;
        if (q0cVar != null) {
            q0cVar.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, l8c.tj, this.e);
        }
        this.u0 = true;
        ge0Var.invalidate();
        invalidate();
    }

    public void setForceHeight(int i) {
        if (this.E0 == i) {
            return;
        }
        this.E0 = i;
        requestLayout();
    }

    public void setIsBackButtonVisible(boolean z) {
        this.V = z;
    }

    public void setOnCloseRequestedListener(Runnable runnable) {
        this.H0 = runnable;
        hy0 hy0Var = this.a;
        if (hy0Var != null) {
            hy0Var.setCloseListener(runnable);
        }
    }

    public void setOnVerifiedAge(hyc hycVar) {
        this.T0 = hycVar;
    }

    public void setOpener(hy0 hy0Var) {
        hy0 hy0Var2;
        this.z0 = hy0Var;
        if (this.s0 || (hy0Var2 = this.a) == null) {
            return;
        }
        hy0Var2.f = hy0Var;
    }

    public void setParentActivity(Activity activity) {
        this.d0 = activity;
    }

    public void setViewPortByMeasureSuppressed(boolean z) {
        this.e0 = z;
    }

    public void setViewPortHeightOffset(float f) {
        this.D0 = f;
    }

    public void setWasOpenedByBot(ind indVar) {
        this.J0 = indVar;
    }

    public void setWasOpenedByLinkIntent(boolean z) {
        this.I0 = z;
    }

    public void setWebViewProgressListener(oy2 oy2Var) {
        this.x = oy2Var;
    }

    public void setWebViewScrollListener(ly0 ly0Var) {
        this.d = ly0Var;
        hy0 hy0Var = this.a;
        if (hy0Var != null) {
            hy0Var.f(this, ly0Var);
        }
    }

    public final void u(jy0 jy0Var, String str, JSONObject jSONObject) {
        if (m(jy0Var)) {
            v(str, jSONObject);
            return;
        }
        e("notifyEvent " + str + " dropped after document change");
    }

    @Override // e8c
    public final void updateColors() {
        ge0 ge0Var;
        int h;
        try {
            if (this.a != null && (h = h(l8c.X5)) != this.G0) {
                this.G0 = h;
                this.a.setBackgroundColor(h);
            }
            if (this.u0 || (ge0Var = this.s) == null) {
                return;
            }
            int i = this.t0;
            int i2 = l8c.tj;
            if (i != h(i2)) {
                int h2 = h(i2);
                this.t0 = h2;
                ge0Var.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                q0c q0cVar = this.r;
                if (q0cVar != null) {
                    q0cVar.m = Integer.valueOf(this.t0);
                }
                ge0Var.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void v(String str, JSONObject jSONObject) {
        if (this.s0 && !o()) {
            e("notifyEvent " + str + " dropped for untrusted document");
            return;
        }
        e("notifyEvent " + str);
        j38.f(this.Q).d(new fx0(this, "window.Telegram.WebView.receiveEvent('" + str + "', " + jSONObject + ");", (byte) 0));
    }

    public final void w() {
        JSONObject jSONObject;
        JSONObject u;
        try {
            u = sz0.u(this.e, true);
        } catch (Exception e) {
            tk4.g(e, true);
        }
        if (u != null) {
            jSONObject = new JSONObject().put("theme_params", u);
            v("theme_changed", jSONObject);
        }
        jSONObject = new JSONObject();
        v("theme_changed", jSONObject);
    }

    public void F() {
    }

    public void I(hy0 hy0Var) {
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setKeyboardFocusable(boolean z) {
    }

    public void B(boolean z, String str) {
    }

    public void G(boolean z, boolean z2) {
    }
}
