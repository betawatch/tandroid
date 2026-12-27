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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class hy0 extends FrameLayout implements a38, hrd {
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
    public o6f J0;
    public String K;
    public String K0;
    public int L;
    public final Rect L0;
    public int M;
    public int M0;
    public String N;
    public ey0 N0;
    public String O;
    public final sw0 O0;
    public String P;
    public int P0;
    public int Q;
    public int Q0;
    public boolean R;
    public long R0;
    public boolean S;
    public final int S0;
    public long T;
    public nhe T0;
    public long U;
    public boolean V;
    public boolean W;
    public cy0 a;
    public boolean a0;
    public String b;
    public TLRPC.User b0;
    public kx0 c;
    public h57 c0;
    public gy0 d;
    public Activity d0;
    public final krd e;
    public boolean e0;
    public final TextView f;
    public String f0;
    public df g0;
    public boolean h;
    public int h0;
    public long i0;
    public long j0;
    public fd1 k0;
    public boolean l0;
    public String m0;
    public final dh1 n;
    public or0 n0;
    public nt0 o0;
    public gs0 p0;
    public fw0 q0;
    public j0c r;
    public fw0 r0;
    public final ee0 s;
    public final boolean s0;
    public int t0;
    public boolean u0;
    public BotWebViewContainer$BotWebViewProxy v0;
    public boolean w;
    public long w0;
    public gy2 x;
    public boolean x0;
    public ValueCallback y;
    public BotWebViewContainer$WebViewProxy y0;
    public cy0 z0;

    public hy0(int i, krd krdVar, Context context, boolean z) {
        super(context);
        dh1 dh1Var = new dh1();
        this.n = dh1Var;
        int i2 = ord.xi;
        this.H = h(i2);
        int i3 = ord.Bi;
        this.I = h(i3);
        this.J = "";
        this.L = h(i2);
        this.M = h(i3);
        this.N = "";
        this.O = "";
        this.Q = mfe.w0;
        this.E0 = -1;
        this.L0 = new Rect(0, 0, 0, 0);
        this.M0 = 0;
        this.O0 = new sw0(this, (byte) 2);
        this.P0 = -1;
        this.Q0 = 0;
        int i4 = V0;
        V0 = i4 + 1;
        this.S0 = i4;
        this.s0 = z;
        this.e = krdVar;
        e("created new webview container");
        if (context instanceof Activity) {
            this.d0 = (Activity) context;
        }
        dh1Var.k = false;
        dh1Var.b(i, e38.i2);
        ee0 ee0Var = new ee0(this, context);
        this.s = ee0Var;
        int h = h(ord.tj);
        this.t0 = h;
        ee0Var.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
        ee0Var.getImageReceiver().V0 = true;
        addView(ee0Var, tzg.e(-1, -2, 48));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setText(qo6.M0(2131752856, null));
        qsd.X(textView, ord.s6, krdVar);
        textView.setTextSize(1, 15.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        int M = an.M(16.0f);
        textView.setPadding(M, M, M, M);
        addView(textView, tzg.e(-1, -2, 17));
        setFocusable(false);
    }

    public static WebResourceResponse K(String str, String str2, Map map) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(g31.x(Uri.parse(str2), "https", null, Q(an.L0(str2, false)), null)).openConnection();
            httpURLConnection.setRequestMethod(str);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            httpURLConnection.connect();
            return new WebResourceResponse(httpURLConnection.getContentType().split(";", 2)[0], httpURLConnection.getContentEncoding(), httpURLConnection.getInputStream());
        } catch (Exception e) {
            mk4.g(e, true);
            return null;
        }
    }

    public static String Q(String str) {
        try {
            str = IDN.toASCII(str, 1);
        } catch (Exception e) {
            mk4.g(e, true);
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
        sb.append(kq7.w1(mfe.w0).r4.K2.f);
        return sb.toString();
    }

    public static String X(String str) {
        if (str == null) {
            return str;
        }
        if (!n(Uri.parse(str))) {
            return str;
        }
        String L0 = an.L0(str, false);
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
        return g31.x(Uri.parse(str), "https", null, Q, null);
    }

    public static String i(String str) {
        if (str != null && !str.isEmpty()) {
            Uri parse = Uri.parse(str);
            String scheme = parse.getScheme();
            String host = parse.getHost();
            int port = parse.getPort();
            if (scheme != null && host != null) {
                StringBuilder p = g19.p(scheme, "://", host);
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
        String L0 = an.L0(str, false);
        if (L0 == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder(".");
        sb.append(kq7.w1(mfe.w0).r4.K2.f);
        return (!L0.endsWith(sb.toString()) || (str2 = (String) W0.get(L0)) == null) ? str : g31.x(Uri.parse(str), "tonsite", null, str2, null);
    }

    private void setupFlickerParams(boolean z) {
        this.w = z;
        ee0 ee0Var = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ee0Var.getLayoutParams();
        layoutParams.gravity = z ? 17 : 48;
        if (z) {
            int M = an.M(100.0f);
            layoutParams.height = M;
            layoutParams.width = M;
        } else {
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        ee0Var.requestLayout();
    }

    private void setupWebView(cy0 cy0Var) {
        V(cy0Var, null);
    }

    public static void t(int i, cy0 cy0Var, ey0 ey0Var, String str, JSONObject jSONObject) {
        if (cy0Var == null) {
            return;
        }
        e38.f(i).d(new dm7(cy0Var, ey0Var, str, jSONObject, (byte) 15));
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
    /* JADX WARN: Removed duplicated region for block: B:715:0x1107  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x1113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy, final ey0 ey0Var, String str, String str2) {
        char c;
        int i;
        fd1 fd1Var;
        final hy0 hy0Var;
        final ey0 ey0Var2;
        TextView textView;
        TextView textView2;
        TextView textView3;
        long j;
        int i2;
        TLRPC.User user;
        long j2;
        fw0 fw0Var;
        fw0 fw0Var2;
        fw0 fw0Var3;
        String str3;
        boolean z;
        boolean z2;
        boolean z3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        JSONObject c2;
        String str9;
        boolean z4;
        LaunchActivity launchActivity;
        fw0 fw0Var4;
        fw0 fw0Var5;
        boolean z5;
        boolean z6;
        String g;
        final byte b;
        long j3;
        String str10;
        boolean z7;
        if (this.s0) {
            if (this.a == null || this.c == null) {
                e("onEventReceived " + str + ": no webview or delegate!");
                return;
            }
            if (!m(ey0Var)) {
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
            char c3 = c;
            sw0 sw0Var = this.O0;
            long j4 = 1000;
            krd krdVar = this.e;
            o01 o01Var = null;
            String str11 = null;
            String str12 = null;
            CharSequence charSequence = null;
            r15 = null;
            r15 = null;
            r15 = null;
            r15 = null;
            r15 = null;
            r15 = null;
            r15 = null;
            r15 = null;
            r15 = null;
            r15 = null;
            r15 = null;
            r15 = null;
            r15 = null;
            oz0 oz0Var = null;
            switch (c3) {
                case 0:
                    if (this.b0 != null) {
                        try {
                            JSONObject c4 = d6h.c(str2);
                            String string = c4.getString("req_id");
                            String string2 = c4.getString("method");
                            String obj = c4.get("params").toString();
                            int i3 = this.Q;
                            cy0 cy0Var = this.a;
                            pxc pxcVar = new pxc();
                            pxcVar.bot = kq7.w1(i3).s1(this.b0.id);
                            pxcVar.custom_method = string2;
                            l2c l2cVar = new l2c();
                            pxcVar.params = l2cVar;
                            l2cVar.data = obj;
                            ConnectionsManager.getInstance(i3).sendRequest(pxcVar, new vw0((KeyEvent.Callback) this, (Object) string, i3, (Object) cy0Var, (Object) ey0Var, (byte) 0));
                            break;
                        } catch (Exception e) {
                            mk4.f(e);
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
                    if (this.l0 && (fd1Var = this.k0) != null) {
                        fd1Var.dismiss();
                        break;
                    }
                    break;
                case 2:
                    s(ey0Var);
                    break;
                case 3:
                    try {
                        JSONObject c5 = d6h.c(str2);
                        Uri parse = Uri.parse(c5.optString("url"));
                        String optString = c5.optString("try_browser");
                        if (kq7.w1(this.Q).P3 != null && kq7.w1(this.Q).P3.contains(parse.getScheme())) {
                            E(parse, optString, c5.optBoolean("try_instant_view"), true, false);
                            break;
                        }
                    } catch (Exception e2) {
                        mk4.f(e2);
                        return;
                    }
                    break;
                case 4:
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        if (this.p0 == null) {
                            this.p0 = gs0.c(getContext(), this.Q, this.b0.id);
                        }
                        try {
                            JSONObject c6 = d6h.c(str2);
                            String string3 = c6.getString("url");
                            String string4 = c6.getString("file_name");
                            if (this.p0.d(string3) != null) {
                                this.p0.b(string3, string4);
                                u(ey0Var, "file_download_requested", x("downloading", "status"));
                                break;
                            } else {
                                cxc cxcVar = new cxc();
                                cxcVar.bot = kq7.w1(this.Q).u1(this.b0);
                                cxcVar.file_name = string4;
                                cxcVar.url = string3;
                                ConnectionsManager.getInstance(this.Q).sendRequest(cxcVar, new rw0((Object) this, (Object) ey0Var, (Object) string3, (Object) string4, (byte) 0));
                                break;
                            }
                        } catch (Exception e3) {
                            mk4.f(e3);
                            u(ey0Var, "file_download_requested", x("cancelled", "status"));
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
                                JSONObject c7 = d6h.c(str2);
                                String optString2 = c7.optString("title", null);
                                String string5 = c7.getString("message");
                                JSONArray jSONArray = c7.getJSONArray("buttons");
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
                                alertDialog$Builder.k(optString2);
                                alertDialog$Builder.f(string5);
                                ArrayList arrayList = new ArrayList();
                                for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                                    arrayList.add(new dy0(jSONArray.getJSONObject(i5)));
                                }
                                if (arrayList.size() <= 3) {
                                    final AtomicBoolean atomicBoolean = new AtomicBoolean();
                                    if (arrayList.size() >= 1) {
                                        final dy0 dy0Var = (dy0) arrayList.get(0);
                                        final byte b2 = 0;
                                        alertDialog$Builder.j(dy0Var.b, new ve(this) { // from class: ow0
                                            public final /* synthetic */ hy0 b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // ve
                                            public final void o(df dfVar, int i6) {
                                                byte b3 = b2;
                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                dy0 dy0Var2 = dy0Var;
                                                ey0 ey0Var3 = ey0Var;
                                                hy0 hy0Var2 = this.b;
                                                switch (b3) {
                                                    case 0:
                                                        dfVar.dismiss();
                                                        try {
                                                            hy0Var2.T = System.currentTimeMillis();
                                                            hy0Var2.u(ey0Var3, "popup_closed", new JSONObject().put("button_id", dy0Var2.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e4) {
                                                            mk4.g(e4, true);
                                                            return;
                                                        }
                                                    case 1:
                                                        dfVar.dismiss();
                                                        try {
                                                            hy0Var2.T = System.currentTimeMillis();
                                                            hy0Var2.u(ey0Var3, "popup_closed", new JSONObject().put("button_id", dy0Var2.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e5) {
                                                            mk4.g(e5, true);
                                                            return;
                                                        }
                                                    default:
                                                        dfVar.dismiss();
                                                        try {
                                                            hy0Var2.T = System.currentTimeMillis();
                                                            hy0Var2.u(ey0Var3, "popup_closed", new JSONObject().put("button_id", dy0Var2.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e6) {
                                                            mk4.g(e6, true);
                                                        }
                                                }
                                            }
                                        });
                                    }
                                    if (arrayList.size() >= 2) {
                                        final dy0 dy0Var2 = (dy0) arrayList.get(1);
                                        final byte b3 = 1;
                                        alertDialog$Builder.g(dy0Var2.b, new ve(this) { // from class: ow0
                                            public final /* synthetic */ hy0 b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // ve
                                            public final void o(df dfVar, int i6) {
                                                byte b32 = b3;
                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                dy0 dy0Var22 = dy0Var2;
                                                ey0 ey0Var3 = ey0Var;
                                                hy0 hy0Var2 = this.b;
                                                switch (b32) {
                                                    case 0:
                                                        dfVar.dismiss();
                                                        try {
                                                            hy0Var2.T = System.currentTimeMillis();
                                                            hy0Var2.u(ey0Var3, "popup_closed", new JSONObject().put("button_id", dy0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e4) {
                                                            mk4.g(e4, true);
                                                            return;
                                                        }
                                                    case 1:
                                                        dfVar.dismiss();
                                                        try {
                                                            hy0Var2.T = System.currentTimeMillis();
                                                            hy0Var2.u(ey0Var3, "popup_closed", new JSONObject().put("button_id", dy0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e5) {
                                                            mk4.g(e5, true);
                                                            return;
                                                        }
                                                    default:
                                                        dfVar.dismiss();
                                                        try {
                                                            hy0Var2.T = System.currentTimeMillis();
                                                            hy0Var2.u(ey0Var3, "popup_closed", new JSONObject().put("button_id", dy0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e6) {
                                                            mk4.g(e6, true);
                                                        }
                                                }
                                            }
                                        });
                                    }
                                    if (arrayList.size() == 3) {
                                        final dy0 dy0Var3 = (dy0) arrayList.get(2);
                                        final byte b4 = 2;
                                        hy0Var = this;
                                        ey0Var2 = ey0Var;
                                        alertDialog$Builder.h(dy0Var3.b, new ve(hy0Var) { // from class: ow0
                                            public final /* synthetic */ hy0 b;

                                            {
                                                this.b = hy0Var;
                                            }

                                            @Override // ve
                                            public final void o(df dfVar, int i6) {
                                                byte b32 = b4;
                                                AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                dy0 dy0Var22 = dy0Var3;
                                                ey0 ey0Var3 = ey0Var2;
                                                hy0 hy0Var2 = this.b;
                                                switch (b32) {
                                                    case 0:
                                                        dfVar.dismiss();
                                                        try {
                                                            hy0Var2.T = System.currentTimeMillis();
                                                            hy0Var2.u(ey0Var3, "popup_closed", new JSONObject().put("button_id", dy0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e4) {
                                                            mk4.g(e4, true);
                                                            return;
                                                        }
                                                    case 1:
                                                        dfVar.dismiss();
                                                        try {
                                                            hy0Var2.T = System.currentTimeMillis();
                                                            hy0Var2.u(ey0Var3, "popup_closed", new JSONObject().put("button_id", dy0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e5) {
                                                            mk4.g(e5, true);
                                                            return;
                                                        }
                                                    default:
                                                        dfVar.dismiss();
                                                        try {
                                                            hy0Var2.T = System.currentTimeMillis();
                                                            hy0Var2.u(ey0Var3, "popup_closed", new JSONObject().put("button_id", dy0Var22.a));
                                                            atomicBoolean2.set(true);
                                                            break;
                                                        } catch (JSONException e6) {
                                                            mk4.g(e6, true);
                                                        }
                                                }
                                            }
                                        });
                                    } else {
                                        hy0Var = this;
                                        ey0Var2 = ey0Var;
                                    }
                                    alertDialog$Builder.i(new xg(hy0Var, atomicBoolean, ey0Var2, (byte) 4));
                                    hy0Var.g0 = alertDialog$Builder.o();
                                    if (arrayList.size() >= 1) {
                                        dy0 dy0Var4 = (dy0) arrayList.get(0);
                                        if (dy0Var4.c >= 0 && (textView3 = (TextView) hy0Var.g0.d(-1)) != null) {
                                            textView3.setTextColor(hy0Var.h(dy0Var4.c));
                                        }
                                    }
                                    if (arrayList.size() >= 2) {
                                        dy0 dy0Var5 = (dy0) arrayList.get(1);
                                        if (dy0Var5.c >= 0 && (textView2 = (TextView) hy0Var.g0.d(-2)) != null) {
                                            textView2.setTextColor(hy0Var.h(dy0Var5.c));
                                        }
                                    }
                                    if (arrayList.size() == 3) {
                                        dy0 dy0Var6 = (dy0) arrayList.get(2);
                                        if (dy0Var6.c >= 0 && (textView = (TextView) hy0Var.g0.d(-3)) != null) {
                                            textView.setTextColor(hy0Var.h(dy0Var6.c));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    } catch (JSONException e4) {
                        mk4.f(e4);
                        return;
                    }
                    break;
                case 6:
                    try {
                        String optString3 = d6h.c(str2).optString("slug");
                        if (this.f0 != null) {
                            D(optString3, "cancelled", true);
                            break;
                        } else {
                            this.f0 = optString3;
                            sdd sddVar = new sdd();
                            TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                            tL_inputInvoiceSlug.slug = optString3;
                            sddVar.invoice = tL_inputInvoiceSlug;
                            ConnectionsManager.getInstance(this.Q).sendRequest(sddVar, new aq0((Object) this, (Object) optString3, (Object) tL_inputInvoiceSlug, (byte) 7));
                            break;
                        }
                    } catch (JSONException e5) {
                        mk4.f(e5);
                        return;
                    }
                case 7:
                    long j5 = 0;
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        try {
                            JSONObject c8 = d6h.c(str2);
                            j = Long.parseLong(c8.getString("custom_emoji_id"));
                            try {
                                i2 = c8.getInt("duration");
                            } catch (Exception unused) {
                                j5 = j;
                                j = j5;
                                i2 = 0;
                                user = this.b0;
                                if (user != null) {
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        user = this.b0;
                        if (user != null) {
                            u(ey0Var, "emoji_status_failed", x("UNKNOWN_ERROR", "error"));
                            break;
                        } else {
                            eva.f(this.Q, user, j, i2, new pw0(this, ey0Var, (byte) 4));
                            break;
                        }
                    }
                    break;
                case '\b':
                    try {
                        JSONObject c9 = d6h.c(str2);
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
                        this.c.l(z8, optBoolean, trim, j2, parseColor, parseColor2, z9, z10, optString4);
                        break;
                    } catch (Exception e6) {
                        mk4.f(e6);
                        return;
                    }
                    break;
                case '\t':
                    try {
                        this.c.k(d6h.c(str2).optBoolean("need_confirmation"));
                        break;
                    } catch (JSONException e7) {
                        mk4.f(e7);
                        return;
                    }
                case '\n':
                    try {
                        if (!this.l0 && this.d0 != null) {
                            this.m0 = d6h.c(str2).optString("text");
                            this.l0 = true;
                            if (this.d0.checkSelfPermission("android.permission.CAMERA") != 0) {
                                e38.e().a(new fx0(this, ey0Var, (byte) 0), e38.m5);
                                this.d0.requestPermissions(new String[]{"android.permission.CAMERA"}, 5000);
                                break;
                            } else {
                                Activity activity = this.d0;
                                if (activity != null) {
                                    this.k0 = jd1.r0(activity, 3, new xv6(this));
                                    break;
                                }
                            }
                        }
                    } catch (JSONException e8) {
                        mk4.f(e8);
                        return;
                    }
                    break;
                case 11:
                    if (!k(4)) {
                        final int i6 = this.Q;
                        final cy0 cy0Var2 = this.a;
                        final String[] strArr = {"cancelled"};
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getContext(), krdVar);
                        alertDialog$Builder2.k(qo6.L0(2131744976));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        String r = zfe.r(this.b0);
                        if (TextUtils.isEmpty(r)) {
                            spannableStringBuilder.append((CharSequence) an.X2(qo6.L0(2131754022)));
                        } else {
                            spannableStringBuilder.append((CharSequence) an.X2(qo6.Z(2131754019, r)));
                        }
                        boolean z11 = kq7.w1(this.Q).C0.indexOfKey(this.b0.id) >= 0;
                        if (z11) {
                            spannableStringBuilder.append((CharSequence) "\n\n");
                            spannableStringBuilder.append((CharSequence) qo6.L0(2131754021));
                        }
                        alertDialog$Builder2.f(spannableStringBuilder);
                        final boolean z12 = z11;
                        alertDialog$Builder2.j(qo6.L0(2131745017), new ve() { // from class: ww0
                            @Override // ve
                            public final void o(df dfVar, int i7) {
                                strArr[0] = null;
                                dfVar.dismiss();
                                hy0 hy0Var2 = hy0.this;
                                int i8 = hy0Var2.Q;
                                boolean z13 = z12;
                                int i9 = i6;
                                cy0 cy0Var3 = cy0Var2;
                                ey0 ey0Var3 = ey0Var;
                                if (z13) {
                                    kq7.w1(i8).A5(new n27((Object) hy0Var2, i9, (Object) cy0Var3, (Object) ey0Var3, (byte) 8), hy0Var2.b0.id);
                                    return;
                                }
                                wpa.B(i8).q0(upa.g(mfe.h(hy0Var2.Q).f(), hy0Var2.b0.id, null, null, null, null, true, 0, 0));
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("status", "sent");
                                    hy0.t(i9, cy0Var3, ey0Var3, "phone_requested", jSONObject);
                                } catch (Exception e9) {
                                    mk4.g(e9, true);
                                }
                            }
                        });
                        alertDialog$Builder2.g(qo6.L0(2131752532), new lo0((byte) 8));
                        W(4, alertDialog$Builder2.a, new xw0(strArr, i6, cy0Var2, ey0Var, (byte) 0));
                        break;
                    } else {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("status", "cancelled");
                            u(ey0Var, "phone_requested", jSONObject);
                            break;
                        } catch (Exception e9) {
                            mk4.f(e9);
                            return;
                        }
                    }
                case '\f':
                    w();
                    break;
                case '\r':
                    if (this.b0 != null) {
                        fw0 fw0Var6 = this.r0;
                        if (fw0Var6 == null) {
                            getContext();
                            int i7 = this.Q;
                            fw0 fw0Var7 = new fw0(i7, mfe.h(i7).e(), this.b0.id, true);
                            this.r0 = fw0Var7;
                            fw0Var = fw0Var7;
                        } else {
                            fw0Var = fw0Var6;
                        }
                        j(ey0Var, fw0Var, str2, "secure_storage_key_received", "secure_storage_failed");
                        break;
                    }
                    break;
                case 14:
                    if (this.o0 == null) {
                        nt0 d = nt0.d(getContext(), this.Q, this.b0.id);
                        this.o0 = d;
                        d.f.add(sw0Var);
                    }
                    this.N0 = ey0Var;
                    sw0Var.run();
                    break;
                case 15:
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        this.T = 0L;
                        e T = LaunchActivity.T();
                        if (T != null && T.getParentLayout() != null) {
                            yw5 parentLayout = T.getParentLayout();
                            T.presentFragment(ProfileActivity.m3(this.b0.id));
                            an.k3(parentLayout, "botPermissionBiometry");
                            kx0 kx0Var = this.c;
                            if (kx0Var != null) {
                                kx0Var.b();
                                break;
                            }
                        }
                    }
                    break;
                case 16:
                    l(!((getParent() instanceof m52) && ((m52) getParent()).c), true);
                    break;
                case 17:
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        eva.a(this.Q, this.b0.id, new pw0(this, ey0Var, (byte) 0));
                        break;
                    }
                    break;
                case 18:
                    ou0 A = this.c.A();
                    if (A == null || !A.h()) {
                        u(ey0Var, "device_orientation_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(ey0Var, "device_orientation_stopped", null);
                        break;
                    }
                case 19:
                    if (this.b0 != null) {
                        fw0 fw0Var8 = this.q0;
                        if (fw0Var8 == null) {
                            getContext();
                            int i8 = this.Q;
                            fw0 fw0Var9 = new fw0(i8, mfe.h(i8).e(), this.b0.id, false);
                            this.q0 = fw0Var9;
                            fw0Var2 = fw0Var9;
                        } else {
                            fw0Var2 = fw0Var8;
                        }
                        T(ey0Var, fw0Var2, str2, "device_storage_key_saved", "device_storage_failed");
                        break;
                    }
                    break;
                case 20:
                    if (this.b0 != null) {
                        fw0 fw0Var10 = this.q0;
                        if (fw0Var10 == null) {
                            getContext();
                            int i9 = this.Q;
                            fw0 fw0Var11 = new fw0(i9, mfe.h(i9).e(), this.b0.id, false);
                            this.q0 = fw0Var11;
                            fw0Var3 = fw0Var11;
                        } else {
                            fw0Var3 = fw0Var10;
                        }
                        j(ey0Var, fw0Var3, str2, "device_storage_key_received", "device_storage_failed");
                        break;
                    }
                    break;
                case 21:
                    try {
                        str3 = d6h.c(str2).getString("reason");
                    } catch (Exception unused4) {
                        str3 = null;
                    }
                    c();
                    or0 or0Var = this.n0;
                    if (or0Var != null) {
                        if (or0Var.e) {
                            or0Var.h(str3, true, null, new kr0(or0Var, new pw0(this, ey0Var, (byte) 3), (byte) 0));
                            break;
                        } else {
                            try {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("status", "failed");
                                u(ey0Var, "biometry_auth_requested", jSONObject2);
                                break;
                            } catch (Exception e10) {
                                mk4.f(e10);
                                return;
                            }
                        }
                    }
                    break;
                case 22:
                    try {
                        z = d6h.c(str2).getBoolean("locked");
                    } catch (Exception unused5) {
                        z = false;
                    }
                    kx0 kx0Var2 = this.c;
                    if (kx0Var2 != null) {
                        kx0Var2.p(z);
                        break;
                    }
                    break;
                case 23:
                    try {
                        JSONArray b5 = d6h.b(str2);
                        z2 = b5.optBoolean(0, true);
                        try {
                            z3 = b5.optBoolean(1, true);
                        } catch (Exception unused6) {
                            z3 = true;
                            e("allowScroll " + z2 + " " + z3);
                            if (!(getParent() instanceof m52)) {
                                return;
                            }
                        }
                    } catch (Exception unused7) {
                        z2 = true;
                    }
                    e("allowScroll " + z2 + " " + z3);
                    if (!(getParent() instanceof m52)) {
                        ((m52) getParent()).a(z2, z3);
                        break;
                    }
                case 24:
                    try {
                        JSONObject c10 = d6h.c(str2);
                        String optString5 = c10.optString("path_full");
                        boolean optBoolean2 = c10.optBoolean("force_request", false);
                        if (optString5.startsWith("/")) {
                            optString5 = optString5.substring(1);
                        }
                        E(Uri.parse("https://t.me/".concat(optString5)), null, false, true, optBoolean2);
                        break;
                    } catch (JSONException e11) {
                        mk4.f(e11);
                        return;
                    }
                case 25:
                    if (this.b0 != null) {
                        fw0 fw0Var12 = this.r0;
                        if (fw0Var12 == null) {
                            getContext();
                            int i10 = this.Q;
                            fw0 fw0Var13 = new fw0(i10, mfe.h(i10).e(), this.b0.id, true);
                            this.r0 = fw0Var13;
                            fw0Var12 = fw0Var13;
                        }
                        P(ey0Var, fw0Var12, str2);
                        break;
                    }
                    break;
                case 26:
                    if (System.currentTimeMillis() - this.T <= 10000 && System.currentTimeMillis() - this.U >= 2000) {
                        this.T = 0L;
                        this.U = System.currentTimeMillis();
                        try {
                            c2 = d6h.c(str2);
                            str4 = c2.optString("media_url");
                        } catch (Exception e12) {
                            e = e12;
                            str4 = null;
                            str5 = null;
                        }
                        try {
                            str5 = c2.optString("text");
                            try {
                                JSONObject optJSONObject = c2.optJSONObject("widget_link");
                                if (optJSONObject != null) {
                                    str6 = optJSONObject.optString("url");
                                    try {
                                        str9 = optJSONObject.optString("name");
                                    } catch (Exception e13) {
                                        e = e13;
                                        mk4.f(e);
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
                            mk4.f(e);
                            str7 = null;
                            str8 = str4;
                            if (str8 != null) {
                                return;
                            }
                        }
                        str8 = str4;
                        if (str8 != null) {
                            if (kq7.w1(this.Q).r5()) {
                                df dfVar = new df(this.d0);
                                new HttpGetFileTask(new yw0(this, dfVar, str5, str6, str7, (byte) 1), null).execute(str8);
                                dfVar.r(250L);
                                break;
                            } else {
                                new w19((e) new hx0(this), 14, true).show();
                                break;
                            }
                        }
                    }
                    break;
                case 27:
                    if (this.b0 != null) {
                        if (this.o0 == null) {
                            nt0 d2 = nt0.d(getContext(), this.Q, this.b0.id);
                            this.o0 = d2;
                            d2.f.add(sw0Var);
                        }
                        this.N0 = ey0Var;
                        boolean f = this.o0.f();
                        nt0 nt0Var = this.o0;
                        if (f) {
                            nt0Var.i(new qw0(this, ey0Var, (byte) 0));
                            break;
                        } else {
                            nt0Var.h(new pw0(this, ey0Var, (byte) 1));
                            break;
                        }
                    }
                    break;
                case 28:
                    ou0 A2 = this.c.A();
                    try {
                        j4 = d6h.c(str2).getLong("refresh_rate");
                    } catch (Exception unused8) {
                    }
                    long k = Utilities.k(j4, 1000L, 20L);
                    if (A2 == null || !A2.d(k)) {
                        u(ey0Var, "gyroscope_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(ey0Var, "gyroscope_started", null);
                        break;
                    }
                    break;
                case 29:
                    try {
                        z4 = d6h.c(str2).optBoolean("return_back");
                    } catch (Exception e16) {
                        mk4.f(e16);
                        z4 = false;
                    }
                    this.c.z();
                    if (z4) {
                        if (this.I0 && LaunchActivity.N1 != null) {
                            Activity X = an.X(getContext());
                            if (X == null) {
                                X = LaunchActivity.N1;
                            }
                            if (X != null && !X.isFinishing()) {
                                X.moveTaskToBack(true);
                                break;
                            }
                        } else if (this.J0 != null && (launchActivity = LaunchActivity.N1) != null && launchActivity.P() != null) {
                            p01 P = LaunchActivity.N1.P();
                            ArrayList<o01> tabs = P.getTabs();
                            int i11 = 0;
                            while (true) {
                                if (i11 < tabs.size()) {
                                    o01 o01Var2 = tabs.get(i11);
                                    if (!this.J0.equals(o01Var2.a) || o01Var2.b == this.a) {
                                        i11++;
                                    } else {
                                        o01Var = o01Var2;
                                    }
                                }
                            }
                            if (o01Var != null) {
                                P.e(o01Var);
                                break;
                            }
                        }
                    }
                    break;
                case e38.S /* 30 */:
                    S(this.a.getUrl(), true);
                    break;
                case 31:
                    try {
                        String string6 = d6h.c(str2).getString("req_id");
                        if (!this.c.h() || System.currentTimeMillis() - this.T > 10000) {
                            u(ey0Var, "clipboard_text_received", new JSONObject().put("req_id", string6));
                            break;
                        } else {
                            CharSequence text = ((ClipboardManager) getContext().getSystemService("clipboard")).getText();
                            u(ey0Var, "clipboard_text_received", new JSONObject().put("req_id", string6).put("data", text != null ? text.toString() : ""));
                            break;
                        }
                    } catch (JSONException e17) {
                        mk4.f(e17);
                        return;
                    }
                    break;
                case ' ':
                    Activity X2 = an.X(getContext());
                    if (X2 == null) {
                        X2 = LaunchActivity.N1;
                    }
                    if (X2 != null) {
                        an.x1(X2.getCurrentFocus());
                        break;
                    }
                    break;
                case '!':
                    ou0 A3 = this.c.A();
                    if (A3 == null || !A3.g()) {
                        u(ey0Var, "gyroscope_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(ey0Var, "gyroscope_stopped", null);
                        break;
                    }
                    break;
                case '\"':
                    if (this.b0 != null) {
                        fw0 fw0Var14 = this.r0;
                        if (fw0Var14 == null) {
                            getContext();
                            int i12 = this.Q;
                            fw0 fw0Var15 = new fw0(i12, mfe.h(i12).e(), this.b0.id, true);
                            this.r0 = fw0Var15;
                            fw0Var4 = fw0Var15;
                        } else {
                            fw0Var4 = fw0Var14;
                        }
                        b(ey0Var, fw0Var4, str2, "secure_storage_cleared", "secure_storage_cleared");
                        break;
                    }
                    break;
                case '#':
                    if (this.b0 != null) {
                        fw0 fw0Var16 = this.q0;
                        if (fw0Var16 == null) {
                            getContext();
                            int i13 = this.Q;
                            fw0Var5 = new fw0(i13, mfe.h(i13).e(), this.b0.id, false);
                            this.q0 = fw0Var5;
                        } else {
                            fw0Var5 = fw0Var16;
                        }
                        b(ey0Var, fw0Var5, str2, "device_storage_cleared", "device_storage_failed");
                        break;
                    }
                    break;
                case '$':
                    ou0 A4 = this.c.A();
                    try {
                        j4 = d6h.c(str2).getLong("refresh_rate");
                    } catch (Exception unused9) {
                    }
                    long k2 = Utilities.k(j4, 1000L, 20L);
                    if (A4 == null || !A4.c(k2)) {
                        u(ey0Var, "accelerometer_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(ey0Var, "accelerometer_started", null);
                        break;
                    }
                case '%':
                    ou0 A5 = this.c.A();
                    if (A5 == null || !A5.f()) {
                        u(ey0Var, "accelerometer_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(ey0Var, "accelerometer_stopped", null);
                        break;
                    }
                case '&':
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        try {
                            String string7 = d6h.c(str2).getString("id");
                            if (TextUtils.isEmpty(string7)) {
                                u(ey0Var, "prepared_message_failed", x("MESSAGE_EXPIRED", "error"));
                                break;
                            } else {
                                dv0.V0(getContext(), this.Q, this.b0.id, string7, this.e, new sw0(this, (byte) 0), new o((Object) this, (Object) ey0Var, (Object) botWebViewContainer$BotWebViewProxy, (byte) 4));
                                break;
                            }
                        } catch (Exception e18) {
                            mk4.f(e18);
                            u(ey0Var, "prepared_message_failed", x("MESSAGE_EXPIRED", "error"));
                            return;
                        }
                    }
                    break;
                case '\'':
                    try {
                        this.c.e(d6h.c(str2).optString("data"));
                        break;
                    } catch (JSONException e19) {
                        mk4.f(e19);
                        return;
                    }
                case '(':
                    M(this.M0, true);
                    break;
                case ')':
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        q57.e0(this.Q);
                        long j6 = this.b0.id;
                        boolean z13 = q57.i2;
                        if (q57.C0(z13 ? 1 : 0, j6)) {
                            u(ey0Var, "home_screen_added", null);
                            break;
                        } else {
                            q57.e0(this.Q).A0(this.b0.id, z13 ? 1 : 0, new qw0(this, ey0Var, (byte) 2));
                            break;
                        }
                    }
                    break;
                case '*':
                    try {
                        z5 = true;
                        try {
                            z6 = d6h.c(str2).optBoolean("blur", true);
                        } catch (Exception unused10) {
                            z6 = z5;
                            g = this.c.g(z5, z6);
                            if (g != null) {
                            }
                        }
                    } catch (Exception unused11) {
                        z5 = true;
                    }
                    g = this.c.g(z5, z6);
                    if (g != null) {
                        u(ey0Var, "fullscreen_changed", y("is_fullscreen", Boolean.TRUE, "blur_enabled", Boolean.valueOf(z6)));
                        break;
                    } else {
                        u(ey0Var, "fullscreen_failed", x(g, "error"));
                        break;
                    }
                case '+':
                    try {
                        JSONObject c11 = d6h.c(str2);
                        ArrayList arrayList2 = new ArrayList();
                        JSONArray jSONArray2 = c11.getJSONArray("chat_types");
                        for (int i14 = 0; i14 < jSONArray2.length(); i14++) {
                            arrayList2.add(jSONArray2.getString(i14));
                        }
                        this.c.v(this.b0, c11.getString("query"), arrayList2);
                        break;
                    } catch (JSONException e20) {
                        mk4.f(e20);
                        return;
                    }
                case ',':
                    if (this.b0 != null) {
                        fw0 fw0Var17 = this.r0;
                        if (fw0Var17 == null) {
                            getContext();
                            int i15 = this.Q;
                            fw0 fw0Var18 = new fw0(i15, mfe.h(i15).e(), this.b0.id, true);
                            this.r0 = fw0Var18;
                            fw0Var17 = fw0Var18;
                        }
                        T(ey0Var, fw0Var17, str2, "secure_storage_key_saved", "secure_storage_failed");
                        break;
                    }
                    break;
                case '-':
                    String g2 = this.c.g(false, true);
                    if (g2 == null) {
                        u(ey0Var, "fullscreen_changed", x(Boolean.FALSE, "is_fullscreen"));
                        break;
                    } else {
                        u(ey0Var, "fullscreen_failed", x(g2, "error"));
                        break;
                    }
                case '.':
                    if (this.T0 != null) {
                        try {
                            JSONObject c12 = d6h.c(str2);
                            final boolean z14 = c12.getBoolean("passed");
                            final double d3 = c12.getDouble("age");
                            final String optString6 = c12.optString("gender");
                            final double optDouble = c12.optDouble("genderProbability");
                            an.h3(new Runnable() { // from class: tw0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    hy0.this.T0.a(Boolean.valueOf(z14), Double.valueOf(d3), optString6, Double.valueOf(optDouble));
                                }
                            });
                            break;
                        } catch (Exception e21) {
                            mk4.f(e21);
                            return;
                        }
                    }
                    break;
                case '/':
                    if (this.b0 != null && System.currentTimeMillis() - this.T <= 10000) {
                        this.T = 0L;
                        e T2 = LaunchActivity.T();
                        if (T2 != null && T2.getParentLayout() != null) {
                            yw5 parentLayout2 = T2.getParentLayout();
                            T2.presentFragment(ProfileActivity.m3(this.b0.id));
                            an.k3(parentLayout2, "botPermissionLocation");
                            kx0 kx0Var3 = this.c;
                            if (kx0Var3 != null) {
                                kx0Var3.b();
                                break;
                            }
                        }
                    }
                    break;
                case '0':
                    try {
                        boolean optBoolean3 = d6h.c(str2).optBoolean("is_visible");
                        if (optBoolean3 != this.V) {
                            this.V = optBoolean3;
                            this.c.i(optBoolean3);
                            break;
                        }
                    } catch (JSONException e22) {
                        mk4.f(e22);
                        return;
                    }
                    break;
                case '1':
                    try {
                        charSequence = d6h.c(str2).getString("reason");
                    } catch (Exception unused12) {
                    }
                    c();
                    or0 or0Var2 = this.n0;
                    if (or0Var2 != null) {
                        boolean z15 = or0Var2.f;
                        if (z15) {
                            s(ey0Var);
                            break;
                        } else if (or0Var2.e) {
                            if (!z15) {
                                or0Var2.f = true;
                                or0Var2.i();
                            }
                            s(ey0Var);
                            break;
                        } else {
                            final Runnable[] runnableArr = {new y20(this, ey0Var, (byte) 21)};
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getContext(), krdVar);
                            if (TextUtils.isEmpty(charSequence)) {
                                alertDialog$Builder3.k(qo6.L0(2131753096));
                                b = 0;
                                alertDialog$Builder3.f(an.X2(qo6.Z(2131753097, zfe.r(this.b0))));
                            } else {
                                b = 0;
                                alertDialog$Builder3.k(an.X2(qo6.Z(2131753097, zfe.r(this.b0))));
                                alertDialog$Builder3.f(charSequence);
                            }
                            alertDialog$Builder3.j(qo6.L0(2131754237), new ve(this) { // from class: zw0
                                public final /* synthetic */ hy0 b;

                                {
                                    this.b = this;
                                }

                                @Override // ve
                                public final void o(df dfVar2, int i16) {
                                    byte b6 = b;
                                    ey0 ey0Var3 = ey0Var;
                                    Runnable[] runnableArr2 = runnableArr;
                                    hy0 hy0Var2 = this.b;
                                    byte b7 = 0;
                                    switch (b6) {
                                        case 0:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            or0 or0Var3 = hy0Var2.n0;
                                            or0Var3.f = true;
                                            or0Var3.i();
                                            or0 or0Var4 = hy0Var2.n0;
                                            pw0 pw0Var = new pw0(hy0Var2, ey0Var3, (byte) 2);
                                            or0Var4.getClass();
                                            or0Var4.h(null, true, null, new kr0(or0Var4, pw0Var, b7));
                                            break;
                                        default:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            or0 or0Var5 = hy0Var2.n0;
                                            or0Var5.f = true;
                                            or0Var5.d = true;
                                            or0Var5.i();
                                            hy0Var2.s(ey0Var3);
                                            break;
                                    }
                                }
                            });
                            final byte b6 = 1;
                            alertDialog$Builder3.g(qo6.L0(2131752532), new ve(this) { // from class: zw0
                                public final /* synthetic */ hy0 b;

                                {
                                    this.b = this;
                                }

                                @Override // ve
                                public final void o(df dfVar2, int i16) {
                                    byte b62 = b6;
                                    ey0 ey0Var3 = ey0Var;
                                    Runnable[] runnableArr2 = runnableArr;
                                    hy0 hy0Var2 = this.b;
                                    byte b7 = 0;
                                    switch (b62) {
                                        case 0:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            or0 or0Var3 = hy0Var2.n0;
                                            or0Var3.f = true;
                                            or0Var3.i();
                                            or0 or0Var4 = hy0Var2.n0;
                                            pw0 pw0Var = new pw0(hy0Var2, ey0Var3, (byte) 2);
                                            or0Var4.getClass();
                                            or0Var4.h(null, true, null, new kr0(or0Var4, pw0Var, b7));
                                            break;
                                        default:
                                            if (runnableArr2[0] != null) {
                                                runnableArr2[0] = null;
                                            }
                                            or0 or0Var5 = hy0Var2.n0;
                                            or0Var5.f = true;
                                            or0Var5.d = true;
                                            or0Var5.i();
                                            hy0Var2.s(ey0Var3);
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
                        JSONObject c13 = d6h.c(str2);
                        String optString7 = c13.optString(TeXSymbolParser.TYPE_ATTR);
                        int hashCode = optString7.hashCode();
                        if (hashCode == -1184809658) {
                            if (optString7.equals("impact")) {
                                String optString8 = c13.optString("impact_style");
                                switch (optString8.hashCode()) {
                                    case -1078030475:
                                        if (optString8.equals("medium")) {
                                            oz0Var = oz0.f;
                                            break;
                                        }
                                        break;
                                    case 3535914:
                                        if (optString8.equals("soft")) {
                                            oz0Var = oz0.r;
                                            break;
                                        }
                                        break;
                                    case 99152071:
                                        if (optString8.equals("heavy")) {
                                            oz0Var = oz0.h;
                                            break;
                                        }
                                        break;
                                    case 102970646:
                                        if (optString8.equals("light")) {
                                            oz0Var = oz0.e;
                                            break;
                                        }
                                        break;
                                    case 108511787:
                                        if (optString8.equals("rigid")) {
                                            oz0Var = oz0.n;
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
                                            oz0Var = oz0.x;
                                        }
                                    } else if (optString9.equals("error")) {
                                        oz0Var = oz0.s;
                                    }
                                } else if (optString9.equals("success")) {
                                    oz0Var = oz0.w;
                                }
                            }
                        } else if (optString7.equals("selection_change")) {
                            oz0Var = oz0.y;
                        }
                        if (oz0Var != null) {
                            oz0Var.a();
                            break;
                        }
                    } catch (Exception e23) {
                        mk4.f(e23);
                        return;
                    }
                    break;
                case e38.n0 /* 51 */:
                    try {
                        JSONObject c14 = d6h.c(str2);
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
                        this.c.q(z16, optBoolean4, trim2, j3, parseColor3, parseColor4, z17, z18);
                        break;
                    } catch (Exception e24) {
                        mk4.f(e24);
                        return;
                    }
                case e38.o0 /* 52 */:
                    try {
                        this.c.y(d6h.c(str2).optBoolean("allow_vertical_swipe"));
                        break;
                    } catch (JSONException e25) {
                        mk4.f(e25);
                        return;
                    }
                case e38.p0 /* 53 */:
                    try {
                        boolean optBoolean5 = d6h.c(str2).optBoolean("is_visible");
                        if (optBoolean5 != this.W) {
                            this.W = optBoolean5;
                            this.c.t(optBoolean5);
                            break;
                        }
                    } catch (JSONException e26) {
                        mk4.f(e26);
                        return;
                    }
                    break;
                case e38.q0 /* 54 */:
                    if (this.b0 == null || Build.VERSION.SDK_INT < 26) {
                        str10 = "unsupported";
                    } else {
                        q57.e0(this.Q);
                        str10 = q57.C0(q57.i2 ? 1 : 0, this.b0.id) ? "added" : "missed";
                    }
                    u(ey0Var, "home_screen_checked", x(str10, "status"));
                    break;
                case e38.r0 /* 55 */:
                    try {
                        str11 = d6h.c(str2).optString("req_id");
                    } catch (Exception e27) {
                        mk4.f(e27);
                    }
                    if (str11 != null) {
                        oxc oxcVar = new oxc();
                        oxcVar.bot = kq7.w1(this.Q).u1(this.b0);
                        oxcVar.webapp_req_id = str11;
                        byte b7 = 0;
                        ConnectionsManager.getInstance(this.Q).sendRequestTyped(oxcVar, new oc(b7), new uw0(this, ey0Var, str11, b7));
                        break;
                    }
                    break;
                case '8':
                    ou0 A6 = this.c.A();
                    try {
                        JSONObject c15 = d6h.c(str2);
                        j4 = c15.getLong("refresh_rate");
                        z7 = c15.optBoolean("need_absolute", false);
                    } catch (Exception unused14) {
                        z7 = false;
                    }
                    long k3 = Utilities.k(j4, 1000L, 20L);
                    if (A6 == null || !A6.e(k3, z7)) {
                        u(ey0Var, "device_orientation_failed", x("UNSUPPORTED", "error"));
                        break;
                    } else {
                        u(ey0Var, "device_orientation_started", null);
                        break;
                    }
                case e38.t0 /* 57 */:
                    try {
                        JSONObject c16 = d6h.c(str2);
                        String string8 = c16.getString("token");
                        try {
                            str12 = c16.getString("reason");
                        } catch (Exception unused15) {
                        }
                        c();
                        or0 or0Var3 = this.n0;
                        if (or0Var3 != null) {
                            if (or0Var3.e) {
                                or0Var3.j(str12, string8, new vo7(this, string8, ey0Var, (byte) 7));
                                break;
                            } else {
                                try {
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put("status", "failed");
                                    u(ey0Var, "biometry_token_updated", jSONObject3);
                                    break;
                                } catch (Exception e28) {
                                    mk4.f(e28);
                                    return;
                                }
                            }
                        }
                    } catch (Exception e29) {
                        mk4.f(e29);
                        if (e29 instanceof JSONException) {
                            g("JSON Parse error");
                            return;
                        } else {
                            Y(null);
                            return;
                        }
                    }
                    break;
                case e38.u0 /* 58 */:
                    try {
                        String optString10 = d6h.c(str2).optString("color", null);
                        boolean isEmpty = TextUtils.isEmpty(optString10);
                        int u0 = isEmpty ? ord.u0(ord.U6, krdVar) : Color.parseColor(optString10);
                        kx0 kx0Var4 = this.c;
                        if (kx0Var4 != null) {
                            if (isEmpty) {
                                kx0Var4.x(u0);
                                break;
                            } else {
                                kx0Var4.r(u0);
                                break;
                            }
                        }
                    } catch (Exception e30) {
                        mk4.f(e30);
                        return;
                    }
                    break;
                case e38.v0 /* 59 */:
                    try {
                        JSONObject c17 = d6h.c(str2);
                        String optString11 = c17.optString("color", null);
                        if (TextUtils.isEmpty(optString11)) {
                            String optString12 = c17.optString("color_key");
                            int hashCode3 = optString12.hashCode();
                            if (hashCode3 != -1265068311) {
                                if (hashCode3 == -210781868 && optString12.equals("secondary_bg_color")) {
                                    i = ord.U6;
                                }
                                i = -1;
                            } else {
                                if (optString12.equals("bg_color")) {
                                    i = ord.X5;
                                }
                                i = -1;
                            }
                            if (i >= 0) {
                                this.c.u(i, ord.u0(i, krdVar), false);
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
                        mk4.f(e31);
                        return;
                    }
                    break;
                case e38.w0 /* 60 */:
                    N(this.L0, true);
                    break;
                case e38.x0 /* 61 */:
                    try {
                        this.c.m(Color.parseColor(d6h.c(str2).optString("color", "#ffffff")) | (-16777216));
                        break;
                    } catch (Exception e32) {
                        mk4.f(e32);
                        return;
                    }
                case e38.y0 /* 62 */:
                    if (!k(3)) {
                        int i16 = this.Q;
                        cy0 cy0Var3 = this.a;
                        bxc bxcVar = new bxc();
                        bxcVar.bot = kq7.w1(this.Q).u1(this.b0);
                        ConnectionsManager.getInstance(this.Q).sendRequest(bxcVar, new fj((Object) this, i16, (Object) cy0Var3, (Object) ey0Var, (byte) 2));
                        break;
                    } else {
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("status", "cancelled");
                            u(ey0Var, "write_access_requested", jSONObject4);
                            break;
                        } catch (Exception e33) {
                            mk4.f(e33);
                            return;
                        }
                    }
                case e38.z0 /* 63 */:
                    this.c.s();
                    break;
                default:
                    mk4.b("unknown webapp event ".concat(str));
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
            mk4.b("invoice_closed " + jSONObject);
            if (z || !Objects.equals(this.f0, str)) {
                return;
            }
            this.f0 = null;
        } catch (JSONException e) {
            mk4.g(e, true);
        }
    }

    public final void E(Uri uri, String str, boolean z, boolean z2, boolean z3) {
        if (System.currentTimeMillis() - this.T <= 10000 || !z2) {
            this.T = 0L;
            boolean[] zArr = {false};
            if (g31.g(uri, false, zArr) && !zArr[0] && this.c != null) {
                setKeyboardFocusable(false);
            }
            g31.t(getContext(), uri, true, z, false, null, str, false, true, z3, false);
        }
    }

    public abstract void H(cy0 cy0Var);

    public final void J() {
        e("preserveWebView");
        this.F0 = true;
        if (this.s0) {
            v("visibility_changed", x(Boolean.FALSE, "is_visible"));
            this.w0++;
        }
        cy0 cy0Var = this.a;
        if (cy0Var != null) {
            cy0Var.f(null, null);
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

    public final void L(int i, cy0 cy0Var, Object obj, String str, boolean z) {
        this.Q = i;
        this.F0 = false;
        boolean z2 = this.s0;
        if (z2) {
            this.w0++;
            this.x0 = z;
            this.K0 = z ? i(str) : null;
        }
        V(cy0Var, obj);
        if (z2) {
            v("visibility_changed", x(Boolean.TRUE, "is_visible"));
        }
    }

    public final void M(int i, boolean z) {
        if (z || i != this.M0) {
            v("content_safe_area_changed", z("left", 0, "top", Float.valueOf(i / an.p), "right", 0, "bottom", 0));
            this.M0 = i;
        }
    }

    public final void N(Rect rect, boolean z) {
        if (rect != null) {
            Rect rect2 = this.L0;
            if (z || !rect2.equals(rect)) {
                v("safe_area_changed", z("left", Float.valueOf(rect.left / an.p), "top", Float.valueOf(rect.top / an.p), "right", Float.valueOf(rect.right / an.p), "bottom", Float.valueOf(rect.bottom / an.p)));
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
            mk4.g(e, true);
        }
    }

    public final void P(ey0 ey0Var, fw0 fw0Var, String str) {
        if (fw0Var == null || this.b0 == null) {
            return;
        }
        boolean z = true;
        try {
            JSONObject c = d6h.c(str);
            String string = c.getString("req_id");
            try {
                String optString = c.optString("key");
                if (optString == null) {
                    u(ey0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                    return;
                }
                try {
                    ArrayList h = fw0Var.h(optString);
                    if (h.isEmpty()) {
                        u(ey0Var, "secure_storage_failed", y("req_id", string, "error", "RESTORE_UNAVAILABLE"));
                        return;
                    }
                    Context context = getContext();
                    yw0 yw0Var = new yw0(this, ey0Var, string, fw0Var, optString);
                    e T = LaunchActivity.T();
                    krd resourceProvider = T != null ? T.getResourceProvider() : null;
                    String[] strArr = new String[1];
                    boolean[] zArr = new boolean[1];
                    d01 h2 = de9.h(1, resourceProvider, context, false);
                    LinearLayout j = de9.j(context, 1);
                    vg0 vg0Var = new vg0(context);
                    TLRPC.User b2 = kq7.w1(fw0Var.a).b2(Long.valueOf(fw0Var.b));
                    je0 je0Var = new je0((krd) null);
                    je0Var.q(b2);
                    vg0Var.g(b2, je0Var);
                    j.addView(vg0Var, tzg.t(80, 80, 49, 0, 21, 0, 13));
                    int i = ord.A6;
                    TextView b = c9h.b(context, 20.0f, i, true, null);
                    b.setText(qo6.M0(2131752933, null));
                    b.setGravity(17);
                    j.addView(b, tzg.t(-1, -2, 7, 32, 0, 32, 10));
                    TextView b3 = c9h.b(context, 14.0f, i, false, null);
                    de9.q(null, null, 2131752934, new Object[]{dm3.G(null, null, b2)}, b3);
                    b3.setGravity(17);
                    j.addView(b3, tzg.t(-1, -2, 7, 32, 0, 32, 19));
                    xod xodVar = new xod(context, resourceProvider);
                    int i2 = -1;
                    ColorDrawable colorDrawable = new ColorDrawable(-1);
                    xodVar.setBackground(new kr2(colorDrawable, ord.X0(context, R.drawable.greydivider, ord.u0(ord.V6, resourceProvider))));
                    qsd.x(xodVar, colorDrawable, ord.U6, resourceProvider, PorterDuff.Mode.SRC_IN);
                    xodVar.setFixedSize(12);
                    j.addView(xodVar, tzg.t(-1, 12, 7, 0, 0, 0, 0));
                    or5 or5Var = new or5(context, resourceProvider);
                    or5Var.setText(qo6.M0(2131752935, null));
                    j.addView(or5Var, tzg.t(-1, -2, 7, 0, 0, 0, 0));
                    z71 z71Var = new z71(resourceProvider, context, true);
                    ArrayList arrayList = new ArrayList();
                    int i3 = 0;
                    while (i3 < h.size()) {
                        ew0 ew0Var = (ew0) h.get(i3);
                        boolean z2 = z;
                        dw0 dw0Var = new dw0(ew0Var, i3 < h.size() + (-1) ? z2 : false, context);
                        int i4 = ord.c6;
                        yw0 yw0Var2 = yw0Var;
                        e4a d0 = ord.d0(ord.u0(i4, resourceProvider), 2, i2);
                        msd M = qsd.M(i4);
                        dw0Var.setBackground(d0);
                        qsd.j(dw0Var, d0, null, M, resourceProvider);
                        int i5 = i2;
                        dw0Var.setOnClickListener(new wh((Object) strArr, (Object) ew0Var, (Object) arrayList, (Object) z71Var, (byte) 5));
                        j.addView(dw0Var, tzg.o(i5, 56));
                        arrayList.add(dw0Var);
                        i3++;
                        yw0Var = yw0Var2;
                        i2 = i5;
                        z = z2;
                    }
                    yw0 yw0Var3 = yw0Var;
                    z71Var.i(qo6.M0(2131752937, null), false, z);
                    z71Var.setEnabled(strArr[0] != null);
                    j.addView(z71Var, tzg.t(-1, 48, 7, 8, 8, 8, 4));
                    h2.Q = j;
                    h2.G(ord.b5);
                    z71Var.setOnClickListener(new wh((Object) zArr, (Object) yw0Var3, (Object) strArr, (Object) h2, (byte) 6));
                    h2.setOnDismissListener(new bh(zArr, yw0Var3, (byte) 6));
                    h2.show();
                } catch (Exception e) {
                    u(ey0Var, "secure_storage_failed", y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception unused) {
                u(ey0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    public final void R(String[] strArr, gy2 gy2Var) {
        for (String str : strArr) {
            if (getContext().checkSelfPermission(str) != 0) {
                this.c0 = new h57((Object) this, (Object) gy2Var, (Object) strArr, (byte) 28);
                Activity activity = this.d0;
                if (activity != null) {
                    activity.requestPermissions(strArr, 4000);
                    return;
                }
                return;
            }
        }
        gy2Var.accept(Boolean.TRUE);
    }

    public void S(String str, boolean z) {
        cy0 cy0Var = this.a;
        boolean z2 = cy0Var == null || !cy0Var.canGoBack();
        cy0 cy0Var2 = this.a;
        G(z2, cy0Var2 == null || !cy0Var2.canGoForward());
        cy0 cy0Var3 = this.a;
        if (cy0Var3 != null) {
            cy0Var3.b = true;
        }
        if (this.R) {
            e("setPageLoaded: already loaded");
            return;
        }
        ee0 ee0Var = this.s;
        if (!z || cy0Var3 == null || ee0Var == null) {
            if (cy0Var3 != null) {
                cy0Var3.setAlpha(1.0f);
            }
            if (ee0Var != null) {
                ee0Var.setAlpha(0.0f);
                ee0Var.setVisibility(8);
            }
        } else {
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.a, (Property<cy0, Float>) property, 1.0f), ObjectAnimator.ofFloat(ee0Var, (Property<ee0, Float>) property, 0.0f));
            animatorSet.addListener(new g0(this, (byte) 28));
            animatorSet.start();
        }
        this.b = str;
        e("setPageLoaded: isPageLoaded = true!");
        this.R = true;
        this.c.getClass();
    }

    public final void T(ey0 ey0Var, fw0 fw0Var, String str, String str2, String str3) {
        if (fw0Var == null || this.b0 == null) {
            return;
        }
        try {
            JSONObject c = d6h.c(str);
            String string = c.getString("req_id");
            try {
                String optString = c.optString("key");
                if (optString == null) {
                    u(ey0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                    return;
                }
                try {
                    try {
                        fw0Var.n(optString, c.optString("value"));
                        u(ey0Var, str2, x(string, "req_id"));
                    } catch (RuntimeException e) {
                        u(ey0Var, str3, y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused) {
                    u(ey0Var, str3, y("req_id", string, "error", "VALUE_INVALID"));
                }
            } catch (Exception unused2) {
                u(ey0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    public final void U() {
        cy0 cy0Var = this.a;
        if (cy0Var == null || !this.s0) {
            return;
        }
        cy0Var.removeJavascriptInterface("TelegramWebviewProxy");
        if (!k6f.a("WEB_MESSAGE_LISTENER")) {
            e("Bot WebMessageListener is unsupported; native bridge disabled");
            return;
        }
        Set singleton = Collections.singleton("*");
        cy0 cy0Var2 = this.a;
        byte b = 1;
        if (!cy0Var2.V) {
            h6f.a(cy0Var2, "TelegramWebviewProxyMessage", singleton, new tg0(cy0Var2, (byte) 16));
            this.a.V = true;
        }
        if (k6f.a("DOCUMENT_START_SCRIPT")) {
            cy0 cy0Var3 = this.a;
            if (cy0Var3.W == null) {
                boolean z = h6f.a;
                if (!k6f.d.b()) {
                    y5f.c("This method is not supported by the current version of the framework and the current WebView APK");
                    return;
                }
                m6f c = h6f.c(cy0Var3);
                cy0Var3.W = new g9a((ScriptHandlerBoundaryInterface) g11.a(ScriptHandlerBoundaryInterface.class, c.a.addDocumentStartJavaScript("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};", (String[]) singleton.toArray(new String[0]))), b);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(32:0|1|(1:3)|(1:5)|6|(2:7|8)|(3:10|(1:12)(1:93)|(23:14|15|(3:17|(1:21)|22)(1:91)|23|(1:25)(1:90)|26|(1:28)|29|(2:31|(1:33))|34|(1:36)|37|38|(5:40|(1:42)(1:(1:51)(1:52))|43|(2:45|(1:47)(1:48))|49)|53|54|(1:58)|59|(1:63)|64|(5:66|(1:68)|69|(1:71)|72)(5:76|(1:78)|79|(1:81)(1:(1:84))|82)|73|74))|94|15|(0)(0)|23|(0)(0)|26|(0)|29|(0)|34|(0)|37|38|(0)|53|54|(8:56|58|59|(2:61|63)|64|(0)(0)|73|74)|85|58|59|(0)|64|(0)(0)|73|74) */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ad, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ae, code lost:
    
        mk4.g(r0, true);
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
    public final void V(cy0 cy0Var, Object obj) {
        cy0 cy0Var2;
        WebSettings settings;
        File file;
        TLRPC.User user;
        boolean z;
        String str = "";
        cy0 cy0Var3 = this.a;
        if (cy0Var3 != null) {
            cy0Var3.destroy();
            removeView(this.a);
        }
        if (cy0Var != null) {
            an.F2(cy0Var);
        }
        try {
        } catch (Exception e) {
            mk4.g(e, true);
        }
        if (pxa.F0) {
            if (!(this.T0 != null)) {
                z = true;
                WebView.setWebContentsDebuggingEnabled(z);
                if (cy0Var != null) {
                    Context context = getContext();
                    boolean z2 = this.s0;
                    long j = 0;
                    if (z2 && (user = this.b0) != null) {
                        j = user.id;
                    }
                    cy0Var2 = new cy0(context, z2, j);
                } else {
                    cy0Var2 = cy0Var;
                }
                this.a = cy0Var2;
                if (this.s0) {
                    CookieManager cookieManager = CookieManager.getInstance();
                    cookieManager.setAcceptCookie(true);
                    cookieManager.setAcceptThirdPartyCookies(this.a, true);
                    CookieManager.getInstance().flush();
                    this.a.f = this.z0;
                } else {
                    cy0Var2.setBackgroundColor(h(ord.X5));
                }
                if (!kq7.w1(this.Q).r4.W1.f) {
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
                    int o = pxa.o();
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
                if (cy0Var == null && this.s0) {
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
                        cy0 cy0Var4 = this.a;
                        BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy2 = new BotWebViewContainer$WebViewProxy(cy0Var4, this);
                        this.y0 = botWebViewContainer$WebViewProxy2;
                        cy0Var4.addJavascriptInterface(botWebViewContainer$WebViewProxy2, "TelegramWebviewProxy");
                    } else if (cy0Var == null) {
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
        if (cy0Var != null) {
        }
        this.a = cy0Var2;
        if (this.s0) {
        }
        if (!kq7.w1(this.Q).r4.W1.f) {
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
            if (cy0Var == null) {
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
        if (cy0Var == null) {
        }
        addView(this.a);
        if (this.s0) {
        }
        H(this.a);
        U0 = false;
    }

    public final void W(int i, df dfVar, Runnable runnable) {
        if (dfVar == null || k(i)) {
            return;
        }
        dfVar.setOnDismissListener(new bh(this, runnable, (byte) 7));
        this.g0 = dfVar;
        dfVar.n0 = false;
        dfVar.show();
        if (this.P0 != i) {
            this.P0 = i;
            this.Q0 = 0;
            this.R0 = 0L;
        }
        this.Q0++;
    }

    public final void Y(String str) {
        g(qo6.M0(2131743328, "UnknownError").concat(str != null ? ": ".concat(str) : ""));
    }

    public final void a() {
        if (this.a != null || this.h) {
            return;
        }
        try {
            setupWebView(null);
        } catch (Throwable th) {
            mk4.g(th, true);
            this.s.setVisibility(8);
            this.h = true;
            this.f.setVisibility(0);
            cy0 cy0Var = this.a;
            if (cy0Var != null) {
                removeView(cy0Var);
            }
        }
    }

    public final void b(ey0 ey0Var, fw0 fw0Var, String str, String str2, String str3) {
        if (fw0Var == null || this.b0 == null) {
            return;
        }
        try {
            String string = d6h.c(str).getString("req_id");
            try {
                fw0Var.m(new JSONObject());
                u(ey0Var, str2, x(string, "req_id"));
            } catch (RuntimeException e) {
                u(ey0Var, str3, y("req_id", string, "error", e.getMessage()));
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    public final void c() {
        if (this.b0 == null) {
            return;
        }
        or0 or0Var = this.n0;
        if (or0Var == null) {
            this.n0 = or0.b(getContext(), this.Q, this.b0.id);
        } else {
            or0Var.f();
        }
    }

    public final ey0 d() {
        cy0 cy0Var = this.a;
        long j = this.w0;
        boolean z = this.x0;
        String str = this.K0;
        ey0 ey0Var = new ey0();
        ey0Var.c = this;
        ey0Var.d = cy0Var;
        ey0Var.a = j;
        ey0Var.b = z;
        ey0Var.e = str;
        return ey0Var;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        h57 h57Var;
        Uri[] uriArr;
        if (i == e38.w4) {
            cy0 cy0Var = this.a;
            if (cy0Var != null) {
                cy0Var.setBackgroundColor(h(ord.X5));
            }
            if (!this.u0) {
                int i3 = ord.tj;
                int h = h(i3);
                this.t0 = h;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN);
                ee0 ee0Var = this.s;
                ee0Var.setColorFilter(porterDuffColorFilter);
                j0c j0cVar = this.r;
                if (j0cVar != null) {
                    j0cVar.m = Integer.valueOf(this.t0);
                    this.r.d(1.0f, i3, this.e);
                }
                ee0Var.invalidate();
            }
            w();
            return;
        }
        if (i != e38.l5) {
            if (i == e38.m5) {
                int intValue = ((Integer) objArr[0]).intValue();
                if (intValue != 4000 || (h57Var = this.c0) == null) {
                    return;
                }
                h57Var.run();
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
                RectF rectF = an.P;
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
            if (an.n0) {
                return true;
            }
            if (getLayerType() == 2 && !canvas.isHardwareAccelerated()) {
                return true;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(String str) {
        mk4.b("[webviewcontainer] #" + this.S0 + " " + str);
    }

    public final void f() {
        e("destroyWebView preserving=" + this.F0);
        cy0 cy0Var = this.a;
        if (cy0Var != null) {
            if (cy0Var.getParent() != null) {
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
            nt0 nt0Var = this.o0;
            if (nt0Var != null) {
                nt0Var.f.remove(this.O0);
                this.o0 = null;
                this.N0 = null;
            }
        }
    }

    public final void g(String str) {
        new x51(this, this.e).Q(R.raw.error, 36, str).j();
    }

    public BotWebViewContainer$BotWebViewProxy getBotProxy() {
        return this.v0;
    }

    public int getMinHeight() {
        if (!(getParent() instanceof m52)) {
            return 0;
        }
        m52 m52Var = (m52) getParent();
        if (m52Var.N) {
            return (int) ((m52Var.getMeasuredHeight() - m52Var.getOffsetY()) + this.D0);
        }
        return 0;
    }

    public String getOriginHost() {
        cy0 cy0Var = this.a;
        if (cy0Var == null) {
            return null;
        }
        return i(cy0Var.getUrl());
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

    public cy0 getWebView() {
        return this.a;
    }

    public final int h(int i) {
        krd krdVar = this.e;
        return krdVar != null ? krdVar.h(i) : ord.v0(null, i, false);
    }

    public final void j(ey0 ey0Var, fw0 fw0Var, String str, String str2, String str3) {
        Object obj;
        JSONObject jSONObject;
        if (fw0Var == null || this.b0 == null) {
            return;
        }
        try {
            JSONObject c = d6h.c(str);
            String string = c.getString("req_id");
            try {
                String optString = c.optString("key");
                if (optString == null) {
                    u(ey0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                    return;
                }
                try {
                    Pair f = fw0Var.f(optString);
                    if (!fw0Var.d || (obj = f.first) != null) {
                        u(ey0Var, str2, y("req_id", string, "value", f.first));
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
                    u(ey0Var, str2, jSONObject);
                } catch (RuntimeException e) {
                    u(ey0Var, str3, y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception unused2) {
                u(ey0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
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
        if ((this.R || z2) && (z3 = this.s0) && (getParent() instanceof m52)) {
            m52 m52Var = (m52) getParent();
            byte b = 0;
            if (z) {
                this.S = m52Var.getSwipeOffsetY() == m52Var.getTopActionBarOffsetY() + (-m52Var.getOffsetY());
            }
            int max = Math.max(getMinHeight(), (int) (m52Var.getTopActionBarOffsetY() + ((m52Var.getMeasuredHeight() - m52Var.getOffsetY()) - m52Var.getSwipeOffsetY()) + this.D0));
            if (!z2 && max == this.A0 && this.B0 == z && this.C0 == this.S) {
                return;
            }
            this.A0 = max;
            this.B0 = z;
            this.C0 = this.S;
            String str = "{height:" + (max / an.p) + ",is_state_stable:" + z + ",is_expanded:" + this.S + "}";
            if (!z3 || o()) {
                e38.f(this.Q).d(new ax0(this, qz6.n("window.Telegram.WebView.receiveEvent('viewport_changed', ", str, ");"), b));
            } else {
                e("notifyEvent viewport_changed dropped for untrusted document");
            }
        }
    }

    public final boolean m(ey0 ey0Var) {
        boolean z;
        if (ey0Var == null) {
            return false;
        }
        String str = (String) ey0Var.e;
        if (((hy0) ey0Var.c) != this || ((cy0) ey0Var.d) != this.a || ey0Var.a != this.w0 || (z = ey0Var.b) != this.x0) {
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
        e38.e().b(this, e38.w4);
        e38.e().b(this, e38.l5);
        e38.e().b(this, e38.m5);
        setTag(R.id.bulletin_delegate_tag, new i00(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e("detached");
        e38.e().n(this, e38.w4);
        e38.e().n(this, e38.l5);
        e38.e().n(this, e38.m5);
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
        TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j));
        TLRPC.UserFull c2 = kq7.w1(i).c2(j);
        String p = zfe.p(b2);
        ee0 ee0Var = this.s;
        if (p != null && p.equals("DurgerKingBot")) {
            ee0Var.setVisibility(0);
            ee0Var.setAlpha(1.0f);
            ee0Var.p(null, null, k0c.g(R.raw.durgerking_placeholder, Integer.valueOf(h(ord.U6))));
            setupFlickerParams(false);
            return;
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = q57.e0(i).b.bots;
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
                tL_attachMenuBotIcon = q57.m0(tL_attachMenuBot);
            } else {
                z = false;
            }
            if (tL_attachMenuBotIcon != null) {
                ee0Var.setVisibility(0);
                ee0Var.setAlpha(1.0f);
                ee0Var.m(oz5.b(tL_attachMenuBotIcon.icon), null, null, tL_attachMenuBot);
                setupFlickerParams(z);
                return;
            }
            return;
        }
        krd krdVar = this.e;
        if (c2 != null && (botInfo = c2.bot_info) != null && (botappsettings = botInfo.app_settings) != null && botappsettings.placeholder_svg_path != null) {
            ee0Var.setVisibility(0);
            ee0Var.setAlpha(1.0f);
            j0c i4 = k0c.i(512, 512, c2.bot_info.app_settings.placeholder_svg_path);
            this.r = i4;
            if (i4 != null) {
                i4.m = Integer.valueOf(this.t0);
                this.r.d(1.0f, ord.tj, krdVar);
            }
            ee0Var.p(null, null, this.r);
            setupFlickerParams(true);
            return;
        }
        Path path = new Path();
        RectF rectF = an.P;
        rectF.set(106.66499f, 106.66499f, 240.355f, 240.355f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 106.66499f, 405.335f, 240.355f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(106.66499f, 271.645f, 240.355f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 271.645f, 405.335f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        ee0Var.setVisibility(0);
        ee0Var.setAlpha(1.0f);
        j0c i5 = k0c.i(512, 512, path);
        this.r = i5;
        if (i5 != null) {
            i5.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, ord.tj, krdVar);
        }
        ee0Var.p(null, null, this.r);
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
        e38.f(i).d(new ax0(this, str, (byte) 1));
    }

    public final void s(ey0 ey0Var) {
        if (this.b0 != null) {
            c();
            or0 or0Var = this.n0;
            if (or0Var == null) {
                return;
            }
            try {
                u(ey0Var, "biometry_info_received", or0Var.e());
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    public void setBotUser(TLRPC.User user) {
        this.b0 = user;
    }

    public void setDelegate(kx0 kx0Var) {
        this.c = kx0Var;
    }

    public void setFlickerViewColor(int i) {
        int a = an.B(i) > 0.7f ? ord.a(0.0f, -0.15f, i) : ord.a(0.025f, 0.15f, i);
        if (this.t0 == a) {
            return;
        }
        this.t0 = a;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(a, PorterDuff.Mode.SRC_IN);
        ee0 ee0Var = this.s;
        ee0Var.setColorFilter(porterDuffColorFilter);
        j0c j0cVar = this.r;
        if (j0cVar != null) {
            j0cVar.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, ord.tj, this.e);
        }
        this.u0 = true;
        ee0Var.invalidate();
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
        cy0 cy0Var = this.a;
        if (cy0Var != null) {
            cy0Var.setCloseListener(runnable);
        }
    }

    public void setOnVerifiedAge(nhe nheVar) {
        this.T0 = nheVar;
    }

    public void setOpener(cy0 cy0Var) {
        cy0 cy0Var2;
        this.z0 = cy0Var;
        if (this.s0 || (cy0Var2 = this.a) == null) {
            return;
        }
        cy0Var2.f = cy0Var;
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

    public void setWasOpenedByBot(o6f o6fVar) {
        this.J0 = o6fVar;
    }

    public void setWasOpenedByLinkIntent(boolean z) {
        this.I0 = z;
    }

    public void setWebViewProgressListener(gy2 gy2Var) {
        this.x = gy2Var;
    }

    public void setWebViewScrollListener(gy0 gy0Var) {
        this.d = gy0Var;
        cy0 cy0Var = this.a;
        if (cy0Var != null) {
            cy0Var.f(this, gy0Var);
        }
    }

    public final void u(ey0 ey0Var, String str, JSONObject jSONObject) {
        if (m(ey0Var)) {
            v(str, jSONObject);
            return;
        }
        e("notifyEvent " + str + " dropped after document change");
    }

    @Override // hrd
    public final void updateColors() {
        ee0 ee0Var;
        int h;
        try {
            if (this.a != null && (h = h(ord.X5)) != this.G0) {
                this.G0 = h;
                this.a.setBackgroundColor(h);
            }
            if (this.u0 || (ee0Var = this.s) == null) {
                return;
            }
            int i = this.t0;
            int i2 = ord.tj;
            if (i != h(i2)) {
                int h2 = h(i2);
                this.t0 = h2;
                ee0Var.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                j0c j0cVar = this.r;
                if (j0cVar != null) {
                    j0cVar.m = Integer.valueOf(this.t0);
                }
                ee0Var.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void v(String str, JSONObject jSONObject) {
        if (this.s0 && !o()) {
            e("notifyEvent " + str + " dropped for untrusted document");
            return;
        }
        e("notifyEvent " + str);
        e38.f(this.Q).d(new ax0(this, "window.Telegram.WebView.receiveEvent('" + str + "', " + jSONObject + ");", (byte) 0));
    }

    public final void w() {
        JSONObject jSONObject;
        JSONObject u;
        try {
            u = nz0.u(this.e, true);
        } catch (Exception e) {
            mk4.g(e, true);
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

    public void I(cy0 cy0Var) {
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setKeyboardFocusable(boolean z) {
    }

    public void B(boolean z, String str) {
    }

    public void G(boolean z, boolean z2) {
    }
}
