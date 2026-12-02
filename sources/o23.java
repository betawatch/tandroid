// default package

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class o23 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l33 b;

    public /* synthetic */ o23(l33 l33Var, byte b) {
        this.a = b;
        this.b = l33Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l33 l33Var = this.b;
        switch (b) {
            case 0:
                l33Var.a(new y13((CharSequence) null, (byte) 2));
                break;
            case 1:
                l33Var.a(new y13((CharSequence) null, (byte) 2));
                break;
            case 2:
                l33Var.onResult(null);
                break;
            case 3:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(l33Var);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(l33Var);
                break;
            case 5:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(l33Var);
                break;
            case 6:
                l33Var.onResult(null);
                break;
            case 7:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(l33Var);
                break;
            case 8:
                l33Var.onResult(null);
                break;
            case 9:
                l33Var.a(new lx4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                l33Var.a(new lx4("No provider data returned.", (byte) 2));
                break;
        }
    }
}
