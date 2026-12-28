// default package

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class f33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c43 b;

    public /* synthetic */ f33(c43 c43Var, byte b) {
        this.a = b;
        this.b = c43Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c43 c43Var = this.b;
        switch (b) {
            case 0:
                c43Var.r(new r23((CharSequence) null, (byte) 2));
                break;
            case 1:
                c43Var.r(new r23((CharSequence) null, (byte) 2));
                break;
            case 2:
                c43Var.onResult(null);
                break;
            case 3:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(c43Var);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(c43Var);
                break;
            case 5:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(c43Var);
                break;
            case 6:
                c43Var.onResult(null);
                break;
            case 7:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(c43Var);
                break;
            case 8:
                c43Var.onResult(null);
                break;
            case 9:
                c43Var.r(new p05("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                c43Var.r(new p05("No provider data returned.", (byte) 2));
                break;
        }
    }
}
