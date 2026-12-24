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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ky5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final e36 a;
    public final Context b;
    public final String c;
    public final qr4 d;
    public final ub3 e;
    public rc0 f;

    public ky5(Context context, String str, qr4 qr4Var, ub3 ub3Var) {
        if (context == null) {
            wo6.j("appContext must not be null");
            throw null;
        }
        if (str == null) {
            wo6.j("appIdentifier must not be null");
            throw null;
        }
        this.b = context;
        this.c = str;
        this.d = qr4Var;
        this.e = ub3Var;
        this.a = new e36((byte) 0);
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
    public final mr4 b(boolean z) {
        String str;
        String str2 = null;
        if (!((Boolean) new h53(0, bb7.s, i53.class, "isNotMainThread", "isNotMainThread()Z", 0, (byte) 2).invoke()).booleanValue()) {
            String str3 = "Must not be called on a main thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        qr4 qr4Var = this.d;
        if (z) {
            try {
                str = ((tc0) Tasks.await(((pr4) qr4Var).f(), 10000L, timeUnit)).a;
            } catch (Exception e) {
                Log.w("FirebaseCrashlytics", "Error getting Firebase authentication token.", e);
            }
            str2 = (String) Tasks.await(((pr4) qr4Var).e(), 10000L, timeUnit);
            return new mr4(str2, str);
        }
        str = null;
        str2 = (String) Tasks.await(((pr4) qr4Var).e(), 10000L, timeUnit);
        return new mr4(str2, str);
    }

    public final synchronized rc0 c() {
        String str;
        rc0 rc0Var = this.f;
        if (rc0Var != null && (rc0Var.b != null || !this.e.a())) {
            return this.f;
        }
        vrf vrfVar = vrf.d;
        vrfVar.w4("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        vrfVar.w4("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            mr4 b = b(false);
            vrfVar.w4("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new mr4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new rc0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new rc0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f = new rc0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        } else {
            this.f = new rc0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        vrfVar.w4("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        e36 e36Var = this.a;
        Context context = this.b;
        synchronized (e36Var) {
            String str2 = e36Var.b;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                e36Var.b = str2;
            }
            str = "".equals(str2) ? null : e36Var.b;
        }
        return str;
    }
}
