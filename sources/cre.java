// default package

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class cre {
    public static tb4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        hze.h(googleSignInOptions);
        return new tb4(context, p50.a, googleSignInOptions, new y15(new dmf((byte) 13), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        x25 x25Var;
        GoogleSignInAccount googleSignInAccount;
        mi0 mi0Var = icd.a;
        Status status = Status.h;
        if (intent == null) {
            x25Var = new x25(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                x25Var = new x25(null, status);
            } else {
                x25Var = new x25(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = x25Var.a;
        return (!status3.b() || (googleSignInAccount = x25Var.b) == null) ? Tasks.forException(gud.a(status3)) : Tasks.forResult(googleSignInAccount);
    }
}
