// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dx5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final ah3 a;
    public final Context b;
    public final String c;
    public final jq4 d;
    public final qa3 e;
    public rb0 f;

    public dx5(Context context, String str, jq4 jq4Var, qa3 qa3Var) {
        if (context == null) {
            nn6.k("appContext must not be null");
            throw null;
        }
        if (str == null) {
            nn6.k("appIdentifier must not be null");
            throw null;
        }
        this.b = context;
        this.c = str;
        this.d = jq4Var;
        this.e = qa3Var;
        this.a = new ah3();
    }

    public final synchronized String a(String str, SharedPreferences sharedPreferences) {
        String lowerCase;
        lowerCase = g.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
        String str2 = "Created new Crashlytics installation ID: " + lowerCase + " for FID: " + str;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str2, null);
        }
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(1:5))|6|(7:18|19|9|10|11|12|13)|8|9|10|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0072, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0073, code lost:
    
        android.util.Log.w("FirebaseCrashlytics", "Error getting Firebase installation id.", r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fq4 b(boolean z) {
        String str;
        String str2 = null;
        if (!((Boolean) new e43(0, p97.s, f43.class, "isNotMainThread", "isNotMainThread()Z", 0, (byte) 2).invoke()).booleanValue()) {
            String str3 = "Must not be called on a main thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        jq4 jq4Var = this.d;
        if (z) {
            try {
                str = ((tb0) Tasks.await(((iq4) jq4Var).f(), 10000L, timeUnit)).a;
            } catch (Exception e) {
                Log.w("FirebaseCrashlytics", "Error getting Firebase authentication token.", e);
            }
            str2 = (String) Tasks.await(((iq4) jq4Var).e(), 10000L, timeUnit);
            return new fq4(str2, str);
        }
        str = null;
        str2 = (String) Tasks.await(((iq4) jq4Var).e(), 10000L, timeUnit);
        return new fq4(str2, str);
    }

    public final synchronized rb0 c() {
        String str;
        rb0 rb0Var = this.f;
        if (rb0Var != null && (rb0Var.b != null || !this.e.a())) {
            return this.f;
        }
        ipf ipfVar = ipf.d;
        ipfVar.w4("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        ipfVar.w4("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            fq4 b = b(false);
            ipfVar.w4("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new fq4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new rb0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new rb0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f = new rb0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        } else {
            this.f = new rb0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        ipfVar.w4("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        ah3 ah3Var = this.a;
        Context context = this.b;
        synchronized (ah3Var) {
            String str2 = (String) ah3Var.a;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                ah3Var.a = str2;
            }
            str = "".equals(str2) ? null : (String) ah3Var.a;
        }
        return str;
    }
}
