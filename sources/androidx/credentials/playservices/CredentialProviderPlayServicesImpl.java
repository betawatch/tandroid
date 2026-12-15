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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements e53 {
    public static final y53 Companion = new y53();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private g65 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = g65.e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.c(context, i);
    }

    private static final qjc onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, a53 a53Var, Boolean bool) {
        Companion.getClass();
        if (!y53.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, a53Var);
        }
        return qjc.a;
    }

    private static final qjc onClearCredential$lambda$10$lambda$9(Executor executor, a53 a53Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new d43(a53Var, (byte) 2));
        return qjc.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, a53 a53Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        rh9 rh9Var = new rh9();
        rh9Var.a = new bl2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof bp) && ((bp) exc).getStatusCode() == 40201) {
            rh9Var.a = new bl2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (y53.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, a53Var, rh9Var);
    }

    private static final qjc onClearCredential$lambda$14$lambda$13(Executor executor, a53 a53Var, rh9 rh9Var) {
        executor.execute(new ty2((Object) a53Var, (Object) rh9Var, (byte) 19));
        return qjc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(a53 a53Var, rh9 rh9Var) {
        a53Var.M(rh9Var.a);
    }

    private static final qjc onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, a53 a53Var, dl2 dl2Var) {
        Companion.getClass();
        if (!y53.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, a53Var);
        }
        return qjc.a;
    }

    private static final qjc onClearCredential$lambda$17$lambda$16(Executor executor, a53 a53Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new d43(a53Var, (byte) 6));
        return qjc.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, cl2 cl2Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(cl2Var, cancellationSignal, executor, a53Var);
    }

    private static final qjc onClearCredential$lambda$7(Executor executor, a53 a53Var) {
        executor.execute(new d43(a53Var, (byte) 7));
        return qjc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(a53 a53Var) {
        a53Var.M(new bl2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final qjc onCreateCredential$lambda$5(Executor executor, a53 a53Var) {
        executor.execute(new d43(a53Var, (byte) 3));
        return qjc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(a53 a53Var) {
        a53Var.M(new n33("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final qjc onGetCredential$lambda$1(Executor executor, a53 a53Var) {
        executor.execute(new d43(a53Var, (byte) 5));
        return qjc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(a53 a53Var) {
        a53Var.M(new qz4("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final qjc onGetCredential$lambda$3(Executor executor, a53 a53Var) {
        executor.execute(new d43(a53Var, (byte) 4));
        return qjc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(a53 a53Var) {
        a53Var.M(new qz4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(cl2 cl2Var, final CancellationSignal cancellationSignal, final Executor executor, final a53 a53Var) {
        mjd a = a1f.a(this.context);
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = k65.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((k65) it.next()).e();
        }
        l65.a();
        dub b = eub.b();
        b.c = new yb4[]{aud.a};
        b.a = new c09(a, (byte) 26);
        b.b = false;
        b.d = (char) 1554;
        a.e(1, b.a()).addOnSuccessListener(new ow2(new vv4() { // from class: x53
            @Override // vv4
            public final Object invoke(Object obj) {
                qjc runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, a53Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 10)).addOnFailureListener(new mu((Object) this, (Object) cancellationSignal, (Object) executor, (Object) a53Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qjc runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, a53 a53Var, Void r3) {
        Companion.getClass();
        if (!y53.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, a53Var);
        }
        return qjc.a;
    }

    private static final qjc runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, a53 a53Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new d43(a53Var, (byte) 8));
        return qjc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, a53 a53Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (y53.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, a53Var);
    }

    private static final qjc runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, a53 a53Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new ty2((Object) a53Var, (Object) exc, (byte) 18));
        return qjc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(a53 a53Var, Exception exc) {
        a53Var.M(new bl2(exc.getMessage()));
    }

    public final g65 getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    public final boolean isAvailableOnDevice(int i) {
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, i);
        boolean z = isGooglePlayServicesAvailable == 0;
        if (!z) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new mv2(isGooglePlayServicesAvailable, null, null));
        }
        return z;
    }

    public void onClearCredential(cl2 cl2Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var) {
        throw null;
    }

    @Override // e53
    public void onCreateCredential(Context context, u33 u33Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var) {
        context.getClass();
        u33Var.getClass();
        executor.getClass();
        a53Var.getClass();
        y53 y53Var = Companion;
        y53Var.getClass();
        if (y53.a(cancellationSignal)) {
            return;
        }
        if (!(u33Var instanceof m43)) {
            rfc.g("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 1;
        wo woVar = xo.g;
        if (isAvailableOnDevice) {
            k43 k43Var = new k43(context);
            m43 m43Var = (m43) u33Var;
            k43Var.h = cancellationSignal;
            k43Var.f = a53Var;
            k43Var.g = executor;
            y53Var.getClass();
            if (y53.a(cancellationSignal)) {
                return;
            }
            t33 t33Var = new t33("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", m43Var.a, m43Var.b, null, m43Var.d, null);
            qe4 qe4Var = new qe4(context, qe4.m, woVar, e65.c);
            dub b2 = eub.b();
            b2.c = new yb4[]{mud.b};
            b2.a = new zid(t33Var, (byte) 7);
            b2.d = (char) 32704;
            Task e = qe4Var.e(1, b2.a());
            e.getClass();
            e.addOnSuccessListener(new ow2(new f43(cancellationSignal, k43Var, executor, a53Var, (byte) 0), (byte) 6)).addOnFailureListener(new mu((Object) cancellationSignal, (Object) k43Var, (Object) executor, (Object) a53Var, (byte) 9));
            return;
        }
        m43 m43Var2 = (m43) u33Var;
        p53 p53Var = new p53(context);
        p53Var.h = cancellationSignal;
        p53Var.f = a53Var;
        p53Var.g = executor;
        try {
            d79 d = p53Var.d(m43Var2);
            y53Var.getClass();
            if (y53.a(cancellationSignal)) {
                return;
            }
            qe4 qe4Var2 = new qe4(context, qe4.l, woVar, new ytf((byte) 13));
            dub b3 = eub.b();
            b3.a = new zid(qe4Var2, d, (byte) 2);
            b3.d = (char) 5407;
            qe4Var2.e(0, b3.a()).addOnSuccessListener(new ow2(new g53(cancellationSignal, p53Var, b), (byte) 8)).addOnFailureListener(new l92((Object) p53Var, (Object) cancellationSignal, (byte) 14));
        } catch (JSONException e2) {
            Companion.getClass();
            if (y53.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = p53Var.g;
            if (executor2 != null) {
                executor2.execute(new l53(p53Var, e2, b));
            } else {
                gy5.e("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (y53.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = p53Var.g;
            if (executor3 != null) {
                executor3.execute(new m53(p53Var, th, b));
            } else {
                gy5.e("executor");
                throw null;
            }
        }
    }

    @Override // e53
    public void onGetCredential(Context context, tz4 tz4Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var) {
        wo woVar;
        ap apVar = qe4.m;
        context.getClass();
        tz4Var.getClass();
        boolean z = tz4Var.b;
        List<d53> list = tz4Var.a;
        executor.getClass();
        a53Var.getClass();
        Companion.getClass();
        if (y53.a(cancellationSignal)) {
            return;
        }
        Iterator it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            woVar = xo.g;
            if (!hasNext) {
                Companion.getClass();
                for (d53 d53Var : list) {
                }
                if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                    Companion.getClass();
                    for (d53 d53Var2 : list) {
                    }
                    new i53(context).g(tz4Var, cancellationSignal, executor, a53Var);
                    return;
                }
                pz4 pz4Var = new pz4(context);
                pz4Var.h = cancellationSignal;
                pz4Var.f = a53Var;
                pz4Var.g = executor;
                Companion.getClass();
                if (y53.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<d53> list2 = list;
                ArrayList arrayList = new ArrayList(go2.c(list2, 10));
                for (d53 d53Var3 : list2) {
                    arrayList.add(new c53(d53Var3.a, d53Var3.b, d53Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = pz4Var.e;
                context2.getClass();
                new qe4(context2, apVar, woVar, e65.c).g(getCredentialRequest).addOnSuccessListener(new hx3(new f43(cancellationSignal, pz4Var, executor, a53Var, (byte) 1), (byte) 26)).addOnFailureListener(new rh(tz4Var, pz4Var, a53Var, executor, cancellationSignal));
                return;
            }
        } while (!(((d53) it.next()) instanceof vz4));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (y53.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, a53Var);
            return;
        }
        v53 v53Var = new v53(context);
        v53Var.h = cancellationSignal;
        v53Var.f = a53Var;
        v53Var.g = executor;
        Companion.getClass();
        if (y53.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (d53 d53Var4 : list) {
            if (d53Var4 instanceof vz4) {
                arrayList2.add(new c53(d53Var4.a, d53Var4.b, d53Var4.c, ((vz4) d53Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = v53Var.e;
        context3.getClass();
        new qe4(context3, apVar, woVar, e65.c).g(getCredentialRequest2).addOnSuccessListener(new ow2(new g53(cancellationSignal, v53Var, (byte) 2), (byte) 9)).addOnFailureListener(new ww2(v53Var, cancellationSignal, executor, a53Var));
    }

    @Override // e53
    public /* bridge */ /* synthetic */ void onPrepareCredential(tz4 tz4Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var) {
        super.onPrepareCredential(tz4Var, cancellationSignal, executor, a53Var);
    }

    public void onSignalCredentialState(qua quaVar, Executor executor, a53 a53Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(g65 g65Var) {
        g65Var.getClass();
        this.googleApiAvailability = g65Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // e53
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // e53
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, ev8 ev8Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var) {
        super.onGetCredential(context, ev8Var, cancellationSignal, executor, a53Var);
    }
}
