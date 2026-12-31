// default package

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class s13 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p23 b;

    public /* synthetic */ s13(p23 p23Var, byte b) {
        this.a = b;
        this.b = p23Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p23 p23Var = this.b;
        switch (b) {
            case 0:
                p23Var.f(new d13((CharSequence) null, (byte) 2));
                break;
            case 1:
                p23Var.f(new d13((CharSequence) null, (byte) 2));
                break;
            case 2:
                p23Var.onResult(null);
                break;
            case 3:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(p23Var);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(p23Var);
                break;
            case 5:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(p23Var);
                break;
            case 6:
                p23Var.onResult(null);
                break;
            case 7:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(p23Var);
                break;
            case 8:
                p23Var.onResult(null);
                break;
            case 9:
                p23Var.f(new ay4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                p23Var.f(new ay4("No provider data returned.", (byte) 2));
                break;
        }
    }
}
