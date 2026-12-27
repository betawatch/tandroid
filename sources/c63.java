// default package

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class c63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a73 b;

    public /* synthetic */ c63(a73 a73Var, byte b) {
        this.a = b;
        this.b = a73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a73 a73Var = this.b;
        switch (b) {
            case 0:
                a73Var.v(new m53((CharSequence) null, (byte) 2));
                break;
            case 1:
                a73Var.v(new m53((CharSequence) null, (byte) 2));
                break;
            case 2:
                a73Var.onResult(null);
                break;
            case 3:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(a73Var);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(a73Var);
                break;
            case 5:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(a73Var);
                break;
            case 6:
                a73Var.onResult(null);
                break;
            case 7:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(a73Var);
                break;
            case 8:
                a73Var.onResult(null);
                break;
            case 9:
                a73Var.v(new q45("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                a73Var.v(new q45("No provider data returned.", (byte) 2));
                break;
        }
    }
}
