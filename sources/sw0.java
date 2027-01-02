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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class sw0 extends FrameLayout implements fq7, xue {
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
    public g8g J0;
    public String K;
    public String K0;
    public int L;
    public final Rect L0;
    public int M;
    public int M0;
    public String N;
    public qw0 N0;
    public String O;
    public final dv0 O0;
    public String P;
    public int P0;
    public int Q;
    public int Q0;
    public boolean R;
    public long R0;
    public boolean S;
    public final int S0;
    public long T;
    public ujf T0;
    public long U;
    public boolean V;
    public boolean W;
    public ow0 a;
    public boolean a0;
    public String b;
    public w8d b0;
    public wv0 c;
    public ar6 c0;
    public rw0 d;
    public Activity d0;
    public final ave e;
    public boolean e0;
    public final TextView f;
    public String f0;
    public bf g0;
    public boolean h;
    public int h0;
    public long i0;
    public long j0;
    public db1 k0;
    public boolean l0;
    public String m0;
    public final af1 n;
    public fq0 n0;
    public ds0 o0;
    public xq0 p0;
    public ru0 q0;
    public aeb r;
    public ru0 r0;
    public final id0 s;
    public final boolean s0;
    public int t0;
    public boolean u0;
    public BotWebViewContainer$BotWebViewProxy v0;
    public boolean w;
    public long w0;
    public dt2 x;
    public boolean x0;
    public ValueCallback y;
    public BotWebViewContainer$WebViewProxy y0;
    public ow0 z0;

    public sw0(int i, ave aveVar, Context context, boolean z) {
        super(context);
        af1 af1Var = new af1();
        this.n = af1Var;
        int i2 = eve.xi;
        this.H = h(i2);
        int i3 = eve.Bi;
        this.I = h(i3);
        this.J = "";
        this.L = h(i2);
        this.M = h(i3);
        this.N = "";
        this.O = "";
        this.Q = yhf.w0;
        this.E0 = -1;
        this.L0 = new Rect(0, 0, 0, 0);
        this.M0 = 0;
        this.O0 = new dv0(this, (byte) 2);
        this.P0 = -1;
        this.Q0 = 0;
        int i4 = V0;
        V0 = i4 + 1;
        this.S0 = i4;
        this.s0 = z;
        this.e = aveVar;
        e("created new webview container");
        if (context instanceof Activity) {
            this.d0 = (Activity) context;
        }
        af1Var.k = false;
        af1Var.b(i, jq7.i2);
        id0 id0Var = new id0(this, context);
        this.s = id0Var;
        int h = h(eve.tj);
        this.t0 = h;
        id0Var.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
        id0Var.getImageReceiver().V0 = true;
        addView(id0Var, f2i.e(-1, -2, 48));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setText(md6.M0(2131752856, null));
        fwe.X(textView, eve.s6, aveVar);
        textView.setTextSize(1, 15.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        int M = pm.M(16.0f);
        textView.setPadding(M, M, M, M);
        addView(textView, f2i.e(-1, -2, 17));
        setFocusable(false);
    }

    public static WebResourceResponse K(String str, String str2, Map map) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(i4h.x(Uri.parse(str2), "https", null, Q(pm.L0(str2, false)), null)).openConnection();
            httpURLConnection.setRequestMethod(str);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            httpURLConnection.connect();
            return new WebResourceResponse(httpURLConnection.getContentType().split(";", 2)[0], httpURLConnection.getContentEncoding(), httpURLConnection.getInputStream());
        } catch (Exception e) {
            xc4.g(e, true);
            return null;
        }
    }

    public static String Q(String str) {
        try {
            str = IDN.toASCII(str, 1);
        } catch (Exception e) {
            xc4.g(e, true);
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
        sb.append((String) rd7.w1(yhf.w0).r4.L2.g);
        return sb.toString();
    }

    public static String X(String str) {
        if (str == null) {
            return str;
        }
        if (!n(Uri.parse(str))) {
            return str;
        }
        String L0 = pm.L0(str, false);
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
        return i4h.x(Uri.parse(str), "https", null, Q, null);
    }

    public static String i(String str) {
        if (str != null && !str.isEmpty()) {
            Uri parse = Uri.parse(str);
            String scheme = parse.getScheme();
            String host = parse.getHost();
            int port = parse.getPort();
            if (scheme != null && host != null) {
                StringBuilder p = qm8.p(scheme, "://", host);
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
        String L0 = pm.L0(str, false);
        if (L0 == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder(".");
        sb.append((String) rd7.w1(yhf.w0).r4.L2.g);
        return (!L0.endsWith(sb.toString()) || (str2 = (String) W0.get(L0)) == null) ? str : i4h.x(Uri.parse(str), "tonsite", null, str2, null);
    }

    private void setupFlickerParams(boolean z) {
        this.w = z;
        id0 id0Var = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) id0Var.getLayoutParams();
        layoutParams.gravity = z ? 17 : 48;
        if (z) {
            int M = pm.M(100.0f);
            layoutParams.height = M;
            layoutParams.width = M;
        } else {
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        id0Var.requestLayout();
    }

    private void setupWebView(ow0 ow0Var) {
        V(ow0Var, null);
    }

    public static void t(int i, ow0 ow0Var, qw0 qw0Var, String str, JSONObject jSONObject) {
        if (ow0Var == null) {
            return;
        }
        jq7.f(i).d(new v97(ow0Var, qw0Var, str, jSONObject, (byte) 15));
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
    /* JADX WARN: Removed duplicated region for block: B:243:0x0904  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0915  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0c71  */
    /* JADX WARN: Removed duplicated region for block: B:458:? A[ADDED_TO_REGION, REMOVE, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0d42  */
    /* JADX WARN: Removed duplicated region for block: B:716:0x1109  */
    /* JADX WARN: Removed duplicated region for block: B:718:0x1115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy, final qw0 qw0Var, String str, String str2) {
        char c;
        int i;
        db1 db1Var;
        final sw0 sw0Var;
        final qw0 qw0Var2;
        TextView textView;
        TextView textView2;
        TextView textView3;
        long j;
        int i2;
        w8d w8dVar;
        JSONObject c2;
        long j2;
        ru0 ru0Var;
        ru0 ru0Var2;
        ru0 ru0Var3;
        String str3;
        boolean z;
        boolean z2;
        boolean z3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        JSONObject c3;
        String str9;
        boolean z4;
        LaunchActivity launchActivity;
        ru0 ru0Var4;
        ru0 ru0Var5;
        boolean z5;
        boolean z6;
        String F;
        final byte b;
        long j3;
        String str10;
        boolean z7;
        if (this.s0) {
            if (this.a == null || this.c == null) {
                e("onEventReceived " + str + ": no webview or delegate!");
                return;
            }
            if (!m(qw0Var)) {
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
            char c4 = c;
            dv0 dv0Var = this.O0;
            long j4 = 1000;
            ave aveVar = this.e;
            xy0 xy0Var = null;
            String str11 = null;
            String str12 = null;
            CharSequence charSequence = null;
            r14 = null;
            r14 = null;
            r14 = null;
            r14 = null;
            r14 = null;
            r14 = null;
            r14 = null;
            r14 = null;
            r14 = null;
            r14 = null;
            r14 = null;
            r14 = null;
            r14 = null;
            yx0 yx0Var = null;
            switch (c4) {
                case 0:
                    if (this.b0 != null) {
                        try {
                            JSONObject c5 = y8i.c(str2);
                            String string = c5.getString("req_id");
                            String string2 = c5.getString("method");
                            String obj = c5.get("params").toString();
                            int i3 = this.Q;
                            ow0 ow0Var = this.a;
                            u1e u1eVar = new u1e();
                            u1eVar.bot = rd7.w1(i3).s1(this.b0.id);
                            u1eVar.custom_method = string2;
                            vpb vpbVar = new vpb();
                            u1eVar.params = vpbVar;
                            vpbVar.data = obj;
                            ConnectionsManager.getInstance(i3).sendRequest(u1eVar, new gv0((KeyEvent.Callback) this, (Object) string, i3, (Object) ow0Var, (Object) qw0Var, (byte) 0));
                            break;
                        } catch (Exception e) {
                            xc4.f(e);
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
                    if (this.l0 && (db1Var = this.k0) != null) {
                        db1Var.dismiss();
                        break;
                    }
                    break;
                case 2:
                    s(qw0Var);
                    break;
                case 3:
                    try {
                        JSONObject c6 = y8i.c(str2);
                        Uri parse = Uri.parse(c6.optString("url"));
                        String optString = c6.optString("try_browser");
                        if (rd7.w1(this.Q).P3 != null && rd7.w1(this.Q).P3.contains(parse.getScheme())) {
                            E(parse, optString, c6.optBoolean("try_instant_view"), true, false);
                            break;
                        }
                    } catch (Exception e2) {
                        xc4.f(e2);
                        return;
                    }
                    break;
                case 4:
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        if (this.p0 == null) {
                            this.p0 = xq0.c(getContext(), this.Q, this.b0.id);
                        }
                        try {
                            JSONObject c7 = y8i.c(str2);
                            String string3 = c7.getString("url");
                            String string4 = c7.getString("file_name");
                            if (this.p0.d(string3) != null) {
                                this.p0.b(string3, string4);
                                u(qw0Var, "file_download_requested", x("downloading", "status"));
                                break;
                            } else {
                                h1e h1eVar = new h1e();
                                h1eVar.bot = rd7.w1(this.Q).u1(this.b0);
                                h1eVar.file_name = string4;
                                h1eVar.url = string3;
                                ConnectionsManager.getInstance(this.Q).sendRequest(h1eVar, new cv0((Object) this, (Object) qw0Var, (Object) string3, (Object) string4, (byte) 0));
                                break;
                            }
                        } catch (Exception e3) {
                            xc4.f(e3);
                            u(qw0Var, "file_download_requested", x("cancelled", "status"));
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
                                JSONObject c8 = y8i.c(str2);
                                String optString2 = c8.optString("title", null);
                                String string5 = c8.getString("message");
                                JSONArray jSONArray = c8.getJSONArray("buttons");
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
                                alertDialog$Builder.k(optString2);
                                alertDialog$Builder.f(string5);
                                ArrayList arrayList = new ArrayList();
                                for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                                    arrayList.add(new pw0(jSONArray.getJSONObject(i5)));
                                }
                                if (arrayList.size() <= 3) {
                                    final AtomicBoolean atomicBoolean = new AtomicBoolean();
                                    if (arrayList.size() >= 1) {
                                        final pw0 pw0Var = (pw0) arrayList.get(0);
                                        final byte b2 = 0;
                                        alertDialog$Builder.j(pw0Var.b, new te(this) { // from class: zu0
                                            public final /* synthetic */ sw0 b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // te
                                            public final void r(bf bfVar, int i6) {
                                                byte b3 = b2;
                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                pw0 pw0Var2 = pw0Var;
                                                qw0 qw0Var3 = qw0Var;
                                                sw0 sw0Var2 = this.b;
                                                switch (b3) {
                                                    case 0:
                                                        bfVar.dismiss();
                                                        try {
                                                            sw0Var2.T = System.currentTimeMillis();
                                                            sw0Var2.u(qw0Var3, "popup_closed", new JSONObject().put("button_id", pw0Var2.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e4) {
                                                            xc4.g(e4, true);
                                                            return;
                                                        }
                                                    case 1:
                                                        bfVar.dismiss();
                                                        try {
                                                            sw0Var2.T = System.currentTimeMillis();
                                                            sw0Var2.u(qw0Var3, "popup_closed", new JSONObject().put("button_id", pw0Var2.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e5) {
                                                            xc4.g(e5, true);
                                                            return;
                                                        }
                                                    default:
                                                        bfVar.dismiss();
                                                        try {
                                                            sw0Var2.T = System.currentTimeMillis();
                                                            sw0Var2.u(qw0Var3, "popup_closed", new JSONObject().put("button_id", pw0Var2.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e6) {
                                                            xc4.g(e6, true);
                                                        }
                                                }
                                            }
                                        });
                                    }
                                    if (arrayList.size() >= 2) {
                                        final pw0 pw0Var2 = (pw0) arrayList.get(1);
                                        final byte b3 = 1;
                                        alertDialog$Builder.g(pw0Var2.b, new te(this) { // from class: zu0
                                            public final /* synthetic */ sw0 b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // te
                                            public final void r(bf bfVar, int i6) {
                                                byte b32 = b3;
                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                pw0 pw0Var22 = pw0Var2;
                                                qw0 qw0Var3 = qw0Var;
                                                sw0 sw0Var2 = this.b;
                                                switch (b32) {
                                                    case 0:
                                                        bfVar.dismiss();
                                                        try {
                                                            sw0Var2.T = System.currentTimeMillis();
                                                            sw0Var2.u(qw0Var3, "popup_closed", new JSONObject().put("button_id", pw0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e4) {
                                                            xc4.g(e4, true);
                                                            return;
                                                        }
                                                    case 1:
                                                        bfVar.dismiss();
                                                        try {
                                                            sw0Var2.T = System.currentTimeMillis();
                                                            sw0Var2.u(qw0Var3, "popup_closed", new JSONObject().put("button_id", pw0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e5) {
                                                            xc4.g(e5, true);
                                                            return;
                                                        }
                                                    default:
                                                        bfVar.dismiss();
                                                        try {
                                                            sw0Var2.T = System.currentTimeMillis();
                                                            sw0Var2.u(qw0Var3, "popup_closed", new JSONObject().put("button_id", pw0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e6) {
                                                            xc4.g(e6, true);
                                                        }
                                                }
                                            }
                                        });
                                    }
                                    if (arrayList.size() == 3) {
                                        final pw0 pw0Var3 = (pw0) arrayList.get(2);
                                        final byte b4 = 2;
                                        sw0Var = this;
                                        qw0Var2 = qw0Var;
                                        alertDialog$Builder.h(pw0Var3.b, new te(sw0Var) { // from class: zu0
                                            public final /* synthetic */ sw0 b;

                                            {
                                                this.b = sw0Var;
                                            }

                                            @Override // te
                                            public final void r(bf bfVar, int i6) {
                                                byte b32 = b4;
                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                pw0 pw0Var22 = pw0Var3;
                                                qw0 qw0Var3 = qw0Var2;
                                                sw0 sw0Var2 = this.b;
                                                switch (b32) {
                                                    case 0:
                                                        bfVar.dismiss();
                                                        try {
                                                            sw0Var2.T = System.currentTimeMillis();
                                                            sw0Var2.u(qw0Var3, "popup_closed", new JSONObject().put("button_id", pw0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e4) {
                                                            xc4.g(e4, true);
                                                            return;
                                                        }
                                                    case 1:
                                                        bfVar.dismiss();
                                                        try {
                                                            sw0Var2.T = System.currentTimeMillis();
                                                            sw0Var2.u(qw0Var3, "popup_closed", new JSONObject().put("button_id", pw0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e5) {
                                                            xc4.g(e5, true);
                                                            return;
                                                        }
                                                    default:
                                                        bfVar.dismiss();
                                                        try {
                                                            sw0Var2.T = System.currentTimeMillis();
                                                            sw0Var2.u(qw0Var3, "popup_closed", new JSONObject().put("button_id", pw0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e6) {
                                                            xc4.g(e6, true);
                                                        }
                                                }
                                            }
                                        });
                                    } else {
                                        sw0Var = this;
                                        qw0Var2 = qw0Var;
                                    }
                                    alertDialog$Builder.i(new yg(sw0Var, atomicBoolean, qw0Var2, (byte) 4));
                                    sw0Var.g0 = alertDialog$Builder.o();
                                    if (arrayList.size() >= 1) {
                                        pw0 pw0Var4 = (pw0) arrayList.get(0);
                                        if (pw0Var4.c >= 0 && (textView3 = (TextView) sw0Var.g0.d(-1)) != null) {
                                            textView3.setTextColor(sw0Var.h(pw0Var4.c));
                                        }
                                    }
                                    if (arrayList.size() >= 2) {
                                        pw0 pw0Var5 = (pw0) arrayList.get(1);
                                        if (pw0Var5.c >= 0 && (textView2 = (TextView) sw0Var.g0.d(-2)) != null) {
                                            textView2.setTextColor(sw0Var.h(pw0Var5.c));
                                        }
                                    }
                                    if (arrayList.size() == 3) {
                                        pw0 pw0Var6 = (pw0) arrayList.get(2);
                                        if (pw0Var6.c >= 0 && (textView = (TextView) sw0Var.g0.d(-3)) != null) {
                                            textView.setTextColor(sw0Var.h(pw0Var6.c));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    } catch (JSONException e4) {
                        xc4.f(e4);
                        return;
                    }
                    break;
                case 6:
                    try {
                        String optString3 = y8i.c(str2).optString("slug");
                        if (this.f0 != null) {
                            D(optString3, "cancelled", true);
                            break;
                        } else {
                            this.f0 = optString3;
                            whe wheVar = new whe();
                            t0c t0cVar = new t0c();
                            t0cVar.slug = optString3;
                            wheVar.invoice = t0cVar;
                            ConnectionsManager.getInstance(this.Q).sendRequest(wheVar, new to0((Object) this, (Object) optString3, (Object) t0cVar, (byte) 7));
                            break;
                        }
                    } catch (JSONException e5) {
                        xc4.f(e5);
                        return;
                    }
                case 7:
                    long j5 = 0;
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        try {
                            c2 = y8i.c(str2);
                            j = Long.parseLong(c2.getString("custom_emoji_id"));
                        } catch (Exception unused) {
                        }
                        try {
                            i2 = c2.getInt("duration");
                        } catch (Exception unused2) {
                            j5 = j;
                            j = j5;
                            i2 = 0;
                            w8dVar = this.b0;
                            if (w8dVar != null) {
                            }
                        }
                        w8dVar = this.b0;
                        if (w8dVar != null) {
                            u(qw0Var, "emoji_status_failed", x("UNKNOWN_ERROR", "error"));
                            break;
                        } else {
                            tai.f(this.Q, w8dVar, j, i2, new av0(this, qw0Var, (byte) 4));
                            break;
                        }
                    }
                    break;
                case '\b':
                    try {
                        JSONObject c9 = y8i.c(str2);
                        boolean optBoolean = c9.optBoolean("is_active", false);
                        String trim = c9.optString("text", this.N).trim();
                        boolean z8 = c9.optBoolean("is_visible", false) && !TextUtils.isEmpty(trim);
                        int parseColor = c9.has("color") ? Color.parseColor(c9.optString("color")) : this.L;
                        int parseColor2 = c9.has("text_color") ? Color.parseColor(c9.optString("text_color")) : this.M;
                        boolean z9 = c9.optBoolean("is_progress_visible", false) && z8;
                        boolean z10 = c9.optBoolean("has_shine_effect", false) && z8;
                        String optString4 = c9.has("position") ? c9.optString("position") : this.O;
                        if (optString4 == null) {
                            optString4 = "left";
                        }
                        try {
                            j2 = Long.parseLong(c9.getString("icon_custom_emoji_id"));
                        } catch (Throwable unused3) {
                            j2 = 0;
                        }
                        this.L = parseColor;
                        this.M = parseColor2;
                        this.N = trim;
                        this.O = optString4;
                        this.P = str2;
                        this.c.Y(z8, optBoolean, trim, j2, parseColor, parseColor2, z9, z10, optString4);
                        break;
                    } catch (Exception e6) {
                        xc4.f(e6);
                        return;
                    }
                    break;
                case '\t':
                    try {
                        this.c.W(y8i.c(str2).optBoolean("need_confirmation"));
                        break;
                    } catch (JSONException e7) {
                        xc4.f(e7);
                        return;
                    }
                case '\n':
                    try {
                        if (!this.l0 && this.d0 != null) {
                            this.m0 = y8i.c(str2).optString("text");
                            this.l0 = true;
                            if (this.d0.checkSelfPermission("android.permission.CAMERA") != 0) {
                                jq7.e().a(new qv0(this, qw0Var, (byte) 0), jq7.m5);
                                this.d0.requestPermissions(new String[]{"android.permission.CAMERA"}, 5000);
                                break;
                            } else {
                                Activity activity = this.d0;
                                if (activity != null) {
                                    this.k0 = hb1.r0(activity, 3, new mm9((Object) this, (byte) 13));
                                    break;
                                }
                            }
                        }
                    } catch (JSONException e8) {
                        xc4.f(e8);
                        return;
                    }
                    break;
                case 11:
                    if (!k(4)) {
                        final int i6 = this.Q;
                        final ow0 ow0Var2 = this.a;
                        final String[] strArr = {"cancelled"};
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getContext(), aveVar);
                        alertDialog$Builder2.k(md6.L0(2131744943));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        String r = hif.r(this.b0);
                        if (TextUtils.isEmpty(r)) {
                            spannableStringBuilder.append((CharSequence) pm.X2(md6.L0(2131754022)));
                        } else {
                            spannableStringBuilder.append((CharSequence) pm.X2(md6.Z(2131754019, r)));
                        }
                        boolean z11 = rd7.w1(this.Q).C0.indexOfKey(this.b0.id) >= 0;
                        if (z11) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.append((CharSequence) md6.L0(2131754021));
                        }
                        alertDialog$Builder2.f(spannableStringBuilder);
                        final boolean z12 = z11;
                        alertDialog$Builder2.j(md6.L0(2131744984), new te() { // from class: hv0
                            @Override // te
                            public final void r(bf bfVar, int i7) {
                                strArr[0] = null;
                                bfVar.dismiss();
                                sw0 sw0Var2 = sw0.this;
                                int i8 = sw0Var2.Q;
                                boolean z13 = z12;
                                int i9 = i6;
                                ow0 ow0Var3 = ow0Var2;
                                qw0 qw0Var3 = qw0Var;
                                if (z13) {
                                    rd7.w1(i8).y5(new er6((Object) sw0Var2, i9, (Object) ow0Var3, (Object) qw0Var3, (byte) 8), sw0Var2.b0.id);
                                    return;
                                }
                                u6a.B(i8).q0(s6a.e(yhf.h(sw0Var2.Q).f(), sw0Var2.b0.id, null, null, null, null, true, 0, 0));
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("status", "sent");
                                    sw0.t(i9, ow0Var3, qw0Var3, "phone_requested", jSONObject);
                                } catch (Exception e9) {
                                    xc4.g(e9, true);
                                }
                            }
                        });
                        alertDialog$Builder2.g(md6.L0(2131752532), new gn0((byte) 8));
                        W(4, alertDialog$Builder2.a, new iv0(strArr, i6, ow0Var2, qw0Var, (byte) 0));
                        break;
                    } else {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("status", "cancelled");
                            u(qw0Var, "phone_requested", jSONObject);
                            break;
                        } catch (Exception e9) {
                            xc4.f(e9);
                            return;
                        }
                    }
                case '\f':
                    w();
                    break;
                case '\r':
                    if (this.b0 != null) {
                        ru0 ru0Var6 = this.r0;
                        if (ru0Var6 == null) {
                            getContext();
                            int i7 = this.Q;
                            ru0 ru0Var7 = new ru0(i7, yhf.h(i7).e(), this.b0.id, true);
                            this.r0 = ru0Var7;
                            ru0Var = ru0Var7;
                        } else {
                            ru0Var = ru0Var6;
                        }
                        j(qw0Var, ru0Var, str2, "secure_storage_key_received", "secure_storage_failed");
                        break;
                    }
                    break;
                case 14:
                    if (this.o0 == null) {
                        ds0 d = ds0.d(getContext(), this.Q, this.b0.id);
                        this.o0 = d;
                        d.f.add(dv0Var);
                    }
                    this.N0 = qw0Var;
                    dv0Var.run();
                    break;
                case 15:
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        this.T = 0L;
                        e T = LaunchActivity.T();
                        if (T != null && T.getParentLayout() != null) {
                            hm5 parentLayout = T.getParentLayout();
                            T.presentFragment(ProfileActivity.m3(this.b0.id));
                            pm.k3(parentLayout, "botPermissionBiometry");
                            wv0 wv0Var = this.c;
                            if (wv0Var != null) {
                                wv0Var.h();
                                break;
                            }
                        }
                    }
                    break;
                case 16:
                    l(!((getParent() instanceof y12) && ((y12) getParent()).c), true);
                    break;
                case 17:
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        tai.a(this.Q, this.b0.id, new av0(this, qw0Var, (byte) 0));
                        break;
                    }
                    break;
                case 18:
                    ct0 n1 = this.c.n1();
                    if (n1 == null || !n1.h()) {
                        u(qw0Var, "device_orientation_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(qw0Var, "device_orientation_stopped", null);
                        break;
                    }
                case 19:
                    if (this.b0 != null) {
                        ru0 ru0Var8 = this.q0;
                        if (ru0Var8 == null) {
                            getContext();
                            int i8 = this.Q;
                            ru0 ru0Var9 = new ru0(i8, yhf.h(i8).e(), this.b0.id, false);
                            this.q0 = ru0Var9;
                            ru0Var2 = ru0Var9;
                        } else {
                            ru0Var2 = ru0Var8;
                        }
                        T(qw0Var, ru0Var2, str2, "device_storage_key_saved", "device_storage_failed");
                        break;
                    }
                    break;
                case 20:
                    if (this.b0 != null) {
                        ru0 ru0Var10 = this.q0;
                        if (ru0Var10 == null) {
                            getContext();
                            int i9 = this.Q;
                            ru0 ru0Var11 = new ru0(i9, yhf.h(i9).e(), this.b0.id, false);
                            this.q0 = ru0Var11;
                            ru0Var3 = ru0Var11;
                        } else {
                            ru0Var3 = ru0Var10;
                        }
                        j(qw0Var, ru0Var3, str2, "device_storage_key_received", "device_storage_failed");
                        break;
                    }
                    break;
                case 21:
                    try {
                        str3 = y8i.c(str2).getString("reason");
                    } catch (Exception unused4) {
                        str3 = null;
                    }
                    c();
                    fq0 fq0Var = this.n0;
                    if (fq0Var != null) {
                        if (fq0Var.e) {
                            fq0Var.h(str3, true, null, new bq0(fq0Var, new av0(this, qw0Var, (byte) 3), (byte) 0));
                            break;
                        } else {
                            try {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("status", "failed");
                                u(qw0Var, "biometry_auth_requested", jSONObject2);
                                break;
                            } catch (Exception e10) {
                                xc4.f(e10);
                                return;
                            }
                        }
                    }
                    break;
                case 22:
                    try {
                        z = y8i.c(str2).getBoolean("locked");
                    } catch (Exception unused5) {
                        z = false;
                    }
                    wv0 wv0Var2 = this.c;
                    if (wv0Var2 != null) {
                        wv0Var2.t0(z);
                        break;
                    }
                    break;
                case 23:
                    try {
                        JSONArray b5 = y8i.b(str2);
                        z2 = b5.optBoolean(0, true);
                        try {
                            z3 = b5.optBoolean(1, true);
                        } catch (Exception unused6) {
                            z3 = true;
                            e("allowScroll " + z2 + " " + z3);
                            if (!(getParent() instanceof y12)) {
                                return;
                            }
                        }
                    } catch (Exception unused7) {
                        z2 = true;
                    }
                    e("allowScroll " + z2 + " " + z3);
                    if (!(getParent() instanceof y12)) {
                        ((y12) getParent()).a(z2, z3);
                        break;
                    }
                case 24:
                    try {
                        JSONObject c10 = y8i.c(str2);
                        String optString5 = c10.optString("path_full");
                        boolean optBoolean2 = c10.optBoolean("force_request", false);
                        if (optString5.startsWith("/")) {
                            optString5 = optString5.substring(1);
                        }
                        E(Uri.parse("https://t.me/".concat(optString5)), null, false, true, optBoolean2);
                        break;
                    } catch (JSONException e11) {
                        xc4.f(e11);
                        return;
                    }
                case 25:
                    if (this.b0 != null) {
                        ru0 ru0Var12 = this.r0;
                        if (ru0Var12 == null) {
                            getContext();
                            int i10 = this.Q;
                            ru0 ru0Var13 = new ru0(i10, yhf.h(i10).e(), this.b0.id, true);
                            this.r0 = ru0Var13;
                            ru0Var12 = ru0Var13;
                        }
                        P(qw0Var, ru0Var12, str2);
                        break;
                    }
                    break;
                case 26:
                    if (System.currentTimeMillis() - this.T <= 10000 && System.currentTimeMillis() - this.U >= 2000) {
                        this.T = 0L;
                        this.U = System.currentTimeMillis();
                        try {
                            c3 = y8i.c(str2);
                            str4 = c3.optString("media_url");
                        } catch (Exception e12) {
                            e = e12;
                            str4 = null;
                            str5 = null;
                        }
                        try {
                            str5 = c3.optString("text");
                            try {
                                JSONObject optJSONObject = c3.optJSONObject("widget_link");
                                if (optJSONObject != null) {
                                    str6 = optJSONObject.optString("url");
                                    try {
                                        str9 = optJSONObject.optString("name");
                                    } catch (Exception e13) {
                                        e = e13;
                                        xc4.f(e);
                                        str7 = null;
                                        str8 = str4;
                                        if (str8 != null) {
                                        }
                                    }
                                } else {
                                    str9 = null;
                                    str6 = null;
                                }
                                str7 = str9;
                            } catch (Exception e14) {
                                e = e14;
                                str6 = null;
                            }
                        } catch (Exception e15) {
                            e = e15;
                            str5 = null;
                            str6 = str5;
                            xc4.f(e);
                            str7 = null;
                            str8 = str4;
                            if (str8 != null) {
                                return;
                            }
                        }
                        str8 = str4;
                        if (str8 != null) {
                            if (rd7.w1(this.Q).p5()) {
                                bf bfVar = new bf(this.d0);
                                new HttpGetFileTask(new jv0(this, bfVar, str5, str6, str7, (byte) 1), null).execute(str8);
                                bfVar.r(250L);
                                break;
                            } else {
                                new gn8((e) new sv0(this), 14, true).show();
                                break;
                            }
                        }
                    }
                    break;
                case 27:
                    if (this.b0 != null) {
                        if (this.o0 == null) {
                            ds0 d2 = ds0.d(getContext(), this.Q, this.b0.id);
                            this.o0 = d2;
                            d2.f.add(dv0Var);
                        }
                        this.N0 = qw0Var;
                        boolean f = this.o0.f();
                        ds0 ds0Var = this.o0;
                        if (f) {
                            ds0Var.i(new bv0(this, qw0Var, (byte) 0));
                            break;
                        } else {
                            ds0Var.h(new av0(this, qw0Var, (byte) 1));
                            break;
                        }
                    }
                    break;
                case 28:
                    ct0 n12 = this.c.n1();
                    try {
                        j4 = y8i.c(str2).getLong("refresh_rate");
                    } catch (Exception unused8) {
                    }
                    long k = Utilities.k(j4, 1000L, 20L);
                    if (n12 == null || !n12.d(k)) {
                        u(qw0Var, "gyroscope_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(qw0Var, "gyroscope_started", null);
                        break;
                    }
                    break;
                case 29:
                    try {
                        z4 = y8i.c(str2).optBoolean("return_back");
                    } catch (Exception e16) {
                        xc4.f(e16);
                        z4 = false;
                    }
                    this.c.m1();
                    if (z4) {
                        if (this.I0 && LaunchActivity.N1 != null) {
                            Activity X = pm.X(getContext());
                            if (X == null) {
                                X = LaunchActivity.N1;
                            }
                            if (X != null && !X.isFinishing()) {
                                X.moveTaskToBack(true);
                                break;
                            }
                        } else if (this.J0 != null && (launchActivity = LaunchActivity.N1) != null && launchActivity.P() != null) {
                            yy0 P = LaunchActivity.N1.P();
                            ArrayList<xy0> tabs = P.getTabs();
                            int i11 = 0;
                            while (true) {
                                if (i11 < tabs.size()) {
                                    xy0 xy0Var2 = tabs.get(i11);
                                    if (!this.J0.equals(xy0Var2.a) || xy0Var2.b == this.a) {
                                        i11++;
                                    } else {
                                        xy0Var = xy0Var2;
                                    }
                                }
                            }
                            if (xy0Var != null) {
                                P.e(xy0Var);
                                break;
                            }
                        }
                    }
                    break;
                case jq7.S /* 30 */:
                    S(this.a.getUrl(), true);
                    break;
                case 31:
                    try {
                        String string6 = y8i.c(str2).getString("req_id");
                        if (!this.c.H() || System.currentTimeMillis() - this.T > 10000) {
                            u(qw0Var, "clipboard_text_received", new JSONObject().put("req_id", string6));
                            break;
                        } else {
                            CharSequence text = ((ClipboardManager) getContext().getSystemService("clipboard")).getText();
                            u(qw0Var, "clipboard_text_received", new JSONObject().put("req_id", string6).put("data", text != null ? text.toString() : ""));
                            break;
                        }
                    } catch (JSONException e17) {
                        xc4.f(e17);
                        return;
                    }
                    break;
                case ' ':
                    Activity X2 = pm.X(getContext());
                    if (X2 == null) {
                        X2 = LaunchActivity.N1;
                    }
                    if (X2 != null) {
                        pm.x1(X2.getCurrentFocus());
                        break;
                    }
                    break;
                case '!':
                    ct0 n13 = this.c.n1();
                    if (n13 == null || !n13.g()) {
                        u(qw0Var, "gyroscope_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(qw0Var, "gyroscope_stopped", null);
                        break;
                    }
                    break;
                case '\"':
                    if (this.b0 != null) {
                        ru0 ru0Var14 = this.r0;
                        if (ru0Var14 == null) {
                            getContext();
                            int i12 = this.Q;
                            ru0 ru0Var15 = new ru0(i12, yhf.h(i12).e(), this.b0.id, true);
                            this.r0 = ru0Var15;
                            ru0Var4 = ru0Var15;
                        } else {
                            ru0Var4 = ru0Var14;
                        }
                        b(qw0Var, ru0Var4, str2, "secure_storage_cleared", "secure_storage_cleared");
                        break;
                    }
                    break;
                case '#':
                    if (this.b0 != null) {
                        ru0 ru0Var16 = this.q0;
                        if (ru0Var16 == null) {
                            getContext();
                            int i13 = this.Q;
                            ru0Var5 = new ru0(i13, yhf.h(i13).e(), this.b0.id, false);
                            this.q0 = ru0Var5;
                        } else {
                            ru0Var5 = ru0Var16;
                        }
                        b(qw0Var, ru0Var5, str2, "device_storage_cleared", "device_storage_failed");
                        break;
                    }
                    break;
                case '$':
                    ct0 n14 = this.c.n1();
                    try {
                        j4 = y8i.c(str2).getLong("refresh_rate");
                    } catch (Exception unused9) {
                    }
                    long k2 = Utilities.k(j4, 1000L, 20L);
                    if (n14 == null || !n14.c(k2)) {
                        u(qw0Var, "accelerometer_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(qw0Var, "accelerometer_started", null);
                        break;
                    }
                case '%':
                    ct0 n15 = this.c.n1();
                    if (n15 == null || !n15.f()) {
                        u(qw0Var, "accelerometer_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(qw0Var, "accelerometer_stopped", null);
                        break;
                    }
                case '&':
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        try {
                            String string7 = y8i.c(str2).getString("id");
                            if (TextUtils.isEmpty(string7)) {
                                u(qw0Var, "prepared_message_failed", x("MESSAGE_EXPIRED", "error"));
                                break;
                            } else {
                                pt0.V0(getContext(), this.Q, this.b0.id, string7, this.e, new dv0(this, (byte) 0), new p((Object) this, (Object) qw0Var, (Object) botWebViewContainer$BotWebViewProxy, (byte) 4));
                                break;
                            }
                        } catch (Exception e18) {
                            xc4.f(e18);
                            u(qw0Var, "prepared_message_failed", x("MESSAGE_EXPIRED", "error"));
                            return;
                        }
                    }
                    break;
                case '\'':
                    try {
                        this.c.u(y8i.c(str2).optString("data"));
                        break;
                    } catch (JSONException e19) {
                        xc4.f(e19);
                        return;
                    }
                case '(':
                    M(this.M0, true);
                    break;
                case ')':
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        ut6.e0(this.Q);
                        long j6 = this.b0.id;
                        boolean z13 = ut6.i2;
                        if (ut6.C0(z13 ? 1 : 0, j6)) {
                            u(qw0Var, "home_screen_added", null);
                            break;
                        } else {
                            ut6.e0(this.Q).A0(this.b0.id, z13 ? 1 : 0, new bv0(this, qw0Var, (byte) 2));
                            break;
                        }
                    }
                    break;
                case '*':
                    try {
                        z5 = true;
                        try {
                            z6 = y8i.c(str2).optBoolean("blur", true);
                        } catch (Exception unused10) {
                            z6 = z5;
                            F = this.c.F(z5, z6);
                            if (F != null) {
                            }
                        }
                    } catch (Exception unused11) {
                        z5 = true;
                    }
                    F = this.c.F(z5, z6);
                    if (F != null) {
                        u(qw0Var, "fullscreen_changed", y("is_fullscreen", Boolean.TRUE, "blur_enabled", Boolean.valueOf(z6)));
                        break;
                    } else {
                        u(qw0Var, "fullscreen_failed", x(F, "error"));
                        break;
                    }
                case '+':
                    try {
                        JSONObject c11 = y8i.c(str2);
                        ArrayList arrayList2 = new ArrayList();
                        JSONArray jSONArray2 = c11.getJSONArray("chat_types");
                        for (int i14 = 0; i14 < jSONArray2.length(); i14++) {
                            arrayList2.add(jSONArray2.getString(i14));
                        }
                        this.c.E(this.b0, c11.getString("query"), arrayList2);
                        break;
                    } catch (JSONException e20) {
                        xc4.f(e20);
                        return;
                    }
                case ',':
                    if (this.b0 != null) {
                        ru0 ru0Var17 = this.r0;
                        if (ru0Var17 == null) {
                            getContext();
                            int i15 = this.Q;
                            ru0 ru0Var18 = new ru0(i15, yhf.h(i15).e(), this.b0.id, true);
                            this.r0 = ru0Var18;
                            ru0Var17 = ru0Var18;
                        }
                        T(qw0Var, ru0Var17, str2, "secure_storage_key_saved", "secure_storage_failed");
                        break;
                    }
                    break;
                case '-':
                    String F2 = this.c.F(false, true);
                    if (F2 == null) {
                        u(qw0Var, "fullscreen_changed", x(Boolean.FALSE, "is_fullscreen"));
                        break;
                    } else {
                        u(qw0Var, "fullscreen_failed", x(F2, "error"));
                        break;
                    }
                case '.':
                    if (this.T0 != null) {
                        try {
                            JSONObject c12 = y8i.c(str2);
                            final boolean z14 = c12.getBoolean("passed");
                            final double d3 = c12.getDouble("age");
                            final String optString6 = c12.optString("gender");
                            final double optDouble = c12.optDouble("genderProbability");
                            pm.h3(new Runnable() { // from class: ev0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    sw0.this.T0.a(Boolean.valueOf(z14), Double.valueOf(d3), optString6, Double.valueOf(optDouble));
                                }
                            });
                            break;
                        } catch (Exception e21) {
                            xc4.f(e21);
                            return;
                        }
                    }
                    break;
                case '/':
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        this.T = 0L;
                        e T2 = LaunchActivity.T();
                        if (T2 != null && T2.getParentLayout() != null) {
                            hm5 parentLayout2 = T2.getParentLayout();
                            T2.presentFragment(ProfileActivity.m3(this.b0.id));
                            pm.k3(parentLayout2, "botPermissionLocation");
                            wv0 wv0Var3 = this.c;
                            if (wv0Var3 != null) {
                                wv0Var3.h();
                                break;
                            }
                        }
                    }
                    break;
                case '0':
                    try {
                        boolean optBoolean3 = y8i.c(str2).optBoolean("is_visible");
                        if (optBoolean3 != this.V) {
                            this.V = optBoolean3;
                            this.c.N(optBoolean3);
                            break;
                        }
                    } catch (JSONException e22) {
                        xc4.f(e22);
                        return;
                    }
                    break;
                case '1':
                    try {
                        charSequence = y8i.c(str2).getString("reason");
                    } catch (Exception unused12) {
                    }
                    c();
                    fq0 fq0Var2 = this.n0;
                    if (fq0Var2 != null) {
                        boolean z15 = fq0Var2.f;
                        if (z15) {
                            s(qw0Var);
                            break;
                        } else if (fq0Var2.e) {
                            if (!z15) {
                                fq0Var2.f = true;
                                fq0Var2.i();
                            }
                            s(qw0Var);
                            break;
                        } else {
                            final Runnable[] runnableArr = {new d20(this, qw0Var, (byte) 21)};
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getContext(), aveVar);
                            if (TextUtils.isEmpty(charSequence)) {
                                alertDialog$Builder3.k(md6.L0(2131753096));
                                b = 0;
                                alertDialog$Builder3.f(pm.X2(md6.Z(2131753097, hif.r(this.b0))));
                            } else {
                                b = 0;
                                alertDialog$Builder3.k(pm.X2(md6.Z(2131753097, hif.r(this.b0))));
                                alertDialog$Builder3.f(charSequence);
                            }
                            alertDialog$Builder3.j(md6.L0(2131754237), new te(this) { // from class: kv0
                                public final /* synthetic */ sw0 b;

                                {
                                    this.b = this;
                                }

                                @Override // te
                                public final void r(bf bfVar2, int i16) {
                                    byte b6 = b;
                                    qw0 qw0Var3 = qw0Var;
                                    Runnable[] runnableArr2 = runnableArr;
                                    sw0 sw0Var2 = this.b;
                                    byte b7 = 0;
                                    switch (b6) {
                                        case 0:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            fq0 fq0Var3 = sw0Var2.n0;
                                            fq0Var3.f = true;
                                            fq0Var3.i();
                                            fq0 fq0Var4 = sw0Var2.n0;
                                            av0 av0Var = new av0(sw0Var2, qw0Var3, (byte) 2);
                                            fq0Var4.getClass();
                                            fq0Var4.h(null, true, null, new bq0(fq0Var4, av0Var, b7));
                                            break;
                                        default:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            fq0 fq0Var5 = sw0Var2.n0;
                                            fq0Var5.f = true;
                                            fq0Var5.d = true;
                                            fq0Var5.i();
                                            sw0Var2.s(qw0Var3);
                                            break;
                                    }
                                }
                            });
                            final byte b6 = 1;
                            alertDialog$Builder3.g(md6.L0(2131752532), new te(this) { // from class: kv0
                                public final /* synthetic */ sw0 b;

                                {
                                    this.b = this;
                                }

                                @Override // te
                                public final void r(bf bfVar2, int i16) {
                                    byte b62 = b6;
                                    qw0 qw0Var3 = qw0Var;
                                    Runnable[] runnableArr2 = runnableArr;
                                    sw0 sw0Var2 = this.b;
                                    byte b7 = 0;
                                    switch (b62) {
                                        case 0:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            fq0 fq0Var3 = sw0Var2.n0;
                                            fq0Var3.f = true;
                                            fq0Var3.i();
                                            fq0 fq0Var4 = sw0Var2.n0;
                                            av0 av0Var = new av0(sw0Var2, qw0Var3, (byte) 2);
                                            fq0Var4.getClass();
                                            fq0Var4.h(null, true, null, new bq0(fq0Var4, av0Var, b7));
                                            break;
                                        default:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            fq0 fq0Var5 = sw0Var2.n0;
                                            fq0Var5.f = true;
                                            fq0Var5.d = true;
                                            fq0Var5.i();
                                            sw0Var2.s(qw0Var3);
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
                        JSONObject c13 = y8i.c(str2);
                        String optString7 = c13.optString(TeXSymbolParser.TYPE_ATTR);
                        int hashCode = optString7.hashCode();
                        if (hashCode == -1184809658) {
                            if (optString7.equals("impact")) {
                                String optString8 = c13.optString("impact_style");
                                switch (optString8.hashCode()) {
                                    case -1078030475:
                                        if (optString8.equals("medium")) {
                                            yx0Var = yx0.f;
                                            break;
                                        }
                                        break;
                                    case 3535914:
                                        if (optString8.equals("soft")) {
                                            yx0Var = yx0.r;
                                            break;
                                        }
                                        break;
                                    case 99152071:
                                        if (optString8.equals("heavy")) {
                                            yx0Var = yx0.h;
                                            break;
                                        }
                                        break;
                                    case 102970646:
                                        if (optString8.equals("light")) {
                                            yx0Var = yx0.e;
                                            break;
                                        }
                                        break;
                                    case 108511787:
                                        if (optString8.equals("rigid")) {
                                            yx0Var = yx0.n;
                                            break;
                                        }
                                        break;
                                }
                            }
                        } else if (hashCode != 193071555) {
                            if (hashCode == 595233003 && optString7.equals("notification")) {
                                String optString9 = c13.optString("notification_type");
                                int hashCode2 = optString9.hashCode();
                                if (hashCode2 != -1867169789) {
                                    if (hashCode2 != 96784904) {
                                        if (hashCode2 == 1124446108 && optString9.equals("warning")) {
                                            yx0Var = yx0.x;
                                        }
                                    } else if (optString9.equals("error")) {
                                        yx0Var = yx0.s;
                                    }
                                } else if (optString9.equals("success")) {
                                    yx0Var = yx0.w;
                                }
                            }
                        } else if (optString7.equals("selection_change")) {
                            yx0Var = yx0.y;
                        }
                        if (yx0Var != null) {
                            yx0Var.a();
                            break;
                        }
                    } catch (Exception e23) {
                        xc4.f(e23);
                        return;
                    }
                    break;
                case jq7.n0 /* 51 */:
                    try {
                        JSONObject c14 = y8i.c(str2);
                        boolean optBoolean4 = c14.optBoolean("is_active", false);
                        String trim2 = c14.optString("text", this.J).trim();
                        boolean z16 = c14.optBoolean("is_visible", false) && !TextUtils.isEmpty(trim2);
                        int parseColor3 = c14.has("color") ? Color.parseColor(c14.optString("color")) : this.H;
                        int parseColor4 = c14.has("text_color") ? Color.parseColor(c14.optString("text_color")) : this.I;
                        boolean z17 = c14.optBoolean("is_progress_visible", false) && z16;
                        boolean z18 = c14.optBoolean("has_shine_effect", false) && z16;
                        try {
                            j3 = Long.parseLong(c14.getString("icon_custom_emoji_id"));
                        } catch (Throwable unused13) {
                            j3 = 0;
                        }
                        this.H = parseColor3;
                        this.I = parseColor4;
                        this.J = trim2;
                        this.K = str2;
                        this.c.N0(z16, optBoolean4, trim2, j3, parseColor3, parseColor4, z17, z18);
                        break;
                    } catch (Exception e24) {
                        xc4.f(e24);
                        return;
                    }
                case jq7.o0 /* 52 */:
                    try {
                        this.c.l1(y8i.c(str2).optBoolean("allow_vertical_swipe"));
                        break;
                    } catch (JSONException e25) {
                        xc4.f(e25);
                        return;
                    }
                case jq7.p0 /* 53 */:
                    try {
                        boolean optBoolean5 = y8i.c(str2).optBoolean("is_visible");
                        if (optBoolean5 != this.W) {
                            this.W = optBoolean5;
                            this.c.a1(optBoolean5);
                            break;
                        }
                    } catch (JSONException e26) {
                        xc4.f(e26);
                        return;
                    }
                    break;
                case jq7.q0 /* 54 */:
                    if (this.b0 == null || Build.VERSION.SDK_INT < 26) {
                        str10 = "unsupported";
                    } else {
                        ut6.e0(this.Q);
                        str10 = ut6.C0(ut6.i2 ? 1 : 0, this.b0.id) ? "added" : "missed";
                    }
                    u(qw0Var, "home_screen_checked", x(str10, "status"));
                    break;
                case jq7.r0 /* 55 */:
                    try {
                        str11 = y8i.c(str2).optString("req_id");
                    } catch (Exception e27) {
                        xc4.f(e27);
                    }
                    if (str11 != null) {
                        t1e t1eVar = new t1e();
                        t1eVar.bot = rd7.w1(this.Q).u1(this.b0);
                        t1eVar.webapp_req_id = str11;
                        byte b7 = 0;
                        ConnectionsManager.getInstance(this.Q).sendRequestTyped(t1eVar, new mc(b7), new fv0(this, qw0Var, str11, b7));
                        break;
                    }
                    break;
                case '8':
                    ct0 n16 = this.c.n1();
                    try {
                        JSONObject c15 = y8i.c(str2);
                        j4 = c15.getLong("refresh_rate");
                        z7 = c15.optBoolean("need_absolute", false);
                    } catch (Exception unused14) {
                        z7 = false;
                    }
                    long k3 = Utilities.k(j4, 1000L, 20L);
                    if (n16 == null || !n16.e(k3, z7)) {
                        u(qw0Var, "device_orientation_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(qw0Var, "device_orientation_started", null);
                        break;
                    }
                case jq7.t0 /* 57 */:
                    try {
                        JSONObject c16 = y8i.c(str2);
                        String string8 = c16.getString("token");
                        try {
                            str12 = c16.getString("reason");
                        } catch (Exception unused15) {
                        }
                        c();
                        fq0 fq0Var3 = this.n0;
                        if (fq0Var3 != null) {
                            if (fq0Var3.e) {
                                fq0Var3.j(str12, string8, new ec7(this, string8, qw0Var, (byte) 7));
                                break;
                            } else {
                                try {
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put("status", "failed");
                                    u(qw0Var, "biometry_token_updated", jSONObject3);
                                    break;
                                } catch (Exception e28) {
                                    xc4.f(e28);
                                    return;
                                }
                            }
                        }
                    } catch (Exception e29) {
                        xc4.f(e29);
                        if (e29 instanceof JSONException) {
                            g("JSON Parse error");
                            return;
                        } else {
                            Y(null);
                            return;
                        }
                    }
                    break;
                case jq7.u0 /* 58 */:
                    try {
                        String optString10 = y8i.c(str2).optString("color", null);
                        boolean isEmpty = TextUtils.isEmpty(optString10);
                        int u0 = isEmpty ? eve.u0(eve.U6, aveVar) : Color.parseColor(optString10);
                        wv0 wv0Var4 = this.c;
                        if (wv0Var4 != null) {
                            if (isEmpty) {
                                wv0Var4.k1(u0);
                                break;
                            } else {
                                wv0Var4.O0(u0);
                                break;
                            }
                        }
                    } catch (Exception e30) {
                        xc4.f(e30);
                        return;
                    }
                    break;
                case jq7.v0 /* 59 */:
                    try {
                        JSONObject c17 = y8i.c(str2);
                        String optString11 = c17.optString("color", null);
                        if (TextUtils.isEmpty(optString11)) {
                            String optString12 = c17.optString("color_key");
                            int hashCode3 = optString12.hashCode();
                            if (hashCode3 != -1265068311) {
                                if (hashCode3 == -210781868 && optString12.equals("secondary_bg_color")) {
                                    i = eve.U6;
                                }
                                i = -1;
                            } else {
                                if (optString12.equals("bg_color")) {
                                    i = eve.X5;
                                }
                                i = -1;
                            }
                            if (i >= 0) {
                                this.c.b1(i, eve.u0(i, aveVar), false);
                                break;
                            }
                        } else {
                            int parseColor5 = Color.parseColor(optString11);
                            if (parseColor5 != 0) {
                                this.c.b1(-1, parseColor5, true);
                                break;
                            }
                        }
                    } catch (Exception e31) {
                        xc4.f(e31);
                        return;
                    }
                    break;
                case jq7.w0 /* 60 */:
                    N(this.L0, true);
                    break;
                case jq7.x0 /* 61 */:
                    try {
                        this.c.l0(Color.parseColor(y8i.c(str2).optString("color", "#ffffff")) | (-16777216));
                        break;
                    } catch (Exception e32) {
                        xc4.f(e32);
                        return;
                    }
                case jq7.y0 /* 62 */:
                    if (!k(3)) {
                        int i16 = this.Q;
                        ow0 ow0Var3 = this.a;
                        g1e g1eVar = new g1e();
                        g1eVar.bot = rd7.w1(this.Q).u1(this.b0);
                        ConnectionsManager.getInstance(this.Q).sendRequest(g1eVar, new wi((Object) this, i16, (Object) ow0Var3, (Object) qw0Var, (byte) 2));
                        break;
                    } else {
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("status", "cancelled");
                            u(qw0Var, "write_access_requested", jSONObject4);
                            break;
                        } catch (Exception e33) {
                            xc4.f(e33);
                            return;
                        }
                    }
                case jq7.z0 /* 63 */:
                    this.c.Q0();
                    break;
                default:
                    xc4.b("unknown webapp event ".concat(str));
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
            xc4.b("invoice_closed " + jSONObject);
            if (z || !Objects.equals(this.f0, str)) {
                return;
            }
            this.f0 = null;
        } catch (JSONException e) {
            xc4.g(e, true);
        }
    }

    public final void E(Uri uri, String str, boolean z, boolean z2, boolean z3) {
        if (System.currentTimeMillis() - this.T <= 10000 || !z2) {
            this.T = 0L;
            boolean[] zArr = {false};
            if (i4h.g(uri, false, zArr) && !zArr[0] && this.c != null) {
                setKeyboardFocusable(false);
            }
            i4h.t(getContext(), uri, true, z, false, null, str, false, true, z3, false);
        }
    }

    public abstract void H(ow0 ow0Var);

    public final void J() {
        e("preserveWebView");
        this.F0 = true;
        if (this.s0) {
            v("visibility_changed", x(Boolean.FALSE, "is_visible"));
            this.w0++;
        }
        ow0 ow0Var = this.a;
        if (ow0Var != null) {
            ow0Var.f(null, null);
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

    public final void L(int i, ow0 ow0Var, Object obj, String str, boolean z) {
        this.Q = i;
        this.F0 = false;
        boolean z2 = this.s0;
        if (z2) {
            this.w0++;
            this.x0 = z;
            this.K0 = z ? i(str) : null;
        }
        V(ow0Var, obj);
        if (z2) {
            v("visibility_changed", x(Boolean.TRUE, "is_visible"));
        }
    }

    public final void M(int i, boolean z) {
        if (z || i != this.M0) {
            v("content_safe_area_changed", z("left", 0, "top", Float.valueOf(i / pm.p), "right", 0, "bottom", 0));
            this.M0 = i;
        }
    }

    public final void N(Rect rect, boolean z) {
        if (rect != null) {
            Rect rect2 = this.L0;
            if (z || !rect2.equals(rect)) {
                v("safe_area_changed", z("left", Float.valueOf(rect.left / pm.p), "top", Float.valueOf(rect.top / pm.p), "right", Float.valueOf(rect.right / pm.p), "bottom", Float.valueOf(rect.bottom / pm.p)));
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
            xc4.g(e, true);
        }
    }

    public final void P(qw0 qw0Var, ru0 ru0Var, String str) {
        if (ru0Var == null || this.b0 == null) {
            return;
        }
        boolean z = true;
        try {
            JSONObject c = y8i.c(str);
            String string = c.getString("req_id");
            try {
                String optString = c.optString("key");
                if (optString == null) {
                    u(qw0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                    return;
                }
                try {
                    ArrayList h = ru0Var.h(optString);
                    if (h.isEmpty()) {
                        u(qw0Var, "secure_storage_failed", y("req_id", string, "error", "RESTORE_UNAVAILABLE"));
                        return;
                    }
                    Context context = getContext();
                    jv0 jv0Var = new jv0(this, qw0Var, string, ru0Var, optString);
                    e T = LaunchActivity.T();
                    ave resourceProvider = T != null ? T.getResourceProvider() : null;
                    String[] strArr = new String[1];
                    boolean[] zArr = new boolean[1];
                    ny0 g = s98.g(1, resourceProvider, context, false);
                    LinearLayout j = s98.j(context, 1);
                    vf0 vf0Var = new vf0(context);
                    w8d b2 = rd7.w1(ru0Var.a).b2(Long.valueOf(ru0Var.b));
                    md0 md0Var = new md0((ave) null);
                    md0Var.p(b2);
                    vf0Var.h(b2, md0Var);
                    j.addView(vf0Var, f2i.t(80, 80, 49, 0, 21, 0, 13));
                    int i = eve.A6;
                    TextView b = wdi.b(context, 20.0f, i, true, null);
                    b.setText(md6.M0(2131752933, null));
                    b.setGravity(17);
                    j.addView(b, f2i.t(-1, -2, 7, 32, 0, 32, 10));
                    TextView b3 = wdi.b(context, 14.0f, i, false, null);
                    s98.p(null, null, 2131752934, new Object[]{pth.G(null, null, b2)}, b3);
                    b3.setGravity(17);
                    j.addView(b3, f2i.t(-1, -2, 7, 32, 0, 32, 19));
                    mse mseVar = new mse(context, resourceProvider);
                    int i2 = -1;
                    ColorDrawable colorDrawable = new ColorDrawable(-1);
                    mseVar.setBackground(new mm2(colorDrawable, eve.X0(context, R.drawable.greydivider, eve.u0(eve.V6, resourceProvider))));
                    fwe.x(mseVar, colorDrawable, eve.U6, resourceProvider, PorterDuff.Mode.SRC_IN);
                    mseVar.setFixedSize(12);
                    j.addView(mseVar, f2i.t(-1, 12, 7, 0, 0, 0, 0));
                    bh5 bh5Var = new bh5(context, resourceProvider);
                    bh5Var.setText(md6.M0(2131752935, null));
                    j.addView(bh5Var, f2i.t(-1, -2, 7, 0, 0, 0, 0));
                    e61 e61Var = new e61(resourceProvider, context, true);
                    ArrayList arrayList = new ArrayList();
                    int i3 = 0;
                    while (i3 < h.size()) {
                        qu0 qu0Var = (qu0) h.get(i3);
                        boolean z2 = z;
                        pu0 pu0Var = new pu0(qu0Var, i3 < h.size() + (-1) ? z2 : false, context);
                        int i4 = eve.c6;
                        jv0 jv0Var2 = jv0Var;
                        km9 d0 = eve.d0(eve.u0(i4, resourceProvider), 2, i2);
                        bwe M = fwe.M(i4);
                        pu0Var.setBackground(d0);
                        fwe.j(pu0Var, d0, null, M, resourceProvider);
                        int i5 = i2;
                        pu0Var.setOnClickListener(new xh((Object) strArr, (Object) qu0Var, (Object) arrayList, (Object) e61Var, (byte) 5));
                        j.addView(pu0Var, f2i.o(i5, 56));
                        arrayList.add(pu0Var);
                        i3++;
                        jv0Var = jv0Var2;
                        i2 = i5;
                        z = z2;
                    }
                    jv0 jv0Var3 = jv0Var;
                    e61Var.i(md6.M0(2131752937, null), false, z);
                    e61Var.setEnabled(strArr[0] != null);
                    j.addView(e61Var, f2i.t(-1, 48, 7, 8, 8, 8, 4));
                    g.Q = j;
                    g.G(eve.b5);
                    e61Var.setOnClickListener(new xh((Object) zArr, (Object) jv0Var3, (Object) strArr, (Object) g, (byte) 6));
                    g.setOnDismissListener(new ch(zArr, jv0Var3, (byte) 6));
                    g.show();
                } catch (Exception e) {
                    u(qw0Var, "secure_storage_failed", y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception unused) {
                u(qw0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    public final void R(String[] strArr, dt2 dt2Var) {
        for (String str : strArr) {
            if (getContext().checkSelfPermission(str) != 0) {
                this.c0 = new ar6((Object) this, (Object) dt2Var, (Object) strArr, (byte) 29);
                Activity activity = this.d0;
                if (activity != null) {
                    activity.requestPermissions(strArr, 4000);
                    return;
                }
                return;
            }
        }
        dt2Var.accept(Boolean.TRUE);
    }

    public void S(String str, boolean z) {
        ow0 ow0Var = this.a;
        boolean z2 = ow0Var == null || !ow0Var.canGoBack();
        ow0 ow0Var2 = this.a;
        G(z2, ow0Var2 == null || !ow0Var2.canGoForward());
        ow0 ow0Var3 = this.a;
        if (ow0Var3 != null) {
            ow0Var3.b = true;
        }
        if (this.R) {
            e("setPageLoaded: already loaded");
            return;
        }
        id0 id0Var = this.s;
        if (!z || ow0Var3 == null || id0Var == null) {
            if (ow0Var3 != null) {
                ow0Var3.setAlpha(1.0f);
            }
            if (id0Var != null) {
                id0Var.setAlpha(0.0f);
                id0Var.setVisibility(8);
            }
        } else {
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.a, (Property<ow0, Float>) property, 1.0f), ObjectAnimator.ofFloat(id0Var, (Property<id0, Float>) property, 0.0f));
            animatorSet.addListener(new g0(this, (byte) 27));
            animatorSet.start();
        }
        this.b = str;
        e("setPageLoaded: isPageLoaded = true!");
        this.R = true;
        this.c.getClass();
    }

    public final void T(qw0 qw0Var, ru0 ru0Var, String str, String str2, String str3) {
        if (ru0Var == null || this.b0 == null) {
            return;
        }
        try {
            JSONObject c = y8i.c(str);
            String string = c.getString("req_id");
            try {
                String optString = c.optString("key");
                if (optString == null) {
                    u(qw0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                    return;
                }
                try {
                    try {
                        ru0Var.n(optString, c.optString("value"));
                        u(qw0Var, str2, x(string, "req_id"));
                    } catch (RuntimeException e) {
                        u(qw0Var, str3, y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused) {
                    u(qw0Var, str3, y("req_id", string, "error", "VALUE_INVALID"));
                }
            } catch (Exception unused2) {
                u(qw0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    public final void U() {
        ow0 ow0Var = this.a;
        if (ow0Var == null || !this.s0) {
            return;
        }
        ow0Var.removeJavascriptInterface("TelegramWebviewProxy");
        if (!c8g.a("WEB_MESSAGE_LISTENER")) {
            e("Bot WebMessageListener is unsupported; native bridge disabled");
            return;
        }
        Set singleton = Collections.singleton("*");
        ow0 ow0Var2 = this.a;
        byte b = 16;
        if (!ow0Var2.V) {
            z7g.a(ow0Var2, "TelegramWebviewProxyMessage", singleton, new tf0(ow0Var2, b));
            this.a.V = true;
        }
        if (c8g.a("DOCUMENT_START_SCRIPT")) {
            ow0 ow0Var3 = this.a;
            if (ow0Var3.W == null) {
                boolean z = z7g.a;
                if (!c8g.d.b()) {
                    o4g.c("This method is not supported by the current version of the framework and the current WebView APK");
                    return;
                }
                e8g c = z7g.c(ow0Var3);
                ow0Var3.W = new dk8((ScriptHandlerBoundaryInterface) pz0.a(ScriptHandlerBoundaryInterface.class, c.a.addDocumentStartJavaScript("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};", (String[]) singleton.toArray(new String[0]))), b);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(32:0|1|(1:3)|(1:5)|6|(2:7|8)|(3:10|(1:12)(1:93)|(23:14|15|(3:17|(1:21)|22)(1:91)|23|(1:25)(1:90)|26|(1:28)|29|(2:31|(1:33))|34|(1:36)|37|38|(5:40|(1:42)(1:(1:51)(1:52))|43|(2:45|(1:47)(1:48))|49)|53|54|(1:58)|59|(1:63)|64|(5:66|(1:68)|69|(1:71)|72)(5:76|(1:78)|79|(1:81)(1:(1:84))|82)|73|74))|94|15|(0)(0)|23|(0)(0)|26|(0)|29|(0)|34|(0)|37|38|(0)|53|54|(8:56|58|59|(2:61|63)|64|(0)(0)|73|74)|85|58|59|(0)|64|(0)(0)|73|74) */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ad, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ae, code lost:
    
        xc4.g(r0, true);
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
    public final void V(ow0 ow0Var, Object obj) {
        ow0 ow0Var2;
        WebSettings settings;
        File file;
        w8d w8dVar;
        boolean z;
        String str = "";
        ow0 ow0Var3 = this.a;
        if (ow0Var3 != null) {
            ow0Var3.destroy();
            removeView(this.a);
        }
        if (ow0Var != null) {
            pm.F2(ow0Var);
        }
        try {
        } catch (Exception e) {
            xc4.g(e, true);
        }
        if (yda.F0) {
            if (!(this.T0 != null)) {
                z = true;
                WebView.setWebContentsDebuggingEnabled(z);
                if (ow0Var != null) {
                    Context context = getContext();
                    boolean z2 = this.s0;
                    long j = 0;
                    if (z2 && (w8dVar = this.b0) != null) {
                        j = w8dVar.id;
                    }
                    ow0Var2 = new ow0(context, z2, j);
                } else {
                    ow0Var2 = ow0Var;
                }
                this.a = ow0Var2;
                if (this.s0) {
                    CookieManager cookieManager = CookieManager.getInstance();
                    cookieManager.setAcceptCookie(true);
                    cookieManager.setAcceptThirdPartyCookies(this.a, true);
                    CookieManager.getInstance().flush();
                    this.a.f = this.z0;
                } else {
                    ow0Var2.setBackgroundColor(h(eve.X5));
                }
                if (!rd7.w1(this.Q).r4.X1.f) {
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
                    int o = yda.o();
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
                if (ow0Var == null && this.s0) {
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
                        ow0 ow0Var4 = this.a;
                        BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy2 = new BotWebViewContainer$WebViewProxy(ow0Var4, this);
                        this.y0 = botWebViewContainer$WebViewProxy2;
                        ow0Var4.addJavascriptInterface(botWebViewContainer$WebViewProxy2, "TelegramWebviewProxy");
                    } else if (ow0Var == null) {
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
        if (ow0Var != null) {
        }
        this.a = ow0Var2;
        if (this.s0) {
        }
        if (!rd7.w1(this.Q).r4.X1.f) {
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
            if (ow0Var == null) {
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
        if (ow0Var == null) {
        }
        addView(this.a);
        if (this.s0) {
        }
        H(this.a);
        U0 = false;
    }

    public final void W(int i, bf bfVar, Runnable runnable) {
        if (bfVar == null || k(i)) {
            return;
        }
        bfVar.setOnDismissListener(new ch(this, runnable, (byte) 7));
        this.g0 = bfVar;
        bfVar.n0 = false;
        bfVar.show();
        if (this.P0 != i) {
            this.P0 = i;
            this.Q0 = 0;
            this.R0 = 0L;
        }
        this.Q0++;
    }

    public final void Y(String str) {
        g(md6.M0(2131743230, "UnknownError").concat(str != null ? ": ".concat(str) : ""));
    }

    public final void a() {
        if (this.a != null || this.h) {
            return;
        }
        try {
            setupWebView(null);
        } catch (Throwable th) {
            xc4.g(th, true);
            this.s.setVisibility(8);
            this.h = true;
            this.f.setVisibility(0);
            ow0 ow0Var = this.a;
            if (ow0Var != null) {
                removeView(ow0Var);
            }
        }
    }

    public final void b(qw0 qw0Var, ru0 ru0Var, String str, String str2, String str3) {
        if (ru0Var == null || this.b0 == null) {
            return;
        }
        try {
            String string = y8i.c(str).getString("req_id");
            try {
                ru0Var.m(new JSONObject());
                u(qw0Var, str2, x(string, "req_id"));
            } catch (RuntimeException e) {
                u(qw0Var, str3, y("req_id", string, "error", e.getMessage()));
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    public final void c() {
        if (this.b0 == null) {
            return;
        }
        fq0 fq0Var = this.n0;
        if (fq0Var == null) {
            this.n0 = fq0.b(getContext(), this.Q, this.b0.id);
        } else {
            fq0Var.f();
        }
    }

    public final qw0 d() {
        ow0 ow0Var = this.a;
        long j = this.w0;
        boolean z = this.x0;
        String str = this.K0;
        qw0 qw0Var = new qw0();
        qw0Var.c = this;
        qw0Var.d = ow0Var;
        qw0Var.a = j;
        qw0Var.b = z;
        qw0Var.e = str;
        return qw0Var;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ar6 ar6Var;
        Uri[] uriArr;
        if (i == jq7.w4) {
            ow0 ow0Var = this.a;
            if (ow0Var != null) {
                ow0Var.setBackgroundColor(h(eve.X5));
            }
            if (!this.u0) {
                int i3 = eve.tj;
                int h = h(i3);
                this.t0 = h;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN);
                id0 id0Var = this.s;
                id0Var.setColorFilter(porterDuffColorFilter);
                aeb aebVar = this.r;
                if (aebVar != null) {
                    aebVar.m = Integer.valueOf(this.t0);
                    this.r.d(1.0f, i3, this.e);
                }
                id0Var.invalidate();
            }
            w();
            return;
        }
        if (i != jq7.l5) {
            if (i == jq7.m5) {
                int intValue = ((Integer) objArr[0]).intValue();
                if (intValue != 4000 || (ar6Var = this.c0) == null) {
                    return;
                }
                ar6Var.run();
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
                RectF rectF = pm.P;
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
            if (pm.n0) {
                return true;
            }
            if (getLayerType() == 2 && !canvas.isHardwareAccelerated()) {
                return true;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(String str) {
        xc4.b("[webviewcontainer] #" + this.S0 + " " + str);
    }

    public final void f() {
        e("destroyWebView preserving=" + this.F0);
        ow0 ow0Var = this.a;
        if (ow0Var != null) {
            if (ow0Var.getParent() != null) {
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
            ds0 ds0Var = this.o0;
            if (ds0Var != null) {
                ds0Var.f.remove(this.O0);
                this.o0 = null;
                this.N0 = null;
            }
        }
    }

    public final void g(String str) {
        new d41(this, this.e).Q(R.raw.error, 36, str).j();
    }

    public BotWebViewContainer$BotWebViewProxy getBotProxy() {
        return this.v0;
    }

    public int getMinHeight() {
        if (!(getParent() instanceof y12)) {
            return 0;
        }
        y12 y12Var = (y12) getParent();
        if (y12Var.N) {
            return (int) ((y12Var.getMeasuredHeight() - y12Var.getOffsetY()) + this.D0);
        }
        return 0;
    }

    public String getOriginHost() {
        ow0 ow0Var = this.a;
        if (ow0Var == null) {
            return null;
        }
        return i(ow0Var.getUrl());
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

    public ow0 getWebView() {
        return this.a;
    }

    public final int h(int i) {
        ave aveVar = this.e;
        return aveVar != null ? aveVar.h(i) : eve.v0(null, i, false);
    }

    public final void j(qw0 qw0Var, ru0 ru0Var, String str, String str2, String str3) {
        Object obj;
        JSONObject jSONObject;
        if (ru0Var == null || this.b0 == null) {
            return;
        }
        try {
            JSONObject c = y8i.c(str);
            String string = c.getString("req_id");
            try {
                String optString = c.optString("key");
                if (optString == null) {
                    u(qw0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                    return;
                }
                try {
                    Pair f = ru0Var.f(optString);
                    if (!ru0Var.d || (obj = f.first) != null) {
                        u(qw0Var, str2, y("req_id", string, "value", f.first));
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
                    u(qw0Var, str2, jSONObject);
                } catch (RuntimeException e) {
                    u(qw0Var, str3, y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception unused2) {
                u(qw0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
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
        if ((this.R || z2) && (z3 = this.s0) && (getParent() instanceof y12)) {
            y12 y12Var = (y12) getParent();
            byte b = 0;
            if (z) {
                this.S = y12Var.getSwipeOffsetY() == y12Var.getTopActionBarOffsetY() + (-y12Var.getOffsetY());
            }
            int max = Math.max(getMinHeight(), (int) (y12Var.getTopActionBarOffsetY() + ((y12Var.getMeasuredHeight() - y12Var.getOffsetY()) - y12Var.getSwipeOffsetY()) + this.D0));
            if (!z2 && max == this.A0 && this.B0 == z && this.C0 == this.S) {
                return;
            }
            this.A0 = max;
            this.B0 = z;
            this.C0 = this.S;
            String str = "{height:" + (max / pm.p) + ",is_state_stable:" + z + ",is_expanded:" + this.S + "}";
            if (!z3 || o()) {
                jq7.f(this.Q).d(new lv0(this, tm6.p("window.Telegram.WebView.receiveEvent('viewport_changed', ", str, ");"), b));
            } else {
                e("notifyEvent viewport_changed dropped for untrusted document");
            }
        }
    }

    public final boolean m(qw0 qw0Var) {
        boolean z;
        if (qw0Var == null) {
            return false;
        }
        String str = (String) qw0Var.e;
        if (((sw0) qw0Var.c) != this || ((ow0) qw0Var.d) != this.a || qw0Var.a != this.w0 || (z = qw0Var.b) != this.x0) {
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
        jq7.e().b(this, jq7.w4);
        jq7.e().b(this, jq7.l5);
        jq7.e().b(this, jq7.m5);
        setTag(R.id.bulletin_delegate_tag, new oz(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e("detached");
        jq7.e().n(this, jq7.w4);
        jq7.e().n(this, jq7.l5);
        jq7.e().n(this, jq7.m5);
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
        efb efbVar;
        igb igbVar;
        cgb cgbVar;
        gfb gfbVar;
        w8d b2 = rd7.w1(i).b2(Long.valueOf(j));
        x8d c2 = rd7.w1(i).c2(j);
        String p = hif.p(b2);
        id0 id0Var = this.s;
        if (p != null && p.equals("DurgerKingBot")) {
            id0Var.setVisibility(0);
            id0Var.setAlpha(1.0f);
            id0Var.p(null, null, beb.g(R.raw.durgerking_placeholder, Integer.valueOf(h(eve.U6))));
            setupFlickerParams(false);
            return;
        }
        ArrayList<efb> arrayList = ut6.e0(i).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                efbVar = null;
                break;
            }
            efb efbVar2 = arrayList.get(i2);
            i2++;
            efbVar = efbVar2;
            if (efbVar.bot_id == j) {
                break;
            }
        }
        boolean z = true;
        if (efbVar != null) {
            ArrayList<gfb> arrayList2 = efbVar.icons;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    gfbVar = null;
                    break;
                }
                gfb gfbVar2 = arrayList2.get(i3);
                i3++;
                gfbVar = gfbVar2;
                if (gfbVar.name.equals("placeholder_static")) {
                    break;
                }
            }
            if (gfbVar == null) {
                gfbVar = ut6.m0(efbVar);
            } else {
                z = false;
            }
            if (gfbVar != null) {
                id0Var.setVisibility(0);
                id0Var.setAlpha(1.0f);
                id0Var.m(vo5.b(gfbVar.icon), null, null, efbVar);
                setupFlickerParams(z);
                return;
            }
            return;
        }
        ave aveVar = this.e;
        if (c2 != null && (igbVar = c2.bot_info) != null && (cgbVar = igbVar.app_settings) != null && cgbVar.placeholder_svg_path != null) {
            id0Var.setVisibility(0);
            id0Var.setAlpha(1.0f);
            aeb i4 = beb.i(512, 512, c2.bot_info.app_settings.placeholder_svg_path);
            this.r = i4;
            if (i4 != null) {
                i4.m = Integer.valueOf(this.t0);
                this.r.d(1.0f, eve.tj, aveVar);
            }
            id0Var.p(null, null, this.r);
            setupFlickerParams(true);
            return;
        }
        Path path = new Path();
        RectF rectF = pm.P;
        rectF.set(106.66499f, 106.66499f, 240.355f, 240.355f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 106.66499f, 405.335f, 240.355f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(106.66499f, 271.645f, 240.355f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 271.645f, 405.335f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        id0Var.setVisibility(0);
        id0Var.setAlpha(1.0f);
        aeb i5 = beb.i(512, 512, path);
        this.r = i5;
        if (i5 != null) {
            i5.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, eve.tj, aveVar);
        }
        id0Var.p(null, null, this.r);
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
        jq7.f(i).d(new lv0(this, str, (byte) 1));
    }

    public final void s(qw0 qw0Var) {
        if (this.b0 != null) {
            c();
            fq0 fq0Var = this.n0;
            if (fq0Var == null) {
                return;
            }
            try {
                u(qw0Var, "biometry_info_received", fq0Var.e());
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    public void setBotUser(w8d w8dVar) {
        this.b0 = w8dVar;
    }

    public void setDelegate(wv0 wv0Var) {
        this.c = wv0Var;
    }

    public void setFlickerViewColor(int i) {
        int a = pm.B(i) > 0.7f ? eve.a(0.0f, -0.15f, i) : eve.a(0.025f, 0.15f, i);
        if (this.t0 == a) {
            return;
        }
        this.t0 = a;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(a, PorterDuff.Mode.SRC_IN);
        id0 id0Var = this.s;
        id0Var.setColorFilter(porterDuffColorFilter);
        aeb aebVar = this.r;
        if (aebVar != null) {
            aebVar.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, eve.tj, this.e);
        }
        this.u0 = true;
        id0Var.invalidate();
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
        ow0 ow0Var = this.a;
        if (ow0Var != null) {
            ow0Var.setCloseListener(runnable);
        }
    }

    public void setOnVerifiedAge(ujf ujfVar) {
        this.T0 = ujfVar;
    }

    public void setOpener(ow0 ow0Var) {
        ow0 ow0Var2;
        this.z0 = ow0Var;
        if (this.s0 || (ow0Var2 = this.a) == null) {
            return;
        }
        ow0Var2.f = ow0Var;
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

    public void setWasOpenedByBot(g8g g8gVar) {
        this.J0 = g8gVar;
    }

    public void setWasOpenedByLinkIntent(boolean z) {
        this.I0 = z;
    }

    public void setWebViewProgressListener(dt2 dt2Var) {
        this.x = dt2Var;
    }

    public void setWebViewScrollListener(rw0 rw0Var) {
        this.d = rw0Var;
        ow0 ow0Var = this.a;
        if (ow0Var != null) {
            ow0Var.f(this, rw0Var);
        }
    }

    public final void u(qw0 qw0Var, String str, JSONObject jSONObject) {
        if (m(qw0Var)) {
            v(str, jSONObject);
            return;
        }
        e("notifyEvent " + str + " dropped after document change");
    }

    @Override // xue
    public final void updateColors() {
        id0 id0Var;
        int h;
        try {
            if (this.a != null && (h = h(eve.X5)) != this.G0) {
                this.G0 = h;
                this.a.setBackgroundColor(h);
            }
            if (this.u0 || (id0Var = this.s) == null) {
                return;
            }
            int i = this.t0;
            int i2 = eve.tj;
            if (i != h(i2)) {
                int h2 = h(i2);
                this.t0 = h2;
                id0Var.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                aeb aebVar = this.r;
                if (aebVar != null) {
                    aebVar.m = Integer.valueOf(this.t0);
                }
                id0Var.invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void v(String str, JSONObject jSONObject) {
        if (this.s0 && !o()) {
            e("notifyEvent " + str + " dropped for untrusted document");
            return;
        }
        e("notifyEvent " + str);
        jq7.f(this.Q).d(new lv0(this, "window.Telegram.WebView.receiveEvent('" + str + "', " + jSONObject + ");", (byte) 0));
    }

    public final void w() {
        JSONObject jSONObject;
        JSONObject u;
        try {
            u = xx0.u(this.e, true);
        } catch (Exception e) {
            xc4.g(e, true);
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

    public void I(ow0 ow0Var) {
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setKeyboardFocusable(boolean z) {
    }

    public void B(boolean z, String str) {
    }

    public void G(boolean z, boolean z2) {
    }
}
