// default package

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class p03 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l13 b;

    public /* synthetic */ p03(l13 l13Var, byte b) {
        this.a = b;
        this.b = l13Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l13 l13Var = this.b;
        switch (b) {
            case 0:
                l13Var.B(new b03((CharSequence) null, (byte) 2));
                break;
            case 1:
                l13Var.B(new b03((CharSequence) null, (byte) 2));
                break;
            case 2:
                l13Var.onResult(null);
                break;
            case 3:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(l13Var);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(l13Var);
                break;
            case 5:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(l13Var);
                break;
            case 6:
                l13Var.onResult(null);
                break;
            case 7:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(l13Var);
                break;
            case 8:
                l13Var.onResult(null);
                break;
            case 9:
                l13Var.B(new gw4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                l13Var.B(new gw4("No provider data returned.", (byte) 2));
                break;
        }
    }
}
