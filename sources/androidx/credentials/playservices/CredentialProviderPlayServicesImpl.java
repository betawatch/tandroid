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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements i63 {
    public static final b73 Companion = new b73();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private ua5 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = ua5.e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.c(context, i);
    }

    private static final fsc onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, e63 e63Var, Boolean bool) {
        Companion.getClass();
        if (!b73.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, e63Var);
        }
        return fsc.a;
    }

    private static final fsc onClearCredential$lambda$10$lambda$9(Executor executor, e63 e63Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new h53(e63Var, (byte) 2));
        return fsc.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, e63 e63Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        mo9 mo9Var = new mo9();
        mo9Var.a = new em2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof cp) && ((cp) exc).getStatusCode() == 40201) {
            mo9Var.a = new em2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (b73.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, e63Var, mo9Var);
    }

    private static final fsc onClearCredential$lambda$14$lambda$13(Executor executor, e63 e63Var, mo9 mo9Var) {
        executor.execute(new xy2((Object) e63Var, (Object) mo9Var, (byte) 20));
        return fsc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(e63 e63Var, mo9 mo9Var) {
        e63Var.b(mo9Var.a);
    }

    private static final fsc onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, e63 e63Var, gm2 gm2Var) {
        Companion.getClass();
        if (!b73.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, e63Var);
        }
        return fsc.a;
    }

    private static final fsc onClearCredential$lambda$17$lambda$16(Executor executor, e63 e63Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new h53(e63Var, (byte) 6));
        return fsc.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, fm2 fm2Var, CancellationSignal cancellationSignal, Executor executor, e63 e63Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(fm2Var, cancellationSignal, executor, e63Var);
    }

    private static final fsc onClearCredential$lambda$7(Executor executor, e63 e63Var) {
        executor.execute(new h53(e63Var, (byte) 7));
        return fsc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(e63 e63Var) {
        e63Var.b(new em2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final fsc onCreateCredential$lambda$5(Executor executor, e63 e63Var) {
        executor.execute(new h53(e63Var, (byte) 3));
        return fsc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(e63 e63Var) {
        e63Var.b(new s43("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final fsc onGetCredential$lambda$1(Executor executor, e63 e63Var) {
        executor.execute(new h53(e63Var, (byte) 5));
        return fsc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(e63 e63Var) {
        e63Var.b(new r35("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final fsc onGetCredential$lambda$3(Executor executor, e63 e63Var) {
        executor.execute(new h53(e63Var, (byte) 4));
        return fsc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(e63 e63Var) {
        e63Var.b(new r35("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(fm2 fm2Var, final CancellationSignal cancellationSignal, final Executor executor, final e63 e63Var) {
        aud a = nbf.a(this.context);
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = ya5.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((ya5) it.next()).b();
        }
        za5.a();
        e2c b = f2c.b();
        b.c = new lf4[]{h4e.a};
        b.a = new pf9((Object) a, (byte) 24);
        b.b = false;
        b.d = (char) 1554;
        a.e(1, b.a()).addOnSuccessListener(new lz2(new xz4() { // from class: a73
            @Override // xz4
            public final Object invoke(Object obj) {
                fsc runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, e63Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 9)).addOnFailureListener(new ou((Object) this, (Object) cancellationSignal, (Object) executor, (Object) e63Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fsc runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, e63 e63Var, Void r3) {
        Companion.getClass();
        if (!b73.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, e63Var);
        }
        return fsc.a;
    }

    private static final fsc runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, e63 e63Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new h53(e63Var, (byte) 8));
        return fsc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, e63 e63Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (b73.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, e63Var);
    }

    private static final fsc runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, e63 e63Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new xy2((Object) e63Var, (Object) exc, (byte) 19));
        return fsc.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(e63 e63Var, Exception exc) {
        e63Var.b(new em2(exc.getMessage()));
    }

    public final ua5 getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    public final boolean isAvailableOnDevice(int i) {
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, i);
        boolean z = isGooglePlayServicesAvailable == 0;
        if (!z) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new sw2(isGooglePlayServicesAvailable, null, null));
        }
        return z;
    }

    public void onClearCredential(fm2 fm2Var, CancellationSignal cancellationSignal, Executor executor, e63 e63Var) {
        throw null;
    }

    @Override // i63
    public void onCreateCredential(Context context, y43 y43Var, CancellationSignal cancellationSignal, Executor executor, e63 e63Var) {
        context.getClass();
        y43Var.getClass();
        executor.getClass();
        e63Var.getClass();
        b73 b73Var = Companion;
        b73Var.getClass();
        if (b73.a(cancellationSignal)) {
            return;
        }
        if (!(y43Var instanceof q53)) {
            nhc.i("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 1;
        xo xoVar = yo.g;
        if (isAvailableOnDevice) {
            o53 o53Var = new o53(context);
            q53 q53Var = (q53) y43Var;
            o53Var.h = cancellationSignal;
            o53Var.f = e63Var;
            o53Var.g = executor;
            b73Var.getClass();
            if (b73.a(cancellationSignal)) {
                return;
            }
            x43 x43Var = new x43("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", q53Var.a, q53Var.b, null, q53Var.d, null);
            di4 di4Var = new di4(context, di4.m, xoVar, sa5.c);
            e2c b2 = f2c.b();
            b2.c = new lf4[]{y4e.b};
            b2.a = new d99((Object) x43Var, (byte) 29);
            b2.d = (char) 32704;
            Task e = di4Var.e(1, b2.a());
            e.getClass();
            e.addOnSuccessListener(new lz2(new j53(cancellationSignal, o53Var, executor, e63Var, (byte) 0), (byte) 5)).addOnFailureListener(new ou((Object) cancellationSignal, (Object) o53Var, (Object) executor, (Object) e63Var, (byte) 9));
            return;
        }
        q53 q53Var2 = (q53) y43Var;
        t63 t63Var = new t63(context);
        t63Var.h = cancellationSignal;
        t63Var.f = e63Var;
        t63Var.g = executor;
        try {
            vd9 d = t63Var.d(q53Var2);
            b73Var.getClass();
            if (b73.a(cancellationSignal)) {
                return;
            }
            byte b3 = 14;
            di4 di4Var2 = new di4(context, di4.l, xoVar, new en2(b3));
            e2c b4 = f2c.b();
            b4.a = new d99(di4Var2, d);
            b4.d = (char) 5407;
            di4Var2.e(0, b4.a()).addOnSuccessListener(new lz2(new k63(cancellationSignal, t63Var, b), (byte) 7)).addOnFailureListener(new oa2(t63Var, cancellationSignal, b3));
        } catch (JSONException e2) {
            Companion.getClass();
            if (b73.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = t63Var.g;
            if (executor2 != null) {
                executor2.execute(new p63(t63Var, e2, b));
            } else {
                j36.e("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (b73.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = t63Var.g;
            if (executor3 != null) {
                executor3.execute(new q63(t63Var, th, b));
            } else {
                j36.e("executor");
                throw null;
            }
        }
    }

    @Override // i63
    public void onGetCredential(Context context, u35 u35Var, CancellationSignal cancellationSignal, Executor executor, e63 e63Var) {
        xo xoVar;
        bp bpVar = di4.m;
        context.getClass();
        u35Var.getClass();
        boolean z = u35Var.b;
        List<h63> list = u35Var.a;
        executor.getClass();
        e63Var.getClass();
        Companion.getClass();
        if (b73.a(cancellationSignal)) {
            return;
        }
        Iterator it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            xoVar = yo.g;
            if (!hasNext) {
                Companion.getClass();
                for (h63 h63Var : list) {
                }
                if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                    Companion.getClass();
                    for (h63 h63Var2 : list) {
                    }
                    new m63(context).g(u35Var, cancellationSignal, executor, e63Var);
                    return;
                }
                q35 q35Var = new q35(context);
                q35Var.h = cancellationSignal;
                q35Var.f = e63Var;
                q35Var.g = executor;
                Companion.getClass();
                if (b73.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<h63> list2 = list;
                ArrayList arrayList = new ArrayList(jp2.c(list2, 10));
                for (h63 h63Var3 : list2) {
                    arrayList.add(new g63(h63Var3.a, h63Var3.b, h63Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = q35Var.e;
                context2.getClass();
                new di4(context2, bpVar, xoVar, sa5.c).g(getCredentialRequest).addOnSuccessListener(new b04((Object) new j53(cancellationSignal, q35Var, executor, e63Var, (byte) 1), (byte) 26)).addOnFailureListener(new sh(u35Var, q35Var, e63Var, executor, cancellationSignal));
                return;
            }
        } while (!(((h63) it.next()) instanceof w35));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (b73.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, e63Var);
            return;
        }
        y63 y63Var = new y63(context);
        y63Var.h = cancellationSignal;
        y63Var.f = e63Var;
        y63Var.g = executor;
        Companion.getClass();
        if (b73.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (h63 h63Var4 : list) {
            if (h63Var4 instanceof w35) {
                arrayList2.add(new g63(h63Var4.a, h63Var4.b, h63Var4.c, ((w35) h63Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = y63Var.e;
        context3.getClass();
        new di4(context3, bpVar, xoVar, sa5.c).g(getCredentialRequest2).addOnSuccessListener(new lz2(new k63(cancellationSignal, y63Var, (byte) 2), (byte) 8)).addOnFailureListener(new by2(y63Var, cancellationSignal, executor, e63Var));
    }

    @Override // i63
    public /* bridge */ /* synthetic */ void onPrepareCredential(u35 u35Var, CancellationSignal cancellationSignal, Executor executor, e63 e63Var) {
        super.onPrepareCredential(u35Var, cancellationSignal, executor, e63Var);
    }

    public void onSignalCredentialState(k2b k2bVar, Executor executor, e63 e63Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(ua5 ua5Var) {
        ua5Var.getClass();
        this.googleApiAvailability = ua5Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // i63
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // i63
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, w19 w19Var, CancellationSignal cancellationSignal, Executor executor, e63 e63Var) {
        super.onGetCredential(context, w19Var, cancellationSignal, executor, e63Var);
    }
}
