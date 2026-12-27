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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements c73 {
    public static final v73 Companion = new v73();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private vb5 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = vb5.e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.c(context, i);
    }

    private static final fce onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, z63 z63Var, Boolean bool) {
        Companion.getClass();
        if (!v73.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, z63Var);
        }
        return fce.a;
    }

    private static final fce onClearCredential$lambda$10$lambda$9(Executor executor, z63 z63Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new b63(z63Var, (byte) 2));
        return fce.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, z63 z63Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        ap9 ap9Var = new ap9();
        ap9Var.a = new ym2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof aq) && ((aq) exc).getStatusCode() == 40201) {
            ap9Var.a = new ym2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (v73.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, z63Var, ap9Var);
    }

    private static final fce onClearCredential$lambda$14$lambda$13(Executor executor, z63 z63Var, ap9 ap9Var) {
        executor.execute(new rz2((Object) z63Var, (Object) ap9Var, (byte) 21));
        return fce.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(z63 z63Var, ap9 ap9Var) {
        z63Var.v(ap9Var.a);
    }

    private static final fce onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, z63 z63Var, an2 an2Var) {
        Companion.getClass();
        if (!v73.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, z63Var);
        }
        return fce.a;
    }

    private static final fce onClearCredential$lambda$17$lambda$16(Executor executor, z63 z63Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new b63(z63Var, (byte) 6));
        return fce.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, zm2 zm2Var, CancellationSignal cancellationSignal, Executor executor, z63 z63Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(zm2Var, cancellationSignal, executor, z63Var);
    }

    private static final fce onClearCredential$lambda$7(Executor executor, z63 z63Var) {
        executor.execute(new b63(z63Var, (byte) 7));
        return fce.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(z63 z63Var) {
        z63Var.v(new ym2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final fce onCreateCredential$lambda$5(Executor executor, z63 z63Var) {
        executor.execute(new b63(z63Var, (byte) 3));
        return fce.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(z63 z63Var) {
        z63Var.v(new l53("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final fce onGetCredential$lambda$1(Executor executor, z63 z63Var) {
        executor.execute(new b63(z63Var, (byte) 5));
        return fce.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(z63 z63Var) {
        z63Var.v(new p45("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final fce onGetCredential$lambda$3(Executor executor, z63 z63Var) {
        executor.execute(new b63(z63Var, (byte) 4));
        return fce.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(z63 z63Var) {
        z63Var.v(new p45("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(zm2 zm2Var, final CancellationSignal cancellationSignal, final Executor executor, final z63 z63Var) {
        fef a = uvg.a(this.context);
        byte b = 0;
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = zb5.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((zb5) it.next()).b();
        }
        ac5.a();
        bmd b2 = cmd.b();
        b2.c = new hg4[]{rof.a};
        b2.a = new cef(a, b);
        b2.b = false;
        b2.d = (char) 1554;
        a.e(1, b2.a()).addOnSuccessListener(new nq2(new v05() { // from class: u73
            @Override // v05
            public final Object invoke(Object obj) {
                fce runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, z63Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 12)).addOnFailureListener(new mv((Object) this, (Object) cancellationSignal, (Object) executor, (Object) z63Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fce runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, z63 z63Var, Void r3) {
        Companion.getClass();
        if (!v73.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, z63Var);
        }
        return fce.a;
    }

    private static final fce runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, z63 z63Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new b63(z63Var, (byte) 8));
        return fce.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, z63 z63Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (v73.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, z63Var);
    }

    private static final fce runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, z63 z63Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new rz2((Object) z63Var, (Object) exc, (byte) 20));
        return fce.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(z63 z63Var, Exception exc) {
        z63Var.v(new ym2(exc.getMessage()));
    }

    public final vb5 getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    public final boolean isAvailableOnDevice(int i) {
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, i);
        boolean z = isGooglePlayServicesAvailable == 0;
        if (!z) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new mx2(isGooglePlayServicesAvailable, null, null));
        }
        return z;
    }

    public void onClearCredential(zm2 zm2Var, CancellationSignal cancellationSignal, Executor executor, z63 z63Var) {
        throw null;
    }

    @Override // c73
    public void onCreateCredential(Context context, s53 s53Var, CancellationSignal cancellationSignal, Executor executor, z63 z63Var) {
        context.getClass();
        s53Var.getClass();
        executor.getClass();
        z63Var.getClass();
        v73 v73Var = Companion;
        v73Var.getClass();
        if (v73.a(cancellationSignal)) {
            return;
        }
        if (!(s53Var instanceof k63)) {
            j4f.c("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 0;
        byte b2 = 1;
        vp vpVar = wp.g;
        if (isAvailableOnDevice) {
            i63 i63Var = new i63(context);
            k63 k63Var = (k63) s53Var;
            i63Var.h = cancellationSignal;
            i63Var.f = z63Var;
            i63Var.g = executor;
            v73Var.getClass();
            if (v73.a(cancellationSignal)) {
                return;
            }
            r53 r53Var = new r53("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", k63Var.a, k63Var.b, null, k63Var.d, null);
            zi4 zi4Var = new zi4(context, zi4.m, vpVar, tb5.c);
            bmd b3 = cmd.b();
            b3.c = new hg4[]{xrf.b};
            b3.a = new eff(r53Var, (byte) 4);
            b3.d = (char) 32704;
            Task e = zi4Var.e(1, b3.a());
            e.getClass();
            e.addOnSuccessListener(new nq2(new d63(cancellationSignal, i63Var, executor, z63Var, (byte) 0), (byte) 8)).addOnFailureListener(new mv((Object) cancellationSignal, (Object) i63Var, (Object) executor, (Object) z63Var, (byte) 9));
            return;
        }
        k63 k63Var2 = (k63) s53Var;
        n73 n73Var = new n73(context);
        n73Var.h = cancellationSignal;
        n73Var.f = z63Var;
        n73Var.g = executor;
        try {
            ke9 d = n73Var.d(k63Var2);
            v73Var.getClass();
            if (v73.a(cancellationSignal)) {
                return;
            }
            byte b4 = 14;
            zi4 zi4Var2 = new zi4(context, zi4.l, vpVar, new yn2(b4));
            bmd b5 = cmd.b();
            b5.a = new eff(zi4Var2, d, b);
            b5.d = (char) 5407;
            zi4Var2.e(0, b5.a()).addOnSuccessListener(new nq2(new e73(cancellationSignal, n73Var, b2), (byte) 10)).addOnFailureListener(new db2(n73Var, cancellationSignal, b4));
        } catch (JSONException e2) {
            Companion.getClass();
            if (v73.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = n73Var.g;
            if (executor2 != null) {
                executor2.execute(new j73(n73Var, e2, b2));
            } else {
                g46.f("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (v73.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = n73Var.g;
            if (executor3 != null) {
                executor3.execute(new k73(n73Var, th, b2));
            } else {
                g46.f("executor");
                throw null;
            }
        }
    }

    @Override // c73
    public void onGetCredential(Context context, s45 s45Var, CancellationSignal cancellationSignal, Executor executor, z63 z63Var) {
        vp vpVar;
        zp zpVar = zi4.m;
        context.getClass();
        s45Var.getClass();
        boolean z = s45Var.b;
        List<b73> list = s45Var.a;
        executor.getClass();
        z63Var.getClass();
        Companion.getClass();
        if (v73.a(cancellationSignal)) {
            return;
        }
        Iterator it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            vpVar = wp.g;
            if (!hasNext) {
                Companion.getClass();
                for (b73 b73Var : list) {
                }
                if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                    Companion.getClass();
                    for (b73 b73Var2 : list) {
                    }
                    new g73(context).g(s45Var, cancellationSignal, executor, z63Var);
                    return;
                }
                o45 o45Var = new o45(context);
                o45Var.h = cancellationSignal;
                o45Var.f = z63Var;
                o45Var.g = executor;
                Companion.getClass();
                if (v73.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<b73> list2 = list;
                ArrayList arrayList = new ArrayList(cq2.d(list2, 10));
                for (b73 b73Var3 : list2) {
                    arrayList.add(new a73(b73Var3.a, b73Var3.b, b73Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = o45Var.e;
                context2.getClass();
                new zi4(context2, zpVar, vpVar, tb5.c).g(getCredentialRequest).addOnSuccessListener(new tx3((Object) new d63(cancellationSignal, o45Var, executor, z63Var, (byte) 1), (byte) 29)).addOnFailureListener(new ri(s45Var, o45Var, z63Var, executor, cancellationSignal));
                return;
            }
        } while (!(((b73) it.next()) instanceof u45));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (v73.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, z63Var);
            return;
        }
        s73 s73Var = new s73(context);
        s73Var.h = cancellationSignal;
        s73Var.f = z63Var;
        s73Var.g = executor;
        Companion.getClass();
        if (v73.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (b73 b73Var4 : list) {
            if (b73Var4 instanceof u45) {
                arrayList2.add(new a73(b73Var4.a, b73Var4.b, b73Var4.c, ((u45) b73Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = s73Var.e;
        context3.getClass();
        new zi4(context3, zpVar, vpVar, tb5.c).g(getCredentialRequest2).addOnSuccessListener(new nq2(new e73(cancellationSignal, s73Var, (byte) 2), (byte) 11)).addOnFailureListener(new vy2(s73Var, cancellationSignal, executor, z63Var));
    }

    @Override // c73
    public /* bridge */ /* synthetic */ void onPrepareCredential(s45 s45Var, CancellationSignal cancellationSignal, Executor executor, z63 z63Var) {
        super.onPrepareCredential(s45Var, cancellationSignal, executor, z63Var);
    }

    public void onSignalCredentialState(r2b r2bVar, Executor executor, z63 z63Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(vb5 vb5Var) {
        vb5Var.getClass();
        this.googleApiAvailability = vb5Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // c73
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // c73
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, f29 f29Var, CancellationSignal cancellationSignal, Executor executor, z63 z63Var) {
        super.onGetCredential(context, f29Var, cancellationSignal, executor, z63Var);
    }
}
