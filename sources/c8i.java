// default package

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class c8i {
    public static void a(int i, int i2, Intent intent, Executor executor, l13 l13Var, CancellationSignal cancellationSignal) {
        kw4 kw4Var;
        String string;
        Bundle bundle;
        boolean z = v13.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        int i3 = v13.d;
        if (i2 != -1) {
            hw4 gw4Var = new gw4(nrh.a(i2), (byte) 2);
            if (i2 == 0) {
                gw4Var = new ew4("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (j23.a(cancellationSignal)) {
                return;
            }
            executor.execute(new f23(l13Var, gw4Var, (byte) 2));
            return;
        }
        if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (j23.a(cancellationSignal)) {
                return;
            }
            executor.execute(new p03(l13Var, (byte) 10));
            return;
        }
        int i4 = Build.VERSION.SDK_INT;
        hw4 hw4Var = null;
        if (i4 >= 34) {
            kw4Var = w4.g(intent);
        } else {
            Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
            kw4Var = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) ? null : new kw4(mrh.a(string, bundle));
        }
        if (kw4Var != null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (j23.a(cancellationSignal)) {
                return;
            }
            executor.execute(new u09(l13Var, kw4Var, (byte) 29));
            return;
        }
        if (i4 >= 34) {
            hw4Var = w4.f(intent);
        } else {
            int i5 = hw4.a;
            Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
            if (bundleExtra2 != null) {
                String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                if (string2 == null) {
                    ld6.l("Bundle was missing exception type.");
                    return;
                }
                hw4Var = kqh.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
            }
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (j23.a(cancellationSignal)) {
            return;
        }
        executor.execute(new f23(l13Var, hw4Var, (byte) 1));
    }
}
