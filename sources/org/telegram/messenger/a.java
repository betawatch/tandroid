package org.telegram.messenger;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.utils.twidget.WidgetEngineService;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class a extends Application {
    public static volatile boolean H = true;
    public static volatile boolean I = true;
    public static boolean J = false;
    public static volatile long K = 0;
    public static b L = null;
    public static wii M = null;
    public static oh2 N = null;
    public static a a = null;
    public static volatile Context b = null;
    public static volatile NetworkInfo c = null;
    public static volatile Handler d = null;
    public static ConnectivityManager e = null;
    public static volatile boolean f = false;
    public static volatile jt h = null;
    public static long n = 0;
    public static int r = -1;
    public static long s = 0;
    public static volatile boolean w = false;
    public static volatile boolean x = true;
    public static volatile boolean y = true;

    public static void a(Throwable th) {
        ((ApplicationLoaderImpl) a).getClass();
        try {
            uk4 uk4Var = (uk4) rk4.c().b(uk4.class);
            if (uk4Var == null) {
                throw new NullPointerException("FirebaseCrashlytics component is not present.");
            }
            if (th == null) {
                Log.w("FirebaseCrashlytics", "A null value was passed to recordException. Ignoring.", null);
                return;
            }
            be1 be1Var = uk4Var.a;
            Map map = Collections.EMPTY_MAP;
            ((p03) ((f17) be1Var.n).b).a(new kv2(be1Var, th));
        } catch (Throwable th2) {
            qe4.g(th2, false);
        }
    }

    public static void c(boolean z) {
        if (z || c == null) {
            try {
                ConnectivityManager connectivityManager = e;
                if (connectivityManager == null) {
                    connectivityManager = (ConnectivityManager) b.getSystemService("connectivity");
                    e = connectivityManager;
                }
                c = connectivityManager.getActiveNetworkInfo();
                if (Build.VERSION.SDK_INT < 24 || h != null) {
                    return;
                }
                h = new jt();
                e.registerDefaultNetworkCallback(h);
            } catch (Throwable unused) {
            }
        }
    }

    public static void d() {
        a.getClass();
    }

    public static int e() {
        int i;
        try {
            c(false);
            if (c != null) {
                if (c.getType() == 1 || c.getType() == 9) {
                    if (Build.VERSION.SDK_INT >= 24 && (((i = r) == 0 || i == 1) && System.currentTimeMillis() - n < 5000)) {
                        return r;
                    }
                    if (e.isActiveNetworkMetered()) {
                        r = 0;
                    } else {
                        r = 1;
                    }
                    n = System.currentTimeMillis();
                    return r;
                }
                if (c.isRoaming()) {
                    return 2;
                }
            }
            return 0;
        } catch (Exception e2) {
            qe4.g(e2, true);
            return 0;
        }
    }

    public static int f() {
        if (n()) {
            return 1;
        }
        return s() ? 2 : 0;
    }

    public static File h() {
        for (int i = 0; i < 10; i++) {
            File filesDir = b.getFilesDir();
            if (filesDir != null) {
                return filesDir;
            }
        }
        try {
            File file = new File(b.getApplicationInfo().dataDir, "files");
            file.mkdirs();
            return file;
        } catch (Exception e2) {
            qe4.g(e2, true);
            return new File("/data/data/org.telegram.messenger/files");
        }
    }

    public static ILocationServiceProvider i() {
        if (N == null) {
            a.getClass();
            oh2 oh2Var = new oh2((byte) 19);
            N = oh2Var;
            oh2Var.init(b);
        }
        return N;
    }

    public static IMapsProvider j() {
        wii wiiVar = M;
        if (wiiVar != null) {
            return wiiVar;
        }
        a.getClass();
        wii wiiVar2 = new wii((byte) 21);
        M = wiiVar2;
        return wiiVar2;
    }

    public static PushListenerController.IPushListenerServiceProvider k() {
        b bVar = L;
        if (bVar != null) {
            return bVar;
        }
        a.getClass();
        b bVar2 = b.b;
        L = bVar2;
        return bVar2;
    }

    public static void l() {
        a.getClass();
    }

    public static void m() {
        a.getClass();
    }

    public static boolean n() {
        try {
            c(false);
            if (c != null && (c.getType() == 1 || c.getType() == 9)) {
                NetworkInfo.State state = c.getState();
                if (state != NetworkInfo.State.CONNECTED && state != NetworkInfo.State.CONNECTING) {
                    if (state == NetworkInfo.State.SUSPENDED) {
                    }
                }
                return true;
            }
            return false;
        } catch (Exception e2) {
            qe4.g(e2, true);
            return false;
        }
    }

    public static boolean o() {
        try {
            c(false);
            if (c != null && (c.getType() == 1 || c.getType() == 9)) {
                if (c.getState() == NetworkInfo.State.CONNECTED) {
                    return true;
                }
            }
            return false;
        } catch (Exception e2) {
            qe4.g(e2, true);
            return false;
        }
    }

    public static boolean p() {
        try {
            c(false);
            if (c != null && c.getType() == 0) {
                int subtype = c.getSubtype();
                if (subtype == 1 || subtype == 2 || subtype == 4 || subtype == 7 || subtype == 11) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static void q() {
        a.getClass();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
    
        if (r1.isConnectedOrConnecting() == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean r() {
        NetworkInfo networkInfo;
        boolean z = true;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) b.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if ((activeNetworkInfo == null || (!activeNetworkInfo.isConnectedOrConnecting() && !activeNetworkInfo.isAvailable())) && ((networkInfo = connectivityManager.getNetworkInfo(0)) == null || !networkInfo.isConnectedOrConnecting())) {
                NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(1);
                if (networkInfo2 != null) {
                }
                z = false;
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
        boolean z2 = n21.a;
        return z;
    }

    public static boolean s() {
        try {
            c(false);
            if (c != null) {
                if (c.isRoaming()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e2) {
            qe4.g(e2, true);
            return false;
        }
    }

    public static void t() {
        a.getClass();
    }

    public static void v() {
        byte b2;
        if (f || b == null) {
            return;
        }
        byte b3 = 1;
        f = true;
        jo7.c(b);
        try {
            rf6.D0();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        byte b4 = 0;
        try {
            e = (ConnectivityManager) b.getSystemService("connectivity");
            b.registerReceiver(new gt(b4), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        try {
            IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            b.registerReceiver(new gt((byte) 3), intentFilter);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        try {
            a3i.h(b.registerReceiver(new gt(b3), new IntentFilter("android.intent.action.BATTERY_CHANGED")));
        } catch (Throwable th) {
            qe4.g(th, true);
        }
        try {
            w = ((PowerManager) b.getSystemService("power")).isScreenOn();
            if (n21.a) {
                qe4.b("screen state = " + w);
            }
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        oia.s();
        i9i.a = b.getSharedPreferences("webview_bots", 0);
        int i = 0;
        while (true) {
            b2 = 4;
            if (i >= 4) {
                break;
            }
            zhf.h(i).r();
            gg7.w1(i);
            if (i == 0) {
                oia.g = "__FIREBASE_GENERATING_SINCE_" + ConnectionsManager.getInstance(i).getCurrentTime() + "__";
            } else {
                ConnectionsManager.getInstance(i);
            }
            s8d f2 = zhf.h(i).f();
            if (f2 != null) {
                gg7.w1(i).n4(f2, true, false);
                wi7 messagesStorage = hba.B(i).getMessagesStorage();
                messagesStorage.a.b(new sg7(messagesStorage, (byte) 27));
                String i2 = sc4.i(i);
                if (i2 != null) {
                    sc4.e.postRunnable(new av2(i2, b3));
                }
            }
            i++;
        }
        ((a) b).getClass();
        pm.i3(new ud((byte) 8), 1000L);
        if (n21.a) {
            qe4.b("app initied");
        }
        MediaController.x();
        for (int i3 = 0; i3 < 4; i3++) {
            uv2 r2 = uv2.r(i3);
            r2.a = null;
            Utilities.e.b(new yu2(r2, b4));
            ls3.q(i3);
        }
        wj0.h().q();
        pm.i3(new ud(b2), 3000L);
    }

    public static void w() {
        SharedPreferences h1 = gg7.h1();
        if (!(h1.contains("pushService") ? h1.getBoolean("pushService", true) : gg7.w1(zhf.w0).d4.getBoolean("keepAliveService", false))) {
            b.stopService(new Intent(b, (Class<?>) NotificationsService.class));
        } else {
            try {
                b.startService(new Intent(b, (Class<?>) NotificationsService.class));
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final boolean b(Context context) {
        if (Build.VERSION.SDK_INT < 26 || b.getPackageManager().canRequestPackageInstalls()) {
            return true;
        }
        sk.j(context, null).show();
        return false;
    }

    public final File g() {
        ij0 e2 = ij0.e();
        if (e2.d == null) {
            return null;
        }
        File file = new File(e2.d);
        if (file.exists()) {
            return file;
        }
        e2.d = null;
        e2.f();
        return null;
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (WidgetEngineService.d()) {
            return;
        }
        try {
            rf6.D0().W0(configuration);
            pm.v(b, configuration);
            VideoCapturerDevice.checkScreenCapturerSize();
            pm.d3();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.app.Application
    public final void onCreate() {
        String str;
        a = this;
        try {
            b = getApplicationContext();
        } catch (Throwable unused) {
        }
        super.onCreate();
        if (WidgetEngineService.d()) {
            return;
        }
        Typeface typeface = pm.a;
        if (n21.a) {
            qe4.b("Hello World!");
            StringBuilder sb = new StringBuilder("app start time = ");
            long elapsedRealtime = SystemClock.elapsedRealtime();
            s = elapsedRealtime;
            qp8.r(elapsedRealtime, sb);
            try {
                PackageInfo packageInfo = b.getPackageManager().getPackageInfo(b.getPackageName(), 0);
                int i = packageInfo.versionCode % 10;
                if (i == 1 || i == 2) {
                    str = "store bundled " + Build.CPU_ABI + " " + Build.CPU_ABI2;
                } else {
                    t();
                    str = "universal " + Build.CPU_ABI + " " + Build.CPU_ABI2;
                }
                Locale locale = Locale.US;
                String str2 = packageInfo.versionName;
                int i2 = packageInfo.versionCode;
                qe4.b("buildVersion = ".concat("v" + str2 + " (" + (i2 / 10) + "[" + (i2 % 10) + "]) " + str));
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
            StringBuilder sb2 = new StringBuilder("device = manufacturer=");
            sb2.append(Build.MANUFACTURER);
            sb2.append(", device=");
            sb2.append(Build.DEVICE);
            sb2.append(", model=");
            sb2.append(Build.MODEL);
            sb2.append(", product=");
            dd8.q(Build.PRODUCT, sb2);
        }
        if (b == null) {
            b = getApplicationContext();
        }
        jo7.c(b);
        try {
            ConnectionsManager.native_setJava(false);
            new ht(this);
            new d1(new ud((byte) 5));
            if (n21.a) {
                qe4.b("load libs time = " + (SystemClock.elapsedRealtime() - s));
            }
            d = new Handler(b.getMainLooper());
            pm.h3(new ud((byte) 6));
            u56[] values = u56.values();
            int length = values.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    f2i.b(u56.h);
                    break;
                } else if (f2i.a(values[i3])) {
                    break;
                } else {
                    i3++;
                }
            }
            h29 h29Var = h29.c;
            for (int i4 = 0; i4 < 4; i4++) {
                ws7.f(i4).a(h29Var, ws7.V1);
            }
            ws7.e().a(h29Var, ws7.K4);
            ws7.e().a(h29Var, ws7.J4);
        } catch (UnsatisfiedLinkError unused2) {
            throw new RuntimeException("can't load native libraries " + Build.CPU_ABI + " lookup folder " + jo7.a());
        }
    }

    public abstract boolean u(Activity activity, TLRPC.Document document);
}
