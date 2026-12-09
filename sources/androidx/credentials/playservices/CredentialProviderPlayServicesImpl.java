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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements s43 {
    public static final m53 Companion = new m53();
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

    private static final whc onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, p43 p43Var, Boolean bool) {
        Companion.getClass();
        if (!m53.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, p43Var);
        }
        return whc.a;
    }

    private static final whc onClearCredential$lambda$10$lambda$9(Executor executor, p43 p43Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new s33(p43Var, (byte) 2));
        return whc.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, p43 p43Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        sg9 sg9Var = new sg9();
        sg9Var.a = new pk2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof ap) && ((ap) exc).getStatusCode() == 40201) {
            sg9Var.a = new pk2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (m53.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, p43Var, sg9Var);
    }

    private static final whc onClearCredential$lambda$14$lambda$13(Executor executor, p43 p43Var, sg9 sg9Var) {
        executor.execute(new ix2((Object) p43Var, (Object) sg9Var, (byte) 21));
        return whc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(p43 p43Var, sg9 sg9Var) {
        p43Var.F(sg9Var.a);
    }

    private static final whc onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, p43 p43Var, rk2 rk2Var) {
        Companion.getClass();
        if (!m53.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, p43Var);
        }
        return whc.a;
    }

    private static final whc onClearCredential$lambda$17$lambda$16(Executor executor, p43 p43Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new s33(p43Var, (byte) 6));
        return whc.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, qk2 qk2Var, CancellationSignal cancellationSignal, Executor executor, p43 p43Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(qk2Var, cancellationSignal, executor, p43Var);
    }

    private static final whc onClearCredential$lambda$7(Executor executor, p43 p43Var) {
        executor.execute(new s33(p43Var, (byte) 7));
        return whc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(p43 p43Var) {
        p43Var.F(new pk2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final whc onCreateCredential$lambda$5(Executor executor, p43 p43Var) {
        executor.execute(new s33(p43Var, (byte) 3));
        return whc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(p43 p43Var) {
        p43Var.F(new c33("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final whc onGetCredential$lambda$1(Executor executor, p43 p43Var) {
        executor.execute(new s33(p43Var, (byte) 5));
        return whc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(p43 p43Var) {
        p43Var.F(new zy4("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final whc onGetCredential$lambda$3(Executor executor, p43 p43Var) {
        executor.execute(new s33(p43Var, (byte) 4));
        return whc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(p43 p43Var) {
        p43Var.F(new zy4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(qk2 qk2Var, final CancellationSignal cancellationSignal, final Executor executor, final p43 p43Var) {
        nhd a = zye.a(this.context);
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = p55.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((p55) it.next()).b();
        }
        q55.a();
        isb b = jsb.b();
        b.c = new ib4[]{bsd.a};
        b.a = new sm9((Object) a, (byte) 23);
        b.b = false;
        b.d = (char) 1554;
        a.e(1, b.a()).addOnSuccessListener(new nv2(new fv4() { // from class: l53
            @Override // fv4
            public final Object invoke(Object obj) {
                whc runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, p43Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 11)).addOnFailureListener(new lu((Object) this, (Object) cancellationSignal, (Object) executor, (Object) p43Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final whc runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, p43 p43Var, Void r3) {
        Companion.getClass();
        if (!m53.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, p43Var);
        }
        return whc.a;
    }

    private static final whc runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, p43 p43Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new s33(p43Var, (byte) 8));
        return whc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, p43 p43Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (m53.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, p43Var);
    }

    private static final whc runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, p43 p43Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new ix2((Object) p43Var, (Object) exc, (byte) 20));
        return whc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(p43 p43Var, Exception exc) {
        p43Var.F(new pk2(exc.getMessage()));
    }

    public final l55 getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    public final boolean isAvailableOnDevice(int i) {
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, i);
        boolean z = isGooglePlayServicesAvailable == 0;
        if (!z) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new bv2(isGooglePlayServicesAvailable, null, null));
        }
        return z;
    }

    public void onClearCredential(qk2 qk2Var, CancellationSignal cancellationSignal, Executor executor, p43 p43Var) {
        throw null;
    }

    @Override // s43
    public void onCreateCredential(Context context, j33 j33Var, CancellationSignal cancellationSignal, Executor executor, p43 p43Var) {
        context.getClass();
        j33Var.getClass();
        executor.getClass();
        p43Var.getClass();
        m53 m53Var = Companion;
        m53Var.getClass();
        if (m53.a(cancellationSignal)) {
            return;
        }
        if (!(j33Var instanceof b43)) {
            ffc.f("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 1;
        vo voVar = wo.g;
        if (isAvailableOnDevice) {
            z33 z33Var = new z33(context);
            b43 b43Var = (b43) j33Var;
            z33Var.h = cancellationSignal;
            z33Var.f = p43Var;
            z33Var.g = executor;
            m53Var.getClass();
            if (m53.a(cancellationSignal)) {
                return;
            }
            i33 i33Var = new i33("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", b43Var.a, b43Var.b, null, b43Var.d, null);
            ae4 ae4Var = new ae4(context, ae4.m, voVar, j55.c);
            isb b2 = jsb.b();
            b2.c = new ib4[]{nsd.b};
            b2.a = new dk9((Object) i33Var, (byte) 28);
            b2.d = (char) 32704;
            Task e = ae4Var.e(1, b2.a());
            e.getClass();
            e.addOnSuccessListener(new nv2(new u33(cancellationSignal, z33Var, executor, p43Var, (byte) 0), (byte) 7)).addOnFailureListener(new lu((Object) cancellationSignal, (Object) z33Var, (Object) executor, (Object) p43Var, (byte) 9));
            return;
        }
        b43 b43Var2 = (b43) j33Var;
        d53 d53Var = new d53(context);
        d53Var.h = cancellationSignal;
        d53Var.f = p43Var;
        d53Var.g = executor;
        try {
            g69 d = d53Var.d(b43Var2);
            m53Var.getClass();
            if (m53.a(cancellationSignal)) {
                return;
            }
            ae4 ae4Var2 = new ae4(context, ae4.l, voVar, new zrf((byte) 13));
            isb b3 = jsb.b();
            b3.a = new dk9((k55) ae4Var2, (Object) d, (byte) 23);
            b3.d = (char) 5407;
            ae4Var2.e(0, b3.a()).addOnSuccessListener(new nv2(new u43(cancellationSignal, d53Var, b), (byte) 9)).addOnFailureListener(new n92((Object) d53Var, (Object) cancellationSignal, (byte) 14));
        } catch (JSONException e2) {
            Companion.getClass();
            if (m53.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = d53Var.g;
            if (executor2 != null) {
                executor2.execute(new z43(d53Var, e2, b));
            } else {
                hx5.e("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (m53.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = d53Var.g;
            if (executor3 != null) {
                executor3.execute(new a53(d53Var, th, b));
            } else {
                hx5.e("executor");
                throw null;
            }
        }
    }

    @Override // s43
    public void onGetCredential(Context context, cz4 cz4Var, CancellationSignal cancellationSignal, Executor executor, p43 p43Var) {
        vo voVar;
        zo zoVar = ae4.m;
        context.getClass();
        cz4Var.getClass();
        boolean z = cz4Var.b;
        List<r43> list = cz4Var.a;
        executor.getClass();
        p43Var.getClass();
        Companion.getClass();
        if (m53.a(cancellationSignal)) {
            return;
        }
        Iterator it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            voVar = wo.g;
            if (!hasNext) {
                Companion.getClass();
                for (r43 r43Var : list) {
                }
                if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                    Companion.getClass();
                    for (r43 r43Var2 : list) {
                    }
                    new w43(context).g(cz4Var, cancellationSignal, executor, p43Var);
                    return;
                }
                yy4 yy4Var = new yy4(context);
                yy4Var.h = cancellationSignal;
                yy4Var.f = p43Var;
                yy4Var.g = executor;
                Companion.getClass();
                if (m53.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<r43> list2 = list;
                ArrayList arrayList = new ArrayList(un2.c(list2, 10));
                for (r43 r43Var3 : list2) {
                    arrayList.add(new q43(r43Var3.a, r43Var3.b, r43Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = yy4Var.e;
                context2.getClass();
                new ae4(context2, zoVar, voVar, j55.c).g(getCredentialRequest).addOnSuccessListener(new nw3(new u33(cancellationSignal, yy4Var, executor, p43Var, (byte) 1), (byte) 27)).addOnFailureListener(new rh(cz4Var, yy4Var, p43Var, executor, cancellationSignal));
                return;
            }
        } while (!(((r43) it.next()) instanceof ez4));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (m53.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, p43Var);
            return;
        }
        j53 j53Var = new j53(context);
        j53Var.h = cancellationSignal;
        j53Var.f = p43Var;
        j53Var.g = executor;
        Companion.getClass();
        if (m53.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (r43 r43Var4 : list) {
            if (r43Var4 instanceof ez4) {
                arrayList2.add(new q43(r43Var4.a, r43Var4.b, r43Var4.c, ((ez4) r43Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = j53Var.e;
        context3.getClass();
        new ae4(context3, zoVar, voVar, j55.c).g(getCredentialRequest2).addOnSuccessListener(new nv2(new u43(cancellationSignal, j53Var, (byte) 2), (byte) 10)).addOnFailureListener(new lw2(j53Var, cancellationSignal, executor, p43Var));
    }

    @Override // s43
    public /* bridge */ /* synthetic */ void onPrepareCredential(cz4 cz4Var, CancellationSignal cancellationSignal, Executor executor, p43 p43Var) {
        super.onPrepareCredential(cz4Var, cancellationSignal, executor, p43Var);
    }

    public void onSignalCredentialState(ita itaVar, Executor executor, p43 p43Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(l55 l55Var) {
        l55Var.getClass();
        this.googleApiAvailability = l55Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // s43
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // s43
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, iu8 iu8Var, CancellationSignal cancellationSignal, Executor executor, p43 p43Var) {
        super.onGetCredential(context, iu8Var, cancellationSignal, executor, p43Var);
    }
}
