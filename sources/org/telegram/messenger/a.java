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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class a extends Application {
    public static volatile boolean E = true;
    public static volatile boolean F = true;
    public static boolean G = false;
    public static volatile long H = 0;
    public static b I = null;
    public static i7f J = null;
    public static wn3 K = null;
    public static a a = null;
    public static volatile Context b = null;
    public static volatile NetworkInfo c = null;
    public static volatile Handler d = null;
    public static ConnectivityManager e = null;
    public static volatile boolean f = false;
    public static volatile vs h = null;
    public static long n = 0;
    public static int r = -1;
    public static long s = 0;
    public static volatile boolean w = false;
    public static volatile boolean x = true;
    public static volatile boolean y = true;

    public static void a(Throwable th) {
        ((ApplicationLoaderImpl) a).getClass();
        try {
            rj4 rj4Var = (rj4) oj4.c().b(rj4.class);
            if (rj4Var == null) {
                throw new NullPointerException("FirebaseCrashlytics component is not present.");
            }
            if (th == null) {
                Log.w("FirebaseCrashlytics", "A null value was passed to recordException. Ignoring.", null);
                return;
            }
            ae1 ae1Var = rj4Var.a;
            Map map = Collections.EMPTY_MAP;
            ((n13) ((oz6) ae1Var.n).b).a(new hw2(ae1Var, th));
        } catch (Throwable th2) {
            fd4.g(th2, false);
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
                h = new vs();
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
            fd4.g(e2, true);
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
            fd4.g(e2, true);
            return new File("/data/data/org.telegram.messenger/files");
        }
    }

    public static ILocationServiceProvider i() {
        if (K == null) {
            a.getClass();
            wn3 wn3Var = new wn3((byte) 7);
            K = wn3Var;
            wn3Var.init(b);
        }
        return K;
    }

    public static IMapsProvider j() {
        i7f i7fVar = J;
        if (i7fVar != null) {
            return i7fVar;
        }
        a.getClass();
        i7f i7fVar2 = new i7f((byte) 20);
        J = i7fVar2;
        return i7fVar2;
    }

    public static PushListenerController.IPushListenerServiceProvider k() {
        b bVar = I;
        if (bVar != null) {
            return bVar;
        }
        a.getClass();
        b bVar2 = b.b;
        I = bVar2;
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
            fd4.g(e2, true);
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
            fd4.g(e2, true);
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
            fd4.g(e2, true);
        }
        boolean z2 = f21.a;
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
            fd4.g(e2, true);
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
        um7.c(b);
        try {
            nd6.D0();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        byte b4 = 0;
        try {
            e = (ConnectivityManager) b.getSystemService("connectivity");
            b.registerReceiver(new ts(b4), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        try {
            IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            b.registerReceiver(new ts((byte) 3), intentFilter);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        try {
            ga6.h(b.registerReceiver(new ts(b3), new IntentFilter("android.intent.action.BATTERY_CHANGED")));
        } catch (Throwable th) {
            fd4.g(th, true);
        }
        try {
            w = ((PowerManager) b.getSystemService("power")).isScreenOn();
            if (f21.a) {
                fd4.b("screen state = " + w);
            }
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        rha.s();
        f2f.a = b.getSharedPreferences("webview_bots", 0);
        int i = 0;
        while (true) {
            b2 = 4;
            if (i >= 4) {
                break;
            }
            aec.h(i).r();
            ye7.t1(i);
            if (i == 0) {
                rha.g = "__FIREBASE_GENERATING_SINCE_" + ConnectionsManager.getInstance(i).getCurrentTime() + "__";
            } else {
                ConnectionsManager.getInstance(i);
            }
            TLRPC.User f2 = aec.h(i).f();
            if (f2 != null) {
                ye7.t1(i).j4(f2, true, false);
                nh7 messagesStorage = jaa.B(i).getMessagesStorage();
                messagesStorage.a.c(new lf7(messagesStorage, (byte) 25));
                String i2 = hb4.i(i);
                if (i2 != null) {
                    hb4.e.postRunnable(new wv2(i2, b3));
                }
            }
            i++;
        }
        ((a) b).getClass();
        hm.d3(new kd((byte) 8), 1000L);
        if (f21.a) {
            fd4.b("app initied");
        }
        MediaController.z();
        for (int i3 = 0; i3 < 4; i3++) {
            rw2 r2 = rw2.r(i3);
            r2.a = null;
            Utilities.e.c(new vv2(r2, b4));
            sr3.q(i3);
        }
        dj0.h().q();
        hm.d3(new kd(b2), 3000L);
    }

    public static void w() {
        SharedPreferences g1 = ye7.g1();
        if (!(g1.contains("pushService") ? g1.getBoolean("pushService", true) : ye7.t1(aec.t0).Y3.getBoolean("keepAliveService", false))) {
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
        jk.j(context, null).show();
        return false;
    }

    public final File g() {
        pi0 e2 = pi0.e();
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
        try {
            nd6.D0().W0(configuration);
            hm.v(b, configuration);
            VideoCapturerDevice.checkScreenCapturerSize();
            hm.Y2();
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
        Typeface typeface = hm.a;
        if (f21.a) {
            fd4.b("Hello World!");
            StringBuilder sb = new StringBuilder("app start time = ");
            long elapsedRealtime = SystemClock.elapsedRealtime();
            s = elapsedRealtime;
            um8.q(elapsedRealtime, sb);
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
                fd4.b("buildVersion = ".concat("v" + str2 + " (" + (i2 / 10) + "[" + (i2 % 10) + "]) " + str));
            } catch (Exception e2) {
                fd4.g(e2, true);
            }
            StringBuilder sb2 = new StringBuilder("device = manufacturer=");
            sb2.append(Build.MANUFACTURER);
            sb2.append(", device=");
            sb2.append(Build.DEVICE);
            sb2.append(", model=");
            sb2.append(Build.MODEL);
            sb2.append(", product=");
            mk9.s(Build.PRODUCT, sb2);
        }
        if (b == null) {
            b = getApplicationContext();
        }
        um7.c(b);
        try {
            ConnectionsManager.native_setJava(false);
            new us(this);
            new e1(new kd((byte) 5));
            if (f21.a) {
                fd4.b("load libs time = " + (SystemClock.elapsedRealtime() - s));
            }
            d = new Handler(b.getMainLooper());
            hm.c3(new kd((byte) 6));
            d46[] values = d46.values();
            int length = values.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    cve.b(d46.h);
                    break;
                } else if (cve.a(values[i3])) {
                    break;
                } else {
                    i3++;
                }
            }
            xz8 xz8Var = xz8.c;
            for (int i4 = 0; i4 < 4; i4++) {
                op7.f(i4).a(xz8Var, op7.T1);
            }
            op7.e().a(xz8Var, op7.E4);
            op7.e().a(xz8Var, op7.D4);
        } catch (UnsatisfiedLinkError unused2) {
            throw new RuntimeException("can't load native libraries " + Build.CPU_ABI + " lookup folder " + um7.a());
        }
    }

    public abstract boolean u(Activity activity, TLRPC.Document document);
}
