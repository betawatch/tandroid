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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class os5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final hx5 a;
    public final Context b;
    public final String c;
    public final nn4 d;
    public final q83 e;
    public zb0 f;

    public os5(Context context, String str, nn4 nn4Var, q83 q83Var) {
        if (context == null) {
            ej6.j("appContext must not be null");
            throw null;
        }
        if (str == null) {
            ej6.j("appIdentifier must not be null");
            throw null;
        }
        this.b = context;
        this.c = str;
        this.d = nn4Var;
        this.e = q83Var;
        this.a = new hx5();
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
    public final jn4 b(boolean z) {
        String str;
        String str2 = null;
        if (!((Boolean) new f23(0, d57.s, g23.class, "isNotMainThread", "isNotMainThread()Z", 0, (byte) 2).invoke()).booleanValue()) {
            String str3 = "Must not be called on a main thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        nn4 nn4Var = this.d;
        if (z) {
            try {
                str = ((bc0) Tasks.await(((mn4) nn4Var).f(), 10000L, timeUnit)).a;
            } catch (Exception e) {
                Log.w("FirebaseCrashlytics", "Error getting Firebase authentication token.", e);
            }
            str2 = (String) Tasks.await(((mn4) nn4Var).e(), 10000L, timeUnit);
            return new jn4(str2, str);
        }
        str = null;
        str2 = (String) Tasks.await(((mn4) nn4Var).e(), 10000L, timeUnit);
        return new jn4(str2, str);
    }

    public final synchronized zb0 c() {
        String str;
        zb0 zb0Var = this.f;
        if (zb0Var != null && (zb0Var.b != null || !this.e.a())) {
            return this.f;
        }
        d5i d5iVar = d5i.d;
        d5iVar.j("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        d5iVar.j("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            jn4 b = b(false);
            d5iVar.j("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new jn4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new zb0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new zb0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f = new zb0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        } else {
            this.f = new zb0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        d5iVar.j("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        hx5 hx5Var = this.a;
        Context context = this.b;
        synchronized (hx5Var) {
            String str2 = hx5Var.a;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                hx5Var.a = str2;
            }
            str = "".equals(str2) ? null : hx5Var.a;
        }
        return str;
    }
}
