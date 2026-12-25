// default package

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class alf {
    public static void a(int i, int i2, Intent intent, Executor executor, g73 g73Var, CancellationSignal cancellationSignal) {
        x45 x45Var;
        String string;
        Bundle bundle;
        boolean z = q73.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        l73 l73Var = q73.a;
        if (i2 != -1) {
            u45 t45Var = new t45(f4f.a(i2), (byte) 2);
            if (i2 == 0) {
                t45Var = new r45("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (d83.a(cancellationSignal)) {
                return;
            }
            executor.execute(new z73(g73Var, t45Var, (byte) 2));
            return;
        }
        if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (d83.a(cancellationSignal)) {
                return;
            }
            executor.execute(new i63(g73Var, (byte) 10));
            return;
        }
        int i3 = Build.VERSION.SDK_INT;
        u45 u45Var = null;
        if (i3 >= 34) {
            x45Var = u4.e(intent);
        } else {
            Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
            x45Var = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) ? null : new x45(z3f.a(string, bundle));
        }
        if (x45Var != null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (d83.a(cancellationSignal)) {
                return;
            }
            executor.execute(new jg9(g73Var, x45Var, (byte) 25));
            return;
        }
        if (i3 >= 34) {
            u45Var = u4.d(intent);
        } else {
            int i4 = u45.a;
            Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
            if (bundleExtra2 != null) {
                String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                if (string2 == null) {
                    to6.k("Bundle was missing exception type.");
                    return;
                }
                u45Var = k1f.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
            }
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (d83.a(cancellationSignal)) {
            return;
        }
        executor.execute(new z73(g73Var, u45Var, (byte) 1));
    }
}
