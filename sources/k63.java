// default package

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class k63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i73 b;

    public /* synthetic */ k63(i73 i73Var, byte b) {
        this.a = b;
        this.b = i73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i73 i73Var = this.b;
        switch (b) {
            case 0:
                i73Var.b(new u53((CharSequence) null, (byte) 2));
                break;
            case 1:
                i73Var.b(new u53((CharSequence) null, (byte) 2));
                break;
            case 2:
                i73Var.onResult(null);
                break;
            case 3:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(i73Var);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(i73Var);
                break;
            case 5:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(i73Var);
                break;
            case 6:
                i73Var.onResult(null);
                break;
            case 7:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(i73Var);
                break;
            case 8:
                i73Var.onResult(null);
                break;
            case 9:
                i73Var.b(new v45("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                i73Var.b(new v45("No provider data returned.", (byte) 2));
                break;
        }
    }
}
