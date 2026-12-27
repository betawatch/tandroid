// default package

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class kug {
    public static zi4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        t2h.h(googleSignInOptions);
        return new zi4(context, h70.a, googleSignInOptions, new tb5(new yn2((byte) 14), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        tc5 tc5Var;
        GoogleSignInAccount googleSignInAccount;
        ek0 ek0Var = wef.a;
        Status status = Status.h;
        if (intent == null) {
            tc5Var = new tc5(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                tc5Var = new tc5(null, status);
            } else {
                tc5Var = new tc5(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = tc5Var.a;
        return (!status3.b() || (googleSignInAccount = tc5Var.b) == null) ? Tasks.forException(bxf.a(status3)) : Tasks.forResult(googleSignInAccount);
    }
}
