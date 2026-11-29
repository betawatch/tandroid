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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements r33 {
    public static final k43 Companion = new k43();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private a25 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = a25.e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.c(context, i);
    }

    private static final icc onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, o33 o33Var, Boolean bool) {
        Companion.getClass();
        if (!k43.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, o33Var);
        }
        return icc.a;
    }

    private static final icc onClearCredential$lambda$10$lambda$9(Executor executor, o33 o33Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new q23(o33Var, (byte) 2));
        return icc.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, o33 o33Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        hb9 hb9Var = new hb9();
        hb9Var.a = new yj2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof bp) && ((bp) exc).getStatusCode() == 40201) {
            hb9Var.a = new yj2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (k43.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, o33Var, hb9Var);
    }

    private static final icc onClearCredential$lambda$14$lambda$13(Executor executor, o33 o33Var, hb9 hb9Var) {
        executor.execute(new hw2((Object) o33Var, (Object) hb9Var, (byte) 22));
        return icc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(o33 o33Var, hb9 hb9Var) {
        o33Var.a(hb9Var.a);
    }

    private static final icc onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, o33 o33Var, ak2 ak2Var) {
        Companion.getClass();
        if (!k43.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, o33Var);
        }
        return icc.a;
    }

    private static final icc onClearCredential$lambda$17$lambda$16(Executor executor, o33 o33Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new q23(o33Var, (byte) 6));
        return icc.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, zj2 zj2Var, CancellationSignal cancellationSignal, Executor executor, o33 o33Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(zj2Var, cancellationSignal, executor, o33Var);
    }

    private static final icc onClearCredential$lambda$7(Executor executor, o33 o33Var) {
        executor.execute(new q23(o33Var, (byte) 7));
        return icc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(o33 o33Var) {
        o33Var.a(new yj2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final icc onCreateCredential$lambda$5(Executor executor, o33 o33Var) {
        executor.execute(new q23(o33Var, (byte) 3));
        return icc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(o33 o33Var) {
        o33Var.a(new a23("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final icc onGetCredential$lambda$1(Executor executor, o33 o33Var) {
        executor.execute(new q23(o33Var, (byte) 5));
        return icc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(o33 o33Var) {
        o33Var.a(new pw4("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final icc onGetCredential$lambda$3(Executor executor, o33 o33Var) {
        executor.execute(new q23(o33Var, (byte) 4));
        return icc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(o33 o33Var) {
        o33Var.a(new pw4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(zj2 zj2Var, final CancellationSignal cancellationSignal, final Executor executor, final o33 o33Var) {
        rbd a = yse.a(this.context);
        byte b = 0;
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = e25.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((e25) it.next()).b();
        }
        f25.a();
        xmb b2 = ymb.b();
        b2.c = new da4[]{bmd.a};
        b2.a = new obd(a, b);
        b2.b = false;
        b2.d = (char) 1554;
        a.e(1, b2.a()).addOnSuccessListener(new uh2(new ws4() { // from class: j43
            @Override // ws4
            public final Object invoke(Object obj) {
                icc runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, o33Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 13)).addOnFailureListener(new ou((Object) this, (Object) cancellationSignal, (Object) executor, (Object) o33Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final icc runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, o33 o33Var, Void r3) {
        Companion.getClass();
        if (!k43.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, o33Var);
        }
        return icc.a;
    }

    private static final icc runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, o33 o33Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new q23(o33Var, (byte) 8));
        return icc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, o33 o33Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (k43.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, o33Var);
    }

    private static final icc runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, o33 o33Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new hw2((Object) o33Var, (Object) exc, (byte) 21));
        return icc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(o33 o33Var, Exception exc) {
        o33Var.a(new yj2(exc.getMessage()));
    }

    public final a25 getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    public final boolean isAvailableOnDevice(int i) {
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, i);
        boolean z = isGooglePlayServicesAvailable == 0;
        if (!z) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new cu2(isGooglePlayServicesAvailable, null, null));
        }
        return z;
    }

    public void onClearCredential(zj2 zj2Var, CancellationSignal cancellationSignal, Executor executor, o33 o33Var) {
        throw null;
    }

    @Override // r33
    public void onCreateCredential(Context context, h23 h23Var, CancellationSignal cancellationSignal, Executor executor, o33 o33Var) {
        context.getClass();
        h23Var.getClass();
        executor.getClass();
        o33Var.getClass();
        k43 k43Var = Companion;
        k43Var.getClass();
        if (k43.a(cancellationSignal)) {
            return;
        }
        if (!(h23Var instanceof z23)) {
            xjc.f("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 1;
        wo woVar = xo.g;
        if (isAvailableOnDevice) {
            x23 x23Var = new x23(context);
            z23 z23Var = (z23) h23Var;
            x23Var.h = cancellationSignal;
            x23Var.f = o33Var;
            x23Var.g = executor;
            k43Var.getClass();
            if (k43.a(cancellationSignal)) {
                return;
            }
            g23 g23Var = new g23("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", z23Var.a, z23Var.b, null, z23Var.d, null);
            tb4 tb4Var = new tb4(context, tb4.m, woVar, y15.c);
            xmb b2 = ymb.b();
            b2.c = new da4[]{pmd.b};
            b2.a = new ptd((Object) g23Var, (byte) 2);
            b2.d = (char) 32704;
            Task e = tb4Var.e(1, b2.a());
            e.getClass();
            e.addOnSuccessListener(new uh2(new s23(cancellationSignal, x23Var, executor, o33Var, (byte) 0), (byte) 9)).addOnFailureListener(new ou((Object) cancellationSignal, (Object) x23Var, (Object) executor, (Object) o33Var, (byte) 9));
            return;
        }
        z23 z23Var2 = (z23) h23Var;
        c43 c43Var = new c43(context);
        c43Var.h = cancellationSignal;
        c43Var.f = o33Var;
        c43Var.g = executor;
        try {
            k09 d = c43Var.d(z23Var2);
            k43Var.getClass();
            if (k43.a(cancellationSignal)) {
                return;
            }
            tb4 tb4Var2 = new tb4(context, tb4.l, woVar, new dmf((byte) 13));
            xmb b3 = ymb.b();
            b3.a = new et8(tb4Var2, d);
            b3.d = (char) 5407;
            tb4Var2.e(0, b3.a()).addOnSuccessListener(new uh2(new t33(cancellationSignal, c43Var, b), (byte) 11)).addOnFailureListener(new t82((Object) c43Var, (Object) cancellationSignal, (byte) 14));
        } catch (JSONException e2) {
            Companion.getClass();
            if (k43.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = c43Var.g;
            if (executor2 != null) {
                executor2.execute(new y33(c43Var, e2, b));
            } else {
                pt5.e("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (k43.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = c43Var.g;
            if (executor3 != null) {
                executor3.execute(new z33(c43Var, th, b));
            } else {
                pt5.e("executor");
                throw null;
            }
        }
    }

    @Override // r33
    public void onGetCredential(Context context, sw4 sw4Var, CancellationSignal cancellationSignal, Executor executor, o33 o33Var) {
        wo woVar;
        ap apVar = tb4.m;
        context.getClass();
        sw4Var.getClass();
        boolean z = sw4Var.b;
        List<q33> list = sw4Var.a;
        executor.getClass();
        o33Var.getClass();
        Companion.getClass();
        if (k43.a(cancellationSignal)) {
            return;
        }
        Iterator it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            woVar = xo.g;
            if (!hasNext) {
                Companion.getClass();
                for (q33 q33Var : list) {
                }
                if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                    Companion.getClass();
                    for (q33 q33Var2 : list) {
                    }
                    new v33(context).g(sw4Var, cancellationSignal, executor, o33Var);
                    return;
                }
                ow4 ow4Var = new ow4(context);
                ow4Var.h = cancellationSignal;
                ow4Var.f = o33Var;
                ow4Var.g = executor;
                Companion.getClass();
                if (k43.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<q33> list2 = list;
                ArrayList arrayList = new ArrayList(bn2.c(list2, 10));
                for (q33 q33Var3 : list2) {
                    arrayList.add(new p33(q33Var3.a, q33Var3.b, q33Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = ow4Var.e;
                context2.getClass();
                new tb4(context2, apVar, woVar, y15.c).g(getCredentialRequest).addOnSuccessListener(new ks3(new s23(cancellationSignal, ow4Var, executor, o33Var, (byte) 1), (byte) 29)).addOnFailureListener(new xh(sw4Var, ow4Var, o33Var, executor, cancellationSignal));
                return;
            }
        } while (!(((q33) it.next()) instanceof uw4));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (k43.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, o33Var);
            return;
        }
        h43 h43Var = new h43(context);
        h43Var.h = cancellationSignal;
        h43Var.f = o33Var;
        h43Var.g = executor;
        Companion.getClass();
        if (k43.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (q33 q33Var4 : list) {
            if (q33Var4 instanceof uw4) {
                arrayList2.add(new p33(q33Var4.a, q33Var4.b, q33Var4.c, ((uw4) q33Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = h43Var.e;
        context3.getClass();
        new tb4(context3, apVar, woVar, y15.c).g(getCredentialRequest2).addOnSuccessListener(new uh2(new t33(cancellationSignal, h43Var, (byte) 2), (byte) 12)).addOnFailureListener(new kv2(h43Var, cancellationSignal, executor, o33Var));
    }

    @Override // r33
    public /* bridge */ /* synthetic */ void onPrepareCredential(sw4 sw4Var, CancellationSignal cancellationSignal, Executor executor, o33 o33Var) {
        super.onPrepareCredential(sw4Var, cancellationSignal, executor, o33Var);
    }

    public void onSignalCredentialState(xna xnaVar, Executor executor, o33 o33Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(a25 a25Var) {
        a25Var.getClass();
        this.googleApiAvailability = a25Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // r33
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // r33
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, so8 so8Var, CancellationSignal cancellationSignal, Executor executor, o33 o33Var) {
        super.onGetCredential(context, so8Var, cancellationSignal, executor, o33Var);
    }
}
