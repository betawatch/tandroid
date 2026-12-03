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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jl4 implements kl4 {
    public static final Object l = new Object();
    public final bl4 a;
    public final hl4 b;
    public final dm4 c;
    public final tic d;
    public final e66 e;
    public final Object f;
    public final ExecutorService g;
    public final zda h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public jl4(bl4 bl4Var, e29 e29Var, ExecutorService executorService, zda zdaVar) {
        bl4Var.a();
        hl4 hl4Var = new hl4(bl4Var.a, e29Var);
        dm4 dm4Var = new dm4(bl4Var);
        khe kheVar = khe.E;
        if (kheVar == null) {
            kheVar = new khe();
            khe.E = kheVar;
        }
        tic ticVar = tic.c;
        if (ticVar == null) {
            ticVar = new tic(kheVar);
            tic.c = ticVar;
        }
        e66 e66Var = new e66(new is2(bl4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = bl4Var;
        this.b = hl4Var;
        this.c = dm4Var;
        this.d = ticVar;
        this.e = e66Var;
        this.g = executorService;
        this.h = zdaVar;
    }

    public final void a(d6b d6bVar) {
        synchronized (this.f) {
            this.k.add(d6bVar);
        }
    }

    public final synchronized void b(fb0 fb0Var, fb0 fb0Var2) {
        boolean z = fb0Var2.b == 4;
        String str = fb0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (TextUtils.equals(fb0Var.a, str)) {
                r2 = !(fb0Var.b == 4);
            } else {
                r2 = true;
            }
        }
        if (r2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((nl4) it.next()).a;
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
        fb0 z;
        byte b;
        synchronized (l) {
            bl4 bl4Var = this.a;
            bl4Var.a();
            m17 e = m17.e(bl4Var.a);
            try {
                z = this.c.z();
                int i = z.b;
                b = 2;
                boolean z2 = true;
                if (i != 2 && i != 1) {
                    z2 = false;
                }
                if (z2) {
                    String i2 = i(z);
                    dm4 dm4Var = this.c;
                    eb0 a = z.a();
                    a.a = i2;
                    a.b = 3;
                    z = a.a();
                    dm4Var.r(z);
                }
            } finally {
                if (e != null) {
                    e.P();
                }
            }
        }
        l(z);
        this.h.execute(new il4(this, b));
    }

    public final fb0 d(fb0 fb0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        String str;
        pb0 pb0Var;
        bl4 bl4Var = this.a;
        bl4Var.a();
        String str2 = bl4Var.c.a;
        String str3 = fb0Var.a;
        bl4Var.a();
        String str4 = bl4Var.c.h;
        String str5 = fb0Var.d;
        hl4 hl4Var = this.b;
        se1 se1Var = hl4Var.c;
        if (!se1Var.c()) {
            throw new ll4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = hl4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection c = hl4Var.c(a, str2);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    hl4.h(c);
                    responseCode = c.getResponseCode();
                    se1Var.e(responseCode);
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = c;
                }
            } catch (IOException | AssertionError unused) {
                httpURLConnection = c;
            }
            if (responseCode >= 200 && responseCode < 300) {
                pb0Var = hl4.f(c);
                c.disconnect();
                TrafficStats.clearThreadStatsTag();
                str = null;
            } else {
                hl4.b(c, null, str2, str4);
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
                        pb0 pb0Var2 = new pb0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        pb0Var = pb0Var2;
                    } else {
                        if (responseCode == 429) {
                            throw new ll4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            if (((byte) (0 | 1)) != 1) {
                                throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                            }
                            pb0 pb0Var3 = new pb0(null, 0L, 2);
                            httpURLConnection.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            pb0Var = pb0Var3;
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
            int F = np8.F(pb0Var.c);
            if (F != 0) {
                if (F == 1) {
                    eb0 a2 = fb0Var.a();
                    a2.g = "BAD CONFIG";
                    a2.b = 5;
                    return a2.a();
                }
                if (F != 2) {
                    throw new ll4("Firebase Installations Service is unavailable. Please try again later.");
                }
                m(str);
                eb0 a3 = fb0Var.a();
                a3.b = 2;
                return a3.a();
            }
            String str6 = pb0Var.a;
            long j = pb0Var.b;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            eb0 a4 = fb0Var.a();
            a4.c = str6;
            a4.e = j;
            byte b = (byte) (a4.h | 1);
            a4.f = currentTimeMillis;
            a4.h = (byte) (b | 2);
            return a4.a();
        }
        throw new ll4("Firebase Installations Service is unavailable. Please try again later.");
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
        a(new ly4(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new il4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new cy4(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new il4(this, (byte) 1));
        return task;
    }

    public final void g(fb0 fb0Var) {
        synchronized (l) {
            bl4 bl4Var = this.a;
            bl4Var.a();
            m17 e = m17.e(bl4Var.a);
            try {
                this.c.r(fb0Var);
            } finally {
                if (e != null) {
                    e.P();
                }
            }
        }
    }

    public final void h() {
        bl4 bl4Var = this.a;
        bl4Var.a();
        u2f.g(bl4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        bl4Var.a();
        u2f.g(bl4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        bl4Var.a();
        u2f.g(bl4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        bl4Var.a();
        String str = bl4Var.c.b;
        Pattern pattern = tic.b;
        u2f.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        bl4Var.a();
        u2f.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", tic.b.matcher(bl4Var.c.a).matches());
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0018, code lost:
    
        if ("[DEFAULT]".equals(r1) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String i(fb0 fb0Var) {
        PublicKey publicKey;
        bl4 bl4Var = this.a;
        bl4Var.a();
        String str = bl4Var.b;
        if (!str.equals("CHIME_ANDROID_SDK")) {
            bl4Var.a();
        }
        if (fb0Var.b == 1) {
            wy5 wy5Var = ((wp5) this.e.get()).a;
            String str2 = null;
            String str3 = (String) wy5Var.b(wp5.d, null);
            if (str3 != null) {
                str2 = str3;
            } else {
                String str4 = (String) wy5Var.b(wp5.c, null);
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
                            digest[0] = (byte) (((digest[0] & 15) + ds7.w1) & ds7.d4);
                            str2 = Base64.encodeToString(digest, 0, 8, 11);
                        } catch (NoSuchAlgorithmException unused) {
                            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
                        }
                    }
                }
            }
            return TextUtils.isEmpty(str2) ? wgf.x0() : str2;
        }
        return wgf.x0();
    }

    public final fb0 j(fb0 fb0Var) {
        int responseCode;
        va0 e;
        String str = fb0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            wp5 wp5Var = (wp5) this.e.get();
            wp5Var.getClass();
            String[] strArr = wp5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) wp5Var.a.b(new ep8(ig4.q("|T|", wp5Var.b, "|", strArr[i])), null);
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
        bl4 bl4Var = this.a;
        bl4Var.a();
        String str4 = bl4Var.c.a;
        bl4Var.a();
        String str5 = bl4Var.c.h;
        bl4Var.a();
        String str6 = bl4Var.c.b;
        hl4 hl4Var = this.b;
        se1 se1Var = hl4Var.c;
        if (!se1Var.c()) {
            throw new ll4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = hl4.a("projects/" + str5 + "/installations");
        for (int i2 = 0; i2 <= 1; i2++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection c = hl4Var.c(a, str4);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    hl4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    se1Var.e(responseCode);
                } finally {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused2) {
            }
            if (responseCode >= 200 && responseCode < 300) {
                e = hl4.e(c);
            } else {
                hl4.b(c, str6, str4, str5);
                if (responseCode == 429) {
                    throw new ll4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                }
                if (responseCode < 500 || responseCode >= 600) {
                    Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                    va0 va0Var = new va0(null, null, null, null, 2);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    e = va0Var;
                } else {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            }
            int F = np8.F(e.e);
            if (F != 0) {
                if (F != 1) {
                    throw new ll4("Firebase Installations Service is unavailable. Please try again later.");
                }
                eb0 a2 = fb0Var.a();
                a2.g = "BAD CONFIG";
                a2.b = 5;
                return a2.a();
            }
            String str7 = e.b;
            String str8 = e.c;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            pb0 pb0Var = e.d;
            String str9 = pb0Var.a;
            long j = pb0Var.b;
            eb0 a3 = fb0Var.a();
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
        throw new ll4("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((d6b) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(fb0 fb0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((d6b) it.next()).b(fb0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
