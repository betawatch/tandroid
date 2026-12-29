// default package

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class g33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d43 b;

    public /* synthetic */ g33(d43 d43Var, byte b) {
        this.a = b;
        this.b = d43Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d43 d43Var = this.b;
        switch (b) {
            case 0:
                d43Var.r(new s23((CharSequence) null, (byte) 2));
                break;
            case 1:
                d43Var.r(new s23((CharSequence) null, (byte) 2));
                break;
            case 2:
                d43Var.onResult(null);
                break;
            case 3:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(d43Var);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(d43Var);
                break;
            case 5:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(d43Var);
                break;
            case 6:
                d43Var.onResult(null);
                break;
            case 7:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(d43Var);
                break;
            case 8:
                d43Var.onResult(null);
                break;
            case 9:
                d43Var.r(new q05("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                d43Var.r(new q05("No provider data returned.", (byte) 2));
                break;
        }
    }
}
