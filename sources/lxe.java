// default package

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class lxe {
    public static ae4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        o5f.h(googleSignInOptions);
        return new ae4(context, x50.a, googleSignInOptions, new j55(new zrf((byte) 13), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        i65 i65Var;
        GoogleSignInAccount googleSignInAccount;
        ui0 ui0Var = eid.a;
        Status status = Status.h;
        if (intent == null) {
            i65Var = new i65(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                i65Var = new i65(null, status);
            } else {
                i65Var = new i65(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = i65Var.a;
        return (!status3.b() || (googleSignInAccount = i65Var.b) == null) ? Tasks.forException(d0e.a(status3)) : Tasks.forResult(googleSignInAccount);
    }
}
