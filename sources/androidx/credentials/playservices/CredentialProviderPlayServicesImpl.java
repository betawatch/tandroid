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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements t23 {
    public static final m33 Companion = new m33();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private f15 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = f15.e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.c(context, i);
    }

    private static final xbc onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, q23 q23Var, Boolean bool) {
        Companion.getClass();
        if (!m33.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, q23Var);
        }
        return xbc.a;
    }

    private static final xbc onClearCredential$lambda$10$lambda$9(Executor executor, q23 q23Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new t13(q23Var, (byte) 2));
        return xbc.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, q23 q23Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        xa9 xa9Var = new xa9();
        xa9Var.a = new zi2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof zn) && ((zn) exc).getStatusCode() == 40201) {
            xa9Var.a = new zi2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (m33.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, q23Var, xa9Var);
    }

    private static final xbc onClearCredential$lambda$14$lambda$13(Executor executor, q23 q23Var, xa9 xa9Var) {
        executor.execute(new kv2((Object) q23Var, (Object) xa9Var, (byte) 21));
        return xbc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(q23 q23Var, xa9 xa9Var) {
        q23Var.B(xa9Var.a);
    }

    private static final xbc onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, q23 q23Var, bj2 bj2Var) {
        Companion.getClass();
        if (!m33.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, q23Var);
        }
        return xbc.a;
    }

    private static final xbc onClearCredential$lambda$17$lambda$16(Executor executor, q23 q23Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new t13(q23Var, (byte) 6));
        return xbc.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, aj2 aj2Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(aj2Var, cancellationSignal, executor, q23Var);
    }

    private static final xbc onClearCredential$lambda$7(Executor executor, q23 q23Var) {
        executor.execute(new t13(q23Var, (byte) 7));
        return xbc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(q23 q23Var) {
        q23Var.B(new zi2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final xbc onCreateCredential$lambda$5(Executor executor, q23 q23Var) {
        executor.execute(new t13(q23Var, (byte) 3));
        return xbc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(q23 q23Var) {
        q23Var.B(new e13("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final xbc onGetCredential$lambda$1(Executor executor, q23 q23Var) {
        executor.execute(new t13(q23Var, (byte) 5));
        return xbc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(q23 q23Var) {
        q23Var.B(new uv4("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final xbc onGetCredential$lambda$3(Executor executor, q23 q23Var) {
        executor.execute(new t13(q23Var, (byte) 4));
        return xbc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(q23 q23Var) {
        q23Var.B(new uv4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(aj2 aj2Var, final CancellationSignal cancellationSignal, final Executor executor, final q23 q23Var) {
        ebd a = hse.a(this.context);
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = j15.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((j15) it.next()).b();
        }
        k15.a();
        lmb b = mmb.b();
        b.c = new j94[]{old.a};
        b.a = new gh9((Object) a, (byte) 23);
        b.b = false;
        b.d = (char) 1554;
        a.e(1, b.a()).addOnSuccessListener(new qt2(new rs4() { // from class: l33
            @Override // rs4
            public final Object invoke(Object obj) {
                xbc runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, q23Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 11)).addOnFailureListener(new ot((Object) this, (Object) cancellationSignal, (Object) executor, (Object) q23Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final xbc runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, q23 q23Var, Void r3) {
        Companion.getClass();
        if (!m33.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, q23Var);
        }
        return xbc.a;
    }

    private static final xbc runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, q23 q23Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new t13(q23Var, (byte) 8));
        return xbc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, q23 q23Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (m33.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, q23Var);
    }

    private static final xbc runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, q23 q23Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new kv2((Object) q23Var, (Object) exc, (byte) 20));
        return xbc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(q23 q23Var, Exception exc) {
        q23Var.B(new zi2(exc.getMessage()));
    }

    public final f15 getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    public final boolean isAvailableOnDevice(int i) {
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, i);
        boolean z = isGooglePlayServicesAvailable == 0;
        if (!z) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new ft2(isGooglePlayServicesAvailable, null, null));
        }
        return z;
    }

    public void onClearCredential(aj2 aj2Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var) {
        throw null;
    }

    @Override // t23
    public void onCreateCredential(Context context, k13 k13Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var) {
        context.getClass();
        k13Var.getClass();
        executor.getClass();
        q23Var.getClass();
        m33 m33Var = Companion;
        m33Var.getClass();
        if (m33.a(cancellationSignal)) {
            return;
        }
        if (!(k13Var instanceof c23)) {
            n1d.c("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 0;
        byte b2 = 1;
        un unVar = vn.g;
        if (isAvailableOnDevice) {
            a23 a23Var = new a23(context);
            c23 c23Var = (c23) k13Var;
            a23Var.h = cancellationSignal;
            a23Var.f = q23Var;
            a23Var.g = executor;
            m33Var.getClass();
            if (m33.a(cancellationSignal)) {
                return;
            }
            j13 j13Var = new j13("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", c23Var.a, c23Var.b, null, c23Var.d, null);
            mb4 mb4Var = new mb4(context, mb4.m, unVar, d15.c);
            lmb b3 = mmb.b();
            b3.c = new j94[]{zld.b};
            b3.a = new dcd(j13Var, (byte) 4);
            b3.d = (char) 32704;
            Task e = mb4Var.e(1, b3.a());
            e.getClass();
            e.addOnSuccessListener(new qt2(new v13(cancellationSignal, a23Var, executor, q23Var, (byte) 0), (byte) 7)).addOnFailureListener(new ot((Object) cancellationSignal, (Object) a23Var, (Object) executor, (Object) q23Var, (byte) 9));
            return;
        }
        c23 c23Var2 = (c23) k13Var;
        e33 e33Var = new e33(context);
        e33Var.h = cancellationSignal;
        e33Var.f = q23Var;
        e33Var.g = executor;
        try {
            c09 d = e33Var.d(c23Var2);
            m33Var.getClass();
            if (m33.a(cancellationSignal)) {
                return;
            }
            mb4 mb4Var2 = new mb4(context, mb4.l, unVar, new rlf((byte) 13));
            lmb b4 = mmb.b();
            b4.a = new dcd(mb4Var2, d, b);
            b4.d = (char) 5407;
            mb4Var2.e(0, b4.a()).addOnSuccessListener(new qt2(new v23(cancellationSignal, e33Var, b2), (byte) 9)).addOnFailureListener(new w72((Object) e33Var, (Object) cancellationSignal, (byte) 14));
        } catch (JSONException e2) {
            Companion.getClass();
            if (m33.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = e33Var.g;
            if (executor2 != null) {
                executor2.execute(new a33(e33Var, e2, b2));
            } else {
                us5.e("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (m33.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = e33Var.g;
            if (executor3 != null) {
                executor3.execute(new b33(e33Var, th, b2));
            } else {
                us5.e("executor");
                throw null;
            }
        }
    }

    @Override // t23
    public void onGetCredential(Context context, xv4 xv4Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var) {
        un unVar;
        yn ynVar = mb4.m;
        context.getClass();
        xv4Var.getClass();
        boolean z = xv4Var.b;
        List<s23> list = xv4Var.a;
        executor.getClass();
        q23Var.getClass();
        Companion.getClass();
        if (m33.a(cancellationSignal)) {
            return;
        }
        Iterator it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            unVar = vn.g;
            if (!hasNext) {
                Companion.getClass();
                for (s23 s23Var : list) {
                }
                if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                    Companion.getClass();
                    for (s23 s23Var2 : list) {
                    }
                    new x23(context).g(xv4Var, cancellationSignal, executor, q23Var);
                    return;
                }
                tv4 tv4Var = new tv4(context);
                tv4Var.h = cancellationSignal;
                tv4Var.f = q23Var;
                tv4Var.g = executor;
                Companion.getClass();
                if (m33.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<s23> list2 = list;
                ArrayList arrayList = new ArrayList(dm2.c(list2, 10));
                for (s23 s23Var3 : list2) {
                    arrayList.add(new r23(s23Var3.a, s23Var3.b, s23Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = tv4Var.e;
                context2.getClass();
                new mb4(context2, ynVar, unVar, d15.c).g(getCredentialRequest).addOnSuccessListener(new ou3(new v13(cancellationSignal, tv4Var, executor, q23Var, (byte) 1), (byte) 26)).addOnFailureListener(new wg(xv4Var, tv4Var, q23Var, executor, cancellationSignal));
                return;
            }
        } while (!(((s23) it.next()) instanceof zv4));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (m33.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, q23Var);
            return;
        }
        j33 j33Var = new j33(context);
        j33Var.h = cancellationSignal;
        j33Var.f = q23Var;
        j33Var.g = executor;
        Companion.getClass();
        if (m33.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (s23 s23Var4 : list) {
            if (s23Var4 instanceof zv4) {
                arrayList2.add(new r23(s23Var4.a, s23Var4.b, s23Var4.c, ((zv4) s23Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = j33Var.e;
        context3.getClass();
        new mb4(context3, ynVar, unVar, d15.c).g(getCredentialRequest2).addOnSuccessListener(new qt2(new v23(cancellationSignal, j33Var, (byte) 2), (byte) 10)).addOnFailureListener(new ou2(j33Var, cancellationSignal, executor, q23Var));
    }

    @Override // t23
    public /* bridge */ /* synthetic */ void onPrepareCredential(xv4 xv4Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var) {
        super.onPrepareCredential(xv4Var, cancellationSignal, executor, q23Var);
    }

    public void onSignalCredentialState(ona onaVar, Executor executor, q23 q23Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(f15 f15Var) {
        f15Var.getClass();
        this.googleApiAvailability = f15Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // t23
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // t23
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, ko8 ko8Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var) {
        super.onGetCredential(context, ko8Var, cancellationSignal, executor, q23Var);
    }
}
