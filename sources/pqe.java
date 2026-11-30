// default package

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class pqe {
    public static mb4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        vye.h(googleSignInOptions);
        return new mb4(context, p40.a, googleSignInOptions, new d15(new rlf((byte) 13), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        c25 c25Var;
        GoogleSignInAccount googleSignInAccount;
        mh0 mh0Var = vbd.a;
        Status status = Status.h;
        if (intent == null) {
            c25Var = new c25(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                c25Var = new c25(null, status);
            } else {
                c25Var = new c25(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = c25Var.a;
        return (!status3.b() || (googleSignInAccount = c25Var.b) == null) ? Tasks.forException(ptd.a(status3)) : Tasks.forResult(googleSignInAccount);
    }
}
