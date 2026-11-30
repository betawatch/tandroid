// default package

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class u13 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s23 b;

    public /* synthetic */ u13(s23 s23Var, byte b) {
        this.a = b;
        this.b = s23Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s23 s23Var = this.b;
        switch (b) {
            case 0:
                s23Var.a(new f13((CharSequence) null, (byte) 2));
                break;
            case 1:
                s23Var.a(new f13((CharSequence) null, (byte) 2));
                break;
            case 2:
                s23Var.onResult(null);
                break;
            case 3:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(s23Var);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(s23Var);
                break;
            case 5:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(s23Var);
                break;
            case 6:
                s23Var.onResult(null);
                break;
            case 7:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(s23Var);
                break;
            case 8:
                s23Var.onResult(null);
                break;
            case 9:
                s23Var.a(new pw4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                s23Var.a(new pw4("No provider data returned.", (byte) 2));
                break;
        }
    }
}
