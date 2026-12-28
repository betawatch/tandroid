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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ln4 implements mn4 {
    public static final Object l = new Object();
    public final dn4 a;
    public final jn4 b;
    public final jf4 c;
    public final h8f d;
    public final d96 e;
    public final Object f;
    public final ExecutorService g;
    public final tga h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public ln4(dn4 dn4Var, n59 n59Var, ExecutorService executorService, tga tgaVar) {
        dn4Var.a();
        jn4 jn4Var = new jn4(dn4Var.a, n59Var);
        jf4 jf4Var = new jf4(dn4Var);
        k4i k4iVar = k4i.J;
        if (k4iVar == null) {
            k4iVar = new k4i((byte) 28);
            k4i.J = k4iVar;
        }
        h8f h8fVar = h8f.c;
        if (h8fVar == null) {
            h8fVar = new h8f(k4iVar);
            h8f.c = h8fVar;
        }
        d96 d96Var = new d96(new os2(dn4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = dn4Var;
        this.b = jn4Var;
        this.c = jf4Var;
        this.d = h8fVar;
        this.e = d96Var;
        this.g = executorService;
        this.h = tgaVar;
    }

    public final void a(r8b r8bVar) {
        synchronized (this.f) {
            this.k.add(r8bVar);
        }
    }

    public final synchronized void b(kc0 kc0Var, kc0 kc0Var2) {
        boolean z = kc0Var2.b == 4;
        String str = kc0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (TextUtils.equals(kc0Var.a, str)) {
                r2 = !(kc0Var.b == 4);
            } else {
                r2 = true;
            }
        }
        if (r2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((pn4) it.next()).a;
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
        kc0 S;
        byte b;
        synchronized (l) {
            dn4 dn4Var = this.a;
            dn4Var.a();
            fj2 a = fj2.a(dn4Var.a);
            try {
                S = this.c.S();
                int i = S.b;
                b = 2;
                boolean z = true;
                if (i != 2 && i != 1) {
                    z = false;
                }
                if (z) {
                    String i2 = i(S);
                    jf4 jf4Var = this.c;
                    jc0 a2 = S.a();
                    a2.a = i2;
                    a2.b = 3;
                    S = a2.a();
                    jf4Var.N(S);
                }
            } finally {
                if (a != null) {
                    a.h0();
                }
            }
        }
        l(S);
        this.h.execute(new kn4(this, b));
    }

    public final kc0 d(kc0 kc0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        String str;
        uc0 uc0Var;
        dn4 dn4Var = this.a;
        dn4Var.a();
        String str2 = dn4Var.c.a;
        String str3 = kc0Var.a;
        dn4Var.a();
        String str4 = dn4Var.c.h;
        String str5 = kc0Var.d;
        jn4 jn4Var = this.b;
        hf1 hf1Var = jn4Var.c;
        if (!hf1Var.c()) {
            throw new nn4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = jn4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection c = jn4Var.c(a, str2);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    jn4.h(c);
                    responseCode = c.getResponseCode();
                    hf1Var.e(responseCode);
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = c;
                }
            } catch (IOException | AssertionError unused) {
                httpURLConnection = c;
            }
            if (responseCode >= 200 && responseCode < 300) {
                uc0Var = jn4.f(c);
                c.disconnect();
                TrafficStats.clearThreadStatsTag();
                str = null;
            } else {
                jn4.b(c, null, str2, str4);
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
                        uc0 uc0Var2 = new uc0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        uc0Var = uc0Var2;
                    } else {
                        if (responseCode == 429) {
                            throw new nn4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            if (((byte) (0 | 1)) != 1) {
                                throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                            }
                            uc0 uc0Var3 = new uc0(null, 0L, 2);
                            httpURLConnection.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            uc0Var = uc0Var3;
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
            int F = vs8.F(uc0Var.c);
            if (F != 0) {
                if (F == 1) {
                    jc0 a2 = kc0Var.a();
                    a2.g = "BAD CONFIG";
                    a2.b = 5;
                    return a2.a();
                }
                if (F != 2) {
                    throw new nn4("Firebase Installations Service is unavailable. Please try again later.");
                }
                m(str);
                jc0 a3 = kc0Var.a();
                a3.b = 2;
                return a3.a();
            }
            String str6 = uc0Var.a;
            long j = uc0Var.b;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            jc0 a4 = kc0Var.a();
            a4.c = str6;
            a4.e = j;
            byte b = (byte) (a4.h | 1);
            a4.f = currentTimeMillis;
            a4.h = (byte) (b | 2);
            return a4.a();
        }
        throw new nn4("Firebase Installations Service is unavailable. Please try again later.");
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
        a(new v05(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new kn4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new m05(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new kn4(this, (byte) 1));
        return task;
    }

    public final void g(kc0 kc0Var) {
        synchronized (l) {
            dn4 dn4Var = this.a;
            dn4Var.a();
            fj2 a = fj2.a(dn4Var.a);
            try {
                this.c.N(kc0Var);
            } finally {
                if (a != null) {
                    a.h0();
                }
            }
        }
    }

    public final void h() {
        dn4 dn4Var = this.a;
        dn4Var.a();
        dvh.g(dn4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        dn4Var.a();
        dvh.g(dn4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        dn4Var.a();
        dvh.g(dn4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        dn4Var.a();
        String str = dn4Var.c.b;
        Pattern pattern = h8f.b;
        dvh.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        dn4Var.a();
        dvh.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", h8f.b.matcher(dn4Var.c.a).matches());
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0018, code lost:
    
        if ("[DEFAULT]".equals(r1) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String i(kc0 kc0Var) {
        PublicKey publicKey;
        dn4 dn4Var = this.a;
        dn4Var.a();
        String str = dn4Var.b;
        if (!str.equals("CHIME_ANDROID_SDK")) {
            dn4Var.a();
        }
        if (kc0Var.b == 1) {
            d26 d26Var = ((qs5) this.e.get()).a;
            String str2 = null;
            String str3 = (String) d26Var.b(qs5.d, null);
            if (str3 != null) {
                str2 = str3;
            } else {
                String str4 = (String) d26Var.b(qs5.c, null);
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
                            digest[0] = (byte) (((digest[0] & 15) + yv7.w1) & yv7.d4);
                            str2 = Base64.encodeToString(digest, 0, 8, 11);
                        } catch (NoSuchAlgorithmException unused) {
                            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
                        }
                    }
                }
            }
            return TextUtils.isEmpty(str2) ? chi.h1() : str2;
        }
        return chi.h1();
    }

    public final kc0 j(kc0 kc0Var) {
        int responseCode;
        ac0 e;
        String str = kc0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            qs5 qs5Var = (qs5) this.e.get();
            qs5Var.getClass();
            String[] strArr = qs5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) qs5Var.a.b(new ms8(ss6.p("|T|", qs5Var.b, "|", strArr[i])), null);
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
        dn4 dn4Var = this.a;
        dn4Var.a();
        String str4 = dn4Var.c.a;
        dn4Var.a();
        String str5 = dn4Var.c.h;
        dn4Var.a();
        String str6 = dn4Var.c.b;
        jn4 jn4Var = this.b;
        hf1 hf1Var = jn4Var.c;
        if (!hf1Var.c()) {
            throw new nn4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = jn4.a("projects/" + str5 + "/installations");
        for (int i2 = 0; i2 <= 1; i2++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection c = jn4Var.c(a, str4);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    jn4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    hf1Var.e(responseCode);
                } finally {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused2) {
            }
            if (responseCode >= 200 && responseCode < 300) {
                e = jn4.e(c);
            } else {
                jn4.b(c, str6, str4, str5);
                if (responseCode == 429) {
                    throw new nn4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                }
                if (responseCode < 500 || responseCode >= 600) {
                    Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                    ac0 ac0Var = new ac0(null, null, null, null, 2);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    e = ac0Var;
                } else {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            }
            int F = vs8.F(e.e);
            if (F != 0) {
                if (F != 1) {
                    throw new nn4("Firebase Installations Service is unavailable. Please try again later.");
                }
                jc0 a2 = kc0Var.a();
                a2.g = "BAD CONFIG";
                a2.b = 5;
                return a2.a();
            }
            String str7 = e.b;
            String str8 = e.c;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            uc0 uc0Var = e.d;
            String str9 = uc0Var.a;
            long j = uc0Var.b;
            jc0 a3 = kc0Var.a();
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
        throw new nn4("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((r8b) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(kc0 kc0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((r8b) it.next()).b(kc0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
