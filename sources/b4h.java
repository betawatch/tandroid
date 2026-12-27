// default package

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class b4h {
    public static void a(int i, int i2, Intent intent, Executor executor, z63 z63Var, CancellationSignal cancellationSignal) {
        t45 t45Var;
        String string;
        Bundle bundle;
        boolean z = i73.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        int i3 = i73.d;
        if (i2 != -1) {
            q45 p45Var = new p45(nng.a(i2), (byte) 2);
            if (i2 == 0) {
                p45Var = new n45("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (v73.a(cancellationSignal)) {
                return;
            }
            executor.execute(new r73(z63Var, p45Var, (byte) 2));
            return;
        }
        if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (v73.a(cancellationSignal)) {
                return;
            }
            executor.execute(new b63(z63Var, (byte) 10));
            return;
        }
        int i4 = Build.VERSION.SDK_INT;
        q45 q45Var = null;
        if (i4 >= 34) {
            t45Var = u4.e(intent);
        } else {
            Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
            t45Var = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) ? null : new t45(fng.a(string, bundle));
        }
        if (t45Var != null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (v73.a(cancellationSignal)) {
                return;
            }
            executor.execute(new eg9(z63Var, t45Var, (byte) 24));
            return;
        }
        if (i4 >= 34) {
            q45Var = u4.d(intent);
        } else {
            int i5 = q45.a;
            Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
            if (bundleExtra2 != null) {
                String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                if (string2 == null) {
                    no6.j("Bundle was missing exception type.");
                    return;
                }
                q45Var = qkg.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
            }
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (v73.a(cancellationSignal)) {
            return;
        }
        executor.execute(new r73(z63Var, q45Var, (byte) 1));
    }
}
