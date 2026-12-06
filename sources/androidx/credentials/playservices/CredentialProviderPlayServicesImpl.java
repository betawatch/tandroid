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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements m43 {
    public static final g53 Companion = new g53();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private h45 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = h45.e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.c(context, i);
    }

    private static final chc onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, j43 j43Var, Boolean bool) {
        Companion.getClass();
        if (!g53.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, j43Var);
        }
        return chc.a;
    }

    private static final chc onClearCredential$lambda$10$lambda$9(Executor executor, j43 j43Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new m33(j43Var, (byte) 2));
        return chc.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, j43 j43Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        of9 of9Var = new of9();
        of9Var.a = new lk2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof to) && ((to) exc).getStatusCode() == 40201) {
            of9Var.a = new lk2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (g53.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, j43Var, of9Var);
    }

    private static final chc onClearCredential$lambda$14$lambda$13(Executor executor, j43 j43Var, of9 of9Var) {
        executor.execute(new dx2((Object) j43Var, (Object) of9Var, (byte) 20));
        return chc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(j43 j43Var, of9 of9Var) {
        j43Var.F(of9Var.a);
    }

    private static final chc onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, j43 j43Var, nk2 nk2Var) {
        Companion.getClass();
        if (!g53.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, j43Var);
        }
        return chc.a;
    }

    private static final chc onClearCredential$lambda$17$lambda$16(Executor executor, j43 j43Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new m33(j43Var, (byte) 6));
        return chc.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, mk2 mk2Var, CancellationSignal cancellationSignal, Executor executor, j43 j43Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(mk2Var, cancellationSignal, executor, j43Var);
    }

    private static final chc onClearCredential$lambda$7(Executor executor, j43 j43Var) {
        executor.execute(new m33(j43Var, (byte) 7));
        return chc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(j43 j43Var) {
        j43Var.F(new lk2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final chc onCreateCredential$lambda$5(Executor executor, j43 j43Var) {
        executor.execute(new m33(j43Var, (byte) 3));
        return chc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(j43 j43Var) {
        j43Var.F(new w23("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final chc onGetCredential$lambda$1(Executor executor, j43 j43Var) {
        executor.execute(new m33(j43Var, (byte) 5));
        return chc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(j43 j43Var) {
        j43Var.F(new vy4("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final chc onGetCredential$lambda$3(Executor executor, j43 j43Var) {
        executor.execute(new m33(j43Var, (byte) 4));
        return chc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(j43 j43Var) {
        j43Var.F(new vy4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(mk2 mk2Var, final CancellationSignal cancellationSignal, final Executor executor, final j43 j43Var) {
        ugd a = eye.a(this.context);
        byte b = 0;
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = l45.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((l45) it.next()).b();
        }
        m45.a();
        nrb b2 = orb.b();
        b2.c = new eb4[]{jrd.a};
        b2.a = new rgd(a, b);
        b2.b = false;
        b2.d = (char) 1554;
        a.e(1, b2.a()).addOnSuccessListener(new yv2(new av4() { // from class: f53
            @Override // av4
            public final Object invoke(Object obj) {
                chc runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, j43Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 10)).addOnFailureListener(new gu((Object) this, (Object) cancellationSignal, (Object) executor, (Object) j43Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final chc runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, j43 j43Var, Void r3) {
        Companion.getClass();
        if (!g53.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, j43Var);
        }
        return chc.a;
    }

    private static final chc runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, j43 j43Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new m33(j43Var, (byte) 8));
        return chc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, j43 j43Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (g53.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, j43Var);
    }

    private static final chc runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, j43 j43Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new dx2((Object) j43Var, (Object) exc, (byte) 19));
        return chc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(j43 j43Var, Exception exc) {
        j43Var.F(new lk2(exc.getMessage()));
    }

    public final h45 getGoogleApiAvailability() {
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

    public void onClearCredential(mk2 mk2Var, CancellationSignal cancellationSignal, Executor executor, j43 j43Var) {
        throw null;
    }

    @Override // m43
    public void onCreateCredential(Context context, d33 d33Var, CancellationSignal cancellationSignal, Executor executor, j43 j43Var) {
        context.getClass();
        d33Var.getClass();
        executor.getClass();
        j43Var.getClass();
        g53 g53Var = Companion;
        g53Var.getClass();
        if (g53.a(cancellationSignal)) {
            return;
        }
        if (!(d33Var instanceof v33)) {
            lec.f("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 1;
        oo ooVar = po.g;
        if (isAvailableOnDevice) {
            t33 t33Var = new t33(context);
            v33 v33Var = (v33) d33Var;
            t33Var.h = cancellationSignal;
            t33Var.f = j43Var;
            t33Var.g = executor;
            g53Var.getClass();
            if (g53.a(cancellationSignal)) {
                return;
            }
            c33 c33Var = new c33("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", v33Var.a, v33Var.b, null, v33Var.d, null);
            wd4 wd4Var = new wd4(context, wd4.m, ooVar, f45.c);
            nrb b2 = orb.b();
            b2.c = new eb4[]{vrd.b};
            b2.a = new sg9((Object) c33Var, (byte) 27);
            b2.d = (char) 32704;
            Task e = wd4Var.e(1, b2.a());
            e.getClass();
            e.addOnSuccessListener(new yv2(new o33(cancellationSignal, t33Var, executor, j43Var, (byte) 0), (byte) 6)).addOnFailureListener(new gu((Object) cancellationSignal, (Object) t33Var, (Object) executor, (Object) j43Var, (byte) 9));
            return;
        }
        v33 v33Var2 = (v33) d33Var;
        x43 x43Var = new x43(context);
        x43Var.h = cancellationSignal;
        x43Var.f = j43Var;
        x43Var.g = executor;
        try {
            x49 d = x43Var.d(v33Var2);
            g53Var.getClass();
            if (g53.a(cancellationSignal)) {
                return;
            }
            wd4 wd4Var2 = new wd4(context, wd4.l, ooVar, new grf((byte) 13));
            nrb b3 = orb.b();
            b3.a = new sg9((g45) wd4Var2, (Object) d, (byte) 23);
            b3.d = (char) 5407;
            wd4Var2.e(0, b3.a()).addOnSuccessListener(new yv2(new o43(cancellationSignal, x43Var, b), (byte) 8)).addOnFailureListener(new j92((Object) x43Var, (Object) cancellationSignal, (byte) 14));
        } catch (JSONException e2) {
            Companion.getClass();
            if (g53.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = x43Var.g;
            if (executor2 != null) {
                executor2.execute(new t43(x43Var, e2, b));
            } else {
                dw5.e("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (g53.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = x43Var.g;
            if (executor3 != null) {
                executor3.execute(new u43(x43Var, th, b));
            } else {
                dw5.e("executor");
                throw null;
            }
        }
    }

    @Override // m43
    public void onGetCredential(Context context, yy4 yy4Var, CancellationSignal cancellationSignal, Executor executor, j43 j43Var) {
        oo ooVar;
        so soVar = wd4.m;
        context.getClass();
        yy4Var.getClass();
        boolean z = yy4Var.b;
        List<l43> list = yy4Var.a;
        executor.getClass();
        j43Var.getClass();
        Companion.getClass();
        if (g53.a(cancellationSignal)) {
            return;
        }
        Iterator it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            ooVar = po.g;
            if (!hasNext) {
                Companion.getClass();
                for (l43 l43Var : list) {
                }
                if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                    Companion.getClass();
                    for (l43 l43Var2 : list) {
                    }
                    new q43(context).g(yy4Var, cancellationSignal, executor, j43Var);
                    return;
                }
                uy4 uy4Var = new uy4(context);
                uy4Var.h = cancellationSignal;
                uy4Var.f = j43Var;
                uy4Var.g = executor;
                Companion.getClass();
                if (g53.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<l43> list2 = list;
                ArrayList arrayList = new ArrayList(pn2.c(list2, 10));
                for (l43 l43Var3 : list2) {
                    arrayList.add(new k43(l43Var3.a, l43Var3.b, l43Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = uy4Var.e;
                context2.getClass();
                new wd4(context2, soVar, ooVar, f45.c).g(getCredentialRequest).addOnSuccessListener(new ow3(new o33(cancellationSignal, uy4Var, executor, j43Var, (byte) 1), (byte) 26)).addOnFailureListener(new lh(yy4Var, uy4Var, j43Var, executor, cancellationSignal));
                return;
            }
        } while (!(((l43) it.next()) instanceof az4));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (g53.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, j43Var);
            return;
        }
        d53 d53Var = new d53(context);
        d53Var.h = cancellationSignal;
        d53Var.f = j43Var;
        d53Var.g = executor;
        Companion.getClass();
        if (g53.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (l43 l43Var4 : list) {
            if (l43Var4 instanceof az4) {
                arrayList2.add(new k43(l43Var4.a, l43Var4.b, l43Var4.c, ((az4) l43Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = d53Var.e;
        context3.getClass();
        new wd4(context3, soVar, ooVar, f45.c).g(getCredentialRequest2).addOnSuccessListener(new yv2(new o43(cancellationSignal, d53Var, (byte) 2), (byte) 9)).addOnFailureListener(new gw2(d53Var, cancellationSignal, executor, j43Var));
    }

    @Override // m43
    public /* bridge */ /* synthetic */ void onPrepareCredential(yy4 yy4Var, CancellationSignal cancellationSignal, Executor executor, j43 j43Var) {
        super.onPrepareCredential(yy4Var, cancellationSignal, executor, j43Var);
    }

    public void onSignalCredentialState(msa msaVar, Executor executor, j43 j43Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(h45 h45Var) {
        h45Var.getClass();
        this.googleApiAvailability = h45Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // m43
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // m43
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, ct8 ct8Var, CancellationSignal cancellationSignal, Executor executor, j43 j43Var) {
        super.onGetCredential(context, ct8Var, cancellationSignal, executor, j43Var);
    }
}
