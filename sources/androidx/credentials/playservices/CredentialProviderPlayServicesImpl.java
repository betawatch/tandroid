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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements m73 {
    public static final f83 Companion = new f83();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private cc5 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = cc5.e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.c(context, i);
    }

    private static final nuc onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, i73 i73Var, Boolean bool) {
        Companion.getClass();
        if (!f83.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, i73Var);
        }
        return nuc.a;
    }

    private static final nuc onClearCredential$lambda$10$lambda$9(Executor executor, i73 i73Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new k63(i73Var, (byte) 2));
        return nuc.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, i73 i73Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        fq9 fq9Var = new fq9();
        fq9Var.a = new hn2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof cq) && ((cq) exc).getStatusCode() == 40201) {
            fq9Var.a = new hn2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (f83.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, i73Var, fq9Var);
    }

    private static final nuc onClearCredential$lambda$14$lambda$13(Executor executor, i73 i73Var, fq9 fq9Var) {
        executor.execute(new a03((Object) i73Var, (Object) fq9Var, (byte) 21));
        return nuc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(i73 i73Var, fq9 fq9Var) {
        i73Var.b(fq9Var.a);
    }

    private static final nuc onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, i73 i73Var, jn2 jn2Var) {
        Companion.getClass();
        if (!f83.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, i73Var);
        }
        return nuc.a;
    }

    private static final nuc onClearCredential$lambda$17$lambda$16(Executor executor, i73 i73Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new k63(i73Var, (byte) 6));
        return nuc.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, in2 in2Var, CancellationSignal cancellationSignal, Executor executor, i73 i73Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(in2Var, cancellationSignal, executor, i73Var);
    }

    private static final nuc onClearCredential$lambda$7(Executor executor, i73 i73Var) {
        executor.execute(new k63(i73Var, (byte) 7));
        return nuc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(i73 i73Var) {
        i73Var.b(new hn2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final nuc onCreateCredential$lambda$5(Executor executor, i73 i73Var) {
        executor.execute(new k63(i73Var, (byte) 3));
        return nuc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(i73 i73Var) {
        i73Var.b(new u53("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final nuc onGetCredential$lambda$1(Executor executor, i73 i73Var) {
        executor.execute(new k63(i73Var, (byte) 5));
        return nuc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(i73 i73Var) {
        i73Var.b(new v45("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final nuc onGetCredential$lambda$3(Executor executor, i73 i73Var) {
        executor.execute(new k63(i73Var, (byte) 4));
        return nuc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(i73 i73Var) {
        i73Var.b(new v45("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(in2 in2Var, final CancellationSignal cancellationSignal, final Executor executor, final i73 i73Var) {
        nwd a = aef.a(this.context);
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = gc5.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((gc5) it.next()).b();
        }
        hc5.a();
        f4c b = g4c.b();
        b.c = new pg4[]{w6e.a};
        b.a = new tld((Object) a, (byte) 3);
        b.b = false;
        b.d = (char) 1554;
        a.e(1, b.a()).addOnSuccessListener(new wq2(new c15() { // from class: e83
            @Override // c15
            public final Object invoke(Object obj) {
                nuc runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, i73Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 12)).addOnFailureListener(new ov((Object) this, (Object) cancellationSignal, (Object) executor, (Object) i73Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nuc runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, i73 i73Var, Void r3) {
        Companion.getClass();
        if (!f83.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, i73Var);
        }
        return nuc.a;
    }

    private static final nuc runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, i73 i73Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new k63(i73Var, (byte) 8));
        return nuc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, i73 i73Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (f83.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, i73Var);
    }

    private static final nuc runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, i73 i73Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new a03((Object) i73Var, (Object) exc, (byte) 20));
        return nuc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(i73 i73Var, Exception exc) {
        i73Var.b(new hn2(exc.getMessage()));
    }

    public final cc5 getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    public final boolean isAvailableOnDevice(int i) {
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, i);
        boolean z = isGooglePlayServicesAvailable == 0;
        if (!z) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new vx2(isGooglePlayServicesAvailable, null, null));
        }
        return z;
    }

    public void onClearCredential(in2 in2Var, CancellationSignal cancellationSignal, Executor executor, i73 i73Var) {
        throw null;
    }

    @Override // m73
    public void onCreateCredential(Context context, b63 b63Var, CancellationSignal cancellationSignal, Executor executor, i73 i73Var) {
        context.getClass();
        b63Var.getClass();
        executor.getClass();
        i73Var.getClass();
        f83 f83Var = Companion;
        f83Var.getClass();
        if (f83.a(cancellationSignal)) {
            return;
        }
        if (!(b63Var instanceof t63)) {
            yid.d("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 1;
        xp xpVar = yp.g;
        if (isAvailableOnDevice) {
            r63 r63Var = new r63(context);
            t63 t63Var = (t63) b63Var;
            r63Var.h = cancellationSignal;
            r63Var.f = i73Var;
            r63Var.g = executor;
            f83Var.getClass();
            if (f83.a(cancellationSignal)) {
                return;
            }
            a63 a63Var = new a63("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", t63Var.a, t63Var.b, null, t63Var.d, null);
            hj4 hj4Var = new hj4(context, hj4.m, xpVar, ac5.c);
            f4c b2 = g4c.b();
            b2.c = new pg4[]{n7e.b};
            b2.a = new hee((Object) a63Var, (byte) 3);
            b2.d = (char) 32704;
            Task e = hj4Var.e(1, b2.a());
            e.getClass();
            e.addOnSuccessListener(new wq2(new m63(cancellationSignal, r63Var, executor, i73Var, (byte) 0), (byte) 8)).addOnFailureListener(new ov((Object) cancellationSignal, (Object) r63Var, (Object) executor, (Object) i73Var, (byte) 9));
            return;
        }
        t63 t63Var2 = (t63) b63Var;
        x73 x73Var = new x73(context);
        x73Var.h = cancellationSignal;
        x73Var.f = i73Var;
        x73Var.g = executor;
        try {
            nf9 d = x73Var.d(t63Var2);
            f83Var.getClass();
            if (f83.a(cancellationSignal)) {
                return;
            }
            byte b3 = 14;
            hj4 hj4Var2 = new hj4(context, hj4.l, xpVar, new ho2(b3));
            f4c b4 = g4c.b();
            b4.a = new r39(hj4Var2, d);
            b4.d = (char) 5407;
            hj4Var2.e(0, b4.a()).addOnSuccessListener(new wq2(new o73(cancellationSignal, x73Var, b), (byte) 10)).addOnFailureListener(new lb2(x73Var, cancellationSignal, b3));
        } catch (JSONException e2) {
            Companion.getClass();
            if (f83.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = x73Var.g;
            if (executor2 != null) {
                executor2.execute(new t73(x73Var, e2, b));
            } else {
                q46.e("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (f83.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = x73Var.g;
            if (executor3 != null) {
                executor3.execute(new u73(x73Var, th, b));
            } else {
                q46.e("executor");
                throw null;
            }
        }
    }

    @Override // m73
    public void onGetCredential(Context context, y45 y45Var, CancellationSignal cancellationSignal, Executor executor, i73 i73Var) {
        xp xpVar;
        bq bqVar = hj4.m;
        context.getClass();
        y45Var.getClass();
        boolean z = y45Var.b;
        List<l73> list = y45Var.a;
        executor.getClass();
        i73Var.getClass();
        Companion.getClass();
        if (f83.a(cancellationSignal)) {
            return;
        }
        Iterator it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            xpVar = yp.g;
            if (!hasNext) {
                Companion.getClass();
                for (l73 l73Var : list) {
                }
                if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                    Companion.getClass();
                    for (l73 l73Var2 : list) {
                    }
                    new q73(context).g(y45Var, cancellationSignal, executor, i73Var);
                    return;
                }
                u45 u45Var = new u45(context);
                u45Var.h = cancellationSignal;
                u45Var.f = i73Var;
                u45Var.g = executor;
                Companion.getClass();
                if (f83.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<l73> list2 = list;
                ArrayList arrayList = new ArrayList(lq2.c(list2, 10));
                for (l73 l73Var3 : list2) {
                    arrayList.add(new k73(l73Var3.a, l73Var3.b, l73Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = u45Var.e;
                context2.getClass();
                new hj4(context2, bqVar, xpVar, ac5.c).g(getCredentialRequest).addOnSuccessListener(new ay3((Object) new m63(cancellationSignal, u45Var, executor, i73Var, (byte) 1), (byte) 29)).addOnFailureListener(new si(y45Var, u45Var, i73Var, executor, cancellationSignal));
                return;
            }
        } while (!(((l73) it.next()) instanceof a55));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (f83.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, i73Var);
            return;
        }
        c83 c83Var = new c83(context);
        c83Var.h = cancellationSignal;
        c83Var.f = i73Var;
        c83Var.g = executor;
        Companion.getClass();
        if (f83.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (l73 l73Var4 : list) {
            if (l73Var4 instanceof a55) {
                arrayList2.add(new k73(l73Var4.a, l73Var4.b, l73Var4.c, ((a55) l73Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = c83Var.e;
        context3.getClass();
        new hj4(context3, bqVar, xpVar, ac5.c).g(getCredentialRequest2).addOnSuccessListener(new wq2(new o73(cancellationSignal, c83Var, (byte) 2), (byte) 11)).addOnFailureListener(new ez2(c83Var, cancellationSignal, executor, i73Var));
    }

    @Override // m73
    public /* bridge */ /* synthetic */ void onPrepareCredential(y45 y45Var, CancellationSignal cancellationSignal, Executor executor, i73 i73Var) {
        super.onPrepareCredential(y45Var, cancellationSignal, executor, i73Var);
    }

    public void onSignalCredentialState(y3b y3bVar, Executor executor, i73 i73Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(cc5 cc5Var) {
        cc5Var.getClass();
        this.googleApiAvailability = cc5Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // m73
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // m73
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, j39 j39Var, CancellationSignal cancellationSignal, Executor executor, i73 i73Var) {
        super.onGetCredential(context, j39Var, cancellationSignal, executor, i73Var);
    }
}
