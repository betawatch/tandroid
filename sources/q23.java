// default package

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class q23 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o33 b;

    public /* synthetic */ q23(o33 o33Var, byte b) {
        this.a = b;
        this.b = o33Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o33 o33Var = this.b;
        switch (b) {
            case 0:
                o33Var.a(new a23((CharSequence) null, (byte) 2));
                break;
            case 1:
                o33Var.a(new a23((CharSequence) null, (byte) 2));
                break;
            case 2:
                o33Var.onResult(null);
                break;
            case 3:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(o33Var);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(o33Var);
                break;
            case 5:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(o33Var);
                break;
            case 6:
                o33Var.onResult(null);
                break;
            case 7:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(o33Var);
                break;
            case 8:
                o33Var.onResult(null);
                break;
            case 9:
                o33Var.a(new pw4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                o33Var.a(new pw4("No provider data returned.", (byte) 2));
                break;
        }
    }
}
