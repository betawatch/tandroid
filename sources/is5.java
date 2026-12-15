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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class is5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final cw2 a;
    public final Context b;
    public final String c;
    public final rm4 d;
    public final k93 e;
    public gb0 f;

    public is5(Context context, String str, rm4 rm4Var, k93 k93Var) {
        if (context == null) {
            gi6.j("appContext must not be null");
            throw null;
        }
        if (str == null) {
            gi6.j("appIdentifier must not be null");
            throw null;
        }
        this.b = context;
        this.c = str;
        this.d = rm4Var;
        this.e = k93Var;
        this.a = new cw2();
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
    public final nm4 b(boolean z) {
        String str;
        String str2 = null;
        if (!((Boolean) new z23(0, v37.s, a33.class, "isNotMainThread", "isNotMainThread()Z", 0, (byte) 2).invoke()).booleanValue()) {
            String str3 = "Must not be called on a main thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        rm4 rm4Var = this.d;
        if (z) {
            try {
                str = ((ib0) Tasks.await(((qm4) rm4Var).f(), 10000L, timeUnit)).a;
            } catch (Exception e) {
                Log.w("FirebaseCrashlytics", "Error getting Firebase authentication token.", e);
            }
            str2 = (String) Tasks.await(((qm4) rm4Var).e(), 10000L, timeUnit);
            return new nm4(str2, str);
        }
        str = null;
        str2 = (String) Tasks.await(((qm4) rm4Var).e(), 10000L, timeUnit);
        return new nm4(str2, str);
    }

    public final synchronized gb0 c() {
        String str;
        gb0 gb0Var = this.f;
        if (gb0Var != null && (gb0Var.b != null || !this.e.a())) {
            return this.f;
        }
        ule uleVar = ule.b;
        uleVar.k("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        uleVar.k("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            nm4 b = b(false);
            uleVar.k("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new nm4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new gb0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new gb0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f = new gb0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        } else {
            this.f = new gb0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        uleVar.k("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        cw2 cw2Var = this.a;
        Context context = this.b;
        synchronized (cw2Var) {
            String str2 = cw2Var.a;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                cw2Var.a = str2;
            }
            str = "".equals(str2) ? null : cw2Var.a;
        }
        return str;
    }
}
