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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class e23 implements p13 {
    public final CredentialManager a;

    public e23(Context context) {
        context.getClass();
        this.a = (CredentialManager) context.getSystemService("credential");
    }

    @Override // p13
    public final boolean isAvailableOnDevice() {
        return Build.VERSION.SDK_INT >= 34 && this.a != null;
    }

    @Override // p13
    public final void onCreateCredential(Context context, h03 h03Var, CancellationSignal cancellationSignal, Executor executor, l13 l13Var) {
        context.getClass();
        mm9 mm9Var = (mm9) l13Var;
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            mm9Var.B(new b03("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        d23 d23Var = new d23(mm9Var, (y03) h03Var, this);
        credentialManager.getClass();
        Bundle bundle = h03Var.a;
        k5 k5Var = h03Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", k5Var.a);
        String str = k5Var.b;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, R.drawable.adx_ic_passkey));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, h03Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest build = alwaysSendAppInfoToProvider.build();
        build.getClass();
        credentialManager.createCredential(context, build, cancellationSignal, executor, d23Var);
    }

    @Override // p13
    public final void onGetCredential(Context context, jw4 jw4Var, CancellationSignal cancellationSignal, Executor executor, l13 l13Var) {
        executor.getClass();
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            l13Var.B(new gw4("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        d23 d23Var = new d23(l13Var, this);
        credentialManager.getClass();
        Bundle m = sr2.m("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        m.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", jw4Var.b);
        m.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(m);
        for (o13 o13Var : jw4Var.a) {
            builder.addCredentialOption(new CredentialOption.Builder(o13Var.a, o13Var.b, o13Var.c).setIsSystemProviderRequired(false).setAllowedProviders(o13Var.d).build());
        }
        GetCredentialRequest build = builder.build();
        build.getClass();
        credentialManager.getCredential(context, build, cancellationSignal, executor, d23Var);
    }
}
