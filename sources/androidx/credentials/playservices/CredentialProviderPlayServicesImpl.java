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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements p13 {
    public static final j23 Companion = new j23();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private e35 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = e35.e;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.c(context, i);
    }

    private static final egf onClearCredential$lambda$10(CancellationSignal cancellationSignal, Executor executor, l13 l13Var, Boolean bool) {
        Companion.getClass();
        if (!j23.a(cancellationSignal)) {
            onClearCredential$lambda$10$lambda$9(executor, l13Var);
        }
        return egf.a;
    }

    private static final egf onClearCredential$lambda$10$lambda$9(Executor executor, l13 l13Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new p03(l13Var, (byte) 2));
        return egf.a;
    }

    private static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, Executor executor, l13 l13Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        j99 j99Var = new j99();
        j99Var.a = new ei2("Clear restore credential failed for unknown reason.");
        if ((exc instanceof pp) && ((pp) exc).getStatusCode() == 40201) {
            j99Var.a = new ei2("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (j23.a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$14$lambda$13(executor, l13Var, j99Var);
    }

    private static final egf onClearCredential$lambda$14$lambda$13(Executor executor, l13 l13Var, j99 j99Var) {
        executor.execute(new mu2((Object) l13Var, (Object) j99Var, (byte) 21));
        return egf.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(l13 l13Var, j99 j99Var) {
        l13Var.B(j99Var.a);
    }

    private static final egf onClearCredential$lambda$17(CancellationSignal cancellationSignal, Executor executor, l13 l13Var, gi2 gi2Var) {
        Companion.getClass();
        if (!j23.a(cancellationSignal)) {
            onClearCredential$lambda$17$lambda$16(executor, l13Var);
        }
        return egf.a;
    }

    private static final egf onClearCredential$lambda$17$lambda$16(Executor executor, l13 l13Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new p03(l13Var, (byte) 6));
        return egf.a;
    }

    private static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, fi2 fi2Var, CancellationSignal cancellationSignal, Executor executor, l13 l13Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(fi2Var, cancellationSignal, executor, l13Var);
    }

    private static final egf onClearCredential$lambda$7(Executor executor, l13 l13Var) {
        executor.execute(new p03(l13Var, (byte) 7));
        return egf.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(l13 l13Var) {
        l13Var.B(new ei2("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final egf onCreateCredential$lambda$5(Executor executor, l13 l13Var) {
        executor.execute(new p03(l13Var, (byte) 3));
        return egf.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(l13 l13Var) {
        l13Var.B(new b03("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private static final egf onGetCredential$lambda$1(Executor executor, l13 l13Var) {
        executor.execute(new p03(l13Var, (byte) 5));
        return egf.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(l13 l13Var) {
        l13Var.B(new gw4("this device requires a Google Play Services update for the given feature to be supported", (byte) 1));
    }

    private static final egf onGetCredential$lambda$3(Executor executor, l13 l13Var) {
        executor.execute(new p03(l13Var, (byte) 4));
        return egf.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(l13 l13Var) {
        l13Var.B(new gw4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
    }

    private final void runFallbackClearCredFlow(fi2 fi2Var, final CancellationSignal cancellationSignal, final Executor executor, final l13 l13Var) {
        ghg a = u0i.a(this.context);
        a.a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = i35.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((i35) it.next()).b();
        }
        j35.a();
        bre b = cre.b();
        b.c = new a94[]{qrg.a};
        b.a = new pcb(a, (byte) 10);
        b.b = false;
        b.d = (char) 1554;
        a.e(1, b.a()).addOnSuccessListener(new ql2(new ns4() { // from class: i23
            @Override // ns4
            public final Object invoke(Object obj) {
                egf runFallbackClearCredFlow$lambda$22;
                runFallbackClearCredFlow$lambda$22 = CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, l13Var, (Void) obj);
                return runFallbackClearCredFlow$lambda$22;
            }
        }, (byte) 12)).addOnFailureListener(new zu((Object) this, (Object) cancellationSignal, (Object) executor, (Object) l13Var, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final egf runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, Executor executor, l13 l13Var, Void r3) {
        Companion.getClass();
        if (!j23.a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$22$lambda$21(executor, l13Var);
        }
        return egf.a;
    }

    private static final egf runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, l13 l13Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new p03(l13Var, (byte) 8));
        return egf.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, l13 l13Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (j23.a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(exc, executor, l13Var);
    }

    private static final egf runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(Exception exc, Executor executor, l13 l13Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new mu2((Object) l13Var, (Object) exc, (byte) 20));
        return egf.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(l13 l13Var, Exception exc) {
        l13Var.B(new ei2(exc.getMessage()));
    }

    public final e35 getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    public final boolean isAvailableOnDevice(int i) {
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, i);
        boolean z = isGooglePlayServicesAvailable == 0;
        if (!z) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new ks2(isGooglePlayServicesAvailable, null, null));
        }
        return z;
    }

    public void onClearCredential(fi2 fi2Var, CancellationSignal cancellationSignal, Executor executor, l13 l13Var) {
        throw null;
    }

    @Override // p13
    public void onCreateCredential(Context context, h03 h03Var, CancellationSignal cancellationSignal, Executor executor, l13 l13Var) {
        context.getClass();
        h03Var.getClass();
        executor.getClass();
        l13Var.getClass();
        j23 j23Var = Companion;
        j23Var.getClass();
        if (j23.a(cancellationSignal)) {
            return;
        }
        if (!(h03Var instanceof y03)) {
            o4g.c("Create Credential request is unsupported, not password or publickeycredential");
            return;
        }
        boolean isAvailableOnDevice = isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION);
        byte b = 1;
        kp kpVar = lp.g;
        if (isAvailableOnDevice) {
            w03 w03Var = new w03(context);
            y03 y03Var = (y03) h03Var;
            w03Var.h = cancellationSignal;
            w03Var.f = l13Var;
            w03Var.g = executor;
            j23Var.getClass();
            if (j23.a(cancellationSignal)) {
                return;
            }
            g03 g03Var = new g03("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", y03Var.a, y03Var.b, null, y03Var.d, null);
            mb4 mb4Var = new mb4(context, mb4.m, kpVar, c35.c);
            bre b2 = cre.b();
            b2.c = new a94[]{wug.b};
            b2.a = new cla(g03Var, (byte) 22);
            b2.d = (char) 32704;
            Task e = mb4Var.e(1, b2.a());
            e.getClass();
            e.addOnSuccessListener(new ql2(new r03(cancellationSignal, w03Var, executor, l13Var, (byte) 0), (byte) 8)).addOnFailureListener(new zu((Object) cancellationSignal, (Object) w03Var, (Object) executor, (Object) l13Var, (byte) 9));
            return;
        }
        y03 y03Var2 = (y03) h03Var;
        a23 a23Var = new a23(context);
        a23Var.h = cancellationSignal;
        a23Var.f = l13Var;
        a23Var.g = executor;
        try {
            lz8 d = a23Var.d(y03Var2);
            j23Var.getClass();
            if (j23.a(cancellationSignal)) {
                return;
            }
            byte b3 = 14;
            mb4 mb4Var2 = new mb4(context, mb4.l, kpVar, new cj2(b3));
            bre b4 = cre.b();
            b4.a = new cla(mb4Var2, d, (byte) 17);
            b4.d = (char) 5407;
            mb4Var2.e(0, b4.a()).addOnSuccessListener(new ql2(new r13(cancellationSignal, a23Var, b), (byte) 10)).addOnFailureListener(new i72(a23Var, cancellationSignal, b3));
        } catch (JSONException e2) {
            Companion.getClass();
            if (j23.a(cancellationSignal)) {
                return;
            }
            Executor executor2 = a23Var.g;
            if (executor2 != null) {
                executor2.execute(new w13(a23Var, e2, b));
            } else {
                mt5.e("executor");
                throw null;
            }
        } catch (Throwable th) {
            Companion.getClass();
            if (j23.a(cancellationSignal)) {
                return;
            }
            Executor executor3 = a23Var.g;
            if (executor3 != null) {
                executor3.execute(new x13(a23Var, th, b));
            } else {
                mt5.e("executor");
                throw null;
            }
        }
    }

    @Override // p13
    public void onGetCredential(Context context, jw4 jw4Var, CancellationSignal cancellationSignal, Executor executor, l13 l13Var) {
        kp kpVar;
        op opVar = mb4.m;
        context.getClass();
        jw4Var.getClass();
        boolean z = jw4Var.b;
        List<o13> list = jw4Var.a;
        executor.getClass();
        l13Var.getClass();
        Companion.getClass();
        if (j23.a(cancellationSignal)) {
            return;
        }
        Iterator it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            kpVar = lp.g;
            if (!hasNext) {
                Companion.getClass();
                for (o13 o13Var : list) {
                }
                if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                    Companion.getClass();
                    for (o13 o13Var2 : list) {
                    }
                    new t13(context).g(jw4Var, cancellationSignal, executor, l13Var);
                    return;
                }
                fw4 fw4Var = new fw4(context);
                fw4Var.h = cancellationSignal;
                fw4Var.f = l13Var;
                fw4Var.g = executor;
                Companion.getClass();
                if (j23.a(cancellationSignal)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
                bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
                List<o13> list2 = list;
                ArrayList arrayList = new ArrayList(fl2.c(list2, 10));
                for (o13 o13Var3 : list2) {
                    arrayList.add(new n13(o13Var3.a, o13Var3.b, o13Var3.c, "", "", ""));
                }
                GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
                Context context2 = fw4Var.e;
                context2.getClass();
                new mb4(context2, opVar, kpVar, c35.c).g(getCredentialRequest).addOnSuccessListener(new ur3((Object) new r03(cancellationSignal, fw4Var, executor, l13Var, (byte) 1), (byte) 29)).addOnFailureListener(new ti(jw4Var, fw4Var, l13Var, executor, cancellationSignal));
                return;
            }
        } while (!(((o13) it.next()) instanceof lw4));
        if (!isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
            Companion.getClass();
            if (j23.a(cancellationSignal)) {
                return;
            }
            onGetCredential$lambda$1(executor, l13Var);
            return;
        }
        g23 g23Var = new g23(context);
        g23Var.h = cancellationSignal;
        g23Var.f = l13Var;
        g23Var.g = executor;
        Companion.getClass();
        if (j23.a(cancellationSignal)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (o13 o13Var4 : list) {
            if (o13Var4 instanceof lw4) {
                arrayList2.add(new n13(o13Var4.a, o13Var4.b, o13Var4.c, ((lw4) o13Var4).e, "", ""));
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest getCredentialRequest2 = new GetCredentialRequest(arrayList2, bundle2, null, new ResultReceiver(null));
        Context context3 = g23Var.e;
        context3.getClass();
        new mb4(context3, opVar, kpVar, c35.c).g(getCredentialRequest2).addOnSuccessListener(new ql2(new r13(cancellationSignal, g23Var, (byte) 2), (byte) 11)).addOnFailureListener(new st2(g23Var, cancellationSignal, executor, l13Var));
    }

    @Override // p13
    public /* bridge */ /* synthetic */ void onPrepareCredential(jw4 jw4Var, CancellationSignal cancellationSignal, Executor executor, l13 l13Var) {
        super.onPrepareCredential(jw4Var, cancellationSignal, executor, l13Var);
    }

    public void onSignalCredentialState(xia xiaVar, Executor executor, l13 l13Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(e35 e35Var) {
        e35Var.getClass();
        this.googleApiAvailability = e35Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // p13
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    @Override // p13
    public /* bridge */ /* synthetic */ void onGetCredential(Context context, jo8 jo8Var, CancellationSignal cancellationSignal, Executor executor, l13 l13Var) {
        super.onGetCredential(context, jo8Var, cancellationSignal, executor, l13Var);
    }
}
