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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements p33 {
    public static final j43 Companion = new j43();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private x25 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = x25.e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.c(context, i);
    }

    private static final lec onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, l33 l33Var, Boolean bool) {
        Companion.getClass();
        if (!j43.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, l33Var);
        }
        return lec.a;
    }

    private static final lec onClearCredential$lambda$10$lambda$9(Executor executor, l33 l33Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new o23(l33Var, (byte) 2));
        return lec.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, l33 l33Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        jd9 jd9Var = new jd9();
        jd9Var.a = new tj2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof zn) && ((zn) exc).getStatusCode() == 40201) {
            jd9Var.a = new tj2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (j43.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, l33Var, jd9Var);
    }

    private static final lec onClearCredential$lambda$14$lambda$13(Executor executor, l33 l33Var, jd9 jd9Var) {
        executor.execute(new fw2((Object) l33Var, (Object) jd9Var, (byte) 20));
        return lec.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(l33 l33Var, jd9 jd9Var) {
        l33Var.a(jd9Var.a);
    }

    private static final lec onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, l33 l33Var, vj2 vj2Var) {
        Companion.getClass();
        if (!j43.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, l33Var);
        }
        return lec.a;
    }

    private static final lec onClearCredential$lambda$17$lambda$16(Executor executor, l33 l33Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new o23(l33Var, (byte) 6));
        return lec.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, uj2 uj2Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(uj2Var, cancellationSignal, executor, l33Var);
    }

    private static final lec onClearCredential$lambda$7(Executor executor, l33 l33Var) {
        executor.execute(new o23(l33Var, (byte) 7));
        return lec.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(l33 l33Var) {
        l33Var.a(new tj2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final lec onCreateCredential$lambda$5(Executor executor, l33 l33Var) {
        executor.execute(new o23(l33Var, (byte) 3));
        return lec.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(l33 l33Var) {
        l33Var.a(new y13("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final lec onGetCredential$lambda$1(Executor executor, l33 l33Var) {
        executor.execute(new o23(l33Var, (byte) 5));
        return lec.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(l33 l33Var) {
        l33Var.a(new lx4("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final lec onGetCredential$lambda$3(Executor executor, l33 l33Var) {
        executor.execute(new o23(l33Var, (byte) 4));
        return lec.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(l33 l33Var) {
        l33Var.a(new lx4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(uj2 uj2Var, final CancellationSignal cancellationSignal, final Executor executor, final l33 l33Var) {
        aed a = mve.a(this.context);
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = b35.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((b35) it.next()).b();
        }
        c35.a();
        apb b = bpb.b();
        b.c = new ga4[]{pod.a};
        b.a = new jc9(a, (byte) 25);
        b.b = false;
        b.d = (char) 1554;
        a.e(1, b.a()).addOnSuccessListener(new ku2(new st4() { // from class: i43
            @Override // st4
            public final Object invoke(Object obj) {
                lec runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, l33Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 11)).addOnFailureListener(new nt((Object) this, (Object) cancellationSignal, (Object) executor, (Object) l33Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final lec runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, l33 l33Var, Void r3) {
        Companion.getClass();
        if (!j43.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, l33Var);
        }
        return lec.a;
    }

    private static final lec runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, l33 l33Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new o23(l33Var, (byte) 8));
        return lec.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, l33 l33Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (j43.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, l33Var);
    }

    private static final lec runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, l33 l33Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new fw2((Object) l33Var, (Object) exc, (byte) 19));
        return lec.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(l33 l33Var, Exception exc) {
        l33Var.a(new tj2(exc.getMessage()));
    }

    public final x25 getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    public final boolean isAvailableOnDevice(int i) {
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, i);
        boolean z = isGooglePlayServicesAvailable == 0;
        if (!z) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new zt2(isGooglePlayServicesAvailable, null, null));
        }
        return z;
    }

    public void onClearCredential(uj2 uj2Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var) {
        throw null;
    }

    @Override // p33
    public void onCreateCredential(Context context, f23 f23Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var) {
        context.getClass();
        f23Var.getClass();
        executor.getClass();
        l33Var.getClass();
        j43 j43Var = Companion;
        j43Var.getClass();
        if (j43.a(cancellationSignal)) {
            return;
        }
        if (!(f23Var instanceof x23)) {
            nic.f("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 0;
        byte b2 = 1;
        un unVar = vn.g;
        if (isAvailableOnDevice) {
            v23 v23Var = new v23(context);
            x23 x23Var = (x23) f23Var;
            v23Var.h = cancellationSignal;
            v23Var.f = l33Var;
            v23Var.g = executor;
            j43Var.getClass();
            if (j43.a(cancellationSignal)) {
                return;
            }
            e23 e23Var = new e23("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", x23Var.a, x23Var.b, null, x23Var.d, null);
            nc4 nc4Var = new nc4(context, nc4.m, unVar, v25.c);
            apb b3 = bpb.b();
            b3.c = new ga4[]{bpd.b};
            b3.a = new zed(e23Var, (byte) 5);
            b3.d = (char) 32704;
            Task e = nc4Var.e(1, b3.a());
            e.getClass();
            e.addOnSuccessListener(new ku2(new q23(cancellationSignal, v23Var, executor, l33Var, (byte) 0), (byte) 7)).addOnFailureListener(new nt((Object) cancellationSignal, (Object) v23Var, (Object) executor, (Object) l33Var, (byte) 9));
            return;
        }
        x23 x23Var2 = (x23) f23Var;
        a43 a43Var = new a43(context);
        a43Var.h = cancellationSignal;
        a43Var.f = l33Var;
        a43Var.g = executor;
        try {
            p29 d = a43Var.d(x23Var2);
            j43Var.getClass();
            if (j43.a(cancellationSignal)) {
                return;
            }
            nc4 nc4Var2 = new nc4(context, nc4.l, unVar, new mof((byte) 13));
            apb b4 = bpb.b();
            b4.a = new zed(nc4Var2, d, b);
            b4.d = (char) 5407;
            nc4Var2.e(0, b4.a()).addOnSuccessListener(new ku2(new r33(cancellationSignal, a43Var, b2), (byte) 9)).addOnFailureListener(new r82((Object) a43Var, (Object) cancellationSignal, (byte) 14));
        } catch (JSONException e2) {
            Companion.getClass();
            if (j43.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = a43Var.g;
            if (executor2 != null) {
                executor2.execute(new w33(a43Var, e2, b2));
            } else {
                uu5.e("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (j43.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = a43Var.g;
            if (executor3 != null) {
                executor3.execute(new x33(a43Var, th, b2));
            } else {
                uu5.e("executor");
                throw null;
            }
        }
    }

    @Override // p33
    public void onGetCredential(Context context, ox4 ox4Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var) {
        un unVar;
        yn ynVar = nc4.m;
        context.getClass();
        ox4Var.getClass();
        boolean z = ox4Var.b;
        List<o33> list = ox4Var.a;
        executor.getClass();
        l33Var.getClass();
        Companion.getClass();
        if (j43.a(cancellationSignal)) {
            return;
        }
        Iterator it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            unVar = vn.g;
            if (!hasNext) {
                Companion.getClass();
                for (o33 o33Var : list) {
                }
                if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                    Companion.getClass();
                    for (o33 o33Var2 : list) {
                    }
                    new t33(context).g(ox4Var, cancellationSignal, executor, l33Var);
                    return;
                }
                kx4 kx4Var = new kx4(context);
                kx4Var.h = cancellationSignal;
                kx4Var.f = l33Var;
                kx4Var.g = executor;
                Companion.getClass();
                if (j43.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<o33> list2 = list;
                ArrayList arrayList = new ArrayList(xm2.c(list2, 10));
                for (o33 o33Var3 : list2) {
                    arrayList.add(new n33(o33Var3.a, o33Var3.b, o33Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = kx4Var.e;
                context2.getClass();
                new nc4(context2, ynVar, unVar, v25.c).g(getCredentialRequest).addOnSuccessListener(new ov3(new q23(cancellationSignal, kx4Var, executor, l33Var, (byte) 1), (byte) 26)).addOnFailureListener(new wg(ox4Var, kx4Var, l33Var, executor, cancellationSignal));
                return;
            }
        } while (!(((o33) it.next()) instanceof qx4));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (j43.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, l33Var);
            return;
        }
        g43 g43Var = new g43(context);
        g43Var.h = cancellationSignal;
        g43Var.f = l33Var;
        g43Var.g = executor;
        Companion.getClass();
        if (j43.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (o33 o33Var4 : list) {
            if (o33Var4 instanceof qx4) {
                arrayList2.add(new n33(o33Var4.a, o33Var4.b, o33Var4.c, ((qx4) o33Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = g43Var.e;
        context3.getClass();
        new nc4(context3, ynVar, unVar, v25.c).g(getCredentialRequest2).addOnSuccessListener(new ku2(new r33(cancellationSignal, g43Var, (byte) 2), (byte) 10)).addOnFailureListener(new iv2(g43Var, cancellationSignal, executor, l33Var));
    }

    @Override // p33
    public /* bridge */ /* synthetic */ void onPrepareCredential(ox4 ox4Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var) {
        super.onPrepareCredential(ox4Var, cancellationSignal, executor, l33Var);
    }

    public void onSignalCredentialState(dqa dqaVar, Executor executor, l33 l33Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(x25 x25Var) {
        x25Var.getClass();
        this.googleApiAvailability = x25Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // p33
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // p33
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, xq8 xq8Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var) {
        super.onGetCredential(context, xq8Var, cancellationSignal, executor, l33Var);
    }
}
