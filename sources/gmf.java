// default package

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class gmf {
    public static void a(int i, int i2, Intent intent, Executor executor, i73 i73Var, CancellationSignal cancellationSignal) {
        z45 z45Var;
        String string;
        Bundle bundle;
        boolean z = s73.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        n73 n73Var = s73.a;
        if (i2 != -1) {
            w45 v45Var = new v45(i5f.a(i2), (byte) 2);
            if (i2 == 0) {
                v45Var = new t45("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (f83.a(cancellationSignal)) {
                return;
            }
            executor.execute(new b83(i73Var, v45Var, (byte) 2));
            return;
        }
        if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (f83.a(cancellationSignal)) {
                return;
            }
            executor.execute(new k63(i73Var, (byte) 10));
            return;
        }
        int i3 = Build.VERSION.SDK_INT;
        w45 w45Var = null;
        if (i3 >= 34) {
            z45Var = u4.e(intent);
        } else {
            Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
            z45Var = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) ? null : new z45(b5f.a(string, bundle));
        }
        if (z45Var != null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (f83.a(cancellationSignal)) {
                return;
            }
            executor.execute(new bh9(i73Var, z45Var, (byte) 29));
            return;
        }
        if (i3 >= 34) {
            w45Var = u4.d(intent);
        } else {
            int i4 = w45.a;
            Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
            if (bundleExtra2 != null) {
                String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                if (string2 == null) {
                    wo6.j("Bundle was missing exception type.");
                    return;
                }
                w45Var = o2f.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
            }
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (f83.a(cancellationSignal)) {
            return;
        }
        executor.execute(new b83(i73Var, w45Var, (byte) 1));
    }
}
