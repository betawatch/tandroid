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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fj4 implements gj4 {
    public static final Object l = new Object();
    public final xi4 a;
    public final dj4 b;
    public final u38 c;
    public final bkf d;
    public final r36 e;
    public final Object f;
    public final ExecutorService g;
    public final t7a h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public fj4(xi4 xi4Var, oy8 oy8Var, ExecutorService executorService, t7a t7aVar) {
        xi4Var.a();
        dj4 dj4Var = new dj4(xi4Var.a, oy8Var);
        u38 u38Var = new u38(xi4Var);
        cri criVar = cri.I;
        if (criVar == null) {
            criVar = new cri((byte) 28);
            cri.I = criVar;
        }
        bkf bkfVar = bkf.c;
        if (bkfVar == null) {
            bkfVar = new bkf(criVar);
            bkf.c = bkfVar;
        }
        r36 r36Var = new r36(new dq2(xi4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = xi4Var;
        this.b = dj4Var;
        this.c = u38Var;
        this.d = bkfVar;
        this.e = r36Var;
        this.g = executorService;
        this.h = t7aVar;
    }

    public final void a(nya nyaVar) {
        synchronized (this.f) {
            this.k.add(nyaVar);
        }
    }

    public final synchronized void b(ec0 ec0Var, ec0 ec0Var2) {
        boolean z = ec0Var2.b == 4;
        String str = ec0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (TextUtils.equals(ec0Var.a, str)) {
                r2 = !(ec0Var.b == 4);
            } else {
                r2 = true;
            }
        }
        if (r2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((jj4) it.next()).a;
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
        ec0 f0;
        byte b;
        synchronized (l) {
            xi4 xi4Var = this.a;
            xi4Var.a();
            yg2 d = yg2.d(xi4Var.a);
            try {
                f0 = this.c.f0();
                int i = f0.b;
                b = 2;
                boolean z = true;
                if (i != 2 && i != 1) {
                    z = false;
                }
                if (z) {
                    String i2 = i(f0);
                    u38 u38Var = this.c;
                    dc0 a = f0.a();
                    a.a = i2;
                    a.b = 3;
                    f0 = a.a();
                    u38Var.K(f0);
                }
            } finally {
                if (d != null) {
                    d.Z();
                }
            }
        }
        l(f0);
        this.h.execute(new ej4(this, b));
    }

    public final ec0 d(ec0 ec0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        String str;
        oc0 oc0Var;
        xi4 xi4Var = this.a;
        xi4Var.a();
        String str2 = xi4Var.c.a;
        String str3 = ec0Var.a;
        xi4Var.a();
        String str4 = xi4Var.c.h;
        String str5 = ec0Var.d;
        dj4 dj4Var = this.b;
        ne1 ne1Var = dj4Var.c;
        if (!ne1Var.c()) {
            throw new hj4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = dj4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection c = dj4Var.c(a, str2);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    dj4.h(c);
                    responseCode = c.getResponseCode();
                    ne1Var.e(responseCode);
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = c;
                }
            } catch (IOException | AssertionError unused) {
                httpURLConnection = c;
            }
            if (responseCode >= 200 && responseCode < 300) {
                oc0Var = dj4.f(c);
                c.disconnect();
                TrafficStats.clearThreadStatsTag();
                str = null;
            } else {
                dj4.b(c, null, str2, str4);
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
                        oc0 oc0Var2 = new oc0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        oc0Var = oc0Var2;
                    } else {
                        if (responseCode == 429) {
                            throw new hj4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            if (((byte) (0 | 1)) != 1) {
                                throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                            }
                            oc0 oc0Var3 = new oc0(null, 0L, 2);
                            httpURLConnection.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            oc0Var = oc0Var3;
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
            int F = qm8.F(oc0Var.c);
            if (F != 0) {
                if (F == 1) {
                    dc0 a2 = ec0Var.a();
                    a2.g = "BAD CONFIG";
                    a2.b = 5;
                    return a2.a();
                }
                if (F != 2) {
                    throw new hj4("Firebase Installations Service is unavailable. Please try again later.");
                }
                m(str);
                dc0 a3 = ec0Var.a();
                a3.b = 2;
                return a3.a();
            }
            String str6 = oc0Var.a;
            long j = oc0Var.b;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            dc0 a4 = ec0Var.a();
            a4.c = str6;
            a4.e = j;
            byte b = (byte) (a4.h | 1);
            a4.f = currentTimeMillis;
            a4.h = (byte) (b | 2);
            return a4.a();
        }
        throw new hj4("Firebase Installations Service is unavailable. Please try again later.");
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
        a(new mw4(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new ej4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new dw4(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new ej4(this, (byte) 1));
        return task;
    }

    public final void g(ec0 ec0Var) {
        synchronized (l) {
            xi4 xi4Var = this.a;
            xi4Var.a();
            yg2 d = yg2.d(xi4Var.a);
            try {
                this.c.K(ec0Var);
            } finally {
                if (d != null) {
                    d.Z();
                }
            }
        }
    }

    public final void h() {
        xi4 xi4Var = this.a;
        xi4Var.a();
        c7i.g(xi4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        xi4Var.a();
        c7i.g(xi4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        xi4Var.a();
        c7i.g(xi4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        xi4Var.a();
        String str = xi4Var.c.b;
        Pattern pattern = bkf.b;
        c7i.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        xi4Var.a();
        c7i.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", bkf.b.matcher(xi4Var.c.a).matches());
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0018, code lost:
    
        if ("[DEFAULT]".equals(r1) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String i(ec0 ec0Var) {
        PublicKey publicKey;
        xi4 xi4Var = this.a;
        xi4Var.a();
        String str = xi4Var.b;
        if (!str.equals("CHIME_ANDROID_SDK")) {
            xi4Var.a();
        }
        if (ec0Var.b == 1) {
            qw5 qw5Var = ((nn5) this.e.get()).a;
            String str2 = null;
            String str3 = (String) qw5Var.b(nn5.d, null);
            if (str3 != null) {
                str2 = str3;
            } else {
                String str4 = (String) qw5Var.b(nn5.c, null);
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
                            digest[0] = (byte) (((digest[0] & 15) + jq7.w1) & jq7.d4);
                            str2 = Base64.encodeToString(digest, 0, 8, 11);
                        } catch (NoSuchAlgorithmException unused) {
                            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
                        }
                    }
                }
            }
            return TextUtils.isEmpty(str2) ? cj2.i() : str2;
        }
        return cj2.i();
    }

    public final ec0 j(ec0 ec0Var) {
        int responseCode;
        ub0 e;
        String str = ec0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            nn5 nn5Var = (nn5) this.e.get();
            nn5Var.getClass();
            String[] strArr = nn5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) nn5Var.a.b(new hm8(tm6.q("|T|", nn5Var.b, "|", strArr[i])), null);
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
        xi4 xi4Var = this.a;
        xi4Var.a();
        String str4 = xi4Var.c.a;
        xi4Var.a();
        String str5 = xi4Var.c.h;
        xi4Var.a();
        String str6 = xi4Var.c.b;
        dj4 dj4Var = this.b;
        ne1 ne1Var = dj4Var.c;
        if (!ne1Var.c()) {
            throw new hj4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = dj4.a("projects/" + str5 + "/installations");
        for (int i2 = 0; i2 <= 1; i2++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection c = dj4Var.c(a, str4);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    dj4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    ne1Var.e(responseCode);
                } finally {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused2) {
            }
            if (responseCode >= 200 && responseCode < 300) {
                e = dj4.e(c);
            } else {
                dj4.b(c, str6, str4, str5);
                if (responseCode == 429) {
                    throw new hj4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                }
                if (responseCode < 500 || responseCode >= 600) {
                    Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                    ub0 ub0Var = new ub0(null, null, null, null, 2);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    e = ub0Var;
                } else {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            }
            int F = qm8.F(e.e);
            if (F != 0) {
                if (F != 1) {
                    throw new hj4("Firebase Installations Service is unavailable. Please try again later.");
                }
                dc0 a2 = ec0Var.a();
                a2.g = "BAD CONFIG";
                a2.b = 5;
                return a2.a();
            }
            String str7 = e.b;
            String str8 = e.c;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            oc0 oc0Var = e.d;
            String str9 = oc0Var.a;
            long j = oc0Var.b;
            dc0 a3 = ec0Var.a();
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
        throw new hj4("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((nya) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(ec0 ec0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((nya) it.next()).b(ec0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
