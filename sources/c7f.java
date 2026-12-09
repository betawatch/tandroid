// default package

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class c7f {
    public static void a(int i, int i2, Intent intent, Executor executor, p43 p43Var, CancellationSignal cancellationSignal) {
        dz4 dz4Var;
        String string;
        Bundle bundle;
        boolean z = y43.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        t43 t43Var = y43.a;
        if (i2 != -1) {
            az4 zy4Var = new zy4(cpe.a(i2), (byte) 2);
            if (i2 == 0) {
                zy4Var = new xy4("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (m53.a(cancellationSignal)) {
                return;
            }
            executor.execute(new i53(p43Var, zy4Var, (byte) 2));
            return;
        }
        if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (m53.a(cancellationSignal)) {
                return;
            }
            executor.execute(new s33(p43Var, (byte) 10));
            return;
        }
        int i3 = Build.VERSION.SDK_INT;
        az4 az4Var = null;
        if (i3 >= 34) {
            dz4Var = u4.d(intent);
        } else {
            Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
            dz4Var = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) ? null : new dz4(xoe.a(string, bundle));
        }
        if (dz4Var != null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (m53.a(cancellationSignal)) {
                return;
            }
            executor.execute(new hj9(p43Var, dz4Var, (byte) 11));
            return;
        }
        if (i3 >= 34) {
            az4Var = u4.c(intent);
        } else {
            int i4 = az4.a;
            Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
            if (bundleExtra2 != null) {
                String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                if (string2 == null) {
                    jh6.j("Bundle was missing exception type.");
                    return;
                }
                az4Var = rme.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
            }
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (m53.a(cancellationSignal)) {
            return;
        }
        executor.execute(new i53(p43Var, az4Var, (byte) 1));
    }
}
