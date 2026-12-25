// default package

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class jbf {
    public static fj4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        rjf.h(googleSignInOptions);
        return new fj4(context, j70.a, googleSignInOptions, new xb5(new fo2((byte) 14), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        xc5 xc5Var;
        GoogleSignInAccount googleSignInAccount;
        hk0 hk0Var = vvd.a;
        Status status = Status.h;
        if (intent == null) {
            xc5Var = new xc5(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                xc5Var = new xc5(null, status);
            } else {
                xc5Var = new xc5(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = xc5Var.a;
        return (!status3.b() || (googleSignInAccount = xc5Var.b) == null) ? Tasks.forException(aee.a(status3)) : Tasks.forResult(googleSignInAccount);
    }
}
