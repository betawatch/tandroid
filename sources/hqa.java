// default package

import android.app.ActivityManager;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import j$.util.Objects;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class hqa {
    public static boolean A;
    public static boolean A0;
    public static boolean A1;
    public static boolean B;
    public static boolean B0;
    public static int C;
    public static int C0;
    public static boolean D;
    public static boolean D0;
    public static int E;
    public static boolean E0;
    public static int F;
    public static boolean F0;
    public static int G;
    public static boolean G0;
    public static int H;
    public static boolean H0;
    public static int I;
    public static boolean I0;
    public static long J;
    public static boolean J0;
    public static int K;
    public static boolean K0;
    public static long L;
    public static boolean L0;
    public static int M;
    public static boolean M0;
    public static boolean N;
    public static boolean N0;
    public static boolean O;
    public static boolean O0;
    public static boolean P;
    public static int P0;
    public static int Q;
    public static boolean Q0;
    public static boolean R;
    public static boolean R0;
    public static boolean S;
    public static boolean S0;
    public static boolean T;
    public static int T0;
    public static boolean U;
    public static boolean U0;
    public static boolean V;
    public static int V0;
    public static boolean W;
    public static int W0;
    public static boolean X;
    public static boolean X0;
    public static boolean Y;
    public static int Y0;
    public static int Z;
    public static int Z0;
    public static boolean a;
    public static int a0;
    public static int a1;
    public static Boolean b;
    public static boolean b0;
    public static int b1;
    public static String c;
    public static String c0;
    public static int c1;
    public static final HashSet d;
    public static String d0;
    public static boolean d1;
    public static int e;
    public static HashMap e0;
    public static boolean e1;
    public static String f;
    public static int f0;
    public static boolean f1;
    public static String g;
    public static boolean g0;
    public static TLRPC.TL_help_appUpdate g1;
    public static long h;
    public static final Object h0;
    public static int h1;
    public static long i;
    public static final Object i0;
    public static long i1;
    public static boolean j;
    public static int j0;
    public static boolean j1;
    public static byte[] k;
    public static int k0;
    public static int k1;
    public static byte[] l;
    public static final boolean l0;
    public static int l1;
    public static boolean m;
    public static boolean m0;
    public static boolean m1;
    public static boolean n;
    public static boolean n0;
    public static boolean n1;
    public static String o;
    public static boolean o0;
    public static int o1;
    public static int p;
    public static boolean p0;
    public static int p1;
    public static String q;
    public static boolean q0;
    public static int q1;
    public static long r;
    public static boolean r0;
    public static int r1;
    public static long s;
    public static boolean s0;
    public static int s1;
    public static int t;
    public static boolean t0;
    public static boolean t1;
    public static byte[] u;
    public static boolean u0;
    public static boolean u1;
    public static boolean v;
    public static boolean v0;
    public static final int[] v1;
    public static int w;
    public static boolean w0;
    public static final ArrayList w1;
    public static boolean x;
    public static boolean x0;
    public static boolean x1;
    public static boolean y;
    public static boolean y0;
    public static gqa y1;
    public static int z;
    public static boolean z0;
    public static Boolean z1;

    static {
        HashSet hashSet = new HashSet();
        d = hashSet;
        hashSet.add("c2.exynos.hevc.encoder");
        hashSet.add("OMX.Exynos.HEVC.Encoder".toLowerCase());
        e = 2;
        f = "";
        g = "";
        q = "";
        u = new byte[0];
        w = 3600;
        B = true;
        E = 1;
        V = true;
        X = true;
        Z = 2;
        a0 = -210000;
        b0 = true;
        d0 = "";
        h0 = new Object();
        i0 = new Object();
        j0 = 2;
        k0 = 0;
        l0 = Build.VERSION.SDK_INT >= 30;
        m0 = false;
        n0 = true;
        o0 = true;
        p0 = false;
        q0 = true;
        r0 = false;
        s0 = true;
        t0 = true;
        u0 = false;
        v0 = true;
        w0 = false;
        x0 = false;
        y0 = true;
        z0 = false;
        A0 = false;
        B0 = false;
        E0 = false;
        H0 = true;
        N0 = true;
        O0 = false;
        T0 = 16;
        V0 = 17;
        W0 = 16;
        q1 = 3;
        r1 = 3;
        s1 = 3;
        v1 = new int[]{-1775228513, 802464304, 802464333, 802464302, 2067362118, 2067362060, 2067362084, 2067362241, 2067362117, 2067361998, -1853602818};
        s();
        w1 = new ArrayList();
        A1 = true;
    }

    public static void A() {
        ArrayList arrayList = new ArrayList(w1);
        Collections.sort(arrayList, new jla((byte) 3));
        SerializedData serializedData = new SerializedData();
        serializedData.writeInt32(-1);
        serializedData.writeByte(3);
        int size = arrayList.size();
        serializedData.writeInt32(size);
        int i2 = size - 1;
        while (true) {
            int i3 = 0;
            if (i2 < 0) {
                a.b.getSharedPreferences("mainconfig", 0).edit().putString("proxy_list", Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
                serializedData.cleanup();
                return;
            }
            gqa gqaVar = (gqa) arrayList.get(i2);
            serializedData.writeString(gqaVar.a.b);
            serializedData.writeInt32(gqaVar.a.c);
            serializedData.writeString(gqaVar.a.d);
            serializedData.writeString(gqaVar.a.e);
            serializedData.writeString(gqaVar.a.f);
            serializedData.writeInt64(gqaVar.b);
            serializedData.writeInt64(gqaVar.e);
            int F2 = vu8.F(gqaVar.a.a);
            if (F2 == 1) {
                i3 = 1;
            } else if (F2 == 2) {
                i3 = 2;
            }
            serializedData.writeInt32(i3);
            i2--;
        }
    }

    public static void B(int i2) {
        E = i2;
        SharedPreferences.Editor edit = pk7.e1().edit();
        edit.putInt("keep_media", E);
        edit.apply();
    }

    public static void C(int i2) {
        if (q1 != i2) {
            q1 = i2;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("mediaColumnsCount", q1).apply();
        }
    }

    public static void D(boolean z2) {
        t1 = z2;
        SharedPreferences.Editor edit = pk7.e1().edit();
        edit.putBoolean("multipleReactionsPromoShowed", t1);
        edit.apply();
    }

    public static void E(boolean z2) {
        if (u0 == z2) {
            return;
        }
        u0 = z2;
        SharedPreferences.Editor edit = pk7.e1().edit();
        edit.putBoolean("noSoundHintShowed", u0);
        edit.apply();
    }

    public static void F(int i2) {
        P0 = i2;
        if (i2 < 0 || i2 > 2) {
            P0 = 0;
        }
        SharedPreferences.Editor edit = pk7.e1().edit();
        edit.putInt("repeatMode", P0);
        edit.apply();
    }

    public static void G(int i2) {
        if (r1 != i2) {
            r1 = i2;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("storiesColumnsCount", r1).apply();
        }
    }

    public static void H(boolean z2) {
        S = z2;
        SharedPreferences.Editor edit = pk7.e1().edit();
        edit.putBoolean("storiesIntroShown", S);
        edit.apply();
    }

    public static void I(boolean z2) {
        R = z2;
        SharedPreferences.Editor edit = pk7.e1().edit();
        edit.putBoolean("storyReactionsLongPressHint", R);
        edit.apply();
    }

    public static void J(int i2) {
        C = i2;
        SharedPreferences.Editor edit = pk7.e1().edit();
        edit.putInt("suggestStickers", C);
        edit.apply();
    }

    public static void K() {
        q0 = !q0;
        SharedPreferences.Editor edit = pk7.e1().edit();
        edit.putBoolean("adaptableBrowser", q0);
        edit.apply();
    }

    public static void L() {
        boolean z2 = !G0;
        G0 = z2;
        WebView.setWebContentsDebuggingEnabled(z2);
        SharedPreferences.Editor edit = pk7.e1().edit();
        edit.putBoolean("debugWebView", G0);
        edit.apply();
    }

    public static void M() {
        Y = !Y;
        a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("payByInvoice", Y).apply();
    }

    public static void N() {
        X = !X;
        a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoViewerBlur", X).apply();
    }

    public static void O() {
        W = !W;
        a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("useSurfaceInStories", W).apply();
    }

    public static void P() {
        SharedPreferences.Editor edit = pk7.e1().edit();
        boolean z2 = !V;
        V = z2;
        edit.putBoolean("updateStickersOrderOnSend", z2);
        edit.apply();
    }

    public static void Q(int i2) {
        Z0 = i2;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("messageSeenCount", Z0).apply();
    }

    public static void R(int i2) {
        Z = i2;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("stealthModeSendMessageConfirm", Z).apply();
    }

    public static boolean S(String str, String str2) {
        String[] split = str.split("\\.");
        String[] split2 = str2.split("\\.");
        for (int i2 = 0; i2 < Math.min(split.length, split2.length); i2++) {
            int parseInt = Integer.parseInt(split[i2]);
            int parseInt2 = Integer.parseInt(split2[i2]);
            if (parseInt < parseInt2) {
                return false;
            }
            if (parseInt > parseInt2) {
                return true;
            }
        }
        return true;
    }

    public static gqa a(gqa gqaVar) {
        t();
        ArrayList arrayList = w1;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            gqa gqaVar2 = (gqa) arrayList.get(i2);
            if (Objects.equals(gqaVar.a, gqaVar2.a)) {
                return gqaVar2;
            }
        }
        arrayList.add(0, gqaVar);
        A();
        return gqaVar;
    }

    public static boolean b() {
        Boolean bool = b;
        if (bool == null) {
            int codecCount = MediaCodecList.getCodecCount();
            int i2 = 0;
            for (int i3 = 0; i3 < codecCount; i3++) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i3);
                if (!codecInfoAt.isEncoder()) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= codecInfoAt.getSupportedTypes().length) {
                            break;
                        }
                        if (codecInfoAt.getSupportedTypes()[i4].contains("video/hevc")) {
                            int maxSupportedInstances = codecInfoAt.getCapabilitiesForType("video/hevc").getMaxSupportedInstances();
                            if (maxSupportedInstances > i2) {
                                i2 = maxSupportedInstances;
                            }
                        } else {
                            i4++;
                        }
                    }
                }
            }
            bool = Boolean.valueOf(i2 >= 8);
            b = bool;
        }
        return bool.booleanValue();
    }

    public static boolean c() {
        Boolean bool = z1;
        if (bool == null) {
            bool = Boolean.valueOf(pk7.e1().getBoolean("view_animations", true));
            z1 = bool;
        }
        return bool.booleanValue();
    }

    public static int d() {
        try {
            return a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode;
        } catch (Exception e2) {
            zf4.g(e2, true);
            return 0;
        }
    }

    public static boolean e() {
        if (Build.VERSION.SDK_INT < 31) {
            return false;
        }
        if (o() >= 1) {
            return true;
        }
        boolean z2 = l21.a;
        return false;
    }

    public static boolean f() {
        return e() && nf6.e(256);
    }

    public static boolean g(String str) {
        if (u.length != 0) {
            try {
                byte[] bytes = str.getBytes("UTF-8");
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(u, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(u, 0, bArr, bytes.length + 16, 16);
                return q.equals(Utilities.f(Utilities.o(length, bArr)));
            } catch (Exception e2) {
                zf4.g(e2, true);
                return false;
            }
        }
        boolean equals = Utilities.a(str).equals(q);
        if (equals) {
            try {
                u = new byte[16];
                Utilities.b.nextBytes(u);
                byte[] bytes2 = str.getBytes("UTF-8");
                int length2 = bytes2.length + 32;
                byte[] bArr2 = new byte[length2];
                System.arraycopy(u, 0, bArr2, 0, 16);
                System.arraycopy(bytes2, 0, bArr2, 16, bytes2.length);
                System.arraycopy(u, 0, bArr2, bytes2.length + 16, 16);
                q = Utilities.f(Utilities.o(length2, bArr2));
                z();
                return equals;
            } catch (Exception e3) {
                zf4.g(e3, true);
            }
        }
        return equals;
    }

    public static void h(File file) {
        if (file == null || c0 == null || a || !file.getPath().startsWith(c0)) {
            return;
        }
        bm.g3(new ft6((byte) 26));
    }

    public static void i(gqa gqaVar) {
        if (y1 == gqaVar) {
            y1 = null;
            SharedPreferences e12 = pk7.e1();
            boolean z2 = e12.getBoolean("proxy_enabled", false);
            SharedPreferences.Editor edit = e12.edit();
            edit.putString("proxy_ip", "");
            edit.putString("proxy_pass", "");
            edit.putString("proxy_user", "");
            edit.putString("proxy_secret", "");
            edit.putInt("proxy_type", 0);
            edit.putInt("proxy_port", 1080);
            edit.putBoolean("proxy_enabled", false);
            edit.apply();
            if (z2) {
                ConnectionsManager.setProxySettings(false, null);
            }
        }
        w1.remove(gqaVar);
        A();
    }

    public static boolean j() {
        return o() >= 2;
    }

    public static boolean k(boolean z2) {
        if (n0) {
            return !z2 || m0;
        }
        return false;
    }

    public static String l() {
        String str = c;
        if (str == null) {
            int codecCount = MediaCodecList.getCodecCount();
            for (int i2 = 0; i2 < codecCount; i2++) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i2);
                if (codecInfoAt.isEncoder()) {
                    for (int i3 = 0; i3 < codecInfoAt.getSupportedTypes().length; i3++) {
                        if (codecInfoAt.getSupportedTypes()[i3].contains("video/hevc") && codecInfoAt.isHardwareAccelerated()) {
                            boolean z2 = l21.a;
                            if (d.contains(codecInfoAt.getName().toLowerCase())) {
                                String name = codecInfoAt.getName();
                                c = name;
                                return name;
                            }
                        }
                    }
                }
            }
            str = "";
            c = "";
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return c;
    }

    public static int m(int i2) {
        int i3 = o1;
        if (i3 < 0) {
            return !pk7.u1(i2).I0.isEmpty() ? 5 : 2;
        }
        if (i3 == 5 && pk7.u1(i2).I0.isEmpty()) {
            return 2;
        }
        return o1;
    }

    public static HashMap n() {
        if (e0 == null) {
            e0 = new HashMap();
            try {
                JSONObject jSONObject = new JSONObject(d0);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    e0.put(next.toUpperCase(), jSONObject.getString(next).toUpperCase());
                }
            } catch (Throwable th) {
                zf4.g(th, true);
            }
        }
        return e0;
    }

    public static int o() {
        int i2 = l1;
        if (i2 != -1) {
            return i2;
        }
        int i3 = k1;
        if (i3 != -1) {
            return i3;
        }
        int u2 = u();
        k1 = u2;
        return u2;
    }

    public static int p() {
        int i2;
        synchronized (i0) {
            i2 = a0;
            a0 = i2 - 1;
        }
        return i2;
    }

    public static SharedPreferences q() {
        return a.b.getSharedPreferences("userconfing", 0);
    }

    public static void r() {
        int i2 = t + 1;
        t = i2;
        if (i2 >= 3) {
            if (i2 == 3) {
                r = 5000L;
            } else if (i2 == 4) {
                r = 10000L;
            } else if (i2 == 5) {
                r = 15000L;
            } else if (i2 == 6) {
                r = 20000L;
            } else if (i2 != 7) {
                r = 30000L;
            } else {
                r = 25000L;
            }
            s = SystemClock.elapsedRealtime();
        }
        z();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x022f A[Catch: all -> 0x04a9, TryCatch #3 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000b, B:10:0x00e2, B:11:0x00e8, B:13:0x00f0, B:15:0x00f4, B:16:0x0101, B:18:0x010f, B:19:0x011a, B:21:0x0126, B:23:0x012e, B:25:0x0140, B:26:0x0154, B:57:0x0158, B:60:0x016a, B:62:0x0177, B:64:0x017d, B:65:0x017f, B:67:0x0183, B:69:0x0189, B:71:0x018f, B:72:0x0192, B:75:0x0171, B:28:0x01a3, B:30:0x0202, B:33:0x020d, B:35:0x022f, B:37:0x0233, B:42:0x024b, B:44:0x029a, B:45:0x029c, B:48:0x0443, B:49:0x04a3, B:79:0x01a0, B:80:0x0116, B:81:0x04a5), top: B:3:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x029a A[Catch: all -> 0x04a9, TryCatch #3 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000b, B:10:0x00e2, B:11:0x00e8, B:13:0x00f0, B:15:0x00f4, B:16:0x0101, B:18:0x010f, B:19:0x011a, B:21:0x0126, B:23:0x012e, B:25:0x0140, B:26:0x0154, B:57:0x0158, B:60:0x016a, B:62:0x0177, B:64:0x017d, B:65:0x017f, B:67:0x0183, B:69:0x0189, B:71:0x018f, B:72:0x0192, B:75:0x0171, B:28:0x01a3, B:30:0x0202, B:33:0x020d, B:35:0x022f, B:37:0x0233, B:42:0x024b, B:44:0x029a, B:45:0x029c, B:48:0x0443, B:49:0x04a3, B:79:0x01a0, B:80:0x0116, B:81:0x04a5), top: B:3:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0177 A[Catch: Exception -> 0x019f, all -> 0x04a9, TryCatch #1 {Exception -> 0x019f, blocks: (B:21:0x0126, B:23:0x012e, B:25:0x0140, B:26:0x0154, B:62:0x0177, B:64:0x017d, B:65:0x017f, B:67:0x0183, B:69:0x0189, B:71:0x018f, B:72:0x0192, B:75:0x0171), top: B:20:0x0126, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017d A[Catch: Exception -> 0x019f, all -> 0x04a9, TryCatch #1 {Exception -> 0x019f, blocks: (B:21:0x0126, B:23:0x012e, B:25:0x0140, B:26:0x0154, B:62:0x0177, B:64:0x017d, B:65:0x017f, B:67:0x0183, B:69:0x0189, B:71:0x018f, B:72:0x0192, B:75:0x0171), top: B:20:0x0126, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void s() {
        int i2;
        int i3;
        String str;
        String str2;
        PackageInfo packageInfo;
        synchronized (h0) {
            if (g0 || a.b == null) {
                return;
            }
            ldf.a = a.b.getSharedPreferences("background_activity", 0);
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("userconfing", 0);
            x = sharedPreferences.getBoolean("saveIncomingPhotos", false);
            q = sharedPreferences.getString("passcodeHash1", "");
            v = sharedPreferences.getBoolean("appLocked", false);
            p = sharedPreferences.getInt("passcodeType", 0);
            r = sharedPreferences.getLong("passcodeRetryInMs", 0L);
            s = sharedPreferences.getLong("lastUptimeMillis", 0L);
            t = sharedPreferences.getInt("badPasscodeTries", 0);
            w = sharedPreferences.getInt("autoLockIn", 3600);
            z = sharedPreferences.getInt("lastPauseTime", 0);
            B = sharedPreferences.getBoolean("useFingerprint", true);
            b0 = sharedPreferences.getBoolean("walletUseFingerprintLock", true);
            y = sharedPreferences.getBoolean("allowScreenCapture", false);
            a0 = sharedPreferences.getInt("lastLocalId", -210000);
            f = sharedPreferences.getString("pushString2", "");
            e = sharedPreferences.getInt("pushType", 2);
            j = sharedPreferences.getBoolean("pushStatSent", false);
            d0 = sharedPreferences.getString("passportConfigJson", "");
            f0 = sharedPreferences.getInt("passportConfigHash", 0);
            c0 = sharedPreferences.getString("storageCacheDir", null);
            X0 = sharedPreferences.getBoolean("proxyRotationEnabled", false);
            Y0 = sharedPreferences.getInt("proxyRotationTimeout", 1);
            String string = sharedPreferences.getString("pushAuthKey", null);
            if (!TextUtils.isEmpty(string)) {
                k = Base64.decode(string, 0);
            }
            if (q.length() > 0 && z == 0) {
                z = (int) ((SystemClock.elapsedRealtime() / 1000) - 600);
            }
            String string2 = sharedPreferences.getString("passcodeSalt", "");
            if (string2.length() > 0) {
                u = Base64.decode(string2, 0);
            } else {
                u = new byte[0];
            }
            i1 = sharedPreferences.getLong("appUpdateCheckTime", System.currentTimeMillis());
            try {
                String string3 = sharedPreferences.getString("appUpdate", null);
                if (string3 != null) {
                    h1 = sharedPreferences.getInt("appUpdateBuild", d());
                    byte[] decode = Base64.decode(string3, 0);
                    if (decode != null) {
                        SerializedData serializedData = new SerializedData(decode);
                        g1 = (TLRPC.TL_help_appUpdate) TLRPC.help_AppUpdate.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                        serializedData.cleanup();
                    }
                }
                if (g1 != null) {
                    try {
                        packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                        i3 = packageInfo.versionCode;
                    } catch (Exception e2) {
                        e = e2;
                        i3 = 0;
                    }
                    try {
                        str = packageInfo.versionName;
                    } catch (Exception e3) {
                        e = e3;
                        zf4.g(e, true);
                        str = null;
                        if (i3 == 0) {
                        }
                        if (str == null) {
                        }
                        if (h1 == i3) {
                        }
                        g1 = null;
                        bm.g3(new ft6((byte) 24));
                        SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("mainconfig", 0);
                        ycf.b(sharedPreferences2);
                        j0 = sharedPreferences2.getInt("mapPreviewType", 2);
                        k0 = sharedPreferences2.getInt("searchEngineType", 0);
                        n0 = sharedPreferences2.getBoolean("raise_to_listen", true);
                        m0 = sharedPreferences2.getBoolean("raise_to_speak", false);
                        o0 = sharedPreferences2.getBoolean("next_media_on_tap", true);
                        p0 = sharedPreferences2.getBoolean("record_via_sco", false);
                        q0 = sharedPreferences2.getBoolean("adaptableBrowser", false);
                        boolean z2 = l21.a;
                        r0 = sharedPreferences2.getBoolean("onlyLocalInstantView", false);
                        s0 = sharedPreferences2.getBoolean("direct_share", true);
                        boolean z3 = sharedPreferences2.getBoolean("shuffleMusic", false);
                        K0 = z3;
                        L0 = z3 && sharedPreferences2.getBoolean("playOrderReversed", false);
                        t0 = sharedPreferences2.getBoolean("inappCamera", true);
                        M0 = sharedPreferences2.contains("cameraCache");
                        P0 = sharedPreferences2.getInt("repeatMode", 0);
                        if (bm.S1()) {
                        }
                        i2 = 16;
                        T0 = sharedPreferences2.getInt("fons_size", i2);
                        U0 = !sharedPreferences2.contains("fons_size");
                        V0 = sharedPreferences2.getInt("bubbleRadius", 17);
                        W0 = sharedPreferences2.getInt("iv_font_size", T0);
                        Q0 = sharedPreferences2.getBoolean("allowBigEmoji", true);
                        R0 = sharedPreferences2.getBoolean("useSystemEmoji", false);
                        S0 = sharedPreferences2.getBoolean("useSystemBoldFont", false);
                        m = sharedPreferences2.getBoolean("forceForumTabs", false);
                        n = sharedPreferences2.getBoolean("frameMetricsEnabled", false);
                        if (S0) {
                        }
                        v0 = sharedPreferences2.getBoolean("streamMedia", true);
                        y0 = sharedPreferences2.getBoolean("saveStreamMedia", true);
                        z0 = sharedPreferences2.getBoolean("pauseMusicOnRecord", true);
                        A0 = sharedPreferences2.getBoolean("pauseMusicOnMedia", false);
                        B0 = sharedPreferences2.getBoolean("compactMode", false);
                        E0 = sharedPreferences2.getBoolean("agentBubbles", false);
                        U = sharedPreferences2.getBoolean("forceDisableTabletMode", false);
                        w0 = sharedPreferences2.getBoolean("streamAllVideo", true);
                        x0 = sharedPreferences2.getBoolean("streamMkv", false);
                        C = sharedPreferences2.getInt("suggestStickers", 0);
                        D = sharedPreferences2.getBoolean("suggestAnimatedEmoji", true);
                        l1 = sharedPreferences2.getInt("overrideDevicePerformanceClass", -1);
                        k1 = sharedPreferences2.getInt("devicePerformanceClass", -1);
                        I0 = sharedPreferences2.getBoolean("sortContactsByName", false);
                        J0 = sharedPreferences2.getBoolean("sortFilesByName", false);
                        u0 = sharedPreferences2.getBoolean("noSoundHintShowed", false);
                        o = sharedPreferences2.getString("directShareHash2", null);
                        m1 = sharedPreferences2.getBoolean("useThreeLinesLayout", false);
                        n1 = sharedPreferences2.getBoolean("archiveHidden", false);
                        p1 = sharedPreferences2.getInt("distanceSystemType", 0);
                        E = sharedPreferences2.getInt("keep_media", 1);
                        G0 = sharedPreferences2.getBoolean("debugWebView", false);
                        H0 = sharedPreferences2.getBoolean("widgetStaticLayers", true);
                        F = sharedPreferences2.getInt("lastKeepMediaCheckTime", 0);
                        G = sharedPreferences2.getInt("lastLogsCheckTime", 0);
                        sharedPreferences2.getBoolean("searchMessagesAsListUsed", false);
                        P = sharedPreferences2.getBoolean("stickersReorderingHintUsed", false);
                        R = sharedPreferences2.getBoolean("storyReactionsLongPressHint", false);
                        S = sharedPreferences2.getBoolean("storiesIntroShown", false);
                        H = sharedPreferences2.getInt("textSelectionHintShows", 0);
                        I = sharedPreferences2.getInt("scheduledOrNoSoundHintShows", 0);
                        J = sharedPreferences2.getLong("scheduledOrNoSoundHintSeenAt", 0L);
                        K = sharedPreferences2.getInt("scheduledHintShows", 0);
                        L = sharedPreferences2.getLong("scheduledHintSeenAt", 0L);
                        N = sharedPreferences2.getBoolean("forwardingOptionsHintShown", false);
                        O = sharedPreferences2.getBoolean("replyingOptionsHintShown", false);
                        M = sharedPreferences2.getInt("lockRecordAudioVideoHint", 0);
                        T = sharedPreferences2.getBoolean("disableVoiceAudioEffects", false);
                        F0 = sharedPreferences2.getBoolean("noiseSupression", false);
                        o1 = sharedPreferences2.getInt("ChatSwipeAction", -1);
                        Z0 = sharedPreferences2.getInt("messageSeenCount", 3);
                        a1 = sharedPreferences2.getInt("emojiInteractionsHintCount", 3);
                        b1 = sharedPreferences2.getInt("dayNightThemeSwitchHintCount", 3);
                        Z = sharedPreferences2.getInt("stealthModeSendMessageConfirm", 2);
                        q1 = sharedPreferences2.getInt("mediaColumnsCount", 3);
                        r1 = sharedPreferences2.getInt("storiesColumnsCount", 3);
                        s1 = sharedPreferences2.getInt("fastScrollHintCount", 3);
                        sharedPreferences2.getBoolean("dontAskManageStorage", false);
                        j1 = sharedPreferences2.getBoolean("hasEmailLogin", false);
                        u1 = sharedPreferences2.getBoolean("floatingDebugActive", false);
                        V = sharedPreferences2.getBoolean("updateStickersOrderOnSend", true);
                        Q = sharedPreferences2.getInt("dayNightWallpaperSwitchHint", 0);
                        W = sharedPreferences2.getBoolean("useSurfaceInStories", Build.VERSION.SDK_INT >= 30);
                        Y = sharedPreferences2.getBoolean("payByInvoice", false);
                        X = sharedPreferences2.getBoolean("photoViewerBlur", true);
                        t1 = sharedPreferences2.getBoolean("multipleReactionsPromoShowed", false);
                        c1 = sharedPreferences2.getInt("callEncryptionHintDisplayedCount", 0);
                        O0 = sharedPreferences2.getBoolean("debugVideoQualities", false);
                        d1 = sharedPreferences2.getBoolean("debugViewMetrics", false);
                        e1 = sharedPreferences2.getBoolean("photoHighQualityDefault", false);
                        f1 = sharedPreferences2.getBoolean("photoLiveDefault", false);
                        A1 = sharedPreferences2.getBoolean("drawActionBarShadow", true);
                        N0 = a.b.getSharedPreferences("Notifications", 0).getBoolean("AllAccounts", true);
                        g0 = true;
                    }
                    if (i3 == 0) {
                        i3 = d();
                    }
                    if (str == null) {
                        str = l21.c;
                    }
                    if (h1 == i3 || (str2 = g1.version) == null || str.compareTo(str2) >= 0) {
                        g1 = null;
                        bm.g3(new ft6((byte) 24));
                    } else {
                        boolean z4 = l21.a;
                    }
                }
            } catch (Exception e4) {
                zf4.g(e4, true);
            }
            SharedPreferences sharedPreferences22 = a.b.getSharedPreferences("mainconfig", 0);
            ycf.b(sharedPreferences22);
            j0 = sharedPreferences22.getInt("mapPreviewType", 2);
            k0 = sharedPreferences22.getInt("searchEngineType", 0);
            n0 = sharedPreferences22.getBoolean("raise_to_listen", true);
            m0 = sharedPreferences22.getBoolean("raise_to_speak", false);
            o0 = sharedPreferences22.getBoolean("next_media_on_tap", true);
            p0 = sharedPreferences22.getBoolean("record_via_sco", false);
            q0 = sharedPreferences22.getBoolean("adaptableBrowser", false);
            boolean z22 = l21.a;
            r0 = sharedPreferences22.getBoolean("onlyLocalInstantView", false);
            s0 = sharedPreferences22.getBoolean("direct_share", true);
            boolean z32 = sharedPreferences22.getBoolean("shuffleMusic", false);
            K0 = z32;
            L0 = z32 && sharedPreferences22.getBoolean("playOrderReversed", false);
            t0 = sharedPreferences22.getBoolean("inappCamera", true);
            M0 = sharedPreferences22.contains("cameraCache");
            P0 = sharedPreferences22.getInt("repeatMode", 0);
            if (bm.S1()) {
                if (!(a.b != null && a.b.getPackageManager().hasSystemFeature("android.hardware.sensor.hinge_angle"))) {
                    i2 = 18;
                    T0 = sharedPreferences22.getInt("fons_size", i2);
                    U0 = !sharedPreferences22.contains("fons_size");
                    V0 = sharedPreferences22.getInt("bubbleRadius", 17);
                    W0 = sharedPreferences22.getInt("iv_font_size", T0);
                    Q0 = sharedPreferences22.getBoolean("allowBigEmoji", true);
                    R0 = sharedPreferences22.getBoolean("useSystemEmoji", false);
                    S0 = sharedPreferences22.getBoolean("useSystemBoldFont", false);
                    m = sharedPreferences22.getBoolean("forceForumTabs", false);
                    n = sharedPreferences22.getBoolean("frameMetricsEnabled", false);
                    if (S0) {
                        bm.a = null;
                    }
                    v0 = sharedPreferences22.getBoolean("streamMedia", true);
                    y0 = sharedPreferences22.getBoolean("saveStreamMedia", true);
                    z0 = sharedPreferences22.getBoolean("pauseMusicOnRecord", true);
                    A0 = sharedPreferences22.getBoolean("pauseMusicOnMedia", false);
                    B0 = sharedPreferences22.getBoolean("compactMode", false);
                    E0 = sharedPreferences22.getBoolean("agentBubbles", false);
                    U = sharedPreferences22.getBoolean("forceDisableTabletMode", false);
                    w0 = sharedPreferences22.getBoolean("streamAllVideo", true);
                    x0 = sharedPreferences22.getBoolean("streamMkv", false);
                    C = sharedPreferences22.getInt("suggestStickers", 0);
                    D = sharedPreferences22.getBoolean("suggestAnimatedEmoji", true);
                    l1 = sharedPreferences22.getInt("overrideDevicePerformanceClass", -1);
                    k1 = sharedPreferences22.getInt("devicePerformanceClass", -1);
                    I0 = sharedPreferences22.getBoolean("sortContactsByName", false);
                    J0 = sharedPreferences22.getBoolean("sortFilesByName", false);
                    u0 = sharedPreferences22.getBoolean("noSoundHintShowed", false);
                    o = sharedPreferences22.getString("directShareHash2", null);
                    m1 = sharedPreferences22.getBoolean("useThreeLinesLayout", false);
                    n1 = sharedPreferences22.getBoolean("archiveHidden", false);
                    p1 = sharedPreferences22.getInt("distanceSystemType", 0);
                    E = sharedPreferences22.getInt("keep_media", 1);
                    G0 = sharedPreferences22.getBoolean("debugWebView", false);
                    H0 = sharedPreferences22.getBoolean("widgetStaticLayers", true);
                    F = sharedPreferences22.getInt("lastKeepMediaCheckTime", 0);
                    G = sharedPreferences22.getInt("lastLogsCheckTime", 0);
                    sharedPreferences22.getBoolean("searchMessagesAsListUsed", false);
                    P = sharedPreferences22.getBoolean("stickersReorderingHintUsed", false);
                    R = sharedPreferences22.getBoolean("storyReactionsLongPressHint", false);
                    S = sharedPreferences22.getBoolean("storiesIntroShown", false);
                    H = sharedPreferences22.getInt("textSelectionHintShows", 0);
                    I = sharedPreferences22.getInt("scheduledOrNoSoundHintShows", 0);
                    J = sharedPreferences22.getLong("scheduledOrNoSoundHintSeenAt", 0L);
                    K = sharedPreferences22.getInt("scheduledHintShows", 0);
                    L = sharedPreferences22.getLong("scheduledHintSeenAt", 0L);
                    N = sharedPreferences22.getBoolean("forwardingOptionsHintShown", false);
                    O = sharedPreferences22.getBoolean("replyingOptionsHintShown", false);
                    M = sharedPreferences22.getInt("lockRecordAudioVideoHint", 0);
                    T = sharedPreferences22.getBoolean("disableVoiceAudioEffects", false);
                    F0 = sharedPreferences22.getBoolean("noiseSupression", false);
                    o1 = sharedPreferences22.getInt("ChatSwipeAction", -1);
                    Z0 = sharedPreferences22.getInt("messageSeenCount", 3);
                    a1 = sharedPreferences22.getInt("emojiInteractionsHintCount", 3);
                    b1 = sharedPreferences22.getInt("dayNightThemeSwitchHintCount", 3);
                    Z = sharedPreferences22.getInt("stealthModeSendMessageConfirm", 2);
                    q1 = sharedPreferences22.getInt("mediaColumnsCount", 3);
                    r1 = sharedPreferences22.getInt("storiesColumnsCount", 3);
                    s1 = sharedPreferences22.getInt("fastScrollHintCount", 3);
                    sharedPreferences22.getBoolean("dontAskManageStorage", false);
                    j1 = sharedPreferences22.getBoolean("hasEmailLogin", false);
                    u1 = sharedPreferences22.getBoolean("floatingDebugActive", false);
                    V = sharedPreferences22.getBoolean("updateStickersOrderOnSend", true);
                    Q = sharedPreferences22.getInt("dayNightWallpaperSwitchHint", 0);
                    W = sharedPreferences22.getBoolean("useSurfaceInStories", Build.VERSION.SDK_INT >= 30);
                    Y = sharedPreferences22.getBoolean("payByInvoice", false);
                    X = sharedPreferences22.getBoolean("photoViewerBlur", true);
                    t1 = sharedPreferences22.getBoolean("multipleReactionsPromoShowed", false);
                    c1 = sharedPreferences22.getInt("callEncryptionHintDisplayedCount", 0);
                    O0 = sharedPreferences22.getBoolean("debugVideoQualities", false);
                    d1 = sharedPreferences22.getBoolean("debugViewMetrics", false);
                    e1 = sharedPreferences22.getBoolean("photoHighQualityDefault", false);
                    f1 = sharedPreferences22.getBoolean("photoLiveDefault", false);
                    A1 = sharedPreferences22.getBoolean("drawActionBarShadow", true);
                    N0 = a.b.getSharedPreferences("Notifications", 0).getBoolean("AllAccounts", true);
                    g0 = true;
                }
            }
            i2 = 16;
            T0 = sharedPreferences22.getInt("fons_size", i2);
            U0 = !sharedPreferences22.contains("fons_size");
            V0 = sharedPreferences22.getInt("bubbleRadius", 17);
            W0 = sharedPreferences22.getInt("iv_font_size", T0);
            Q0 = sharedPreferences22.getBoolean("allowBigEmoji", true);
            R0 = sharedPreferences22.getBoolean("useSystemEmoji", false);
            S0 = sharedPreferences22.getBoolean("useSystemBoldFont", false);
            m = sharedPreferences22.getBoolean("forceForumTabs", false);
            n = sharedPreferences22.getBoolean("frameMetricsEnabled", false);
            if (S0) {
            }
            v0 = sharedPreferences22.getBoolean("streamMedia", true);
            y0 = sharedPreferences22.getBoolean("saveStreamMedia", true);
            z0 = sharedPreferences22.getBoolean("pauseMusicOnRecord", true);
            A0 = sharedPreferences22.getBoolean("pauseMusicOnMedia", false);
            B0 = sharedPreferences22.getBoolean("compactMode", false);
            E0 = sharedPreferences22.getBoolean("agentBubbles", false);
            U = sharedPreferences22.getBoolean("forceDisableTabletMode", false);
            w0 = sharedPreferences22.getBoolean("streamAllVideo", true);
            x0 = sharedPreferences22.getBoolean("streamMkv", false);
            C = sharedPreferences22.getInt("suggestStickers", 0);
            D = sharedPreferences22.getBoolean("suggestAnimatedEmoji", true);
            l1 = sharedPreferences22.getInt("overrideDevicePerformanceClass", -1);
            k1 = sharedPreferences22.getInt("devicePerformanceClass", -1);
            I0 = sharedPreferences22.getBoolean("sortContactsByName", false);
            J0 = sharedPreferences22.getBoolean("sortFilesByName", false);
            u0 = sharedPreferences22.getBoolean("noSoundHintShowed", false);
            o = sharedPreferences22.getString("directShareHash2", null);
            m1 = sharedPreferences22.getBoolean("useThreeLinesLayout", false);
            n1 = sharedPreferences22.getBoolean("archiveHidden", false);
            p1 = sharedPreferences22.getInt("distanceSystemType", 0);
            E = sharedPreferences22.getInt("keep_media", 1);
            G0 = sharedPreferences22.getBoolean("debugWebView", false);
            H0 = sharedPreferences22.getBoolean("widgetStaticLayers", true);
            F = sharedPreferences22.getInt("lastKeepMediaCheckTime", 0);
            G = sharedPreferences22.getInt("lastLogsCheckTime", 0);
            sharedPreferences22.getBoolean("searchMessagesAsListUsed", false);
            P = sharedPreferences22.getBoolean("stickersReorderingHintUsed", false);
            R = sharedPreferences22.getBoolean("storyReactionsLongPressHint", false);
            S = sharedPreferences22.getBoolean("storiesIntroShown", false);
            H = sharedPreferences22.getInt("textSelectionHintShows", 0);
            I = sharedPreferences22.getInt("scheduledOrNoSoundHintShows", 0);
            J = sharedPreferences22.getLong("scheduledOrNoSoundHintSeenAt", 0L);
            K = sharedPreferences22.getInt("scheduledHintShows", 0);
            L = sharedPreferences22.getLong("scheduledHintSeenAt", 0L);
            N = sharedPreferences22.getBoolean("forwardingOptionsHintShown", false);
            O = sharedPreferences22.getBoolean("replyingOptionsHintShown", false);
            M = sharedPreferences22.getInt("lockRecordAudioVideoHint", 0);
            T = sharedPreferences22.getBoolean("disableVoiceAudioEffects", false);
            F0 = sharedPreferences22.getBoolean("noiseSupression", false);
            o1 = sharedPreferences22.getInt("ChatSwipeAction", -1);
            Z0 = sharedPreferences22.getInt("messageSeenCount", 3);
            a1 = sharedPreferences22.getInt("emojiInteractionsHintCount", 3);
            b1 = sharedPreferences22.getInt("dayNightThemeSwitchHintCount", 3);
            Z = sharedPreferences22.getInt("stealthModeSendMessageConfirm", 2);
            q1 = sharedPreferences22.getInt("mediaColumnsCount", 3);
            r1 = sharedPreferences22.getInt("storiesColumnsCount", 3);
            s1 = sharedPreferences22.getInt("fastScrollHintCount", 3);
            sharedPreferences22.getBoolean("dontAskManageStorage", false);
            j1 = sharedPreferences22.getBoolean("hasEmailLogin", false);
            u1 = sharedPreferences22.getBoolean("floatingDebugActive", false);
            V = sharedPreferences22.getBoolean("updateStickersOrderOnSend", true);
            Q = sharedPreferences22.getInt("dayNightWallpaperSwitchHint", 0);
            W = sharedPreferences22.getBoolean("useSurfaceInStories", Build.VERSION.SDK_INT >= 30);
            Y = sharedPreferences22.getBoolean("payByInvoice", false);
            X = sharedPreferences22.getBoolean("photoViewerBlur", true);
            t1 = sharedPreferences22.getBoolean("multipleReactionsPromoShowed", false);
            c1 = sharedPreferences22.getInt("callEncryptionHintDisplayedCount", 0);
            O0 = sharedPreferences22.getBoolean("debugVideoQualities", false);
            d1 = sharedPreferences22.getBoolean("debugViewMetrics", false);
            e1 = sharedPreferences22.getBoolean("photoHighQualityDefault", false);
            f1 = sharedPreferences22.getBoolean("photoLiveDefault", false);
            A1 = sharedPreferences22.getBoolean("drawActionBarShadow", true);
            N0 = a.b.getSharedPreferences("Notifications", 0).getBoolean("AllAccounts", true);
            g0 = true;
        }
    }

    public static void t() {
        if (x1) {
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
        l89 c2 = l89.c(sharedPreferences);
        x1 = true;
        w1.clear();
        y1 = null;
        String string = sharedPreferences.getString("proxy_list", null);
        if (!TextUtils.isEmpty(string)) {
            SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
            int readInt32 = serializedData.readInt32(false);
            if (readInt32 == -1) {
                byte readByte = serializedData.readByte(false);
                if (readByte == 2 || readByte == 3) {
                    int readInt322 = serializedData.readInt32(false);
                    for (int i2 = 0; i2 < readInt322; i2++) {
                        gqa a2 = gqa.a(readByte, serializedData);
                        w1.add(0, a2);
                        if (y1 == null && c2.g() && c2.equals(a2.a)) {
                            y1 = a2;
                        }
                    }
                } else {
                    zf4.d("Unknown proxy schema version: " + ((int) readByte));
                }
            } else {
                for (int i3 = 0; i3 < readInt32; i3++) {
                    gqa a3 = gqa.a(0, serializedData);
                    w1.add(0, a3);
                    if (y1 == null && c2.g() && c2.equals(a3.a)) {
                        y1 = a3;
                    }
                }
            }
            serializedData.cleanup();
        }
        if (y1 == null && c2.g()) {
            gqa gqaVar = new gqa(c2);
            y1 = gqaVar;
            w1.add(0, gqaVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0017, code lost:
    
        r4 = android.os.Build.SOC_MODEL;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int u() {
        long j2;
        String str;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = ConnectionsManager.CPU_COUNT;
        int memoryClass = ((ActivityManager) a.b.getSystemService("activity")).getMemoryClass();
        int i4 = 0;
        if (i2 >= 31 && str != null) {
            int hashCode = str.toUpperCase().hashCode();
            int i5 = 0;
            while (true) {
                int[] iArr = v1;
                if (i5 >= iArr.length) {
                    break;
                }
                if (iArr[i5] == hashCode) {
                    return 0;
                }
                i5++;
            }
        }
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < i3; i8++) {
            try {
                Locale locale = Locale.ENGLISH;
                RandomAccessFile randomAccessFile = new RandomAccessFile("/sys/devices/system/cpu/cpu" + i8 + "/cpufreq/cpuinfo_max_freq", "r");
                String readLine = randomAccessFile.readLine();
                if (readLine != null) {
                    i7 += Utilities.z(readLine).intValue() / 1000;
                    i6++;
                }
                randomAccessFile.close();
            } catch (Throwable unused) {
            }
        }
        int ceil = i6 == 0 ? -1 : (int) Math.ceil(i7 / i6);
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
            j2 = memoryInfo.totalMem;
        } catch (Exception unused2) {
            j2 = -1;
        }
        if (i3 > 2 && memoryClass > 100 && ((i3 > 4 || ceil == -1 || ceil > 1250) && ((i3 > 4 || ceil > 1300 || memoryClass > 128 || i2 > 24) && (j2 == -1 || j2 >= 2147483648L)))) {
            if (i3 >= 8 && memoryClass > 160) {
                if (ceil == -1) {
                    i4 = 2;
                }
            }
            i4 = 1;
        }
        if (l21.a) {
            StringBuilder n2 = xu2.n("device performance info selected_class = ", i4, " (cpu_count = ", i3, ", freq = ");
            xu2.v(n2, ceil, ", memoryClass = ", memoryClass, ", android version ");
            n2.append(i2);
            n2.append(", manufacture ");
            n2.append(Build.MANUFACTURER);
            n2.append(", screenRefreshRate=");
            n2.append(bm.r);
            n2.append(", screenMaxRefreshRate=");
            n2.append(bm.s);
            n2.append(")");
            zf4.b(n2.toString());
        }
        return i4;
    }

    public static void v(int i2) {
        SharedPreferences.Editor edit = pk7.e1().edit();
        l1 = i2;
        edit.putInt("overrideDevicePerformanceClass", i2).remove("lite_mode").apply();
    }

    public static String w(int i2) {
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? "UNKNOWN" : "HIGH" : "AVERAGE" : "LOW";
    }

    public static void x() {
        int i2 = C0;
        if (i2 > 0) {
            int i3 = i2 - 1;
            C0 = i3;
            if (i3 == 0) {
                B0 = D0;
            }
        }
    }

    public static void y() {
        int i2 = C0;
        C0 = i2 + 1;
        if (i2 == 0) {
            D0 = B0;
            B0 = false;
        }
    }

    public static void z() {
        synchronized (h0) {
            try {
                SharedPreferences.Editor edit = a.b.getSharedPreferences("userconfing", 0).edit();
                edit.putBoolean("saveIncomingPhotos", x);
                edit.putString("passcodeHash1", q);
                byte[] bArr = u;
                edit.putString("passcodeSalt", bArr.length > 0 ? Base64.encodeToString(bArr, 0) : "");
                edit.putBoolean("appLocked", v);
                edit.putInt("passcodeType", p);
                edit.putLong("passcodeRetryInMs", r);
                edit.putLong("lastUptimeMillis", s);
                edit.putInt("badPasscodeTries", t);
                edit.putInt("autoLockIn", w);
                edit.putInt("lastPauseTime", z);
                edit.putBoolean("useFingerprint", B);
                edit.putBoolean("walletUseFingerprintLock", b0);
                edit.putBoolean("allowScreenCapture", y);
                edit.putString("pushString2", f);
                edit.putInt("pushType", e);
                edit.putBoolean("pushStatSent", j);
                byte[] bArr2 = k;
                edit.putString("pushAuthKey", bArr2 != null ? Base64.encodeToString(bArr2, 0) : "");
                edit.putInt("lastLocalId", a0);
                edit.putString("passportConfigJson", d0);
                edit.putInt("passportConfigHash", f0);
                edit.putBoolean("sortContactsByName", I0);
                edit.putBoolean("sortFilesByName", J0);
                edit.putInt("textSelectionHintShows", H);
                edit.putInt("scheduledOrNoSoundHintShows", I);
                edit.putLong("scheduledOrNoSoundHintSeenAt", J);
                edit.putInt("scheduledHintShows", K);
                edit.putLong("scheduledHintSeenAt", L);
                edit.putBoolean("forwardingOptionsHintShown", N);
                edit.putBoolean("replyingOptionsHintShown", O);
                edit.putInt("lockRecordAudioVideoHint", M);
                edit.putString("storageCacheDir", !TextUtils.isEmpty(c0) ? c0 : "");
                edit.putBoolean("proxyRotationEnabled", X0);
                edit.putInt("proxyRotationTimeout", Y0);
                TLRPC.TL_help_appUpdate tL_help_appUpdate = g1;
                if (tL_help_appUpdate != null) {
                    try {
                        SerializedData serializedData = new SerializedData(tL_help_appUpdate.getObjectSize());
                        g1.serializeToStream(serializedData);
                        edit.putString("appUpdate", Base64.encodeToString(serializedData.toByteArray(), 0));
                        edit.putInt("appUpdateBuild", h1);
                        serializedData.cleanup();
                    } catch (Exception unused) {
                    }
                } else {
                    edit.remove("appUpdate");
                }
                edit.putLong("appUpdateCheckTime", i1);
                edit.apply();
                SharedPreferences.Editor edit2 = a.b.getSharedPreferences("mainconfig", 0).edit();
                edit2.putBoolean("hasEmailLogin", j1);
                edit2.putBoolean("floatingDebugActive", u1);
                edit2.putBoolean("record_via_sco", p0);
                edit2.apply();
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        }
    }
}
