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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements j43 {
    public static final c53 Companion = new c53();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private b45 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = b45.e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.c(context, i);
    }

    private static final vgc onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, f43 f43Var, Boolean bool) {
        Companion.getClass();
        if (!c53.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, f43Var);
        }
        return vgc.a;
    }

    private static final vgc onClearCredential$lambda$10$lambda$9(Executor executor, f43 f43Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new h33(f43Var, (byte) 2));
        return vgc.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, f43 f43Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        ef9 ef9Var = new ef9();
        ef9Var.a = new gk2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof oo) && ((oo) exc).getStatusCode() == 40201) {
            ef9Var.a = new gk2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (c53.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, f43Var, ef9Var);
    }

    private static final vgc onClearCredential$lambda$14$lambda$13(Executor executor, f43 f43Var, ef9 ef9Var) {
        executor.execute(new yw2((Object) f43Var, (Object) ef9Var, (byte) 20));
        return vgc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(f43 f43Var, ef9 ef9Var) {
        f43Var.a(ef9Var.a);
    }

    private static final vgc onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, f43 f43Var, ik2 ik2Var) {
        Companion.getClass();
        if (!c53.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, f43Var);
        }
        return vgc.a;
    }

    private static final vgc onClearCredential$lambda$17$lambda$16(Executor executor, f43 f43Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new h33(f43Var, (byte) 6));
        return vgc.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, hk2 hk2Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(hk2Var, cancellationSignal, executor, f43Var);
    }

    private static final vgc onClearCredential$lambda$7(Executor executor, f43 f43Var) {
        executor.execute(new h33(f43Var, (byte) 7));
        return vgc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(f43 f43Var) {
        f43Var.a(new gk2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final vgc onCreateCredential$lambda$5(Executor executor, f43 f43Var) {
        executor.execute(new h33(f43Var, (byte) 3));
        return vgc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(f43 f43Var) {
        f43Var.a(new r23("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final vgc onGetCredential$lambda$1(Executor executor, f43 f43Var) {
        executor.execute(new h33(f43Var, (byte) 5));
        return vgc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(f43 f43Var) {
        f43Var.a(new py4("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final vgc onGetCredential$lambda$3(Executor executor, f43 f43Var) {
        executor.execute(new h33(f43Var, (byte) 4));
        return vgc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(f43 f43Var) {
        f43Var.a(new py4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(hk2 hk2Var, final CancellationSignal cancellationSignal, final Executor executor, final f43 f43Var) {
        ogd a = aye.a(this.context);
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = f45.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((f45) it.next()).b();
        }
        g45.a();
        grb b = hrb.b();
        b.c = new ab4[]{erd.a};
        b.a = new egd((Object) a, (byte) 1);
        b.b = false;
        b.d = (char) 1554;
        a.e(1, b.a()).addOnSuccessListener(new dv2(new vu4() { // from class: b53
            @Override // vu4
            public final Object invoke(Object obj) {
                vgc runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, f43Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 11)).addOnFailureListener(new bu((Object) this, (Object) cancellationSignal, (Object) executor, (Object) f43Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final vgc runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, f43 f43Var, Void r3) {
        Companion.getClass();
        if (!c53.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, f43Var);
        }
        return vgc.a;
    }

    private static final vgc runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, f43 f43Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new h33(f43Var, (byte) 8));
        return vgc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, f43 f43Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (c53.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, f43Var);
    }

    private static final vgc runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, f43 f43Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new yw2((Object) f43Var, (Object) exc, (byte) 19));
        return vgc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(f43 f43Var, Exception exc) {
        f43Var.a(new gk2(exc.getMessage()));
    }

    public final b45 getGoogleApiAvailability() {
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

    public void onClearCredential(hk2 hk2Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var) {
        throw null;
    }

    @Override // j43
    public void onCreateCredential(Context context, y23 y23Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var) {
        context.getClass();
        y23Var.getClass();
        executor.getClass();
        f43Var.getClass();
        c53 c53Var = Companion;
        c53Var.getClass();
        if (c53.a(cancellationSignal)) {
            return;
        }
        if (!(y23Var instanceof q33)) {
            ucc.f("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 1;
        jo joVar = ko.g;
        if (isAvailableOnDevice) {
            o33 o33Var = new o33(context);
            q33 q33Var = (q33) y23Var;
            o33Var.h = cancellationSignal;
            o33Var.f = f43Var;
            o33Var.g = executor;
            c53Var.getClass();
            if (c53.a(cancellationSignal)) {
                return;
            }
            x23 x23Var = new x23("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", q33Var.a, q33Var.b, null, q33Var.d, null);
            sd4 sd4Var = new sd4(context, sd4.m, joVar, z35.c);
            grb b2 = hrb.b();
            b2.c = new ab4[]{qrd.b};
            b2.a = new mc9((Object) x23Var, (byte) 29);
            b2.d = (char) 32704;
            Task e = sd4Var.e(1, b2.a());
            e.getClass();
            e.addOnSuccessListener(new dv2(new j33(cancellationSignal, o33Var, executor, f43Var, (byte) 0), (byte) 7)).addOnFailureListener(new bu((Object) cancellationSignal, (Object) o33Var, (Object) executor, (Object) f43Var, (byte) 9));
            return;
        }
        q33 q33Var2 = (q33) y23Var;
        u43 u43Var = new u43(context);
        u43Var.h = cancellationSignal;
        u43Var.f = f43Var;
        u43Var.g = executor;
        try {
            o49 d = u43Var.d(q33Var2);
            c53Var.getClass();
            if (c53.a(cancellationSignal)) {
                return;
            }
            sd4 sd4Var2 = new sd4(context, sd4.l, joVar, new arf((byte) 13));
            grb b3 = hrb.b();
            b3.a = new mc9(sd4Var2, d);
            b3.d = (char) 5407;
            sd4Var2.e(0, b3.a()).addOnSuccessListener(new dv2(new l43(cancellationSignal, u43Var, b), (byte) 9)).addOnFailureListener(new e92((Object) u43Var, (Object) cancellationSignal, (byte) 14));
        } catch (JSONException e2) {
            Companion.getClass();
            if (c53.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = u43Var.g;
            if (executor2 != null) {
                executor2.execute(new q43(u43Var, e2, b));
            } else {
                yv5.e("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (c53.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = u43Var.g;
            if (executor3 != null) {
                executor3.execute(new r43(u43Var, th, b));
            } else {
                yv5.e("executor");
                throw null;
            }
        }
    }

    @Override // j43
    public void onGetCredential(Context context, sy4 sy4Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var) {
        jo joVar;
        no noVar = sd4.m;
        context.getClass();
        sy4Var.getClass();
        boolean z = sy4Var.b;
        List<i43> list = sy4Var.a;
        executor.getClass();
        f43Var.getClass();
        Companion.getClass();
        if (c53.a(cancellationSignal)) {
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
                    new n43(context).g(sy4Var, cancellationSignal, executor, f43Var);
                    return;
                }
                oy4 oy4Var = new oy4(context);
                oy4Var.h = cancellationSignal;
                oy4Var.f = f43Var;
                oy4Var.g = executor;
                Companion.getClass();
                if (c53.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<i43> list2 = list;
                ArrayList arrayList = new ArrayList(ln2.c(list2, 10));
                for (i43 i43Var3 : list2) {
                    arrayList.add(new h43(i43Var3.a, i43Var3.b, i43Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = oy4Var.e;
                context2.getClass();
                new sd4(context2, noVar, joVar, z35.c).g(getCredentialRequest).addOnSuccessListener(new kw3(new j33(cancellationSignal, oy4Var, executor, f43Var, (byte) 1), (byte) 26)).addOnFailureListener(new fh(sy4Var, oy4Var, f43Var, executor, cancellationSignal));
                return;
            }
        } while (!(((i43) it.next()) instanceof uy4));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (c53.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, f43Var);
            return;
        }
        z43 z43Var = new z43(context);
        z43Var.h = cancellationSignal;
        z43Var.f = f43Var;
        z43Var.g = executor;
        Companion.getClass();
        if (c53.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (i43 i43Var4 : list) {
            if (i43Var4 instanceof uy4) {
                arrayList2.add(new h43(i43Var4.a, i43Var4.b, i43Var4.c, ((uy4) i43Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = z43Var.e;
        context3.getClass();
        new sd4(context3, noVar, joVar, z35.c).g(getCredentialRequest2).addOnSuccessListener(new dv2(new l43(cancellationSignal, z43Var, (byte) 2), (byte) 10)).addOnFailureListener(new bw2(z43Var, cancellationSignal, executor, f43Var));
    }

    @Override // j43
    public /* bridge */ /* synthetic */ void onPrepareCredential(sy4 sy4Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var) {
        super.onPrepareCredential(sy4Var, cancellationSignal, executor, f43Var);
    }

    public void onSignalCredentialState(zra zraVar, Executor executor, f43 f43Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(b45 b45Var) {
        b45Var.getClass();
        this.googleApiAvailability = b45Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // j43
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // j43
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, vs8 vs8Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var) {
        super.onGetCredential(context, vs8Var, cancellationSignal, executor, f43Var);
    }
}
