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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements q43 {
    public static final k53 Companion = new k53();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private l55 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = l55.e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.c(context, i);
    }

    private static final mhc onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, n43 n43Var, Boolean bool) {
        Companion.getClass();
        if (!k53.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, n43Var);
        }
        return mhc.a;
    }

    private static final mhc onClearCredential$lambda$10$lambda$9(Executor executor, n43 n43Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new q33(n43Var, (byte) 2));
        return mhc.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, n43 n43Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        jg9 jg9Var = new jg9();
        jg9Var.a = new pk2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof ap) && ((ap) exc).getStatusCode() == 40201) {
            jg9Var.a = new pk2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (k53.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, n43Var, jg9Var);
    }

    private static final mhc onClearCredential$lambda$14$lambda$13(Executor executor, n43 n43Var, jg9 jg9Var) {
        executor.execute(new gx2((Object) n43Var, (Object) jg9Var, (byte) 21));
        return mhc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(n43 n43Var, jg9 jg9Var) {
        n43Var.D(jg9Var.a);
    }

    private static final mhc onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, n43 n43Var, rk2 rk2Var) {
        Companion.getClass();
        if (!k53.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, n43Var);
        }
        return mhc.a;
    }

    private static final mhc onClearCredential$lambda$17$lambda$16(Executor executor, n43 n43Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new q33(n43Var, (byte) 6));
        return mhc.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, qk2 qk2Var, CancellationSignal cancellationSignal, Executor executor, n43 n43Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(qk2Var, cancellationSignal, executor, n43Var);
    }

    private static final mhc onClearCredential$lambda$7(Executor executor, n43 n43Var) {
        executor.execute(new q33(n43Var, (byte) 7));
        return mhc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(n43 n43Var) {
        n43Var.D(new pk2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final mhc onCreateCredential$lambda$5(Executor executor, n43 n43Var) {
        executor.execute(new q33(n43Var, (byte) 3));
        return mhc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(n43 n43Var) {
        n43Var.D(new a33("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final mhc onGetCredential$lambda$1(Executor executor, n43 n43Var) {
        executor.execute(new q33(n43Var, (byte) 5));
        return mhc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(n43 n43Var) {
        n43Var.D(new xy4("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final mhc onGetCredential$lambda$3(Executor executor, n43 n43Var) {
        executor.execute(new q33(n43Var, (byte) 4));
        return mhc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(n43 n43Var) {
        n43Var.D(new xy4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(qk2 qk2Var, final CancellationSignal cancellationSignal, final Executor executor, final n43 n43Var) {
        fhd a = qye.a(this.context);
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = p55.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((p55) it.next()).b();
        }
        q55.a();
        esb b = fsb.b();
        b.c = new hb4[]{vrd.a};
        b.a = new q79(a, (byte) 27);
        b.b = false;
        b.d = (char) 1554;
        a.e(1, b.a()).addOnSuccessListener(new lv2(new dv4() { // from class: j53
            @Override // dv4
            public final Object invoke(Object obj) {
                mhc runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, n43Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 11)).addOnFailureListener(new lu((Object) this, (Object) cancellationSignal, (Object) executor, (Object) n43Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final mhc runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, n43 n43Var, Void r3) {
        Companion.getClass();
        if (!k53.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, n43Var);
        }
        return mhc.a;
    }

    private static final mhc runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, n43 n43Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new q33(n43Var, (byte) 8));
        return mhc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, n43 n43Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (k53.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, n43Var);
    }

    private static final mhc runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, n43 n43Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new gx2((Object) n43Var, (Object) exc, (byte) 20));
        return mhc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(n43 n43Var, Exception exc) {
        n43Var.D(new pk2(exc.getMessage()));
    }

    public final l55 getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    public final boolean isAvailableOnDevice(int i) {
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, i);
        boolean z = isGooglePlayServicesAvailable == 0;
        if (!z) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new av2(isGooglePlayServicesAvailable, null, null));
        }
        return z;
    }

    public void onClearCredential(qk2 qk2Var, CancellationSignal cancellationSignal, Executor executor, n43 n43Var) {
        throw null;
    }

    @Override // q43
    public void onCreateCredential(Context context, h33 h33Var, CancellationSignal cancellationSignal, Executor executor, n43 n43Var) {
        context.getClass();
        h33Var.getClass();
        executor.getClass();
        n43Var.getClass();
        k53 k53Var = Companion;
        k53Var.getClass();
        if (k53.a(cancellationSignal)) {
            return;
        }
        if (!(h33Var instanceof z33)) {
            odc.f("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 1;
        vo voVar = wo.g;
        if (isAvailableOnDevice) {
            x33 x33Var = new x33(context);
            z33 z33Var = (z33) h33Var;
            x33Var.h = cancellationSignal;
            x33Var.f = n43Var;
            x33Var.g = executor;
            k53Var.getClass();
            if (k53.a(cancellationSignal)) {
                return;
            }
            g33 g33Var = new g33("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", z33Var.a, z33Var.b, null, z33Var.d, null);
            zd4 zd4Var = new zd4(context, zd4.m, voVar, j55.c);
            esb b2 = fsb.b();
            b2.c = new hb4[]{hsd.b};
            b2.a = new uj9((Object) g33Var, (byte) 27);
            b2.d = (char) 32704;
            Task e = zd4Var.e(1, b2.a());
            e.getClass();
            e.addOnSuccessListener(new lv2(new s33(cancellationSignal, x33Var, executor, n43Var, (byte) 0), (byte) 7)).addOnFailureListener(new lu((Object) cancellationSignal, (Object) x33Var, (Object) executor, (Object) n43Var, (byte) 9));
            return;
        }
        z33 z33Var2 = (z33) h33Var;
        b53 b53Var = new b53(context);
        b53Var.h = cancellationSignal;
        b53Var.f = n43Var;
        b53Var.g = executor;
        try {
            w59 d = b53Var.d(z33Var2);
            k53Var.getClass();
            if (k53.a(cancellationSignal)) {
                return;
            }
            zd4 zd4Var2 = new zd4(context, zd4.l, voVar, new rrf((byte) 13));
            esb b3 = fsb.b();
            b3.a = new uj9((k55) zd4Var2, (Object) d, (byte) 23);
            b3.d = (char) 5407;
            zd4Var2.e(0, b3.a()).addOnSuccessListener(new lv2(new s43(cancellationSignal, b53Var, b), (byte) 9)).addOnFailureListener(new l92((Object) b53Var, (Object) cancellationSignal, (byte) 14));
        } catch (JSONException e2) {
            Companion.getClass();
            if (k53.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = b53Var.g;
            if (executor2 != null) {
                executor2.execute(new x43(b53Var, e2, b));
            } else {
                fx5.e("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (k53.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = b53Var.g;
            if (executor3 != null) {
                executor3.execute(new y43(b53Var, th, b));
            } else {
                fx5.e("executor");
                throw null;
            }
        }
    }

    @Override // q43
    public void onGetCredential(Context context, az4 az4Var, CancellationSignal cancellationSignal, Executor executor, n43 n43Var) {
        vo voVar;
        zo zoVar = zd4.m;
        context.getClass();
        az4Var.getClass();
        boolean z = az4Var.b;
        List<p43> list = az4Var.a;
        executor.getClass();
        n43Var.getClass();
        Companion.getClass();
        if (k53.a(cancellationSignal)) {
            return;
        }
        Iterator it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            voVar = wo.g;
            if (!hasNext) {
                Companion.getClass();
                for (p43 p43Var : list) {
                }
                if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                    Companion.getClass();
                    for (p43 p43Var2 : list) {
                    }
                    new u43(context).g(az4Var, cancellationSignal, executor, n43Var);
                    return;
                }
                wy4 wy4Var = new wy4(context);
                wy4Var.h = cancellationSignal;
                wy4Var.f = n43Var;
                wy4Var.g = executor;
                Companion.getClass();
                if (k53.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<p43> list2 = list;
                ArrayList arrayList = new ArrayList(un2.c(list2, 10));
                for (p43 p43Var3 : list2) {
                    arrayList.add(new o43(p43Var3.a, p43Var3.b, p43Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = wy4Var.e;
                context2.getClass();
                new zd4(context2, zoVar, voVar, j55.c).g(getCredentialRequest).addOnSuccessListener(new lw3(new s33(cancellationSignal, wy4Var, executor, n43Var, (byte) 1), (byte) 27)).addOnFailureListener(new qh(az4Var, wy4Var, n43Var, executor, cancellationSignal));
                return;
            }
        } while (!(((p43) it.next()) instanceof cz4));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (k53.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, n43Var);
            return;
        }
        h53 h53Var = new h53(context);
        h53Var.h = cancellationSignal;
        h53Var.f = n43Var;
        h53Var.g = executor;
        Companion.getClass();
        if (k53.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (p43 p43Var4 : list) {
            if (p43Var4 instanceof cz4) {
                arrayList2.add(new o43(p43Var4.a, p43Var4.b, p43Var4.c, ((cz4) p43Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = h53Var.e;
        context3.getClass();
        new zd4(context3, zoVar, voVar, j55.c).g(getCredentialRequest2).addOnSuccessListener(new lv2(new s43(cancellationSignal, h53Var, (byte) 2), (byte) 10)).addOnFailureListener(new jw2(h53Var, cancellationSignal, executor, n43Var));
    }

    @Override // q43
    public /* bridge */ /* synthetic */ void onPrepareCredential(az4 az4Var, CancellationSignal cancellationSignal, Executor executor, n43 n43Var) {
        super.onPrepareCredential(az4Var, cancellationSignal, executor, n43Var);
    }

    public void onSignalCredentialState(bta btaVar, Executor executor, n43 n43Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(l55 l55Var) {
        l55Var.getClass();
        this.googleApiAvailability = l55Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // q43
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // q43
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, yt8 yt8Var, CancellationSignal cancellationSignal, Executor executor, n43 n43Var) {
        super.onGetCredential(context, yt8Var, cancellationSignal, executor, n43Var);
    }
}
