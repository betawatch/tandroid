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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements i43 {
    public static final c53 Companion = new c53();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private s35 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = s35.e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.c(context, i);
    }

    private static final gfc onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, e43 e43Var, Boolean bool) {
        Companion.getClass();
        if (!c53.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, e43Var);
        }
        return gfc.a;
    }

    private static final gfc onClearCredential$lambda$10$lambda$9(Executor executor, e43 e43Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new h33(e43Var, (byte) 2));
        return gfc.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, e43 e43Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        zd9 zd9Var = new zd9();
        zd9Var.a = new gk2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof no) && ((no) exc).getStatusCode() == 40201) {
            zd9Var.a = new gk2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (c53.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, e43Var, zd9Var);
    }

    private static final gfc onClearCredential$lambda$14$lambda$13(Executor executor, e43 e43Var, zd9 zd9Var) {
        executor.execute(new yw2((Object) e43Var, (Object) zd9Var, (byte) 20));
        return gfc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(e43 e43Var, zd9 zd9Var) {
        e43Var.a(zd9Var.a);
    }

    private static final gfc onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, e43 e43Var, ik2 ik2Var) {
        Companion.getClass();
        if (!c53.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, e43Var);
        }
        return gfc.a;
    }

    private static final gfc onClearCredential$lambda$17$lambda$16(Executor executor, e43 e43Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new h33(e43Var, (byte) 6));
        return gfc.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, hk2 hk2Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(hk2Var, cancellationSignal, executor, e43Var);
    }

    private static final gfc onClearCredential$lambda$7(Executor executor, e43 e43Var) {
        executor.execute(new h33(e43Var, (byte) 7));
        return gfc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(e43 e43Var) {
        e43Var.a(new gk2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final gfc onCreateCredential$lambda$5(Executor executor, e43 e43Var) {
        executor.execute(new h33(e43Var, (byte) 3));
        return gfc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(e43 e43Var) {
        e43Var.a(new r23("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final gfc onGetCredential$lambda$1(Executor executor, e43 e43Var) {
        executor.execute(new h33(e43Var, (byte) 5));
        return gfc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(e43 e43Var) {
        e43Var.a(new gy4("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final gfc onGetCredential$lambda$3(Executor executor, e43 e43Var) {
        executor.execute(new h33(e43Var, (byte) 4));
        return gfc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(e43 e43Var) {
        e43Var.a(new gy4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(hk2 hk2Var, final CancellationSignal cancellationSignal, final Executor executor, final e43 e43Var) {
        afd a = kwe.a(this.context);
        byte b = 0;
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = w35.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((w35) it.next()).b();
        }
        x35.a();
        tpb b2 = upb.b();
        b2.c = new bb4[]{ppd.a};
        b2.a = new xed(a, b);
        b2.b = false;
        b2.d = (char) 1554;
        a.e(1, b2.a()).addOnSuccessListener(new dv2(new mu4() { // from class: b53
            @Override // mu4
            public final Object invoke(Object obj) {
                gfc runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, e43Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 11)).addOnFailureListener(new au((Object) this, (Object) cancellationSignal, (Object) executor, (Object) e43Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gfc runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, e43 e43Var, Void r3) {
        Companion.getClass();
        if (!c53.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, e43Var);
        }
        return gfc.a;
    }

    private static final gfc runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, e43 e43Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new h33(e43Var, (byte) 8));
        return gfc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, e43 e43Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (c53.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, e43Var);
    }

    private static final gfc runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, e43 e43Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new yw2((Object) e43Var, (Object) exc, (byte) 19));
        return gfc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(e43 e43Var, Exception exc) {
        e43Var.a(new gk2(exc.getMessage()));
    }

    public final s35 getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    public final boolean isAvailableOnDevice(int i) {
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, i);
        boolean z = isGooglePlayServicesAvailable == 0;
        if (!z) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new ru2(isGooglePlayServicesAvailable, null, null));
        }
        return z;
    }

    public void onClearCredential(hk2 hk2Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var) {
        throw null;
    }

    @Override // i43
    public void onCreateCredential(Context context, y23 y23Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var) {
        context.getClass();
        y23Var.getClass();
        executor.getClass();
        e43Var.getClass();
        c53 c53Var = Companion;
        c53Var.getClass();
        if (c53.a(cancellationSignal)) {
            return;
        }
        if (!(y23Var instanceof q33)) {
            rkc.e("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 1;
        io ioVar = jo.g;
        if (isAvailableOnDevice) {
            o33 o33Var = new o33(context);
            q33 q33Var = (q33) y23Var;
            o33Var.h = cancellationSignal;
            o33Var.f = e43Var;
            o33Var.g = executor;
            c53Var.getClass();
            if (c53.a(cancellationSignal)) {
                return;
            }
            x23 x23Var = new x23("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", q33Var.a, q33Var.b, null, q33Var.d, null);
            jd4 jd4Var = new jd4(context, jd4.m, ioVar, q35.c);
            tpb b2 = upb.b();
            b2.c = new bb4[]{bqd.b};
            b2.a = new yc9((Object) x23Var, (byte) 27);
            b2.d = (char) 32704;
            Task e = jd4Var.e(1, b2.a());
            e.getClass();
            e.addOnSuccessListener(new dv2(new j33(cancellationSignal, o33Var, executor, e43Var, (byte) 0), (byte) 7)).addOnFailureListener(new au((Object) cancellationSignal, (Object) o33Var, (Object) executor, (Object) e43Var, (byte) 9));
            return;
        }
        q33 q33Var2 = (q33) y23Var;
        t43 t43Var = new t43(context);
        t43Var.h = cancellationSignal;
        t43Var.f = e43Var;
        t43Var.g = executor;
        try {
            g39 d = t43Var.d(q33Var2);
            c53Var.getClass();
            if (c53.a(cancellationSignal)) {
                return;
            }
            jd4 jd4Var2 = new jd4(context, jd4.l, ioVar, new mpf((byte) 13));
            tpb b3 = upb.b();
            b3.a = new yc9((r35) jd4Var2, (Object) d, (byte) 23);
            b3.d = (char) 5407;
            jd4Var2.e(0, b3.a()).addOnSuccessListener(new dv2(new k43(cancellationSignal, t43Var, b), (byte) 9)).addOnFailureListener(new e92((Object) t43Var, (Object) cancellationSignal, (byte) 14));
        } catch (JSONException e2) {
            Companion.getClass();
            if (c53.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = t43Var.g;
            if (executor2 != null) {
                executor2.execute(new p43(t43Var, e2, b));
            } else {
                pv5.e("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (c53.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = t43Var.g;
            if (executor3 != null) {
                executor3.execute(new q43(t43Var, th, b));
            } else {
                pv5.e("executor");
                throw null;
            }
        }
    }

    @Override // i43
    public void onGetCredential(Context context, jy4 jy4Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var) {
        io ioVar;
        mo moVar = jd4.m;
        context.getClass();
        jy4Var.getClass();
        boolean z = jy4Var.b;
        List<h43> list = jy4Var.a;
        executor.getClass();
        e43Var.getClass();
        Companion.getClass();
        if (c53.a(cancellationSignal)) {
            return;
        }
        Iterator it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            ioVar = jo.g;
            if (!hasNext) {
                Companion.getClass();
                for (h43 h43Var : list) {
                }
                if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                    Companion.getClass();
                    for (h43 h43Var2 : list) {
                    }
                    new m43(context).g(jy4Var, cancellationSignal, executor, e43Var);
                    return;
                }
                fy4 fy4Var = new fy4(context);
                fy4Var.h = cancellationSignal;
                fy4Var.f = e43Var;
                fy4Var.g = executor;
                Companion.getClass();
                if (c53.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<h43> list2 = list;
                ArrayList arrayList = new ArrayList(ln2.c(list2, 10));
                for (h43 h43Var3 : list2) {
                    arrayList.add(new g43(h43Var3.a, h43Var3.b, h43Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = fy4Var.e;
                context2.getClass();
                new jd4(context2, moVar, ioVar, q35.c).g(getCredentialRequest).addOnSuccessListener(new iw3(new j33(cancellationSignal, fy4Var, executor, e43Var, (byte) 1), (byte) 26)).addOnFailureListener(new eh(jy4Var, fy4Var, e43Var, executor, cancellationSignal));
                return;
            }
        } while (!(((h43) it.next()) instanceof ly4));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (c53.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, e43Var);
            return;
        }
        z43 z43Var = new z43(context);
        z43Var.h = cancellationSignal;
        z43Var.f = e43Var;
        z43Var.g = executor;
        Companion.getClass();
        if (c53.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (h43 h43Var4 : list) {
            if (h43Var4 instanceof ly4) {
                arrayList2.add(new g43(h43Var4.a, h43Var4.b, h43Var4.c, ((ly4) h43Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = z43Var.e;
        context3.getClass();
        new jd4(context3, moVar, ioVar, q35.c).g(getCredentialRequest2).addOnSuccessListener(new dv2(new k43(cancellationSignal, z43Var, (byte) 2), (byte) 10)).addOnFailureListener(new bw2(z43Var, cancellationSignal, executor, e43Var));
    }

    @Override // i43
    public /* bridge */ /* synthetic */ void onPrepareCredential(jy4 jy4Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var) {
        super.onPrepareCredential(jy4Var, cancellationSignal, executor, e43Var);
    }

    public void onSignalCredentialState(tqa tqaVar, Executor executor, e43 e43Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(s35 s35Var) {
        s35Var.getClass();
        this.googleApiAvailability = s35Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // i43
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // i43
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, mr8 mr8Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var) {
        super.onGetCredential(context, mr8Var, cancellationSignal, executor, e43Var);
    }
}
