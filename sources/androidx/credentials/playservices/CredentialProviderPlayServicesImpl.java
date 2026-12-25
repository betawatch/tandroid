package androidx.credentials.playservices;

import android.content.Context;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements k73 {
    public static final d83 Companion = new d83();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private zb5 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = zb5.e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.c(context, i);
    }

    private static final etc onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, g73 g73Var, Boolean bool) {
        Companion.getClass();
        if (!d83.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, g73Var);
        }
        return etc.a;
    }

    private static final etc onClearCredential$lambda$10$lambda$9(Executor executor, g73 g73Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new i63(g73Var, (byte) 2));
        return etc.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, g73 g73Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        fp9 fp9Var = new fp9();
        fp9Var.a = new fn2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof cq) && ((cq) exc).getStatusCode() == 40201) {
            fp9Var.a = new fn2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (d83.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, g73Var, fp9Var);
    }

    private static final etc onClearCredential$lambda$14$lambda$13(Executor executor, g73 g73Var, fp9 fp9Var) {
        executor.execute(new yz2((Object) g73Var, (Object) fp9Var, (byte) 21));
        return etc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(g73 g73Var, fp9 fp9Var) {
        g73Var.b(fp9Var.a);
    }

    private static final etc onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, g73 g73Var, hn2 hn2Var) {
        Companion.getClass();
        if (!d83.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, g73Var);
        }
        return etc.a;
    }

    private static final etc onClearCredential$lambda$17$lambda$16(Executor executor, g73 g73Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new i63(g73Var, (byte) 6));
        return etc.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, gn2 gn2Var, CancellationSignal cancellationSignal, Executor executor, g73 g73Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(gn2Var, cancellationSignal, executor, g73Var);
    }

    private static final etc onClearCredential$lambda$7(Executor executor, g73 g73Var) {
        executor.execute(new i63(g73Var, (byte) 7));
        return etc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(g73 g73Var) {
        g73Var.b(new fn2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final etc onCreateCredential$lambda$5(Executor executor, g73 g73Var) {
        executor.execute(new i63(g73Var, (byte) 3));
        return etc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(g73 g73Var) {
        g73Var.b(new s53("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final etc onGetCredential$lambda$1(Executor executor, g73 g73Var) {
        executor.execute(new i63(g73Var, (byte) 5));
        return etc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(g73 g73Var) {
        g73Var.b(new t45("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final etc onGetCredential$lambda$3(Executor executor, g73 g73Var) {
        executor.execute(new i63(g73Var, (byte) 4));
        return etc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(g73 g73Var) {
        g73Var.b(new t45("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(gn2 gn2Var, final CancellationSignal cancellationSignal, final Executor executor, final g73 g73Var) {
        evd a = scf.a(this.context);
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = dc5.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((dc5) it.next()).b();
        }
        ec5.a();
        z2c b = a3c.b();
        b.c = new ng4[]{p5e.a};
        b.a = new kkd((Object) a, (byte) 3);
        b.b = false;
        b.d = (char) 1554;
        a.e(1, b.a()).addOnSuccessListener(new uq2(new a15() { // from class: c83
            @Override // a15
            public final Object invoke(Object obj) {
                etc runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, g73Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 12)).addOnFailureListener(new ov((Object) this, (Object) cancellationSignal, (Object) executor, (Object) g73Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final etc runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, g73 g73Var, Void r3) {
        Companion.getClass();
        if (!d83.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, g73Var);
        }
        return etc.a;
    }

    private static final etc runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, g73 g73Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new i63(g73Var, (byte) 8));
        return etc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, g73 g73Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (d83.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, g73Var);
    }

    private static final etc runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, g73 g73Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new yz2((Object) g73Var, (Object) exc, (byte) 20));
        return etc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(g73 g73Var, Exception exc) {
        g73Var.b(new fn2(exc.getMessage()));
    }

    public final zb5 getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    public final boolean isAvailableOnDevice(int i) {
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, i);
        boolean z = isGooglePlayServicesAvailable == 0;
        if (!z) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new tx2(isGooglePlayServicesAvailable, null, null));
        }
        return z;
    }

    public void onClearCredential(gn2 gn2Var, CancellationSignal cancellationSignal, Executor executor, g73 g73Var) {
        throw null;
    }

    @Override // k73
    public void onCreateCredential(Context context, z53 z53Var, CancellationSignal cancellationSignal, Executor executor, g73 g73Var) {
        context.getClass();
        z53Var.getClass();
        executor.getClass();
        g73Var.getClass();
        d83 d83Var = Companion;
        d83Var.getClass();
        if (d83.a(cancellationSignal)) {
            return;
        }
        if (!(z53Var instanceof r63)) {
            bid.c("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 1;
        xp xpVar = yp.g;
        if (isAvailableOnDevice) {
            p63 p63Var = new p63(context);
            r63 r63Var = (r63) z53Var;
            p63Var.h = cancellationSignal;
            p63Var.f = g73Var;
            p63Var.g = executor;
            d83Var.getClass();
            if (d83.a(cancellationSignal)) {
                return;
            }
            y53 y53Var = new y53("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", r63Var.a, r63Var.b, null, r63Var.d, null);
            fj4 fj4Var = new fj4(context, fj4.m, xpVar, xb5.c);
            z2c b2 = a3c.b();
            b2.c = new ng4[]{f6e.b};
            b2.a = new yce((Object) y53Var, (byte) 3);
            b2.d = (char) 32704;
            Task e = fj4Var.e(1, b2.a());
            e.getClass();
            e.addOnSuccessListener(new uq2(new k63(cancellationSignal, p63Var, executor, g73Var, (byte) 0), (byte) 8)).addOnFailureListener(new ov((Object) cancellationSignal, (Object) p63Var, (Object) executor, (Object) g73Var, (byte) 9));
            return;
        }
        r63 r63Var2 = (r63) z53Var;
        v73 v73Var = new v73(context);
        v73Var.h = cancellationSignal;
        v73Var.f = g73Var;
        v73Var.g = executor;
        try {
            oe9 d = v73Var.d(r63Var2);
            d83Var.getClass();
            if (d83.a(cancellationSignal)) {
                return;
            }
            byte b3 = 14;
            fj4 fj4Var2 = new fj4(context, fj4.l, xpVar, new fo2(b3));
            z2c b4 = a3c.b();
            b4.a = new r29(fj4Var2, d);
            b4.d = (char) 5407;
            fj4Var2.e(0, b4.a()).addOnSuccessListener(new uq2(new m73(cancellationSignal, v73Var, b), (byte) 10)).addOnFailureListener(new jb2(v73Var, cancellationSignal, b3));
        } catch (JSONException e2) {
            Companion.getClass();
            if (d83.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = v73Var.g;
            if (executor2 != null) {
                executor2.execute(new r73(v73Var, e2, b));
            } else {
                n46.e("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (d83.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = v73Var.g;
            if (executor3 != null) {
                executor3.execute(new s73(v73Var, th, b));
            } else {
                n46.e("executor");
                throw null;
            }
        }
    }

    @Override // k73
    public void onGetCredential(Context context, w45 w45Var, CancellationSignal cancellationSignal, Executor executor, g73 g73Var) {
        xp xpVar;
        bq bqVar = fj4.m;
        context.getClass();
        w45Var.getClass();
        boolean z = w45Var.b;
        List<j73> list = w45Var.a;
        executor.getClass();
        g73Var.getClass();
        Companion.getClass();
        if (d83.a(cancellationSignal)) {
            return;
        }
        Iterator it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            xpVar = yp.g;
            if (!hasNext) {
                Companion.getClass();
                for (j73 j73Var : list) {
                }
                if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                    Companion.getClass();
                    for (j73 j73Var2 : list) {
                    }
                    new o73(context).g(w45Var, cancellationSignal, executor, g73Var);
                    return;
                }
                s45 s45Var = new s45(context);
                s45Var.h = cancellationSignal;
                s45Var.f = g73Var;
                s45Var.g = executor;
                Companion.getClass();
                if (d83.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<j73> list2 = list;
                ArrayList arrayList = new ArrayList(jq2.c(list2, 10));
                for (j73 j73Var3 : list2) {
                    arrayList.add(new i73(j73Var3.a, j73Var3.b, j73Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = s45Var.e;
                context2.getClass();
                new fj4(context2, bqVar, xpVar, xb5.c).g(getCredentialRequest).addOnSuccessListener(new yx3((Object) new k63(cancellationSignal, s45Var, executor, g73Var, (byte) 1), (byte) 29)).addOnFailureListener(new si(w45Var, s45Var, g73Var, executor, cancellationSignal));
                return;
            }
        } while (!(((j73) it.next()) instanceof y45));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (d83.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, g73Var);
            return;
        }
        a83 a83Var = new a83(context);
        a83Var.h = cancellationSignal;
        a83Var.f = g73Var;
        a83Var.g = executor;
        Companion.getClass();
        if (d83.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (j73 j73Var4 : list) {
            if (j73Var4 instanceof y45) {
                arrayList2.add(new i73(j73Var4.a, j73Var4.b, j73Var4.c, ((y45) j73Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = a83Var.e;
        context3.getClass();
        new fj4(context3, bqVar, xpVar, xb5.c).g(getCredentialRequest2).addOnSuccessListener(new uq2(new m73(cancellationSignal, a83Var, (byte) 2), (byte) 11)).addOnFailureListener(new cz2(a83Var, cancellationSignal, executor, g73Var));
    }

    @Override // k73
    public /* bridge */ /* synthetic */ void onPrepareCredential(w45 w45Var, CancellationSignal cancellationSignal, Executor executor, g73 g73Var) {
        super.onPrepareCredential(w45Var, cancellationSignal, executor, g73Var);
    }

    public void onSignalCredentialState(y2b y2bVar, Executor executor, g73 g73Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(zb5 zb5Var) {
        zb5Var.getClass();
        this.googleApiAvailability = zb5Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // k73
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // k73
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, j29 j29Var, CancellationSignal cancellationSignal, Executor executor, g73 g73Var) {
        super.onGetCredential(context, j29Var, cancellationSignal, executor, g73Var);
    }
}
