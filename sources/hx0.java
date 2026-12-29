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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class hx0 extends FrameLayout implements ax7, rle {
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
    public t0g J0;
    public String K;
    public String K0;
    public int L;
    public final Rect L0;
    public int M;
    public int M0;
    public String N;
    public fx0 N0;
    public String O;
    public final sv0 O0;
    public String P;
    public int P0;
    public int Q;
    public int Q0;
    public boolean R;
    public long R0;
    public boolean S;
    public final int S0;
    public long T;
    public rbf T0;
    public long U;
    public boolean V;
    public boolean W;
    public dx0 a;
    public boolean a0;
    public String b;
    public k2d b0;
    public lw0 c;
    public qz6 c0;
    public gx0 d;
    public Activity d0;
    public final ule e;
    public boolean e0;
    public final TextView f;
    public String f0;
    public ze g0;
    public boolean h;
    public int h0;
    public long i0;
    public long j0;
    public yb1 k0;
    public boolean l0;
    public String m0;
    public final vf1 n;
    public qq0 n0;
    public ps0 o0;
    public ir0 p0;
    public fv0 q0;
    public tqb r;
    public fv0 r0;
    public final od0 s;
    public final boolean s0;
    public int t0;
    public boolean u0;
    public BotWebViewContainer$BotWebViewProxy v0;
    public boolean w;
    public long w0;
    public pv2 x;
    public boolean x0;
    public ValueCallback y;
    public BotWebViewContainer$WebViewProxy y0;
    public dx0 z0;

    public hx0(int i, ule uleVar, Context context, boolean z) {
        super(context);
        vf1 vf1Var = new vf1();
        this.n = vf1Var;
        int i2 = yle.xi;
        this.H = h(i2);
        int i3 = yle.Bi;
        this.I = h(i3);
        this.J = "";
        this.L = h(i2);
        this.M = h(i3);
        this.N = "";
        this.O = "";
        this.Q = t9f.w0;
        this.E0 = -1;
        this.L0 = new Rect(0, 0, 0, 0);
        this.M0 = 0;
        this.O0 = new sv0(this, (byte) 2);
        this.P0 = -1;
        this.Q0 = 0;
        int i4 = V0;
        V0 = i4 + 1;
        this.S0 = i4;
        this.s0 = z;
        this.e = uleVar;
        e("created new webview container");
        if (context instanceof Activity) {
            this.d0 = (Activity) context;
        }
        vf1Var.k = false;
        vf1Var.b(i, ex7.i2);
        od0 od0Var = new od0(this, context);
        this.s = od0Var;
        int h = h(yle.tj);
        this.t0 = h;
        od0Var.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
        od0Var.getImageReceiver().V0 = true;
        addView(od0Var, euh.e(-1, -2, 48));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setText(fj6.M0(2131752856, null));
        ane.X(textView, yle.s6, uleVar);
        textView.setTextSize(1, 15.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        int M = nm.M(16.0f);
        textView.setPadding(M, M, M, M);
        addView(textView, euh.e(-1, -2, 17));
        setFocusable(false);
    }

    public static WebResourceResponse K(String str, String str2, Map map) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(f21.x(Uri.parse(str2), "https", null, Q(nm.L0(str2, false)), null)).openConnection();
            httpURLConnection.setRequestMethod(str);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            httpURLConnection.connect();
            return new WebResourceResponse(httpURLConnection.getContentType().split(";", 2)[0], httpURLConnection.getContentEncoding(), httpURLConnection.getInputStream());
        } catch (Exception e) {
            ug4.g(e, true);
            return null;
        }
    }

    public static String Q(String str) {
        try {
            str = IDN.toASCII(str, 1);
        } catch (Exception e) {
            ug4.g(e, true);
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
        sb.append((String) mk7.w1(t9f.w0).r4.L2.g);
        return sb.toString();
    }

    public static String X(String str) {
        if (str == null) {
            return str;
        }
        if (!n(Uri.parse(str))) {
            return str;
        }
        String L0 = nm.L0(str, false);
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
        return f21.x(Uri.parse(str), "https", null, Q, null);
    }

    public static String i(String str) {
        if (str != null && !str.isEmpty()) {
            Uri parse = Uri.parse(str);
            String scheme = parse.getScheme();
            String host = parse.getHost();
            int port = parse.getPort();
            if (scheme != null && host != null) {
                StringBuilder p = nu8.p(scheme, "://", host);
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
        String L0 = nm.L0(str, false);
        if (L0 == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder(".");
        sb.append((String) mk7.w1(t9f.w0).r4.L2.g);
        return (!L0.endsWith(sb.toString()) || (str2 = (String) W0.get(L0)) == null) ? str : f21.x(Uri.parse(str), "tonsite", null, str2, null);
    }

    private void setupFlickerParams(boolean z) {
        this.w = z;
        od0 od0Var = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) od0Var.getLayoutParams();
        layoutParams.gravity = z ? 17 : 48;
        if (z) {
            int M = nm.M(100.0f);
            layoutParams.height = M;
            layoutParams.width = M;
        } else {
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        od0Var.requestLayout();
    }

    private void setupWebView(dx0 dx0Var) {
        V(dx0Var, null);
    }

    public static void t(int i, dx0 dx0Var, fx0 fx0Var, String str, JSONObject jSONObject) {
        if (dx0Var == null) {
            return;
        }
        ex7.f(i).d(new jg7(dx0Var, fx0Var, str, jSONObject, (byte) 15));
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
    public final void C(BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy, final fx0 fx0Var, String str, String str2) {
        char c;
        int i;
        yb1 yb1Var;
        final hx0 hx0Var;
        final fx0 fx0Var2;
        TextView textView;
        TextView textView2;
        TextView textView3;
        long j;
        int i2;
        k2d k2dVar;
        JSONObject c2;
        long j2;
        fv0 fv0Var;
        fv0 fv0Var2;
        fv0 fv0Var3;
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
        fv0 fv0Var4;
        fv0 fv0Var5;
        boolean z5;
        boolean z6;
        String v;
        final byte b;
        long j3;
        String str10;
        boolean z7;
        if (this.s0) {
            if (this.a == null || this.c == null) {
                e("onEventReceived " + str + ": no webview or delegate!");
                return;
            }
            if (!m(fx0Var)) {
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
            sv0 sv0Var = this.O0;
            long j4 = 1000;
            ule uleVar = this.e;
            nz0 nz0Var = null;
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
            oy0 oy0Var = null;
            switch (c4) {
                case 0:
                    if (this.b0 != null) {
                        try {
                            JSONObject c5 = j0i.c(str2);
                            String string = c5.getString("req_id");
                            String string2 = c5.getString("method");
                            String obj = c5.get("params").toString();
                            int i3 = this.Q;
                            dx0 dx0Var = this.a;
                            nsd nsdVar = new nsd();
                            nsdVar.bot = mk7.w1(i3).s1(this.b0.id);
                            nsdVar.custom_method = string2;
                            d0c d0cVar = new d0c();
                            nsdVar.params = d0cVar;
                            d0cVar.data = obj;
                            ConnectionsManager.getInstance(i3).sendRequest(nsdVar, new vv0((KeyEvent.Callback) this, (Object) string, i3, (Object) dx0Var, (Object) fx0Var, (byte) 0));
                            break;
                        } catch (Exception e) {
                            ug4.f(e);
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
                    if (this.l0 && (yb1Var = this.k0) != null) {
                        yb1Var.dismiss();
                        break;
                    }
                    break;
                case 2:
                    s(fx0Var);
                    break;
                case 3:
                    try {
                        JSONObject c6 = j0i.c(str2);
                        Uri parse = Uri.parse(c6.optString("url"));
                        String optString = c6.optString("try_browser");
                        if (mk7.w1(this.Q).P3 != null && mk7.w1(this.Q).P3.contains(parse.getScheme())) {
                            E(parse, optString, c6.optBoolean("try_instant_view"), true, false);
                            break;
                        }
                    } catch (Exception e2) {
                        ug4.f(e2);
                        return;
                    }
                    break;
                case 4:
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        if (this.p0 == null) {
                            this.p0 = ir0.c(getContext(), this.Q, this.b0.id);
                        }
                        try {
                            JSONObject c7 = j0i.c(str2);
                            String string3 = c7.getString("url");
                            String string4 = c7.getString("file_name");
                            if (this.p0.d(string3) != null) {
                                this.p0.b(string3, string4);
                                u(fx0Var, "file_download_requested", x("downloading", "status"));
                                break;
                            } else {
                                asd asdVar = new asd();
                                asdVar.bot = mk7.w1(this.Q).u1(this.b0);
                                asdVar.file_name = string4;
                                asdVar.url = string3;
                                ConnectionsManager.getInstance(this.Q).sendRequest(asdVar, new rv0((Object) this, (Object) fx0Var, (Object) string3, (Object) string4, (byte) 0));
                                break;
                            }
                        } catch (Exception e3) {
                            ug4.f(e3);
                            u(fx0Var, "file_download_requested", x("cancelled", "status"));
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
                                JSONObject c8 = j0i.c(str2);
                                String optString2 = c8.optString("title", null);
                                String string5 = c8.getString("message");
                                JSONArray jSONArray = c8.getJSONArray("buttons");
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
                                alertDialog$Builder.k(optString2);
                                alertDialog$Builder.f(string5);
                                ArrayList arrayList = new ArrayList();
                                for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                                    arrayList.add(new ex0(jSONArray.getJSONObject(i5)));
                                }
                                if (arrayList.size() <= 3) {
                                    final AtomicBoolean atomicBoolean = new AtomicBoolean();
                                    if (arrayList.size() >= 1) {
                                        final ex0 ex0Var = (ex0) arrayList.get(0);
                                        final byte b2 = 0;
                                        alertDialog$Builder.j(ex0Var.b, new re(this) { // from class: ov0
                                            public final /* synthetic */ hx0 b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // re
                                            public final void u(ze zeVar, int i6) {
                                                byte b3 = b2;
                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                ex0 ex0Var2 = ex0Var;
                                                fx0 fx0Var3 = fx0Var;
                                                hx0 hx0Var2 = this.b;
                                                switch (b3) {
                                                    case 0:
                                                        zeVar.dismiss();
                                                        try {
                                                            hx0Var2.T = System.currentTimeMillis();
                                                            hx0Var2.u(fx0Var3, "popup_closed", new JSONObject().put("button_id", ex0Var2.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e4) {
                                                            ug4.g(e4, true);
                                                            return;
                                                        }
                                                    case 1:
                                                        zeVar.dismiss();
                                                        try {
                                                            hx0Var2.T = System.currentTimeMillis();
                                                            hx0Var2.u(fx0Var3, "popup_closed", new JSONObject().put("button_id", ex0Var2.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e5) {
                                                            ug4.g(e5, true);
                                                            return;
                                                        }
                                                    default:
                                                        zeVar.dismiss();
                                                        try {
                                                            hx0Var2.T = System.currentTimeMillis();
                                                            hx0Var2.u(fx0Var3, "popup_closed", new JSONObject().put("button_id", ex0Var2.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e6) {
                                                            ug4.g(e6, true);
                                                        }
                                                }
                                            }
                                        });
                                    }
                                    if (arrayList.size() >= 2) {
                                        final ex0 ex0Var2 = (ex0) arrayList.get(1);
                                        final byte b3 = 1;
                                        alertDialog$Builder.g(ex0Var2.b, new re(this) { // from class: ov0
                                            public final /* synthetic */ hx0 b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // re
                                            public final void u(ze zeVar, int i6) {
                                                byte b32 = b3;
                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                ex0 ex0Var22 = ex0Var2;
                                                fx0 fx0Var3 = fx0Var;
                                                hx0 hx0Var2 = this.b;
                                                switch (b32) {
                                                    case 0:
                                                        zeVar.dismiss();
                                                        try {
                                                            hx0Var2.T = System.currentTimeMillis();
                                                            hx0Var2.u(fx0Var3, "popup_closed", new JSONObject().put("button_id", ex0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e4) {
                                                            ug4.g(e4, true);
                                                            return;
                                                        }
                                                    case 1:
                                                        zeVar.dismiss();
                                                        try {
                                                            hx0Var2.T = System.currentTimeMillis();
                                                            hx0Var2.u(fx0Var3, "popup_closed", new JSONObject().put("button_id", ex0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e5) {
                                                            ug4.g(e5, true);
                                                            return;
                                                        }
                                                    default:
                                                        zeVar.dismiss();
                                                        try {
                                                            hx0Var2.T = System.currentTimeMillis();
                                                            hx0Var2.u(fx0Var3, "popup_closed", new JSONObject().put("button_id", ex0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e6) {
                                                            ug4.g(e6, true);
                                                        }
                                                }
                                            }
                                        });
                                    }
                                    if (arrayList.size() == 3) {
                                        final ex0 ex0Var3 = (ex0) arrayList.get(2);
                                        final byte b4 = 2;
                                        hx0Var = this;
                                        fx0Var2 = fx0Var;
                                        alertDialog$Builder.h(ex0Var3.b, new re(hx0Var) { // from class: ov0
                                            public final /* synthetic */ hx0 b;

                                            {
                                                this.b = hx0Var;
                                            }

                                            @Override // re
                                            public final void u(ze zeVar, int i6) {
                                                byte b32 = b4;
                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                ex0 ex0Var22 = ex0Var3;
                                                fx0 fx0Var3 = fx0Var2;
                                                hx0 hx0Var2 = this.b;
                                                switch (b32) {
                                                    case 0:
                                                        zeVar.dismiss();
                                                        try {
                                                            hx0Var2.T = System.currentTimeMillis();
                                                            hx0Var2.u(fx0Var3, "popup_closed", new JSONObject().put("button_id", ex0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e4) {
                                                            ug4.g(e4, true);
                                                            return;
                                                        }
                                                    case 1:
                                                        zeVar.dismiss();
                                                        try {
                                                            hx0Var2.T = System.currentTimeMillis();
                                                            hx0Var2.u(fx0Var3, "popup_closed", new JSONObject().put("button_id", ex0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e5) {
                                                            ug4.g(e5, true);
                                                            return;
                                                        }
                                                    default:
                                                        zeVar.dismiss();
                                                        try {
                                                            hx0Var2.T = System.currentTimeMillis();
                                                            hx0Var2.u(fx0Var3, "popup_closed", new JSONObject().put("button_id", ex0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e6) {
                                                            ug4.g(e6, true);
                                                        }
                                                }
                                            }
                                        });
                                    } else {
                                        hx0Var = this;
                                        fx0Var2 = fx0Var;
                                    }
                                    alertDialog$Builder.i(new ug(hx0Var, atomicBoolean, fx0Var2, (byte) 4));
                                    hx0Var.g0 = alertDialog$Builder.o();
                                    if (arrayList.size() >= 1) {
                                        ex0 ex0Var4 = (ex0) arrayList.get(0);
                                        if (ex0Var4.c >= 0 && (textView3 = (TextView) hx0Var.g0.d(-1)) != null) {
                                            textView3.setTextColor(hx0Var.h(ex0Var4.c));
                                        }
                                    }
                                    if (arrayList.size() >= 2) {
                                        ex0 ex0Var5 = (ex0) arrayList.get(1);
                                        if (ex0Var5.c >= 0 && (textView2 = (TextView) hx0Var.g0.d(-2)) != null) {
                                            textView2.setTextColor(hx0Var.h(ex0Var5.c));
                                        }
                                    }
                                    if (arrayList.size() == 3) {
                                        ex0 ex0Var6 = (ex0) arrayList.get(2);
                                        if (ex0Var6.c >= 0 && (textView = (TextView) hx0Var.g0.d(-3)) != null) {
                                            textView.setTextColor(hx0Var.h(ex0Var6.c));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    } catch (JSONException e4) {
                        ug4.f(e4);
                        return;
                    }
                    break;
                case 6:
                    try {
                        String optString3 = j0i.c(str2).optString("slug");
                        if (this.f0 != null) {
                            D(optString3, "cancelled", true);
                            break;
                        } else {
                            this.f0 = optString3;
                            n8e n8eVar = new n8e();
                            i7c i7cVar = new i7c();
                            i7cVar.slug = optString3;
                            n8eVar.invoice = i7cVar;
                            ConnectionsManager.getInstance(this.Q).sendRequest(n8eVar, new dp0((Object) this, (Object) optString3, (Object) i7cVar, (byte) 7));
                            break;
                        }
                    } catch (JSONException e5) {
                        ug4.f(e5);
                        return;
                    }
                case 7:
                    long j5 = 0;
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        try {
                            c2 = j0i.c(str2);
                            j = Long.parseLong(c2.getString("custom_emoji_id"));
                        } catch (Exception unused) {
                        }
                        try {
                            i2 = c2.getInt("duration");
                        } catch (Exception unused2) {
                            j5 = j;
                            j = j5;
                            i2 = 0;
                            k2dVar = this.b0;
                            if (k2dVar != null) {
                            }
                        }
                        k2dVar = this.b0;
                        if (k2dVar != null) {
                            u(fx0Var, "emoji_status_failed", x("UNKNOWN_ERROR", "error"));
                            break;
                        } else {
                            pma.f(this.Q, k2dVar, j, i2, new pv0(this, fx0Var, (byte) 4));
                            break;
                        }
                    }
                    break;
                case '\b':
                    try {
                        JSONObject c9 = j0i.c(str2);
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
                        this.c.P(z8, optBoolean, trim, j2, parseColor, parseColor2, z9, z10, optString4);
                        break;
                    } catch (Exception e6) {
                        ug4.f(e6);
                        return;
                    }
                    break;
                case '\t':
                    try {
                        this.c.N(j0i.c(str2).optBoolean("need_confirmation"));
                        break;
                    } catch (JSONException e7) {
                        ug4.f(e7);
                        return;
                    }
                case '\n':
                    try {
                        if (!this.l0 && this.d0 != null) {
                            this.m0 = j0i.c(str2).optString("text");
                            this.l0 = true;
                            if (this.d0.checkSelfPermission("android.permission.CAMERA") != 0) {
                                ex7.e().a(new fw0(this, fx0Var, (byte) 0), ex7.m5);
                                this.d0.requestPermissions(new String[]{"android.permission.CAMERA"}, 5000);
                                break;
                            } else {
                                Activity activity = this.d0;
                                if (activity != null) {
                                    this.k0 = cc1.r0(activity, 3, new sw9((Object) this, (byte) 12));
                                    break;
                                }
                            }
                        }
                    } catch (JSONException e8) {
                        ug4.f(e8);
                        return;
                    }
                    break;
                case 11:
                    if (!k(4)) {
                        final int i6 = this.Q;
                        final dx0 dx0Var2 = this.a;
                        final String[] strArr = {"cancelled"};
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getContext(), uleVar);
                        alertDialog$Builder2.k(fj6.L0(2131744943));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        String r = faf.r(this.b0);
                        if (TextUtils.isEmpty(r)) {
                            spannableStringBuilder.append((CharSequence) nm.X2(fj6.L0(2131754022)));
                        } else {
                            spannableStringBuilder.append((CharSequence) nm.X2(fj6.Z(2131754019, r)));
                        }
                        boolean z11 = mk7.w1(this.Q).C0.indexOfKey(this.b0.id) >= 0;
                        if (z11) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.append((CharSequence) fj6.L0(2131754021));
                        }
                        alertDialog$Builder2.f(spannableStringBuilder);
                        final boolean z12 = z11;
                        alertDialog$Builder2.j(fj6.L0(2131744984), new re() { // from class: wv0
                            @Override // re
                            public final void u(ze zeVar, int i7) {
                                strArr[0] = null;
                                zeVar.dismiss();
                                hx0 hx0Var2 = hx0.this;
                                int i8 = hx0Var2.Q;
                                boolean z13 = z12;
                                int i9 = i6;
                                dx0 dx0Var3 = dx0Var2;
                                fx0 fx0Var3 = fx0Var;
                                if (z13) {
                                    mk7.w1(i8).y5(new ww6((Object) hx0Var2, i9, (Object) dx0Var3, (Object) fx0Var3, (byte) 8), hx0Var2.b0.id);
                                    return;
                                }
                                oha.B(i8).q0(mha.b(t9f.h(hx0Var2.Q).f(), hx0Var2.b0.id, null, null, null, null, true, 0, 0));
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("status", "sent");
                                    hx0.t(i9, dx0Var3, fx0Var3, "phone_requested", jSONObject);
                                } catch (Exception e9) {
                                    ug4.g(e9, true);
                                }
                            }
                        });
                        alertDialog$Builder2.g(fj6.L0(2131752532), new pn0((byte) 8));
                        W(4, alertDialog$Builder2.a, new xv0(strArr, i6, dx0Var2, fx0Var, (byte) 0));
                        break;
                    } else {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("status", "cancelled");
                            u(fx0Var, "phone_requested", jSONObject);
                            break;
                        } catch (Exception e9) {
                            ug4.f(e9);
                            return;
                        }
                    }
                case '\f':
                    w();
                    break;
                case '\r':
                    if (this.b0 != null) {
                        fv0 fv0Var6 = this.r0;
                        if (fv0Var6 == null) {
                            getContext();
                            int i7 = this.Q;
                            fv0 fv0Var7 = new fv0(i7, t9f.h(i7).e(), this.b0.id, true);
                            this.r0 = fv0Var7;
                            fv0Var = fv0Var7;
                        } else {
                            fv0Var = fv0Var6;
                        }
                        j(fx0Var, fv0Var, str2, "secure_storage_key_received", "secure_storage_failed");
                        break;
                    }
                    break;
                case 14:
                    if (this.o0 == null) {
                        ps0 d = ps0.d(getContext(), this.Q, this.b0.id);
                        this.o0 = d;
                        d.f.add(sv0Var);
                    }
                    this.N0 = fx0Var;
                    sv0Var.run();
                    break;
                case 15:
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        this.T = 0L;
                        e T = LaunchActivity.T();
                        if (T != null && T.getParentLayout() != null) {
                            lr5 parentLayout = T.getParentLayout();
                            T.presentFragment(ProfileActivity.m3(this.b0.id));
                            nm.k3(parentLayout, "botPermissionBiometry");
                            lw0 lw0Var = this.c;
                            if (lw0Var != null) {
                                lw0Var.j();
                                break;
                            }
                        }
                    }
                    break;
                case 16:
                    l(!((getParent() instanceof p32) && ((p32) getParent()).c), true);
                    break;
                case 17:
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        pma.a(this.Q, this.b0.id, new pv0(this, fx0Var, (byte) 0));
                        break;
                    }
                    break;
                case 18:
                    qt0 F0 = this.c.F0();
                    if (F0 == null || !F0.h()) {
                        u(fx0Var, "device_orientation_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(fx0Var, "device_orientation_stopped", null);
                        break;
                    }
                case 19:
                    if (this.b0 != null) {
                        fv0 fv0Var8 = this.q0;
                        if (fv0Var8 == null) {
                            getContext();
                            int i8 = this.Q;
                            fv0 fv0Var9 = new fv0(i8, t9f.h(i8).e(), this.b0.id, false);
                            this.q0 = fv0Var9;
                            fv0Var2 = fv0Var9;
                        } else {
                            fv0Var2 = fv0Var8;
                        }
                        T(fx0Var, fv0Var2, str2, "device_storage_key_saved", "device_storage_failed");
                        break;
                    }
                    break;
                case 20:
                    if (this.b0 != null) {
                        fv0 fv0Var10 = this.q0;
                        if (fv0Var10 == null) {
                            getContext();
                            int i9 = this.Q;
                            fv0 fv0Var11 = new fv0(i9, t9f.h(i9).e(), this.b0.id, false);
                            this.q0 = fv0Var11;
                            fv0Var3 = fv0Var11;
                        } else {
                            fv0Var3 = fv0Var10;
                        }
                        j(fx0Var, fv0Var3, str2, "device_storage_key_received", "device_storage_failed");
                        break;
                    }
                    break;
                case 21:
                    try {
                        str3 = j0i.c(str2).getString("reason");
                    } catch (Exception unused4) {
                        str3 = null;
                    }
                    c();
                    qq0 qq0Var = this.n0;
                    if (qq0Var != null) {
                        if (qq0Var.e) {
                            qq0Var.h(str3, true, null, new mq0(qq0Var, new pv0(this, fx0Var, (byte) 3), (byte) 0));
                            break;
                        } else {
                            try {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("status", "failed");
                                u(fx0Var, "biometry_auth_requested", jSONObject2);
                                break;
                            } catch (Exception e10) {
                                ug4.f(e10);
                                return;
                            }
                        }
                    }
                    break;
                case 22:
                    try {
                        z = j0i.c(str2).getBoolean("locked");
                    } catch (Exception unused5) {
                        z = false;
                    }
                    lw0 lw0Var2 = this.c;
                    if (lw0Var2 != null) {
                        lw0Var2.Z(z);
                        break;
                    }
                    break;
                case 23:
                    try {
                        JSONArray b5 = j0i.b(str2);
                        z2 = b5.optBoolean(0, true);
                        try {
                            z3 = b5.optBoolean(1, true);
                        } catch (Exception unused6) {
                            z3 = true;
                            e("allowScroll " + z2 + " " + z3);
                            if (!(getParent() instanceof p32)) {
                                return;
                            }
                        }
                    } catch (Exception unused7) {
                        z2 = true;
                    }
                    e("allowScroll " + z2 + " " + z3);
                    if (!(getParent() instanceof p32)) {
                        ((p32) getParent()).a(z2, z3);
                        break;
                    }
                case 24:
                    try {
                        JSONObject c10 = j0i.c(str2);
                        String optString5 = c10.optString("path_full");
                        boolean optBoolean2 = c10.optBoolean("force_request", false);
                        if (optString5.startsWith("/")) {
                            optString5 = optString5.substring(1);
                        }
                        E(Uri.parse("https://t.me/".concat(optString5)), null, false, true, optBoolean2);
                        break;
                    } catch (JSONException e11) {
                        ug4.f(e11);
                        return;
                    }
                case 25:
                    if (this.b0 != null) {
                        fv0 fv0Var12 = this.r0;
                        if (fv0Var12 == null) {
                            getContext();
                            int i10 = this.Q;
                            fv0 fv0Var13 = new fv0(i10, t9f.h(i10).e(), this.b0.id, true);
                            this.r0 = fv0Var13;
                            fv0Var12 = fv0Var13;
                        }
                        P(fx0Var, fv0Var12, str2);
                        break;
                    }
                    break;
                case 26:
                    if (System.currentTimeMillis() - this.T <= 10000 && System.currentTimeMillis() - this.U >= 2000) {
                        this.T = 0L;
                        this.U = System.currentTimeMillis();
                        try {
                            c3 = j0i.c(str2);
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
                                        ug4.f(e);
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
                            ug4.f(e);
                            str7 = null;
                            str8 = str4;
                            if (str8 != null) {
                                return;
                            }
                        }
                        str8 = str4;
                        if (str8 != null) {
                            if (mk7.w1(this.Q).p5()) {
                                ze zeVar = new ze(this.d0);
                                new HttpGetFileTask(new yv0(this, zeVar, str5, str6, str7, (byte) 1), null).execute(str8);
                                zeVar.r(250L);
                                break;
                            } else {
                                new dv8((e) new hw0(this), 14, true).show();
                                break;
                            }
                        }
                    }
                    break;
                case 27:
                    if (this.b0 != null) {
                        if (this.o0 == null) {
                            ps0 d2 = ps0.d(getContext(), this.Q, this.b0.id);
                            this.o0 = d2;
                            d2.f.add(sv0Var);
                        }
                        this.N0 = fx0Var;
                        boolean f = this.o0.f();
                        ps0 ps0Var = this.o0;
                        if (f) {
                            ps0Var.i(new qv0(this, fx0Var, (byte) 0));
                            break;
                        } else {
                            ps0Var.h(new pv0(this, fx0Var, (byte) 1));
                            break;
                        }
                    }
                    break;
                case 28:
                    qt0 F02 = this.c.F0();
                    try {
                        j4 = j0i.c(str2).getLong("refresh_rate");
                    } catch (Exception unused8) {
                    }
                    long k = Utilities.k(j4, 1000L, 20L);
                    if (F02 == null || !F02.d(k)) {
                        u(fx0Var, "gyroscope_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(fx0Var, "gyroscope_started", null);
                        break;
                    }
                    break;
                case 29:
                    try {
                        z4 = j0i.c(str2).optBoolean("return_back");
                    } catch (Exception e16) {
                        ug4.f(e16);
                        z4 = false;
                    }
                    this.c.y0();
                    if (z4) {
                        if (this.I0 && LaunchActivity.N1 != null) {
                            Activity X = nm.X(getContext());
                            if (X == null) {
                                X = LaunchActivity.N1;
                            }
                            if (X != null && !X.isFinishing()) {
                                X.moveTaskToBack(true);
                                break;
                            }
                        } else if (this.J0 != null && (launchActivity = LaunchActivity.N1) != null && launchActivity.P() != null) {
                            oz0 P = LaunchActivity.N1.P();
                            ArrayList<nz0> tabs = P.getTabs();
                            int i11 = 0;
                            while (true) {
                                if (i11 < tabs.size()) {
                                    nz0 nz0Var2 = tabs.get(i11);
                                    if (!this.J0.equals(nz0Var2.a) || nz0Var2.b == this.a) {
                                        i11++;
                                    } else {
                                        nz0Var = nz0Var2;
                                    }
                                }
                            }
                            if (nz0Var != null) {
                                P.e(nz0Var);
                                break;
                            }
                        }
                    }
                    break;
                case ex7.S /* 30 */:
                    S(this.a.getUrl(), true);
                    break;
                case 31:
                    try {
                        String string6 = j0i.c(str2).getString("req_id");
                        if (!this.c.x() || System.currentTimeMillis() - this.T > 10000) {
                            u(fx0Var, "clipboard_text_received", new JSONObject().put("req_id", string6));
                            break;
                        } else {
                            CharSequence text = ((ClipboardManager) getContext().getSystemService("clipboard")).getText();
                            u(fx0Var, "clipboard_text_received", new JSONObject().put("req_id", string6).put("data", text != null ? text.toString() : ""));
                            break;
                        }
                    } catch (JSONException e17) {
                        ug4.f(e17);
                        return;
                    }
                    break;
                case ' ':
                    Activity X2 = nm.X(getContext());
                    if (X2 == null) {
                        X2 = LaunchActivity.N1;
                    }
                    if (X2 != null) {
                        nm.x1(X2.getCurrentFocus());
                        break;
                    }
                    break;
                case '!':
                    qt0 F03 = this.c.F0();
                    if (F03 == null || !F03.g()) {
                        u(fx0Var, "gyroscope_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(fx0Var, "gyroscope_stopped", null);
                        break;
                    }
                    break;
                case '\"':
                    if (this.b0 != null) {
                        fv0 fv0Var14 = this.r0;
                        if (fv0Var14 == null) {
                            getContext();
                            int i12 = this.Q;
                            fv0 fv0Var15 = new fv0(i12, t9f.h(i12).e(), this.b0.id, true);
                            this.r0 = fv0Var15;
                            fv0Var4 = fv0Var15;
                        } else {
                            fv0Var4 = fv0Var14;
                        }
                        b(fx0Var, fv0Var4, str2, "secure_storage_cleared", "secure_storage_cleared");
                        break;
                    }
                    break;
                case '#':
                    if (this.b0 != null) {
                        fv0 fv0Var16 = this.q0;
                        if (fv0Var16 == null) {
                            getContext();
                            int i13 = this.Q;
                            fv0Var5 = new fv0(i13, t9f.h(i13).e(), this.b0.id, false);
                            this.q0 = fv0Var5;
                        } else {
                            fv0Var5 = fv0Var16;
                        }
                        b(fx0Var, fv0Var5, str2, "device_storage_cleared", "device_storage_failed");
                        break;
                    }
                    break;
                case '$':
                    qt0 F04 = this.c.F0();
                    try {
                        j4 = j0i.c(str2).getLong("refresh_rate");
                    } catch (Exception unused9) {
                    }
                    long k2 = Utilities.k(j4, 1000L, 20L);
                    if (F04 == null || !F04.c(k2)) {
                        u(fx0Var, "accelerometer_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(fx0Var, "accelerometer_started", null);
                        break;
                    }
                case '%':
                    qt0 F05 = this.c.F0();
                    if (F05 == null || !F05.f()) {
                        u(fx0Var, "accelerometer_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(fx0Var, "accelerometer_stopped", null);
                        break;
                    }
                case '&':
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        try {
                            String string7 = j0i.c(str2).getString("id");
                            if (TextUtils.isEmpty(string7)) {
                                u(fx0Var, "prepared_message_failed", x("MESSAGE_EXPIRED", "error"));
                                break;
                            } else {
                                du0.V0(getContext(), this.Q, this.b0.id, string7, this.e, new sv0(this, (byte) 0), new p((Object) this, (Object) fx0Var, (Object) botWebViewContainer$BotWebViewProxy, (byte) 4));
                                break;
                            }
                        } catch (Exception e18) {
                            ug4.f(e18);
                            u(fx0Var, "prepared_message_failed", x("MESSAGE_EXPIRED", "error"));
                            return;
                        }
                    }
                    break;
                case '\'':
                    try {
                        this.c.p(j0i.c(str2).optString("data"));
                        break;
                    } catch (JSONException e19) {
                        ug4.f(e19);
                        return;
                    }
                case '(':
                    M(this.M0, true);
                    break;
                case ')':
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        zz6.e0(this.Q);
                        long j6 = this.b0.id;
                        boolean z13 = zz6.i2;
                        if (zz6.C0(z13 ? 1 : 0, j6)) {
                            u(fx0Var, "home_screen_added", null);
                            break;
                        } else {
                            zz6.e0(this.Q).A0(this.b0.id, z13 ? 1 : 0, new qv0(this, fx0Var, (byte) 2));
                            break;
                        }
                    }
                    break;
                case '*':
                    try {
                        z5 = true;
                        try {
                            z6 = j0i.c(str2).optBoolean("blur", true);
                        } catch (Exception unused10) {
                            z6 = z5;
                            v = this.c.v(z5, z6);
                            if (v != null) {
                            }
                        }
                    } catch (Exception unused11) {
                        z5 = true;
                    }
                    v = this.c.v(z5, z6);
                    if (v != null) {
                        u(fx0Var, "fullscreen_changed", y("is_fullscreen", Boolean.TRUE, "blur_enabled", Boolean.valueOf(z6)));
                        break;
                    } else {
                        u(fx0Var, "fullscreen_failed", x(v, "error"));
                        break;
                    }
                case '+':
                    try {
                        JSONObject c11 = j0i.c(str2);
                        ArrayList arrayList2 = new ArrayList();
                        JSONArray jSONArray2 = c11.getJSONArray("chat_types");
                        for (int i14 = 0; i14 < jSONArray2.length(); i14++) {
                            arrayList2.add(jSONArray2.getString(i14));
                        }
                        this.c.u(this.b0, c11.getString("query"), arrayList2);
                        break;
                    } catch (JSONException e20) {
                        ug4.f(e20);
                        return;
                    }
                case ',':
                    if (this.b0 != null) {
                        fv0 fv0Var17 = this.r0;
                        if (fv0Var17 == null) {
                            getContext();
                            int i15 = this.Q;
                            fv0 fv0Var18 = new fv0(i15, t9f.h(i15).e(), this.b0.id, true);
                            this.r0 = fv0Var18;
                            fv0Var17 = fv0Var18;
                        }
                        T(fx0Var, fv0Var17, str2, "secure_storage_key_saved", "secure_storage_failed");
                        break;
                    }
                    break;
                case '-':
                    String v2 = this.c.v(false, true);
                    if (v2 == null) {
                        u(fx0Var, "fullscreen_changed", x(Boolean.FALSE, "is_fullscreen"));
                        break;
                    } else {
                        u(fx0Var, "fullscreen_failed", x(v2, "error"));
                        break;
                    }
                case '.':
                    if (this.T0 != null) {
                        try {
                            JSONObject c12 = j0i.c(str2);
                            final boolean z14 = c12.getBoolean("passed");
                            final double d3 = c12.getDouble("age");
                            final String optString6 = c12.optString("gender");
                            final double optDouble = c12.optDouble("genderProbability");
                            nm.h3(new Runnable() { // from class: tv0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    hx0.this.T0.a(Boolean.valueOf(z14), Double.valueOf(d3), optString6, Double.valueOf(optDouble));
                                }
                            });
                            break;
                        } catch (Exception e21) {
                            ug4.f(e21);
                            return;
                        }
                    }
                    break;
                case '/':
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        this.T = 0L;
                        e T2 = LaunchActivity.T();
                        if (T2 != null && T2.getParentLayout() != null) {
                            lr5 parentLayout2 = T2.getParentLayout();
                            T2.presentFragment(ProfileActivity.m3(this.b0.id));
                            nm.k3(parentLayout2, "botPermissionLocation");
                            lw0 lw0Var3 = this.c;
                            if (lw0Var3 != null) {
                                lw0Var3.j();
                                break;
                            }
                        }
                    }
                    break;
                case '0':
                    try {
                        boolean optBoolean3 = j0i.c(str2).optBoolean("is_visible");
                        if (optBoolean3 != this.V) {
                            this.V = optBoolean3;
                            this.c.z(optBoolean3);
                            break;
                        }
                    } catch (JSONException e22) {
                        ug4.f(e22);
                        return;
                    }
                    break;
                case '1':
                    try {
                        charSequence = j0i.c(str2).getString("reason");
                    } catch (Exception unused12) {
                    }
                    c();
                    qq0 qq0Var2 = this.n0;
                    if (qq0Var2 != null) {
                        boolean z15 = qq0Var2.f;
                        if (z15) {
                            s(fx0Var);
                            break;
                        } else if (qq0Var2.e) {
                            if (!z15) {
                                qq0Var2.f = true;
                                qq0Var2.i();
                            }
                            s(fx0Var);
                            break;
                        } else {
                            final Runnable[] runnableArr = {new j20(this, fx0Var, (byte) 21)};
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getContext(), uleVar);
                            if (TextUtils.isEmpty(charSequence)) {
                                alertDialog$Builder3.k(fj6.L0(2131753096));
                                b = 0;
                                alertDialog$Builder3.f(nm.X2(fj6.Z(2131753097, faf.r(this.b0))));
                            } else {
                                b = 0;
                                alertDialog$Builder3.k(nm.X2(fj6.Z(2131753097, faf.r(this.b0))));
                                alertDialog$Builder3.f(charSequence);
                            }
                            alertDialog$Builder3.j(fj6.L0(2131754237), new re(this) { // from class: zv0
                                public final /* synthetic */ hx0 b;

                                {
                                    this.b = this;
                                }

                                @Override // re
                                public final void u(ze zeVar2, int i16) {
                                    byte b6 = b;
                                    fx0 fx0Var3 = fx0Var;
                                    Runnable[] runnableArr2 = runnableArr;
                                    hx0 hx0Var2 = this.b;
                                    byte b7 = 0;
                                    switch (b6) {
                                        case 0:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            qq0 qq0Var3 = hx0Var2.n0;
                                            qq0Var3.f = true;
                                            qq0Var3.i();
                                            qq0 qq0Var4 = hx0Var2.n0;
                                            pv0 pv0Var = new pv0(hx0Var2, fx0Var3, (byte) 2);
                                            qq0Var4.getClass();
                                            qq0Var4.h(null, true, null, new mq0(qq0Var4, pv0Var, b7));
                                            break;
                                        default:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            qq0 qq0Var5 = hx0Var2.n0;
                                            qq0Var5.f = true;
                                            qq0Var5.d = true;
                                            qq0Var5.i();
                                            hx0Var2.s(fx0Var3);
                                            break;
                                    }
                                }
                            });
                            final byte b6 = 1;
                            alertDialog$Builder3.g(fj6.L0(2131752532), new re(this) { // from class: zv0
                                public final /* synthetic */ hx0 b;

                                {
                                    this.b = this;
                                }

                                @Override // re
                                public final void u(ze zeVar2, int i16) {
                                    byte b62 = b6;
                                    fx0 fx0Var3 = fx0Var;
                                    Runnable[] runnableArr2 = runnableArr;
                                    hx0 hx0Var2 = this.b;
                                    byte b7 = 0;
                                    switch (b62) {
                                        case 0:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            qq0 qq0Var3 = hx0Var2.n0;
                                            qq0Var3.f = true;
                                            qq0Var3.i();
                                            qq0 qq0Var4 = hx0Var2.n0;
                                            pv0 pv0Var = new pv0(hx0Var2, fx0Var3, (byte) 2);
                                            qq0Var4.getClass();
                                            qq0Var4.h(null, true, null, new mq0(qq0Var4, pv0Var, b7));
                                            break;
                                        default:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            qq0 qq0Var5 = hx0Var2.n0;
                                            qq0Var5.f = true;
                                            qq0Var5.d = true;
                                            qq0Var5.i();
                                            hx0Var2.s(fx0Var3);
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
                        JSONObject c13 = j0i.c(str2);
                        String optString7 = c13.optString(TeXSymbolParser.TYPE_ATTR);
                        int hashCode = optString7.hashCode();
                        if (hashCode == -1184809658) {
                            if (optString7.equals("impact")) {
                                String optString8 = c13.optString("impact_style");
                                switch (optString8.hashCode()) {
                                    case -1078030475:
                                        if (optString8.equals("medium")) {
                                            oy0Var = oy0.f;
                                            break;
                                        }
                                        break;
                                    case 3535914:
                                        if (optString8.equals("soft")) {
                                            oy0Var = oy0.r;
                                            break;
                                        }
                                        break;
                                    case 99152071:
                                        if (optString8.equals("heavy")) {
                                            oy0Var = oy0.h;
                                            break;
                                        }
                                        break;
                                    case 102970646:
                                        if (optString8.equals("light")) {
                                            oy0Var = oy0.e;
                                            break;
                                        }
                                        break;
                                    case 108511787:
                                        if (optString8.equals("rigid")) {
                                            oy0Var = oy0.n;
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
                                            oy0Var = oy0.x;
                                        }
                                    } else if (optString9.equals("error")) {
                                        oy0Var = oy0.s;
                                    }
                                } else if (optString9.equals("success")) {
                                    oy0Var = oy0.w;
                                }
                            }
                        } else if (optString7.equals("selection_change")) {
                            oy0Var = oy0.y;
                        }
                        if (oy0Var != null) {
                            oy0Var.a();
                            break;
                        }
                    } catch (Exception e23) {
                        ug4.f(e23);
                        return;
                    }
                    break;
                case ex7.n0 /* 51 */:
                    try {
                        JSONObject c14 = j0i.c(str2);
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
                        this.c.h0(z16, optBoolean4, trim2, j3, parseColor3, parseColor4, z17, z18);
                        break;
                    } catch (Exception e24) {
                        ug4.f(e24);
                        return;
                    }
                case ex7.o0 /* 52 */:
                    try {
                        this.c.w0(j0i.c(str2).optBoolean("allow_vertical_swipe"));
                        break;
                    } catch (JSONException e25) {
                        ug4.f(e25);
                        return;
                    }
                case ex7.p0 /* 53 */:
                    try {
                        boolean optBoolean5 = j0i.c(str2).optBoolean("is_visible");
                        if (optBoolean5 != this.W) {
                            this.W = optBoolean5;
                            this.c.k0(optBoolean5);
                            break;
                        }
                    } catch (JSONException e26) {
                        ug4.f(e26);
                        return;
                    }
                    break;
                case ex7.q0 /* 54 */:
                    if (this.b0 == null || Build.VERSION.SDK_INT < 26) {
                        str10 = "unsupported";
                    } else {
                        zz6.e0(this.Q);
                        str10 = zz6.C0(zz6.i2 ? 1 : 0, this.b0.id) ? "added" : "missed";
                    }
                    u(fx0Var, "home_screen_checked", x(str10, "status"));
                    break;
                case ex7.r0 /* 55 */:
                    try {
                        str11 = j0i.c(str2).optString("req_id");
                    } catch (Exception e27) {
                        ug4.f(e27);
                    }
                    if (str11 != null) {
                        msd msdVar = new msd();
                        msdVar.bot = mk7.w1(this.Q).u1(this.b0);
                        msdVar.webapp_req_id = str11;
                        byte b7 = 0;
                        ConnectionsManager.getInstance(this.Q).sendRequestTyped(msdVar, new lc(b7), new uv0(this, fx0Var, str11, b7));
                        break;
                    }
                    break;
                case '8':
                    qt0 F06 = this.c.F0();
                    try {
                        JSONObject c15 = j0i.c(str2);
                        j4 = c15.getLong("refresh_rate");
                        z7 = c15.optBoolean("need_absolute", false);
                    } catch (Exception unused14) {
                        z7 = false;
                    }
                    long k3 = Utilities.k(j4, 1000L, 20L);
                    if (F06 == null || !F06.e(k3, z7)) {
                        u(fx0Var, "device_orientation_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(fx0Var, "device_orientation_started", null);
                        break;
                    }
                case ex7.t0 /* 57 */:
                    try {
                        JSONObject c16 = j0i.c(str2);
                        String string8 = c16.getString("token");
                        try {
                            str12 = c16.getString("reason");
                        } catch (Exception unused15) {
                        }
                        c();
                        qq0 qq0Var3 = this.n0;
                        if (qq0Var3 != null) {
                            if (qq0Var3.e) {
                                qq0Var3.j(str12, string8, new xi7(this, string8, fx0Var, (byte) 7));
                                break;
                            } else {
                                try {
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put("status", "failed");
                                    u(fx0Var, "biometry_token_updated", jSONObject3);
                                    break;
                                } catch (Exception e28) {
                                    ug4.f(e28);
                                    return;
                                }
                            }
                        }
                    } catch (Exception e29) {
                        ug4.f(e29);
                        if (e29 instanceof JSONException) {
                            g("JSON Parse error");
                            return;
                        } else {
                            Y(null);
                            return;
                        }
                    }
                    break;
                case ex7.u0 /* 58 */:
                    try {
                        String optString10 = j0i.c(str2).optString("color", null);
                        boolean isEmpty = TextUtils.isEmpty(optString10);
                        int u0 = isEmpty ? yle.u0(yle.U6, uleVar) : Color.parseColor(optString10);
                        lw0 lw0Var4 = this.c;
                        if (lw0Var4 != null) {
                            if (isEmpty) {
                                lw0Var4.v0(u0);
                                break;
                            } else {
                                lw0Var4.i0(u0);
                                break;
                            }
                        }
                    } catch (Exception e30) {
                        ug4.f(e30);
                        return;
                    }
                    break;
                case ex7.v0 /* 59 */:
                    try {
                        JSONObject c17 = j0i.c(str2);
                        String optString11 = c17.optString("color", null);
                        if (TextUtils.isEmpty(optString11)) {
                            String optString12 = c17.optString("color_key");
                            int hashCode3 = optString12.hashCode();
                            if (hashCode3 != -1265068311) {
                                if (hashCode3 == -210781868 && optString12.equals("secondary_bg_color")) {
                                    i = yle.U6;
                                }
                                i = -1;
                            } else {
                                if (optString12.equals("bg_color")) {
                                    i = yle.X5;
                                }
                                i = -1;
                            }
                            if (i >= 0) {
                                this.c.l0(i, yle.u0(i, uleVar), false);
                                break;
                            }
                        } else {
                            int parseColor5 = Color.parseColor(optString11);
                            if (parseColor5 != 0) {
                                this.c.l0(-1, parseColor5, true);
                                break;
                            }
                        }
                    } catch (Exception e31) {
                        ug4.f(e31);
                        return;
                    }
                    break;
                case ex7.w0 /* 60 */:
                    N(this.L0, true);
                    break;
                case ex7.x0 /* 61 */:
                    try {
                        this.c.Q(Color.parseColor(j0i.c(str2).optString("color", "#ffffff")) | (-16777216));
                        break;
                    } catch (Exception e32) {
                        ug4.f(e32);
                        return;
                    }
                case ex7.y0 /* 62 */:
                    if (!k(3)) {
                        int i16 = this.Q;
                        dx0 dx0Var3 = this.a;
                        zrd zrdVar = new zrd();
                        zrdVar.bot = mk7.w1(this.Q).u1(this.b0);
                        ConnectionsManager.getInstance(this.Q).sendRequest(zrdVar, new vi((Object) this, i16, (Object) dx0Var3, (Object) fx0Var, (byte) 2));
                        break;
                    } else {
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("status", "cancelled");
                            u(fx0Var, "write_access_requested", jSONObject4);
                            break;
                        } catch (Exception e33) {
                            ug4.f(e33);
                            return;
                        }
                    }
                case ex7.z0 /* 63 */:
                    this.c.j0();
                    break;
                default:
                    ug4.b("unknown webapp event ".concat(str));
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
            ug4.b("invoice_closed " + jSONObject);
            if (z || !Objects.equals(this.f0, str)) {
                return;
            }
            this.f0 = null;
        } catch (JSONException e) {
            ug4.g(e, true);
        }
    }

    public final void E(Uri uri, String str, boolean z, boolean z2, boolean z3) {
        if (System.currentTimeMillis() - this.T <= 10000 || !z2) {
            this.T = 0L;
            boolean[] zArr = {false};
            if (f21.g(uri, false, zArr) && !zArr[0] && this.c != null) {
                setKeyboardFocusable(false);
            }
            f21.t(getContext(), uri, true, z, false, null, str, false, true, z3, false);
        }
    }

    public abstract void H(dx0 dx0Var);

    public final void J() {
        e("preserveWebView");
        this.F0 = true;
        if (this.s0) {
            v("visibility_changed", x(Boolean.FALSE, "is_visible"));
            this.w0++;
        }
        dx0 dx0Var = this.a;
        if (dx0Var != null) {
            dx0Var.f(null, null);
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

    public final void L(int i, dx0 dx0Var, Object obj, String str, boolean z) {
        this.Q = i;
        this.F0 = false;
        boolean z2 = this.s0;
        if (z2) {
            this.w0++;
            this.x0 = z;
            this.K0 = z ? i(str) : null;
        }
        V(dx0Var, obj);
        if (z2) {
            v("visibility_changed", x(Boolean.TRUE, "is_visible"));
        }
    }

    public final void M(int i, boolean z) {
        if (z || i != this.M0) {
            v("content_safe_area_changed", z("left", 0, "top", Float.valueOf(i / nm.p), "right", 0, "bottom", 0));
            this.M0 = i;
        }
    }

    public final void N(Rect rect, boolean z) {
        if (rect != null) {
            Rect rect2 = this.L0;
            if (z || !rect2.equals(rect)) {
                v("safe_area_changed", z("left", Float.valueOf(rect.left / nm.p), "top", Float.valueOf(rect.top / nm.p), "right", Float.valueOf(rect.right / nm.p), "bottom", Float.valueOf(rect.bottom / nm.p)));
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
            ug4.g(e, true);
        }
    }

    public final void P(fx0 fx0Var, fv0 fv0Var, String str) {
        if (fv0Var == null || this.b0 == null) {
            return;
        }
        boolean z = true;
        try {
            JSONObject c = j0i.c(str);
            String string = c.getString("req_id");
            try {
                String optString = c.optString("key");
                if (optString == null) {
                    u(fx0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                    return;
                }
                try {
                    ArrayList h = fv0Var.h(optString);
                    if (h.isEmpty()) {
                        u(fx0Var, "secure_storage_failed", y("req_id", string, "error", "RESTORE_UNAVAILABLE"));
                        return;
                    }
                    Context context = getContext();
                    yv0 yv0Var = new yv0(this, fx0Var, string, fv0Var, optString);
                    e T = LaunchActivity.T();
                    ule resourceProvider = T != null ? T.getResourceProvider() : null;
                    String[] strArr = new String[1];
                    boolean[] zArr = new boolean[1];
                    dz0 h2 = y69.h(1, resourceProvider, context, false);
                    LinearLayout j = y69.j(context, 1);
                    cg0 cg0Var = new cg0(context);
                    k2d b2 = mk7.w1(fv0Var.a).b2(Long.valueOf(fv0Var.b));
                    sd0 sd0Var = new sd0((ule) null);
                    sd0Var.p(b2);
                    cg0Var.g(b2, sd0Var);
                    j.addView(cg0Var, euh.t(80, 80, 49, 0, 21, 0, 13));
                    int i = yle.A6;
                    TextView b = s3i.b(context, 20.0f, i, true, null);
                    b.setText(fj6.M0(2131752933, null));
                    b.setGravity(17);
                    j.addView(b, euh.t(-1, -2, 7, 32, 0, 32, 10));
                    TextView b3 = s3i.b(context, 14.0f, i, false, null);
                    y69.q(null, null, 2131752934, new Object[]{gj3.G(null, null, b2)}, b3);
                    b3.setGravity(17);
                    j.addView(b3, euh.t(-1, -2, 7, 32, 0, 32, 19));
                    fje fjeVar = new fje(context, resourceProvider);
                    int i2 = -1;
                    ColorDrawable colorDrawable = new ColorDrawable(-1);
                    fjeVar.setBackground(new wo2(colorDrawable, yle.X0(context, R.drawable.greydivider, yle.u0(yle.V6, resourceProvider))));
                    ane.x(fjeVar, colorDrawable, yle.U6, resourceProvider, PorterDuff.Mode.SRC_IN);
                    fjeVar.setFixedSize(12);
                    j.addView(fjeVar, euh.t(-1, 12, 7, 0, 0, 0, 0));
                    bm5 bm5Var = new bm5(context, resourceProvider);
                    bm5Var.setText(fj6.M0(2131752935, null));
                    j.addView(bm5Var, euh.t(-1, -2, 7, 0, 0, 0, 0));
                    w61 w61Var = new w61(resourceProvider, context, true);
                    ArrayList arrayList = new ArrayList();
                    int i3 = 0;
                    while (i3 < h.size()) {
                        ev0 ev0Var = (ev0) h.get(i3);
                        boolean z2 = z;
                        dv0 dv0Var = new dv0(ev0Var, i3 < h.size() + (-1) ? z2 : false, context);
                        int i4 = yle.c6;
                        yv0 yv0Var2 = yv0Var;
                        qw9 d0 = yle.d0(yle.u0(i4, resourceProvider), 2, i2);
                        wme M = ane.M(i4);
                        dv0Var.setBackground(d0);
                        ane.j(dv0Var, d0, null, M, resourceProvider);
                        int i5 = i2;
                        dv0Var.setOnClickListener(new th((Object) strArr, (Object) ev0Var, (Object) arrayList, (Object) w61Var, (byte) 5));
                        j.addView(dv0Var, euh.o(i5, 56));
                        arrayList.add(dv0Var);
                        i3++;
                        yv0Var = yv0Var2;
                        i2 = i5;
                        z = z2;
                    }
                    yv0 yv0Var3 = yv0Var;
                    w61Var.i(fj6.M0(2131752937, null), false, z);
                    w61Var.setEnabled(strArr[0] != null);
                    j.addView(w61Var, euh.t(-1, 48, 7, 8, 8, 8, 4));
                    h2.Q = j;
                    h2.F(yle.b5);
                    w61Var.setOnClickListener(new th((Object) zArr, (Object) yv0Var3, (Object) strArr, (Object) h2, (byte) 6));
                    h2.setOnDismissListener(new yg(zArr, yv0Var3, (byte) 6));
                    h2.show();
                } catch (Exception e) {
                    u(fx0Var, "secure_storage_failed", y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception unused) {
                u(fx0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    public final void R(String[] strArr, pv2 pv2Var) {
        for (String str : strArr) {
            if (getContext().checkSelfPermission(str) != 0) {
                this.c0 = new qz6((Object) this, (Object) pv2Var, (Object) strArr, (byte) 29);
                Activity activity = this.d0;
                if (activity != null) {
                    activity.requestPermissions(strArr, 4000);
                    return;
                }
                return;
            }
        }
        pv2Var.accept(Boolean.TRUE);
    }

    public void S(String str, boolean z) {
        dx0 dx0Var = this.a;
        boolean z2 = dx0Var == null || !dx0Var.canGoBack();
        dx0 dx0Var2 = this.a;
        G(z2, dx0Var2 == null || !dx0Var2.canGoForward());
        dx0 dx0Var3 = this.a;
        if (dx0Var3 != null) {
            dx0Var3.b = true;
        }
        if (this.R) {
            e("setPageLoaded: already loaded");
            return;
        }
        od0 od0Var = this.s;
        if (!z || dx0Var3 == null || od0Var == null) {
            if (dx0Var3 != null) {
                dx0Var3.setAlpha(1.0f);
            }
            if (od0Var != null) {
                od0Var.setAlpha(0.0f);
                od0Var.setVisibility(8);
            }
        } else {
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.a, (Property<dx0, Float>) property, 1.0f), ObjectAnimator.ofFloat(od0Var, (Property<od0, Float>) property, 0.0f));
            animatorSet.addListener(new g0(this, (byte) 27));
            animatorSet.start();
        }
        this.b = str;
        e("setPageLoaded: isPageLoaded = true!");
        this.R = true;
        this.c.getClass();
    }

    public final void T(fx0 fx0Var, fv0 fv0Var, String str, String str2, String str3) {
        if (fv0Var == null || this.b0 == null) {
            return;
        }
        try {
            JSONObject c = j0i.c(str);
            String string = c.getString("req_id");
            try {
                String optString = c.optString("key");
                if (optString == null) {
                    u(fx0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                    return;
                }
                try {
                    try {
                        fv0Var.n(optString, c.optString("value"));
                        u(fx0Var, str2, x(string, "req_id"));
                    } catch (RuntimeException e) {
                        u(fx0Var, str3, y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused) {
                    u(fx0Var, str3, y("req_id", string, "error", "VALUE_INVALID"));
                }
            } catch (Exception unused2) {
                u(fx0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    public final void U() {
        dx0 dx0Var = this.a;
        if (dx0Var == null || !this.s0) {
            return;
        }
        dx0Var.removeJavascriptInterface("TelegramWebviewProxy");
        if (!p0g.a("WEB_MESSAGE_LISTENER")) {
            e("Bot WebMessageListener is unsupported; native bridge disabled");
            return;
        }
        Set singleton = Collections.singleton("*");
        dx0 dx0Var2 = this.a;
        if (!dx0Var2.V) {
            m0g.a(dx0Var2, "TelegramWebviewProxyMessage", singleton, new ag0(dx0Var2, (byte) 16));
            this.a.V = true;
        }
        if (p0g.a("DOCUMENT_START_SCRIPT")) {
            dx0 dx0Var3 = this.a;
            if (dx0Var3.W == null) {
                boolean z = m0g.a;
                if (!p0g.d.b()) {
                    xwf.c("This method is not supported by the current version of the framework and the current WebView APK");
                    return;
                }
                r0g c = m0g.c(dx0Var3);
                dx0Var3.W = new v87(f01.a(ScriptHandlerBoundaryInterface.class, c.a.addDocumentStartJavaScript("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};", (String[]) singleton.toArray(new String[0]))), (byte) 22);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(32:0|1|(1:3)|(1:5)|6|(2:7|8)|(3:10|(1:12)(1:93)|(23:14|15|(3:17|(1:21)|22)(1:91)|23|(1:25)(1:90)|26|(1:28)|29|(2:31|(1:33))|34|(1:36)|37|38|(5:40|(1:42)(1:(1:51)(1:52))|43|(2:45|(1:47)(1:48))|49)|53|54|(1:58)|59|(1:63)|64|(5:66|(1:68)|69|(1:71)|72)(5:76|(1:78)|79|(1:81)(1:(1:84))|82)|73|74))|94|15|(0)(0)|23|(0)(0)|26|(0)|29|(0)|34|(0)|37|38|(0)|53|54|(8:56|58|59|(2:61|63)|64|(0)(0)|73|74)|85|58|59|(0)|64|(0)(0)|73|74) */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ad, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ae, code lost:
    
        ug4.g(r0, true);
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
    public final void V(dx0 dx0Var, Object obj) {
        dx0 dx0Var2;
        WebSettings settings;
        File file;
        k2d k2dVar;
        boolean z;
        String str = "";
        dx0 dx0Var3 = this.a;
        if (dx0Var3 != null) {
            dx0Var3.destroy();
            removeView(this.a);
        }
        if (dx0Var != null) {
            nm.F2(dx0Var);
        }
        try {
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (apa.F0) {
            if (!(this.T0 != null)) {
                z = true;
                WebView.setWebContentsDebuggingEnabled(z);
                if (dx0Var != null) {
                    Context context = getContext();
                    boolean z2 = this.s0;
                    long j = 0;
                    if (z2 && (k2dVar = this.b0) != null) {
                        j = k2dVar.id;
                    }
                    dx0Var2 = new dx0(context, z2, j);
                } else {
                    dx0Var2 = dx0Var;
                }
                this.a = dx0Var2;
                if (this.s0) {
                    CookieManager cookieManager = CookieManager.getInstance();
                    cookieManager.setAcceptCookie(true);
                    cookieManager.setAcceptThirdPartyCookies(this.a, true);
                    CookieManager.getInstance().flush();
                    this.a.f = this.z0;
                } else {
                    dx0Var2.setBackgroundColor(h(yle.X5));
                }
                if (!mk7.w1(this.Q).r4.X1.f) {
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
                    int o = apa.o();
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
                if (dx0Var == null && this.s0) {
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
                        dx0 dx0Var4 = this.a;
                        BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy2 = new BotWebViewContainer$WebViewProxy(dx0Var4, this);
                        this.y0 = botWebViewContainer$WebViewProxy2;
                        dx0Var4.addJavascriptInterface(botWebViewContainer$WebViewProxy2, "TelegramWebviewProxy");
                    } else if (dx0Var == null) {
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
        if (dx0Var != null) {
        }
        this.a = dx0Var2;
        if (this.s0) {
        }
        if (!mk7.w1(this.Q).r4.X1.f) {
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
            if (dx0Var == null) {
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
        if (dx0Var == null) {
        }
        addView(this.a);
        if (this.s0) {
        }
        H(this.a);
        U0 = false;
    }

    public final void W(int i, ze zeVar, Runnable runnable) {
        if (zeVar == null || k(i)) {
            return;
        }
        zeVar.setOnDismissListener(new yg(this, runnable, (byte) 7));
        this.g0 = zeVar;
        zeVar.n0 = false;
        zeVar.show();
        if (this.P0 != i) {
            this.P0 = i;
            this.Q0 = 0;
            this.R0 = 0L;
        }
        this.Q0++;
    }

    public final void Y(String str) {
        g(fj6.M0(2131743294, "UnknownError").concat(str != null ? ": ".concat(str) : ""));
    }

    public final void a() {
        if (this.a != null || this.h) {
            return;
        }
        try {
            setupWebView(null);
        } catch (Throwable th) {
            ug4.g(th, true);
            this.s.setVisibility(8);
            this.h = true;
            this.f.setVisibility(0);
            dx0 dx0Var = this.a;
            if (dx0Var != null) {
                removeView(dx0Var);
            }
        }
    }

    public final void b(fx0 fx0Var, fv0 fv0Var, String str, String str2, String str3) {
        if (fv0Var == null || this.b0 == null) {
            return;
        }
        try {
            String string = j0i.c(str).getString("req_id");
            try {
                fv0Var.m(new JSONObject());
                u(fx0Var, str2, x(string, "req_id"));
            } catch (RuntimeException e) {
                u(fx0Var, str3, y("req_id", string, "error", e.getMessage()));
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    public final void c() {
        if (this.b0 == null) {
            return;
        }
        qq0 qq0Var = this.n0;
        if (qq0Var == null) {
            this.n0 = qq0.b(getContext(), this.Q, this.b0.id);
        } else {
            qq0Var.f();
        }
    }

    public final fx0 d() {
        dx0 dx0Var = this.a;
        long j = this.w0;
        boolean z = this.x0;
        String str = this.K0;
        fx0 fx0Var = new fx0();
        fx0Var.c = this;
        fx0Var.d = dx0Var;
        fx0Var.a = j;
        fx0Var.b = z;
        fx0Var.e = str;
        return fx0Var;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qz6 qz6Var;
        Uri[] uriArr;
        if (i == ex7.w4) {
            dx0 dx0Var = this.a;
            if (dx0Var != null) {
                dx0Var.setBackgroundColor(h(yle.X5));
            }
            if (!this.u0) {
                int i3 = yle.tj;
                int h = h(i3);
                this.t0 = h;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN);
                od0 od0Var = this.s;
                od0Var.setColorFilter(porterDuffColorFilter);
                tqb tqbVar = this.r;
                if (tqbVar != null) {
                    tqbVar.m = Integer.valueOf(this.t0);
                    this.r.d(1.0f, i3, this.e);
                }
                od0Var.invalidate();
            }
            w();
            return;
        }
        if (i != ex7.l5) {
            if (i == ex7.m5) {
                int intValue = ((Integer) objArr[0]).intValue();
                if (intValue != 4000 || (qz6Var = this.c0) == null) {
                    return;
                }
                qz6Var.run();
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
                RectF rectF = nm.P;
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
            if (nm.n0) {
                return true;
            }
            if (getLayerType() == 2 && !canvas.isHardwareAccelerated()) {
                return true;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(String str) {
        ug4.b("[webviewcontainer] #" + this.S0 + " " + str);
    }

    public final void f() {
        e("destroyWebView preserving=" + this.F0);
        dx0 dx0Var = this.a;
        if (dx0Var != null) {
            if (dx0Var.getParent() != null) {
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
            ps0 ps0Var = this.o0;
            if (ps0Var != null) {
                ps0Var.f.remove(this.O0);
                this.o0 = null;
                this.N0 = null;
            }
        }
    }

    public final void g(String str) {
        new v41(this, this.e).Q(R.raw.error, 36, str).j();
    }

    public BotWebViewContainer$BotWebViewProxy getBotProxy() {
        return this.v0;
    }

    public int getMinHeight() {
        if (!(getParent() instanceof p32)) {
            return 0;
        }
        p32 p32Var = (p32) getParent();
        if (p32Var.N) {
            return (int) ((p32Var.getMeasuredHeight() - p32Var.getOffsetY()) + this.D0);
        }
        return 0;
    }

    public String getOriginHost() {
        dx0 dx0Var = this.a;
        if (dx0Var == null) {
            return null;
        }
        return i(dx0Var.getUrl());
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

    public dx0 getWebView() {
        return this.a;
    }

    public final int h(int i) {
        ule uleVar = this.e;
        return uleVar != null ? uleVar.h(i) : yle.v0(null, i, false);
    }

    public final void j(fx0 fx0Var, fv0 fv0Var, String str, String str2, String str3) {
        Object obj;
        JSONObject jSONObject;
        if (fv0Var == null || this.b0 == null) {
            return;
        }
        try {
            JSONObject c = j0i.c(str);
            String string = c.getString("req_id");
            try {
                String optString = c.optString("key");
                if (optString == null) {
                    u(fx0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                    return;
                }
                try {
                    Pair f = fv0Var.f(optString);
                    if (!fv0Var.d || (obj = f.first) != null) {
                        u(fx0Var, str2, y("req_id", string, "value", f.first));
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
                    u(fx0Var, str2, jSONObject);
                } catch (RuntimeException e) {
                    u(fx0Var, str3, y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception unused2) {
                u(fx0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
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
        if ((this.R || z2) && (z3 = this.s0) && (getParent() instanceof p32)) {
            p32 p32Var = (p32) getParent();
            byte b = 0;
            if (z) {
                this.S = p32Var.getSwipeOffsetY() == p32Var.getTopActionBarOffsetY() + (-p32Var.getOffsetY());
            }
            int max = Math.max(getMinHeight(), (int) (p32Var.getTopActionBarOffsetY() + ((p32Var.getMeasuredHeight() - p32Var.getOffsetY()) - p32Var.getSwipeOffsetY()) + this.D0));
            if (!z2 && max == this.A0 && this.B0 == z && this.C0 == this.S) {
                return;
            }
            this.A0 = max;
            this.B0 = z;
            this.C0 = this.S;
            String str = "{height:" + (max / nm.p) + ",is_state_stable:" + z + ",is_expanded:" + this.S + "}";
            if (!z3 || o()) {
                ex7.f(this.Q).d(new aw0(this, zt6.o("window.Telegram.WebView.receiveEvent('viewport_changed', ", str, ");"), b));
            } else {
                e("notifyEvent viewport_changed dropped for untrusted document");
            }
        }
    }

    public final boolean m(fx0 fx0Var) {
        boolean z;
        if (fx0Var == null) {
            return false;
        }
        String str = (String) fx0Var.e;
        if (((hx0) fx0Var.c) != this || ((dx0) fx0Var.d) != this.a || fx0Var.a != this.w0 || (z = fx0Var.b) != this.x0) {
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
        ex7.e().b(this, ex7.w4);
        ex7.e().b(this, ex7.l5);
        ex7.e().b(this, ex7.m5);
        setTag(R.id.bulletin_delegate_tag, new tz(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e("detached");
        ex7.e().n(this, ex7.w4);
        ex7.e().n(this, ex7.l5);
        ex7.e().n(this, ex7.m5);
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
        wrb wrbVar;
        wsb wsbVar;
        TL_bots.botAppSettings botappsettings;
        yrb yrbVar;
        k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
        l2d c2 = mk7.w1(i).c2(j);
        String p = faf.p(b2);
        od0 od0Var = this.s;
        if (p != null && p.equals("DurgerKingBot")) {
            od0Var.setVisibility(0);
            od0Var.setAlpha(1.0f);
            od0Var.p(null, null, uqb.g(R.raw.durgerking_placeholder, Integer.valueOf(h(yle.U6))));
            setupFlickerParams(false);
            return;
        }
        ArrayList<wrb> arrayList = zz6.e0(i).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                wrbVar = null;
                break;
            }
            wrb wrbVar2 = arrayList.get(i2);
            i2++;
            wrbVar = wrbVar2;
            if (wrbVar.bot_id == j) {
                break;
            }
        }
        boolean z = true;
        if (wrbVar != null) {
            ArrayList<yrb> arrayList2 = wrbVar.icons;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    yrbVar = null;
                    break;
                }
                yrb yrbVar2 = arrayList2.get(i3);
                i3++;
                yrbVar = yrbVar2;
                if (yrbVar.name.equals("placeholder_static")) {
                    break;
                }
            }
            if (yrbVar == null) {
                yrbVar = zz6.m0(wrbVar);
            } else {
                z = false;
            }
            if (yrbVar != null) {
                od0Var.setVisibility(0);
                od0Var.setAlpha(1.0f);
                od0Var.m(au5.b(yrbVar.icon), null, null, wrbVar);
                setupFlickerParams(z);
                return;
            }
            return;
        }
        ule uleVar = this.e;
        if (c2 != null && (wsbVar = c2.bot_info) != null && (botappsettings = wsbVar.app_settings) != null && botappsettings.placeholder_svg_path != null) {
            od0Var.setVisibility(0);
            od0Var.setAlpha(1.0f);
            tqb i4 = uqb.i(512, 512, c2.bot_info.app_settings.placeholder_svg_path);
            this.r = i4;
            if (i4 != null) {
                i4.m = Integer.valueOf(this.t0);
                this.r.d(1.0f, yle.tj, uleVar);
            }
            od0Var.p(null, null, this.r);
            setupFlickerParams(true);
            return;
        }
        Path path = new Path();
        RectF rectF = nm.P;
        rectF.set(106.66499f, 106.66499f, 240.355f, 240.355f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 106.66499f, 405.335f, 240.355f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(106.66499f, 271.645f, 240.355f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 271.645f, 405.335f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        od0Var.setVisibility(0);
        od0Var.setAlpha(1.0f);
        tqb i5 = uqb.i(512, 512, path);
        this.r = i5;
        if (i5 != null) {
            i5.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, yle.tj, uleVar);
        }
        od0Var.p(null, null, this.r);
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
        ex7.f(i).d(new aw0(this, str, (byte) 1));
    }

    public final void s(fx0 fx0Var) {
        if (this.b0 != null) {
            c();
            qq0 qq0Var = this.n0;
            if (qq0Var == null) {
                return;
            }
            try {
                u(fx0Var, "biometry_info_received", qq0Var.e());
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public void setBotUser(k2d k2dVar) {
        this.b0 = k2dVar;
    }

    public void setDelegate(lw0 lw0Var) {
        this.c = lw0Var;
    }

    public void setFlickerViewColor(int i) {
        int a = nm.B(i) > 0.7f ? yle.a(0.0f, -0.15f, i) : yle.a(0.025f, 0.15f, i);
        if (this.t0 == a) {
            return;
        }
        this.t0 = a;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(a, PorterDuff.Mode.SRC_IN);
        od0 od0Var = this.s;
        od0Var.setColorFilter(porterDuffColorFilter);
        tqb tqbVar = this.r;
        if (tqbVar != null) {
            tqbVar.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, yle.tj, this.e);
        }
        this.u0 = true;
        od0Var.invalidate();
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
        dx0 dx0Var = this.a;
        if (dx0Var != null) {
            dx0Var.setCloseListener(runnable);
        }
    }

    public void setOnVerifiedAge(rbf rbfVar) {
        this.T0 = rbfVar;
    }

    public void setOpener(dx0 dx0Var) {
        dx0 dx0Var2;
        this.z0 = dx0Var;
        if (this.s0 || (dx0Var2 = this.a) == null) {
            return;
        }
        dx0Var2.f = dx0Var;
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

    public void setWasOpenedByBot(t0g t0gVar) {
        this.J0 = t0gVar;
    }

    public void setWasOpenedByLinkIntent(boolean z) {
        this.I0 = z;
    }

    public void setWebViewProgressListener(pv2 pv2Var) {
        this.x = pv2Var;
    }

    public void setWebViewScrollListener(gx0 gx0Var) {
        this.d = gx0Var;
        dx0 dx0Var = this.a;
        if (dx0Var != null) {
            dx0Var.f(this, gx0Var);
        }
    }

    public final void u(fx0 fx0Var, String str, JSONObject jSONObject) {
        if (m(fx0Var)) {
            v(str, jSONObject);
            return;
        }
        e("notifyEvent " + str + " dropped after document change");
    }

    @Override // rle
    public final void updateColors() {
        od0 od0Var;
        int h;
        try {
            if (this.a != null && (h = h(yle.X5)) != this.G0) {
                this.G0 = h;
                this.a.setBackgroundColor(h);
            }
            if (this.u0 || (od0Var = this.s) == null) {
                return;
            }
            int i = this.t0;
            int i2 = yle.tj;
            if (i != h(i2)) {
                int h2 = h(i2);
                this.t0 = h2;
                od0Var.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                tqb tqbVar = this.r;
                if (tqbVar != null) {
                    tqbVar.m = Integer.valueOf(this.t0);
                }
                od0Var.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void v(String str, JSONObject jSONObject) {
        if (this.s0 && !o()) {
            e("notifyEvent " + str + " dropped for untrusted document");
            return;
        }
        e("notifyEvent " + str);
        ex7.f(this.Q).d(new aw0(this, "window.Telegram.WebView.receiveEvent('" + str + "', " + jSONObject + ");", (byte) 0));
    }

    public final void w() {
        JSONObject jSONObject;
        JSONObject u;
        try {
            u = ny0.u(this.e, true);
        } catch (Exception e) {
            ug4.g(e, true);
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

    public void I(dx0 dx0Var) {
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setKeyboardFocusable(boolean z) {
    }

    public void B(boolean z, String str) {
    }

    public void G(boolean z, boolean z2) {
    }
}
