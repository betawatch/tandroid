// default package

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class d43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a53 b;

    public /* synthetic */ d43(a53 a53Var, byte b) {
        this.a = b;
        this.b = a53Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a53 a53Var = this.b;
        switch (b) {
            case 0:
                a53Var.M(new n33((CharSequence) null, (byte) 2));
                break;
            case 1:
                a53Var.M(new n33((CharSequence) null, (byte) 2));
                break;
            case 2:
                a53Var.onResult(null);
                break;
            case 3:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(a53Var);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(a53Var);
                break;
            case 5:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(a53Var);
                break;
            case 6:
                a53Var.onResult(null);
                break;
            case 7:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(a53Var);
                break;
            case 8:
                a53Var.onResult(null);
                break;
            case 9:
                a53Var.M(new oz4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                a53Var.M(new oz4("No provider data returned.", (byte) 2));
                break;
        }
    }
}
