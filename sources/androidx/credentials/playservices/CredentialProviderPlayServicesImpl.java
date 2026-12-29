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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements h43 {
    public static final b53 Companion = new b53();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private v75 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = v75.e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.c(context, i);
    }

    private static final a8f onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, d43 d43Var, Boolean bool) {
        Companion.getClass();
        if (!b53.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, d43Var);
        }
        return a8f.a;
    }

    private static final a8f onClearCredential$lambda$10$lambda$9(Executor executor, d43 d43Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new g33(d43Var, (byte) 2));
        return a8f.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, d43 d43Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        mi9 mi9Var = new mi9();
        mi9Var.a = new mk2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof np) && ((np) exc).getStatusCode() == 40201) {
            mi9Var.a = new mk2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (b53.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, d43Var, mi9Var);
    }

    private static final a8f onClearCredential$lambda$14$lambda$13(Executor executor, d43 d43Var, mi9 mi9Var) {
        executor.execute(new zw2((Object) d43Var, (Object) mi9Var, (byte) 21));
        return a8f.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(d43 d43Var, mi9 mi9Var) {
        d43Var.r(mi9Var.a);
    }

    private static final a8f onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, d43 d43Var, ok2 ok2Var) {
        Companion.getClass();
        if (!b53.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, d43Var);
        }
        return a8f.a;
    }

    private static final a8f onClearCredential$lambda$17$lambda$16(Executor executor, d43 d43Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new g33(d43Var, (byte) 6));
        return a8f.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, nk2 nk2Var, CancellationSignal cancellationSignal, Executor executor, d43 d43Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(nk2Var, cancellationSignal, executor, d43Var);
    }

    private static final a8f onClearCredential$lambda$7(Executor executor, d43 d43Var) {
        executor.execute(new g33(d43Var, (byte) 7));
        return a8f.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(d43 d43Var) {
        d43Var.r(new mk2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final a8f onCreateCredential$lambda$5(Executor executor, d43 d43Var) {
        executor.execute(new g33(d43Var, (byte) 3));
        return a8f.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(d43 d43Var) {
        d43Var.r(new s23("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final a8f onGetCredential$lambda$1(Executor executor, d43 d43Var) {
        executor.execute(new g33(d43Var, (byte) 5));
        return a8f.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(d43 d43Var) {
        d43Var.r(new q05("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final a8f onGetCredential$lambda$3(Executor executor, d43 d43Var) {
        executor.execute(new g33(d43Var, (byte) 4));
        return a8f.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(d43 d43Var) {
        d43Var.r(new q05("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(nk2 nk2Var, final CancellationSignal cancellationSignal, final Executor executor, final d43 d43Var) {
        w9g a = qrh.a(this.context);
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = z75.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((z75) it.next()).b();
        }
        a85.a();
        the b = uhe.b();
        b.c = new tc4[]{gkg.a};
        b.a = new h39(a, (byte) 27);
        b.b = false;
        b.d = (char) 1554;
        a.e(1, b.a()).addOnSuccessListener(new ao2(new xw4() { // from class: a53
            @Override // xw4
            public final Object invoke(Object obj) {
                a8f runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, d43Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 12)).addOnFailureListener(new yu((Object) this, (Object) cancellationSignal, (Object) executor, (Object) d43Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a8f runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, d43 d43Var, Void r3) {
        Companion.getClass();
        if (!b53.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, d43Var);
        }
        return a8f.a;
    }

    private static final a8f runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, d43 d43Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new g33(d43Var, (byte) 8));
        return a8f.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, d43 d43Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (b53.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, d43Var);
    }

    private static final a8f runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, d43 d43Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new zw2((Object) d43Var, (Object) exc, (byte) 20));
        return a8f.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(d43 d43Var, Exception exc) {
        d43Var.r(new mk2(exc.getMessage()));
    }

    public final v75 getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    public final boolean isAvailableOnDevice(int i) {
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, i);
        boolean z = isGooglePlayServicesAvailable == 0;
        if (!z) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new wu2(isGooglePlayServicesAvailable, null, null));
        }
        return z;
    }

    public void onClearCredential(nk2 nk2Var, CancellationSignal cancellationSignal, Executor executor, d43 d43Var) {
        throw null;
    }

    @Override // h43
    public void onCreateCredential(Context context, y23 y23Var, CancellationSignal cancellationSignal, Executor executor, d43 d43Var) {
        context.getClass();
        y23Var.getClass();
        executor.getClass();
        d43Var.getClass();
        b53 b53Var = Companion;
        b53Var.getClass();
        if (b53.a(cancellationSignal)) {
            return;
        }
        if (!(y23Var instanceof p33)) {
            xwf.c("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 1;
        ip ipVar = jp.g;
        if (isAvailableOnDevice) {
            n33 n33Var = new n33(context);
            p33 p33Var = (p33) y23Var;
            n33Var.h = cancellationSignal;
            n33Var.f = d43Var;
            n33Var.g = executor;
            b53Var.getClass();
            if (b53.a(cancellationSignal)) {
                return;
            }
            x23 x23Var = new x23("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", p33Var.a, p33Var.b, null, p33Var.d, null);
            if4 if4Var = new if4(context, if4.m, ipVar, t75.c);
            the b2 = uhe.b();
            b2.c = new tc4[]{wkg.b};
            b2.a = new whe(x23Var, (byte) 15);
            b2.d = (char) 32704;
            Task e = if4Var.e(1, b2.a());
            e.getClass();
            e.addOnSuccessListener(new ao2(new i33(cancellationSignal, n33Var, executor, d43Var, (byte) 0), (byte) 8)).addOnFailureListener(new yu((Object) cancellationSignal, (Object) n33Var, (Object) executor, (Object) d43Var, (byte) 9));
            return;
        }
        p33 p33Var2 = (p33) y23Var;
        s43 s43Var = new s43(context);
        s43Var.h = cancellationSignal;
        s43Var.f = d43Var;
        s43Var.g = executor;
        try {
            d89 d = s43Var.d(p33Var2);
            b53Var.getClass();
            if (b53.a(cancellationSignal)) {
                return;
            }
            byte b3 = 14;
            if4 if4Var2 = new if4(context, if4.l, ipVar, new ll2(b3));
            the b4 = uhe.b();
            b4.a = new whe(if4Var2, d, (byte) 11);
            b4.d = (char) 5407;
            if4Var2.e(0, b4.a()).addOnSuccessListener(new ao2(new j43(cancellationSignal, s43Var, b), (byte) 10)).addOnFailureListener(new f92(s43Var, cancellationSignal, b3));
        } catch (JSONException e2) {
            Companion.getClass();
            if (b53.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = s43Var.g;
            if (executor2 != null) {
                executor2.execute(new o43(s43Var, e2, b));
            } else {
                vy5.f("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (b53.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = s43Var.g;
            if (executor3 != null) {
                executor3.execute(new p43(s43Var, th, b));
            } else {
                vy5.f("executor");
                throw null;
            }
        }
    }

    @Override // h43
    public void onGetCredential(Context context, t05 t05Var, CancellationSignal cancellationSignal, Executor executor, d43 d43Var) {
        ip ipVar;
        mp mpVar = if4.m;
        context.getClass();
        t05Var.getClass();
        boolean z = t05Var.b;
        List<g43> list = t05Var.a;
        executor.getClass();
        d43Var.getClass();
        Companion.getClass();
        if (b53.a(cancellationSignal)) {
            return;
        }
        Iterator it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            ipVar = jp.g;
            if (!hasNext) {
                Companion.getClass();
                for (g43 g43Var : list) {
                }
                if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                    Companion.getClass();
                    for (g43 g43Var2 : list) {
                    }
                    new l43(context).g(t05Var, cancellationSignal, executor, d43Var);
                    return;
                }
                p05 p05Var = new p05(context);
                p05Var.h = cancellationSignal;
                p05Var.f = d43Var;
                p05Var.g = executor;
                Companion.getClass();
                if (b53.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<g43> list2 = list;
                ArrayList arrayList = new ArrayList(pn2.c(list2, 10));
                for (g43 g43Var3 : list2) {
                    arrayList.add(new f43(g43Var3.a, g43Var3.b, g43Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = p05Var.e;
                context2.getClass();
                new if4(context2, mpVar, ipVar, t75.c).g(getCredentialRequest).addOnSuccessListener(new uu3((Object) new i33(cancellationSignal, p05Var, executor, d43Var, (byte) 1), (byte) 29)).addOnFailureListener(new qi(t05Var, p05Var, d43Var, executor, cancellationSignal));
                return;
            }
        } while (!(((g43) it.next()) instanceof v05));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (b53.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, d43Var);
            return;
        }
        y43 y43Var = new y43(context);
        y43Var.h = cancellationSignal;
        y43Var.f = d43Var;
        y43Var.g = executor;
        Companion.getClass();
        if (b53.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (g43 g43Var4 : list) {
            if (g43Var4 instanceof v05) {
                arrayList2.add(new f43(g43Var4.a, g43Var4.b, g43Var4.c, ((v05) g43Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = y43Var.e;
        context3.getClass();
        new if4(context3, mpVar, ipVar, t75.c).g(getCredentialRequest2).addOnSuccessListener(new ao2(new j43(cancellationSignal, y43Var, (byte) 2), (byte) 11)).addOnFailureListener(new fw2(y43Var, cancellationSignal, executor, d43Var));
    }

    @Override // h43
    public /* bridge */ /* synthetic */ void onPrepareCredential(t05 t05Var, CancellationSignal cancellationSignal, Executor executor, d43 d43Var) {
        super.onPrepareCredential(t05Var, cancellationSignal, executor, d43Var);
    }

    public void onSignalCredentialState(lua luaVar, Executor executor, d43 d43Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(v75 v75Var) {
        v75Var.getClass();
        this.googleApiAvailability = v75Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // h43
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // h43
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, lw8 lw8Var, CancellationSignal cancellationSignal, Executor executor, d43 d43Var) {
        super.onGetCredential(context, lw8Var, cancellationSignal, executor, d43Var);
    }
}
