// default package

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class f4f {
    public static void a(int i, int i2, Intent intent, Executor executor, e43 e43Var, CancellationSignal cancellationSignal) {
        ky4 ky4Var;
        String string;
        Bundle bundle;
        boolean z = o43.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        j43 j43Var = o43.a;
        if (i2 != -1) {
            hy4 gy4Var = new gy4(pme.a(i2), (byte) 2);
            if (i2 == 0) {
                gy4Var = new ey4("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (c53.a(cancellationSignal)) {
                return;
            }
            executor.execute(new y43(e43Var, gy4Var, (byte) 2));
            return;
        }
        if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (c53.a(cancellationSignal)) {
                return;
            }
            executor.execute(new h33(e43Var, (byte) 10));
            return;
        }
        int i3 = Build.VERSION.SDK_INT;
        hy4 hy4Var = null;
        if (i3 >= 34) {
            ky4Var = u4.d(intent);
        } else {
            Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
            ky4Var = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) ? null : new ky4(kme.a(string, bundle));
        }
        if (ky4Var != null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (c53.a(cancellationSignal)) {
                return;
            }
            executor.execute(new s49(e43Var, ky4Var, (byte) 23));
            return;
        }
        if (i3 >= 34) {
            hy4Var = u4.c(intent);
        } else {
            int i4 = hy4.a;
            Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
            if (bundleExtra2 != null) {
                String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                if (string2 == null) {
                    of6.i("Bundle was missing exception type.");
                    return;
                }
                hy4Var = eke.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
            }
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (c53.a(cancellationSignal)) {
            return;
        }
        executor.execute(new y43(e43Var, hy4Var, (byte) 1));
    }
}
