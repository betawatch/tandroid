// default package

import android.content.Context;
import android.credentials.CreateCredentialRequest;
import android.credentials.CredentialManager;
import android.credentials.CredentialOption;
import android.credentials.GetCredentialRequest;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
import java.util.concurrent.Executor;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q73 implements c73 {
    public final CredentialManager a;

    public q73(Context context) {
        context.getClass();
        this.a = (CredentialManager) context.getSystemService("credential");
    }

    @Override // c73
    public final boolean isAvailableOnDevice() {
        return Build.VERSION.SDK_INT >= 34 && this.a != null;
    }

    @Override // c73
    public final void onCreateCredential(Context context, s53 s53Var, CancellationSignal cancellationSignal, Executor executor, z63 z63Var) {
        context.getClass();
        jb5 jb5Var = (jb5) z63Var;
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            jb5Var.v(new l53("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        p73 p73Var = new p73(jb5Var, (k63) s53Var, this);
        credentialManager.getClass();
        Bundle bundle = s53Var.a;
        q53 q53Var = s53Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", q53Var.b);
        String str = q53Var.c;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, R.drawable.adx_ic_passkey));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, s53Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest build = alwaysSendAppInfoToProvider.build();
        build.getClass();
        credentialManager.createCredential(context, build, cancellationSignal, executor, p73Var);
    }

    @Override // c73
    public final void onGetCredential(Context context, s45 s45Var, CancellationSignal cancellationSignal, Executor executor, z63 z63Var) {
        executor.getClass();
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            z63Var.v(new p45("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        p73 p73Var = new p73(z63Var, this);
        credentialManager.getClass();
        Bundle m = rw2.m("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        m.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", s45Var.b);
        m.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(m);
        for (b73 b73Var : s45Var.a) {
            builder.addCredentialOption(new CredentialOption.Builder(b73Var.a, b73Var.b, b73Var.c).setIsSystemProviderRequired(false).setAllowedProviders(b73Var.d).build());
        }
        GetCredentialRequest build = builder.build();
        build.getClass();
        credentialManager.getCredential(context, build, cancellationSignal, executor, p73Var);
    }
}
