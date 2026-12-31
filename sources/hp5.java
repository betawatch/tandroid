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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hp5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final b93 a;
    public final Context b;
    public final String c;
    public final al4 d;
    public final b73 e;
    public ub0 f;

    public hp5(Context context, String str, al4 al4Var, b73 b73Var) {
        if (context == null) {
            qf6.j("appContext must not be null");
            throw null;
        }
        if (str == null) {
            qf6.j("appIdentifier must not be null");
            throw null;
        }
        this.b = context;
        this.c = str;
        this.d = al4Var;
        this.e = b73Var;
        this.a = new b93();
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
    public final wk4 b(boolean z) {
        String str;
        String str2 = null;
        if (!((Boolean) new q03(0, f17.s, r03.class, "isNotMainThread", "isNotMainThread()Z", 0, (byte) 2).invoke()).booleanValue()) {
            String str3 = "Must not be called on a main thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        al4 al4Var = this.d;
        if (z) {
            try {
                str = ((wb0) Tasks.await(((zk4) al4Var).f(), 10000L, timeUnit)).a;
            } catch (Exception e) {
                Log.w("FirebaseCrashlytics", "Error getting Firebase authentication token.", e);
            }
            str2 = (String) Tasks.await(((zk4) al4Var).e(), 10000L, timeUnit);
            return new wk4(str2, str);
        }
        str = null;
        str2 = (String) Tasks.await(((zk4) al4Var).e(), 10000L, timeUnit);
        return new wk4(str2, str);
    }

    public final synchronized ub0 c() {
        String str;
        ub0 ub0Var = this.f;
        if (ub0Var != null && (ub0Var.b != null || !this.e.a())) {
            return this.f;
        }
        qci qciVar = qci.d;
        qciVar.h("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        qciVar.h("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            wk4 b = b(false);
            qciVar.h("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new wk4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new ub0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new ub0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f = new ub0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        } else {
            this.f = new ub0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        qciVar.h("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        b93 b93Var = this.a;
        Context context = this.b;
        synchronized (b93Var) {
            String str2 = (String) b93Var.a;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                b93Var.a = str2;
            }
            str = "".equals(str2) ? null : (String) b93Var.a;
        }
        return str;
    }
}
