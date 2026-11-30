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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class uj4 implements vj4 {
    public static final Object l = new Object();
    public final mj4 a;
    public final sj4 b;
    public final ao4 c;
    public final rgc d;
    public final n46 e;
    public final Object f;
    public final ExecutorService g;
    public final gca h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public uj4(mj4 mj4Var, k09 k09Var, ExecutorService executorService, gca gcaVar) {
        mj4Var.a();
        sj4 sj4Var = new sj4(mj4Var.a, k09Var);
        ao4 ao4Var = new ao4(mj4Var);
        jfe jfeVar = jfe.E;
        if (jfeVar == null) {
            jfeVar = new jfe();
            jfe.E = jfeVar;
        }
        rgc rgcVar = rgc.c;
        if (rgcVar == null) {
            rgcVar = new rgc(jfeVar);
            rgc.c = rgcVar;
        }
        n46 n46Var = new n46(new cr2(mj4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = mj4Var;
        this.b = sj4Var;
        this.c = ao4Var;
        this.d = rgcVar;
        this.e = n46Var;
        this.g = executorService;
        this.h = gcaVar;
    }

    public final void a(g4b g4bVar) {
        synchronized (this.f) {
            this.k.add(g4bVar);
        }
    }

    public final synchronized void b(ia0 ia0Var, ia0 ia0Var2) {
        boolean z = ia0Var2.b == 4;
        String str = ia0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (TextUtils.equals(ia0Var.a, str)) {
                r2 = !(ia0Var.b == 4);
            } else {
                r2 = true;
            }
        }
        if (r2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((yj4) it.next()).a;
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
        ia0 B0;
        byte b;
        synchronized (l) {
            mj4 mj4Var = this.a;
            mj4Var.a();
            uh2 k = uh2.k(mj4Var.a);
            try {
                B0 = this.c.B0();
                int i = B0.b;
                b = 2;
                boolean z = true;
                if (i != 2 && i != 1) {
                    z = false;
                }
                if (z) {
                    String i2 = i(B0);
                    ao4 ao4Var = this.c;
                    ha0 a = B0.a();
                    a.a = i2;
                    a.b = 3;
                    B0 = a.a();
                    ao4Var.V(B0);
                }
            } finally {
                if (k != null) {
                    k.U();
                }
            }
        }
        l(B0);
        this.h.execute(new tj4(this, b));
    }

    public final ia0 d(ia0 ia0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        String str;
        sa0 sa0Var;
        mj4 mj4Var = this.a;
        mj4Var.a();
        String str2 = mj4Var.c.a;
        String str3 = ia0Var.a;
        mj4Var.a();
        String str4 = mj4Var.c.h;
        String str5 = ia0Var.d;
        sj4 sj4Var = this.b;
        td1 td1Var = sj4Var.c;
        if (!td1Var.c()) {
            throw new wj4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = sj4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection c = sj4Var.c(a, str2);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    sj4.h(c);
                    responseCode = c.getResponseCode();
                    td1Var.e(responseCode);
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = c;
                }
            } catch (IOException | AssertionError unused) {
                httpURLConnection = c;
            }
            if (responseCode >= 200 && responseCode < 300) {
                sa0Var = sj4.f(c);
                c.disconnect();
                TrafficStats.clearThreadStatsTag();
                str = null;
            } else {
                sj4.b(c, null, str2, str4);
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
                        sa0 sa0Var2 = new sa0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        sa0Var = sa0Var2;
                    } else {
                        if (responseCode == 429) {
                            throw new wj4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            if (((byte) (0 | 1)) != 1) {
                                throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                            }
                            sa0 sa0Var3 = new sa0(null, 0L, 2);
                            httpURLConnection.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            sa0Var = sa0Var3;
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
            int F = tn8.F(sa0Var.c);
            if (F != 0) {
                if (F == 1) {
                    ha0 a2 = ia0Var.a();
                    a2.g = "BAD CONFIG";
                    a2.b = 5;
                    return a2.a();
                }
                if (F != 2) {
                    throw new wj4("Firebase Installations Service is unavailable. Please try again later.");
                }
                m(str);
                ha0 a3 = ia0Var.a();
                a3.b = 2;
                return a3.a();
            }
            String str6 = sa0Var.a;
            long j = sa0Var.b;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            ha0 a4 = ia0Var.a();
            a4.c = str6;
            a4.e = j;
            byte b = (byte) (a4.h | 1);
            a4.f = currentTimeMillis;
            a4.h = (byte) (b | 2);
            return a4.a();
        }
        throw new wj4("Firebase Installations Service is unavailable. Please try again later.");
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
        a(new vw4(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new tj4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new mw4(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new tj4(this, (byte) 1));
        return task;
    }

    public final void g(ia0 ia0Var) {
        synchronized (l) {
            mj4 mj4Var = this.a;
            mj4Var.a();
            uh2 k = uh2.k(mj4Var.a);
            try {
                this.c.V(ia0Var);
            } finally {
                if (k != null) {
                    k.U();
                }
            }
        }
    }

    public final void h() {
        mj4 mj4Var = this.a;
        mj4Var.a();
        r0f.g(mj4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        mj4Var.a();
        r0f.g(mj4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        mj4Var.a();
        r0f.g(mj4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        mj4Var.a();
        String str = mj4Var.c.b;
        Pattern pattern = rgc.b;
        r0f.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        mj4Var.a();
        r0f.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", rgc.b.matcher(mj4Var.c.a).matches());
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0018, code lost:
    
        if ("[DEFAULT]".equals(r1) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String i(ia0 ia0Var) {
        PublicKey publicKey;
        mj4 mj4Var = this.a;
        mj4Var.a();
        String str = mj4Var.b;
        if (!str.equals("CHIME_ANDROID_SDK")) {
            mj4Var.a();
        }
        if (ia0Var.b == 1) {
            ex5 ex5Var = ((go5) this.e.get()).a;
            String str2 = null;
            String str3 = (String) ex5Var.b(go5.d, null);
            if (str3 != null) {
                str2 = str3;
            } else {
                String str4 = (String) ex5Var.b(go5.c, null);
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
                            digest[0] = (byte) (((digest[0] & 15) + lq7.w1) & lq7.d4);
                            str2 = Base64.encodeToString(digest, 0, 8, 11);
                        } catch (NoSuchAlgorithmException unused) {
                            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
                        }
                    }
                }
            }
            return TextUtils.isEmpty(str2) ? uef.x0() : str2;
        }
        return uef.x0();
    }

    public final ia0 j(ia0 ia0Var) {
        int responseCode;
        y90 e;
        String str = ia0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            go5 go5Var = (go5) this.e.get();
            go5Var.getClass();
            String[] strArr = go5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) go5Var.a.b(new kn8(se4.r("|T|", go5Var.b, "|", strArr[i])), null);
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
        mj4 mj4Var = this.a;
        mj4Var.a();
        String str4 = mj4Var.c.a;
        mj4Var.a();
        String str5 = mj4Var.c.h;
        mj4Var.a();
        String str6 = mj4Var.c.b;
        sj4 sj4Var = this.b;
        td1 td1Var = sj4Var.c;
        if (!td1Var.c()) {
            throw new wj4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = sj4.a("projects/" + str5 + "/installations");
        for (int i2 = 0; i2 <= 1; i2++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection c = sj4Var.c(a, str4);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    sj4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    td1Var.e(responseCode);
                } finally {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused2) {
            }
            if (responseCode >= 200 && responseCode < 300) {
                e = sj4.e(c);
            } else {
                sj4.b(c, str6, str4, str5);
                if (responseCode == 429) {
                    throw new wj4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                }
                if (responseCode < 500 || responseCode >= 600) {
                    Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                    y90 y90Var = new y90(null, null, null, null, 2);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    e = y90Var;
                } else {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            }
            int F = tn8.F(e.e);
            if (F != 0) {
                if (F != 1) {
                    throw new wj4("Firebase Installations Service is unavailable. Please try again later.");
                }
                ha0 a2 = ia0Var.a();
                a2.g = "BAD CONFIG";
                a2.b = 5;
                return a2.a();
            }
            String str7 = e.b;
            String str8 = e.c;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            sa0 sa0Var = e.d;
            String str9 = sa0Var.a;
            long j = sa0Var.b;
            ha0 a3 = ia0Var.a();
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
        throw new wj4("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((g4b) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(ia0 ia0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((g4b) it.next()).b(ia0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
