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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements j43 {
    public static final d53 Companion = new d53();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private t35 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = t35.e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.c(context, i);
    }

    private static final gfc onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, f43 f43Var, Boolean bool) {
        Companion.getClass();
        if (!d53.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, f43Var);
        }
        return gfc.a;
    }

    private static final gfc onClearCredential$lambda$10$lambda$9(Executor executor, f43 f43Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new i33(f43Var, (byte) 2));
        return gfc.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, f43 f43Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        zd9 zd9Var = new zd9();
        zd9Var.a = new hk2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof oo) && ((oo) exc).getStatusCode() == 40201) {
            zd9Var.a = new hk2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (d53.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, f43Var, zd9Var);
    }

    private static final gfc onClearCredential$lambda$14$lambda$13(Executor executor, f43 f43Var, zd9 zd9Var) {
        executor.execute(new zw2((Object) f43Var, (Object) zd9Var, (byte) 20));
        return gfc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(f43 f43Var, zd9 zd9Var) {
        f43Var.a(zd9Var.a);
    }

    private static final gfc onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, f43 f43Var, jk2 jk2Var) {
        Companion.getClass();
        if (!d53.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, f43Var);
        }
        return gfc.a;
    }

    private static final gfc onClearCredential$lambda$17$lambda$16(Executor executor, f43 f43Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new i33(f43Var, (byte) 6));
        return gfc.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, ik2 ik2Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(ik2Var, cancellationSignal, executor, f43Var);
    }

    private static final gfc onClearCredential$lambda$7(Executor executor, f43 f43Var) {
        executor.execute(new i33(f43Var, (byte) 7));
        return gfc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(f43 f43Var) {
        f43Var.a(new hk2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final gfc onCreateCredential$lambda$5(Executor executor, f43 f43Var) {
        executor.execute(new i33(f43Var, (byte) 3));
        return gfc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(f43 f43Var) {
        f43Var.a(new s23("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final gfc onGetCredential$lambda$1(Executor executor, f43 f43Var) {
        executor.execute(new i33(f43Var, (byte) 5));
        return gfc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(f43 f43Var) {
        f43Var.a(new hy4("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final gfc onGetCredential$lambda$3(Executor executor, f43 f43Var) {
        executor.execute(new i33(f43Var, (byte) 4));
        return gfc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(f43 f43Var) {
        f43Var.a(new hy4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(ik2 ik2Var, final CancellationSignal cancellationSignal, final Executor executor, final f43 f43Var) {
        zed a = jwe.a(this.context);
        byte b = 0;
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = x35.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((x35) it.next()).b();
        }
        y35.a();
        tpb b2 = upb.b();
        b2.c = new bb4[]{opd.a};
        b2.a = new wed(a, b);
        b2.b = false;
        b2.d = (char) 1554;
        a.e(1, b2.a()).addOnSuccessListener(new ev2(new nu4() { // from class: c53
            @Override // nu4
            public final Object invoke(Object obj) {
                gfc runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, f43Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 11)).addOnFailureListener(new bu((Object) this, (Object) cancellationSignal, (Object) executor, (Object) f43Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gfc runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, f43 f43Var, Void r3) {
        Companion.getClass();
        if (!d53.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, f43Var);
        }
        return gfc.a;
    }

    private static final gfc runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, f43 f43Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new i33(f43Var, (byte) 8));
        return gfc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, f43 f43Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (d53.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, f43Var);
    }

    private static final gfc runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, f43 f43Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new zw2((Object) f43Var, (Object) exc, (byte) 19));
        return gfc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(f43 f43Var, Exception exc) {
        f43Var.a(new hk2(exc.getMessage()));
    }

    public final t35 getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    public final boolean isAvailableOnDevice(int i) {
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, i);
        boolean z = isGooglePlayServicesAvailable == 0;
        if (!z) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new su2(isGooglePlayServicesAvailable, null, null));
        }
        return z;
    }

    public void onClearCredential(ik2 ik2Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var) {
        throw null;
    }

    @Override // j43
    public void onCreateCredential(Context context, z23 z23Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var) {
        context.getClass();
        z23Var.getClass();
        executor.getClass();
        f43Var.getClass();
        d53 d53Var = Companion;
        d53Var.getClass();
        if (d53.a(cancellationSignal)) {
            return;
        }
        if (!(z23Var instanceof r33)) {
            rkc.e("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 1;
        jo joVar = ko.g;
        if (isAvailableOnDevice) {
            p33 p33Var = new p33(context);
            r33 r33Var = (r33) z23Var;
            p33Var.h = cancellationSignal;
            p33Var.f = f43Var;
            p33Var.g = executor;
            d53Var.getClass();
            if (d53.a(cancellationSignal)) {
                return;
            }
            y23 y23Var = new y23("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", r33Var.a, r33Var.b, null, r33Var.d, null);
            jd4 jd4Var = new jd4(context, jd4.m, joVar, r35.c);
            tpb b2 = upb.b();
            b2.c = new bb4[]{aqd.b};
            b2.a = new yc9((Object) y23Var, (byte) 27);
            b2.d = (char) 32704;
            Task e = jd4Var.e(1, b2.a());
            e.getClass();
            e.addOnSuccessListener(new ev2(new k33(cancellationSignal, p33Var, executor, f43Var, (byte) 0), (byte) 7)).addOnFailureListener(new bu((Object) cancellationSignal, (Object) p33Var, (Object) executor, (Object) f43Var, (byte) 9));
            return;
        }
        r33 r33Var2 = (r33) z23Var;
        u43 u43Var = new u43(context);
        u43Var.h = cancellationSignal;
        u43Var.f = f43Var;
        u43Var.g = executor;
        try {
            g39 d = u43Var.d(r33Var2);
            d53Var.getClass();
            if (d53.a(cancellationSignal)) {
                return;
            }
            jd4 jd4Var2 = new jd4(context, jd4.l, joVar, new lpf((byte) 13));
            tpb b3 = upb.b();
            b3.a = new yc9((s35) jd4Var2, (Object) d, (byte) 23);
            b3.d = (char) 5407;
            jd4Var2.e(0, b3.a()).addOnSuccessListener(new ev2(new l43(cancellationSignal, u43Var, b), (byte) 9)).addOnFailureListener(new f92((Object) u43Var, (Object) cancellationSignal, (byte) 14));
        } catch (JSONException e2) {
            Companion.getClass();
            if (d53.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = u43Var.g;
            if (executor2 != null) {
                executor2.execute(new q43(u43Var, e2, b));
            } else {
                qv5.e("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (d53.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = u43Var.g;
            if (executor3 != null) {
                executor3.execute(new r43(u43Var, th, b));
            } else {
                qv5.e("executor");
                throw null;
            }
        }
    }

    @Override // j43
    public void onGetCredential(Context context, ky4 ky4Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var) {
        jo joVar;
        no noVar = jd4.m;
        context.getClass();
        ky4Var.getClass();
        boolean z = ky4Var.b;
        List<i43> list = ky4Var.a;
        executor.getClass();
        f43Var.getClass();
        Companion.getClass();
        if (d53.a(cancellationSignal)) {
            return;
        }
        Iterator it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            joVar = ko.g;
            if (!hasNext) {
                Companion.getClass();
                for (i43 i43Var : list) {
                }
                if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                    Companion.getClass();
                    for (i43 i43Var2 : list) {
                    }
                    new n43(context).g(ky4Var, cancellationSignal, executor, f43Var);
                    return;
                }
                gy4 gy4Var = new gy4(context);
                gy4Var.h = cancellationSignal;
                gy4Var.f = f43Var;
                gy4Var.g = executor;
                Companion.getClass();
                if (d53.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<i43> list2 = list;
                ArrayList arrayList = new ArrayList(mn2.c(list2, 10));
                for (i43 i43Var3 : list2) {
                    arrayList.add(new h43(i43Var3.a, i43Var3.b, i43Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = gy4Var.e;
                context2.getClass();
                new jd4(context2, noVar, joVar, r35.c).g(getCredentialRequest).addOnSuccessListener(new jw3(new k33(cancellationSignal, gy4Var, executor, f43Var, (byte) 1), (byte) 26)).addOnFailureListener(new fh(ky4Var, gy4Var, f43Var, executor, cancellationSignal));
                return;
            }
        } while (!(((i43) it.next()) instanceof my4));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (d53.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, f43Var);
            return;
        }
        a53 a53Var = new a53(context);
        a53Var.h = cancellationSignal;
        a53Var.f = f43Var;
        a53Var.g = executor;
        Companion.getClass();
        if (d53.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (i43 i43Var4 : list) {
            if (i43Var4 instanceof my4) {
                arrayList2.add(new h43(i43Var4.a, i43Var4.b, i43Var4.c, ((my4) i43Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = a53Var.e;
        context3.getClass();
        new jd4(context3, noVar, joVar, r35.c).g(getCredentialRequest2).addOnSuccessListener(new ev2(new l43(cancellationSignal, a53Var, (byte) 2), (byte) 10)).addOnFailureListener(new cw2(a53Var, cancellationSignal, executor, f43Var));
    }

    @Override // j43
    public /* bridge */ /* synthetic */ void onPrepareCredential(ky4 ky4Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var) {
        super.onPrepareCredential(ky4Var, cancellationSignal, executor, f43Var);
    }

    public void onSignalCredentialState(tqa tqaVar, Executor executor, f43 f43Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(t35 t35Var) {
        t35Var.getClass();
        this.googleApiAvailability = t35Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // j43
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // j43
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, mr8 mr8Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var) {
        super.onGetCredential(context, mr8Var, cancellationSignal, executor, f43Var);
    }
}
