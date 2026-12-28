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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements g43 {
    public static final a53 Companion = new a53();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private u75 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = u75.e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.c(context, i);
    }

    private static final j4f onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, c43 c43Var, Boolean bool) {
        Companion.getClass();
        if (!a53.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, c43Var);
        }
        return j4f.a;
    }

    private static final j4f onClearCredential$lambda$10$lambda$9(Executor executor, c43 c43Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new f33(c43Var, (byte) 2));
        return j4f.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, c43 c43Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        ug9 ug9Var = new ug9();
        ug9Var.a = new lk2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof np) && ((np) exc).getStatusCode() == 40201) {
            ug9Var.a = new lk2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (a53.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, c43Var, ug9Var);
    }

    private static final j4f onClearCredential$lambda$14$lambda$13(Executor executor, c43 c43Var, ug9 ug9Var) {
        executor.execute(new yw2((Object) c43Var, (Object) ug9Var, (byte) 21));
        return j4f.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(c43 c43Var, ug9 ug9Var) {
        c43Var.r(ug9Var.a);
    }

    private static final j4f onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, c43 c43Var, nk2 nk2Var) {
        Companion.getClass();
        if (!a53.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, c43Var);
        }
        return j4f.a;
    }

    private static final j4f onClearCredential$lambda$17$lambda$16(Executor executor, c43 c43Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new f33(c43Var, (byte) 6));
        return j4f.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, mk2 mk2Var, CancellationSignal cancellationSignal, Executor executor, c43 c43Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(mk2Var, cancellationSignal, executor, c43Var);
    }

    private static final j4f onClearCredential$lambda$7(Executor executor, c43 c43Var) {
        executor.execute(new f33(c43Var, (byte) 7));
        return j4f.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(c43 c43Var) {
        c43Var.r(new lk2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final j4f onCreateCredential$lambda$5(Executor executor, c43 c43Var) {
        executor.execute(new f33(c43Var, (byte) 3));
        return j4f.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(c43 c43Var) {
        c43Var.r(new r23("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final j4f onGetCredential$lambda$1(Executor executor, c43 c43Var) {
        executor.execute(new f33(c43Var, (byte) 5));
        return j4f.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(c43 c43Var) {
        c43Var.r(new p05("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final j4f onGetCredential$lambda$3(Executor executor, c43 c43Var) {
        executor.execute(new f33(c43Var, (byte) 4));
        return j4f.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(c43 c43Var) {
        c43Var.r(new p05("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(mk2 mk2Var, final CancellationSignal cancellationSignal, final Executor executor, final c43 c43Var) {
        c6g a = boh.a(this.context);
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = y75.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((y75) it.next()).b();
        }
        z75.a();
        xee b = yee.b();
        b.c = new sc4[]{ngg.a};
        b.a = new q19(a, (byte) 27);
        b.b = false;
        b.d = (char) 1554;
        a.e(1, b.a()).addOnSuccessListener(new zn2(new ww4() { // from class: z43
            @Override // ww4
            public final Object invoke(Object obj) {
                j4f runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, c43Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 12)).addOnFailureListener(new yu((Object) this, (Object) cancellationSignal, (Object) executor, (Object) c43Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j4f runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, c43 c43Var, Void r3) {
        Companion.getClass();
        if (!a53.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, c43Var);
        }
        return j4f.a;
    }

    private static final j4f runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, c43 c43Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new f33(c43Var, (byte) 8));
        return j4f.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, c43 c43Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (a53.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, c43Var);
    }

    private static final j4f runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, c43 c43Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new yw2((Object) c43Var, (Object) exc, (byte) 20));
        return j4f.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(c43 c43Var, Exception exc) {
        c43Var.r(new lk2(exc.getMessage()));
    }

    public final u75 getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    public final boolean isAvailableOnDevice(int i) {
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, i);
        boolean z = isGooglePlayServicesAvailable == 0;
        if (!z) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new vu2(isGooglePlayServicesAvailable, null, null));
        }
        return z;
    }

    public void onClearCredential(mk2 mk2Var, CancellationSignal cancellationSignal, Executor executor, c43 c43Var) {
        throw null;
    }

    @Override // g43
    public void onCreateCredential(Context context, x23 x23Var, CancellationSignal cancellationSignal, Executor executor, c43 c43Var) {
        context.getClass();
        x23Var.getClass();
        executor.getClass();
        c43Var.getClass();
        a53 a53Var = Companion;
        a53Var.getClass();
        if (a53.a(cancellationSignal)) {
            return;
        }
        if (!(x23Var instanceof o33)) {
            qwf.c("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 1;
        ip ipVar = jp.g;
        if (isAvailableOnDevice) {
            m33 m33Var = new m33(context);
            o33 o33Var = (o33) x23Var;
            m33Var.h = cancellationSignal;
            m33Var.f = c43Var;
            m33Var.g = executor;
            a53Var.getClass();
            if (a53.a(cancellationSignal)) {
                return;
            }
            w23 w23Var = new w23("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", o33Var.a, o33Var.b, null, o33Var.d, null);
            hf4 hf4Var = new hf4(context, hf4.m, ipVar, s75.c);
            xee b2 = yee.b();
            b2.c = new sc4[]{ujg.b};
            b2.a = new afe(w23Var, (byte) 15);
            b2.d = (char) 32704;
            Task e = hf4Var.e(1, b2.a());
            e.getClass();
            e.addOnSuccessListener(new zn2(new h33(cancellationSignal, m33Var, executor, c43Var, (byte) 0), (byte) 8)).addOnFailureListener(new yu((Object) cancellationSignal, (Object) m33Var, (Object) executor, (Object) c43Var, (byte) 9));
            return;
        }
        o33 o33Var2 = (o33) x23Var;
        r43 r43Var = new r43(context);
        r43Var.h = cancellationSignal;
        r43Var.f = c43Var;
        r43Var.g = executor;
        try {
            k69 d = r43Var.d(o33Var2);
            a53Var.getClass();
            if (a53.a(cancellationSignal)) {
                return;
            }
            byte b3 = 14;
            hf4 hf4Var2 = new hf4(context, hf4.l, ipVar, new kl2(b3));
            xee b4 = yee.b();
            b4.a = new afe(hf4Var2, d, (byte) 11);
            b4.d = (char) 5407;
            hf4Var2.e(0, b4.a()).addOnSuccessListener(new zn2(new i43(cancellationSignal, r43Var, b), (byte) 10)).addOnFailureListener(new e92(r43Var, cancellationSignal, b3));
        } catch (JSONException e2) {
            Companion.getClass();
            if (a53.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = r43Var.g;
            if (executor2 != null) {
                executor2.execute(new n43(r43Var, e2, b));
            } else {
                uy5.f("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (a53.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = r43Var.g;
            if (executor3 != null) {
                executor3.execute(new o43(r43Var, th, b));
            } else {
                uy5.f("executor");
                throw null;
            }
        }
    }

    @Override // g43
    public void onGetCredential(Context context, s05 s05Var, CancellationSignal cancellationSignal, Executor executor, c43 c43Var) {
        ip ipVar;
        mp mpVar = hf4.m;
        context.getClass();
        s05Var.getClass();
        boolean z = s05Var.b;
        List<f43> list = s05Var.a;
        executor.getClass();
        c43Var.getClass();
        Companion.getClass();
        if (a53.a(cancellationSignal)) {
            return;
        }
        Iterator it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            ipVar = jp.g;
            if (!hasNext) {
                Companion.getClass();
                for (f43 f43Var : list) {
                }
                if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                    Companion.getClass();
                    for (f43 f43Var2 : list) {
                    }
                    new k43(context).g(s05Var, cancellationSignal, executor, c43Var);
                    return;
                }
                o05 o05Var = new o05(context);
                o05Var.h = cancellationSignal;
                o05Var.f = c43Var;
                o05Var.g = executor;
                Companion.getClass();
                if (a53.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<f43> list2 = list;
                ArrayList arrayList = new ArrayList(on2.c(list2, 10));
                for (f43 f43Var3 : list2) {
                    arrayList.add(new e43(f43Var3.a, f43Var3.b, f43Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = o05Var.e;
                context2.getClass();
                new hf4(context2, mpVar, ipVar, s75.c).g(getCredentialRequest).addOnSuccessListener(new tu3((Object) new h33(cancellationSignal, o05Var, executor, c43Var, (byte) 1), (byte) 29)).addOnFailureListener(new qi(s05Var, o05Var, c43Var, executor, cancellationSignal));
                return;
            }
        } while (!(((f43) it.next()) instanceof u05));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (a53.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, c43Var);
            return;
        }
        x43 x43Var = new x43(context);
        x43Var.h = cancellationSignal;
        x43Var.f = c43Var;
        x43Var.g = executor;
        Companion.getClass();
        if (a53.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (f43 f43Var4 : list) {
            if (f43Var4 instanceof u05) {
                arrayList2.add(new e43(f43Var4.a, f43Var4.b, f43Var4.c, ((u05) f43Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = x43Var.e;
        context3.getClass();
        new hf4(context3, mpVar, ipVar, s75.c).g(getCredentialRequest2).addOnSuccessListener(new zn2(new i43(cancellationSignal, x43Var, (byte) 2), (byte) 11)).addOnFailureListener(new ew2(x43Var, cancellationSignal, executor, c43Var));
    }

    @Override // g43
    public /* bridge */ /* synthetic */ void onPrepareCredential(s05 s05Var, CancellationSignal cancellationSignal, Executor executor, c43 c43Var) {
        super.onPrepareCredential(s05Var, cancellationSignal, executor, c43Var);
    }

    public void onSignalCredentialState(ssa ssaVar, Executor executor, c43 c43Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(u75 u75Var) {
        u75Var.getClass();
        this.googleApiAvailability = u75Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // g43
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // g43
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, su8 su8Var, CancellationSignal cancellationSignal, Executor executor, c43 c43Var) {
        super.onGetCredential(context, su8Var, cancellationSignal, executor, c43Var);
    }
}
