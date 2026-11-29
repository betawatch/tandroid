// default package

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class r0f {
    public static void a(int i, int i2, Intent intent, Executor executor, o33 o33Var, CancellationSignal cancellationSignal) {
        tw4 tw4Var;
        String string;
        Bundle bundle;
        boolean z = x33.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        s33 s33Var = x33.a;
        if (i2 != -1) {
            qw4 pw4Var = new pw4(rie.a(i2), (byte) 2);
            if (i2 == 0) {
                pw4Var = new nw4("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (k43.a(cancellationSignal)) {
                return;
            }
            executor.execute(new g43(o33Var, pw4Var, (byte) 2));
            return;
        }
        if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (k43.a(cancellationSignal)) {
                return;
            }
            executor.execute(new q23(o33Var, (byte) 10));
            return;
        }
        int i3 = Build.VERSION.SDK_INT;
        qw4 qw4Var = null;
        if (i3 >= 34) {
            tw4Var = u4.d(intent);
        } else {
            Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
            tw4Var = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) ? null : new tw4(lie.a(string, bundle));
        }
        if (tw4Var != null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (k43.a(cancellationSignal)) {
                return;
            }
            executor.execute(new d29(o33Var, tw4Var, (byte) 19));
            return;
        }
        if (i3 >= 34) {
            qw4Var = u4.c(intent);
        } else {
            int i4 = qw4.a;
            Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
            if (bundleExtra2 != null) {
                String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                if (string2 == null) {
                    no5.i("Bundle was missing exception type.");
                    return;
                }
                qw4Var = k2e.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
            }
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (k43.a(cancellationSignal)) {
            return;
        }
        executor.execute(new g43(o33Var, qw4Var, (byte) 1));
    }
}
