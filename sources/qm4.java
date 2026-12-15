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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qm4 implements rm4 {
    public static final Object l = new Object();
    public final im4 a;
    public final om4 b;
    public final qq4 c;
    public final bnc d;
    public final x86 e;
    public final Object f;
    public final ExecutorService g;
    public final nha h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public qm4(im4 im4Var, a69 a69Var, ExecutorService executorService, nha nhaVar) {
        im4Var.a();
        om4 om4Var = new om4(im4Var.a, a69Var);
        qq4 qq4Var = new qq4(im4Var);
        ule uleVar = ule.E;
        if (uleVar == null) {
            uleVar = new ule();
            ule.E = uleVar;
        }
        bnc bncVar = bnc.c;
        if (bncVar == null) {
            bncVar = new bnc(uleVar);
            bnc.c = bncVar;
        }
        x86 x86Var = new x86(new dt2(im4Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = im4Var;
        this.b = om4Var;
        this.c = qq4Var;
        this.d = bncVar;
        this.e = x86Var;
        this.g = executorService;
        this.h = nhaVar;
    }

    public final void a(iab iabVar) {
        synchronized (this.f) {
            this.k.add(iabVar);
        }
    }

    public final synchronized void b(rb0 rb0Var, rb0 rb0Var2) {
        boolean z = rb0Var2.b == 4;
        String str = rb0Var2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (TextUtils.equals(rb0Var.a, str)) {
                r2 = !(rb0Var.b == 4);
            } else {
                r2 = true;
            }
        }
        if (r2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((um4) it.next()).a;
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
        rb0 y;
        byte b;
        synchronized (l) {
            im4 im4Var = this.a;
            im4Var.a();
            u37 d = u37.d(im4Var.a);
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
                    qq4 qq4Var = this.c;
                    qb0 a = y.a();
                    a.a = i2;
                    a.b = 3;
                    y = a.a();
                    qq4Var.w(y);
                }
            } finally {
                if (d != null) {
                    d.O();
                }
            }
        }
        l(y);
        this.h.execute(new pm4(this, b));
    }

    public final rb0 d(rb0 rb0Var) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        String str;
        bc0 bc0Var;
        im4 im4Var = this.a;
        im4Var.a();
        String str2 = im4Var.c.a;
        String str3 = rb0Var.a;
        im4Var.a();
        String str4 = im4Var.c.h;
        String str5 = rb0Var.d;
        om4 om4Var = this.b;
        gf1 gf1Var = om4Var.c;
        if (!gf1Var.c()) {
            throw new sm4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = om4.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection c = om4Var.c(a, str2);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    om4.h(c);
                    responseCode = c.getResponseCode();
                    gf1Var.e(responseCode);
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = c;
                }
            } catch (IOException | AssertionError unused) {
                httpURLConnection = c;
            }
            if (responseCode >= 200 && responseCode < 300) {
                bc0Var = om4.f(c);
                c.disconnect();
                TrafficStats.clearThreadStatsTag();
                str = null;
            } else {
                om4.b(c, null, str2, str4);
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
                        bc0 bc0Var2 = new bc0(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        bc0Var = bc0Var2;
                    } else {
                        if (responseCode == 429) {
                            throw new sm4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            if (((byte) (0 | 1)) != 1) {
                                throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                            }
                            bc0 bc0Var3 = new bc0(null, 0L, 2);
                            httpURLConnection.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            bc0Var = bc0Var3;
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
            int F = ct8.F(bc0Var.c);
            if (F != 0) {
                if (F == 1) {
                    qb0 a2 = rb0Var.a();
                    a2.g = "BAD CONFIG";
                    a2.b = 5;
                    return a2.a();
                }
                if (F != 2) {
                    throw new sm4("Firebase Installations Service is unavailable. Please try again later.");
                }
                m(str);
                qb0 a3 = rb0Var.a();
                a3.b = 2;
                return a3.a();
            }
            String str6 = bc0Var.a;
            long j = bc0Var.b;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            qb0 a4 = rb0Var.a();
            a4.c = str6;
            a4.e = j;
            byte b = (byte) (a4.h | 1);
            a4.f = currentTimeMillis;
            a4.h = (byte) (b | 2);
            return a4.a();
        }
        throw new sm4("Firebase Installations Service is unavailable. Please try again later.");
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
        a(new tz4(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new pm4(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new kz4(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new pm4(this, (byte) 1));
        return task;
    }

    public final void g(rb0 rb0Var) {
        synchronized (l) {
            im4 im4Var = this.a;
            im4Var.a();
            u37 d = u37.d(im4Var.a);
            try {
                this.c.w(rb0Var);
            } finally {
                if (d != null) {
                    d.O();
                }
            }
        }
    }

    public final void h() {
        im4 im4Var = this.a;
        im4Var.a();
        j7f.g(im4Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        im4Var.a();
        j7f.g(im4Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        im4Var.a();
        j7f.g(im4Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        im4Var.a();
        String str = im4Var.c.b;
        Pattern pattern = bnc.b;
        j7f.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        im4Var.a();
        j7f.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", bnc.b.matcher(im4Var.c.a).matches());
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0018, code lost:
    
        if ("[DEFAULT]".equals(r1) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String i(rb0 rb0Var) {
        PublicKey publicKey;
        im4 im4Var = this.a;
        im4Var.a();
        String str = im4Var.b;
        if (!str.equals("CHIME_ANDROID_SDK")) {
            im4Var.a();
        }
        if (rb0Var.b == 1) {
            n16 n16Var = ((ms5) this.e.get()).a;
            String str2 = null;
            String str3 = (String) n16Var.b(ms5.d, null);
            if (str3 != null) {
                str2 = str3;
            } else {
                String str4 = (String) n16Var.b(ms5.c, null);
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
                            digest[0] = (byte) (((digest[0] & 15) + rv7.w1) & rv7.d4);
                            str2 = Base64.encodeToString(digest, 0, 8, 11);
                        } catch (NoSuchAlgorithmException unused) {
                            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
                        }
                    }
                }
            }
            return TextUtils.isEmpty(str2) ? elf.V() : str2;
        }
        return elf.V();
    }

    public final rb0 j(rb0 rb0Var) {
        int responseCode;
        hb0 e;
        String str = rb0Var.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            ms5 ms5Var = (ms5) this.e.get();
            ms5Var.getClass();
            String[] strArr = ms5.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) ms5Var.a.b(new ts8(io4.q("|T|", ms5Var.b, "|", strArr[i])), null);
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
        im4 im4Var = this.a;
        im4Var.a();
        String str4 = im4Var.c.a;
        im4Var.a();
        String str5 = im4Var.c.h;
        im4Var.a();
        String str6 = im4Var.c.b;
        om4 om4Var = this.b;
        gf1 gf1Var = om4Var.c;
        if (!gf1Var.c()) {
            throw new sm4("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = om4.a("projects/" + str5 + "/installations");
        for (int i2 = 0; i2 <= 1; i2++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection c = om4Var.c(a, str4);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    om4.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    gf1Var.e(responseCode);
                } finally {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused2) {
            }
            if (responseCode >= 200 && responseCode < 300) {
                e = om4.e(c);
            } else {
                om4.b(c, str6, str4, str5);
                if (responseCode == 429) {
                    throw new sm4("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                }
                if (responseCode < 500 || responseCode >= 600) {
                    Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                    hb0 hb0Var = new hb0(null, null, null, null, 2);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    e = hb0Var;
                } else {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            }
            int F = ct8.F(e.e);
            if (F != 0) {
                if (F != 1) {
                    throw new sm4("Firebase Installations Service is unavailable. Please try again later.");
                }
                qb0 a2 = rb0Var.a();
                a2.g = "BAD CONFIG";
                a2.b = 5;
                return a2.a();
            }
            String str7 = e.b;
            String str8 = e.c;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            bc0 bc0Var = e.d;
            String str9 = bc0Var.a;
            long j = bc0Var.b;
            qb0 a3 = rb0Var.a();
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
        throw new sm4("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((iab) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(rb0 rb0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((iab) it.next()).b(rb0Var)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
