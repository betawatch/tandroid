// default package

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class i63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g73 b;

    public /* synthetic */ i63(g73 g73Var, byte b) {
        this.a = b;
        this.b = g73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g73 g73Var = this.b;
        switch (b) {
            case 0:
                g73Var.b(new s53((CharSequence) null, (byte) 2));
                break;
            case 1:
                g73Var.b(new s53((CharSequence) null, (byte) 2));
                break;
            case 2:
                g73Var.onResult(null);
                break;
            case 3:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(g73Var);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(g73Var);
                break;
            case 5:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(g73Var);
                break;
            case 6:
                g73Var.onResult(null);
                break;
            case 7:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(g73Var);
                break;
            case 8:
                g73Var.onResult(null);
                break;
            case 9:
                g73Var.b(new t45("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                g73Var.b(new t45("No provider data returned.", (byte) 2));
                break;
        }
    }
}
