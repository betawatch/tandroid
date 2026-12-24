// default package

import android.credentials.CreateCredentialException;
import android.credentials.CreateCredentialResponse;
import android.credentials.Credential;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialResponse;
import android.os.Bundle;
import android.os.OutcomeReceiver;
import android.util.Log;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class n53 implements OutcomeReceiver {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ w43 b;

    public n53(w43 w43Var, o53 o53Var) {
        this.b = w43Var;
    }

    public final void onError(Throwable th) {
        byte b = this.a;
        w43 w43Var = this.b;
        switch (b) {
            case 0:
                CreateCredentialException createCredentialException = (CreateCredentialException) th;
                createCredentialException.getClass();
                Log.i("CredManProvService", "CreateCredentialResponse error returned from framework");
                String type = createCredentialException.getType();
                type.getClass();
                ((vx9) w43Var).b(uie.a(createCredentialException.getMessage(), type));
                break;
            default:
                GetCredentialException getCredentialException = (GetCredentialException) th;
                getCredentialException.getClass();
                Log.i("CredManProvService", "GetCredentialResponse error returned from framework");
                String type2 = getCredentialException.getType();
                type2.getClass();
                w43Var.b(uie.b(getCredentialException.getMessage(), type2));
                break;
        }
    }

    public final void onResult(Object obj) {
        byte b = this.a;
        w43 w43Var = this.b;
        switch (b) {
            case 0:
                CreateCredentialResponse createCredentialResponse = (CreateCredentialResponse) obj;
                createCredentialResponse.getClass();
                Log.i("CredManProvService", "Create Result returned from framework: ");
                Bundle data = createCredentialResponse.getData();
                data.getClass();
                ((vx9) w43Var).onResult(hte.a("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", data));
                break;
            default:
                GetCredentialResponse getCredentialResponse = (GetCredentialResponse) obj;
                getCredentialResponse.getClass();
                Log.i("CredManProvService", "GetCredentialResponse returned from framework");
                Credential credential = getCredentialResponse.getCredential();
                credential.getClass();
                String type = credential.getType();
                type.getClass();
                Bundle data2 = credential.getData();
                data2.getClass();
                w43Var.onResult(new yz4(tte.a(type, data2)));
                break;
        }
    }

    public n53(vx9 vx9Var, i43 i43Var, o53 o53Var) {
        this.b = vx9Var;
    }
}
