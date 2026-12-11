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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lr5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final qv2 a;
    public final Context b;
    public final String c;
    public final bm4 d;
    public final w83 e;
    public fb0 f;

    public lr5(Context context, String str, bm4 bm4Var, w83 w83Var) {
        if (context == null) {
            ih6.i("appContext must not be null");
            throw null;
        }
        if (str == null) {
            ih6.i("appIdentifier must not be null");
            throw null;
        }
        this.b = context;
        this.c = str;
        this.d = bm4Var;
        this.e = w83Var;
        this.a = new qv2((byte) 2);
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
    public final xl4 b(boolean z) {
        String str;
        String str2 = null;
        if (!((Boolean) new n23(0, x27.s, o23.class, "isNotMainThread", "isNotMainThread()Z", 0, (byte) 2).invoke()).booleanValue()) {
            String str3 = "Must not be called on a main thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        bm4 bm4Var = this.d;
        if (z) {
            try {
                str = ((hb0) Tasks.await(((am4) bm4Var).f(), 10000L, timeUnit)).a;
            } catch (Exception e) {
                Log.w("FirebaseCrashlytics", "Error getting Firebase authentication token.", e);
            }
            str2 = (String) Tasks.await(((am4) bm4Var).e(), 10000L, timeUnit);
            return new xl4(str2, str);
        }
        str = null;
        str2 = (String) Tasks.await(((am4) bm4Var).e(), 10000L, timeUnit);
        return new xl4(str2, str);
    }

    public final synchronized fb0 c() {
        String str;
        fb0 fb0Var = this.f;
        if (fb0Var != null && (fb0Var.b != null || !this.e.a())) {
            return this.f;
        }
        rje rjeVar = rje.b;
        rjeVar.k("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        rjeVar.k("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            xl4 b = b(false);
            rjeVar.k("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new xl4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new fb0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new fb0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f = new fb0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        } else {
            this.f = new fb0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        rjeVar.k("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        qv2 qv2Var = this.a;
        Context context = this.b;
        synchronized (qv2Var) {
            String str2 = qv2Var.b;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                qv2Var.b = str2;
            }
            str = "".equals(str2) ? null : qv2Var.b;
        }
        return str;
    }
}
