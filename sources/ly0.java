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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class ly0 extends FrameLayout implements r28, w6c {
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
    public amd J0;
    public String K;
    public String K0;
    public int L;
    public final Rect L0;
    public int M;
    public int M0;
    public String N;
    public iy0 N0;
    public String O;
    public final ww0 O0;
    public String P;
    public int P0;
    public int Q;
    public int Q0;
    public boolean R;
    public long R0;
    public boolean S;
    public final int S0;
    public long T;
    public zwc T0;
    public long U;
    public boolean V;
    public boolean W;
    public gy0 a;
    public boolean a0;
    public String b;
    public TLRPC.User b0;
    public ox0 c;
    public z47 c0;
    public ky0 d;
    public Activity d0;
    public final z6c e;
    public boolean e0;
    public final TextView f;
    public String f0;
    public ef g0;
    public boolean h;
    public int h0;
    public long i0;
    public long j0;
    public jd1 k0;
    public boolean l0;
    public String m0;
    public final hh1 n;
    public sr0 n0;
    public rt0 o0;
    public ks0 p0;
    public jw0 q0;
    public jzb r;
    public jw0 r0;
    public final ge0 s;
    public final boolean s0;
    public int t0;
    public boolean u0;
    public BotWebViewContainer$BotWebViewProxy v0;
    public boolean w;
    public long w0;
    public my2 x;
    public boolean x0;
    public ValueCallback y;
    public BotWebViewContainer$WebViewProxy y0;
    public gy0 z0;

    public ly0(int i, z6c z6cVar, Context context, boolean z) {
        super(context);
        hh1 hh1Var = new hh1();
        this.n = hh1Var;
        int i2 = d7c.xi;
        this.H = h(i2);
        int i3 = d7c.Bi;
        this.I = h(i3);
        this.J = "";
        this.L = h(i2);
        this.M = h(i3);
        this.N = "";
        this.O = "";
        this.Q = yuc.w0;
        this.E0 = -1;
        this.L0 = new Rect(0, 0, 0, 0);
        this.M0 = 0;
        this.O0 = new ww0(this, (byte) 2);
        this.P0 = -1;
        this.Q0 = 0;
        int i4 = V0;
        V0 = i4 + 1;
        this.S0 = i4;
        this.s0 = z;
        this.e = z6cVar;
        e("created new webview container");
        if (context instanceof Activity) {
            this.d0 = (Activity) context;
        }
        hh1Var.k = false;
        hh1Var.b(i, v28.i2);
        ge0 ge0Var = new ge0(this, context);
        this.s = ge0Var;
        int h = h(d7c.tj);
        this.t0 = h;
        ge0Var.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
        ge0Var.getImageReceiver().V0 = true;
        addView(ge0Var, eff.e(-1, -2, 48));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setText(uo6.M0(2131752856, null));
        f8c.X(textView, d7c.s6, z6cVar);
        textView.setTextSize(1, 15.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        int M = cn.M(16.0f);
        textView.setPadding(M, M, M, M);
        addView(textView, eff.e(-1, -2, 17));
        setFocusable(false);
    }

    public static WebResourceResponse K(String str, String str2, Map map) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(k31.x(Uri.parse(str2), "https", null, Q(cn.L0(str2, false)), null)).openConnection();
            httpURLConnection.setRequestMethod(str);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            httpURLConnection.connect();
            return new WebResourceResponse(httpURLConnection.getContentType().split(";", 2)[0], httpURLConnection.getContentEncoding(), httpURLConnection.getInputStream());
        } catch (Exception e) {
            rk4.g(e, true);
            return null;
        }
    }

    public static String Q(String str) {
        try {
            str = IDN.toASCII(str, 1);
        } catch (Exception e) {
            rk4.g(e, true);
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
        sb.append(cq7.w1(yuc.w0).r4.I2.f);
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
        return k31.x(Uri.parse(str), "https", null, Q, null);
    }

    public static String i(String str) {
        if (str != null && !str.isEmpty()) {
            Uri parse = Uri.parse(str);
            String scheme = parse.getScheme();
            String host = parse.getHost();
            int port = parse.getPort();
            if (scheme != null && host != null) {
                StringBuilder p = k09.p(scheme, "://", host);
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
        sb.append(cq7.w1(yuc.w0).r4.I2.f);
        return (!L0.endsWith(sb.toString()) || (str2 = (String) W0.get(L0)) == null) ? str : k31.x(Uri.parse(str), "tonsite", null, str2, null);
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

    private void setupWebView(gy0 gy0Var) {
        V(gy0Var, null);
    }

    public static void t(int i, gy0 gy0Var, iy0 iy0Var, String str, JSONObject jSONObject) {
        if (gy0Var == null) {
            return;
        }
        v28.f(i).d(new xl7(gy0Var, iy0Var, str, jSONObject, (byte) 15));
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
    public final void C(BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy, final iy0 iy0Var, String str, String str2) {
        char c;
        int i;
        final byte b;
        jd1 jd1Var;
        ly0 ly0Var;
        iy0 iy0Var2;
        TextView textView;
        TextView textView2;
        TextView textView3;
        int i2;
        jw0 jw0Var;
        jw0 jw0Var2;
        jw0 jw0Var3;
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
        jw0 jw0Var4;
        boolean z5;
        boolean z6;
        String g;
        jw0 jw0Var5;
        long j;
        String str9;
        boolean z7;
        if (this.s0) {
            if (this.a == null || this.c == null) {
                e("onEventReceived " + str + ": no webview or delegate!");
                return;
            }
            if (!m(iy0Var)) {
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
            ww0 ww0Var = this.O0;
            long j2 = 1000;
            z6c z6cVar = this.e;
            sz0 sz0Var = null;
            CharSequence charSequence = null;
            String str10 = null;
            String str11 = null;
            t01 t01Var = null;
            sz0Var = null;
            sz0Var = null;
            sz0Var = null;
            sz0Var = null;
            sz0Var = null;
            sz0Var = null;
            sz0Var = null;
            sz0Var = null;
            sz0Var = null;
            sz0Var = null;
            sz0Var = null;
            sz0Var = null;
            sz0Var = null;
            switch (c2) {
                case 0:
                    if (this.b0 != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(str2);
                            String string = jSONObject.getString("req_id");
                            String string2 = jSONObject.getString("method");
                            String obj = jSONObject.get("params").toString();
                            int i3 = this.Q;
                            gy0 gy0Var = this.a;
                            TLMethod_bots_invokeWebViewCustomMethod tLMethod_bots_invokeWebViewCustomMethod = new TLMethod_bots_invokeWebViewCustomMethod();
                            tLMethod_bots_invokeWebViewCustomMethod.bot = cq7.w1(i3).s1(this.b0.id);
                            tLMethod_bots_invokeWebViewCustomMethod.custom_method = string2;
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            tLMethod_bots_invokeWebViewCustomMethod.params = tL_dataJSON;
                            tL_dataJSON.data = obj;
                            ConnectionsManager.getInstance(i3).sendRequest(tLMethod_bots_invokeWebViewCustomMethod, new zw0((KeyEvent.Callback) this, (Object) string, i3, (Object) gy0Var, (Object) iy0Var, (byte) 0));
                            break;
                        } catch (Exception e) {
                            rk4.f(e);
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
                    if (this.l0 && (jd1Var = this.k0) != null) {
                        jd1Var.dismiss();
                        break;
                    }
                    break;
                case 2:
                    s(iy0Var);
                    break;
                case 3:
                    try {
                        JSONObject jSONObject2 = new JSONObject(str2);
                        Uri parse = Uri.parse(jSONObject2.optString("url"));
                        String optString = jSONObject2.optString("try_browser");
                        if (cq7.w1(this.Q).P3 != null && cq7.w1(this.Q).P3.contains(parse.getScheme())) {
                            E(parse, optString, jSONObject2.optBoolean("try_instant_view"), true, false);
                            break;
                        }
                    } catch (Exception e2) {
                        rk4.f(e2);
                        return;
                    }
                    break;
                case 4:
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        if (this.p0 == null) {
                            this.p0 = ks0.c(getContext(), this.Q, this.b0.id);
                        }
                        try {
                            JSONObject jSONObject3 = new JSONObject(str2);
                            String string3 = jSONObject3.getString("url");
                            String string4 = jSONObject3.getString("file_name");
                            if (this.p0.d(string3) != null) {
                                this.p0.b(string3, string4);
                                u(iy0Var, "file_download_requested", x("downloading", "status"));
                                break;
                            } else {
                                TLMethod_bots_checkDownloadFileParams tLMethod_bots_checkDownloadFileParams = new TLMethod_bots_checkDownloadFileParams();
                                tLMethod_bots_checkDownloadFileParams.bot = cq7.w1(this.Q).u1(this.b0);
                                tLMethod_bots_checkDownloadFileParams.file_name = string4;
                                tLMethod_bots_checkDownloadFileParams.url = string3;
                                ConnectionsManager.getInstance(this.Q).sendRequest(tLMethod_bots_checkDownloadFileParams, new vw0((Object) this, (Object) iy0Var, (Object) string3, (Object) string4, (byte) 0));
                                break;
                            }
                        } catch (Exception e3) {
                            rk4.f(e3);
                            u(iy0Var, "file_download_requested", x("cancelled", "status"));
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
                                    arrayList.add(new hy0(jSONArray.getJSONObject(i5)));
                                }
                                if (arrayList.size() <= 3) {
                                    final AtomicBoolean atomicBoolean = new AtomicBoolean();
                                    if (arrayList.size() >= 1) {
                                        final hy0 hy0Var = (hy0) arrayList.get(0);
                                        final byte b2 = 0;
                                        alertDialog$Builder.j(hy0Var.b, new we(this) { // from class: sw0
                                            public final /* synthetic */ ly0 b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // we
                                            public final void y(ef efVar, int i6) {
                                                byte b3 = b2;
                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                hy0 hy0Var2 = hy0Var;
                                                iy0 iy0Var3 = iy0Var;
                                                ly0 ly0Var2 = this.b;
                                                switch (b3) {
                                                    case 0:
                                                        efVar.dismiss();
                                                        try {
                                                            ly0Var2.T = System.currentTimeMillis();
                                                            ly0Var2.u(iy0Var3, "popup_closed", new JSONObject().put("button_id", hy0Var2.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e4) {
                                                            rk4.g(e4, true);
                                                            return;
                                                        }
                                                    case 1:
                                                        efVar.dismiss();
                                                        try {
                                                            ly0Var2.T = System.currentTimeMillis();
                                                            ly0Var2.u(iy0Var3, "popup_closed", new JSONObject().put("button_id", hy0Var2.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e5) {
                                                            rk4.g(e5, true);
                                                            return;
                                                        }
                                                    default:
                                                        efVar.dismiss();
                                                        try {
                                                            ly0Var2.T = System.currentTimeMillis();
                                                            ly0Var2.u(iy0Var3, "popup_closed", new JSONObject().put("button_id", hy0Var2.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e6) {
                                                            rk4.g(e6, true);
                                                        }
                                                }
                                            }
                                        });
                                    }
                                    if (arrayList.size() >= 2) {
                                        final hy0 hy0Var2 = (hy0) arrayList.get(1);
                                        final byte b3 = 1;
                                        alertDialog$Builder.g(hy0Var2.b, new we(this) { // from class: sw0
                                            public final /* synthetic */ ly0 b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // we
                                            public final void y(ef efVar, int i6) {
                                                byte b32 = b3;
                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                hy0 hy0Var22 = hy0Var2;
                                                iy0 iy0Var3 = iy0Var;
                                                ly0 ly0Var2 = this.b;
                                                switch (b32) {
                                                    case 0:
                                                        efVar.dismiss();
                                                        try {
                                                            ly0Var2.T = System.currentTimeMillis();
                                                            ly0Var2.u(iy0Var3, "popup_closed", new JSONObject().put("button_id", hy0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e4) {
                                                            rk4.g(e4, true);
                                                            return;
                                                        }
                                                    case 1:
                                                        efVar.dismiss();
                                                        try {
                                                            ly0Var2.T = System.currentTimeMillis();
                                                            ly0Var2.u(iy0Var3, "popup_closed", new JSONObject().put("button_id", hy0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e5) {
                                                            rk4.g(e5, true);
                                                            return;
                                                        }
                                                    default:
                                                        efVar.dismiss();
                                                        try {
                                                            ly0Var2.T = System.currentTimeMillis();
                                                            ly0Var2.u(iy0Var3, "popup_closed", new JSONObject().put("button_id", hy0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e6) {
                                                            rk4.g(e6, true);
                                                        }
                                                }
                                            }
                                        });
                                    }
                                    if (arrayList.size() == 3) {
                                        final hy0 hy0Var3 = (hy0) arrayList.get(2);
                                        String str12 = hy0Var3.b;
                                        final byte b4 = 2;
                                        we weVar = new we(this) { // from class: sw0
                                            public final /* synthetic */ ly0 b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // we
                                            public final void y(ef efVar, int i6) {
                                                byte b32 = b4;
                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                hy0 hy0Var22 = hy0Var3;
                                                iy0 iy0Var3 = iy0Var;
                                                ly0 ly0Var2 = this.b;
                                                switch (b32) {
                                                    case 0:
                                                        efVar.dismiss();
                                                        try {
                                                            ly0Var2.T = System.currentTimeMillis();
                                                            ly0Var2.u(iy0Var3, "popup_closed", new JSONObject().put("button_id", hy0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e4) {
                                                            rk4.g(e4, true);
                                                            return;
                                                        }
                                                    case 1:
                                                        efVar.dismiss();
                                                        try {
                                                            ly0Var2.T = System.currentTimeMillis();
                                                            ly0Var2.u(iy0Var3, "popup_closed", new JSONObject().put("button_id", hy0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e5) {
                                                            rk4.g(e5, true);
                                                            return;
                                                        }
                                                    default:
                                                        efVar.dismiss();
                                                        try {
                                                            ly0Var2.T = System.currentTimeMillis();
                                                            ly0Var2.u(iy0Var3, "popup_closed", new JSONObject().put("button_id", hy0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e6) {
                                                            rk4.g(e6, true);
                                                        }
                                                }
                                            }
                                        };
                                        iy0Var2 = iy0Var;
                                        ly0Var = this;
                                        alertDialog$Builder.h(str12, weVar);
                                    } else {
                                        ly0Var = this;
                                        iy0Var2 = iy0Var;
                                    }
                                    alertDialog$Builder.i(new yg(ly0Var, atomicBoolean, iy0Var2, (byte) 4));
                                    ly0Var.g0 = alertDialog$Builder.o();
                                    if (arrayList.size() >= 1) {
                                        hy0 hy0Var4 = (hy0) arrayList.get(0);
                                        if (hy0Var4.c >= 0 && (textView3 = (TextView) ly0Var.g0.d(-1)) != null) {
                                            textView3.setTextColor(ly0Var.h(hy0Var4.c));
                                        }
                                    }
                                    if (arrayList.size() >= 2) {
                                        hy0 hy0Var5 = (hy0) arrayList.get(1);
                                        if (hy0Var5.c >= 0 && (textView2 = (TextView) ly0Var.g0.d(-2)) != null) {
                                            textView2.setTextColor(ly0Var.h(hy0Var5.c));
                                        }
                                    }
                                    if (arrayList.size() == 3) {
                                        hy0 hy0Var6 = (hy0) arrayList.get(2);
                                        if (hy0Var6.c >= 0 && (textView = (TextView) ly0Var.g0.d(-3)) != null) {
                                            textView.setTextColor(ly0Var.h(hy0Var6.c));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    } catch (JSONException e4) {
                        rk4.f(e4);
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
                            ConnectionsManager.getInstance(this.Q).sendRequest(tLMethod_payments_getPaymentForm, new dq0((Object) this, (Object) optString3, (Object) tL_inputInvoiceSlug, (byte) 7));
                            break;
                        }
                    } catch (JSONException e5) {
                        rk4.f(e5);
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
                            u(iy0Var, "emoji_status_failed", x("UNKNOWN_ERROR", "error"));
                            break;
                        } else {
                            mua.f(this.Q, user, j4, i2, new tw0(this, iy0Var, (byte) 4));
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
                        rk4.f(e6);
                        return;
                    }
                case '\t':
                    try {
                        this.c.k(new JSONObject(str2).optBoolean("need_confirmation"));
                        break;
                    } catch (JSONException e7) {
                        rk4.f(e7);
                        return;
                    }
                case '\n':
                    try {
                        if (!this.l0 && this.d0 != null) {
                            this.m0 = new JSONObject(str2).optString("text");
                            this.l0 = true;
                            if (this.d0.checkSelfPermission("android.permission.CAMERA") != 0) {
                                v28.e().a(new jx0(this, iy0Var, (byte) 0), v28.m5);
                                this.d0.requestPermissions(new String[]{"android.permission.CAMERA"}, 5000);
                                break;
                            } else {
                                Activity activity = this.d0;
                                if (activity != null) {
                                    this.k0 = nd1.q0(activity, 3, new bw6(this));
                                    break;
                                }
                            }
                        }
                    } catch (JSONException e8) {
                        rk4.f(e8);
                        return;
                    }
                    break;
                case 11:
                    if (!k(4)) {
                        final int i6 = this.Q;
                        final gy0 gy0Var2 = this.a;
                        final String[] strArr = {"cancelled"};
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getContext(), z6cVar);
                        alertDialog$Builder2.k(uo6.L0(2131744976));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        String r = lvc.r(this.b0);
                        if (TextUtils.isEmpty(r)) {
                            spannableStringBuilder.append((CharSequence) cn.W2(uo6.L0(2131754022)));
                        } else {
                            spannableStringBuilder.append((CharSequence) cn.W2(uo6.Z(2131754019, r)));
                        }
                        final boolean z11 = cq7.w1(this.Q).C0.indexOfKey(this.b0.id) >= 0;
                        if (z11) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.append((CharSequence) uo6.L0(2131754021));
                        }
                        alertDialog$Builder2.f(spannableStringBuilder);
                        alertDialog$Builder2.j(uo6.L0(2131745017), new we() { // from class: ax0
                            @Override // we
                            public final void y(ef efVar, int i7) {
                                strArr[0] = null;
                                efVar.dismiss();
                                ly0 ly0Var2 = ly0.this;
                                int i8 = ly0Var2.Q;
                                boolean z12 = z11;
                                int i9 = i6;
                                gy0 gy0Var3 = gy0Var2;
                                iy0 iy0Var3 = iy0Var;
                                if (z12) {
                                    cq7.w1(i8).z5(new g27((Object) ly0Var2, i9, (Object) gy0Var3, (Object) iy0Var3, (byte) 8), ly0Var2.b0.id);
                                    return;
                                }
                                epa.B(i8).q0(cpa.g(yuc.h(ly0Var2.Q).f(), ly0Var2.b0.id, null, null, null, null, true, 0, 0));
                                try {
                                    JSONObject jSONObject7 = new JSONObject();
                                    jSONObject7.put("status", "sent");
                                    ly0.t(i9, gy0Var3, iy0Var3, "phone_requested", jSONObject7);
                                } catch (Exception e9) {
                                    rk4.g(e9, true);
                                }
                            }
                        });
                        alertDialog$Builder2.g(uo6.L0(2131752532), new oo0((byte) 8));
                        W(4, alertDialog$Builder2.a, new bx0(strArr, i6, gy0Var2, iy0Var, (byte) 0));
                        break;
                    } else {
                        try {
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put("status", "cancelled");
                            u(iy0Var, "phone_requested", jSONObject7);
                            break;
                        } catch (Exception e9) {
                            rk4.f(e9);
                            return;
                        }
                    }
                case '\f':
                    w();
                    break;
                case '\r':
                    if (this.b0 != null) {
                        jw0 jw0Var6 = this.r0;
                        if (jw0Var6 == null) {
                            getContext();
                            int i7 = this.Q;
                            jw0 jw0Var7 = new jw0(i7, yuc.h(i7).e(), this.b0.id, true);
                            this.r0 = jw0Var7;
                            jw0Var = jw0Var7;
                        } else {
                            jw0Var = jw0Var6;
                        }
                        j(iy0Var, jw0Var, str2, "secure_storage_key_received", "secure_storage_failed");
                        break;
                    }
                    break;
                case 14:
                    if (this.o0 == null) {
                        rt0 d = rt0.d(getContext(), this.Q, this.b0.id);
                        this.o0 = d;
                        d.f.add(ww0Var);
                    }
                    this.N0 = iy0Var;
                    ww0Var.run();
                    break;
                case 15:
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        this.T = 0L;
                        e T = LaunchActivity.T();
                        if (T != null && T.getParentLayout() != null) {
                            dx5 parentLayout = T.getParentLayout();
                            T.presentFragment(ProfileActivity.m3(this.b0.id));
                            cn.j3(parentLayout, "botPermissionBiometry");
                            ox0 ox0Var = this.c;
                            if (ox0Var != null) {
                                ox0Var.b();
                                break;
                            }
                        }
                    }
                    break;
                case 16:
                    l(!((getParent() instanceof r52) && ((r52) getParent()).c), true);
                    break;
                case 17:
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        mua.a(this.Q, this.b0.id, new tw0(this, iy0Var, (byte) 0));
                        break;
                    }
                    break;
                case 18:
                    su0 A = this.c.A();
                    if (A == null || !A.h()) {
                        u(iy0Var, "device_orientation_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(iy0Var, "device_orientation_stopped", null);
                        break;
                    }
                case 19:
                    if (this.b0 != null) {
                        jw0 jw0Var8 = this.q0;
                        if (jw0Var8 == null) {
                            getContext();
                            int i8 = this.Q;
                            jw0 jw0Var9 = new jw0(i8, yuc.h(i8).e(), this.b0.id, false);
                            this.q0 = jw0Var9;
                            jw0Var2 = jw0Var9;
                        } else {
                            jw0Var2 = jw0Var8;
                        }
                        T(iy0Var, jw0Var2, str2, "device_storage_key_saved", "device_storage_failed");
                        break;
                    }
                    break;
                case 20:
                    if (this.b0 != null) {
                        jw0 jw0Var10 = this.q0;
                        if (jw0Var10 == null) {
                            getContext();
                            int i9 = this.Q;
                            jw0 jw0Var11 = new jw0(i9, yuc.h(i9).e(), this.b0.id, false);
                            this.q0 = jw0Var11;
                            jw0Var3 = jw0Var11;
                        } else {
                            jw0Var3 = jw0Var10;
                        }
                        j(iy0Var, jw0Var3, str2, "device_storage_key_received", "device_storage_failed");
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
                    sr0 sr0Var = this.n0;
                    if (sr0Var != null) {
                        if (sr0Var.e) {
                            sr0Var.h(str3, true, null, new or0(sr0Var, new tw0(this, iy0Var, (byte) 3), (byte) 0));
                            break;
                        } else {
                            try {
                                JSONObject jSONObject8 = new JSONObject();
                                jSONObject8.put("status", "failed");
                                u(iy0Var, "biometry_auth_requested", jSONObject8);
                                break;
                            } catch (Exception e10) {
                                rk4.f(e10);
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
                    ox0 ox0Var2 = this.c;
                    if (ox0Var2 != null) {
                        ox0Var2.p(z);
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
                            if (!(getParent() instanceof r52)) {
                                return;
                            }
                        }
                    } catch (Exception unused6) {
                        z2 = true;
                    }
                    e("allowScroll " + z2 + " " + z3);
                    if (!(getParent() instanceof r52)) {
                        ((r52) getParent()).a(z2, z3);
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
                        rk4.f(e11);
                        return;
                    }
                case 25:
                    if (this.b0 != null) {
                        jw0 jw0Var12 = this.r0;
                        if (jw0Var12 == null) {
                            getContext();
                            int i10 = this.Q;
                            jw0 jw0Var13 = new jw0(i10, yuc.h(i10).e(), this.b0.id, true);
                            this.r0 = jw0Var13;
                            jw0Var12 = jw0Var13;
                        }
                        P(iy0Var, jw0Var12, str2);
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
                                            rk4.f(e);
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
                            if (cq7.w1(this.Q).q5()) {
                                ef efVar = new ef(this.d0);
                                new HttpGetFileTask(new cx0(this, efVar, str132, str142, str7, (byte) 1), null).execute(str8);
                                efVar.r(250L);
                                break;
                            } else {
                                new a19((e) new lx0(this), 14, true).show();
                                break;
                            }
                        }
                    }
                    break;
                case 27:
                    if (this.b0 != null) {
                        if (this.o0 == null) {
                            rt0 d2 = rt0.d(getContext(), this.Q, this.b0.id);
                            this.o0 = d2;
                            d2.f.add(ww0Var);
                        }
                        this.N0 = iy0Var;
                        boolean f = this.o0.f();
                        rt0 rt0Var = this.o0;
                        if (f) {
                            rt0Var.i(new uw0(this, iy0Var, (byte) 0));
                            break;
                        } else {
                            rt0Var.h(new tw0(this, iy0Var, (byte) 1));
                            break;
                        }
                    }
                    break;
                case 28:
                    su0 A2 = this.c.A();
                    try {
                        j2 = new JSONObject(str2).getLong("refresh_rate");
                    } catch (Exception unused7) {
                    }
                    long k = Utilities.k(j2, 1000L, 20L);
                    if (A2 == null || !A2.d(k)) {
                        u(iy0Var, "gyroscope_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(iy0Var, "gyroscope_started", null);
                        break;
                    }
                case 29:
                    try {
                        z4 = new JSONObject(str2).optBoolean("return_back");
                    } catch (Exception e16) {
                        rk4.f(e16);
                        z4 = false;
                    }
                    this.c.z();
                    if (z4) {
                        if (this.I0 && LaunchActivity.N1 != null) {
                            Activity X = cn.X(getContext());
                            if (X == null) {
                                X = LaunchActivity.N1;
                            }
                            if (X != null && !X.isFinishing()) {
                                X.moveTaskToBack(true);
                                break;
                            }
                        } else if (this.J0 != null && (launchActivity = LaunchActivity.N1) != null && launchActivity.P() != null) {
                            u01 P = LaunchActivity.N1.P();
                            ArrayList<t01> tabs = P.getTabs();
                            int i11 = 0;
                            while (true) {
                                if (i11 < tabs.size()) {
                                    t01 t01Var2 = tabs.get(i11);
                                    if (!this.J0.equals(t01Var2.a) || t01Var2.b == this.a) {
                                        i11++;
                                    } else {
                                        t01Var = t01Var2;
                                    }
                                }
                            }
                            if (t01Var != null) {
                                P.e(t01Var);
                                break;
                            }
                        }
                    }
                    break;
                case v28.S /* 30 */:
                    S(this.a.getUrl(), true);
                    break;
                case 31:
                    try {
                        String string6 = new JSONObject(str2).getString("req_id");
                        if (!this.c.h() || System.currentTimeMillis() - this.T > 10000) {
                            u(iy0Var, "clipboard_text_received", new JSONObject().put("req_id", string6));
                            break;
                        } else {
                            CharSequence text = ((ClipboardManager) getContext().getSystemService("clipboard")).getText();
                            u(iy0Var, "clipboard_text_received", new JSONObject().put("req_id", string6).put("data", text != null ? text.toString() : ""));
                            break;
                        }
                    } catch (JSONException e17) {
                        rk4.f(e17);
                        return;
                    }
                case ' ':
                    Activity X2 = cn.X(getContext());
                    if (X2 == null) {
                        X2 = LaunchActivity.N1;
                    }
                    if (X2 != null) {
                        cn.x1(X2.getCurrentFocus());
                        break;
                    }
                    break;
                case '!':
                    su0 A3 = this.c.A();
                    if (A3 == null || !A3.g()) {
                        u(iy0Var, "gyroscope_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(iy0Var, "gyroscope_stopped", null);
                        break;
                    }
                    break;
                case '\"':
                    if (this.b0 != null) {
                        jw0 jw0Var14 = this.r0;
                        if (jw0Var14 == null) {
                            getContext();
                            int i12 = this.Q;
                            jw0 jw0Var15 = new jw0(i12, yuc.h(i12).e(), this.b0.id, true);
                            this.r0 = jw0Var15;
                            jw0Var4 = jw0Var15;
                        } else {
                            jw0Var4 = jw0Var14;
                        }
                        b(iy0Var, jw0Var4, str2, "secure_storage_cleared", "secure_storage_cleared");
                        break;
                    }
                    break;
                case '#':
                    if (this.b0 != null) {
                        jw0 jw0Var16 = this.q0;
                        if (jw0Var16 == null) {
                            getContext();
                            int i13 = this.Q;
                            jw0 jw0Var17 = new jw0(i13, yuc.h(i13).e(), this.b0.id, false);
                            this.q0 = jw0Var17;
                            jw0Var16 = jw0Var17;
                        }
                        b(iy0Var, jw0Var16, str2, "device_storage_cleared", "device_storage_failed");
                        break;
                    }
                    break;
                case '$':
                    su0 A4 = this.c.A();
                    try {
                        j2 = new JSONObject(str2).getLong("refresh_rate");
                    } catch (Exception unused8) {
                    }
                    long k2 = Utilities.k(j2, 1000L, 20L);
                    if (A4 == null || !A4.c(k2)) {
                        u(iy0Var, "accelerometer_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(iy0Var, "accelerometer_started", null);
                        break;
                    }
                case '%':
                    su0 A5 = this.c.A();
                    if (A5 == null || !A5.f()) {
                        u(iy0Var, "accelerometer_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(iy0Var, "accelerometer_stopped", null);
                        break;
                    }
                    break;
                case '&':
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        try {
                            String string7 = new JSONObject(str2).getString("id");
                            if (TextUtils.isEmpty(string7)) {
                                u(iy0Var, "prepared_message_failed", x("MESSAGE_EXPIRED", "error"));
                                break;
                            } else {
                                hv0.V0(getContext(), this.Q, this.b0.id, string7, this.e, new ww0(this, (byte) 0), new o((Object) this, (Object) iy0Var, (Object) botWebViewContainer$BotWebViewProxy, (byte) 4));
                                break;
                            }
                        } catch (Exception e18) {
                            rk4.f(e18);
                            u(iy0Var, "prepared_message_failed", x("MESSAGE_EXPIRED", "error"));
                            return;
                        }
                    }
                    break;
                case '\'':
                    try {
                        this.c.e(new JSONObject(str2).optString("data"));
                        break;
                    } catch (JSONException e19) {
                        rk4.f(e19);
                        return;
                    }
                case '(':
                    M(this.M0, true);
                    break;
                case ')':
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        i57.e0(this.Q);
                        long j7 = this.b0.id;
                        boolean z12 = i57.i2;
                        if (i57.C0(z12 ? 1 : 0, j7)) {
                            u(iy0Var, "home_screen_added", null);
                            break;
                        } else {
                            i57.e0(this.Q).A0(this.b0.id, z12 ? 1 : 0, new uw0(this, iy0Var, (byte) 2));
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
                        u(iy0Var, "fullscreen_changed", y("is_fullscreen", Boolean.TRUE, "blur_enabled", Boolean.valueOf(z6)));
                        break;
                    } else {
                        u(iy0Var, "fullscreen_failed", x(g, "error"));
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
                        rk4.f(e20);
                        return;
                    }
                case ',':
                    if (this.b0 != null) {
                        jw0 jw0Var18 = this.r0;
                        if (jw0Var18 == null) {
                            getContext();
                            int i15 = this.Q;
                            jw0 jw0Var19 = new jw0(i15, yuc.h(i15).e(), this.b0.id, true);
                            this.r0 = jw0Var19;
                            jw0Var5 = jw0Var19;
                        } else {
                            jw0Var5 = jw0Var18;
                        }
                        T(iy0Var, jw0Var5, str2, "secure_storage_key_saved", "secure_storage_failed");
                        break;
                    }
                    break;
                case '-':
                    String g2 = this.c.g(false, true);
                    if (g2 == null) {
                        u(iy0Var, "fullscreen_changed", x(Boolean.FALSE, "is_fullscreen"));
                        break;
                    } else {
                        u(iy0Var, "fullscreen_failed", x(g2, "error"));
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
                            cn.g3(new Runnable() { // from class: xw0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ly0.this.T0.a(Boolean.valueOf(z13), Double.valueOf(d3), optString6, Double.valueOf(optDouble));
                                }
                            });
                            break;
                        } catch (Exception e21) {
                            rk4.f(e21);
                            return;
                        }
                    }
                    break;
                case '/':
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        this.T = 0L;
                        e T2 = LaunchActivity.T();
                        if (T2 != null && T2.getParentLayout() != null) {
                            dx5 parentLayout2 = T2.getParentLayout();
                            T2.presentFragment(ProfileActivity.m3(this.b0.id));
                            cn.j3(parentLayout2, "botPermissionLocation");
                            ox0 ox0Var3 = this.c;
                            if (ox0Var3 != null) {
                                ox0Var3.b();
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
                        rk4.f(e22);
                        return;
                    }
                    break;
                case '1':
                    try {
                        charSequence = new JSONObject(str2).getString("reason");
                    } catch (Exception unused11) {
                    }
                    c();
                    sr0 sr0Var2 = this.n0;
                    if (sr0Var2 != null) {
                        boolean z14 = sr0Var2.f;
                        if (z14) {
                            s(iy0Var);
                            break;
                        } else if (sr0Var2.e) {
                            if (!z14) {
                                sr0Var2.f = true;
                                sr0Var2.i();
                            }
                            s(iy0Var);
                            break;
                        } else {
                            final Runnable[] runnableArr = {new a30(this, iy0Var, (byte) 21)};
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getContext(), z6cVar);
                            if (TextUtils.isEmpty(charSequence)) {
                                alertDialog$Builder3.k(uo6.L0(2131753096));
                                b = 0;
                                alertDialog$Builder3.f(cn.W2(uo6.Z(2131753097, lvc.r(this.b0))));
                            } else {
                                b = 0;
                                alertDialog$Builder3.k(cn.W2(uo6.Z(2131753097, lvc.r(this.b0))));
                                alertDialog$Builder3.f(charSequence);
                            }
                            alertDialog$Builder3.j(uo6.L0(2131754237), new we(this) { // from class: dx0
                                public final /* synthetic */ ly0 b;

                                {
                                    this.b = this;
                                }

                                @Override // we
                                public final void y(ef efVar2, int i16) {
                                    byte b5 = b;
                                    iy0 iy0Var3 = iy0Var;
                                    Runnable[] runnableArr2 = runnableArr;
                                    ly0 ly0Var2 = this.b;
                                    byte b6 = 0;
                                    switch (b5) {
                                        case 0:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            sr0 sr0Var3 = ly0Var2.n0;
                                            sr0Var3.f = true;
                                            sr0Var3.i();
                                            sr0 sr0Var4 = ly0Var2.n0;
                                            tw0 tw0Var = new tw0(ly0Var2, iy0Var3, (byte) 2);
                                            sr0Var4.getClass();
                                            sr0Var4.h(null, true, null, new or0(sr0Var4, tw0Var, b6));
                                            break;
                                        default:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            sr0 sr0Var5 = ly0Var2.n0;
                                            sr0Var5.f = true;
                                            sr0Var5.d = true;
                                            sr0Var5.i();
                                            ly0Var2.s(iy0Var3);
                                            break;
                                    }
                                }
                            });
                            final byte b5 = 1;
                            alertDialog$Builder3.g(uo6.L0(2131752532), new we(this) { // from class: dx0
                                public final /* synthetic */ ly0 b;

                                {
                                    this.b = this;
                                }

                                @Override // we
                                public final void y(ef efVar2, int i16) {
                                    byte b52 = b5;
                                    iy0 iy0Var3 = iy0Var;
                                    Runnable[] runnableArr2 = runnableArr;
                                    ly0 ly0Var2 = this.b;
                                    byte b6 = 0;
                                    switch (b52) {
                                        case 0:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            sr0 sr0Var3 = ly0Var2.n0;
                                            sr0Var3.f = true;
                                            sr0Var3.i();
                                            sr0 sr0Var4 = ly0Var2.n0;
                                            tw0 tw0Var = new tw0(ly0Var2, iy0Var3, (byte) 2);
                                            sr0Var4.getClass();
                                            sr0Var4.h(null, true, null, new or0(sr0Var4, tw0Var, b6));
                                            break;
                                        default:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            sr0 sr0Var5 = ly0Var2.n0;
                                            sr0Var5.f = true;
                                            sr0Var5.d = true;
                                            sr0Var5.i();
                                            ly0Var2.s(iy0Var3);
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
                                            sz0Var = sz0.f;
                                            break;
                                        }
                                        break;
                                    case 3535914:
                                        if (optString8.equals("soft")) {
                                            sz0Var = sz0.r;
                                            break;
                                        }
                                        break;
                                    case 99152071:
                                        if (optString8.equals("heavy")) {
                                            sz0Var = sz0.h;
                                            break;
                                        }
                                        break;
                                    case 102970646:
                                        if (optString8.equals("light")) {
                                            sz0Var = sz0.e;
                                            break;
                                        }
                                        break;
                                    case 108511787:
                                        if (optString8.equals("rigid")) {
                                            sz0Var = sz0.n;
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
                                            sz0Var = sz0.x;
                                        }
                                    } else if (optString9.equals("error")) {
                                        sz0Var = sz0.s;
                                    }
                                } else if (optString9.equals("success")) {
                                    sz0Var = sz0.w;
                                }
                            }
                        } else if (optString7.equals("selection_change")) {
                            sz0Var = sz0.y;
                        }
                        if (sz0Var != null) {
                            sz0Var.a();
                            break;
                        }
                    } catch (Exception e23) {
                        rk4.f(e23);
                        return;
                    }
                    break;
                case v28.n0 /* 51 */:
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
                        rk4.f(e24);
                        return;
                    }
                case v28.o0 /* 52 */:
                    try {
                        this.c.y(new JSONObject(str2).optBoolean("allow_vertical_swipe"));
                        break;
                    } catch (JSONException e25) {
                        rk4.f(e25);
                        return;
                    }
                case v28.p0 /* 53 */:
                    try {
                        boolean optBoolean5 = new JSONObject(str2).optBoolean("is_visible");
                        if (optBoolean5 != this.W) {
                            this.W = optBoolean5;
                            this.c.t(optBoolean5);
                            break;
                        }
                    } catch (JSONException e26) {
                        rk4.f(e26);
                        return;
                    }
                    break;
                case v28.q0 /* 54 */:
                    if (this.b0 == null || Build.VERSION.SDK_INT < 26) {
                        str9 = "unsupported";
                    } else {
                        i57.e0(this.Q);
                        str9 = i57.C0(i57.i2 ? 1 : 0, this.b0.id) ? "added" : "missed";
                    }
                    u(iy0Var, "home_screen_checked", x(str9, "status"));
                    break;
                case v28.r0 /* 55 */:
                    try {
                        str10 = new JSONObject(str2).optString("req_id");
                    } catch (Exception e27) {
                        rk4.f(e27);
                    }
                    if (str10 != null) {
                        TLMethod_bots_getRequestedWebViewButton tLMethod_bots_getRequestedWebViewButton = new TLMethod_bots_getRequestedWebViewButton();
                        tLMethod_bots_getRequestedWebViewButton.bot = cq7.w1(this.Q).u1(this.b0);
                        tLMethod_bots_getRequestedWebViewButton.webapp_req_id = str10;
                        byte b6 = 0;
                        ConnectionsManager.getInstance(this.Q).sendRequestTyped(tLMethod_bots_getRequestedWebViewButton, new oc(b6), new yw0(this, iy0Var, str10, b6));
                        break;
                    }
                    break;
                case '8':
                    su0 A6 = this.c.A();
                    try {
                        JSONObject jSONObject15 = new JSONObject(str2);
                        j2 = jSONObject15.getLong("refresh_rate");
                        z7 = jSONObject15.optBoolean("need_absolute", false);
                    } catch (Exception unused13) {
                        z7 = false;
                    }
                    long k3 = Utilities.k(j2, 1000L, 20L);
                    if (A6 == null || !A6.e(k3, z7)) {
                        u(iy0Var, "device_orientation_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(iy0Var, "device_orientation_started", null);
                        break;
                    }
                case v28.t0 /* 57 */:
                    try {
                        JSONObject jSONObject16 = new JSONObject(str2);
                        String string8 = jSONObject16.getString("token");
                        try {
                            str11 = jSONObject16.getString("reason");
                        } catch (Exception unused14) {
                        }
                        c();
                        sr0 sr0Var3 = this.n0;
                        if (sr0Var3 != null) {
                            if (sr0Var3.e) {
                                sr0Var3.j(str11, string8, new se(this, string8, iy0Var, (byte) 6));
                                break;
                            } else {
                                try {
                                    JSONObject jSONObject17 = new JSONObject();
                                    jSONObject17.put("status", "failed");
                                    u(iy0Var, "biometry_token_updated", jSONObject17);
                                    break;
                                } catch (Exception e28) {
                                    rk4.f(e28);
                                    return;
                                }
                            }
                        }
                    } catch (Exception e29) {
                        rk4.f(e29);
                        if (e29 instanceof JSONException) {
                            g("JSON Parse error");
                            return;
                        } else {
                            Y(null);
                            return;
                        }
                    }
                    break;
                case v28.u0 /* 58 */:
                    try {
                        String optString10 = new JSONObject(str2).optString("color", null);
                        boolean isEmpty = TextUtils.isEmpty(optString10);
                        int u0 = isEmpty ? d7c.u0(d7c.U6, z6cVar) : Color.parseColor(optString10);
                        ox0 ox0Var4 = this.c;
                        if (ox0Var4 != null) {
                            if (isEmpty) {
                                ox0Var4.x(u0);
                                break;
                            } else {
                                ox0Var4.r(u0);
                                break;
                            }
                        }
                    } catch (Exception e30) {
                        rk4.f(e30);
                        return;
                    }
                    break;
                case v28.v0 /* 59 */:
                    try {
                        JSONObject jSONObject18 = new JSONObject(str2);
                        String optString11 = jSONObject18.optString("color", null);
                        if (TextUtils.isEmpty(optString11)) {
                            String optString12 = jSONObject18.optString("color_key");
                            int hashCode3 = optString12.hashCode();
                            if (hashCode3 != -1265068311) {
                                if (hashCode3 == -210781868 && optString12.equals("secondary_bg_color")) {
                                    i = d7c.U6;
                                }
                                i = -1;
                            } else {
                                if (optString12.equals("bg_color")) {
                                    i = d7c.X5;
                                }
                                i = -1;
                            }
                            if (i >= 0) {
                                this.c.u(i, d7c.u0(i, z6cVar), false);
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
                        rk4.f(e31);
                        return;
                    }
                    break;
                case v28.w0 /* 60 */:
                    N(this.L0, true);
                    break;
                case v28.x0 /* 61 */:
                    try {
                        this.c.m(Color.parseColor(new JSONObject(str2).optString("color", "#ffffff")) | (-16777216));
                        break;
                    } catch (Exception e32) {
                        rk4.f(e32);
                        return;
                    }
                case v28.y0 /* 62 */:
                    if (!k(3)) {
                        int i16 = this.Q;
                        gy0 gy0Var3 = this.a;
                        TLMethod_bots_canSendMessage tLMethod_bots_canSendMessage = new TLMethod_bots_canSendMessage();
                        tLMethod_bots_canSendMessage.bot = cq7.w1(this.Q).u1(this.b0);
                        ConnectionsManager.getInstance(this.Q).sendRequest(tLMethod_bots_canSendMessage, new gj((Object) this, i16, (Object) gy0Var3, (Object) iy0Var, (byte) 2));
                        break;
                    } else {
                        try {
                            JSONObject jSONObject19 = new JSONObject();
                            jSONObject19.put("status", "cancelled");
                            u(iy0Var, "write_access_requested", jSONObject19);
                            break;
                        } catch (Exception e33) {
                            rk4.f(e33);
                            return;
                        }
                    }
                case v28.z0 /* 63 */:
                    this.c.s();
                    break;
                default:
                    rk4.b("unknown webapp event ".concat(str));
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
            rk4.b("invoice_closed " + jSONObject);
            if (z || !Objects.equals(this.f0, str)) {
                return;
            }
            this.f0 = null;
        } catch (JSONException e) {
            rk4.g(e, true);
        }
    }

    public final void E(Uri uri, String str, boolean z, boolean z2, boolean z3) {
        if (System.currentTimeMillis() - this.T <= 10000 || !z2) {
            this.T = 0L;
            boolean[] zArr = {false};
            if (k31.g(uri, false, zArr) && !zArr[0] && this.c != null) {
                setKeyboardFocusable(false);
            }
            k31.t(getContext(), uri, true, z, false, null, str, false, true, z3, false);
        }
    }

    public abstract void H(gy0 gy0Var);

    public final void J() {
        e("preserveWebView");
        this.F0 = true;
        if (this.s0) {
            v("visibility_changed", x(Boolean.FALSE, "is_visible"));
            this.w0++;
        }
        gy0 gy0Var = this.a;
        if (gy0Var != null) {
            gy0Var.f(null, null);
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

    public final void L(int i, gy0 gy0Var, Object obj, String str, boolean z) {
        this.Q = i;
        this.F0 = false;
        boolean z2 = this.s0;
        if (z2) {
            this.w0++;
            this.x0 = z;
            this.K0 = z ? i(str) : null;
        }
        V(gy0Var, obj);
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
            rk4.g(e, true);
        }
    }

    public final void P(iy0 iy0Var, jw0 jw0Var, String str) {
        if (jw0Var == null || this.b0 == null) {
            return;
        }
        boolean z = true;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("req_id");
            try {
                String optString = jSONObject.optString("key");
                if (optString == null) {
                    u(iy0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                    return;
                }
                try {
                    ArrayList h = jw0Var.h(optString);
                    if (h.isEmpty()) {
                        u(iy0Var, "secure_storage_failed", y("req_id", string, "error", "RESTORE_UNAVAILABLE"));
                        return;
                    }
                    Context context = getContext();
                    cx0 cx0Var = new cx0(this, iy0Var, string, jw0Var, optString);
                    e T = LaunchActivity.T();
                    z6c resourceProvider = T != null ? T.getResourceProvider() : null;
                    String[] strArr = new String[1];
                    boolean[] zArr = new boolean[1];
                    h01 h2 = hd9.h(1, resourceProvider, context, false);
                    LinearLayout j = hd9.j(context, 1);
                    yg0 yg0Var = new yg0(context);
                    TLRPC.User b2 = cq7.w1(jw0Var.a).b2(Long.valueOf(jw0Var.b));
                    le0 le0Var = new le0((z6c) null);
                    le0Var.q(b2);
                    yg0Var.g(b2, le0Var);
                    j.addView(yg0Var, eff.t(80, 80, 49, 0, 21, 0, 13));
                    int i = d7c.A6;
                    TextView b = eof.b(context, 20.0f, i, true, null);
                    b.setText(uo6.M0(2131752933, null));
                    b.setGravity(17);
                    j.addView(b, eff.t(-1, -2, 7, 32, 0, 32, 10));
                    TextView b3 = eof.b(context, 14.0f, i, false, null);
                    hd9.q(null, null, 2131752934, new Object[]{im3.G(null, null, b2)}, b3);
                    b3.setGravity(17);
                    j.addView(b3, eff.t(-1, -2, 7, 32, 0, 32, 19));
                    m4c m4cVar = new m4c(context, resourceProvider);
                    int i2 = -1;
                    ColorDrawable colorDrawable = new ColorDrawable(-1);
                    m4cVar.setBackground(new qr2(colorDrawable, d7c.X0(context, R.drawable.greydivider, d7c.u0(d7c.V6, resourceProvider))));
                    f8c.x(m4cVar, colorDrawable, d7c.U6, resourceProvider, PorterDuff.Mode.SRC_IN);
                    m4cVar.setFixedSize(12);
                    j.addView(m4cVar, eff.t(-1, 12, 7, 0, 0, 0, 0));
                    tr5 tr5Var = new tr5(context, resourceProvider);
                    tr5Var.setText(uo6.M0(2131752935, null));
                    j.addView(tr5Var, eff.t(-1, -2, 7, 0, 0, 0, 0));
                    d81 d81Var = new d81(resourceProvider, context, true);
                    ArrayList arrayList = new ArrayList();
                    int i3 = 0;
                    while (i3 < h.size()) {
                        iw0 iw0Var = (iw0) h.get(i3);
                        boolean z2 = z;
                        hw0 hw0Var = new hw0(iw0Var, i3 < h.size() + (-1) ? z2 : false, context);
                        int i4 = d7c.c6;
                        cx0 cx0Var2 = cx0Var;
                        k3a d0 = d7c.d0(d7c.u0(i4, resourceProvider), 2, i2);
                        b8c M = f8c.M(i4);
                        hw0Var.setBackground(d0);
                        f8c.j(hw0Var, d0, null, M, resourceProvider);
                        int i5 = i2;
                        hw0Var.setOnClickListener(new xh((Object) strArr, (Object) iw0Var, (Object) arrayList, (Object) d81Var, (byte) 5));
                        j.addView(hw0Var, eff.o(i5, 56));
                        arrayList.add(hw0Var);
                        i3++;
                        cx0Var = cx0Var2;
                        i2 = i5;
                        z = z2;
                    }
                    cx0 cx0Var3 = cx0Var;
                    d81Var.i(uo6.M0(2131752937, null), false, z);
                    d81Var.setEnabled(strArr[0] != null);
                    j.addView(d81Var, eff.t(-1, 48, 7, 8, 8, 8, 4));
                    h2.Q = j;
                    h2.H(d7c.b5);
                    d81Var.setOnClickListener(new xh((Object) zArr, (Object) cx0Var3, (Object) strArr, (Object) h2, (byte) 6));
                    h2.setOnDismissListener(new ch(zArr, cx0Var3, (byte) 6));
                    h2.show();
                } catch (Exception e) {
                    u(iy0Var, "secure_storage_failed", y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception unused) {
                u(iy0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    public final void R(String[] strArr, my2 my2Var) {
        for (String str : strArr) {
            if (getContext().checkSelfPermission(str) != 0) {
                this.c0 = new z47((Object) this, (Object) my2Var, (Object) strArr, (byte) 28);
                Activity activity = this.d0;
                if (activity != null) {
                    activity.requestPermissions(strArr, 4000);
                    return;
                }
                return;
            }
        }
        my2Var.accept(Boolean.TRUE);
    }

    public void S(String str, boolean z) {
        gy0 gy0Var = this.a;
        boolean z2 = gy0Var == null || !gy0Var.canGoBack();
        gy0 gy0Var2 = this.a;
        G(z2, gy0Var2 == null || !gy0Var2.canGoForward());
        gy0 gy0Var3 = this.a;
        if (gy0Var3 != null) {
            gy0Var3.b = true;
        }
        if (this.R) {
            e("setPageLoaded: already loaded");
            return;
        }
        ge0 ge0Var = this.s;
        if (!z || gy0Var3 == null || ge0Var == null) {
            if (gy0Var3 != null) {
                gy0Var3.setAlpha(1.0f);
            }
            if (ge0Var != null) {
                ge0Var.setAlpha(0.0f);
                ge0Var.setVisibility(8);
            }
        } else {
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.a, (Property<gy0, Float>) property, 1.0f), ObjectAnimator.ofFloat(ge0Var, (Property<ge0, Float>) property, 0.0f));
            animatorSet.addListener(new g0(this, (byte) 28));
            animatorSet.start();
        }
        this.b = str;
        e("setPageLoaded: isPageLoaded = true!");
        this.R = true;
        this.c.getClass();
    }

    public final void T(iy0 iy0Var, jw0 jw0Var, String str, String str2, String str3) {
        if (jw0Var == null || this.b0 == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("req_id");
            try {
                String optString = jSONObject.optString("key");
                if (optString == null) {
                    u(iy0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                    return;
                }
                try {
                    try {
                        jw0Var.n(optString, jSONObject.optString("value"));
                        u(iy0Var, str2, x(string, "req_id"));
                    } catch (RuntimeException e) {
                        u(iy0Var, str3, y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused) {
                    u(iy0Var, str3, y("req_id", string, "error", "VALUE_INVALID"));
                }
            } catch (Exception unused2) {
                u(iy0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    public final void U() {
        gy0 gy0Var = this.a;
        if (gy0Var == null || !this.s0) {
            return;
        }
        gy0Var.removeJavascriptInterface("TelegramWebviewProxy");
        if (!wld.a("WEB_MESSAGE_LISTENER")) {
            e("Bot WebMessageListener is unsupported; native bridge disabled");
            return;
        }
        Set singleton = Collections.singleton("*");
        gy0 gy0Var2 = this.a;
        if (!gy0Var2.V) {
            tld.a(gy0Var2, "TelegramWebviewProxyMessage", singleton, new wg0(gy0Var2, (byte) 16));
            this.a.V = true;
        }
        if (wld.a("DOCUMENT_START_SCRIPT")) {
            gy0 gy0Var3 = this.a;
            if (gy0Var3.W == null) {
                boolean z = tld.a;
                if (!wld.d.b()) {
                    bid.c("This method is not supported by the current version of the framework and the current WebView APK");
                    return;
                }
                yld c = tld.c(gy0Var3);
                gy0Var3.W = new ef9((ScriptHandlerBoundaryInterface) l11.a(ScriptHandlerBoundaryInterface.class, c.a.addDocumentStartJavaScript("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};", (String[]) singleton.toArray(new String[0]))), (byte) 10);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(32:0|1|(1:3)|(1:5)|6|(2:7|8)|(3:10|(1:12)(1:93)|(23:14|15|(3:17|(1:21)|22)(1:91)|23|(1:25)(1:90)|26|(1:28)|29|(2:31|(1:33))|34|(1:36)|37|38|(5:40|(1:42)(1:(1:51)(1:52))|43|(2:45|(1:47)(1:48))|49)|53|54|(1:58)|59|(1:63)|64|(5:66|(1:68)|69|(1:71)|72)(5:76|(1:78)|79|(1:81)(1:(1:84))|82)|73|74))|94|15|(0)(0)|23|(0)(0)|26|(0)|29|(0)|34|(0)|37|38|(0)|53|54|(8:56|58|59|(2:61|63)|64|(0)(0)|73|74)|85|58|59|(0)|64|(0)(0)|73|74) */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ad, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ae, code lost:
    
        rk4.g(r0, true);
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
    public final void V(gy0 gy0Var, Object obj) {
        gy0 gy0Var2;
        WebSettings settings;
        File file;
        TLRPC.User user;
        boolean z;
        String str = "";
        gy0 gy0Var3 = this.a;
        if (gy0Var3 != null) {
            gy0Var3.destroy();
            removeView(this.a);
        }
        if (gy0Var != null) {
            cn.F2(gy0Var);
        }
        try {
        } catch (Exception e) {
            rk4.g(e, true);
        }
        if (xwa.F0) {
            if (!(this.T0 != null)) {
                z = true;
                WebView.setWebContentsDebuggingEnabled(z);
                if (gy0Var != null) {
                    Context context = getContext();
                    boolean z2 = this.s0;
                    long j = 0;
                    if (z2 && (user = this.b0) != null) {
                        j = user.id;
                    }
                    gy0Var2 = new gy0(context, z2, j);
                } else {
                    gy0Var2 = gy0Var;
                }
                this.a = gy0Var2;
                if (this.s0) {
                    CookieManager cookieManager = CookieManager.getInstance();
                    cookieManager.setAcceptCookie(true);
                    cookieManager.setAcceptThirdPartyCookies(this.a, true);
                    CookieManager.getInstance().flush();
                    this.a.f = this.z0;
                } else {
                    gy0Var2.setBackgroundColor(h(d7c.X5));
                }
                if (!cq7.w1(this.Q).r4.U1.f) {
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
                    int o = xwa.o();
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
                if (gy0Var == null && this.s0) {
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
                        gy0 gy0Var4 = this.a;
                        BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy2 = new BotWebViewContainer$WebViewProxy(gy0Var4, this);
                        this.y0 = botWebViewContainer$WebViewProxy2;
                        gy0Var4.addJavascriptInterface(botWebViewContainer$WebViewProxy2, "TelegramWebviewProxy");
                    } else if (gy0Var == null) {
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
        if (gy0Var != null) {
        }
        this.a = gy0Var2;
        if (this.s0) {
        }
        if (!cq7.w1(this.Q).r4.U1.f) {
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
            if (gy0Var == null) {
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
        if (gy0Var == null) {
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
        g(uo6.M0(2131743328, "UnknownError").concat(str != null ? ": ".concat(str) : ""));
    }

    public final void a() {
        if (this.a != null || this.h) {
            return;
        }
        try {
            setupWebView(null);
        } catch (Throwable th) {
            rk4.g(th, true);
            this.s.setVisibility(8);
            this.h = true;
            this.f.setVisibility(0);
            gy0 gy0Var = this.a;
            if (gy0Var != null) {
                removeView(gy0Var);
            }
        }
    }

    public final void b(iy0 iy0Var, jw0 jw0Var, String str, String str2, String str3) {
        if (jw0Var == null || this.b0 == null) {
            return;
        }
        try {
            String string = new JSONObject(str).getString("req_id");
            try {
                jw0Var.m(new JSONObject());
                u(iy0Var, str2, x(string, "req_id"));
            } catch (RuntimeException e) {
                u(iy0Var, str3, y("req_id", string, "error", e.getMessage()));
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    public final void c() {
        if (this.b0 == null) {
            return;
        }
        sr0 sr0Var = this.n0;
        if (sr0Var == null) {
            this.n0 = sr0.b(getContext(), this.Q, this.b0.id);
        } else {
            sr0Var.f();
        }
    }

    public final iy0 d() {
        gy0 gy0Var = this.a;
        long j = this.w0;
        boolean z = this.x0;
        String str = this.K0;
        iy0 iy0Var = new iy0();
        iy0Var.c = this;
        iy0Var.d = gy0Var;
        iy0Var.a = j;
        iy0Var.b = z;
        iy0Var.e = str;
        return iy0Var;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z47 z47Var;
        Uri[] uriArr;
        if (i == v28.w4) {
            gy0 gy0Var = this.a;
            if (gy0Var != null) {
                gy0Var.setBackgroundColor(h(d7c.X5));
            }
            if (!this.u0) {
                int i3 = d7c.tj;
                int h = h(i3);
                this.t0 = h;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN);
                ge0 ge0Var = this.s;
                ge0Var.setColorFilter(porterDuffColorFilter);
                jzb jzbVar = this.r;
                if (jzbVar != null) {
                    jzbVar.m = Integer.valueOf(this.t0);
                    this.r.d(1.0f, i3, this.e);
                }
                ge0Var.invalidate();
            }
            w();
            return;
        }
        if (i != v28.l5) {
            if (i == v28.m5) {
                int intValue = ((Integer) objArr[0]).intValue();
                if (intValue != 4000 || (z47Var = this.c0) == null) {
                    return;
                }
                z47Var.run();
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
        rk4.b("[webviewcontainer] #" + this.S0 + " " + str);
    }

    public final void f() {
        e("destroyWebView preserving=" + this.F0);
        gy0 gy0Var = this.a;
        if (gy0Var != null) {
            if (gy0Var.getParent() != null) {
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
            rt0 rt0Var = this.o0;
            if (rt0Var != null) {
                rt0Var.f.remove(this.O0);
                this.o0 = null;
                this.N0 = null;
            }
        }
    }

    public final void g(String str) {
        new b61(this, this.e).Q(R.raw.error, 36, str).j();
    }

    public BotWebViewContainer$BotWebViewProxy getBotProxy() {
        return this.v0;
    }

    public int getMinHeight() {
        if (!(getParent() instanceof r52)) {
            return 0;
        }
        r52 r52Var = (r52) getParent();
        if (r52Var.N) {
            return (int) ((r52Var.getMeasuredHeight() - r52Var.getOffsetY()) + this.D0);
        }
        return 0;
    }

    public String getOriginHost() {
        gy0 gy0Var = this.a;
        if (gy0Var == null) {
            return null;
        }
        return i(gy0Var.getUrl());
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

    public gy0 getWebView() {
        return this.a;
    }

    public final int h(int i) {
        z6c z6cVar = this.e;
        return z6cVar != null ? z6cVar.h(i) : d7c.v0(null, i, false);
    }

    public final void j(iy0 iy0Var, jw0 jw0Var, String str, String str2, String str3) {
        Object obj;
        JSONObject jSONObject;
        if (jw0Var == null || this.b0 == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            String string = jSONObject2.getString("req_id");
            try {
                String optString = jSONObject2.optString("key");
                if (optString == null) {
                    u(iy0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                    return;
                }
                try {
                    Pair f = jw0Var.f(optString);
                    if (!jw0Var.d || (obj = f.first) != null) {
                        u(iy0Var, str2, y("req_id", string, "value", f.first));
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
                    u(iy0Var, str2, jSONObject);
                } catch (RuntimeException e) {
                    u(iy0Var, str3, y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception unused2) {
                u(iy0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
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
        if ((this.R || z2) && (z3 = this.s0) && (getParent() instanceof r52)) {
            r52 r52Var = (r52) getParent();
            byte b = 0;
            if (z) {
                this.S = r52Var.getSwipeOffsetY() == r52Var.getTopActionBarOffsetY() + (-r52Var.getOffsetY());
            }
            int max = Math.max(getMinHeight(), (int) (r52Var.getTopActionBarOffsetY() + ((r52Var.getMeasuredHeight() - r52Var.getOffsetY()) - r52Var.getSwipeOffsetY()) + this.D0));
            if (!z2 && max == this.A0 && this.B0 == z && this.C0 == this.S) {
                return;
            }
            this.A0 = max;
            this.B0 = z;
            this.C0 = this.S;
            String str = "{height:" + (max / cn.p) + ",is_state_stable:" + z + ",is_expanded:" + this.S + "}";
            if (!z3 || o()) {
                v28.f(this.Q).d(new ex0(this, jz6.n("window.Telegram.WebView.receiveEvent('viewport_changed', ", str, ");"), b));
            } else {
                e("notifyEvent viewport_changed dropped for untrusted document");
            }
        }
    }

    public final boolean m(iy0 iy0Var) {
        boolean z;
        if (iy0Var == null) {
            return false;
        }
        String str = (String) iy0Var.e;
        if (((ly0) iy0Var.c) != this || ((gy0) iy0Var.d) != this.a || iy0Var.a != this.w0 || (z = iy0Var.b) != this.x0) {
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
        v28.e().b(this, v28.w4);
        v28.e().b(this, v28.l5);
        v28.e().b(this, v28.m5);
        setTag(R.id.bulletin_delegate_tag, new k00(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e("detached");
        v28.e().n(this, v28.w4);
        v28.e().n(this, v28.l5);
        v28.e().n(this, v28.m5);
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
        TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(j));
        TLRPC.UserFull c2 = cq7.w1(i).c2(j);
        String p = lvc.p(b2);
        ge0 ge0Var = this.s;
        if (p != null && p.equals("DurgerKingBot")) {
            ge0Var.setVisibility(0);
            ge0Var.setAlpha(1.0f);
            ge0Var.p(null, null, kzb.g(R.raw.durgerking_placeholder, Integer.valueOf(h(d7c.U6))));
            setupFlickerParams(false);
            return;
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = i57.e0(i).b.bots;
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
                tL_attachMenuBotIcon = i57.m0(tL_attachMenuBot);
            } else {
                z = false;
            }
            if (tL_attachMenuBotIcon != null) {
                ge0Var.setVisibility(0);
                ge0Var.setAlpha(1.0f);
                ge0Var.m(tz5.b(tL_attachMenuBotIcon.icon), null, null, tL_attachMenuBot);
                setupFlickerParams(z);
                return;
            }
            return;
        }
        z6c z6cVar = this.e;
        if (c2 != null && (botInfo = c2.bot_info) != null && (botappsettings = botInfo.app_settings) != null && botappsettings.placeholder_svg_path != null) {
            ge0Var.setVisibility(0);
            ge0Var.setAlpha(1.0f);
            jzb i4 = kzb.i(512, 512, c2.bot_info.app_settings.placeholder_svg_path);
            this.r = i4;
            if (i4 != null) {
                i4.m = Integer.valueOf(this.t0);
                this.r.d(1.0f, d7c.tj, z6cVar);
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
        jzb i5 = kzb.i(512, 512, path);
        this.r = i5;
        if (i5 != null) {
            i5.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, d7c.tj, z6cVar);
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
        v28.f(i).d(new ex0(this, str, (byte) 1));
    }

    public final void s(iy0 iy0Var) {
        if (this.b0 != null) {
            c();
            sr0 sr0Var = this.n0;
            if (sr0Var == null) {
                return;
            }
            try {
                u(iy0Var, "biometry_info_received", sr0Var.e());
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    public void setBotUser(TLRPC.User user) {
        this.b0 = user;
    }

    public void setDelegate(ox0 ox0Var) {
        this.c = ox0Var;
    }

    public void setFlickerViewColor(int i) {
        int a = cn.B(i) > 0.7f ? d7c.a(0.0f, -0.15f, i) : d7c.a(0.025f, 0.15f, i);
        if (this.t0 == a) {
            return;
        }
        this.t0 = a;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(a, PorterDuff.Mode.SRC_IN);
        ge0 ge0Var = this.s;
        ge0Var.setColorFilter(porterDuffColorFilter);
        jzb jzbVar = this.r;
        if (jzbVar != null) {
            jzbVar.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, d7c.tj, this.e);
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
        gy0 gy0Var = this.a;
        if (gy0Var != null) {
            gy0Var.setCloseListener(runnable);
        }
    }

    public void setOnVerifiedAge(zwc zwcVar) {
        this.T0 = zwcVar;
    }

    public void setOpener(gy0 gy0Var) {
        gy0 gy0Var2;
        this.z0 = gy0Var;
        if (this.s0 || (gy0Var2 = this.a) == null) {
            return;
        }
        gy0Var2.f = gy0Var;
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

    public void setWasOpenedByBot(amd amdVar) {
        this.J0 = amdVar;
    }

    public void setWasOpenedByLinkIntent(boolean z) {
        this.I0 = z;
    }

    public void setWebViewProgressListener(my2 my2Var) {
        this.x = my2Var;
    }

    public void setWebViewScrollListener(ky0 ky0Var) {
        this.d = ky0Var;
        gy0 gy0Var = this.a;
        if (gy0Var != null) {
            gy0Var.f(this, ky0Var);
        }
    }

    public final void u(iy0 iy0Var, String str, JSONObject jSONObject) {
        if (m(iy0Var)) {
            v(str, jSONObject);
            return;
        }
        e("notifyEvent " + str + " dropped after document change");
    }

    @Override // w6c
    public final void updateColors() {
        ge0 ge0Var;
        int h;
        try {
            if (this.a != null && (h = h(d7c.X5)) != this.G0) {
                this.G0 = h;
                this.a.setBackgroundColor(h);
            }
            if (this.u0 || (ge0Var = this.s) == null) {
                return;
            }
            int i = this.t0;
            int i2 = d7c.tj;
            if (i != h(i2)) {
                int h2 = h(i2);
                this.t0 = h2;
                ge0Var.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                jzb jzbVar = this.r;
                if (jzbVar != null) {
                    jzbVar.m = Integer.valueOf(this.t0);
                }
                ge0Var.invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void v(String str, JSONObject jSONObject) {
        if (this.s0 && !o()) {
            e("notifyEvent " + str + " dropped for untrusted document");
            return;
        }
        e("notifyEvent " + str);
        v28.f(this.Q).d(new ex0(this, "window.Telegram.WebView.receiveEvent('" + str + "', " + jSONObject + ");", (byte) 0));
    }

    public final void w() {
        JSONObject jSONObject;
        JSONObject u;
        try {
            u = rz0.u(this.e, true);
        } catch (Exception e) {
            rk4.g(e, true);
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

    public void I(gy0 gy0Var) {
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setKeyboardFocusable(boolean z) {
    }

    public void B(boolean z, String str) {
    }

    public void G(boolean z, boolean z2) {
    }
}
