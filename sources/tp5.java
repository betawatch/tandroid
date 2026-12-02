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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class tp5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final iu5 a;
    public final Context b;
    public final String c;
    public final ll4 d;
    public final o83 e;
    public ua0 f;

    public tp5(Context context, String str, ll4 ll4Var, o83 o83Var) {
        if (context == null) {
            of6.i("appContext must not be null");
            throw null;
        }
        if (str == null) {
            of6.i("appIdentifier must not be null");
            throw null;
        }
        this.b = context;
        this.c = str;
        this.d = ll4Var;
        this.e = o83Var;
        this.a = new iu5();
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
    public final hl4 b(boolean z) {
        String str;
        String str2 = null;
        if (!((Boolean) new f23(0, o17.s, g23.class, "isNotMainThread", "isNotMainThread()Z", 0, (byte) 2).invoke()).booleanValue()) {
            String str3 = "Must not be called on a main thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ll4 ll4Var = this.d;
        if (z) {
            try {
                str = ((wa0) Tasks.await(((kl4) ll4Var).f(), 10000L, timeUnit)).a;
            } catch (Exception e) {
                Log.w("FirebaseCrashlytics", "Error getting Firebase authentication token.", e);
            }
            str2 = (String) Tasks.await(((kl4) ll4Var).e(), 10000L, timeUnit);
            return new hl4(str2, str);
        }
        str = null;
        str2 = (String) Tasks.await(((kl4) ll4Var).e(), 10000L, timeUnit);
        return new hl4(str2, str);
    }

    public final synchronized ua0 c() {
        String str;
        ua0 ua0Var = this.f;
        if (ua0Var != null && (ua0Var.b != null || !this.e.a())) {
            return this.f;
        }
        lhe lheVar = lhe.b;
        lheVar.k("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        lheVar.k("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            hl4 b = b(false);
            lheVar.k("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new hl4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new ua0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new ua0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f = new ua0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        } else {
            this.f = new ua0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        lheVar.k("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        iu5 iu5Var = this.a;
        Context context = this.b;
        synchronized (iu5Var) {
            String str2 = iu5Var.b;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                iu5Var.b = str2;
            }
            str = "".equals(str2) ? null : iu5Var.b;
        }
        return str;
    }
}
