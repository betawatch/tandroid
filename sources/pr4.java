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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pr4 implements qr4 {
    public static final Object l = new Object();
    public final hr4 a;
    public final nr4 b;
    public final aj4 c;
    public final oyc d;
    public final nf6 e;
    public final Object f;
    public final ExecutorService g;
    public final era h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public pr4(hr4 hr4Var, ne9 ne9Var, ExecutorService executorService, era eraVar) {
        hr4Var.a();
        nr4 nr4Var = new nr4(hr4Var.a, ne9Var);
        aj4 aj4Var = new aj4(hr4Var);
        nu7 nu7Var = nu7.H;
        if (nu7Var == null) {
            nu7Var = new nu7();
            nu7.H = nu7Var;
        }
        oyc oycVar = oyc.c;
        if (oycVar == null) {
            oycVar = new oyc(nu7Var);
            oyc.c = oycVar;
        }
        nf6 nf6Var = new nf6(new lv2(hr4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = hr4Var;
        this.b = nr4Var;
        this.c = aj4Var;
        this.d = oycVar;
        this.e = nf6Var;
        this.g = executorService;
        this.h = eraVar;
    }

    public final void a(ckb ckbVar) {
        synchronized (this.f) {
            this.k.add(ckbVar);
        }
    }

    public final synchronized void b(cd0 cd0Var, cd0 cd0Var2) {
        boolean z = cd0Var2.b == 4;
        String str = cd0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (TextUtils.equals(cd0Var.a, str)) {
                r2 = !(cd0Var.b == 4);
            } else {
                r2 = true;
            }
        }
        if (r2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((tr4) it.next()).a;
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
        cd0 x;
        byte b;
        synchronized (l) {
            hr4 hr4Var = this.a;
            hr4Var.a();
            ab7 b2 = ab7.b(hr4Var.a);
            try {
                x = this.c.x();
                int i = x.b;
                b = 2;
                boolean z = true;
                if (i != 2 && i != 1) {
                    z = false;
                }
                if (z) {
                    String i2 = i(x);
                    aj4 aj4Var = this.c;
                    bd0 a = x.a();
                    a.a = i2;
                    a.b = 3;
                    x = a.a();
                    aj4Var.q(x);
                }
            } finally {
                if (b2 != null) {
                    b2.M();
                }
            }
        }
        l(x);
        this.h.execute(new or4(this, b));
    }

    public final cd0 d(cd0 cd0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        String str;
        md0 md0Var;
        hr4 hr4Var = this.a;
        hr4Var.a();
        String str2 = hr4Var.c.a;
        String str3 = cd0Var.a;
        hr4Var.a();
        String str4 = hr4Var.c.h;
        String str5 = cd0Var.d;
        nr4 nr4Var = this.b;
        wg1 wg1Var = nr4Var.c;
        if (!wg1Var.c()) {
            throw new rr4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = nr4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection c = nr4Var.c(a, str2);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    nr4.h(c);
                    responseCode = c.getResponseCode();
                    wg1Var.e(responseCode);
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = c;
                }
            } catch (IOException | AssertionError unused) {
                httpURLConnection = c;
            }
            if (responseCode >= 200 && responseCode < 300) {
                md0Var = nr4.f(c);
                c.disconnect();
                TrafficStats.clearThreadStatsTag();
                str = null;
            } else {
                nr4.b(c, null, str2, str4);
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
                        md0 md0Var2 = new md0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        md0Var = md0Var2;
                    } else {
                        if (responseCode == 429) {
                            throw new rr4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            if (((byte) (0 | 1)) != 1) {
                                throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                            }
                            md0 md0Var3 = new md0(null, 0L, 2);
                            httpURLConnection.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            md0Var = md0Var3;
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
            int F = j19.F(md0Var.c);
            if (F != 0) {
                if (F == 1) {
                    bd0 a2 = cd0Var.a();
                    a2.g = "BAD CONFIG";
                    a2.b = 5;
                    return a2.a();
                }
                if (F != 2) {
                    throw new rr4("Firebase Installations Service is unavailable. Please try again later.");
                }
                m(str);
                bd0 a3 = cd0Var.a();
                a3.b = 2;
                return a3.a();
            }
            String str6 = md0Var.a;
            long j = md0Var.b;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            bd0 a4 = cd0Var.a();
            a4.c = str6;
            a4.e = j;
            byte b = (byte) (a4.h | 1);
            a4.f = currentTimeMillis;
            a4.h = (byte) (b | 2);
            return a4.a();
        }
        throw new rr4("Firebase Installations Service is unavailable. Please try again later.");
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
        a(new b55(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new or4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new s45(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new or4(this, (byte) 1));
        return task;
    }

    public final void g(cd0 cd0Var) {
        synchronized (l) {
            hr4 hr4Var = this.a;
            hr4Var.a();
            ab7 b = ab7.b(hr4Var.a);
            try {
                this.c.q(cd0Var);
            } finally {
                if (b != null) {
                    b.M();
                }
            }
        }
    }

    public final void h() {
        hr4 hr4Var = this.a;
        hr4Var.a();
        zkf.g(hr4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        hr4Var.a();
        zkf.g(hr4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        hr4Var.a();
        zkf.g(hr4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        hr4Var.a();
        String str = hr4Var.c.b;
        Pattern pattern = oyc.b;
        zkf.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        hr4Var.a();
        zkf.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", oyc.b.matcher(hr4Var.c.a).matches());
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0018, code lost:
    
        if ("[DEFAULT]".equals(r1) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String i(cd0 cd0Var) {
        PublicKey publicKey;
        hr4 hr4Var = this.a;
        hr4Var.a();
        String str = hr4Var.b;
        if (!str.equals("CHIME_ANDROID_SDK")) {
            hr4Var.a();
        }
        if (cd0Var.b == 1) {
            d86 d86Var = ((oy5) this.e.get()).a;
            String str2 = null;
            String str3 = (String) d86Var.b(oy5.d, null);
            if (str3 != null) {
                str2 = str3;
            } else {
                String str4 = (String) d86Var.b(oy5.c, null);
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
                            digest[0] = (byte) (((digest[0] & 15) + j38.w1) & j38.d4);
                            str2 = Base64.encodeToString(digest, 0, 8, 11);
                        } catch (NoSuchAlgorithmException unused) {
                            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
                        }
                    }
                }
            }
            return TextUtils.isEmpty(str2) ? wuf.k1() : str2;
        }
        return wuf.k1();
    }

    public final cd0 j(cd0 cd0Var) {
        int responseCode;
        sc0 e;
        String str = cd0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            oy5 oy5Var = (oy5) this.e.get();
            oy5Var.getClass();
            String[] strArr = oy5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) oy5Var.a.b(new a19(yz6.n("|T|", oy5Var.b, "|", strArr[i])), null);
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
        hr4 hr4Var = this.a;
        hr4Var.a();
        String str4 = hr4Var.c.a;
        hr4Var.a();
        String str5 = hr4Var.c.h;
        hr4Var.a();
        String str6 = hr4Var.c.b;
        nr4 nr4Var = this.b;
        wg1 wg1Var = nr4Var.c;
        if (!wg1Var.c()) {
            throw new rr4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = nr4.a("projects/" + str5 + "/installations");
        for (int i2 = 0; i2 <= 1; i2++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection c = nr4Var.c(a, str4);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    nr4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    wg1Var.e(responseCode);
                } finally {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused2) {
            }
            if (responseCode >= 200 && responseCode < 300) {
                e = nr4.e(c);
            } else {
                nr4.b(c, str6, str4, str5);
                if (responseCode == 429) {
                    throw new rr4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                }
                if (responseCode < 500 || responseCode >= 600) {
                    Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                    sc0 sc0Var = new sc0(null, null, null, null, 2);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    e = sc0Var;
                } else {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            }
            int F = j19.F(e.e);
            if (F != 0) {
                if (F != 1) {
                    throw new rr4("Firebase Installations Service is unavailable. Please try again later.");
                }
                bd0 a2 = cd0Var.a();
                a2.g = "BAD CONFIG";
                a2.b = 5;
                return a2.a();
            }
            String str7 = e.b;
            String str8 = e.c;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            md0 md0Var = e.d;
            String str9 = md0Var.a;
            long j = md0Var.b;
            bd0 a3 = cd0Var.a();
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
        throw new rr4("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((ckb) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(cd0 cd0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((ckb) it.next()).b(cd0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
