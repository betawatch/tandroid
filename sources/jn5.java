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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jn5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final qc3 a;
    public final Context b;
    public final String c;
    public final gj4 d;
    public final x53 e;
    public tb0 f;

    public jn5(Context context, String str, gj4 gj4Var, x53 x53Var) {
        if (context == null) {
            ld6.l("appContext must not be null");
            throw null;
        }
        if (str == null) {
            ld6.l("appIdentifier must not be null");
            throw null;
        }
        this.b = context;
        this.c = str;
        this.d = gj4Var;
        this.e = x53Var;
        this.a = new qc3();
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
    public final cj4 b(boolean z) {
        String str;
        String str2 = null;
        if (!((Boolean) new qz2(0, yy6.s, rz2.class, "isNotMainThread", "isNotMainThread()Z", 0, (byte) 2).invoke()).booleanValue()) {
            String str3 = "Must not be called on a main thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        gj4 gj4Var = this.d;
        if (z) {
            try {
                str = ((vb0) Tasks.await(((fj4) gj4Var).f(), 10000L, timeUnit)).a;
            } catch (Exception e) {
                Log.w("FirebaseCrashlytics", "Error getting Firebase authentication token.", e);
            }
            str2 = (String) Tasks.await(((fj4) gj4Var).e(), 10000L, timeUnit);
            return new cj4(str2, str);
        }
        str = null;
        str2 = (String) Tasks.await(((fj4) gj4Var).e(), 10000L, timeUnit);
        return new cj4(str2, str);
    }

    public final synchronized tb0 c() {
        String str;
        tb0 tb0Var = this.f;
        if (tb0Var != null && (tb0Var.b != null || !this.e.a())) {
            return this.f;
        }
        kci kciVar = kci.d;
        kciVar.h("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        kciVar.h("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            cj4 b = b(false);
            kciVar.h("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new cj4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new tb0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new tb0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f = new tb0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        } else {
            this.f = new tb0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        kciVar.h("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        qc3 qc3Var = this.a;
        Context context = this.b;
        synchronized (qc3Var) {
            String str2 = qc3Var.a;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                qc3Var.a = str2;
            }
            str = "".equals(str2) ? null : qc3Var.a;
        }
        return str;
    }
}
