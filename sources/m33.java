// default package

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class m33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j43 b;

    public /* synthetic */ m33(j43 j43Var, byte b) {
        this.a = b;
        this.b = j43Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j43 j43Var = this.b;
        switch (b) {
            case 0:
                j43Var.F(new w23((CharSequence) null, (byte) 2));
                break;
            case 1:
                j43Var.F(new w23((CharSequence) null, (byte) 2));
                break;
            case 2:
                j43Var.onResult(null);
                break;
            case 3:
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(j43Var);
                break;
            case 4:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(j43Var);
                break;
            case 5:
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(j43Var);
                break;
            case 6:
                j43Var.onResult(null);
                break;
            case 7:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(j43Var);
                break;
            case 8:
                j43Var.onResult(null);
                break;
            case 9:
                j43Var.F(new vy4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            default:
                j43Var.F(new vy4("No provider data returned.", (byte) 2));
                break;
        }
    }
}
