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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements d73 {
    public static final w73 Companion = new w73();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private wb5 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = wb5.e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.c(context, i);
    }

    private static final rde onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, a73 a73Var, Boolean bool) {
        Companion.getClass();
        if (!w73.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, a73Var);
        }
        return rde.a;
    }

    private static final rde onClearCredential$lambda$10$lambda$9(Executor executor, a73 a73Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new c63(a73Var, (byte) 2));
        return rde.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, a73 a73Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        zp9 zp9Var = new zp9();
        zp9Var.a = new zm2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof aq) && ((aq) exc).getStatusCode() == 40201) {
            zp9Var.a = new zm2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (w73.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, a73Var, zp9Var);
    }

    private static final rde onClearCredential$lambda$14$lambda$13(Executor executor, a73 a73Var, zp9 zp9Var) {
        executor.execute(new sz2((Object) a73Var, (Object) zp9Var, (byte) 21));
        return rde.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(a73 a73Var, zp9 zp9Var) {
        a73Var.v(zp9Var.a);
    }

    private static final rde onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, a73 a73Var, bn2 bn2Var) {
        Companion.getClass();
        if (!w73.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, a73Var);
        }
        return rde.a;
    }

    private static final rde onClearCredential$lambda$17$lambda$16(Executor executor, a73 a73Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new c63(a73Var, (byte) 6));
        return rde.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, an2 an2Var, CancellationSignal cancellationSignal, Executor executor, a73 a73Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(an2Var, cancellationSignal, executor, a73Var);
    }

    private static final rde onClearCredential$lambda$7(Executor executor, a73 a73Var) {
        executor.execute(new c63(a73Var, (byte) 7));
        return rde.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(a73 a73Var) {
        a73Var.v(new zm2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final rde onCreateCredential$lambda$5(Executor executor, a73 a73Var) {
        executor.execute(new c63(a73Var, (byte) 3));
        return rde.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(a73 a73Var) {
        a73Var.v(new m53("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final rde onGetCredential$lambda$1(Executor executor, a73 a73Var) {
        executor.execute(new c63(a73Var, (byte) 5));
        return rde.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(a73 a73Var) {
        a73Var.v(new q45("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final rde onGetCredential$lambda$3(Executor executor, a73 a73Var) {
        executor.execute(new c63(a73Var, (byte) 4));
        return rde.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(a73 a73Var) {
        a73Var.v(new q45("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(an2 an2Var, final CancellationSignal cancellationSignal, final Executor executor, final a73 a73Var) {
        uff a = hxg.a(this.context);
        byte b = 0;
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = ac5.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((ac5) it.next()).b();
        }
        bc5.a();
        knd b2 = lnd.b();
        b2.c = new ig4[]{fqf.a};
        b2.a = new rff(a, b);
        b2.b = false;
        b2.d = (char) 1554;
        a.e(1, b2.a()).addOnSuccessListener(new oq2(new w05() { // from class: v73
            @Override // w05
            public final Object invoke(Object obj) {
                rde runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, a73Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 12)).addOnFailureListener(new mv((Object) this, (Object) cancellationSignal, (Object) executor, (Object) a73Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final rde runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, a73 a73Var, Void r3) {
        Companion.getClass();
        if (!w73.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, a73Var);
        }
        return rde.a;
    }

    private static final rde runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, a73 a73Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new c63(a73Var, (byte) 8));
        return rde.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, a73 a73Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (w73.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, a73Var);
    }

    private static final rde runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, a73 a73Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new sz2((Object) a73Var, (Object) exc, (byte) 20));
        return rde.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(a73 a73Var, Exception exc) {
        a73Var.v(new zm2(exc.getMessage()));
    }

    public final wb5 getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    public final boolean isAvailableOnDevice(int i) {
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, i);
        boolean z = isGooglePlayServicesAvailable == 0;
        if (!z) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new nx2(isGooglePlayServicesAvailable, null, null));
        }
        return z;
    }

    public void onClearCredential(an2 an2Var, CancellationSignal cancellationSignal, Executor executor, a73 a73Var) {
        throw null;
    }

    @Override // d73
    public void onCreateCredential(Context context, t53 t53Var, CancellationSignal cancellationSignal, Executor executor, a73 a73Var) {
        context.getClass();
        t53Var.getClass();
        executor.getClass();
        a73Var.getClass();
        w73 w73Var = Companion;
        w73Var.getClass();
        if (w73.a(cancellationSignal)) {
            return;
        }
        if (!(t53Var instanceof l63)) {
            y5f.c("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 0;
        byte b2 = 1;
        vp vpVar = wp.g;
        if (isAvailableOnDevice) {
            j63 j63Var = new j63(context);
            l63 l63Var = (l63) t53Var;
            j63Var.h = cancellationSignal;
            j63Var.f = a73Var;
            j63Var.g = executor;
            w73Var.getClass();
            if (w73.a(cancellationSignal)) {
                return;
            }
            s53 s53Var = new s53("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", l63Var.a, l63Var.b, null, l63Var.d, null);
            aj4 aj4Var = new aj4(context, aj4.m, vpVar, ub5.c);
            knd b3 = lnd.b();
            b3.c = new ig4[]{vqf.b};
            b3.a = new tgf(s53Var, (byte) 4);
            b3.d = (char) 32704;
            Task e = aj4Var.e(1, b3.a());
            e.getClass();
            e.addOnSuccessListener(new oq2(new e63(cancellationSignal, j63Var, executor, a73Var, (byte) 0), (byte) 8)).addOnFailureListener(new mv((Object) cancellationSignal, (Object) j63Var, (Object) executor, (Object) a73Var, (byte) 9));
            return;
        }
        l63 l63Var2 = (l63) t53Var;
        o73 o73Var = new o73(context);
        o73Var.h = cancellationSignal;
        o73Var.f = a73Var;
        o73Var.g = executor;
        try {
            kf9 d = o73Var.d(l63Var2);
            w73Var.getClass();
            if (w73.a(cancellationSignal)) {
                return;
            }
            byte b4 = 14;
            aj4 aj4Var2 = new aj4(context, aj4.l, vpVar, new zn2(b4));
            knd b5 = lnd.b();
            b5.a = new tgf(aj4Var2, d, b);
            b5.d = (char) 5407;
            aj4Var2.e(0, b5.a()).addOnSuccessListener(new oq2(new f73(cancellationSignal, o73Var, b2), (byte) 10)).addOnFailureListener(new eb2(o73Var, cancellationSignal, b4));
        } catch (JSONException e2) {
            Companion.getClass();
            if (w73.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = o73Var.g;
            if (executor2 != null) {
                executor2.execute(new k73(o73Var, e2, b2));
            } else {
                i46.f("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (w73.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = o73Var.g;
            if (executor3 != null) {
                executor3.execute(new l73(o73Var, th, b2));
            } else {
                i46.f("executor");
                throw null;
            }
        }
    }

    @Override // d73
    public void onGetCredential(Context context, t45 t45Var, CancellationSignal cancellationSignal, Executor executor, a73 a73Var) {
        vp vpVar;
        zp zpVar = aj4.m;
        context.getClass();
        t45Var.getClass();
        boolean z = t45Var.b;
        List<c73> list = t45Var.a;
        executor.getClass();
        a73Var.getClass();
        Companion.getClass();
        if (w73.a(cancellationSignal)) {
            return;
        }
        Iterator it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            vpVar = wp.g;
            if (!hasNext) {
                Companion.getClass();
                for (c73 c73Var : list) {
                }
                if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                    Companion.getClass();
                    for (c73 c73Var2 : list) {
                    }
                    new h73(context).g(t45Var, cancellationSignal, executor, a73Var);
                    return;
                }
                p45 p45Var = new p45(context);
                p45Var.h = cancellationSignal;
                p45Var.f = a73Var;
                p45Var.g = executor;
                Companion.getClass();
                if (w73.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<c73> list2 = list;
                ArrayList arrayList = new ArrayList(dq2.c(list2, 10));
                for (c73 c73Var3 : list2) {
                    arrayList.add(new b73(c73Var3.a, c73Var3.b, c73Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = p45Var.e;
                context2.getClass();
                new aj4(context2, zpVar, vpVar, ub5.c).g(getCredentialRequest).addOnSuccessListener(new ux3((Object) new e63(cancellationSignal, p45Var, executor, a73Var, (byte) 1), (byte) 29)).addOnFailureListener(new ri(t45Var, p45Var, a73Var, executor, cancellationSignal));
                return;
            }
        } while (!(((c73) it.next()) instanceof v45));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (w73.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, a73Var);
            return;
        }
        t73 t73Var = new t73(context);
        t73Var.h = cancellationSignal;
        t73Var.f = a73Var;
        t73Var.g = executor;
        Companion.getClass();
        if (w73.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (c73 c73Var4 : list) {
            if (c73Var4 instanceof v45) {
                arrayList2.add(new b73(c73Var4.a, c73Var4.b, c73Var4.c, ((v45) c73Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = t73Var.e;
        context3.getClass();
        new aj4(context3, zpVar, vpVar, ub5.c).g(getCredentialRequest2).addOnSuccessListener(new oq2(new f73(cancellationSignal, t73Var, (byte) 2), (byte) 11)).addOnFailureListener(new wy2(t73Var, cancellationSignal, executor, a73Var));
    }

    @Override // d73
    public /* bridge */ /* synthetic */ void onPrepareCredential(t45 t45Var, CancellationSignal cancellationSignal, Executor executor, a73 a73Var) {
        super.onPrepareCredential(t45Var, cancellationSignal, executor, a73Var);
    }

    public void onSignalCredentialState(q3b q3bVar, Executor executor, a73 a73Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(wb5 wb5Var) {
        wb5Var.getClass();
        this.googleApiAvailability = wb5Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // d73
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // d73
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, f39 f39Var, CancellationSignal cancellationSignal, Executor executor, a73 a73Var) {
        super.onGetCredential(context, f39Var, cancellationSignal, executor, a73Var);
    }
}
