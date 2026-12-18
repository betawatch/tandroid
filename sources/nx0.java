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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class nx0 extends FrameLayout implements r18, c6c {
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
    public tkd J0;
    public String K;
    public String K0;
    public int L;
    public final Rect L0;
    public int M;
    public int M0;
    public String N;
    public kx0 N0;
    public String O;
    public final yv0 O0;
    public String P;
    public int P0;
    public int Q;
    public int Q0;
    public boolean R;
    public long R0;
    public boolean S;
    public final int S0;
    public long T;
    public vvc T0;
    public long U;
    public boolean V;
    public boolean W;
    public ix0 a;
    public boolean a0;
    public String b;
    public TLRPC.User b0;
    public qw0 c;
    public e47 c0;
    public mx0 d;
    public Activity d0;
    public final f6c e;
    public boolean e0;
    public final TextView f;
    public String f0;
    public ee g0;
    public boolean h;
    public int h0;
    public long i0;
    public long j0;
    public mc1 k0;
    public boolean l0;
    public String m0;
    public final lg1 n;
    public tq0 n0;
    public ss0 o0;
    public lr0 p0;
    public lv0 q0;
    public oyb r;
    public lv0 r0;
    public final gd0 s;
    public final boolean s0;
    public int t0;
    public boolean u0;
    public BotWebViewContainer$BotWebViewProxy v0;
    public boolean w;
    public long w0;
    public lx2 x;
    public boolean x0;
    public ValueCallback y;
    public BotWebViewContainer$WebViewProxy y0;
    public ix0 z0;

    public nx0(int i, f6c f6cVar, Context context, boolean z) {
        super(context);
        lg1 lg1Var = new lg1();
        this.n = lg1Var;
        int i2 = j6c.xi;
        this.H = h(i2);
        int i3 = j6c.Bi;
        this.I = h(i3);
        this.J = "";
        this.L = h(i2);
        this.M = h(i3);
        this.N = "";
        this.O = "";
        this.Q = ztc.w0;
        this.E0 = -1;
        this.L0 = new Rect(0, 0, 0, 0);
        this.M0 = 0;
        this.O0 = new yv0(this, (byte) 2);
        this.P0 = -1;
        this.Q0 = 0;
        int i4 = V0;
        V0 = i4 + 1;
        this.S0 = i4;
        this.s0 = z;
        this.e = f6cVar;
        e("created new webview container");
        if (context instanceof Activity) {
            this.d0 = (Activity) context;
        }
        lg1Var.k = false;
        lg1Var.b(i, v18.i2);
        gd0 gd0Var = new gd0(this, context);
        this.s = gd0Var;
        int h = h(j6c.tj);
        this.t0 = h;
        gd0Var.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
        gd0Var.getImageReceiver().V0 = true;
        addView(gd0Var, zdf.e(-1, -2, 48));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setText(on6.M0(2131752888, null));
        m7c.X(textView, j6c.s6, f6cVar);
        textView.setTextSize(1, 15.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        int M = cm.M(16.0f);
        textView.setPadding(M, M, M, M);
        addView(textView, zdf.e(-1, -2, 17));
        setFocusable(false);
    }

    public static WebResourceResponse K(String str, String str2, Map map) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(l21.x(Uri.parse(str2), "https", null, Q(cm.K0(str2, false)), null)).openConnection();
            httpURLConnection.setRequestMethod(str);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            httpURLConnection.connect();
            return new WebResourceResponse(httpURLConnection.getContentType().split(";", 2)[0], httpURLConnection.getContentEncoding(), httpURLConnection.getInputStream());
        } catch (Exception e) {
            pj4.g(e, true);
            return null;
        }
    }

    public static String Q(String str) {
        try {
            str = IDN.toASCII(str, 1);
        } catch (Exception e) {
            pj4.g(e, true);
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
        sb.append(ep7.s1(ztc.w0).q4.D2.f);
        return sb.toString();
    }

    public static String X(String str) {
        if (str == null) {
            return str;
        }
        if (!n(Uri.parse(str))) {
            return str;
        }
        String K0 = cm.K0(str, false);
        try {
            K0 = IDN.toASCII(K0, 1);
        } catch (Exception unused) {
        }
        String Q = Q(K0);
        HashMap hashMap = W0;
        if (hashMap == null) {
            hashMap = new HashMap();
            W0 = hashMap;
        }
        hashMap.put(Q, K0);
        return l21.x(Uri.parse(str), "https", null, Q, null);
    }

    public static String i(String str) {
        if (str != null && !str.isEmpty()) {
            Uri parse = Uri.parse(str);
            String scheme = parse.getScheme();
            String host = parse.getHost();
            int port = parse.getPort();
            if (scheme != null && host != null) {
                StringBuilder p = wz8.p(scheme, "://", host);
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
        String K0 = cm.K0(str, false);
        if (K0 == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder(".");
        sb.append(ep7.s1(ztc.w0).q4.D2.f);
        return (!K0.endsWith(sb.toString()) || (str2 = (String) W0.get(K0)) == null) ? str : l21.x(Uri.parse(str), "tonsite", null, str2, null);
    }

    private void setupFlickerParams(boolean z) {
        this.w = z;
        gd0 gd0Var = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gd0Var.getLayoutParams();
        layoutParams.gravity = z ? 17 : 48;
        if (z) {
            int M = cm.M(100.0f);
            layoutParams.height = M;
            layoutParams.width = M;
        } else {
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        gd0Var.requestLayout();
    }

    private void setupWebView(ix0 ix0Var) {
        V(ix0Var, null);
    }

    public static void t(int i, ix0 ix0Var, kx0 kx0Var, String str, JSONObject jSONObject) {
        if (ix0Var == null) {
            return;
        }
        v18.f(i).d(new tl7(ix0Var, kx0Var, str, jSONObject, (byte) 15));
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
    public final void C(BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy, final kx0 kx0Var, String str, String str2) {
        char c;
        int i;
        final byte b;
        mc1 mc1Var;
        nx0 nx0Var;
        kx0 kx0Var2;
        TextView textView;
        TextView textView2;
        TextView textView3;
        int i2;
        lv0 lv0Var;
        lv0 lv0Var2;
        lv0 lv0Var3;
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
        lv0 lv0Var4;
        boolean z5;
        boolean z6;
        String g;
        lv0 lv0Var5;
        long j;
        String str9;
        boolean z7;
        if (this.s0) {
            if (this.a == null || this.c == null) {
                e("onEventReceived " + str + ": no webview or delegate!");
                return;
            }
            if (!m(kx0Var)) {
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
            yv0 yv0Var = this.O0;
            long j2 = 1000;
            f6c f6cVar = this.e;
            uy0 uy0Var = null;
            CharSequence charSequence = null;
            String str10 = null;
            String str11 = null;
            uz0 uz0Var = null;
            uy0Var = null;
            uy0Var = null;
            uy0Var = null;
            uy0Var = null;
            uy0Var = null;
            uy0Var = null;
            uy0Var = null;
            uy0Var = null;
            uy0Var = null;
            uy0Var = null;
            uy0Var = null;
            uy0Var = null;
            uy0Var = null;
            switch (c2) {
                case 0:
                    if (this.b0 != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(str2);
                            String string = jSONObject.getString("req_id");
                            String string2 = jSONObject.getString("method");
                            String obj = jSONObject.get("params").toString();
                            int i3 = this.Q;
                            ix0 ix0Var = this.a;
                            TL_bots.invokeWebViewCustomMethod invokewebviewcustommethod = new TL_bots.invokeWebViewCustomMethod();
                            invokewebviewcustommethod.bot = ep7.s1(i3).o1(this.b0.id);
                            invokewebviewcustommethod.custom_method = string2;
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            invokewebviewcustommethod.params = tL_dataJSON;
                            tL_dataJSON.data = obj;
                            ConnectionsManager.getInstance(i3).sendRequest(invokewebviewcustommethod, new bw0((KeyEvent.Callback) this, (Object) string, i3, (Object) ix0Var, (Object) kx0Var, (byte) 0));
                            break;
                        } catch (Exception e) {
                            pj4.f(e);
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
                    if (this.l0 && (mc1Var = this.k0) != null) {
                        mc1Var.dismiss();
                        break;
                    }
                    break;
                case 2:
                    s(kx0Var);
                    break;
                case 3:
                    try {
                        JSONObject jSONObject2 = new JSONObject(str2);
                        Uri parse = Uri.parse(jSONObject2.optString("url"));
                        String optString = jSONObject2.optString("try_browser");
                        if (ep7.s1(this.Q).P3 != null && ep7.s1(this.Q).P3.contains(parse.getScheme())) {
                            E(parse, optString, jSONObject2.optBoolean("try_instant_view"), true, false);
                            break;
                        }
                    } catch (Exception e2) {
                        pj4.f(e2);
                        return;
                    }
                    break;
                case 4:
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        if (this.p0 == null) {
                            this.p0 = lr0.c(getContext(), this.Q, this.b0.id);
                        }
                        try {
                            JSONObject jSONObject3 = new JSONObject(str2);
                            String string3 = jSONObject3.getString("url");
                            String string4 = jSONObject3.getString("file_name");
                            if (this.p0.d(string3) != null) {
                                this.p0.b(string3, string4);
                                u(kx0Var, "file_download_requested", x("downloading", "status"));
                                break;
                            } else {
                                TL_bots.checkDownloadFileParams checkdownloadfileparams = new TL_bots.checkDownloadFileParams();
                                checkdownloadfileparams.bot = ep7.s1(this.Q).q1(this.b0);
                                checkdownloadfileparams.file_name = string4;
                                checkdownloadfileparams.url = string3;
                                ConnectionsManager.getInstance(this.Q).sendRequest(checkdownloadfileparams, new xv0((Object) this, (Object) kx0Var, (Object) string3, (Object) string4, (byte) 0));
                                break;
                            }
                        } catch (Exception e3) {
                            pj4.f(e3);
                            u(kx0Var, "file_download_requested", x("cancelled", "status"));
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
                                    arrayList.add(new jx0(jSONArray.getJSONObject(i5)));
                                }
                                if (arrayList.size() <= 3) {
                                    final AtomicBoolean atomicBoolean = new AtomicBoolean();
                                    if (arrayList.size() >= 1) {
                                        final jx0 jx0Var = (jx0) arrayList.get(0);
                                        final byte b2 = 0;
                                        alertDialog$Builder.j(jx0Var.b, new wd(this) { // from class: uv0
                                            public final /* synthetic */ nx0 b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // wd
                                            public final void p(ee eeVar, int i6) {
                                                byte b3 = b2;
                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                jx0 jx0Var2 = jx0Var;
                                                kx0 kx0Var3 = kx0Var;
                                                nx0 nx0Var2 = this.b;
                                                switch (b3) {
                                                    case 0:
                                                        eeVar.dismiss();
                                                        try {
                                                            nx0Var2.T = System.currentTimeMillis();
                                                            nx0Var2.u(kx0Var3, "popup_closed", new JSONObject().put("button_id", jx0Var2.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e4) {
                                                            pj4.g(e4, true);
                                                            return;
                                                        }
                                                    case 1:
                                                        eeVar.dismiss();
                                                        try {
                                                            nx0Var2.T = System.currentTimeMillis();
                                                            nx0Var2.u(kx0Var3, "popup_closed", new JSONObject().put("button_id", jx0Var2.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e5) {
                                                            pj4.g(e5, true);
                                                            return;
                                                        }
                                                    default:
                                                        eeVar.dismiss();
                                                        try {
                                                            nx0Var2.T = System.currentTimeMillis();
                                                            nx0Var2.u(kx0Var3, "popup_closed", new JSONObject().put("button_id", jx0Var2.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e6) {
                                                            pj4.g(e6, true);
                                                        }
                                                }
                                            }
                                        });
                                    }
                                    if (arrayList.size() >= 2) {
                                        final jx0 jx0Var2 = (jx0) arrayList.get(1);
                                        final byte b3 = 1;
                                        alertDialog$Builder.g(jx0Var2.b, new wd(this) { // from class: uv0
                                            public final /* synthetic */ nx0 b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // wd
                                            public final void p(ee eeVar, int i6) {
                                                byte b32 = b3;
                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                jx0 jx0Var22 = jx0Var2;
                                                kx0 kx0Var3 = kx0Var;
                                                nx0 nx0Var2 = this.b;
                                                switch (b32) {
                                                    case 0:
                                                        eeVar.dismiss();
                                                        try {
                                                            nx0Var2.T = System.currentTimeMillis();
                                                            nx0Var2.u(kx0Var3, "popup_closed", new JSONObject().put("button_id", jx0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e4) {
                                                            pj4.g(e4, true);
                                                            return;
                                                        }
                                                    case 1:
                                                        eeVar.dismiss();
                                                        try {
                                                            nx0Var2.T = System.currentTimeMillis();
                                                            nx0Var2.u(kx0Var3, "popup_closed", new JSONObject().put("button_id", jx0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e5) {
                                                            pj4.g(e5, true);
                                                            return;
                                                        }
                                                    default:
                                                        eeVar.dismiss();
                                                        try {
                                                            nx0Var2.T = System.currentTimeMillis();
                                                            nx0Var2.u(kx0Var3, "popup_closed", new JSONObject().put("button_id", jx0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e6) {
                                                            pj4.g(e6, true);
                                                        }
                                                }
                                            }
                                        });
                                    }
                                    if (arrayList.size() == 3) {
                                        final jx0 jx0Var3 = (jx0) arrayList.get(2);
                                        String str12 = jx0Var3.b;
                                        final byte b4 = 2;
                                        wd wdVar = new wd(this) { // from class: uv0
                                            public final /* synthetic */ nx0 b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // wd
                                            public final void p(ee eeVar, int i6) {
                                                byte b32 = b4;
                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                jx0 jx0Var22 = jx0Var3;
                                                kx0 kx0Var3 = kx0Var;
                                                nx0 nx0Var2 = this.b;
                                                switch (b32) {
                                                    case 0:
                                                        eeVar.dismiss();
                                                        try {
                                                            nx0Var2.T = System.currentTimeMillis();
                                                            nx0Var2.u(kx0Var3, "popup_closed", new JSONObject().put("button_id", jx0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e4) {
                                                            pj4.g(e4, true);
                                                            return;
                                                        }
                                                    case 1:
                                                        eeVar.dismiss();
                                                        try {
                                                            nx0Var2.T = System.currentTimeMillis();
                                                            nx0Var2.u(kx0Var3, "popup_closed", new JSONObject().put("button_id", jx0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e5) {
                                                            pj4.g(e5, true);
                                                            return;
                                                        }
                                                    default:
                                                        eeVar.dismiss();
                                                        try {
                                                            nx0Var2.T = System.currentTimeMillis();
                                                            nx0Var2.u(kx0Var3, "popup_closed", new JSONObject().put("button_id", jx0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e6) {
                                                            pj4.g(e6, true);
                                                        }
                                                }
                                            }
                                        };
                                        kx0Var2 = kx0Var;
                                        nx0Var = this;
                                        alertDialog$Builder.h(str12, wdVar);
                                    } else {
                                        nx0Var = this;
                                        kx0Var2 = kx0Var;
                                    }
                                    alertDialog$Builder.i(new yf(nx0Var, atomicBoolean, kx0Var2, (byte) 4));
                                    nx0Var.g0 = alertDialog$Builder.o();
                                    if (arrayList.size() >= 1) {
                                        jx0 jx0Var4 = (jx0) arrayList.get(0);
                                        if (jx0Var4.c >= 0 && (textView3 = (TextView) nx0Var.g0.d(-1)) != null) {
                                            textView3.setTextColor(nx0Var.h(jx0Var4.c));
                                        }
                                    }
                                    if (arrayList.size() >= 2) {
                                        jx0 jx0Var5 = (jx0) arrayList.get(1);
                                        if (jx0Var5.c >= 0 && (textView2 = (TextView) nx0Var.g0.d(-2)) != null) {
                                            textView2.setTextColor(nx0Var.h(jx0Var5.c));
                                        }
                                    }
                                    if (arrayList.size() == 3) {
                                        jx0 jx0Var6 = (jx0) arrayList.get(2);
                                        if (jx0Var6.c >= 0 && (textView = (TextView) nx0Var.g0.d(-3)) != null) {
                                            textView.setTextColor(nx0Var.h(jx0Var6.c));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    } catch (JSONException e4) {
                        pj4.f(e4);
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
                            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                            TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                            tL_inputInvoiceSlug.slug = optString3;
                            tL_payments_getPaymentForm.invoice = tL_inputInvoiceSlug;
                            ConnectionsManager.getInstance(this.Q).sendRequest(tL_payments_getPaymentForm, new ep0((Object) this, (Object) optString3, (Object) tL_inputInvoiceSlug, (byte) 7));
                            break;
                        }
                    } catch (JSONException e5) {
                        pj4.f(e5);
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
                            u(kx0Var, "emoji_status_failed", x("UNKNOWN_ERROR", "error"));
                            break;
                        } else {
                            wta.f(this.Q, user, j4, i2, new vv0(this, kx0Var, (byte) 4));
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
                        pj4.f(e6);
                        return;
                    }
                case '\t':
                    try {
                        this.c.k(new JSONObject(str2).optBoolean("need_confirmation"));
                        break;
                    } catch (JSONException e7) {
                        pj4.f(e7);
                        return;
                    }
                case '\n':
                    try {
                        if (!this.l0 && this.d0 != null) {
                            this.m0 = new JSONObject(str2).optString("text");
                            this.l0 = true;
                            if (this.d0.checkSelfPermission("android.permission.CAMERA") != 0) {
                                v18.e().a(new lw0(this, kx0Var, (byte) 0), v18.i5);
                                this.d0.requestPermissions(new String[]{"android.permission.CAMERA"}, 5000);
                                break;
                            } else {
                                Activity activity = this.d0;
                                if (activity != null) {
                                    this.k0 = qc1.q0(activity, 3, new uu6(this));
                                    break;
                                }
                            }
                        }
                    } catch (JSONException e8) {
                        pj4.f(e8);
                        return;
                    }
                    break;
                case 11:
                    if (!k(4)) {
                        final int i6 = this.Q;
                        final ix0 ix0Var2 = this.a;
                        final String[] strArr = {"cancelled"};
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getContext(), f6cVar);
                        alertDialog$Builder2.k(on6.L0(2131745018));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        String r = muc.r(this.b0);
                        if (TextUtils.isEmpty(r)) {
                            spannableStringBuilder.append((CharSequence) cm.V2(on6.L0(2131754054)));
                        } else {
                            spannableStringBuilder.append((CharSequence) cm.V2(on6.Z(2131754051, r)));
                        }
                        final boolean z11 = ep7.s1(this.Q).C0.indexOfKey(this.b0.id) >= 0;
                        if (z11) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.append((CharSequence) on6.L0(2131754053));
                        }
                        alertDialog$Builder2.f(spannableStringBuilder);
                        alertDialog$Builder2.j(on6.L0(2131745059), new wd() { // from class: cw0
                            @Override // wd
                            public final void p(ee eeVar, int i7) {
                                strArr[0] = null;
                                eeVar.dismiss();
                                nx0 nx0Var2 = nx0.this;
                                int i8 = nx0Var2.Q;
                                boolean z12 = z11;
                                int i9 = i6;
                                ix0 ix0Var3 = ix0Var2;
                                kx0 kx0Var3 = kx0Var;
                                if (z12) {
                                    ep7.s1(i8).u5(new i17((Object) nx0Var2, i9, (Object) ix0Var3, (Object) kx0Var3, (byte) 8), nx0Var2.b0.id);
                                    return;
                                }
                                noa.B(i8).q0(loa.g(ztc.h(nx0Var2.Q).f(), nx0Var2.b0.id, null, null, null, null, true, 0, 0));
                                try {
                                    JSONObject jSONObject7 = new JSONObject();
                                    jSONObject7.put("status", "sent");
                                    nx0.t(i9, ix0Var3, kx0Var3, "phone_requested", jSONObject7);
                                } catch (Exception e9) {
                                    pj4.g(e9, true);
                                }
                            }
                        });
                        alertDialog$Builder2.g(on6.L0(2131752564), new pn0((byte) 8));
                        W(4, alertDialog$Builder2.a, new dw0(strArr, i6, ix0Var2, kx0Var, (byte) 0));
                        break;
                    } else {
                        try {
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put("status", "cancelled");
                            u(kx0Var, "phone_requested", jSONObject7);
                            break;
                        } catch (Exception e9) {
                            pj4.f(e9);
                            return;
                        }
                    }
                case '\f':
                    w();
                    break;
                case '\r':
                    if (this.b0 != null) {
                        lv0 lv0Var6 = this.r0;
                        if (lv0Var6 == null) {
                            getContext();
                            int i7 = this.Q;
                            lv0 lv0Var7 = new lv0(i7, ztc.h(i7).e(), this.b0.id, true);
                            this.r0 = lv0Var7;
                            lv0Var = lv0Var7;
                        } else {
                            lv0Var = lv0Var6;
                        }
                        j(kx0Var, lv0Var, str2, "secure_storage_key_received", "secure_storage_failed");
                        break;
                    }
                    break;
                case 14:
                    if (this.o0 == null) {
                        ss0 d = ss0.d(getContext(), this.Q, this.b0.id);
                        this.o0 = d;
                        d.f.add(yv0Var);
                    }
                    this.N0 = kx0Var;
                    yv0Var.run();
                    break;
                case 15:
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        this.T = 0L;
                        e S = LaunchActivity.S();
                        if (S != null && S.getParentLayout() != null) {
                            aw5 parentLayout = S.getParentLayout();
                            S.presentFragment(ProfileActivity.i3(this.b0.id));
                            cm.i3(parentLayout, "botPermissionBiometry");
                            qw0 qw0Var = this.c;
                            if (qw0Var != null) {
                                qw0Var.b();
                                break;
                            }
                        }
                    }
                    break;
                case 16:
                    l(!((getParent() instanceof w42) && ((w42) getParent()).c), true);
                    break;
                case 17:
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        wta.a(this.Q, this.b0.id, new vv0(this, kx0Var, (byte) 0));
                        break;
                    }
                    break;
                case 18:
                    tt0 A = this.c.A();
                    if (A == null || !A.h()) {
                        u(kx0Var, "device_orientation_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(kx0Var, "device_orientation_stopped", null);
                        break;
                    }
                case 19:
                    if (this.b0 != null) {
                        lv0 lv0Var8 = this.q0;
                        if (lv0Var8 == null) {
                            getContext();
                            int i8 = this.Q;
                            lv0 lv0Var9 = new lv0(i8, ztc.h(i8).e(), this.b0.id, false);
                            this.q0 = lv0Var9;
                            lv0Var2 = lv0Var9;
                        } else {
                            lv0Var2 = lv0Var8;
                        }
                        T(kx0Var, lv0Var2, str2, "device_storage_key_saved", "device_storage_failed");
                        break;
                    }
                    break;
                case 20:
                    if (this.b0 != null) {
                        lv0 lv0Var10 = this.q0;
                        if (lv0Var10 == null) {
                            getContext();
                            int i9 = this.Q;
                            lv0 lv0Var11 = new lv0(i9, ztc.h(i9).e(), this.b0.id, false);
                            this.q0 = lv0Var11;
                            lv0Var3 = lv0Var11;
                        } else {
                            lv0Var3 = lv0Var10;
                        }
                        j(kx0Var, lv0Var3, str2, "device_storage_key_received", "device_storage_failed");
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
                    tq0 tq0Var = this.n0;
                    if (tq0Var != null) {
                        if (tq0Var.e) {
                            tq0Var.h(str3, true, null, new pq0(tq0Var, new vv0(this, kx0Var, (byte) 3), (byte) 0));
                            break;
                        } else {
                            try {
                                JSONObject jSONObject8 = new JSONObject();
                                jSONObject8.put("status", "failed");
                                u(kx0Var, "biometry_auth_requested", jSONObject8);
                                break;
                            } catch (Exception e10) {
                                pj4.f(e10);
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
                    qw0 qw0Var2 = this.c;
                    if (qw0Var2 != null) {
                        qw0Var2.p(z);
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
                            if (!(getParent() instanceof w42)) {
                                return;
                            }
                        }
                    } catch (Exception unused6) {
                        z2 = true;
                    }
                    e("allowScroll " + z2 + " " + z3);
                    if (!(getParent() instanceof w42)) {
                        ((w42) getParent()).a(z2, z3);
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
                        pj4.f(e11);
                        return;
                    }
                case 25:
                    if (this.b0 != null) {
                        lv0 lv0Var12 = this.r0;
                        if (lv0Var12 == null) {
                            getContext();
                            int i10 = this.Q;
                            lv0 lv0Var13 = new lv0(i10, ztc.h(i10).e(), this.b0.id, true);
                            this.r0 = lv0Var13;
                            lv0Var12 = lv0Var13;
                        }
                        P(kx0Var, lv0Var12, str2);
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
                                            pj4.f(e);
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
                            if (ep7.s1(this.Q).l5()) {
                                ee eeVar = new ee(this.d0);
                                new HttpGetFileTask(new ew0(this, eeVar, str132, str142, str7, (byte) 1), null).execute(str8);
                                eeVar.r(250L);
                                break;
                            } else {
                                new m09((e) new nw0(this), 14, true).show();
                                break;
                            }
                        }
                    }
                    break;
                case 27:
                    if (this.b0 != null) {
                        if (this.o0 == null) {
                            ss0 d2 = ss0.d(getContext(), this.Q, this.b0.id);
                            this.o0 = d2;
                            d2.f.add(yv0Var);
                        }
                        this.N0 = kx0Var;
                        boolean f = this.o0.f();
                        ss0 ss0Var = this.o0;
                        if (f) {
                            ss0Var.i(new wv0(this, kx0Var, (byte) 0));
                            break;
                        } else {
                            ss0Var.h(new vv0(this, kx0Var, (byte) 1));
                            break;
                        }
                    }
                    break;
                case 28:
                    tt0 A2 = this.c.A();
                    try {
                        j2 = new JSONObject(str2).getLong("refresh_rate");
                    } catch (Exception unused7) {
                    }
                    long k = Utilities.k(j2, 1000L, 20L);
                    if (A2 == null || !A2.d(k)) {
                        u(kx0Var, "gyroscope_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(kx0Var, "gyroscope_started", null);
                        break;
                    }
                case 29:
                    try {
                        z4 = new JSONObject(str2).optBoolean("return_back");
                    } catch (Exception e16) {
                        pj4.f(e16);
                        z4 = false;
                    }
                    this.c.z();
                    if (z4) {
                        if (this.I0 && LaunchActivity.L1 != null) {
                            Activity X = cm.X(getContext());
                            if (X == null) {
                                X = LaunchActivity.L1;
                            }
                            if (X != null && !X.isFinishing()) {
                                X.moveTaskToBack(true);
                                break;
                            }
                        } else if (this.J0 != null && (launchActivity = LaunchActivity.L1) != null && launchActivity.O() != null) {
                            vz0 O = LaunchActivity.L1.O();
                            ArrayList<uz0> tabs = O.getTabs();
                            int i11 = 0;
                            while (true) {
                                if (i11 < tabs.size()) {
                                    uz0 uz0Var2 = tabs.get(i11);
                                    if (!this.J0.equals(uz0Var2.a) || uz0Var2.b == this.a) {
                                        i11++;
                                    } else {
                                        uz0Var = uz0Var2;
                                    }
                                }
                            }
                            if (uz0Var != null) {
                                O.e(uz0Var);
                                break;
                            }
                        }
                    }
                    break;
                case v18.S /* 30 */:
                    S(this.a.getUrl(), true);
                    break;
                case 31:
                    try {
                        String string6 = new JSONObject(str2).getString("req_id");
                        if (!this.c.h() || System.currentTimeMillis() - this.T > 10000) {
                            u(kx0Var, "clipboard_text_received", new JSONObject().put("req_id", string6));
                            break;
                        } else {
                            CharSequence text = ((ClipboardManager) getContext().getSystemService("clipboard")).getText();
                            u(kx0Var, "clipboard_text_received", new JSONObject().put("req_id", string6).put("data", text != null ? text.toString() : ""));
                            break;
                        }
                    } catch (JSONException e17) {
                        pj4.f(e17);
                        return;
                    }
                case ' ':
                    Activity X2 = cm.X(getContext());
                    if (X2 == null) {
                        X2 = LaunchActivity.L1;
                    }
                    if (X2 != null) {
                        cm.w1(X2.getCurrentFocus());
                        break;
                    }
                    break;
                case '!':
                    tt0 A3 = this.c.A();
                    if (A3 == null || !A3.g()) {
                        u(kx0Var, "gyroscope_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(kx0Var, "gyroscope_stopped", null);
                        break;
                    }
                    break;
                case '\"':
                    if (this.b0 != null) {
                        lv0 lv0Var14 = this.r0;
                        if (lv0Var14 == null) {
                            getContext();
                            int i12 = this.Q;
                            lv0 lv0Var15 = new lv0(i12, ztc.h(i12).e(), this.b0.id, true);
                            this.r0 = lv0Var15;
                            lv0Var4 = lv0Var15;
                        } else {
                            lv0Var4 = lv0Var14;
                        }
                        b(kx0Var, lv0Var4, str2, "secure_storage_cleared", "secure_storage_cleared");
                        break;
                    }
                    break;
                case '#':
                    if (this.b0 != null) {
                        lv0 lv0Var16 = this.q0;
                        if (lv0Var16 == null) {
                            getContext();
                            int i13 = this.Q;
                            lv0 lv0Var17 = new lv0(i13, ztc.h(i13).e(), this.b0.id, false);
                            this.q0 = lv0Var17;
                            lv0Var16 = lv0Var17;
                        }
                        b(kx0Var, lv0Var16, str2, "device_storage_cleared", "device_storage_failed");
                        break;
                    }
                    break;
                case '$':
                    tt0 A4 = this.c.A();
                    try {
                        j2 = new JSONObject(str2).getLong("refresh_rate");
                    } catch (Exception unused8) {
                    }
                    long k2 = Utilities.k(j2, 1000L, 20L);
                    if (A4 == null || !A4.c(k2)) {
                        u(kx0Var, "accelerometer_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(kx0Var, "accelerometer_started", null);
                        break;
                    }
                case '%':
                    tt0 A5 = this.c.A();
                    if (A5 == null || !A5.f()) {
                        u(kx0Var, "accelerometer_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(kx0Var, "accelerometer_stopped", null);
                        break;
                    }
                    break;
                case '&':
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        try {
                            String string7 = new JSONObject(str2).getString("id");
                            if (TextUtils.isEmpty(string7)) {
                                u(kx0Var, "prepared_message_failed", x("MESSAGE_EXPIRED", "error"));
                                break;
                            } else {
                                iu0.U0(getContext(), this.Q, this.b0.id, string7, this.e, new yv0(this, (byte) 0), new o((Object) this, (Object) kx0Var, (Object) botWebViewContainer$BotWebViewProxy, (byte) 4));
                                break;
                            }
                        } catch (Exception e18) {
                            pj4.f(e18);
                            u(kx0Var, "prepared_message_failed", x("MESSAGE_EXPIRED", "error"));
                            return;
                        }
                    }
                    break;
                case '\'':
                    try {
                        this.c.e(new JSONObject(str2).optString("data"));
                        break;
                    } catch (JSONException e19) {
                        pj4.f(e19);
                        return;
                    }
                case '(':
                    M(this.M0, true);
                    break;
                case ')':
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        l47.d0(this.Q);
                        long j7 = this.b0.id;
                        boolean z12 = l47.i2;
                        if (l47.B0(z12 ? 1 : 0, j7)) {
                            u(kx0Var, "home_screen_added", null);
                            break;
                        } else {
                            l47.d0(this.Q).z0(this.b0.id, z12 ? 1 : 0, new wv0(this, kx0Var, (byte) 2));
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
                        u(kx0Var, "fullscreen_changed", y("is_fullscreen", Boolean.TRUE, "blur_enabled", Boolean.valueOf(z6)));
                        break;
                    } else {
                        u(kx0Var, "fullscreen_failed", x(g, "error"));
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
                        pj4.f(e20);
                        return;
                    }
                case ',':
                    if (this.b0 != null) {
                        lv0 lv0Var18 = this.r0;
                        if (lv0Var18 == null) {
                            getContext();
                            int i15 = this.Q;
                            lv0 lv0Var19 = new lv0(i15, ztc.h(i15).e(), this.b0.id, true);
                            this.r0 = lv0Var19;
                            lv0Var5 = lv0Var19;
                        } else {
                            lv0Var5 = lv0Var18;
                        }
                        T(kx0Var, lv0Var5, str2, "secure_storage_key_saved", "secure_storage_failed");
                        break;
                    }
                    break;
                case '-':
                    String g2 = this.c.g(false, true);
                    if (g2 == null) {
                        u(kx0Var, "fullscreen_changed", x(Boolean.FALSE, "is_fullscreen"));
                        break;
                    } else {
                        u(kx0Var, "fullscreen_failed", x(g2, "error"));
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
                            cm.f3(new Runnable() { // from class: zv0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    nx0.this.T0.a(Boolean.valueOf(z13), Double.valueOf(d3), optString6, Double.valueOf(optDouble));
                                }
                            });
                            break;
                        } catch (Exception e21) {
                            pj4.f(e21);
                            return;
                        }
                    }
                    break;
                case '/':
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        this.T = 0L;
                        e S2 = LaunchActivity.S();
                        if (S2 != null && S2.getParentLayout() != null) {
                            aw5 parentLayout2 = S2.getParentLayout();
                            S2.presentFragment(ProfileActivity.i3(this.b0.id));
                            cm.i3(parentLayout2, "botPermissionLocation");
                            qw0 qw0Var3 = this.c;
                            if (qw0Var3 != null) {
                                qw0Var3.b();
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
                        pj4.f(e22);
                        return;
                    }
                    break;
                case '1':
                    try {
                        charSequence = new JSONObject(str2).getString("reason");
                    } catch (Exception unused11) {
                    }
                    c();
                    tq0 tq0Var2 = this.n0;
                    if (tq0Var2 != null) {
                        boolean z14 = tq0Var2.f;
                        if (z14) {
                            s(kx0Var);
                            break;
                        } else if (tq0Var2.e) {
                            if (!z14) {
                                tq0Var2.f = true;
                                tq0Var2.i();
                            }
                            s(kx0Var);
                            break;
                        } else {
                            final Runnable[] runnableArr = {new n40(this, kx0Var, (byte) 20)};
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getContext(), f6cVar);
                            if (TextUtils.isEmpty(charSequence)) {
                                alertDialog$Builder3.k(on6.L0(2131753128));
                                b = 0;
                                alertDialog$Builder3.f(cm.V2(on6.Z(2131753129, muc.r(this.b0))));
                            } else {
                                b = 0;
                                alertDialog$Builder3.k(cm.V2(on6.Z(2131753129, muc.r(this.b0))));
                                alertDialog$Builder3.f(charSequence);
                            }
                            alertDialog$Builder3.j(on6.L0(2131754269), new wd(this) { // from class: fw0
                                public final /* synthetic */ nx0 b;

                                {
                                    this.b = this;
                                }

                                @Override // wd
                                public final void p(ee eeVar2, int i16) {
                                    byte b5 = b;
                                    kx0 kx0Var3 = kx0Var;
                                    Runnable[] runnableArr2 = runnableArr;
                                    nx0 nx0Var2 = this.b;
                                    byte b6 = 0;
                                    switch (b5) {
                                        case 0:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            tq0 tq0Var3 = nx0Var2.n0;
                                            tq0Var3.f = true;
                                            tq0Var3.i();
                                            tq0 tq0Var4 = nx0Var2.n0;
                                            vv0 vv0Var = new vv0(nx0Var2, kx0Var3, (byte) 2);
                                            tq0Var4.getClass();
                                            tq0Var4.h(null, true, null, new pq0(tq0Var4, vv0Var, b6));
                                            break;
                                        default:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            tq0 tq0Var5 = nx0Var2.n0;
                                            tq0Var5.f = true;
                                            tq0Var5.d = true;
                                            tq0Var5.i();
                                            nx0Var2.s(kx0Var3);
                                            break;
                                    }
                                }
                            });
                            final byte b5 = 1;
                            alertDialog$Builder3.g(on6.L0(2131752564), new wd(this) { // from class: fw0
                                public final /* synthetic */ nx0 b;

                                {
                                    this.b = this;
                                }

                                @Override // wd
                                public final void p(ee eeVar2, int i16) {
                                    byte b52 = b5;
                                    kx0 kx0Var3 = kx0Var;
                                    Runnable[] runnableArr2 = runnableArr;
                                    nx0 nx0Var2 = this.b;
                                    byte b6 = 0;
                                    switch (b52) {
                                        case 0:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            tq0 tq0Var3 = nx0Var2.n0;
                                            tq0Var3.f = true;
                                            tq0Var3.i();
                                            tq0 tq0Var4 = nx0Var2.n0;
                                            vv0 vv0Var = new vv0(nx0Var2, kx0Var3, (byte) 2);
                                            tq0Var4.getClass();
                                            tq0Var4.h(null, true, null, new pq0(tq0Var4, vv0Var, b6));
                                            break;
                                        default:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            tq0 tq0Var5 = nx0Var2.n0;
                                            tq0Var5.f = true;
                                            tq0Var5.d = true;
                                            tq0Var5.i();
                                            nx0Var2.s(kx0Var3);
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
                                            uy0Var = uy0.f;
                                            break;
                                        }
                                        break;
                                    case 3535914:
                                        if (optString8.equals("soft")) {
                                            uy0Var = uy0.r;
                                            break;
                                        }
                                        break;
                                    case 99152071:
                                        if (optString8.equals("heavy")) {
                                            uy0Var = uy0.h;
                                            break;
                                        }
                                        break;
                                    case 102970646:
                                        if (optString8.equals("light")) {
                                            uy0Var = uy0.e;
                                            break;
                                        }
                                        break;
                                    case 108511787:
                                        if (optString8.equals("rigid")) {
                                            uy0Var = uy0.n;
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
                                            uy0Var = uy0.x;
                                        }
                                    } else if (optString9.equals("error")) {
                                        uy0Var = uy0.s;
                                    }
                                } else if (optString9.equals("success")) {
                                    uy0Var = uy0.w;
                                }
                            }
                        } else if (optString7.equals("selection_change")) {
                            uy0Var = uy0.y;
                        }
                        if (uy0Var != null) {
                            uy0Var.a();
                            break;
                        }
                    } catch (Exception e23) {
                        pj4.f(e23);
                        return;
                    }
                    break;
                case v18.n0 /* 51 */:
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
                        pj4.f(e24);
                        return;
                    }
                case v18.o0 /* 52 */:
                    try {
                        this.c.y(new JSONObject(str2).optBoolean("allow_vertical_swipe"));
                        break;
                    } catch (JSONException e25) {
                        pj4.f(e25);
                        return;
                    }
                case v18.p0 /* 53 */:
                    try {
                        boolean optBoolean5 = new JSONObject(str2).optBoolean("is_visible");
                        if (optBoolean5 != this.W) {
                            this.W = optBoolean5;
                            this.c.t(optBoolean5);
                            break;
                        }
                    } catch (JSONException e26) {
                        pj4.f(e26);
                        return;
                    }
                    break;
                case v18.q0 /* 54 */:
                    if (this.b0 == null || Build.VERSION.SDK_INT < 26) {
                        str9 = "unsupported";
                    } else {
                        l47.d0(this.Q);
                        str9 = l47.B0(l47.i2 ? 1 : 0, this.b0.id) ? "added" : "missed";
                    }
                    u(kx0Var, "home_screen_checked", x(str9, "status"));
                    break;
                case v18.r0 /* 55 */:
                    try {
                        str10 = new JSONObject(str2).optString("req_id");
                    } catch (Exception e27) {
                        pj4.f(e27);
                    }
                    if (str10 != null) {
                        TL_bots.getRequestedWebViewButton getrequestedwebviewbutton = new TL_bots.getRequestedWebViewButton();
                        getrequestedwebviewbutton.bot = ep7.s1(this.Q).q1(this.b0);
                        getrequestedwebviewbutton.webapp_req_id = str10;
                        byte b6 = 0;
                        ConnectionsManager.getInstance(this.Q).sendRequestTyped(getrequestedwebviewbutton, new tc(b6), new aw0(this, kx0Var, str10, b6));
                        break;
                    }
                    break;
                case '8':
                    tt0 A6 = this.c.A();
                    try {
                        JSONObject jSONObject15 = new JSONObject(str2);
                        j2 = jSONObject15.getLong("refresh_rate");
                        z7 = jSONObject15.optBoolean("need_absolute", false);
                    } catch (Exception unused13) {
                        z7 = false;
                    }
                    long k3 = Utilities.k(j2, 1000L, 20L);
                    if (A6 == null || !A6.e(k3, z7)) {
                        u(kx0Var, "device_orientation_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(kx0Var, "device_orientation_started", null);
                        break;
                    }
                case v18.t0 /* 57 */:
                    try {
                        JSONObject jSONObject16 = new JSONObject(str2);
                        String string8 = jSONObject16.getString("token");
                        try {
                            str11 = jSONObject16.getString("reason");
                        } catch (Exception unused14) {
                        }
                        c();
                        tq0 tq0Var3 = this.n0;
                        if (tq0Var3 != null) {
                            if (tq0Var3.e) {
                                tq0Var3.j(str11, string8, new sd(this, string8, kx0Var, (byte) 6));
                                break;
                            } else {
                                try {
                                    JSONObject jSONObject17 = new JSONObject();
                                    jSONObject17.put("status", "failed");
                                    u(kx0Var, "biometry_token_updated", jSONObject17);
                                    break;
                                } catch (Exception e28) {
                                    pj4.f(e28);
                                    return;
                                }
                            }
                        }
                    } catch (Exception e29) {
                        pj4.f(e29);
                        if (e29 instanceof JSONException) {
                            g("JSON Parse error");
                            return;
                        } else {
                            Y(null);
                            return;
                        }
                    }
                    break;
                case v18.u0 /* 58 */:
                    try {
                        String optString10 = new JSONObject(str2).optString("color", null);
                        boolean isEmpty = TextUtils.isEmpty(optString10);
                        int u0 = isEmpty ? j6c.u0(j6c.U6, f6cVar) : Color.parseColor(optString10);
                        qw0 qw0Var4 = this.c;
                        if (qw0Var4 != null) {
                            if (isEmpty) {
                                qw0Var4.x(u0);
                                break;
                            } else {
                                qw0Var4.r(u0);
                                break;
                            }
                        }
                    } catch (Exception e30) {
                        pj4.f(e30);
                        return;
                    }
                    break;
                case v18.v0 /* 59 */:
                    try {
                        JSONObject jSONObject18 = new JSONObject(str2);
                        String optString11 = jSONObject18.optString("color", null);
                        if (TextUtils.isEmpty(optString11)) {
                            String optString12 = jSONObject18.optString("color_key");
                            int hashCode3 = optString12.hashCode();
                            if (hashCode3 != -1265068311) {
                                if (hashCode3 == -210781868 && optString12.equals("secondary_bg_color")) {
                                    i = j6c.U6;
                                }
                                i = -1;
                            } else {
                                if (optString12.equals("bg_color")) {
                                    i = j6c.X5;
                                }
                                i = -1;
                            }
                            if (i >= 0) {
                                this.c.u(i, j6c.u0(i, f6cVar), false);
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
                        pj4.f(e31);
                        return;
                    }
                    break;
                case v18.w0 /* 60 */:
                    N(this.L0, true);
                    break;
                case v18.x0 /* 61 */:
                    try {
                        this.c.m(Color.parseColor(new JSONObject(str2).optString("color", "#ffffff")) | (-16777216));
                        break;
                    } catch (Exception e32) {
                        pj4.f(e32);
                        return;
                    }
                case v18.y0 /* 62 */:
                    if (!k(3)) {
                        int i16 = this.Q;
                        ix0 ix0Var3 = this.a;
                        TL_bots.canSendMessage cansendmessage = new TL_bots.canSendMessage();
                        cansendmessage.bot = ep7.s1(this.Q).q1(this.b0);
                        ConnectionsManager.getInstance(this.Q).sendRequest(cansendmessage, new gi((Object) this, i16, (Object) ix0Var3, (Object) kx0Var, (byte) 2));
                        break;
                    } else {
                        try {
                            JSONObject jSONObject19 = new JSONObject();
                            jSONObject19.put("status", "cancelled");
                            u(kx0Var, "write_access_requested", jSONObject19);
                            break;
                        } catch (Exception e33) {
                            pj4.f(e33);
                            return;
                        }
                    }
                case v18.z0 /* 63 */:
                    this.c.s();
                    break;
                default:
                    pj4.b("unknown webapp event ".concat(str));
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
            pj4.b("invoice_closed " + jSONObject);
            if (z || !Objects.equals(this.f0, str)) {
                return;
            }
            this.f0 = null;
        } catch (JSONException e) {
            pj4.g(e, true);
        }
    }

    public final void E(Uri uri, String str, boolean z, boolean z2, boolean z3) {
        if (System.currentTimeMillis() - this.T <= 10000 || !z2) {
            this.T = 0L;
            boolean[] zArr = {false};
            if (l21.g(uri, false, zArr) && !zArr[0] && this.c != null) {
                setKeyboardFocusable(false);
            }
            l21.t(getContext(), uri, true, z, false, null, str, false, true, z3, false);
        }
    }

    public abstract void H(ix0 ix0Var);

    public final void J() {
        e("preserveWebView");
        this.F0 = true;
        if (this.s0) {
            v("visibility_changed", x(Boolean.FALSE, "is_visible"));
            this.w0++;
        }
        ix0 ix0Var = this.a;
        if (ix0Var != null) {
            ix0Var.f(null, null);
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

    public final void L(int i, ix0 ix0Var, Object obj, String str, boolean z) {
        this.Q = i;
        this.F0 = false;
        boolean z2 = this.s0;
        if (z2) {
            this.w0++;
            this.x0 = z;
            this.K0 = z ? i(str) : null;
        }
        V(ix0Var, obj);
        if (z2) {
            v("visibility_changed", x(Boolean.TRUE, "is_visible"));
        }
    }

    public final void M(int i, boolean z) {
        if (z || i != this.M0) {
            v("content_safe_area_changed", z("left", 0, "top", Float.valueOf(i / cm.p), "right", 0, "bottom", 0));
            this.M0 = i;
        }
    }

    public final void N(Rect rect, boolean z) {
        if (rect != null) {
            Rect rect2 = this.L0;
            if (z || !rect2.equals(rect)) {
                v("safe_area_changed", z("left", Float.valueOf(rect.left / cm.p), "top", Float.valueOf(rect.top / cm.p), "right", Float.valueOf(rect.right / cm.p), "bottom", Float.valueOf(rect.bottom / cm.p)));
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
            pj4.g(e, true);
        }
    }

    public final void P(kx0 kx0Var, lv0 lv0Var, String str) {
        if (lv0Var == null || this.b0 == null) {
            return;
        }
        boolean z = true;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("req_id");
            try {
                String optString = jSONObject.optString("key");
                if (optString == null) {
                    u(kx0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                    return;
                }
                try {
                    ArrayList h = lv0Var.h(optString);
                    if (h.isEmpty()) {
                        u(kx0Var, "secure_storage_failed", y("req_id", string, "error", "RESTORE_UNAVAILABLE"));
                        return;
                    }
                    Context context = getContext();
                    ew0 ew0Var = new ew0(this, kx0Var, string, lv0Var, optString);
                    e S = LaunchActivity.S();
                    f6c resourceProvider = S != null ? S.getResourceProvider() : null;
                    String[] strArr = new String[1];
                    boolean[] zArr = new boolean[1];
                    jz0 i = le9.i(1, resourceProvider, context, false);
                    LinearLayout k = le9.k(context, 1);
                    xf0 xf0Var = new xf0(context);
                    TLRPC.User X1 = ep7.s1(lv0Var.a).X1(Long.valueOf(lv0Var.b));
                    ld0 ld0Var = new ld0((f6c) null);
                    ld0Var.q(X1);
                    xf0Var.g(X1, ld0Var);
                    k.addView(xf0Var, zdf.t(80, 80, 49, 0, 21, 0, 13));
                    int i2 = j6c.A6;
                    TextView b = ymf.b(context, 20.0f, i2, true, null);
                    b.setText(on6.M0(2131752965, null));
                    b.setGravity(17);
                    k.addView(b, zdf.t(-1, -2, 7, 32, 0, 32, 10));
                    TextView b2 = ymf.b(context, 14.0f, i2, false, null);
                    le9.r(null, null, 2131752966, new Object[]{gl3.G(null, null, X1)}, b2);
                    b2.setGravity(17);
                    k.addView(b2, zdf.t(-1, -2, 7, 32, 0, 32, 19));
                    r3c r3cVar = new r3c(context, resourceProvider);
                    int i3 = -1;
                    ColorDrawable colorDrawable = new ColorDrawable(-1);
                    r3cVar.setBackground(new pq2(colorDrawable, j6c.V0(context, R.drawable.greydivider, j6c.u0(j6c.V6, resourceProvider))));
                    m7c.x(r3cVar, colorDrawable, j6c.U6, resourceProvider, PorterDuff.Mode.SRC_IN);
                    r3cVar.setFixedSize(12);
                    k.addView(r3cVar, zdf.t(-1, 12, 7, 0, 0, 0, 0));
                    qq5 qq5Var = new qq5(context, resourceProvider);
                    qq5Var.setText(on6.M0(2131752967, null));
                    k.addView(qq5Var, zdf.t(-1, -2, 7, 0, 0, 0, 0));
                    f71 f71Var = new f71(resourceProvider, context, true);
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (i4 < h.size()) {
                        kv0 kv0Var = (kv0) h.get(i4);
                        boolean z2 = z;
                        jv0 jv0Var = new jv0(kv0Var, i4 < h.size() + (-1) ? z2 : false, context);
                        int i5 = j6c.c6;
                        ew0 ew0Var2 = ew0Var;
                        w2a c0 = j6c.c0(j6c.u0(i5, resourceProvider), 2, i3);
                        i7c M = m7c.M(i5);
                        jv0Var.setBackground(c0);
                        m7c.j(jv0Var, c0, null, M, resourceProvider);
                        int i6 = i3;
                        jv0Var.setOnClickListener(new xg((Object) strArr, (Object) kv0Var, (Object) arrayList, (Object) f71Var, (byte) 5));
                        k.addView(jv0Var, zdf.o(i6, 56));
                        arrayList.add(jv0Var);
                        i4++;
                        ew0Var = ew0Var2;
                        i3 = i6;
                        z = z2;
                    }
                    ew0 ew0Var3 = ew0Var;
                    f71Var.i(on6.M0(2131752969, null), false, z);
                    f71Var.setEnabled(strArr[0] != null);
                    k.addView(f71Var, zdf.t(-1, 48, 7, 8, 8, 8, 4));
                    i.Q = k;
                    i.G(j6c.b5);
                    f71Var.setOnClickListener(new xg((Object) zArr, (Object) ew0Var3, (Object) strArr, (Object) i, (byte) 6));
                    i.setOnDismissListener(new cg(zArr, ew0Var3, (byte) 6));
                    i.show();
                } catch (Exception e) {
                    u(kx0Var, "secure_storage_failed", y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception unused) {
                u(kx0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    public final void R(String[] strArr, lx2 lx2Var) {
        for (String str : strArr) {
            if (getContext().checkSelfPermission(str) != 0) {
                this.c0 = new e47((Object) this, (Object) lx2Var, (Object) strArr, (byte) 28);
                Activity activity = this.d0;
                if (activity != null) {
                    activity.requestPermissions(strArr, 4000);
                    return;
                }
                return;
            }
        }
        lx2Var.accept(Boolean.TRUE);
    }

    public void S(String str, boolean z) {
        ix0 ix0Var = this.a;
        boolean z2 = ix0Var == null || !ix0Var.canGoBack();
        ix0 ix0Var2 = this.a;
        G(z2, ix0Var2 == null || !ix0Var2.canGoForward());
        ix0 ix0Var3 = this.a;
        if (ix0Var3 != null) {
            ix0Var3.b = true;
        }
        if (this.R) {
            e("setPageLoaded: already loaded");
            return;
        }
        gd0 gd0Var = this.s;
        if (!z || ix0Var3 == null || gd0Var == null) {
            if (ix0Var3 != null) {
                ix0Var3.setAlpha(1.0f);
            }
            if (gd0Var != null) {
                gd0Var.setAlpha(0.0f);
                gd0Var.setVisibility(8);
            }
        } else {
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.a, (Property<ix0, Float>) property, 1.0f), ObjectAnimator.ofFloat(gd0Var, (Property<gd0, Float>) property, 0.0f));
            animatorSet.addListener(new g0(this, (byte) 26));
            animatorSet.start();
        }
        this.b = str;
        e("setPageLoaded: isPageLoaded = true!");
        this.R = true;
        this.c.getClass();
    }

    public final void T(kx0 kx0Var, lv0 lv0Var, String str, String str2, String str3) {
        if (lv0Var == null || this.b0 == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("req_id");
            try {
                String optString = jSONObject.optString("key");
                if (optString == null) {
                    u(kx0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                    return;
                }
                try {
                    try {
                        lv0Var.n(optString, jSONObject.optString("value"));
                        u(kx0Var, str2, x(string, "req_id"));
                    } catch (RuntimeException e) {
                        u(kx0Var, str3, y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused) {
                    u(kx0Var, str3, y("req_id", string, "error", "VALUE_INVALID"));
                }
            } catch (Exception unused2) {
                u(kx0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    public final void U() {
        ix0 ix0Var = this.a;
        if (ix0Var == null || !this.s0) {
            return;
        }
        ix0Var.removeJavascriptInterface("TelegramWebviewProxy");
        if (!pkd.a("WEB_MESSAGE_LISTENER")) {
            e("Bot WebMessageListener is unsupported; native bridge disabled");
            return;
        }
        Set singleton = Collections.singleton("*");
        ix0 ix0Var2 = this.a;
        if (!ix0Var2.V) {
            mkd.a(ix0Var2, "TelegramWebviewProxyMessage", singleton, new xh0(ix0Var2, (byte) 14));
            this.a.V = true;
        }
        if (pkd.a("DOCUMENT_START_SCRIPT")) {
            ix0 ix0Var3 = this.a;
            if (ix0Var3.W == null) {
                boolean z = mkd.a;
                if (!pkd.d.b()) {
                    nhc.i("This method is not supported by the current version of the framework and the current WebView APK");
                    return;
                }
                rkd c = mkd.c(ix0Var3);
                ix0Var3.W = new kf8((ScriptHandlerBoundaryInterface) m01.a(ScriptHandlerBoundaryInterface.class, c.a.addDocumentStartJavaScript("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};", (String[]) singleton.toArray(new String[0]))), (byte) 20);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(32:0|1|(1:3)|(1:5)|6|(2:7|8)|(3:10|(1:12)(1:93)|(23:14|15|(3:17|(1:21)|22)(1:91)|23|(1:25)(1:90)|26|(1:28)|29|(2:31|(1:33))|34|(1:36)|37|38|(5:40|(1:42)(1:(1:51)(1:52))|43|(2:45|(1:47)(1:48))|49)|53|54|(1:58)|59|(1:63)|64|(5:66|(1:68)|69|(1:71)|72)(5:76|(1:78)|79|(1:81)(1:(1:84))|82)|73|74))|94|15|(0)(0)|23|(0)(0)|26|(0)|29|(0)|34|(0)|37|38|(0)|53|54|(8:56|58|59|(2:61|63)|64|(0)(0)|73|74)|85|58|59|(0)|64|(0)(0)|73|74) */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ad, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ae, code lost:
    
        pj4.g(r0, true);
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
    public final void V(ix0 ix0Var, Object obj) {
        ix0 ix0Var2;
        WebSettings settings;
        File file;
        TLRPC.User user;
        boolean z;
        String str = "";
        ix0 ix0Var3 = this.a;
        if (ix0Var3 != null) {
            ix0Var3.destroy();
            removeView(this.a);
        }
        if (ix0Var != null) {
            cm.E2(ix0Var);
        }
        try {
        } catch (Exception e) {
            pj4.g(e, true);
        }
        if (hwa.F0) {
            if (!(this.T0 != null)) {
                z = true;
                WebView.setWebContentsDebuggingEnabled(z);
                if (ix0Var != null) {
                    Context context = getContext();
                    boolean z2 = this.s0;
                    long j = 0;
                    if (z2 && (user = this.b0) != null) {
                        j = user.id;
                    }
                    ix0Var2 = new ix0(context, z2, j);
                } else {
                    ix0Var2 = ix0Var;
                }
                this.a = ix0Var2;
                if (this.s0) {
                    CookieManager cookieManager = CookieManager.getInstance();
                    cookieManager.setAcceptCookie(true);
                    cookieManager.setAcceptThirdPartyCookies(this.a, true);
                    CookieManager.getInstance().flush();
                    this.a.f = this.z0;
                } else {
                    ix0Var2.setBackgroundColor(h(j6c.X5));
                }
                if (!ep7.s1(this.Q).q4.P1.f) {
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
                    int o = hwa.o();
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
                if (ix0Var == null && this.s0) {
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
                        ix0 ix0Var4 = this.a;
                        BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy2 = new BotWebViewContainer$WebViewProxy(ix0Var4, this);
                        this.y0 = botWebViewContainer$WebViewProxy2;
                        ix0Var4.addJavascriptInterface(botWebViewContainer$WebViewProxy2, "TelegramWebviewProxy");
                    } else if (ix0Var == null) {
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
        if (ix0Var != null) {
        }
        this.a = ix0Var2;
        if (this.s0) {
        }
        if (!ep7.s1(this.Q).q4.P1.f) {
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
            if (ix0Var == null) {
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
        if (ix0Var == null) {
        }
        addView(this.a);
        if (this.s0) {
        }
        H(this.a);
        U0 = false;
    }

    public final void W(int i, ee eeVar, Runnable runnable) {
        if (eeVar == null || k(i)) {
            return;
        }
        eeVar.setOnDismissListener(new cg(this, runnable, (byte) 7));
        this.g0 = eeVar;
        eeVar.n0 = false;
        eeVar.show();
        if (this.P0 != i) {
            this.P0 = i;
            this.Q0 = 0;
            this.R0 = 0L;
        }
        this.Q0++;
    }

    public final void Y(String str) {
        g(on6.M0(2131743401, "UnknownError").concat(str != null ? ": ".concat(str) : ""));
    }

    public final void a() {
        if (this.a != null || this.h) {
            return;
        }
        try {
            setupWebView(null);
        } catch (Throwable th) {
            pj4.g(th, true);
            this.s.setVisibility(8);
            this.h = true;
            this.f.setVisibility(0);
            ix0 ix0Var = this.a;
            if (ix0Var != null) {
                removeView(ix0Var);
            }
        }
    }

    public final void b(kx0 kx0Var, lv0 lv0Var, String str, String str2, String str3) {
        if (lv0Var == null || this.b0 == null) {
            return;
        }
        try {
            String string = new JSONObject(str).getString("req_id");
            try {
                lv0Var.m(new JSONObject());
                u(kx0Var, str2, x(string, "req_id"));
            } catch (RuntimeException e) {
                u(kx0Var, str3, y("req_id", string, "error", e.getMessage()));
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    public final void c() {
        if (this.b0 == null) {
            return;
        }
        tq0 tq0Var = this.n0;
        if (tq0Var == null) {
            this.n0 = tq0.b(getContext(), this.Q, this.b0.id);
        } else {
            tq0Var.f();
        }
    }

    public final kx0 d() {
        ix0 ix0Var = this.a;
        long j = this.w0;
        boolean z = this.x0;
        String str = this.K0;
        kx0 kx0Var = new kx0();
        kx0Var.c = this;
        kx0Var.d = ix0Var;
        kx0Var.a = j;
        kx0Var.b = z;
        kx0Var.e = str;
        return kx0Var;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        e47 e47Var;
        Uri[] uriArr;
        if (i == v18.s4) {
            ix0 ix0Var = this.a;
            if (ix0Var != null) {
                ix0Var.setBackgroundColor(h(j6c.X5));
            }
            if (!this.u0) {
                int i3 = j6c.tj;
                int h = h(i3);
                this.t0 = h;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN);
                gd0 gd0Var = this.s;
                gd0Var.setColorFilter(porterDuffColorFilter);
                oyb oybVar = this.r;
                if (oybVar != null) {
                    oybVar.m = Integer.valueOf(this.t0);
                    this.r.d(1.0f, i3, this.e);
                }
                gd0Var.invalidate();
            }
            w();
            return;
        }
        if (i != v18.h5) {
            if (i == v18.i5) {
                int intValue = ((Integer) objArr[0]).intValue();
                if (intValue != 4000 || (e47Var = this.c0) == null) {
                    return;
                }
                e47Var.run();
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
                RectF rectF = cm.P;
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
            if (cm.n0) {
                return true;
            }
            if (getLayerType() == 2 && !canvas.isHardwareAccelerated()) {
                return true;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(String str) {
        pj4.b("[webviewcontainer] #" + this.S0 + " " + str);
    }

    public final void f() {
        e("destroyWebView preserving=" + this.F0);
        ix0 ix0Var = this.a;
        if (ix0Var != null) {
            if (ix0Var.getParent() != null) {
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
            ss0 ss0Var = this.o0;
            if (ss0Var != null) {
                ss0Var.f.remove(this.O0);
                this.o0 = null;
                this.N0 = null;
            }
        }
    }

    public final void g(String str) {
        new d51(this, this.e).Q(R.raw.error, 36, str).j();
    }

    public BotWebViewContainer$BotWebViewProxy getBotProxy() {
        return this.v0;
    }

    public int getMinHeight() {
        if (!(getParent() instanceof w42)) {
            return 0;
        }
        w42 w42Var = (w42) getParent();
        if (w42Var.N) {
            return (int) ((w42Var.getMeasuredHeight() - w42Var.getOffsetY()) + this.D0);
        }
        return 0;
    }

    public String getOriginHost() {
        ix0 ix0Var = this.a;
        if (ix0Var == null) {
            return null;
        }
        return i(ix0Var.getUrl());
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

    public ix0 getWebView() {
        return this.a;
    }

    public final int h(int i) {
        f6c f6cVar = this.e;
        return f6cVar != null ? f6cVar.i(i) : j6c.v0(null, i, false);
    }

    public final void j(kx0 kx0Var, lv0 lv0Var, String str, String str2, String str3) {
        Object obj;
        JSONObject jSONObject;
        if (lv0Var == null || this.b0 == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            String string = jSONObject2.getString("req_id");
            try {
                String optString = jSONObject2.optString("key");
                if (optString == null) {
                    u(kx0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                    return;
                }
                try {
                    Pair f = lv0Var.f(optString);
                    if (!lv0Var.d || (obj = f.first) != null) {
                        u(kx0Var, str2, y("req_id", string, "value", f.first));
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
                    u(kx0Var, str2, jSONObject);
                } catch (RuntimeException e) {
                    u(kx0Var, str3, y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception unused2) {
                u(kx0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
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
        if ((this.R || z2) && (z3 = this.s0) && (getParent() instanceof w42)) {
            w42 w42Var = (w42) getParent();
            byte b = 0;
            if (z) {
                this.S = w42Var.getSwipeOffsetY() == w42Var.getTopActionBarOffsetY() + (-w42Var.getOffsetY());
            }
            int max = Math.max(getMinHeight(), (int) (w42Var.getTopActionBarOffsetY() + ((w42Var.getMeasuredHeight() - w42Var.getOffsetY()) - w42Var.getSwipeOffsetY()) + this.D0));
            if (!z2 && max == this.A0 && this.B0 == z && this.C0 == this.S) {
                return;
            }
            this.A0 = max;
            this.B0 = z;
            this.C0 = this.S;
            String str = "{height:" + (max / cm.p) + ",is_state_stable:" + z + ",is_expanded:" + this.S + "}";
            if (!z3 || o()) {
                v18.f(this.Q).d(new gw0(this, ny6.m("window.Telegram.WebView.receiveEvent('viewport_changed', ", str, ");"), b));
            } else {
                e("notifyEvent viewport_changed dropped for untrusted document");
            }
        }
    }

    public final boolean m(kx0 kx0Var) {
        boolean z;
        if (kx0Var == null) {
            return false;
        }
        String str = (String) kx0Var.e;
        if (((nx0) kx0Var.c) != this || ((ix0) kx0Var.d) != this.a || kx0Var.a != this.w0 || (z = kx0Var.b) != this.x0) {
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
        v18.e().b(this, v18.s4);
        v18.e().b(this, v18.h5);
        v18.e().b(this, v18.i5);
        setTag(R.id.bulletin_delegate_tag, new iz(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e("detached");
        v18.e().n(this, v18.s4);
        v18.e().n(this, v18.h5);
        v18.e().n(this, v18.i5);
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
        TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
        TLRPC.UserFull Y1 = ep7.s1(i).Y1(j);
        String p = muc.p(X1);
        gd0 gd0Var = this.s;
        if (p != null && p.equals("DurgerKingBot")) {
            gd0Var.setVisibility(0);
            gd0Var.setAlpha(1.0f);
            gd0Var.p(null, null, pyb.g(R.raw.durgerking_placeholder, Integer.valueOf(h(j6c.U6))));
            setupFlickerParams(false);
            return;
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = l47.d0(i).b.bots;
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
                tL_attachMenuBotIcon = l47.l0(tL_attachMenuBot);
            } else {
                z = false;
            }
            if (tL_attachMenuBotIcon != null) {
                gd0Var.setVisibility(0);
                gd0Var.setAlpha(1.0f);
                gd0Var.m(qy5.b(tL_attachMenuBotIcon.icon), null, null, tL_attachMenuBot);
                setupFlickerParams(z);
                return;
            }
            return;
        }
        f6c f6cVar = this.e;
        if (Y1 != null && (botInfo = Y1.bot_info) != null && (botappsettings = botInfo.app_settings) != null && botappsettings.placeholder_svg_path != null) {
            gd0Var.setVisibility(0);
            gd0Var.setAlpha(1.0f);
            oyb i4 = pyb.i(512, 512, Y1.bot_info.app_settings.placeholder_svg_path);
            this.r = i4;
            if (i4 != null) {
                i4.m = Integer.valueOf(this.t0);
                this.r.d(1.0f, j6c.tj, f6cVar);
            }
            gd0Var.p(null, null, this.r);
            setupFlickerParams(true);
            return;
        }
        Path path = new Path();
        RectF rectF = cm.P;
        rectF.set(106.66499f, 106.66499f, 240.355f, 240.355f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 106.66499f, 405.335f, 240.355f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(106.66499f, 271.645f, 240.355f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 271.645f, 405.335f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        gd0Var.setVisibility(0);
        gd0Var.setAlpha(1.0f);
        oyb i5 = pyb.i(512, 512, path);
        this.r = i5;
        if (i5 != null) {
            i5.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, j6c.tj, f6cVar);
        }
        gd0Var.p(null, null, this.r);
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
        v18.f(i).d(new gw0(this, str, (byte) 1));
    }

    public final void s(kx0 kx0Var) {
        if (this.b0 != null) {
            c();
            tq0 tq0Var = this.n0;
            if (tq0Var == null) {
                return;
            }
            try {
                u(kx0Var, "biometry_info_received", tq0Var.e());
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public void setBotUser(TLRPC.User user) {
        this.b0 = user;
    }

    public void setDelegate(qw0 qw0Var) {
        this.c = qw0Var;
    }

    public void setFlickerViewColor(int i) {
        int a = cm.B(i) > 0.7f ? j6c.a(0.0f, -0.15f, i) : j6c.a(0.025f, 0.15f, i);
        if (this.t0 == a) {
            return;
        }
        this.t0 = a;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(a, PorterDuff.Mode.SRC_IN);
        gd0 gd0Var = this.s;
        gd0Var.setColorFilter(porterDuffColorFilter);
        oyb oybVar = this.r;
        if (oybVar != null) {
            oybVar.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, j6c.tj, this.e);
        }
        this.u0 = true;
        gd0Var.invalidate();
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
        ix0 ix0Var = this.a;
        if (ix0Var != null) {
            ix0Var.setCloseListener(runnable);
        }
    }

    public void setOnVerifiedAge(vvc vvcVar) {
        this.T0 = vvcVar;
    }

    public void setOpener(ix0 ix0Var) {
        ix0 ix0Var2;
        this.z0 = ix0Var;
        if (this.s0 || (ix0Var2 = this.a) == null) {
            return;
        }
        ix0Var2.f = ix0Var;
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

    public void setWasOpenedByBot(tkd tkdVar) {
        this.J0 = tkdVar;
    }

    public void setWasOpenedByLinkIntent(boolean z) {
        this.I0 = z;
    }

    public void setWebViewProgressListener(lx2 lx2Var) {
        this.x = lx2Var;
    }

    public void setWebViewScrollListener(mx0 mx0Var) {
        this.d = mx0Var;
        ix0 ix0Var = this.a;
        if (ix0Var != null) {
            ix0Var.f(this, mx0Var);
        }
    }

    public final void u(kx0 kx0Var, String str, JSONObject jSONObject) {
        if (m(kx0Var)) {
            v(str, jSONObject);
            return;
        }
        e("notifyEvent " + str + " dropped after document change");
    }

    @Override // c6c
    public final void updateColors() {
        gd0 gd0Var;
        int h;
        try {
            if (this.a != null && (h = h(j6c.X5)) != this.G0) {
                this.G0 = h;
                this.a.setBackgroundColor(h);
            }
            if (this.u0 || (gd0Var = this.s) == null) {
                return;
            }
            int i = this.t0;
            int i2 = j6c.tj;
            if (i != h(i2)) {
                int h2 = h(i2);
                this.t0 = h2;
                gd0Var.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                oyb oybVar = this.r;
                if (oybVar != null) {
                    oybVar.m = Integer.valueOf(this.t0);
                }
                gd0Var.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void v(String str, JSONObject jSONObject) {
        if (this.s0 && !o()) {
            e("notifyEvent " + str + " dropped for untrusted document");
            return;
        }
        e("notifyEvent " + str);
        v18.f(this.Q).d(new gw0(this, "window.Telegram.WebView.receiveEvent('" + str + "', " + jSONObject + ");", (byte) 0));
    }

    public final void w() {
        JSONObject jSONObject;
        JSONObject u;
        try {
            u = ty0.u(this.e, true);
        } catch (Exception e) {
            pj4.g(e, true);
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

    public void I(ix0 ix0Var) {
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setKeyboardFocusable(boolean z) {
    }

    public void B(boolean z, String str) {
    }

    public void G(boolean z, boolean z2) {
    }
}
