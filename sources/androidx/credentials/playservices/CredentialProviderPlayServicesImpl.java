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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements s23 {
    public static final m33 Companion = new m33();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private a55 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = a55.e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.c(context, i);
    }

    private static final fgf onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, p23 p23Var, Boolean bool) {
        Companion.getClass();
        if (!m33.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, p23Var);
        }
        return fgf.a;
    }

    private static final fgf onClearCredential$lambda$10$lambda$9(Executor executor, p23 p23Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new s13(p23Var, (byte) 2));
        return fgf.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, p23 p23Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        cd9 cd9Var = new cd9();
        cd9Var.a = new aj2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof pp) && ((pp) exc).getStatusCode() == 40201) {
            cd9Var.a = new aj2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (m33.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, p23Var, cd9Var);
    }

    private static final fgf onClearCredential$lambda$14$lambda$13(Executor executor, p23 p23Var, cd9 cd9Var) {
        executor.execute(new kv2((Object) p23Var, (Object) cd9Var, (byte) 21));
        return fgf.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(p23 p23Var, cd9 cd9Var) {
        p23Var.f(cd9Var.a);
    }

    private static final fgf onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, p23 p23Var, cj2 cj2Var) {
        Companion.getClass();
        if (!m33.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, p23Var);
        }
        return fgf.a;
    }

    private static final fgf onClearCredential$lambda$17$lambda$16(Executor executor, p23 p23Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new s13(p23Var, (byte) 6));
        return fgf.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, bj2 bj2Var, CancellationSignal cancellationSignal, Executor executor, p23 p23Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(bj2Var, cancellationSignal, executor, p23Var);
    }

    private static final fgf onClearCredential$lambda$7(Executor executor, p23 p23Var) {
        executor.execute(new s13(p23Var, (byte) 7));
        return fgf.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(p23 p23Var) {
        p23Var.f(new aj2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final fgf onCreateCredential$lambda$5(Executor executor, p23 p23Var) {
        executor.execute(new s13(p23Var, (byte) 3));
        return fgf.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(p23 p23Var) {
        p23Var.f(new d13("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final fgf onGetCredential$lambda$1(Executor executor, p23 p23Var) {
        executor.execute(new s13(p23Var, (byte) 5));
        return fgf.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(p23 p23Var) {
        p23Var.f(new ay4("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final fgf onGetCredential$lambda$3(Executor executor, p23 p23Var) {
        executor.execute(new s13(p23Var, (byte) 4));
        return fgf.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(p23 p23Var) {
        p23Var.f(new ay4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(bj2 bj2Var, final CancellationSignal cancellationSignal, final Executor executor, final p23 p23Var) {
        lhg a = t0i.a(this.context);
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = e55.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((e55) it.next()).b();
        }
        f55.a();
        wqe b = xqe.b();
        b.c = new sa4[]{xrg.a};
        b.a = new y6g((Object) a, (byte) 3);
        b.b = false;
        b.d = (char) 1554;
        a.e(1, b.a()).addOnSuccessListener(new mm2(new hu4() { // from class: l33
            @Override // hu4
            public final Object invoke(Object obj) {
                fgf runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, p23Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 12)).addOnFailureListener(new zu((Object) this, (Object) cancellationSignal, (Object) executor, (Object) p23Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fgf runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, p23 p23Var, Void r3) {
        Companion.getClass();
        if (!m33.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, p23Var);
        }
        return fgf.a;
    }

    private static final fgf runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, p23 p23Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new s13(p23Var, (byte) 8));
        return fgf.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, p23 p23Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (m33.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, p23Var);
    }

    private static final fgf runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, p23 p23Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new kv2((Object) p23Var, (Object) exc, (byte) 20));
        return fgf.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(p23 p23Var, Exception exc) {
        p23Var.f(new aj2(exc.getMessage()));
    }

    public final a55 getGoogleApiAvailability() {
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

    public void onClearCredential(bj2 bj2Var, CancellationSignal cancellationSignal, Executor executor, p23 p23Var) {
        throw null;
    }

    @Override // s23
    public void onCreateCredential(Context context, k13 k13Var, CancellationSignal cancellationSignal, Executor executor, p23 p23Var) {
        context.getClass();
        k13Var.getClass();
        executor.getClass();
        p23Var.getClass();
        m33 m33Var = Companion;
        m33Var.getClass();
        if (m33.a(cancellationSignal)) {
            return;
        }
        if (!(k13Var instanceof b23)) {
            w7g.c("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 0;
        byte b2 = 1;
        kp kpVar = lp.g;
        if (isAvailableOnDevice) {
            z13 z13Var = new z13(context);
            b23 b23Var = (b23) k13Var;
            z13Var.h = cancellationSignal;
            z13Var.f = p23Var;
            z13Var.g = executor;
            m33Var.getClass();
            if (m33.a(cancellationSignal)) {
                return;
            }
            j13 j13Var = new j13("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", b23Var.a, b23Var.b, null, b23Var.d, null);
            fd4 fd4Var = new fd4(context, fd4.m, kpVar, y45.c);
            wqe b3 = xqe.b();
            b3.c = new sa4[]{dvg.b};
            b3.a = new kig(j13Var, (byte) 4);
            b3.d = (char) 32704;
            Task e = fd4Var.e(1, b3.a());
            e.getClass();
            e.addOnSuccessListener(new mm2(new u13(cancellationSignal, z13Var, executor, p23Var, (byte) 0), (byte) 8)).addOnFailureListener(new zu((Object) cancellationSignal, (Object) z13Var, (Object) executor, (Object) p23Var, (byte) 9));
            return;
        }
        b23 b23Var2 = (b23) k13Var;
        d33 d33Var = new d33(context);
        d33Var.h = cancellationSignal;
        d33Var.f = p23Var;
        d33Var.g = executor;
        try {
            u29 d = d33Var.d(b23Var2);
            m33Var.getClass();
            if (m33.a(cancellationSignal)) {
                return;
            }
            byte b4 = 14;
            fd4 fd4Var2 = new fd4(context, fd4.l, kpVar, new yj2(b4));
            wqe b5 = xqe.b();
            b5.a = new kig(fd4Var2, d, b);
            b5.d = (char) 5407;
            fd4Var2.e(0, b5.a()).addOnSuccessListener(new mm2(new u23(cancellationSignal, d33Var, b2), (byte) 10)).addOnFailureListener(new y72(d33Var, cancellationSignal, b4));
        } catch (JSONException e2) {
            Companion.getClass();
            if (m33.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = d33Var.g;
            if (executor2 != null) {
                executor2.execute(new z23(d33Var, e2, b2));
            } else {
                lv5.f("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (m33.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = d33Var.g;
            if (executor3 != null) {
                executor3.execute(new a33(d33Var, th, b2));
            } else {
                lv5.f("executor");
                throw null;
            }
        }
    }

    @Override // s23
    public void onGetCredential(Context context, dy4 dy4Var, CancellationSignal cancellationSignal, Executor executor, p23 p23Var) {
        kp kpVar;
        op opVar = fd4.m;
        context.getClass();
        dy4Var.getClass();
        boolean z = dy4Var.b;
        List<r23> list = dy4Var.a;
        executor.getClass();
        p23Var.getClass();
        Companion.getClass();
        if (m33.a(cancellationSignal)) {
            return;
        }
        Iterator it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            kpVar = lp.g;
            if (!hasNext) {
                Companion.getClass();
                for (r23 r23Var : list) {
                }
                if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                    Companion.getClass();
                    for (r23 r23Var2 : list) {
                    }
                    new w23(context).g(dy4Var, cancellationSignal, executor, p23Var);
                    return;
                }
                zx4 zx4Var = new zx4(context);
                zx4Var.h = cancellationSignal;
                zx4Var.f = p23Var;
                zx4Var.g = executor;
                Companion.getClass();
                if (m33.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<r23> list2 = list;
                ArrayList arrayList = new ArrayList(bm2.c(list2, 10));
                for (r23 r23Var3 : list2) {
                    arrayList.add(new q23(r23Var3.a, r23Var3.b, r23Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = zx4Var.e;
                context2.getClass();
                new fd4(context2, opVar, kpVar, y45.c).g(getCredentialRequest).addOnSuccessListener(new et3((Object) new u13(cancellationSignal, zx4Var, executor, p23Var, (byte) 1), (byte) 29)).addOnFailureListener(new si(dy4Var, zx4Var, p23Var, executor, cancellationSignal));
                return;
            }
        } while (!(((r23) it.next()) instanceof fy4));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (m33.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, p23Var);
            return;
        }
        j33 j33Var = new j33(context);
        j33Var.h = cancellationSignal;
        j33Var.f = p23Var;
        j33Var.g = executor;
        Companion.getClass();
        if (m33.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (r23 r23Var4 : list) {
            if (r23Var4 instanceof fy4) {
                arrayList2.add(new q23(r23Var4.a, r23Var4.b, r23Var4.c, ((fy4) r23Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = j33Var.e;
        context3.getClass();
        new fd4(context3, opVar, kpVar, y45.c).g(getCredentialRequest2).addOnSuccessListener(new mm2(new u23(cancellationSignal, j33Var, (byte) 2), (byte) 11)).addOnFailureListener(new qu2(j33Var, cancellationSignal, executor, p23Var));
    }

    @Override // s23
    public /* bridge */ /* synthetic */ void onPrepareCredential(dy4 dy4Var, CancellationSignal cancellationSignal, Executor executor, p23 p23Var) {
        super.onPrepareCredential(dy4Var, cancellationSignal, executor, p23Var);
    }

    public void onSignalCredentialState(una unaVar, Executor executor, p23 p23Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(a55 a55Var) {
        a55Var.getClass();
        this.googleApiAvailability = a55Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // s23
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // s23
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, mr8 mr8Var, CancellationSignal cancellationSignal, Executor executor, p23 p23Var) {
        super.onGetCredential(context, mr8Var, cancellationSignal, executor, p23Var);
    }
}
