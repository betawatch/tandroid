// default package

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class h53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e63 b;

    public /* synthetic */ h53(e63 e63Var, byte b) {
        this.a = b;
        this.b = e63Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e63 e63Var = this.b;
        switch (b) {
            case 0:
                e63Var.b(new s43((CharSequence) null, (byte) 2));
                break;
            case 1:
                e63Var.b(new s43((CharSequence) null, (byte) 2));
                break;
            case 2:
                e63Var.onResult(null);
                break;
            case 3:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(e63Var);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(e63Var);
                break;
            case 5:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(e63Var);
                break;
            case 6:
                e63Var.onResult(null);
                break;
            case 7:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(e63Var);
                break;
            case 8:
                e63Var.onResult(null);
                break;
            case 9:
                e63Var.b(new r35("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                e63Var.b(new r35("No provider data returned.", (byte) 2));
                break;
        }
    }
}
