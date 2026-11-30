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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements v23 {
    public static final o33 Companion = new o33();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private z15 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = z15.e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.c(context, i);
    }

    private static final edc onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, s23 s23Var, Boolean bool) {
        Companion.getClass();
        if (!o33.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, s23Var);
        }
        return edc.a;
    }

    private static final edc onClearCredential$lambda$10$lambda$9(Executor executor, s23 s23Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new u13(s23Var, (byte) 2));
        return edc.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, s23 s23Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        ec9 ec9Var = new ec9();
        ec9Var.a = new aj2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof ao) && ((ao) exc).getStatusCode() == 40201) {
            ec9Var.a = new aj2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (o33.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, s23Var, ec9Var);
    }

    private static final edc onClearCredential$lambda$14$lambda$13(Executor executor, s23 s23Var, ec9 ec9Var) {
        executor.execute(new mv2((Object) s23Var, (Object) ec9Var, (byte) 21));
        return edc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(s23 s23Var, ec9 ec9Var) {
        s23Var.a(ec9Var.a);
    }

    private static final edc onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, s23 s23Var, cj2 cj2Var) {
        Companion.getClass();
        if (!o33.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, s23Var);
        }
        return edc.a;
    }

    private static final edc onClearCredential$lambda$17$lambda$16(Executor executor, s23 s23Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new u13(s23Var, (byte) 6));
        return edc.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, bj2 bj2Var, CancellationSignal cancellationSignal, Executor executor, s23 s23Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(bj2Var, cancellationSignal, executor, s23Var);
    }

    private static final edc onClearCredential$lambda$7(Executor executor, s23 s23Var) {
        executor.execute(new u13(s23Var, (byte) 7));
        return edc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(s23 s23Var) {
        s23Var.a(new aj2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final edc onCreateCredential$lambda$5(Executor executor, s23 s23Var) {
        executor.execute(new u13(s23Var, (byte) 3));
        return edc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(s23 s23Var) {
        s23Var.a(new f13("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final edc onGetCredential$lambda$1(Executor executor, s23 s23Var) {
        executor.execute(new u13(s23Var, (byte) 5));
        return edc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(s23 s23Var) {
        s23Var.a(new pw4("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final edc onGetCredential$lambda$3(Executor executor, s23 s23Var) {
        executor.execute(new u13(s23Var, (byte) 4));
        return edc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(s23 s23Var) {
        s23Var.a(new pw4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(bj2 bj2Var, final CancellationSignal cancellationSignal, final Executor executor, final s23 s23Var) {
        xcd a = iue.a(this.context);
        byte b = 0;
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = d25.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((d25) it.next()).b();
        }
        e25.a();
        tnb b2 = unb.b();
        b2.c = new l94[]{knd.a};
        b2.a = new ucd(a, b);
        b2.b = false;
        b2.d = (char) 1554;
        a.e(1, b2.a()).addOnSuccessListener(new hu2(new ws4() { // from class: n33
            @Override // ws4
            public final Object invoke(Object obj) {
                edc runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, s23Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 10)).addOnFailureListener(new ot((Object) this, (Object) cancellationSignal, (Object) executor, (Object) s23Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final edc runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, s23 s23Var, Void r3) {
        Companion.getClass();
        if (!o33.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, s23Var);
        }
        return edc.a;
    }

    private static final edc runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, s23 s23Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new u13(s23Var, (byte) 8));
        return edc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, s23 s23Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (o33.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, s23Var);
    }

    private static final edc runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, s23 s23Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new mv2((Object) s23Var, (Object) exc, (byte) 20));
        return edc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(s23 s23Var, Exception exc) {
        s23Var.a(new aj2(exc.getMessage()));
    }

    public final z15 getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    public final boolean isAvailableOnDevice(int i) {
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, i);
        boolean z = isGooglePlayServicesAvailable == 0;
        if (!z) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new gt2(isGooglePlayServicesAvailable, null, null));
        }
        return z;
    }

    public void onClearCredential(bj2 bj2Var, CancellationSignal cancellationSignal, Executor executor, s23 s23Var) {
        throw null;
    }

    @Override // v23
    public void onCreateCredential(Context context, l13 l13Var, CancellationSignal cancellationSignal, Executor executor, s23 s23Var) {
        context.getClass();
        l13Var.getClass();
        executor.getClass();
        s23Var.getClass();
        o33 o33Var = Companion;
        o33Var.getClass();
        if (o33.a(cancellationSignal)) {
            return;
        }
        if (!(l13Var instanceof d23)) {
            fhc.f("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 1;
        vn vnVar = wn.g;
        if (isAvailableOnDevice) {
            b23 b23Var = new b23(context);
            d23 d23Var = (d23) l13Var;
            b23Var.h = cancellationSignal;
            b23Var.f = s23Var;
            b23Var.g = executor;
            o33Var.getClass();
            if (o33.a(cancellationSignal)) {
                return;
            }
            k13 k13Var = new k13("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", d23Var.a, d23Var.b, null, d23Var.d, null);
            sb4 sb4Var = new sb4(context, sb4.m, vnVar, x15.c);
            tnb b2 = unb.b();
            b2.c = new l94[]{wnd.b};
            b2.a = new vud((Object) k13Var, (byte) 2);
            b2.d = (char) 32704;
            Task e = sb4Var.e(1, b2.a());
            e.getClass();
            e.addOnSuccessListener(new hu2(new w13(cancellationSignal, b23Var, executor, s23Var, (byte) 0), (byte) 6)).addOnFailureListener(new ot((Object) cancellationSignal, (Object) b23Var, (Object) executor, (Object) s23Var, (byte) 9));
            return;
        }
        d23 d23Var2 = (d23) l13Var;
        g33 g33Var = new g33(context);
        g33Var.h = cancellationSignal;
        g33Var.f = s23Var;
        g33Var.g = executor;
        try {
            l19 d = g33Var.d(d23Var2);
            o33Var.getClass();
            if (o33.a(cancellationSignal)) {
                return;
            }
            sb4 sb4Var2 = new sb4(context, sb4.l, vnVar, new jnf((byte) 13));
            tnb b3 = unb.b();
            b3.a = new du8(sb4Var2, d);
            b3.d = (char) 5407;
            sb4Var2.e(0, b3.a()).addOnSuccessListener(new hu2(new x23(cancellationSignal, g33Var, b), (byte) 8)).addOnFailureListener(new x72((Object) g33Var, (Object) cancellationSignal, (byte) 14));
        } catch (JSONException e2) {
            Companion.getClass();
            if (o33.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = g33Var.g;
            if (executor2 != null) {
                executor2.execute(new c33(g33Var, e2, b));
            } else {
                xt5.e("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (o33.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = g33Var.g;
            if (executor3 != null) {
                executor3.execute(new d33(g33Var, th, b));
            } else {
                xt5.e("executor");
                throw null;
            }
        }
    }

    @Override // v23
    public void onGetCredential(Context context, sw4 sw4Var, CancellationSignal cancellationSignal, Executor executor, s23 s23Var) {
        vn vnVar;
        zn znVar = sb4.m;
        context.getClass();
        sw4Var.getClass();
        boolean z = sw4Var.b;
        List<u23> list = sw4Var.a;
        executor.getClass();
        s23Var.getClass();
        Companion.getClass();
        if (o33.a(cancellationSignal)) {
            return;
        }
        Iterator it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            vnVar = wn.g;
            if (!hasNext) {
                Companion.getClass();
                for (u23 u23Var : list) {
                }
                if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                    Companion.getClass();
                    for (u23 u23Var2 : list) {
                    }
                    new z23(context).g(sw4Var, cancellationSignal, executor, s23Var);
                    return;
                }
                ow4 ow4Var = new ow4(context);
                ow4Var.h = cancellationSignal;
                ow4Var.f = s23Var;
                ow4Var.g = executor;
                Companion.getClass();
                if (o33.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<u23> list2 = list;
                ArrayList arrayList = new ArrayList(em2.c(list2, 10));
                for (u23 u23Var3 : list2) {
                    arrayList.add(new t23(u23Var3.a, u23Var3.b, u23Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = ow4Var.e;
                context2.getClass();
                new sb4(context2, znVar, vnVar, x15.c).g(getCredentialRequest).addOnSuccessListener(new yu3(new w13(cancellationSignal, ow4Var, executor, s23Var, (byte) 1), (byte) 25)).addOnFailureListener(new xg(sw4Var, ow4Var, s23Var, executor, cancellationSignal));
                return;
            }
        } while (!(((u23) it.next()) instanceof uw4));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (o33.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, s23Var);
            return;
        }
        l33 l33Var = new l33(context);
        l33Var.h = cancellationSignal;
        l33Var.f = s23Var;
        l33Var.g = executor;
        Companion.getClass();
        if (o33.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (u23 u23Var4 : list) {
            if (u23Var4 instanceof uw4) {
                arrayList2.add(new t23(u23Var4.a, u23Var4.b, u23Var4.c, ((uw4) u23Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = l33Var.e;
        context3.getClass();
        new sb4(context3, znVar, vnVar, x15.c).g(getCredentialRequest2).addOnSuccessListener(new hu2(new x23(cancellationSignal, l33Var, (byte) 2), (byte) 9)).addOnFailureListener(new pu2(l33Var, cancellationSignal, executor, s23Var));
    }

    @Override // v23
    public /* bridge */ /* synthetic */ void onPrepareCredential(sw4 sw4Var, CancellationSignal cancellationSignal, Executor executor, s23 s23Var) {
        super.onPrepareCredential(sw4Var, cancellationSignal, executor, s23Var);
    }

    public void onSignalCredentialState(voa voaVar, Executor executor, s23 s23Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(z15 z15Var) {
        z15Var.getClass();
        this.googleApiAvailability = z15Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // v23
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // v23
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, sp8 sp8Var, CancellationSignal cancellationSignal, Executor executor, s23 s23Var) {
        super.onGetCredential(context, sp8Var, cancellationSignal, executor, s23Var);
    }
}
