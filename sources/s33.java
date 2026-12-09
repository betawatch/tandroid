// default package

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class s33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p43 b;

    public /* synthetic */ s33(p43 p43Var, byte b) {
        this.a = b;
        this.b = p43Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p43 p43Var = this.b;
        switch (b) {
            case 0:
                p43Var.F(new c33((CharSequence) null, (byte) 2));
                break;
            case 1:
                p43Var.F(new c33((CharSequence) null, (byte) 2));
                break;
            case 2:
                p43Var.onResult(null);
                break;
            case 3:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(p43Var);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(p43Var);
                break;
            case 5:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(p43Var);
                break;
            case 6:
                p43Var.onResult(null);
                break;
            case 7:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(p43Var);
                break;
            case 8:
                p43Var.onResult(null);
                break;
            case 9:
                p43Var.F(new zy4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                p43Var.F(new zy4("No provider data returned.", (byte) 2));
                break;
        }
    }
}
