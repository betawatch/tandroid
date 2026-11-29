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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sn5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final ru2 a;
    public final Context b;
    public final String c;
    public final xj4 d;
    public final x73 e;
    public xa0 f;

    public sn5(Context context, String str, xj4 xj4Var, x73 x73Var) {
        if (context == null) {
            no5.i("appContext must not be null");
            throw null;
        }
        if (str == null) {
            no5.i("appIdentifier must not be null");
            throw null;
        }
        this.b = context;
        this.c = str;
        this.d = xj4Var;
        this.e = x73Var;
        this.a = new ru2();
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
    public final tj4 b(boolean z) {
        String str;
        String str2 = null;
        if (!((Boolean) new o13(0, oz6.s, p13.class, "isNotMainThread", "isNotMainThread()Z", 0, (byte) 2).invoke()).booleanValue()) {
            String str3 = "Must not be called on a main thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xj4 xj4Var = this.d;
        if (z) {
            try {
                str = ((za0) Tasks.await(((wj4) xj4Var).f(), 10000L, timeUnit)).a;
            } catch (Exception e) {
                Log.w("FirebaseCrashlytics", "Error getting Firebase authentication token.", e);
            }
            str2 = (String) Tasks.await(((wj4) xj4Var).e(), 10000L, timeUnit);
            return new tj4(str2, str);
        }
        str = null;
        str2 = (String) Tasks.await(((wj4) xj4Var).e(), 10000L, timeUnit);
        return new tj4(str2, str);
    }

    public final synchronized xa0 c() {
        String str;
        xa0 xa0Var = this.f;
        if (xa0Var != null && (xa0Var.b != null || !this.e.a())) {
            return this.f;
        }
        dee deeVar = dee.b;
        deeVar.k("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        deeVar.k("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            tj4 b = b(false);
            deeVar.k("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new tj4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new xa0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new xa0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f = new xa0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        } else {
            this.f = new xa0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        deeVar.k("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        ru2 ru2Var = this.a;
        Context context = this.b;
        synchronized (ru2Var) {
            String str2 = ru2Var.a;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                ru2Var.a = str2;
            }
            str = "".equals(str2) ? null : ru2Var.a;
        }
        return str;
    }
}
