// default package

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class b63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z63 b;

    public /* synthetic */ b63(z63 z63Var, byte b) {
        this.a = b;
        this.b = z63Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z63 z63Var = this.b;
        switch (b) {
            case 0:
                z63Var.v(new l53((CharSequence) null, (byte) 2));
                break;
            case 1:
                z63Var.v(new l53((CharSequence) null, (byte) 2));
                break;
            case 2:
                z63Var.onResult(null);
                break;
            case 3:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(z63Var);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(z63Var);
                break;
            case 5:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(z63Var);
                break;
            case 6:
                z63Var.onResult(null);
                break;
            case 7:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(z63Var);
                break;
            case 8:
                z63Var.onResult(null);
                break;
            case 9:
                z63Var.v(new p45("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                z63Var.v(new p45("No provider data returned.", (byte) 2));
                break;
        }
    }
}
