// default package

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class iq4 implements jq4 {
    public static final Object l = new Object();
    public final aq4 a;
    public final gq4 b;
    public final bb4 c;
    public final cwc d;
    public final ee6 e;
    public final Object f;
    public final ExecutorService g;
    public final npa h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public iq4(aq4 aq4Var, vc9 vc9Var, ExecutorService executorService, npa npaVar) {
        aq4Var.a();
        gq4 gq4Var = new gq4(aq4Var.a, vc9Var);
        bb4 bb4Var = new bb4(aq4Var);
        bt7 bt7Var = bt7.H;
        if (bt7Var == null) {
            bt7Var = new bt7();
            bt7.H = bt7Var;
        }
        cwc cwcVar = cwc.c;
        if (cwcVar == null) {
            cwcVar = new cwc(bt7Var);
            cwc.c = cwcVar;
        }
        ee6 ee6Var = new ee6(new iu2(aq4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = aq4Var;
        this.b = gq4Var;
        this.c = bb4Var;
        this.d = cwcVar;
        this.e = ee6Var;
        this.g = executorService;
        this.h = npaVar;
    }

    public final void a(eib eibVar) {
        synchronized (this.f) {
            this.k.add(eibVar);
        }
    }

    public final synchronized void b(cc0 cc0Var, cc0 cc0Var2) {
        boolean z = cc0Var2.b == 4;
        String str = cc0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (TextUtils.equals(cc0Var.a, str)) {
                r2 = !(cc0Var.b == 4);
            } else {
                r2 = true;
            }
        }
        if (r2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((mq4) it.next()).a;
                if (firebaseMessaging.d() != null) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "FID Change detected! Triggering re-sync");
                    }
                    firebaseMessaging.h();
                }
            }
        }
    }

    public final void c() {
        cc0 y;
        byte b;
        synchronized (l) {
            aq4 aq4Var = this.a;
            aq4Var.a();
            yk2 g = yk2.g(aq4Var.a);
            try {
                y = this.c.y();
                int i = y.b;
                b = 2;
                boolean z = true;
                if (i != 2 && i != 1) {
                    z = false;
                }
                if (z) {
                    String i2 = i(y);
                    bb4 bb4Var = this.c;
                    bc0 a = y.a();
                    a.a = i2;
                    a.b = 3;
                    y = a.a();
                    bb4Var.w(y);
                }
            } finally {
                if (g != null) {
                    g.a0();
                }
            }
        }
        l(y);
        this.h.execute(new hq4(this, b));
    }

    public final cc0 d(cc0 cc0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        String str;
        mc0 mc0Var;
        aq4 aq4Var = this.a;
        aq4Var.a();
        String str2 = aq4Var.c.a;
        String str3 = cc0Var.a;
        aq4Var.a();
        String str4 = aq4Var.c.h;
        String str5 = cc0Var.d;
        gq4 gq4Var = this.b;
        xf1 xf1Var = gq4Var.c;
        if (!xf1Var.c()) {
            throw new kq4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = gq4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection c = gq4Var.c(a, str2);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    gq4.h(c);
                    responseCode = c.getResponseCode();
                    xf1Var.e(responseCode);
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = c;
                }
            } catch (IOException | AssertionError unused) {
                httpURLConnection = c;
            }
            if (responseCode >= 200 && responseCode < 300) {
                mc0Var = gq4.f(c);
                c.disconnect();
                TrafficStats.clearThreadStatsTag();
                str = null;
            } else {
                gq4.b(c, null, str2, str4);
                httpURLConnection = c;
                try {
                    try {
                    } catch (IOException | AssertionError unused2) {
                        continue;
                    }
                    if (responseCode == 401 || responseCode == 404) {
                        if (((byte) (0 | 1)) != 1) {
                            throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                        }
                        str = null;
                        mc0 mc0Var2 = new mc0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        mc0Var = mc0Var2;
                    } else {
                        if (responseCode == 429) {
                            throw new kq4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            if (((byte) (0 | 1)) != 1) {
                                throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                            }
                            mc0 mc0Var3 = new mc0(null, 0L, 2);
                            httpURLConnection.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            mc0Var = mc0Var3;
                            str = null;
                        } else {
                            httpURLConnection.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            }
            int F = wz8.F(mc0Var.c);
            if (F != 0) {
                if (F == 1) {
                    bc0 a2 = cc0Var.a();
                    a2.g = "BAD CONFIG";
                    a2.b = 5;
                    return a2.a();
                }
                if (F != 2) {
                    throw new kq4("Firebase Installations Service is unavailable. Please try again later.");
                }
                m(str);
                bc0 a3 = cc0Var.a();
                a3.b = 2;
                return a3.a();
            }
            String str6 = mc0Var.a;
            long j = mc0Var.b;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            bc0 a4 = cc0Var.a();
            a4.c = str6;
            a4.e = j;
            byte b = (byte) (a4.h | 1);
            a4.f = currentTimeMillis;
            a4.h = (byte) (b | 2);
            return a4.a();
        }
        throw new kq4("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final Task e() {
        String str;
        h();
        synchronized (this) {
            str = this.i;
        }
        if (str != null) {
            return Tasks.forResult(str);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new x35(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new hq4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new o35(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new hq4(this, (byte) 1));
        return task;
    }

    public final void g(cc0 cc0Var) {
        synchronized (l) {
            aq4 aq4Var = this.a;
            aq4Var.a();
            yk2 g = yk2.g(aq4Var.a);
            try {
                this.c.w(cc0Var);
            } finally {
                if (g != null) {
                    g.a0();
                }
            }
        }
    }

    public final void h() {
        aq4 aq4Var = this.a;
        aq4Var.a();
        mif.g(aq4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        aq4Var.a();
        mif.g(aq4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        aq4Var.a();
        mif.g(aq4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        aq4Var.a();
        String str = aq4Var.c.b;
        Pattern pattern = cwc.b;
        mif.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        aq4Var.a();
        mif.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", cwc.b.matcher(aq4Var.c.a).matches());
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0018, code lost:
    
        if ("[DEFAULT]".equals(r1) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String i(cc0 cc0Var) {
        PublicKey publicKey;
        aq4 aq4Var = this.a;
        aq4Var.a();
        String str = aq4Var.b;
        if (!str.equals("CHIME_ANDROID_SDK")) {
            aq4Var.a();
        }
        if (cc0Var.b == 1) {
            v66 v66Var = ((hx5) this.e.get()).a;
            String str2 = null;
            String str3 = (String) v66Var.b(hx5.d, null);
            if (str3 != null) {
                str2 = str3;
            } else {
                String str4 = (String) v66Var.b(hx5.c, null);
                if (str4 != null) {
                    try {
                        publicKey = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str4, 8)));
                    } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e) {
                        Log.w("ContentValues", "Invalid key stored " + e);
                        publicKey = null;
                    }
                    if (publicKey != null) {
                        try {
                            byte[] digest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
                            digest[0] = (byte) (((digest[0] & 15) + v18.w1) & v18.d4);
                            str2 = Base64.encodeToString(digest, 0, 8, 11);
                        } catch (NoSuchAlgorithmException unused) {
                            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
                        }
                    }
                }
            }
            return TextUtils.isEmpty(str2) ? jsf.A1() : str2;
        }
        return jsf.A1();
    }

    public final cc0 j(cc0 cc0Var) {
        int responseCode;
        sb0 e;
        String str = cc0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            hx5 hx5Var = (hx5) this.e.get();
            hx5Var.getClass();
            String[] strArr = hx5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) hx5Var.a.b(new nz8(ny6.n("|T|", hx5Var.b, "|", strArr[i])), null);
                if (str3 == null || str3.isEmpty()) {
                    i++;
                } else if (str3.startsWith("{")) {
                    try {
                        str2 = new JSONObject(str3).getString("token");
                    } catch (JSONException unused) {
                    }
                } else {
                    str2 = str3;
                }
            }
        }
        aq4 aq4Var = this.a;
        aq4Var.a();
        String str4 = aq4Var.c.a;
        aq4Var.a();
        String str5 = aq4Var.c.h;
        aq4Var.a();
        String str6 = aq4Var.c.b;
        gq4 gq4Var = this.b;
        xf1 xf1Var = gq4Var.c;
        if (!xf1Var.c()) {
            throw new kq4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = gq4.a("projects/" + str5 + "/installations");
        for (int i2 = 0; i2 <= 1; i2++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection c = gq4Var.c(a, str4);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    gq4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    xf1Var.e(responseCode);
                } finally {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused2) {
            }
            if (responseCode >= 200 && responseCode < 300) {
                e = gq4.e(c);
            } else {
                gq4.b(c, str6, str4, str5);
                if (responseCode == 429) {
                    throw new kq4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                }
                if (responseCode < 500 || responseCode >= 600) {
                    Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                    sb0 sb0Var = new sb0(null, null, null, null, 2);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    e = sb0Var;
                } else {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            }
            int F = wz8.F(e.e);
            if (F != 0) {
                if (F != 1) {
                    throw new kq4("Firebase Installations Service is unavailable. Please try again later.");
                }
                bc0 a2 = cc0Var.a();
                a2.g = "BAD CONFIG";
                a2.b = 5;
                return a2.a();
            }
            String str7 = e.b;
            String str8 = e.c;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            mc0 mc0Var = e.d;
            String str9 = mc0Var.a;
            long j = mc0Var.b;
            bc0 a3 = cc0Var.a();
            a3.a = str7;
            a3.b = 4;
            a3.c = str9;
            a3.d = str8;
            a3.e = j;
            byte b = (byte) (a3.h | 1);
            a3.f = currentTimeMillis;
            a3.h = (byte) (b | 2);
            return a3.a();
        }
        throw new kq4("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((eib) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(cc0 cc0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((eib) it.next()).b(cc0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
