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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fr4 implements gr4 {
    public static final Object l = new Object();
    public final xq4 a;
    public final dr4 b;
    public final si4 c;
    public final ige d;
    public final df6 e;
    public final Object f;
    public final ExecutorService g;
    public final xpa h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public fr4(xq4 xq4Var, kd9 kd9Var, ExecutorService executorService, xpa xpaVar) {
        xq4Var.a();
        dr4 dr4Var = new dr4(xq4Var.a, kd9Var);
        si4 si4Var = new si4(xq4Var);
        vt7 vt7Var = vt7.H;
        if (vt7Var == null) {
            vt7Var = new vt7();
            vt7.H = vt7Var;
        }
        ige igeVar = ige.c;
        if (igeVar == null) {
            igeVar = new ige(vt7Var);
            ige.c = igeVar;
        }
        df6 df6Var = new df6(new cv2(xq4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = xq4Var;
        this.b = dr4Var;
        this.c = si4Var;
        this.d = igeVar;
        this.e = df6Var;
        this.g = executorService;
        this.h = xpaVar;
    }

    public final void a(wib wibVar) {
        synchronized (this.f) {
            this.k.add(wibVar);
        }
    }

    public final synchronized void b(ad0 ad0Var, ad0 ad0Var2) {
        boolean z = ad0Var2.b == 4;
        String str = ad0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (TextUtils.equals(ad0Var.a, str)) {
                r2 = !(ad0Var.b == 4);
            } else {
                r2 = true;
            }
        }
        if (r2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((jr4) it.next()).a;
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
        ad0 x;
        byte b;
        synchronized (l) {
            xq4 xq4Var = this.a;
            xq4Var.a();
            ea7 a = ea7.a(xq4Var.a);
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
                    si4 si4Var = this.c;
                    zc0 a2 = x.a();
                    a2.a = i2;
                    a2.b = 3;
                    x = a2.a();
                    si4Var.q(x);
                }
            } finally {
                if (a != null) {
                    a.F();
                }
            }
        }
        l(x);
        this.h.execute(new er4(this, b));
    }

    public final ad0 d(ad0 ad0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        String str;
        kd0 kd0Var;
        xq4 xq4Var = this.a;
        xq4Var.a();
        String str2 = xq4Var.c.a;
        String str3 = ad0Var.a;
        xq4Var.a();
        String str4 = xq4Var.c.h;
        String str5 = ad0Var.d;
        dr4 dr4Var = this.b;
        pg1 pg1Var = dr4Var.c;
        if (!pg1Var.c()) {
            throw new hr4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = dr4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection c = dr4Var.c(a, str2);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    dr4.h(c);
                    responseCode = c.getResponseCode();
                    pg1Var.e(responseCode);
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = c;
                }
            } catch (IOException | AssertionError unused) {
                httpURLConnection = c;
            }
            if (responseCode >= 200 && responseCode < 300) {
                kd0Var = dr4.f(c);
                c.disconnect();
                TrafficStats.clearThreadStatsTag();
                str = null;
            } else {
                dr4.b(c, null, str2, str4);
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
                        kd0 kd0Var2 = new kd0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        kd0Var = kd0Var2;
                    } else {
                        if (responseCode == 429) {
                            throw new hr4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            if (((byte) (0 | 1)) != 1) {
                                throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                            }
                            kd0 kd0Var3 = new kd0(null, 0L, 2);
                            httpURLConnection.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            kd0Var = kd0Var3;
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
            int F = g09.F(kd0Var.c);
            if (F != 0) {
                if (F == 1) {
                    zc0 a2 = ad0Var.a();
                    a2.g = "BAD CONFIG";
                    a2.b = 5;
                    return a2.a();
                }
                if (F != 2) {
                    throw new hr4("Firebase Installations Service is unavailable. Please try again later.");
                }
                m(str);
                zc0 a3 = ad0Var.a();
                a3.b = 2;
                return a3.a();
            }
            String str6 = kd0Var.a;
            long j = kd0Var.b;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            zc0 a4 = ad0Var.a();
            a4.c = str6;
            a4.e = j;
            byte b = (byte) (a4.h | 1);
            a4.f = currentTimeMillis;
            a4.h = (byte) (b | 2);
            return a4.a();
        }
        throw new hr4("Firebase Installations Service is unavailable. Please try again later.");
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
        a(new v45(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new er4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new m45(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new er4(this, (byte) 1));
        return task;
    }

    public final void g(ad0 ad0Var) {
        synchronized (l) {
            xq4 xq4Var = this.a;
            xq4Var.a();
            ea7 a = ea7.a(xq4Var.a);
            try {
                this.c.q(ad0Var);
            } finally {
                if (a != null) {
                    a.F();
                }
            }
        }
    }

    public final void h() {
        xq4 xq4Var = this.a;
        xq4Var.a();
        t2h.g(xq4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        xq4Var.a();
        t2h.g(xq4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        xq4Var.a();
        t2h.g(xq4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        xq4Var.a();
        String str = xq4Var.c.b;
        Pattern pattern = ige.b;
        t2h.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        xq4Var.a();
        t2h.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", ige.b.matcher(xq4Var.c.a).matches());
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0018, code lost:
    
        if ("[DEFAULT]".equals(r1) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String i(ad0 ad0Var) {
        PublicKey publicKey;
        xq4 xq4Var = this.a;
        xq4Var.a();
        String str = xq4Var.b;
        if (!str.equals("CHIME_ANDROID_SDK")) {
            xq4Var.a();
        }
        if (ad0Var.b == 1) {
            t76 t76Var = ((dy5) this.e.get()).a;
            String str2 = null;
            String str3 = (String) t76Var.b(dy5.d, null);
            if (str3 != null) {
                str2 = str3;
            } else {
                String str4 = (String) t76Var.b(dy5.c, null);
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
                            digest[0] = (byte) (((digest[0] & 15) + q28.w1) & q28.d4);
                            str2 = Base64.encodeToString(digest, 0, 8, 11);
                        } catch (NoSuchAlgorithmException unused) {
                            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
                        }
                    }
                }
            }
            return TextUtils.isEmpty(str2) ? nch.d1() : str2;
        }
        return nch.d1();
    }

    public final ad0 j(ad0 ad0Var) {
        int responseCode;
        qc0 e;
        String str = ad0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            dy5 dy5Var = (dy5) this.e.get();
            dy5Var.getClass();
            String[] strArr = dy5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) dy5Var.a.b(new xz8(cz6.o("|T|", dy5Var.b, "|", strArr[i])), null);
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
        xq4 xq4Var = this.a;
        xq4Var.a();
        String str4 = xq4Var.c.a;
        xq4Var.a();
        String str5 = xq4Var.c.h;
        xq4Var.a();
        String str6 = xq4Var.c.b;
        dr4 dr4Var = this.b;
        pg1 pg1Var = dr4Var.c;
        if (!pg1Var.c()) {
            throw new hr4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = dr4.a("projects/" + str5 + "/installations");
        for (int i2 = 0; i2 <= 1; i2++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection c = dr4Var.c(a, str4);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    dr4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    pg1Var.e(responseCode);
                } finally {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused2) {
            }
            if (responseCode >= 200 && responseCode < 300) {
                e = dr4.e(c);
            } else {
                dr4.b(c, str6, str4, str5);
                if (responseCode == 429) {
                    throw new hr4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                }
                if (responseCode < 500 || responseCode >= 600) {
                    Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                    qc0 qc0Var = new qc0(null, null, null, null, 2);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    e = qc0Var;
                } else {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            }
            int F = g09.F(e.e);
            if (F != 0) {
                if (F != 1) {
                    throw new hr4("Firebase Installations Service is unavailable. Please try again later.");
                }
                zc0 a2 = ad0Var.a();
                a2.g = "BAD CONFIG";
                a2.b = 5;
                return a2.a();
            }
            String str7 = e.b;
            String str8 = e.c;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            kd0 kd0Var = e.d;
            String str9 = kd0Var.a;
            long j = kd0Var.b;
            zc0 a3 = ad0Var.a();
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
        throw new hr4("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((wib) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(ad0 ad0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((wib) it.next()).b(ad0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
