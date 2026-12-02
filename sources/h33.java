// default package

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class h33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e43 b;

    public /* synthetic */ h33(e43 e43Var, byte b) {
        this.a = b;
        this.b = e43Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e43 e43Var = this.b;
        switch (b) {
            case 0:
                e43Var.a(new r23((CharSequence) null, (byte) 2));
                break;
            case 1:
                e43Var.a(new r23((CharSequence) null, (byte) 2));
                break;
            case 2:
                e43Var.onResult(null);
                break;
            case 3:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(e43Var);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(e43Var);
                break;
            case 5:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(e43Var);
                break;
            case 6:
                e43Var.onResult(null);
                break;
            case 7:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(e43Var);
                break;
            case 8:
                e43Var.onResult(null);
                break;
            case 9:
                e43Var.a(new gy4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                e43Var.a(new gy4("No provider data returned.", (byte) 2));
                break;
        }
    }
}
