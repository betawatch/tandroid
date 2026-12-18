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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class a extends Application {
    public static volatile boolean H = true;
    public static volatile boolean I = true;
    public static boolean J = false;
    public static volatile long K = 0;
    public static b L = null;
    public static ewe M = null;
    public static re3 N = null;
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
            dq4 dq4Var = (dq4) aq4.c().b(dq4.class);
            if (dq4Var == null) {
                throw new NullPointerException("FirebaseCrashlytics component is not present.");
            }
            if (th == null) {
                Log.w("FirebaseCrashlytics", "A null value was passed to recordException. Ignoring.", null);
                return;
            }
            ef1 ef1Var = dq4Var.a;
            Map map = Collections.EMPTY_MAP;
            ((d43) ((p97) ef1Var.n).b).a(new xy2(ef1Var, th));
        } catch (Throwable th2) {
            pj4.g(th2, false);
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
            pj4.g(e2, true);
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
            pj4.g(e2, true);
            return new File("/data/data/org.telegram.messenger/files");
        }
    }

    public static ILocationServiceProvider i() {
        if (N == null) {
            a.getClass();
            re3 re3Var = new re3((byte) 11);
            N = re3Var;
            re3Var.init(b);
        }
        return N;
    }

    public static IMapsProvider j() {
        ewe eweVar = M;
        if (eweVar != null) {
            return eweVar;
        }
        a.getClass();
        ewe eweVar2 = new ewe();
        M = eweVar2;
        return eweVar2;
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
            pj4.g(e2, true);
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
            pj4.g(e2, true);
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
            pj4.g(e2, true);
        }
        boolean z2 = g31.a;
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
            pj4.g(e2, true);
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
        ix7.c(b);
        try {
            on6.D0();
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
            fk6.h(b.registerReceiver(new ts(b3), new IntentFilter("android.intent.action.BATTERY_CHANGED")));
        } catch (Throwable th) {
            pj4.g(th, true);
        }
        try {
            w = ((PowerManager) b.getSystemService("power")).isScreenOn();
            if (g31.a) {
                pj4.b("screen state = " + w);
            }
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        hwa.s();
        alf.a = b.getSharedPreferences("webview_bots", 0);
        int i = 0;
        while (true) {
            b2 = 4;
            if (i >= 4) {
                break;
            }
            ztc.h(i).r();
            ep7.s1(i);
            if (i == 0) {
                hwa.g = "__FIREBASE_GENERATING_SINCE_" + ConnectionsManager.getInstance(i).getCurrentTime() + "__";
            } else {
                ConnectionsManager.getInstance(i);
            }
            TLRPC.User f2 = ztc.h(i).f();
            if (f2 != null) {
                ep7.s1(i).j4(f2, true, false);
                sr7 messagesStorage = noa.B(i).getMessagesStorage();
                messagesStorage.a.b(new qp7(messagesStorage, (byte) 27));
                String i2 = qh4.i(i);
                if (i2 != null) {
                    qh4.e.postRunnable(new my2(i2, b3));
                }
            }
            i++;
        }
        ((a) b).getClass();
        cm.g3(new vc((byte) 8), 1000L);
        if (g31.a) {
            pj4.b("app initied");
        }
        MediaController.x();
        for (int i3 = 0; i3 < 4; i3++) {
            gz2 r2 = gz2.r(i3);
            r2.a = null;
            Utilities.e.b(new ly2(r2, b4));
            bw3.q(i3);
        }
        yj0.h().q();
        cm.g3(new vc(b2), 3000L);
    }

    public static void w() {
        SharedPreferences f1 = ep7.f1();
        if (!(f1.contains("pushService") ? f1.getBoolean("pushService", true) : ep7.s1(ztc.w0).d4.getBoolean("keepAliveService", false))) {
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
        ek.j(context, null).show();
        return false;
    }

    public final File g() {
        kj0 e2 = kj0.e();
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
            on6.D0().W0(configuration);
            cm.v(b, configuration);
            VideoCapturerDevice.checkScreenCapturerSize();
            cm.b3();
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
        Typeface typeface = cm.a;
        if (g31.a) {
            pj4.b("Hello World!");
            StringBuilder sb = new StringBuilder("app start time = ");
            long elapsedRealtime = SystemClock.elapsedRealtime();
            s = elapsedRealtime;
            wz8.r(elapsedRealtime, sb);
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
                pj4.b("buildVersion = ".concat("v" + str2 + " (" + (i2 / 10) + "[" + (i2 % 10) + "]) " + str));
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
            StringBuilder sb2 = new StringBuilder("device = manufacturer=");
            sb2.append(Build.MANUFACTURER);
            sb2.append(", device=");
            sb2.append(Build.DEVICE);
            sb2.append(", model=");
            sb2.append(Build.MODEL);
            sb2.append(", product=");
            le9.s(Build.PRODUCT, sb2);
        }
        if (b == null) {
            b = getApplicationContext();
        }
        ix7.c(b);
        try {
            ConnectionsManager.native_setJava(false);
            new us(this);
            new d1(new vc((byte) 5));
            if (g31.a) {
                pj4.b("load libs time = " + (SystemClock.elapsedRealtime() - s));
            }
            d = new Handler(b.getMainLooper());
            cm.f3(new vc((byte) 6));
            ce6[] values = ce6.values();
            int length = values.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    ydf.b(ce6.h);
                    break;
                } else if (ydf.a(values[i3])) {
                    break;
                } else {
                    i3++;
                }
            }
            id9 id9Var = id9.c;
            for (int i4 = 0; i4 < 4; i4++) {
                v18.f(i4).a(id9Var, v18.V1);
            }
            v18.e().a(id9Var, v18.G4);
            v18.e().a(id9Var, v18.F4);
        } catch (UnsatisfiedLinkError unused2) {
            throw new RuntimeException("can't load native libraries " + Build.CPU_ABI + " lookup folder " + ix7.a());
        }
    }

    public abstract boolean u(Activity activity, TLRPC.Document document);
}
