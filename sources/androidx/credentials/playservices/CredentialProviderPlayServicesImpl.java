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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements a53 {
    public static final t53 Companion = new t53();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private o65 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = o65.e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.c(context, i);
    }

    private static final emc onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, w43 w43Var, Boolean bool) {
        Companion.getClass();
        if (!t53.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, w43Var);
        }
        return emc.a;
    }

    private static final emc onClearCredential$lambda$10$lambda$9(Executor executor, w43 w43Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new z33(w43Var, (byte) 2));
        return emc.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, w43 w43Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        mj9 mj9Var = new mj9();
        mj9Var.a = new bl2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof bp) && ((bp) exc).getStatusCode() == 40201) {
            mj9Var.a = new bl2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (t53.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, w43Var, mj9Var);
    }

    private static final emc onClearCredential$lambda$14$lambda$13(Executor executor, w43 w43Var, mj9 mj9Var) {
        executor.execute(new qy2((Object) w43Var, (Object) mj9Var, (byte) 19));
        return emc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(w43 w43Var, mj9 mj9Var) {
        w43Var.b(mj9Var.a);
    }

    private static final emc onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, w43 w43Var, dl2 dl2Var) {
        Companion.getClass();
        if (!t53.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, w43Var);
        }
        return emc.a;
    }

    private static final emc onClearCredential$lambda$17$lambda$16(Executor executor, w43 w43Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new z33(w43Var, (byte) 6));
        return emc.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, cl2 cl2Var, CancellationSignal cancellationSignal, Executor executor, w43 w43Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(cl2Var, cancellationSignal, executor, w43Var);
    }

    private static final emc onClearCredential$lambda$7(Executor executor, w43 w43Var) {
        executor.execute(new z33(w43Var, (byte) 7));
        return emc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(w43 w43Var) {
        w43Var.b(new bl2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final emc onCreateCredential$lambda$5(Executor executor, w43 w43Var) {
        executor.execute(new z33(w43Var, (byte) 3));
        return emc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(w43 w43Var) {
        w43Var.b(new k33("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final emc onGetCredential$lambda$1(Executor executor, w43 w43Var) {
        executor.execute(new z33(w43Var, (byte) 5));
        return emc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(w43 w43Var) {
        w43Var.b(new uz4("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final emc onGetCredential$lambda$3(Executor executor, w43 w43Var) {
        executor.execute(new z33(w43Var, (byte) 4));
        return emc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(w43 w43Var) {
        w43Var.b(new uz4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(cl2 cl2Var, final CancellationSignal cancellationSignal, final Executor executor, final w43 w43Var) {
        umd a = f4f.a(this.context);
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = s65.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((s65) it.next()).b();
        }
        t65.a();
        kwb b = lwb.b();
        b.c = new vb4[]{gxd.a};
        b.a = new oq9((Object) a, (byte) 18);
        b.b = false;
        b.d = (char) 1554;
        a.e(1, b.a()).addOnSuccessListener(new uv2(new aw4() { // from class: s53
            @Override // aw4
            public final Object invoke(Object obj) {
                emc runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, w43Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 11)).addOnFailureListener(new mu((Object) this, (Object) cancellationSignal, (Object) executor, (Object) w43Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final emc runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, w43 w43Var, Void r3) {
        Companion.getClass();
        if (!t53.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, w43Var);
        }
        return emc.a;
    }

    private static final emc runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, w43 w43Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new z33(w43Var, (byte) 8));
        return emc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, w43 w43Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (t53.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, w43Var);
    }

    private static final emc runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, w43 w43Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new qy2((Object) w43Var, (Object) exc, (byte) 18));
        return emc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(w43 w43Var, Exception exc) {
        w43Var.b(new bl2(exc.getMessage()));
    }

    public final o65 getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    public final boolean isAvailableOnDevice(int i) {
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, i);
        boolean z = isGooglePlayServicesAvailable == 0;
        if (!z) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new kv2(isGooglePlayServicesAvailable, null, null));
        }
        return z;
    }

    public void onClearCredential(cl2 cl2Var, CancellationSignal cancellationSignal, Executor executor, w43 w43Var) {
        throw null;
    }

    @Override // a53
    public void onCreateCredential(Context context, q33 q33Var, CancellationSignal cancellationSignal, Executor executor, w43 w43Var) {
        context.getClass();
        q33Var.getClass();
        executor.getClass();
        w43Var.getClass();
        t53 t53Var = Companion;
        t53Var.getClass();
        if (t53.a(cancellationSignal)) {
            return;
        }
        if (!(q33Var instanceof i43)) {
            xhc.g("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 9;
        byte b2 = 1;
        wo woVar = xo.g;
        if (isAvailableOnDevice) {
            g43 g43Var = new g43(context);
            i43 i43Var = (i43) q33Var;
            g43Var.h = cancellationSignal;
            g43Var.f = w43Var;
            g43Var.g = executor;
            t53Var.getClass();
            if (t53.a(cancellationSignal)) {
                return;
            }
            p33 p33Var = new p33("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", i43Var.a, i43Var.b, null, i43Var.d, null);
            ne4 ne4Var = new ne4(context, ne4.m, woVar, m65.c);
            kwb b3 = lwb.b();
            b3.c = new vb4[]{uxd.b};
            b3.a = new dgd(p33Var, b);
            b3.d = (char) 32704;
            Task e = ne4Var.e(1, b3.a());
            e.getClass();
            e.addOnSuccessListener(new uv2(new b43(cancellationSignal, g43Var, executor, w43Var, (byte) 0), (byte) 7)).addOnFailureListener(new mu((Object) cancellationSignal, (Object) g43Var, (Object) executor, (Object) w43Var, (byte) 9));
            return;
        }
        i43 i43Var2 = (i43) q33Var;
        l53 l53Var = new l53(context);
        l53Var.h = cancellationSignal;
        l53Var.f = w43Var;
        l53Var.g = executor;
        try {
            x89 d = l53Var.d(i43Var2);
            t53Var.getClass();
            if (t53.a(cancellationSignal)) {
                return;
            }
            ne4 ne4Var2 = new ne4(context, ne4.l, woVar, new gxf((byte) 13));
            kwb b4 = lwb.b();
            b4.a = new dgd(ne4Var2, d, (byte) 4);
            b4.d = (char) 5407;
            ne4Var2.e(0, b4.a()).addOnSuccessListener(new uv2(new c53(cancellationSignal, l53Var, b2), b)).addOnFailureListener(new g92((Object) l53Var, (Object) cancellationSignal, (byte) 14));
        } catch (JSONException e2) {
            Companion.getClass();
            if (t53.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = l53Var.g;
            if (executor2 != null) {
                executor2.execute(new h53(l53Var, e2, b2));
            } else {
                ry5.e("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (t53.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = l53Var.g;
            if (executor3 != null) {
                executor3.execute(new i53(l53Var, th, b2));
            } else {
                ry5.e("executor");
                throw null;
            }
        }
    }

    @Override // a53
    public void onGetCredential(Context context, xz4 xz4Var, CancellationSignal cancellationSignal, Executor executor, w43 w43Var) {
        wo woVar;
        ap apVar = ne4.m;
        context.getClass();
        xz4Var.getClass();
        boolean z = xz4Var.b;
        List<z43> list = xz4Var.a;
        executor.getClass();
        w43Var.getClass();
        Companion.getClass();
        if (t53.a(cancellationSignal)) {
            return;
        }
        Iterator it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            woVar = xo.g;
            if (!hasNext) {
                Companion.getClass();
                for (z43 z43Var : list) {
                }
                if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                    Companion.getClass();
                    for (z43 z43Var2 : list) {
                    }
                    new e53(context).g(xz4Var, cancellationSignal, executor, w43Var);
                    return;
                }
                tz4 tz4Var = new tz4(context);
                tz4Var.h = cancellationSignal;
                tz4Var.f = w43Var;
                tz4Var.g = executor;
                Companion.getClass();
                if (t53.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<z43> list2 = list;
                ArrayList arrayList = new ArrayList(eo2.c(list2, 10));
                for (z43 z43Var3 : list2) {
                    arrayList.add(new y43(z43Var3.a, z43Var3.b, z43Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = tz4Var.e;
                context2.getClass();
                new ne4(context2, apVar, woVar, m65.c).g(getCredentialRequest).addOnSuccessListener(new dx3(new b43(cancellationSignal, tz4Var, executor, w43Var, (byte) 1), (byte) 27)).addOnFailureListener(new rh(xz4Var, tz4Var, w43Var, executor, cancellationSignal));
                return;
            }
        } while (!(((z43) it.next()) instanceof zz4));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (t53.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, w43Var);
            return;
        }
        q53 q53Var = new q53(context);
        q53Var.h = cancellationSignal;
        q53Var.f = w43Var;
        q53Var.g = executor;
        Companion.getClass();
        if (t53.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (z43 z43Var4 : list) {
            if (z43Var4 instanceof zz4) {
                arrayList2.add(new y43(z43Var4.a, z43Var4.b, z43Var4.c, ((zz4) z43Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = q53Var.e;
        context3.getClass();
        new ne4(context3, apVar, woVar, m65.c).g(getCredentialRequest2).addOnSuccessListener(new uv2(new c53(cancellationSignal, q53Var, (byte) 2), (byte) 10)).addOnFailureListener(new tw2(q53Var, cancellationSignal, executor, w43Var));
    }

    @Override // a53
    public /* bridge */ /* synthetic */ void onPrepareCredential(xz4 xz4Var, CancellationSignal cancellationSignal, Executor executor, w43 w43Var) {
        super.onPrepareCredential(xz4Var, cancellationSignal, executor, w43Var);
    }

    public void onSignalCredentialState(hwa hwaVar, Executor executor, w43 w43Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(o65 o65Var) {
        o65Var.getClass();
        this.googleApiAvailability = o65Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // a53
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // a53
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, vw8 vw8Var, CancellationSignal cancellationSignal, Executor executor, w43 w43Var) {
        super.onGetCredential(context, vw8Var, cancellationSignal, executor, w43Var);
    }
}
