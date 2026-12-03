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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class kl4 implements ll4 {
    public static final Object l = new Object();
    public final cl4 a;
    public final il4 b;
    public final em4 c;
    public final uic d;
    public final g66 e;
    public final Object f;
    public final ExecutorService g;
    public final aea h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public kl4(cl4 cl4Var, f29 f29Var, ExecutorService executorService, aea aeaVar) {
        cl4Var.a();
        il4 il4Var = new il4(cl4Var.a, f29Var);
        em4 em4Var = new em4(cl4Var);
        khe kheVar = khe.E;
        if (kheVar == null) {
            kheVar = new khe();
            khe.E = kheVar;
        }
        uic uicVar = uic.c;
        if (uicVar == null) {
            uicVar = new uic(kheVar);
            uic.c = uicVar;
        }
        g66 g66Var = new g66(new js2(cl4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = cl4Var;
        this.b = il4Var;
        this.c = em4Var;
        this.d = uicVar;
        this.e = g66Var;
        this.g = executorService;
        this.h = aeaVar;
    }

    public final void a(e6b e6bVar) {
        synchronized (this.f) {
            this.k.add(e6bVar);
        }
    }

    public final synchronized void b(gb0 gb0Var, gb0 gb0Var2) {
        boolean z = gb0Var2.b == 4;
        String str = gb0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (TextUtils.equals(gb0Var.a, str)) {
                r2 = !(gb0Var.b == 4);
            } else {
                r2 = true;
            }
        }
        if (r2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((ol4) it.next()).a;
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
        gb0 z;
        byte b;
        synchronized (l) {
            cl4 cl4Var = this.a;
            cl4Var.a();
            o17 e = o17.e(cl4Var.a);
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
                    em4 em4Var = this.c;
                    fb0 a = z.a();
                    a.a = i2;
                    a.b = 3;
                    z = a.a();
                    em4Var.r(z);
                }
            } finally {
                if (e != null) {
                    e.P();
                }
            }
        }
        l(z);
        this.h.execute(new jl4(this, b));
    }

    public final gb0 d(gb0 gb0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        String str;
        qb0 qb0Var;
        cl4 cl4Var = this.a;
        cl4Var.a();
        String str2 = cl4Var.c.a;
        String str3 = gb0Var.a;
        cl4Var.a();
        String str4 = cl4Var.c.h;
        String str5 = gb0Var.d;
        il4 il4Var = this.b;
        te1 te1Var = il4Var.c;
        if (!te1Var.c()) {
            throw new ml4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = il4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection c = il4Var.c(a, str2);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    il4.h(c);
                    responseCode = c.getResponseCode();
                    te1Var.e(responseCode);
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = c;
                }
            } catch (IOException | AssertionError unused) {
                httpURLConnection = c;
            }
            if (responseCode >= 200 && responseCode < 300) {
                qb0Var = il4.f(c);
                c.disconnect();
                TrafficStats.clearThreadStatsTag();
                str = null;
            } else {
                il4.b(c, null, str2, str4);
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
                        qb0 qb0Var2 = new qb0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        qb0Var = qb0Var2;
                    } else {
                        if (responseCode == 429) {
                            throw new ml4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            if (((byte) (0 | 1)) != 1) {
                                throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                            }
                            qb0 qb0Var3 = new qb0(null, 0L, 2);
                            httpURLConnection.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            qb0Var = qb0Var3;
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
            int F = op8.F(qb0Var.c);
            if (F != 0) {
                if (F == 1) {
                    fb0 a2 = gb0Var.a();
                    a2.g = "BAD CONFIG";
                    a2.b = 5;
                    return a2.a();
                }
                if (F != 2) {
                    throw new ml4("Firebase Installations Service is unavailable. Please try again later.");
                }
                m(str);
                fb0 a3 = gb0Var.a();
                a3.b = 2;
                return a3.a();
            }
            String str6 = qb0Var.a;
            long j = qb0Var.b;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            fb0 a4 = gb0Var.a();
            a4.c = str6;
            a4.e = j;
            byte b = (byte) (a4.h | 1);
            a4.f = currentTimeMillis;
            a4.h = (byte) (b | 2);
            return a4.a();
        }
        throw new ml4("Firebase Installations Service is unavailable. Please try again later.");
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
        a(new ny4(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new jl4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new ey4(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new jl4(this, (byte) 1));
        return task;
    }

    public final void g(gb0 gb0Var) {
        synchronized (l) {
            cl4 cl4Var = this.a;
            cl4Var.a();
            o17 e = o17.e(cl4Var.a);
            try {
                this.c.r(gb0Var);
            } finally {
                if (e != null) {
                    e.P();
                }
            }
        }
    }

    public final void h() {
        cl4 cl4Var = this.a;
        cl4Var.a();
        u2f.g(cl4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        cl4Var.a();
        u2f.g(cl4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        cl4Var.a();
        u2f.g(cl4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        cl4Var.a();
        String str = cl4Var.c.b;
        Pattern pattern = uic.b;
        u2f.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        cl4Var.a();
        u2f.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", uic.b.matcher(cl4Var.c.a).matches());
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0018, code lost:
    
        if ("[DEFAULT]".equals(r1) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String i(gb0 gb0Var) {
        PublicKey publicKey;
        cl4 cl4Var = this.a;
        cl4Var.a();
        String str = cl4Var.b;
        if (!str.equals("CHIME_ANDROID_SDK")) {
            cl4Var.a();
        }
        if (gb0Var.b == 1) {
            yy5 yy5Var = ((yp5) this.e.get()).a;
            String str2 = null;
            String str3 = (String) yy5Var.b(yp5.d, null);
            if (str3 != null) {
                str2 = str3;
            } else {
                String str4 = (String) yy5Var.b(yp5.c, null);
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
                            digest[0] = (byte) (((digest[0] & 15) + es7.w1) & es7.d4);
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

    public final gb0 j(gb0 gb0Var) {
        int responseCode;
        wa0 e;
        String str = gb0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            yp5 yp5Var = (yp5) this.e.get();
            yp5Var.getClass();
            String[] strArr = yp5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) yp5Var.a.b(new fp8(en4.q("|T|", yp5Var.b, "|", strArr[i])), null);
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
        cl4 cl4Var = this.a;
        cl4Var.a();
        String str4 = cl4Var.c.a;
        cl4Var.a();
        String str5 = cl4Var.c.h;
        cl4Var.a();
        String str6 = cl4Var.c.b;
        il4 il4Var = this.b;
        te1 te1Var = il4Var.c;
        if (!te1Var.c()) {
            throw new ml4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = il4.a("projects/" + str5 + "/installations");
        for (int i2 = 0; i2 <= 1; i2++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection c = il4Var.c(a, str4);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    il4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    te1Var.e(responseCode);
                } finally {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused2) {
            }
            if (responseCode >= 200 && responseCode < 300) {
                e = il4.e(c);
            } else {
                il4.b(c, str6, str4, str5);
                if (responseCode == 429) {
                    throw new ml4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                }
                if (responseCode < 500 || responseCode >= 600) {
                    Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                    wa0 wa0Var = new wa0(null, null, null, null, 2);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    e = wa0Var;
                } else {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            }
            int F = op8.F(e.e);
            if (F != 0) {
                if (F != 1) {
                    throw new ml4("Firebase Installations Service is unavailable. Please try again later.");
                }
                fb0 a2 = gb0Var.a();
                a2.g = "BAD CONFIG";
                a2.b = 5;
                return a2.a();
            }
            String str7 = e.b;
            String str8 = e.c;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            qb0 qb0Var = e.d;
            String str9 = qb0Var.a;
            long j = qb0Var.b;
            fb0 a3 = gb0Var.a();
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
        throw new ml4("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((e6b) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(gb0 gb0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((e6b) it.next()).b(gb0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
