// default package

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class q33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n43 b;

    public /* synthetic */ q33(n43 n43Var, byte b) {
        this.a = b;
        this.b = n43Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n43 n43Var = this.b;
        switch (b) {
            case 0:
                n43Var.D(new a33((CharSequence) null, (byte) 2));
                break;
            case 1:
                n43Var.D(new a33((CharSequence) null, (byte) 2));
                break;
            case 2:
                n43Var.onResult(null);
                break;
            case 3:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(n43Var);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(n43Var);
                break;
            case 5:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(n43Var);
                break;
            case 6:
                n43Var.onResult(null);
                break;
            case 7:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(n43Var);
                break;
            case 8:
                n43Var.onResult(null);
                break;
            case 9:
                n43Var.D(new xy4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                n43Var.D(new xy4("No provider data returned.", (byte) 2));
                break;
        }
    }
}
