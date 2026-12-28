// default package

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class umh {
    public static hf4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        dvh.h(googleSignInOptions);
        return new hf4(context, s60.a, googleSignInOptions, new s75(new kl2((byte) 14), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        r85 r85Var;
        GoogleSignInAccount googleSignInAccount;
        lj0 lj0Var = t6g.a;
        Status status = Status.h;
        if (intent == null) {
            r85Var = new r85(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                r85Var = new r85(null, status);
            } else {
                r85Var = new r85(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = r85Var.a;
        return (!status3.b() || (googleSignInAccount = r85Var.b) == null) ? Tasks.forException(bpg.a(status3)) : Tasks.forResult(googleSignInAccount);
    }
}
