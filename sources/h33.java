// default package

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class h33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f43 b;

    public /* synthetic */ h33(f43 f43Var, byte b) {
        this.a = b;
        this.b = f43Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f43 f43Var = this.b;
        switch (b) {
            case 0:
                f43Var.a(new r23((CharSequence) null, (byte) 2));
                break;
            case 1:
                f43Var.a(new r23((CharSequence) null, (byte) 2));
                break;
            case 2:
                f43Var.onResult(null);
                break;
            case 3:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(f43Var);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(f43Var);
                break;
            case 5:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(f43Var);
                break;
            case 6:
                f43Var.onResult(null);
                break;
            case 7:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(f43Var);
                break;
            case 8:
                f43Var.onResult(null);
                break;
            case 9:
                f43Var.a(new py4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                f43Var.a(new py4("No provider data returned.", (byte) 2));
                break;
        }
    }
}
