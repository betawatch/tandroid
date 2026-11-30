// default package

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class t13 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q23 b;

    public /* synthetic */ t13(q23 q23Var, byte b) {
        this.a = b;
        this.b = q23Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q23 q23Var = this.b;
        switch (b) {
            case 0:
                q23Var.B(new e13((CharSequence) null, (byte) 2));
                break;
            case 1:
                q23Var.B(new e13((CharSequence) null, (byte) 2));
                break;
            case 2:
                q23Var.onResult(null);
                break;
            case 3:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(q23Var);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(q23Var);
                break;
            case 5:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(q23Var);
                break;
            case 6:
                q23Var.onResult(null);
                break;
            case 7:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(q23Var);
                break;
            case 8:
                q23Var.onResult(null);
                break;
            case 9:
                q23Var.B(new uv4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                q23Var.B(new uv4("No provider data returned.", (byte) 2));
                break;
        }
    }
}
