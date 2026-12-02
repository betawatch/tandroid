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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class qk4 implements rk4 {
    public static final Object l = new Object();
    public final ik4 a;
    public final ok4 b;
    public final jl4 c;
    public final zhc d;
    public final k56 e;
    public final Object f;
    public final ExecutorService g;
    public final lda h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public qk4(ik4 ik4Var, o19 o19Var, ExecutorService executorService, lda ldaVar) {
        ik4Var.a();
        ok4 ok4Var = new ok4(ik4Var.a, o19Var);
        jl4 jl4Var = new jl4(ik4Var);
        nge ngeVar = nge.E;
        if (ngeVar == null) {
            ngeVar = new nge();
            nge.E = ngeVar;
        }
        zhc zhcVar = zhc.c;
        if (zhcVar == null) {
            zhcVar = new zhc(ngeVar);
            zhc.c = zhcVar;
        }
        k56 k56Var = new k56(new vr2(ik4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = ik4Var;
        this.b = ok4Var;
        this.c = jl4Var;
        this.d = zhcVar;
        this.e = k56Var;
        this.g = executorService;
        this.h = ldaVar;
    }

    public final void a(l5b l5bVar) {
        synchronized (this.f) {
            this.k.add(l5bVar);
        }
    }

    public final synchronized void b(sa0 sa0Var, sa0 sa0Var2) {
        boolean z = sa0Var2.b == 4;
        String str = sa0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (TextUtils.equals(sa0Var.a, str)) {
                r2 = !(sa0Var.b == 4);
            } else {
                r2 = true;
            }
        }
        if (r2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((uk4) it.next()).a;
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
        sa0 y;
        byte b;
        synchronized (l) {
            ik4 ik4Var = this.a;
            ik4Var.a();
            t07 e = t07.e(ik4Var.a);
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
                    jl4 jl4Var = this.c;
                    ra0 a = y.a();
                    a.a = i2;
                    a.b = 3;
                    y = a.a();
                    jl4Var.q(y);
                }
            } finally {
                if (e != null) {
                    e.Q();
                }
            }
        }
        l(y);
        this.h.execute(new pk4(this, b));
    }

    public final sa0 d(sa0 sa0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        String str;
        cb0 cb0Var;
        ik4 ik4Var = this.a;
        ik4Var.a();
        String str2 = ik4Var.c.a;
        String str3 = sa0Var.a;
        ik4Var.a();
        String str4 = ik4Var.c.h;
        String str5 = sa0Var.d;
        ok4 ok4Var = this.b;
        ge1 ge1Var = ok4Var.c;
        if (!ge1Var.c()) {
            throw new sk4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = ok4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection c = ok4Var.c(a, str2);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    ok4.h(c);
                    responseCode = c.getResponseCode();
                    ge1Var.e(responseCode);
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = c;
                }
            } catch (IOException | AssertionError unused) {
                httpURLConnection = c;
            }
            if (responseCode >= 200 && responseCode < 300) {
                cb0Var = ok4.f(c);
                c.disconnect();
                TrafficStats.clearThreadStatsTag();
                str = null;
            } else {
                ok4.b(c, null, str2, str4);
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
                        cb0 cb0Var2 = new cb0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        cb0Var = cb0Var2;
                    } else {
                        if (responseCode == 429) {
                            throw new sk4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            if (((byte) (0 | 1)) != 1) {
                                throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                            }
                            cb0 cb0Var3 = new cb0(null, 0L, 2);
                            httpURLConnection.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            cb0Var = cb0Var3;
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
            int F = zo8.F(cb0Var.c);
            if (F != 0) {
                if (F == 1) {
                    ra0 a2 = sa0Var.a();
                    a2.g = "BAD CONFIG";
                    a2.b = 5;
                    return a2.a();
                }
                if (F != 2) {
                    throw new sk4("Firebase Installations Service is unavailable. Please try again later.");
                }
                m(str);
                ra0 a3 = sa0Var.a();
                a3.b = 2;
                return a3.a();
            }
            String str6 = cb0Var.a;
            long j = cb0Var.b;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            ra0 a4 = sa0Var.a();
            a4.c = str6;
            a4.e = j;
            byte b = (byte) (a4.h | 1);
            a4.f = currentTimeMillis;
            a4.h = (byte) (b | 2);
            return a4.a();
        }
        throw new sk4("Firebase Installations Service is unavailable. Please try again later.");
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
        a(new rx4(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new pk4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new ix4(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new pk4(this, (byte) 1));
        return task;
    }

    public final void g(sa0 sa0Var) {
        synchronized (l) {
            ik4 ik4Var = this.a;
            ik4Var.a();
            t07 e = t07.e(ik4Var.a);
            try {
                this.c.q(sa0Var);
            } finally {
                if (e != null) {
                    e.Q();
                }
            }
        }
    }

    public final void h() {
        ik4 ik4Var = this.a;
        ik4Var.a();
        x1f.g(ik4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        ik4Var.a();
        x1f.g(ik4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        ik4Var.a();
        x1f.g(ik4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        ik4Var.a();
        String str = ik4Var.c.b;
        Pattern pattern = zhc.b;
        x1f.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        ik4Var.a();
        x1f.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", zhc.b.matcher(ik4Var.c.a).matches());
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0018, code lost:
    
        if ("[DEFAULT]".equals(r1) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String i(sa0 sa0Var) {
        PublicKey publicKey;
        ik4 ik4Var = this.a;
        ik4Var.a();
        String str = ik4Var.b;
        if (!str.equals("CHIME_ANDROID_SDK")) {
            ik4Var.a();
        }
        if (sa0Var.b == 1) {
            cy5 cy5Var = ((cp5) this.e.get()).a;
            String str2 = null;
            String str3 = (String) cy5Var.b(cp5.d, null);
            if (str3 != null) {
                str2 = str3;
            } else {
                String str4 = (String) cy5Var.b(cp5.c, null);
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
                            digest[0] = (byte) (((digest[0] & 15) + or7.w1) & or7.d4);
                            str2 = Base64.encodeToString(digest, 0, 8, 11);
                        } catch (NoSuchAlgorithmException unused) {
                            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
                        }
                    }
                }
            }
            return TextUtils.isEmpty(str2) ? xff.w0() : str2;
        }
        return xff.w0();
    }

    public final sa0 j(sa0 sa0Var) {
        int responseCode;
        ia0 e;
        String str = sa0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            cp5 cp5Var = (cp5) this.e.get();
            cp5Var.getClass();
            String[] strArr = cp5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) cp5Var.a.b(new qo8(nf4.r("|T|", cp5Var.b, "|", strArr[i])), null);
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
        ik4 ik4Var = this.a;
        ik4Var.a();
        String str4 = ik4Var.c.a;
        ik4Var.a();
        String str5 = ik4Var.c.h;
        ik4Var.a();
        String str6 = ik4Var.c.b;
        ok4 ok4Var = this.b;
        ge1 ge1Var = ok4Var.c;
        if (!ge1Var.c()) {
            throw new sk4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = ok4.a("projects/" + str5 + "/installations");
        for (int i2 = 0; i2 <= 1; i2++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection c = ok4Var.c(a, str4);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    ok4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    ge1Var.e(responseCode);
                } finally {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused2) {
            }
            if (responseCode >= 200 && responseCode < 300) {
                e = ok4.e(c);
            } else {
                ok4.b(c, str6, str4, str5);
                if (responseCode == 429) {
                    throw new sk4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                }
                if (responseCode < 500 || responseCode >= 600) {
                    Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                    ia0 ia0Var = new ia0(null, null, null, null, 2);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    e = ia0Var;
                } else {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            }
            int F = zo8.F(e.e);
            if (F != 0) {
                if (F != 1) {
                    throw new sk4("Firebase Installations Service is unavailable. Please try again later.");
                }
                ra0 a2 = sa0Var.a();
                a2.g = "BAD CONFIG";
                a2.b = 5;
                return a2.a();
            }
            String str7 = e.b;
            String str8 = e.c;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            cb0 cb0Var = e.d;
            String str9 = cb0Var.a;
            long j = cb0Var.b;
            ra0 a3 = sa0Var.a();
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
        throw new sk4("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((l5b) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(sa0 sa0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((l5b) it.next()).b(sa0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
